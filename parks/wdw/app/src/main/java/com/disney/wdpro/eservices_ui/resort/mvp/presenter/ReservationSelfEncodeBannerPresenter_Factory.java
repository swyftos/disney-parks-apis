package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReservationSelfEncodeBannerPresenter_Factory implements e<ReservationSelfEncodeBannerPresenter> {
    private final j<PreferencesUtils> preferencesUtilsProvider;

    private ReservationSelfEncodeBannerPresenter_Factory(j<PreferencesUtils> jVar) {
        this.preferencesUtilsProvider = jVar;
    }

    public static ReservationSelfEncodeBannerPresenter_Factory create(j<PreferencesUtils> jVar) {
        return new ReservationSelfEncodeBannerPresenter_Factory(jVar);
    }

    public static ReservationSelfEncodeBannerPresenter newInstance(PreferencesUtils preferencesUtils) {
        return new ReservationSelfEncodeBannerPresenter(preferencesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationSelfEncodeBannerPresenter m341get() {
        return newInstance((PreferencesUtils) this.preferencesUtilsProvider.get());
    }
}
