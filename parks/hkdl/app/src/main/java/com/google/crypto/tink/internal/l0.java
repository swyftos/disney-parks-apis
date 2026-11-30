package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l0 extends RuntimeException {

    public interface a<T> {
        T get() throws Exception;
    }

    public l0(String str) {
        super(str);
    }

    public static <T> T a(a<T> aVar) {
        try {
            return aVar.get();
        } catch (Exception e) {
            throw new l0(e);
        }
    }

    public l0(String str, Throwable th) {
        super(str, th);
    }

    public l0(Throwable th) {
        super(th);
    }
}
