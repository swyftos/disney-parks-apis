package com.go.disney.disneycruise.onboard.pin.ui.view;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinHalfViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/view/PinSuccess;", "Lcom/go/disney/disneycruise/onboard/pin/ui/view/PinHalfViewState;", "pin", "", "<init>", "(Ljava/lang/String;)V", "getPin", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PinSuccess extends PinHalfViewState {
    private final String pin;

    public static /* synthetic */ PinSuccess copy$default(PinSuccess pinSuccess, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinSuccess.pin;
        }
        return pinSuccess.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    public final PinSuccess copy(String pin) {
        return new PinSuccess(pin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PinSuccess) && Intrinsics.areEqual(this.pin, ((PinSuccess) other).pin);
    }

    public int hashCode() {
        String str = this.pin;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "PinSuccess(pin=" + this.pin + ")";
    }

    public PinSuccess(String str) {
        super(null);
        this.pin = str;
    }

    public final String getPin() {
        return this.pin;
    }
}
