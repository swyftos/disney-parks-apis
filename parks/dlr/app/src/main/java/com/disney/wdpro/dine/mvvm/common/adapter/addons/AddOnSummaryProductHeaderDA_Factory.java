package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import com.google.common.base.p;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryProductHeaderDA_Factory implements e<AddOnSummaryProductHeaderDA> {
    private final j<p<AddOnSummaryProductHeaderDA.Listener>> summaryListenerProvider;

    private AddOnSummaryProductHeaderDA_Factory(j<p<AddOnSummaryProductHeaderDA.Listener>> jVar) {
        this.summaryListenerProvider = jVar;
    }

    public static AddOnSummaryProductHeaderDA_Factory create(j<p<AddOnSummaryProductHeaderDA.Listener>> jVar) {
        return new AddOnSummaryProductHeaderDA_Factory(jVar);
    }

    public static AddOnSummaryProductHeaderDA newInstance(p<AddOnSummaryProductHeaderDA.Listener> pVar) {
        return new AddOnSummaryProductHeaderDA(pVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductHeaderDA m229get() {
        return newInstance((p) this.summaryListenerProvider.get());
    }
}
