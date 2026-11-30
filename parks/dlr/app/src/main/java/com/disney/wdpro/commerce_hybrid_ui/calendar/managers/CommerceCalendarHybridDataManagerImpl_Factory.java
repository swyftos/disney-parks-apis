package com.disney.wdpro.commerce_hybrid_ui.calendar.managers;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class CommerceCalendarHybridDataManagerImpl_Factory implements e<CommerceCalendarHybridDataManagerImpl> {
    private final j<f> authenticationManagerProvider;

    private CommerceCalendarHybridDataManagerImpl_Factory(j<f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static CommerceCalendarHybridDataManagerImpl_Factory create(j<f> jVar) {
        return new CommerceCalendarHybridDataManagerImpl_Factory(jVar);
    }

    public static CommerceCalendarHybridDataManagerImpl newInstance(f fVar) {
        return new CommerceCalendarHybridDataManagerImpl(fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCalendarHybridDataManagerImpl m33get() {
        return newInstance((f) this.authenticationManagerProvider.get());
    }
}
