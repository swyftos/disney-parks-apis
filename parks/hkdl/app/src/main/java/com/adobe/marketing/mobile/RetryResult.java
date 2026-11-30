package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class RetryResult {
    private final EdgeNetworkService.Retry a;
    private int b;

    RetryResult(EdgeNetworkService.Retry retry) {
        this.b = 5;
        this.a = retry;
    }

    public int a() {
        return this.b;
    }

    public EdgeNetworkService.Retry b() {
        return this.a;
    }

    RetryResult(EdgeNetworkService.Retry retry, int i) {
        this.b = 5;
        this.a = retry;
        this.b = i <= 0 ? 5 : i;
    }
}
