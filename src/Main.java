import com.library.controller.LibraryController;
import com.library.dto.AddBookRequestDto;
import com.library.dto.BorrowBookRequestDto;
import com.library.dto.OperationResultDto;
import com.library.dto.ReturnBookRequestDto;
import com.library.repository.BookRepository;
import com.library.repository.impl.InMemoryBookRepository;
import com.library.service.BookFactory;
import com.library.service.LibraryService;
import com.library.service.impl.DefaultBookFactory;
import com.library.service.impl.DefaultLibraryService;
import com.library.service.rules.BookAvailabilityRule;
import com.library.service.rules.BorrowRule;
import com.library.validation.RuleBasedValidator;
import com.library.validation.Validator;
import com.library.validation.rules.AddBookTitleRequiredRule;
import com.library.validation.rules.BorrowBookTitleRequiredRule;
import com.library.validation.rules.BorrowBookUserNameRequiredRule;
import com.library.validation.rules.ReturnBookTitleRequiredRule;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // repository
        BookRepository bookRepository = new InMemoryBookRepository();

        // factory
        BookFactory bookFactory = new DefaultBookFactory();

        // validators
        RuleBasedValidator<AddBookRequestDto> addBookValidator =
            new RuleBasedValidator<>();
        addBookValidator.addRule(new AddBookTitleRequiredRule());

        RuleBasedValidator<BorrowBookRequestDto> borrowBookValidator =
            new RuleBasedValidator<>();
        borrowBookValidator.addRule(new BorrowBookTitleRequiredRule());
        borrowBookValidator.addRule(new BorrowBookUserNameRequiredRule());

        RuleBasedValidator<ReturnBookRequestDto> returnBookValidator =
            new RuleBasedValidator<>();
        returnBookValidator.addRule(new ReturnBookTitleRequiredRule());

        // borrow rules
        List<BorrowRule> borrowRules = new ArrayList<>();
        borrowRules.add(new BookAvailabilityRule());

        // service
        LibraryService libraryService = new DefaultLibraryService(
            bookRepository,
            bookFactory,
            addBookValidator,
            borrowBookValidator,
            returnBookValidator,
            borrowRules
        );

        // controller
        LibraryController controller = new LibraryController(
            libraryService,
            addBookValidator,
            borrowBookValidator,
            returnBookValidator
        );

        // add books
        print(
            controller.addBook(new AddBookRequestDto("Harry Potter", "REGULAR"))
        );
        print(
            controller.addBook(
                new AddBookRequestDto("Lord of the Rings", "PHYSICAL")
            )
        );
        print(
            controller.addBook(
                new AddBookRequestDto("History of Egypt", "HISTORICAL")
            )
        );
        print(controller.addBook(new AddBookRequestDto("Clean Code", "EBOOK")));

        // borrow
        print(
            controller.borrowBook(
                new BorrowBookRequestDto("Harry Potter", "John", true)
            )
        );
        print(
            controller.borrowBook(
                new BorrowBookRequestDto("Harry Potter", "Alex", false)
            )
        );

        // return
        print(controller.returnBook(new ReturnBookRequestDto("Harry Potter")));

        // borrow again after return
        print(
            controller.borrowBook(
                new BorrowBookRequestDto("Harry Potter", "Alex", false)
            )
        );

        // edge cases
        print(controller.addBook(new AddBookRequestDto("", "REGULAR")));
        print(
            controller.borrowBook(
                new BorrowBookRequestDto("Unknown Book", "John", false)
            )
        );
        print(
            controller.returnBook(new ReturnBookRequestDto("Lord of the Rings"))
        );
    }

    private static void print(OperationResultDto result) {
        System.out.println(
            (result.isSuccess() ? "[SUCCESS] " : "[FAILED]  ") +
                result.getMessage()
        );
    }
}
