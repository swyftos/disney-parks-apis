package com.reactlibrary.sqlcipher;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class CallbackContext {
    private final Promise promise;

    public CallbackContext(Promise promise) {
        this.promise = promise;
    }

    public void success(WritableMap writableMap) {
        this.promise.resolve(writableMap);
    }

    public void success(String str) {
        this.promise.resolve(str);
    }

    public void success(WritableArray writableArray) {
        this.promise.resolve(writableArray);
    }

    public void success() {
        this.promise.resolve("Success");
    }

    public void error(WritableMap writableMap) {
        this.promise.reject("SQLCIPHER_ERROR", writableMap != null ? writableMap.toString() : "Unknown error");
    }

    public void error(String str) {
        this.promise.reject("SQLCIPHER_ERROR", str);
    }
}
