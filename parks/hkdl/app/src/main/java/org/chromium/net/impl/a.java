package org.chromium.net.impl;

import android.net.http.CallbackException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class a extends org.chromium.net.c {
    protected a(CallbackException callbackException) {
        super(callbackException.getMessage(), callbackException.getCause());
    }
}
