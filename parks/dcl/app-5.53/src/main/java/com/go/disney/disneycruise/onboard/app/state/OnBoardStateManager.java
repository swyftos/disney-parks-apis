package com.go.disney.disneycruise.onboard.app.state;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class OnBoardStateManager {
    public static final String PREFS_FILE_NAME = "onBoardStateManager";
    private static final String PREFS_KEY_STATE = "state";
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private final SharedPreferences prefs;
    private final VoyageShipData voyageShipData;

    public OnBoardStateManager(NetworkConnectionHelper networkConnectionHelper, VoyageShipData voyageShipData, SharedPreferences prefs, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.networkConnectionHelper = networkConnectionHelper;
        this.voyageShipData = voyageShipData;
        this.prefs = prefs;
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public AppVoyageState getState() {
        return AppVoyageState.values()[this.prefs.getInt("state", AppVoyageState.PRE_VOYAGE.ordinal())];
    }

    public void setState(AppVoyageState state) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("state", state.ordinal());
        editorEdit.apply();
        this.onBoardMetricsAnalyticsHelper.setVoyageStateAttr(state);
        this.dclOnBoardAnalyticsHelper.setAppState(state);
    }

    public void setDefaultState() {
        setState(AppVoyageState.PRE_VOYAGE);
    }

    public AppVoyageState calculateNextState() {
        AppVoyageState appVoyageState;
        AppVoyageState state = getState();
        boolean zIsConnectedToShipNetwork = this.networkConnectionHelper.isConnectedToShipNetwork();
        boolean zIsValid = OnBoardDateUtils.isValid(this.voyageShipData.getEmbarkationDate(), this.voyageShipData.getDebarkationDate());
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState[state.ordinal()];
        if (i != 2) {
            if (i != 3) {
                appVoyageState = (i == 4 || !zIsConnectedToShipNetwork) ? AppVoyageState.PRE_VOYAGE : AppVoyageState.ROLLOVER;
            } else {
                appVoyageState = zIsValid ? AppVoyageState.IN_VOYAGE : AppVoyageState.POST_VOYAGE;
            }
        } else if (zIsValid) {
            appVoyageState = AppVoyageState.IN_VOYAGE;
        } else if (!zIsConnectedToShipNetwork) {
            appVoyageState = AppVoyageState.PRE_VOYAGE;
        } else {
            appVoyageState = AppVoyageState.ROLLOVER;
        }
        setState(appVoyageState);
        return appVoyageState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.app.state.OnBoardStateManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState;

        static {
            int[] iArr = new int[AppVoyageState.values().length];
            $SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState = iArr;
            try {
                iArr[AppVoyageState.PRE_VOYAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState[AppVoyageState.ROLLOVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState[AppVoyageState.IN_VOYAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState[AppVoyageState.POST_VOYAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public boolean isStatePreVoyage() {
        return getState() == AppVoyageState.PRE_VOYAGE;
    }

    public boolean isStateRollover() {
        return getState() == AppVoyageState.ROLLOVER;
    }

    public boolean isStateInVoyage() {
        return getState() == AppVoyageState.IN_VOYAGE;
    }

    public boolean isStatePostVoyage() {
        return getState() == AppVoyageState.POST_VOYAGE;
    }
}
