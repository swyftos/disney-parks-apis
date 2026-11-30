package com.disney.wdpro.commerce_hybrid_ui.calendar.managers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CommerceCalendarHybridDataManagerImpl_Factory implements e<CommerceCalendarHybridDataManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private CommerceCalendarHybridDataManagerImpl_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static CommerceCalendarHybridDataManagerImpl_Factory create(j<AuthenticationManager> jVar) {
        return new CommerceCalendarHybridDataManagerImpl_Factory(jVar);
    }

    public static CommerceCalendarHybridDataManagerImpl newInstance(AuthenticationManager authenticationManager) {
        return new CommerceCalendarHybridDataManagerImpl(authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCalendarHybridDataManagerImpl m22get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
