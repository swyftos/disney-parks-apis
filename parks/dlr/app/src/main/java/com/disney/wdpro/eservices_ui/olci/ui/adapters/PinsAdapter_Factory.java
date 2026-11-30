package com.disney.wdpro.eservices_ui.olci.ui.adapters;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PinsAdapter_Factory implements e<PinsAdapter> {
    private final j<Context> contextProvider;
    private final j<OlciAccessibilityUtils> olciAccessibilityUtilsProvider;

    private PinsAdapter_Factory(j<Context> jVar, j<OlciAccessibilityUtils> jVar2) {
        this.contextProvider = jVar;
        this.olciAccessibilityUtilsProvider = jVar2;
    }

    public static PinsAdapter_Factory create(j<Context> jVar, j<OlciAccessibilityUtils> jVar2) {
        return new PinsAdapter_Factory(jVar, jVar2);
    }

    public static PinsAdapter newInstance(Context context, OlciAccessibilityUtils olciAccessibilityUtils) {
        return new PinsAdapter(context, olciAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsAdapter m272get() {
        return newInstance((Context) this.contextProvider.get(), (OlciAccessibilityUtils) this.olciAccessibilityUtilsProvider.get());
    }
}
