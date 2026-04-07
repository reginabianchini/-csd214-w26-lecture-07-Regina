package csd214.bookstore.services;

import csd214.bookstore.entities.GuitarEntity;
import csd214.bookstore.entities.ProductEntity;
import csd214.bookstore.repositories.IRepository;

public class GuitarService {
    private IRepository<ProductEntity> repository;

    //INJECTION: Receiving the pantry from the outside via Constructor
    public GuitarService(IRepository<ProductEntity> repository) {
        this.repository = repository;
    }

    public void applySeasonalTuneUp(Long id) {
        ProductEntity item = repository.findById(id);
        // Business Rule: Only Guitar can have a seasonal tune-up!
        if (item instanceof GuitarEntity guitar) {
            double oldTension = Double.parseDouble(guitar.getStringTension());
            double oldPrice = guitar.getPrice();

            guitar.setStringTension(String.valueOf(oldTension - 5));
            guitar.setPrice(oldPrice + 25);

            repository.save(guitar);

            System.out.println("Guitar Service: [" + item.getName() + "] tension reduced from " + oldTension + " and price updated to " + guitar.getPrice());
        } else {
            System.out.println("Service Error: This item is not a Guitar!");
        }
    }
}
