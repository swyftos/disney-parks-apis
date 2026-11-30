package com.disney.wdpro.ma.support.authentication;

import com.squareup.otto.StickyEventBus;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class AuthenticationLiveData_Factory implements e<AuthenticationLiveData> {
    private final j<StickyEventBus> busProvider;

    private AuthenticationLiveData_Factory(j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static AuthenticationLiveData_Factory create(j<StickyEventBus> jVar) {
        return new AuthenticationLiveData_Factory(jVar);
    }

    public static AuthenticationLiveData newInstance(StickyEventBus stickyEventBus) {
        return new AuthenticationLiveData(stickyEventBus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationLiveData m0get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }
}
