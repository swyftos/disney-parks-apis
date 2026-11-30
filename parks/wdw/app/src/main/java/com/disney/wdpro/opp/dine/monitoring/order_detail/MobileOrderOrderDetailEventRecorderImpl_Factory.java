package com.disney.wdpro.opp.dine.monitoring.order_detail;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderOrderDetailEventRecorderImpl_Factory implements e<MobileOrderOrderDetailEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> eventRecorderProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private MobileOrderOrderDetailEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<OppTimeFormatter> jVar3) {
        this.eventRecorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
    }

    public static MobileOrderOrderDetailEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<OppTimeFormatter> jVar3) {
        return new MobileOrderOrderDetailEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderOrderDetailEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager, OppTimeFormatter oppTimeFormatter) {
        return new MobileOrderOrderDetailEventRecorderImpl(mobileOrderEventRecorder, authenticationManager, oppTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderDetailEventRecorderImpl m1300get() {
        return newInstance((MobileOrderEventRecorder) this.eventRecorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get());
    }
}
