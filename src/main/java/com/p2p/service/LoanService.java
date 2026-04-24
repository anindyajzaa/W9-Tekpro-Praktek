package com.p2p.service;

import com.p2p.domain.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {

    // =========================
    // LOGGER
    // =========================
    private static final Logger logger = LogManager.getLogger(LoanService.class);

    public Loan createLoan(Borrower borrower, BigDecimal amount) {

        logger.info("=== Memulai proses pengajuan loan ===");

        // =========================
        // VALIDASI (TC-01)
        // =========================
        logger.info("TC-01: Mengecek status verifikasi borrower...");
        validateBorrower(borrower);
        logger.info("TC-01: Borrower terverifikasi");

        // =========================
        // VALIDASI (TC-02)
        // =========================
        logger.info("TC-02: Mengecek jumlah pinjaman...");
        validateAmount(amount);
        logger.info("TC-02: Amount valid = {}", amount);

        // =========================
        // CREATE LOAN
        // =========================
        Loan loan = new Loan();

        // =========================
        // BUSINESS ACTION (TC-03 & TC-04)
        // =========================
        if (borrower.getCreditScore() >= 600) {
            loan.approve();
            logger.info("TC-03: Credit score {} >= 600 → Status = APPROVED", borrower.getCreditScore());
        } else {
            loan.reject();
            logger.info("TC-04: Credit score {} < 600 → Status = REJECTED", borrower.getCreditScore());
        }

        logger.info("=== Proses loan selesai. Status akhir: {} ===", loan.getStatus());
        return loan;
    }

    // =========================
    // PRIVATE VALIDATION METHOD
    // =========================
    private void validateBorrower(Borrower borrower) {
        if (!borrower.canApplyLoan()) {
            logger.error("TC-01: GAGAL - Borrower belum terverifikasi!");
            throw new IllegalArgumentException("Borrower not verified");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("TC-02: GAGAL - Amount tidak valid = {}", amount);
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}