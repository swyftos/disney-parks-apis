package com.microblink.blinkcard.activity.result;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
