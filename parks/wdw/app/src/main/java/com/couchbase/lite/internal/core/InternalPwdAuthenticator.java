package com.couchbase.lite.internal.core;

import com.couchbase.lite.ListenerAuthenticator;
import com.couchbase.lite.ListenerPasswordAuthenticatorDelegate;

/* JADX INFO: loaded from: classes32.dex */
public class InternalPwdAuthenticator implements ListenerAuthenticator {
    private final ListenerPasswordAuthenticatorDelegate delegate;

    public InternalPwdAuthenticator(ListenerPasswordAuthenticatorDelegate listenerPasswordAuthenticatorDelegate) {
        this.delegate = listenerPasswordAuthenticatorDelegate;
    }

    boolean authenticate(String str, char[] cArr) {
        return this.delegate.authenticate(str, cArr);
    }
}
