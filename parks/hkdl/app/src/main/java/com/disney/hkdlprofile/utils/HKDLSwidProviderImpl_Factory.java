package com.disney.hkdlprofile.utils;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLSwidProviderImpl_Factory implements dl0.e<HKDLSwidProviderImpl> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;

    private HKDLSwidProviderImpl_Factory(dl0.j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static HKDLSwidProviderImpl_Factory create(dl0.j<AuthenticationManager> jVar) {
        return new HKDLSwidProviderImpl_Factory(jVar);
    }

    public static HKDLSwidProviderImpl newInstance(AuthenticationManager authenticationManager) {
        return new HKDLSwidProviderImpl(authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLSwidProviderImpl m60get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
