package com.reactlibrary.sqlcipher;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class CallbackContext {
    private Callback errorCallback;
    private Callback successCallback;

    public CallbackContext(Callback callback, Callback callback2) {
        this.successCallback = callback;
        this.errorCallback = callback2;
    }

    public void success(WritableMap writableMap) {
        this.successCallback.invoke(new Object[]{writableMap});
    }

    public void success(String str) {
        this.successCallback.invoke(new Object[]{str});
    }

    public void success(WritableArray writableArray) {
        this.successCallback.invoke(new Object[]{writableArray});
    }

    public void success() {
        this.successCallback.invoke(new Object[]{"Success"});
    }

    public void error(WritableMap writableMap) {
        this.errorCallback.invoke(new Object[]{writableMap});
    }

    public void error(String str) {
        this.errorCallback.invoke(new Object[]{str});
    }
}
