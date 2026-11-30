package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredServiceYourWayAdapter_Factory implements jm0.e<RequiredServiceYourWayAdapter> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<OlciAccessibilityUtils> olciAccessibilityUtilsProvider;

    private RequiredServiceYourWayAdapter_Factory(jm0.j<Context> jVar, jm0.j<OlciAccessibilityUtils> jVar2) {
        this.contextProvider = jVar;
        this.olciAccessibilityUtilsProvider = jVar2;
    }

    public static RequiredServiceYourWayAdapter_Factory create(jm0.j<Context> jVar, jm0.j<OlciAccessibilityUtils> jVar2) {
        return new RequiredServiceYourWayAdapter_Factory(jVar, jVar2);
    }

    public static RequiredServiceYourWayAdapter newInstance(Context context, OlciAccessibilityUtils olciAccessibilityUtils) {
        return new RequiredServiceYourWayAdapter(context, olciAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredServiceYourWayAdapter m187get() {
        return newInstance((Context) this.contextProvider.get(), (OlciAccessibilityUtils) this.olciAccessibilityUtilsProvider.get());
    }
}
