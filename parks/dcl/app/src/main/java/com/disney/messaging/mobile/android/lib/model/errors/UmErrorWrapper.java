package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class UmErrorWrapper {
    public UmError wrapException(RuntimeException runtimeException) {
        if (runtimeException instanceof UmError) {
            return (UmError) runtimeException;
        }
        return wrapUnexpectedError(runtimeException);
    }

    private UmError wrapUnexpectedError(RuntimeException runtimeException) {
        return new UmError(runtimeException);
    }
}
