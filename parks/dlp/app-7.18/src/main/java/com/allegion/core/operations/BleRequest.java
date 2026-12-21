package com.allegion.core.operations;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class BleRequest {
    private RequestType requestType;
    private Runnable runnable;

    public enum RequestType {
        REQUEST_MTU,
        READ_CHARACTERISTIC,
        WRITE_CHARACTERISTIC,
        READ_DESCRIPTOR,
        WRITE_DESCRIPTOR,
        EXECUTE_RELIABLE_WRITE
    }

    public BleRequest(Runnable runnable, RequestType requestType) {
        this.runnable = runnable;
        this.requestType = requestType;
    }

    public Runnable getRunnable() {
        return this.runnable;
    }

    public RequestType getRequestType() {
        return this.requestType;
    }
}
