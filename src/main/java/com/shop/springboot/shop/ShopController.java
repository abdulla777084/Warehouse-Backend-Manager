package com.shop.springboot.shop;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping(path = "/shop" )
public class ShopController {

    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final PurchaseRepository purchaseRepository;
    private final CustomerRepository customerRepository;

    public ShopController(WarehouseRepository warehouseRepository, ProductRepository productRepository, PurchaseRepository purchaseRepository, CustomerRepository customerRepository) {

        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
        this.purchaseRepository = purchaseRepository;
        this.customerRepository = customerRepository;

    }

    @PostMapping(path = "/addWarehouse")
    public Warehouse addWarehouse(@RequestBody @Valid Warehouse warehouse){
                                                                                                            //warehouse.getCreated_at(),warehouse.getUpdated_at()
            return warehouseRepository.save(new Warehouse(warehouse.getLocation(), warehouse.getW_status(), LocalDateTime.now(),LocalDateTime.now()));

    }

    @PostMapping(path = "/addProduct")
    public Product addProduct(@RequestBody @Valid Product product) {

        Warehouse wh = warehouseRepository.findById(product.getWarehouse().getWarehouse_Id()).orElseThrow(() -> new NoSuchElementException("no warehouse found"));

                                                                                                                                                            //product.getCreated_at(), product.getUpdated_at()
        return productRepository.save(new Product(product.getProduct_name(), product.getPrice(), product.getProduct_quantity(), product.getProd_status(), LocalDateTime.now(),LocalDateTime.now(), wh));

    }

    @PostMapping(path = "/addCustomer")
    public Customer addCustomer(@RequestBody @Valid Customer customer) {

            return customerRepository.save(new Customer(customer.getName(),customer.getPassword()));
    }

    @PostMapping(path = "/addPurchase")
    public Purchase addPurchase(@RequestBody @Valid Purchase purchase) {

        //Payment pending/to be made...

        Product pt = productRepository.findById(purchase.getProduct().getProduct_Id()).orElseThrow(() -> new NoSuchElementException("no product found"));
        Customer cr = customerRepository.findById(purchase.getCustomer().getCustomer_Id()).orElseThrow(() -> new NoSuchElementException("no customer found"));

        double priceToPay = pt.getPrice() * purchase.getQuantity();

        pt.setProduct_quantity(pt.getProduct_quantity() - purchase.getQuantity());
        purchase.setPriceToPay(priceToPay);
        purchase.setPurch_status(0);
        purchase.setPrice_paid(0.0);
        //purchase.getCreated_at(), purchase.getUpdated_at()
        return purchaseRepository.save(new Purchase(purchase.getQuantity(), purchase.getPriceToPay(), purchase.getPrice_paid(), purchase.getPurch_status(),LocalDateTime.now(), LocalDateTime.now(), pt, cr));

    }

    @DeleteMapping(path = "/deleteWarehouse/{id}")
    public void deleteWarehouse(@PathVariable("id") int id) {
        warehouseRepository.deleteById(id);
    }

    @DeleteMapping(path = "/deleteProduct/{id}")
    public void deleteProduct(@PathVariable("id") int id) {productRepository.deleteById(id); }

    @DeleteMapping(path = "/deleteCustomer/{id}")
    public void deleteCustomer(@PathVariable("id") int id) {customerRepository.deleteById(id); }

    @DeleteMapping(path = "/deletePurchase/{id}")
    public void deletePurchase(@PathVariable("id") int id) {purchaseRepository.deleteById(id); }

    @GetMapping(path = "/getAllWarehouses")
    public List<Warehouse> getAllWarehouses()
    {
        List<Warehouse> warehouses = new ArrayList<>();
        for (Warehouse warehouse : warehouseRepository.findAll()) {

            warehouses.add(warehouse);

        }
        return warehouses;

    }

    @GetMapping(path = "/getAllProducts")
    public List<Product> getAllProducts()
    {
        List<Product> products = new ArrayList<>();
        for (Product product : productRepository.findAll()) {

            products.add(product);

        }
        return products;

    }

    @GetMapping(path = "/getAllCustomers")
    public List<Customer> getAllCustomers()
    {
        List<Customer> customers = new ArrayList<>();
        for (Customer customer : customerRepository.findAll()) {

            customers.add(customer);

        }
        return customers;

    }

    @GetMapping(path = "/getAllPurchases")
    public List<Purchase> getAllPurchases()
    {
        List<Purchase> purchases = new ArrayList<>();
        for (Purchase purchase : purchaseRepository.findAll()) {

            purchases.add(purchase);

        }
        return purchases;

    }

    @GetMapping(path = "/getWarehouseById/{id}")
    public List<Warehouse> getWarehouseById(@PathVariable("id") int id) {
        //database does the searching
        return warehouseRepository.findWarehouseById(id);
    }

    @GetMapping(path = "/getProductById/{id}")
    public List<Product> getProductById(@PathVariable("id") int id) {
        //database does the searching
        return productRepository.findProductById(id);
    }

    @GetMapping(path = "/getCustomerById/{id}")
    public List<Customer> getCustomerById(@PathVariable("id") int id) {
        //database does the searching
        return customerRepository.findCustomerById(id);
    }

    @GetMapping(path = "/getPurchaseById/{id}")
    public List<Purchase> getPurchaseById(@PathVariable("id") int id) {
        //database does the searching
        return purchaseRepository.findPurchaseById(id);
    }

    @GetMapping(path = "/getWarehouseByLocation/{location}")
    public List<Warehouse> getWarehouseByLocation(@PathVariable("location") String location) {
        //database does the searching
        return warehouseRepository.findWarehouseByLocation(location);
    }

    @GetMapping(path = "/getProductByName/{productName}")
    public List<Product> getProductByName(@PathVariable("productName") String productName) {
        //database does the searching
        return productRepository.findProductByName(productName);
    }

    @GetMapping(path = "/getCustomerByName/{name}")
    public List<Customer> getCustomerByName(@PathVariable("name") String customerName) {
        //database does the searching
        return customerRepository.findCustomerByName(customerName);
    }

    //to make a warehouse unavailable
    //wh.setW_status(0);
    //to make a warehouse available
    //wh.setW_status("1");
    @PutMapping(path="/updateWarehouse")
    public Warehouse updateWarehouse(@RequestBody @Valid Warehouse warehouse){

        Warehouse wh = warehouseRepository.findById(warehouse.getWarehouse_Id()) .orElseThrow(() -> new NoSuchElementException("no warehouse found"));

        boolean updated = false;

        /*
            new != doesn't equal old -> set status -> update
            null != is null old      -> skip       -> no update
            old = equals old         -> skip       -> no update

         */

        if (warehouse.getLocation() != null && !warehouse.getLocation().equals(wh.getLocation())){wh.setLocation(warehouse.getLocation()); updated = true;}

        /*
            0 = 0 -> 0    -> skip -> update stays false
            1 = 1 -> 1    -> skip -> update stays false
            0 = 1 -> 0    -> setStatus(status) -> UPDATE
            1 = 0 -> 1    -> setStatus(status) -> UPDATE
         null = 1 -> 1    -> skip -> update stays false
         null = 0 -> 0    -> skip -> update stays false
        */

        if (warehouse.getW_status() != null) {

            int status = warehouse.getW_status();

            if (status != wh.getW_status()) {wh.setW_status(status);updated = true;} }


        if (updated) {
            wh.setUpdated_at(LocalDateTime.now());
            return warehouseRepository.save(wh);
        }

        return wh;
    }

    @PutMapping(path="/updateProduct")
    public Product updateProduct(@RequestBody @Valid Product product){

        Product pt = productRepository.findById(product.getProduct_Id()) .orElseThrow(() -> new NoSuchElementException("no product found"));

        boolean updated = false;

        if (product.getProduct_name() != null && !product.getProduct_name().equals(pt.getProduct_name())){pt.setProduct_name(product.getProduct_name()); updated = true;}

        if (product.getPrice() != null) {

            double price = product.getPrice();

            if (price != pt.getPrice()) {pt.setPrice(product.getPrice());updated = true;} }

        if (product.getProduct_quantity() != null) {

            int quantity = product.getProduct_quantity();

            if (quantity != pt.getProduct_quantity()){pt.setProduct_quantity(product.getProduct_quantity()); updated = true;} }

        if (product.getProd_status() != null) {

            int status = product.getProd_status();

            if (status != pt.getProd_status()){pt.setProd_status(product.getProd_status()); updated = true;} }


        if (product.getWarehouse() != null) {

            Warehouse warehouse = warehouseRepository.findById(product.getWarehouse().getWarehouse_Id()) .orElseThrow(() -> new NoSuchElementException("No warehouse found"));

            if (!product.getWarehouse().equals(pt.getWarehouse())){pt.setWarehouse(warehouse); updated = true;}

        }

        if (updated) {
            pt.setUpdated_at(LocalDateTime.now());
            return productRepository.save(pt);
        }

        return pt;
    }

    @PutMapping(path="/updateCustomer")
    public Customer updateCustomer(@RequestBody @Valid Customer customer){

        Customer cr = customerRepository.findById(customer.getCustomer_Id()) .orElseThrow(() -> new NoSuchElementException("no customer found"));

        if (customer.getName() != null && !customer.getName().equals(cr.getName())){cr.setName(customer.getName());}

        if (customer.getPassword() != null && !customer.getPassword().equals(cr.getPassword())){cr.setPassword(customer.getPassword());}

        return customerRepository.save(cr);
    }

    @PutMapping(path="/updatePurchase")
    public Purchase updatePurchase(@RequestBody @Valid Purchase purchase){

        Purchase p = purchaseRepository.findById(purchase.getPurchase_id()) .orElseThrow(() -> new NoSuchElementException("no purchase found"));

        boolean updated = false;

        int status = p.getPurch_status();


        if (purchase.getQuantity() != null && !purchase.getQuantity().equals(p.getQuantity()) && status != 1) {

            p.setQuantity(purchase.getQuantity());

            p.setPriceToPay(p.getProduct().getPrice() * p.getQuantity());

            updated = true;
        }



        //if you want to change it manually after quantity and overall price has been adjusted
        if (purchase.getPriceToPay() != null && purchase.getPriceToPay() != 0.0 && !purchase.getPriceToPay().equals(p.getPriceToPay()) && status != 1) {

            p.setPriceToPay(purchase.getPriceToPay());
            updated = true;
        }

        if (purchase.getPrice_paid() != null && purchase.getPrice_paid() != 0.0 && !purchase.getPrice_paid().equals(p.getPrice_paid()) && status != 1) {

            p.setPrice_paid(purchase.getPrice_paid());
            updated = true;
        }


        if (p.getPrice_paid() >= p.getPriceToPay()) {p.setPurch_status(1);updated = true;}

        else if (p.getPrice_paid() < p.getPriceToPay() && p.getPrice_paid() != 0.0 ) {p.setPurch_status(2);updated = true;}

        //&& status != 1
        if (purchase.getPurch_status() != null && !purchase.getPurch_status().equals(p.getPurch_status())) {

            p.setPurch_status(purchase.getPurch_status());
            updated = true;

        }

        if (purchase.getProduct() != null){

            Product product = productRepository.findById(purchase.getProduct().getProduct_Id()) .orElseThrow(() -> new NoSuchElementException("No product found"));

            if (purchase.getProduct().getWarehouse() != null){

                Warehouse warehouse = warehouseRepository.findById(purchase.getProduct().getWarehouse().getWarehouse_Id()) .orElseThrow(() -> new NoSuchElementException("No warehouse found"));

                if(!product.getWarehouse().equals(p.getProduct().getWarehouse())){product.setWarehouse(warehouse); updated = true;}
            }

            if(!purchase.getProduct().equals(p.getProduct())){p.setProduct(product);updated = true;}}

        if (purchase.getCustomer() != null){

            Customer customer = customerRepository.findById(purchase.getCustomer().getCustomer_Id()).orElseThrow(() -> new NoSuchElementException("no customer found"));

            if(!purchase.getCustomer().equals(p.getCustomer())){p.setCustomer(customer);updated = true;}}


        if (updated) {
            p.setUpdated_at(LocalDateTime.now());
            return purchaseRepository.save(p);
        }

        return p;
    }

}
