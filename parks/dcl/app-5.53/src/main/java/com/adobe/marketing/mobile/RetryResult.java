package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class RetryResult {
    private int retryIntervalSeconds;
    private final EdgeNetworkService.Retry shouldRetry;

    RetryResult(EdgeNetworkService.Retry retry) {
        this.retryIntervalSeconds = 5;
        this.shouldRetry = retry;
    }

    RetryResult(EdgeNetworkService.Retry retry, int i) {
        this.retryIntervalSeconds = 5;
        this.shouldRetry = retry;
        this.retryIntervalSeconds = i <= 0 ? 5 : i;
    }

    public EdgeNetworkService.Retry getShouldRetry() {
        return this.shouldRetry;
    }

    public int getRetryIntervalSeconds() {
        return this.retryIntervalSeconds;
    }
}
