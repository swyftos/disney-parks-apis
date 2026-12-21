package com.go.disney.disneycruise.onboard.app.state;

import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageStateCalculator {
    private final NetworkConnectionHelper networkConnectionHelper;
    private final VoyageShipData voyageShipData;

    public VoyageStateCalculator(VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper) {
        this.voyageShipData = voyageShipData;
        this.networkConnectionHelper = networkConnectionHelper;
    }

    public AppVoyageState calculateNextState(AppVoyageState currentState) {
        boolean zIsValid = OnBoardDateUtils.isValid(this.voyageShipData.getEmbarkationDate(), this.voyageShipData.getDebarkationDate());
        boolean zIsConnectedToShipNetwork = this.networkConnectionHelper.isConnectedToShipNetwork();
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$app$state$AppVoyageState[currentState.ordinal()];
        if (i == 2) {
            if (zIsValid) {
                return AppVoyageState.IN_VOYAGE;
            }
            if (!zIsConnectedToShipNetwork) {
                return AppVoyageState.PRE_VOYAGE;
            }
            return AppVoyageState.ROLLOVER;
        }
        if (i == 3) {
            if (zIsValid) {
                return AppVoyageState.IN_VOYAGE;
            }
            return AppVoyageState.POST_VOYAGE;
        }
        if (i == 4) {
            return AppVoyageState.PRE_VOYAGE;
        }
        if (zIsConnectedToShipNetwork) {
            return AppVoyageState.ROLLOVER;
        }
        return AppVoyageState.PRE_VOYAGE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator$1, reason: invalid class name */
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
}
