package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface MobileKeysCallback {
    void handleMobileKeysTransactionCompleted();

    void handleMobileKeysTransactionFailed(MobileKeysException mobileKeysException);
}
