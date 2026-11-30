package com.assaabloy.seos.c;

import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends RuntimeException {
    private static int c = 1;
    private static int e;
    private final transient StatusWord a;

    public a(String str, StatusWord statusWord) {
        super(str);
        this.a = statusWord;
    }

    public final StatusWord a() {
        int i = e;
        int i2 = (i & 1) + (i | 1);
        c = i2 % 128;
        int i3 = i2 % 2;
        StatusWord statusWord = this.a;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return statusWord;
    }

    public a(String str, StatusWord statusWord, Throwable th2) {
        super(str, th2);
        this.a = statusWord;
    }
}
