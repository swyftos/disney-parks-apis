package com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class SummaryDelegateAdapter_Factory implements e<SummaryDelegateAdapter> {
    private final j<Context> contextProvider;

    private SummaryDelegateAdapter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static SummaryDelegateAdapter_Factory create(j<Context> jVar) {
        return new SummaryDelegateAdapter_Factory(jVar);
    }

    public static SummaryDelegateAdapter newInstance(Context context) {
        return new SummaryDelegateAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SummaryDelegateAdapter m46get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
