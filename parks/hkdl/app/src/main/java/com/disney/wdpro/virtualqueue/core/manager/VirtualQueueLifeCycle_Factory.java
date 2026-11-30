package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueLifeCycle_Factory implements dl0.e<VirtualQueueLifeCycle> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private VirtualQueueLifeCycle_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static VirtualQueueLifeCycle_Factory create(j<AuthenticationManager> jVar) {
        return new VirtualQueueLifeCycle_Factory(jVar);
    }

    public static VirtualQueueLifeCycle newInstance(bl0.a<AuthenticationManager> aVar) {
        return new VirtualQueueLifeCycle(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueLifeCycle m186get() {
        return newInstance(dl0.d.b(this.authenticationManagerProvider));
    }
}
