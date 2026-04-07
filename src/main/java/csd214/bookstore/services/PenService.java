package csd214.bookstore.services;

import csd214.bookstore.entities.PenEntity;
import csd214.bookstore.entities.ProductEntity;
import csd214.bookstore.repositories.IRepository;

/**
 * Specialist Service.
 * Note how it only cares about Pen logic.
 */
public class PenService {
    private IRepository<ProductEntity> repository;

    //INJECTION: Receiving the pantry from the outside via Constructor
    public PenService(IRepository<ProductEntity> repository) {
        this.repository = repository;
    }

    public void updatePenColor(Long id, String newColor) {
        ProductEntity item = repository.findById(id);
        // Business Rule: Only Pens can have their color changed!
        if (item instanceof PenEntity pen) {
            String oldColor = pen.getColor();
            pen.setColor(newColor);
            repository.save(pen);
            System.out.println("Service: Pen ["  + item.getName()+ "] changed from " + oldColor + "to" + newColor);
        } else {
            System.out.println("Service Error: This item is not a Pen!");
        }
    }
}


