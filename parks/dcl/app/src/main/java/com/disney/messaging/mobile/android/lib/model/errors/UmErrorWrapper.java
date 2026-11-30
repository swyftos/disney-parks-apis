package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: classes3.dex */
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
