package com.assaabloy.seos.access.util;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosException extends RuntimeException {
    public SeosException(Exception exc) {
        super(exc);
    }

    public SeosException(String str) {
        super(str);
    }

    public SeosException(String str, Exception exc) {
        super(str, exc);
    }
}
