package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ReservationSelfEncodeBannerPresenter;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortSelfEncodeBannerAdapter_Factory implements e<ResortSelfEncodeBannerAdapter> {
    private final j<ReservationSelfEncodeBannerPresenter> presenterProvider;
    private final j<SelfEncodeAnalyticsUtils> selfEncodeAnalyticsUtilsProvider;

    private ResortSelfEncodeBannerAdapter_Factory(j<ReservationSelfEncodeBannerPresenter> jVar, j<SelfEncodeAnalyticsUtils> jVar2) {
        this.presenterProvider = jVar;
        this.selfEncodeAnalyticsUtilsProvider = jVar2;
    }

    public static ResortSelfEncodeBannerAdapter_Factory create(j<ReservationSelfEncodeBannerPresenter> jVar, j<SelfEncodeAnalyticsUtils> jVar2) {
        return new ResortSelfEncodeBannerAdapter_Factory(jVar, jVar2);
    }

    public static ResortSelfEncodeBannerAdapter newInstance(ReservationSelfEncodeBannerPresenter reservationSelfEncodeBannerPresenter, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils) {
        return new ResortSelfEncodeBannerAdapter(reservationSelfEncodeBannerPresenter, selfEncodeAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortSelfEncodeBannerAdapter m358get() {
        return newInstance((ReservationSelfEncodeBannerPresenter) this.presenterProvider.get(), (SelfEncodeAnalyticsUtils) this.selfEncodeAnalyticsUtilsProvider.get());
    }
}
