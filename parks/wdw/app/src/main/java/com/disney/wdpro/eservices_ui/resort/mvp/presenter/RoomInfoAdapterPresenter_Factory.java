package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class RoomInfoAdapterPresenter_Factory implements e<RoomInfoAdapterPresenter> {
    private final j<ResortAccessibilityUtils> resortAccessibilityUtilsProvider;

    private RoomInfoAdapterPresenter_Factory(j<ResortAccessibilityUtils> jVar) {
        this.resortAccessibilityUtilsProvider = jVar;
    }

    public static RoomInfoAdapterPresenter_Factory create(j<ResortAccessibilityUtils> jVar) {
        return new RoomInfoAdapterPresenter_Factory(jVar);
    }

    public static RoomInfoAdapterPresenter newInstance(ResortAccessibilityUtils resortAccessibilityUtils) {
        return new RoomInfoAdapterPresenter(resortAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomInfoAdapterPresenter m344get() {
        return newInstance((ResortAccessibilityUtils) this.resortAccessibilityUtilsProvider.get());
    }
}
