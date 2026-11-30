package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: classes13.dex */
public interface MobileKeysCallback {
    void handleMobileKeysTransactionCompleted();

    void handleMobileKeysTransactionFailed(MobileKeysException mobileKeysException);
}
