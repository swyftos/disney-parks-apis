package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface MobileKeysCallback {
    void handleMobileKeysTransactionCompleted();

    void handleMobileKeysTransactionFailed(MobileKeysException mobileKeysException);
}
