package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q extends IllegalStateException {
    public Throwable a;

    public q(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }

    public q(String str, Exception exc) {
        super(str);
        this.a = exc;
    }
}
