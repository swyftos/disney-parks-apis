package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VirtualQueueLifeCycle_Factory implements jm0.e<VirtualQueueLifeCycle> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private VirtualQueueLifeCycle_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static VirtualQueueLifeCycle_Factory create(j<AuthenticationManager> jVar) {
        return new VirtualQueueLifeCycle_Factory(jVar);
    }

    public static VirtualQueueLifeCycle newInstance(im0.a<AuthenticationManager> aVar) {
        return new VirtualQueueLifeCycle(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueLifeCycle m72get() {
        return newInstance(jm0.d.c(this.authenticationManagerProvider));
    }
}
