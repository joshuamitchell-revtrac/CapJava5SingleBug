package customer.cds_single_bug.handlers;

import java.util.stream.Stream;

import cds.gen.my.bookshop.Books_;
import com.sap.cds.EmptyResultException;
import com.sap.cds.NonUniqueResultException;
import com.sap.cds.ql.Select;
import com.sap.cds.services.cds.CdsReadEventContext;
import com.sap.cds.services.handler.annotations.Before;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.persistence.PersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.After;
import com.sap.cds.services.handler.annotations.ServiceName;

import cds.gen.catalogservice.CatalogService_;
import cds.gen.catalogservice.Books;

@Component
@ServiceName(CatalogService_.CDS_NAME)
public class CatalogServiceHandler implements EventHandler {
    @Autowired
    private PersistenceService db;
    
    @After(event = CqnService.EVENT_READ)
    public void discountBooks(Stream<Books> books) {
        books.filter(b -> b.getTitle() != null && b.getStock() != null).filter(
                b -> b.getStock() > 200).forEach(b -> b.setTitle(b.getTitle() + " (discounted)"));
    }
    
    @Before(event = CqnService.EVENT_READ)
    public void selectMissingSingle(CdsReadEventContext ctx) {
        System.out.println("Attempting to get single book that doesn't exist");
        final int MISSING_ID = 55;
        
        try {
            var res = db.run(Select.from(Books_.class).where(x -> x.ID().eq(MISSING_ID))).single();
            System.out.println("Got: " + res.getId());
        } catch (EmptyResultException _) {
            System.out.println("Caught empty result, working as expected");
        } catch (RuntimeException e) {
            System.out.println("A different Exception was caught: " + e.getClass().getName());
        } finally {
            System.out.println("Finally block for empty result");
        }
        
        try {
            var res = db.run(Select.from(Books_.class)).single();
            System.out.println("Got: " + res.getId());
        } catch (NonUniqueResultException _) {
            System.out.println("Caught non unique result, working as expected");
        } catch (RuntimeException e) {
            System.out.println("A different Exception was caught: " + e.getClass().getName());
        } finally {
            System.out.println("Finally block for Non unique result");
        }
    }
}
