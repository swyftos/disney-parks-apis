package com.venuenext.vnfmdata.facade;

import com.venuenext.vncore.error.VNError;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class FMCallback {
    public ErrorListener errorListener;
    public SuccessListener successListener;

    public static class ErrorListener {
        public void onError(VNError vNError) {
        }
    }

    public static class SuccessListener<T> {
        public void onResult(T t) {
        }
    }

    public FMCallback(SuccessListener successListener, ErrorListener errorListener) {
        this.successListener = successListener;
        this.errorListener = errorListener;
    }
}
