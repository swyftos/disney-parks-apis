package com.assaabloy.mobilekeys.api.hce;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface NfcParameters {
    public static final int DEFAULT_NUMBER_OF_NFC_TRANSACTIONS = 1;
    public static final int DEFAULT_TIMEOUT = 2000;
    public static final int DEFAULT_TRANSACTION_BACKOFF = 2000;

    AttemptNfcPredicate attemptNfcPredicate();

    boolean attemptNfcWithScreenOff();

    default int numberOfNfcTransactionsNeeded() {
        return 1;
    }

    default int timeout() {
        return 2000;
    }

    default int transactionBackOff() {
        return 2000;
    }
}
