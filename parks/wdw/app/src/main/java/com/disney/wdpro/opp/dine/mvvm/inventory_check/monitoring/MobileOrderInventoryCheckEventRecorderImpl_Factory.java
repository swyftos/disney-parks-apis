package com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderInventoryCheckEventRecorderImpl_Factory implements e<MobileOrderInventoryCheckEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderInventoryCheckEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderInventoryCheckEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new MobileOrderInventoryCheckEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderInventoryCheckEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager) {
        return new MobileOrderInventoryCheckEventRecorderImpl(mobileOrderEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderInventoryCheckEventRecorderImpl m198get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
