package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueLifeCycle_Factory implements tk0.e<VirtualQueueLifeCycle> {
    private final j<f> authenticationManagerProvider;

    private VirtualQueueLifeCycle_Factory(j<f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static VirtualQueueLifeCycle_Factory create(j<f> jVar) {
        return new VirtualQueueLifeCycle_Factory(jVar);
    }

    public static VirtualQueueLifeCycle newInstance(sk0.a<f> aVar) {
        return new VirtualQueueLifeCycle(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueLifeCycle m169get() {
        return newInstance(tk0.d.c(this.authenticationManagerProvider));
    }
}
