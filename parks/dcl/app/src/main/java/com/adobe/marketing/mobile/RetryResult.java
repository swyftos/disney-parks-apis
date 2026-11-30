package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: classes2.dex */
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
