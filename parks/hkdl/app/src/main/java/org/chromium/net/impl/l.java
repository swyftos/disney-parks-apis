package org.chromium.net.impl;

import android.net.http.NetworkException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class l extends org.chromium.net.t {
    private final NetworkException a;

    l(NetworkException networkException) {
        this(networkException, false);
    }

    l(NetworkException networkException, boolean z) {
        super(networkException.getMessage(), networkException);
        this.a = networkException;
        if (!z && k.a(networkException)) {
            throw new IllegalArgumentException("Translating QuicException as NetworkException results in loss of information. Make sure you handle QuicException first. See the stacktrace for where the translation is being performed, and the cause for the exception being translated.", networkException);
        }
    }
}
