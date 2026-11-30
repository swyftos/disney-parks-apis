package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: classes3.dex */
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
