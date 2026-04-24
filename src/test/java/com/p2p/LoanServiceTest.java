package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import com.p2p.service.LoanService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoanServiceTest {

    // =========================
    // LOGGER
    // =========================
    private static final Logger logger = LogManager.getLogger(LoanServiceTest.class);

    @Test
    @Order(1)
    void shouldRejectLoanWhenBorrowerNotVerified() {
        logger.info("========================================");
        logger.info("TC-01: shouldRejectLoanWhenBorrowerNotVerified");
        logger.info("========================================");

        Borrower borrower = new Borrower(false, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });

        logger.info("TC-01: PASSED");
    }

    @Test
    @Order(2)
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        logger.info("========================================");
        logger.info("TC-02: shouldRejectLoanWhenAmountIsZeroOrNegative");
        logger.info("========================================");

        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.ZERO;

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });

        logger.info("TC-02: PASSED");
    }

    @Test
    @Order(3)
    void shouldApproveLoanWhenCreditScoreHigh() {
        logger.info("========================================");
        logger.info("TC-03: shouldApproveLoanWhenCreditScoreHigh");
        logger.info("========================================");

        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);
        assertEquals(Loan.Status.APPROVED, loan.getStatus());

        logger.info("TC-03: Status loan = {}", loan.getStatus());
        logger.info("TC-03: PASSED");
    }

    @Test
    @Order(4)
    void shouldRejectLoanWhenCreditScoreLow() {
        logger.info("========================================");
        logger.info("TC-04: shouldRejectLoanWhenCreditScoreLow");
        logger.info("========================================");

        Borrower borrower = new Borrower(true, 500);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);
        assertEquals(Loan.Status.REJECTED, loan.getStatus());

        logger.info("TC-04: Status loan = {}", loan.getStatus());
        logger.info("TC-04: PASSED");
    }
}