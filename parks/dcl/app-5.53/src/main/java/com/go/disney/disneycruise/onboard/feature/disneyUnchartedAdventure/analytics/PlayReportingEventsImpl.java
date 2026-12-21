package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayReportingEventsImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/analytics/PlayReportingEventsImpl;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "assetsRemoveError", "", PlayRemoteConstants.GAME_ASSETS_API_ERROR_NAME, AnalyticsConstants.WEB_FLOW_ERROR, "", PlayRemoteConstants.PLAY_ASSETS_SUCCESS_EVENT, PlayRemoteConstants.PLAY_UNITY_API_EVENT, PlayRemoteConstants.PLAY_INTERSTITIAL_EVENT, "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PlayReportingEventsImpl implements PlayReportingEvents {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public PlayReportingEventsImpl(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public void assetsRemoveError() {
        this.appMetricsHelper.recordCustomEvent(PlayRemoteConstants.PLAY_ASSETS_EVENT, PlayRemoteConstants.GAME_ASSETS_REMOVE_ERROR_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("errorDescription", PlayRemoteConstants.GAME_ASSETS_ERROR_DESCRIPTION)}));
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents
    public void gameAssetsApiError(String error) {
        Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
        this.appMetricsHelper.recordCustomEvent(PlayRemoteConstants.PLAY_ASSETS_EVENT, PlayRemoteConstants.GAME_ASSETS_API_ERROR_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("errorDescription", error)}));
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents
    public void playAssetsEventSuccess() {
        this.appMetricsHelper.recordCustomEvent(PlayRemoteConstants.PLAY_ASSETS_SUCCESS_EVENT, PlayRemoteConstants.PLAY_ASSETS_SUCCESS_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("description", PlayRemoteConstants.PLAY_ASSETS_SUCCESS_EVENT_DESCRIPTION)}));
    }

    public void playUnityAPIEvent() {
        this.appMetricsHelper.recordCustomEvent(PlayRemoteConstants.PLAY_UNITY_API_EVENT, PlayRemoteConstants.PLAY_UNITY_API_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("errorDescription", PlayRemoteConstants.PLAY_UNITY_API_ERROR_DESCRIPTION)}));
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents
    public void playInterstitialEvent() {
        this.appMetricsHelper.recordCustomEvent(PlayRemoteConstants.PLAY_INTERSTITIAL_EVENT, PlayRemoteConstants.PLAY_INTERSTITIAL_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("errorDescription", PlayRemoteConstants.PLAY_PLAY_INTERSTITIAL_ERROR_DESCRIPTION)}));
    }
}
