package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ResortDlrDelegateAdapter_MembersInjector implements sk0.b<ResortDlrDelegateAdapter> {
    private final tk0.j<x> timeProvider;

    private ResortDlrDelegateAdapter_MembersInjector(tk0.j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static sk0.b<ResortDlrDelegateAdapter> create(tk0.j<x> jVar) {
        return new ResortDlrDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectTime(ResortDlrDelegateAdapter resortDlrDelegateAdapter, x xVar) {
        resortDlrDelegateAdapter.time = xVar;
    }

    public void injectMembers(ResortDlrDelegateAdapter resortDlrDelegateAdapter) {
        injectTime(resortDlrDelegateAdapter, (x) this.timeProvider.get());
    }
}
