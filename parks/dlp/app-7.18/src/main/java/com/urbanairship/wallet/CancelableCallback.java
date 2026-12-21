package com.urbanairship.wallet;

import android.os.Looper;
import com.urbanairship.CancelableOperation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class CancelableCallback extends CancelableOperation {
    private Callback callback;
    private Pass pass;
    private int status;

    public CancelableCallback(Callback callback, Looper looper) {
        super(looper);
        this.callback = callback;
    }

    protected void onRun() {
        Callback callback = this.callback;
        if (callback != null) {
            Pass pass = this.pass;
            if (pass != null) {
                callback.onResult(pass);
            } else {
                callback.onError(this.status);
            }
        }
    }

    protected void onCancel() {
        this.callback = null;
        this.pass = null;
    }

    void setResult(int i, Pass pass) {
        if (isCancelled()) {
            return;
        }
        this.status = i;
        this.pass = pass;
    }
}
