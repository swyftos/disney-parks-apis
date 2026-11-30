package com.disney.wdpro.park.monitor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class l implements im0.b<PackageRemovedReceiver> {
    private final jm0.j<AuthenticationManager> authManagerProvider;

    public static void a(PackageRemovedReceiver packageRemovedReceiver, AuthenticationManager authenticationManager) {
        packageRemovedReceiver.authManager = authenticationManager;
    }
}
