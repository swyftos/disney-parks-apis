package com.go.disney.disneycruise.onboard.pin.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PinHalfStackErrorState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/model/PinHalfStackErrorState;", "", "pin", "", "<init>", "(Ljava/lang/String;)V", "getPin", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/ForbiddenError;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/InternalServerError;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/LockedError;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/NotFoundError;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/UnknownError;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class PinHalfStackErrorState {
    private final String pin;

    public /* synthetic */ PinHalfStackErrorState(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private PinHalfStackErrorState(String str) {
        this.pin = str;
    }

    public String getPin() {
        return this.pin;
    }
}
