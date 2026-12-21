package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
