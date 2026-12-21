package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlayRemoteConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/analytics/PlayRemoteConstants;", "", "<init>", "()V", "PLAY_ASSETS_EVENT", "", "GAME_ASSETS_REMOVE_ERROR_NAME", "GAME_ASSETS_API_ERROR_NAME", "GAME_ASSETS_ERROR_DESCRIPTION", "PLAY_ASSETS_SUCCESS_EVENT", "PLAY_ASSETS_SUCCESS_EVENT_NAME", "PLAY_ASSETS_SUCCESS_EVENT_DESCRIPTION", "PLAY_UNITY_API_EVENT", "PLAY_UNITY_API_EVENT_NAME", "PLAY_UNITY_API_ERROR_DESCRIPTION", "PLAY_INTERSTITIAL_EVENT", "PLAY_INTERSTITIAL_EVENT_NAME", "PLAY_PLAY_INTERSTITIAL_ERROR_DESCRIPTION", "PLAY_REMOTE_DESCRIPTION_KEY", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PlayRemoteConstants {
    public static final String GAME_ASSETS_API_ERROR_NAME = "gameAssetsApiError";
    public static final String GAME_ASSETS_ERROR_DESCRIPTION = "couldn't remove assets from file manager.";
    public static final String GAME_ASSETS_REMOVE_ERROR_NAME = "removeAssetsError";
    public static final PlayRemoteConstants INSTANCE = new PlayRemoteConstants();
    public static final String PLAY_ASSETS_EVENT = "playAssetsEvent";
    public static final String PLAY_ASSETS_SUCCESS_EVENT = "playAssetsEventSuccess";
    public static final String PLAY_ASSETS_SUCCESS_EVENT_DESCRIPTION = "games were downloaded";
    public static final String PLAY_ASSETS_SUCCESS_EVENT_NAME = "gameAssetsDownloaded";
    public static final String PLAY_INTERSTITIAL_EVENT = "playInterstitialEvent";
    public static final String PLAY_INTERSTITIAL_EVENT_NAME = "getGameForIdError";
    public static final String PLAY_PLAY_INTERSTITIAL_ERROR_DESCRIPTION = "error from game asset manager.";
    public static final String PLAY_REMOTE_DESCRIPTION_KEY = "description";
    public static final String PLAY_UNITY_API_ERROR_DESCRIPTION = "couldn't decode play endpoint request.";
    public static final String PLAY_UNITY_API_EVENT = "playUnityAPIEvent";
    public static final String PLAY_UNITY_API_EVENT_NAME = "playUnityAPIError";

    private PlayRemoteConstants() {
    }
}
