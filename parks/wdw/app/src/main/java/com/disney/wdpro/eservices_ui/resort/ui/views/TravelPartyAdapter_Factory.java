package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.content.Context;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class TravelPartyAdapter_Factory implements jm0.e<TravelPartyAdapter> {
    private final j<Context> contextProvider;
    private final j<ResortAccessibilityUtils> resortAccessibilityUtilsProvider;
    private final j<String> roomNumberProvider;

    private TravelPartyAdapter_Factory(j<Context> jVar, j<String> jVar2, j<ResortAccessibilityUtils> jVar3) {
        this.contextProvider = jVar;
        this.roomNumberProvider = jVar2;
        this.resortAccessibilityUtilsProvider = jVar3;
    }

    public static TravelPartyAdapter_Factory create(j<Context> jVar, j<String> jVar2, j<ResortAccessibilityUtils> jVar3) {
        return new TravelPartyAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static TravelPartyAdapter newInstance(Context context, String str, ResortAccessibilityUtils resortAccessibilityUtils) {
        return new TravelPartyAdapter(context, str, resortAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TravelPartyAdapter m397get() {
        return newInstance((Context) this.contextProvider.get(), (String) this.roomNumberProvider.get(), (ResortAccessibilityUtils) this.resortAccessibilityUtilsProvider.get());
    }
}
