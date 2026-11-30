package com.threatmetrix.TrustDefenderMobile;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class CompleteProfile implements Runnable {
    private CountDownLatch latch;
    private TrustDefenderMobile profile;

    public CompleteProfile(TrustDefenderMobile trustDefenderMobile, CountDownLatch countDownLatch) {
        this.profile = trustDefenderMobile;
        this.latch = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.profile.completeProfileRequest();
        CountDownLatch countDownLatch = this.latch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
