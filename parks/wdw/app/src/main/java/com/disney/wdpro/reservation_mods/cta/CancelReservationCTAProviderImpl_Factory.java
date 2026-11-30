package com.disney.wdpro.reservation_mods.cta;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservation_mods.utils.CancelReservationAnalyticsUtils;
import com.disney.wdpro.reservation_mods.utils.CancelReservationNewRelicUtils;
import com.disney.wdpro.reservation_mods.utils.DateTimeUtils;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationCTAProviderImpl_Factory implements e<CancelReservationCTAProviderImpl> {
    private final j<CancelReservationAnalyticsUtils> analyticsUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<CancelReservationNewRelicUtils> newRelicUtilsProvider;
    private final j<Vendomatic> vendomaticProvider;

    private CancelReservationCTAProviderImpl_Factory(j<Context> jVar, j<Vendomatic> jVar2, j<AuthenticationManager> jVar3, j<m> jVar4, j<DateTimeUtils> jVar5, j<CancelReservationAnalyticsUtils> jVar6, j<CancelReservationNewRelicUtils> jVar7) {
        this.contextProvider = jVar;
        this.vendomaticProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.dateTimeUtilsProvider = jVar5;
        this.analyticsUtilsProvider = jVar6;
        this.newRelicUtilsProvider = jVar7;
    }

    public static CancelReservationCTAProviderImpl_Factory create(j<Context> jVar, j<Vendomatic> jVar2, j<AuthenticationManager> jVar3, j<m> jVar4, j<DateTimeUtils> jVar5, j<CancelReservationAnalyticsUtils> jVar6, j<CancelReservationNewRelicUtils> jVar7) {
        return new CancelReservationCTAProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static CancelReservationCTAProviderImpl newInstance(Context context, Vendomatic vendomatic, AuthenticationManager authenticationManager, a<m> aVar, DateTimeUtils dateTimeUtils, CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils, CancelReservationNewRelicUtils cancelReservationNewRelicUtils) {
        return new CancelReservationCTAProviderImpl(context, vendomatic, authenticationManager, aVar, dateTimeUtils, cancelReservationAnalyticsUtils, cancelReservationNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationCTAProviderImpl m99get() {
        return newInstance((Context) this.contextProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), d.c(this.facilityRepositoryProvider), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (CancelReservationAnalyticsUtils) this.analyticsUtilsProvider.get(), (CancelReservationNewRelicUtils) this.newRelicUtilsProvider.get());
    }
}
