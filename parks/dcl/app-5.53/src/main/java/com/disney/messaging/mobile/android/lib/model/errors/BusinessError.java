package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BusinessError extends UmError {
    private int status;

    public BusinessError(String str, int i, Throwable th) {
        super(str, th);
        this.status = i;
    }

    public boolean isNotFound() {
        return this.status == 404;
    }
}
