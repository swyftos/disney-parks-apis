package com.github.mustachejava;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MustacheException extends RuntimeException {
    public MustacheException() {
    }

    public MustacheException(String str) {
        super(str);
    }

    public MustacheException(String str, Throwable th) {
        super(str, th);
    }

    public MustacheException(Throwable th) {
        super(th);
    }
}
