package com.assaabloy.seos.access.util;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SeosException extends RuntimeException {
    public SeosException(String str, Exception exc) {
        super(str, exc);
    }

    public SeosException(Exception exc) {
        super(exc);
    }

    public SeosException(String str) {
        super(str);
    }
}
