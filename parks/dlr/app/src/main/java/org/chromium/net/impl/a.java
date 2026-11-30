package org.chromium.net.impl;

import android.net.http.CallbackException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class a extends org.chromium.net.c {
    protected a(CallbackException callbackException) {
        super(callbackException.getMessage(), callbackException.getCause());
    }
}
