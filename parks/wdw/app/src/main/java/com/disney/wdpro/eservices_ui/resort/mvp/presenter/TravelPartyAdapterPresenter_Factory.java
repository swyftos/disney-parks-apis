package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class TravelPartyAdapterPresenter_Factory implements e<TravelPartyAdapterPresenter> {
    private final j<Context> contextProvider;
    private final j<ResortAccessibilityUtils> resortAccessibilityUtilsProvider;

    private TravelPartyAdapterPresenter_Factory(j<Context> jVar, j<ResortAccessibilityUtils> jVar2) {
        this.contextProvider = jVar;
        this.resortAccessibilityUtilsProvider = jVar2;
    }

    public static TravelPartyAdapterPresenter_Factory create(j<Context> jVar, j<ResortAccessibilityUtils> jVar2) {
        return new TravelPartyAdapterPresenter_Factory(jVar, jVar2);
    }

    public static TravelPartyAdapterPresenter newInstance(Context context, ResortAccessibilityUtils resortAccessibilityUtils) {
        return new TravelPartyAdapterPresenter(context, resortAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TravelPartyAdapterPresenter m346get() {
        return newInstance((Context) this.contextProvider.get(), (ResortAccessibilityUtils) this.resortAccessibilityUtilsProvider.get());
    }
}
