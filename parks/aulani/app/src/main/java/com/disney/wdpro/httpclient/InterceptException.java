package com.disney.wdpro.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class InterceptException extends IOException {
    private static final long serialVersionUID = 1;

    public InterceptException() {
    }

    public InterceptException(String str, Throwable th) {
        super(str, th);
    }

    public InterceptException(String str) {
        super(str);
    }

    public InterceptException(Throwable th) {
        super(th);
    }
}
