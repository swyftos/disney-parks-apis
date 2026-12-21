package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransactionalPin.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/TransactionalPin;", "", "pin", "", "<init>", "(Ljava/lang/String;)V", "getPin", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TransactionalPin {
    public static final String ACTIVE = "active";
    public static final String NOT_CREATED = "notcreated";
    public static final String NOT_FOUND = "notfound";
    public static final String RESET = "reset";

    @SerializedName("pin")
    private final String pin;

    public static /* synthetic */ TransactionalPin copy$default(TransactionalPin transactionalPin, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transactionalPin.pin;
        }
        return transactionalPin.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    public final TransactionalPin copy(String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        return new TransactionalPin(pin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TransactionalPin) && Intrinsics.areEqual(this.pin, ((TransactionalPin) other).pin);
    }

    public int hashCode() {
        return this.pin.hashCode();
    }

    public String toString() {
        return "TransactionalPin(pin=" + this.pin + ")";
    }

    public TransactionalPin(String str) {
        Intrinsics.checkNotNullParameter(str, "pin");
        this.pin = str;
    }

    public final String getPin() {
        return this.pin;
    }
}
