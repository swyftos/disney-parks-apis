package org.chromium.net.impl;

import android.net.http.QuicException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class o extends org.chromium.net.c0 {
    private final l a;

    o(QuicException quicException) {
        super(quicException.getMessage(), quicException);
        this.a = new l(quicException, true);
    }
}
