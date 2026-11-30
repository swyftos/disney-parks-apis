package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ReservationInfoAdapterPresenter_Factory implements e<ReservationInfoAdapterPresenter> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private ReservationInfoAdapterPresenter_Factory(j<Context> jVar, j<DateTimeUtils> jVar2) {
        this.contextProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
    }

    public static ReservationInfoAdapterPresenter_Factory create(j<Context> jVar, j<DateTimeUtils> jVar2) {
        return new ReservationInfoAdapterPresenter_Factory(jVar, jVar2);
    }

    public static ReservationInfoAdapterPresenter newInstance(Context context, DateTimeUtils dateTimeUtils) {
        return new ReservationInfoAdapterPresenter(context, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationInfoAdapterPresenter m340get() {
        return newInstance((Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
