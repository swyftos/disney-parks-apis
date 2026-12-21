package com.microblink.blinkcard.activity.result;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseScanResult<T> {
    private final Object IlIllIlIIl;
    private final Throwable IllIIIllII;
    private final ResultStatus llIIlIlIIl;

    public BaseScanResult(ResultStatus resultStatus, T t, Throwable th) {
        this.llIIlIlIIl = resultStatus;
        this.IlIllIlIIl = t;
        this.IllIIIllII = th;
    }

    public Throwable getException() {
        return this.IllIIIllII;
    }

    public T getResult() {
        return (T) this.IlIllIlIIl;
    }

    public ResultStatus getResultStatus() {
        return this.llIIlIlIIl;
    }
}
