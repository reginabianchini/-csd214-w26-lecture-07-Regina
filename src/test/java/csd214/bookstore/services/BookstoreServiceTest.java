package csd214.bookstore.services;

import csd214.bookstore.entities.BookEntity;
import csd214.bookstore.entities.ProductEntity;
import csd214.bookstore.repositories.IRepository;
import csd214.bookstore.repositories.InMemoryListRepository;
import org.junit.jupiter.api.Test;

class BookstoreServiceTest {
    @Test
    void testPerformSaleReducesInventory() {
        // 1. ARRANGE (Using InMemoryRepository for speed)
        IRepository repo = new InMemoryListRepository();
        BookEntity testBook = new BookEntity("Author", "Test Book", 10.0, 5);
        repo.save(testBook);

        BookstoreService service = new BookstoreService(repo);
        // 2. ACT: Execute business logic
        service.performSale(testBook.getId());

        // 3. ASSERT: Verify the Pantry was updated correctly
        ProductEntity updated = (ProductEntity) repo.findById(testBook.getId());
 