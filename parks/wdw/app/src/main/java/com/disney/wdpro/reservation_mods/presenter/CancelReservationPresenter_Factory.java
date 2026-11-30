package com.disney.wdpro.reservation_mods.presenter;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import com.disney.wdpro.reservation_mods.hybrid.WebAnalyticsPlugin;
import com.disney.wdpro.reservation_mods.hybrid.WebViewConfigProvider;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManager;
import com.disney.wdpro.reservation_mods.utils.CancelReservationNewRelicUtils;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationPresenter_Factory implements e<CancelReservationPresenter> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CancelReservationNewRelicUtils> cancelReservationNewRelicUtilsProvider;
    private final j<WebViewConfigProvider> configProvider;
    private final j<Gson> gsonProvider;
    private final j<CancelReservationManager> managerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<SoftDeleteItineraryItemInteractor> softDeleteItineraryItemInteractorProvider;
    private final j<WebAnalyticsPlugin> webAnalyticsPluginProvider;

    private CancelReservationPresenter_Factory(j<WebViewConfigProvider> jVar, j<CancelReservationManager> jVar2, j<WebAnalyticsPlugin> jVar3, j<SoftDeleteItineraryItemInteractor> jVar4, j<CancelReservationNewRelicUtils> jVar5, j<Gson> jVar6, j<v> jVar7, j<AuthenticationManager> jVar8) {
        this.configProvider = jVar;
        this.managerProvider = jVar2;
        this.webAnalyticsPluginProvider = jVar3;
        this.softDeleteItineraryItemInteractorProvider = jVar4;
        this.cancelReservationNewRelicUtilsProvider = jVar5;
        this.gsonProvider = jVar6;
        this.reachabilityMonitorProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
    }

    public static CancelReservationPresenter_Factory create(j<WebViewConfigProvider> jVar, j<CancelReservationManager> jVar2, j<WebAnalyticsPlugin> jVar3, j<SoftDeleteItineraryItemInteractor> jVar4, j<CancelReservationNewRelicUtils> jVar5, j<Gson> jVar6, j<v> jVar7, j<AuthenticationManager> jVar8) {
        return new CancelReservationPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CancelReservationPresenter newInstance(WebViewConfigProvider webViewConfigProvider, CancelReservationManager cancelReservationManager, WebAnalyticsPlugin webAnalyticsPlugin, SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, CancelReservationNewRelicUtils cancelReservationNewRelicUtils, Gson gson, v vVar, AuthenticationManager authenticationManager) {
        return new CancelReservationPresenter(webViewConfigProvider, cancelReservationManager, webAnalyticsPlugin, softDeleteItineraryItemInteractor, cancelReservationNewRelicUtils, gson, vVar, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationPresenter m105get() {
        return newInstance((WebViewConfigProvider) this.configProvider.get(), (CancelReservationManager) this.managerProvider.get(), (WebAnalyticsPlugin) this.webAnalyticsPluginProvider.get(), (SoftDeleteItineraryItemInteractor) this.softDeleteItineraryItemInteractorProvider.get(), (CancelReservationNewRelicUtils) this.cancelReservationNewRelicUtilsProvider.get(), (Gson) this.gsonProvider.get(), (v) this.reachabilityMonitorProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
