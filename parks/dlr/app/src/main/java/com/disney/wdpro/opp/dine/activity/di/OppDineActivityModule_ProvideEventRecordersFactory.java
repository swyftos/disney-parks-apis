package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherEventRecorders;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideEventRecordersFactory implements e<BuyFlowLauncherEventRecorders> {
    private final j<MobileOrderChooseArrivalWindowEventRecorder> chooseArrivalWindowProvider;
    private final j<MobileOrderHomeListEventRecorder> listProvider;
    private final j<MobileOrderLocationDetailsEventRecorder> locationDetailsProvider;
    private final j<MobileOrderMenuEventRecorder> menuProvider;
    private final OppDineActivityModule module;
    private final j<MobileOrderVnEventRecorder> vnEventRecorderProvider;

    private OppDineActivityModule_ProvideEventRecordersFactory(OppDineActivityModule oppDineActivityModule, j<MobileOrderHomeListEventRecorder> jVar, j<MobileOrderLocationDetailsEventRecorder> jVar2, j<MobileOrderMenuEventRecorder> jVar3, j<MobileOrderChooseArrivalWindowEventRecorder> jVar4, j<MobileOrderVnEventRecorder> jVar5) {
        this.module = oppDineActivityModule;
        this.listProvider = jVar;
        this.locationDetailsProvider = jVar2;
        this.menuProvider = jVar3;
        this.chooseArrivalWindowProvider = jVar4;
        this.vnEventRecorderProvider = jVar5;
    }

    public static OppDineActivityModule_ProvideEventRecordersFactory create(OppDineActivityModule oppDineActivityModule, j<MobileOrderHomeListEventRecorder> jVar, j<MobileOrderLocationDetailsEventRecorder> jVar2, j<MobileOrderMenuEventRecorder> jVar3, j<MobileOrderChooseArrivalWindowEventRecorder> jVar4, j<MobileOrderVnEventRecorder> jVar5) {
        return new OppDineActivityModule_ProvideEventRecordersFactory(oppDineActivityModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static BuyFlowLauncherEventRecorders provideEventRecorders(OppDineActivityModule oppDineActivityModule, MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderChooseArrivalWindowEventRecorder mobileOrderChooseArrivalWindowEventRecorder, MobileOrderVnEventRecorder mobileOrderVnEventRecorder) {
        return (BuyFlowLauncherEventRecorders) i.e(oppDineActivityModule.provideEventRecorders(mobileOrderHomeListEventRecorder, mobileOrderLocationDetailsEventRecorder, mobileOrderMenuEventRecorder, mobileOrderChooseArrivalWindowEventRecorder, mobileOrderVnEventRecorder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuyFlowLauncherEventRecorders m973get() {
        return provideEventRecorders(this.module, (MobileOrderHomeListEventRecorder) this.listProvider.get(), (MobileOrderLocationDetailsEventRecorder) this.locationDetailsProvider.get(), (MobileOrderMenuEventRecorder) this.menuProvider.get(), (MobileOrderChooseArrivalWindowEventRecorder) this.chooseArrivalWindowProvider.get(), (MobileOrderVnEventRecorder) this.vnEventRecorderProvider.get());
    }
}
