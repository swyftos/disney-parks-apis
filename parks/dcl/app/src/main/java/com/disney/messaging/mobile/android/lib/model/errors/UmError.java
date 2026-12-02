package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class UmError extends RuntimeException {
    public UmError(Throwable th) {
        super(th);
    }

    public UmError(String str) {
        super(str);
    }

    public UmError(String str, Throwable th) {
        super(str, th);
    }
}
