package com.couchbase.lite.internal.core;

import com.couchbase.lite.ListenerAuthenticator;
import com.couchbase.lite.ListenerPasswordAuthenticatorDelegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InternalPwdAuthenticator implements ListenerAuthenticator {
    private final ListenerPasswordAuthenticatorDelegate delegate;

    public InternalPwdAuthenticator(ListenerPasswordAuthenticatorDelegate listenerPasswordAuthenticatorDelegate) {
        this.delegate = listenerPasswordAuthenticatorDelegate;
    }

    boolean authenticate(String str, char[] cArr) {
        return this.delegate.authenticate(str, cArr);
    }
}
