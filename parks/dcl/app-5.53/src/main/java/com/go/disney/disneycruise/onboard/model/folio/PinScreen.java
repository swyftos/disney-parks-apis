package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;", "", "labels", "Lcom/go/disney/disneycruise/onboard/model/folio/Labels;", "buttons", "Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenButtons;", "stateAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "dismissAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Labels;Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenButtons;Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "getLabels", "()Lcom/go/disney/disneycruise/onboard/model/folio/Labels;", "setLabels", "(Lcom/go/disney/disneycruise/onboard/model/folio/Labels;)V", "getButtons", "()Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenButtons;", "setButtons", "(Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenButtons;)V", "getStateAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "setStateAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;)V", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "setDismissAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PinScreen {
    private PinScreenButtons buttons;
    private DismissAnalytics dismissAnalytics;
    private Labels labels;
    private StateAnalytics stateAnalytics;

    public PinScreen() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PinScreen copy$default(PinScreen pinScreen, Labels labels, PinScreenButtons pinScreenButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            labels = pinScreen.labels;
        }
        if ((i & 2) != 0) {
            pinScreenButtons = pinScreen.buttons;
        }
        if ((i & 4) != 0) {
            stateAnalytics = pinScreen.stateAnalytics;
        }
        if ((i & 8) != 0) {
            dismissAnalytics = pinScreen.dismissAnalytics;
        }
        return pinScreen.copy(labels, pinScreenButtons, stateAnalytics, dismissAnalytics);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Labels getLabels() {
        return this.labels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PinScreenButtons getButtons() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final PinScreen copy(Labels labels, PinScreenButtons buttons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        return new PinScreen(labels, buttons, stateAnalytics, dismissAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinScreen)) {
            return false;
        }
        PinScreen pinScreen = (PinScreen) other;
        return Intrinsics.areEqual(this.labels, pinScreen.labels) && Intrinsics.areEqual(this.buttons, pinScreen.buttons) && Intrinsics.areEqual(this.stateAnalytics, pinScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, pinScreen.dismissAnalytics);
    }

    public int hashCode() {
        Labels labels = this.labels;
        int iHashCode = (labels == null ? 0 : labels.hashCode()) * 31;
        PinScreenButtons pinScreenButtons = this.buttons;
        int iHashCode2 = (iHashCode + (pinScreenButtons == null ? 0 : pinScreenButtons.hashCode())) * 31;
        StateAnalytics stateAnalytics = this.stateAnalytics;
        int iHashCode3 = (iHashCode2 + (stateAnalytics == null ? 0 : stateAnalytics.hashCode())) * 31;
        DismissAnalytics dismissAnalytics = this.dismissAnalytics;
        return iHashCode3 + (dismissAnalytics != null ? dismissAnalytics.hashCode() : 0);
    }

    public String toString() {
        return "PinScreen(labels=" + this.labels + ", buttons=" + this.buttons + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }

    public PinScreen(Labels labels, PinScreenButtons pinScreenButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        this.labels = labels;
        this.buttons = pinScreenButtons;
        this.stateAnalytics = stateAnalytics;
        this.dismissAnalytics = dismissAnalytics;
    }

    public /* synthetic */ PinScreen(Labels labels, PinScreenButtons pinScreenButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : labels, (i & 2) != 0 ? null : pinScreenButtons, (i & 4) != 0 ? null : stateAnalytics, (i & 8) != 0 ? null : dismissAnalytics);
    }

    public final Labels getLabels() {
        return this.labels;
    }

    public final void setLabels(Labels labels) {
        this.labels = labels;
    }

    public final PinScreenButtons getButtons() {
        return this.buttons;
    }

    public final void setButtons(PinScreenButtons pinScreenButtons) {
        this.buttons = pinScreenButtons;
    }

    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final void setStateAnalytics(StateAnalytics stateAnalytics) {
        this.stateAnalytics = stateAnalytics;
    }

    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final void setDismissAnalytics(DismissAnalytics dismissAnalytics) {
        this.dismissAnalytics = dismissAnalytics;
    }
}
