package com.disney.hkdlcore.di.httpclient;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/hkdlcore/di/httpclient/EmptyAuthenticationListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "<init>", "()V", "onNewUserData", C4Constants.LogDomain.DEFAULT, "showSignIn", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EmptyAuthenticationListener implements AuthenticatorListener {
    public static final int $stable = 0;

    public void onNewUserData() {
    }

    public void showSignIn() {
    }
}
