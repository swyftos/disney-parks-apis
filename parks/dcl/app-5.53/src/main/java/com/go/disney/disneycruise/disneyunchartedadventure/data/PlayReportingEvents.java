package com.go.disney.disneycruise.disneyunchartedadventure.data;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayRemoteConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlayReportingEvents.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;", "", "", AnalyticsConstants.WEB_FLOW_ERROR, "", PlayRemoteConstants.GAME_ASSETS_API_ERROR_NAME, "(Ljava/lang/String;)V", PlayRemoteConstants.PLAY_ASSETS_SUCCESS_EVENT, "()V", PlayRemoteConstants.PLAY_INTERSTITIAL_EVENT, "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface PlayReportingEvents {
    void gameAssetsApiError(String error);

    void playAssetsEventSuccess();

    void playInterstitialEvent();
}
