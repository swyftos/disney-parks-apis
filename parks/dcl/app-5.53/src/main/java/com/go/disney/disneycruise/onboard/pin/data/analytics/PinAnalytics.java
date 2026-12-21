package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u0013\u001a\u00020\u0007H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0007H\u0002J\b\u0010\u0016\u001a\u00020\u0007H\u0002J\u0006\u0010\u0017\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "", "onBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackProceedAction", "", "trackEnterNewPinAction", "trackDismissAction", "type", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinFlowType;", "trackBackButtonAction", "trackCreatePinBackButtonAction", "trackCreatePinDismissAction", "trackResetPinDismissAction", "trackResetPinDoneAction", "trackState", "trackPinConfirmationState", "trackCreatePinState", "trackResetPinState", "trackCreatePinConfirmationState", "trackResetPinConfirmationState", "trackResetPinLandingState", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinAnalytics {
    private final DclOnBoardAnalyticsHelper onBoardAnalyticsHelper;

    /* JADX INFO: compiled from: PinAnalytics.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PinFlowType.values().length];
            try {
                iArr[PinFlowType.AUTHENTICATION_FLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PinFlowType.RESET_FLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PinAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "onBoardAnalyticsHelper");
        this.onBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public final void trackProceedAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CREATE_PIN_CONTEXT).trackAction("Proceed");
    }

    public final void trackEnterNewPinAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_PIN_CONTEXT).trackAction(AnalyticsConstants.ENTER_NEW_PIN_ACTION);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackDismissAction(PinFlowType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            trackCreatePinDismissAction();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            trackResetPinDismissAction();
        }
    }

    public final void trackBackButtonAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_PIN_CONTEXT).trackAction("Back");
    }

    public final void trackCreatePinBackButtonAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CREATE_PIN_CONTEXT).trackAction("Back");
    }

    private final void trackCreatePinDismissAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CREATE_PIN_CONTEXT).trackAction("Dismiss");
    }

    private final void trackResetPinDismissAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_PIN_CONTEXT).trackAction("Dismiss");
    }

    public final void trackResetPinDoneAction() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_PIN_CONTEXT).trackAction(AnalyticsConstants.CREATE_PIN_DONE_ACTION);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackState(PinFlowType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            trackCreatePinState();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            trackResetPinState();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackPinConfirmationState(PinFlowType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            trackCreatePinConfirmationState();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            trackResetPinConfirmationState();
        }
    }

    private final void trackCreatePinState() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData("Selfservice.type", AnalyticsConstants.CREATE_PIN_FLOW).addContextData("Selfservice.initiated", "1").trackState(AnalyticsConstants.CREATE_PIN_STATE);
    }

    private final void trackResetPinState() {
        this.onBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.RESET_PIN_STATE);
    }

    private final void trackCreatePinConfirmationState() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData("Selfservice.type", AnalyticsConstants.CREATE_PIN_FLOW).addContextData("Selfservice.completed", "1").trackState(AnalyticsConstants.CREATE_PIN_CONFIRMATION_STATE);
    }

    private final void trackResetPinConfirmationState() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData("Selfservice.type", AnalyticsConstants.RESET_PIN_FLOW).addContextData("Selfservice.completed", "1").trackState(AnalyticsConstants.RESET_PIN_CONFIRMATION_STATE);
    }

    public final void trackResetPinLandingState() {
        this.onBoardAnalyticsHelper.newAnalytics().addContextData("Selfservice.type", AnalyticsConstants.RESET_PIN_FLOW).addContextData("Selfservice.initiated", "1").trackState(AnalyticsConstants.RESET_PIN_LANDING_STATE);
    }
}
