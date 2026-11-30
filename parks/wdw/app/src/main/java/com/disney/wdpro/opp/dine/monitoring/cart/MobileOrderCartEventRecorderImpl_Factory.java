package com.disney.wdpro.opp.dine.monitoring.cart;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderCartEventRecorderImpl_Factory implements e<MobileOrderCartEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderInventoryCheckEventRecorder> inventoryCheckEventRecorderProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderCartEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.inventoryCheckEventRecorderProvider = jVar3;
    }

    public static MobileOrderCartEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        return new MobileOrderCartEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderCartEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager, MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        return new MobileOrderCartEventRecorderImpl(mobileOrderEventRecorder, authenticationManager, mobileOrderInventoryCheckEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartEventRecorderImpl m1294get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileOrderInventoryCheckEventRecorder) this.inventoryCheckEventRecorderProvider.get());
    }
}
