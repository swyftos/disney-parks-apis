package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PartySelectRequestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "", "guestQuantity", "", "<init>", "(I)V", "getGuestQuantity", "()I", "setGuestQuantity", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PartySelectRequestBody {
    private int guestQuantity;

    public PartySelectRequestBody() {
        this(0, 1, null);
    }

    public static /* synthetic */ PartySelectRequestBody copy$default(PartySelectRequestBody partySelectRequestBody, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = partySelectRequestBody.guestQuantity;
        }
        return partySelectRequestBody.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGuestQuantity() {
        return this.guestQuantity;
    }

    public final PartySelectRequestBody copy(int guestQuantity) {
        return new PartySelectRequestBody(guestQuantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartySelectRequestBody) && this.guestQuantity == ((PartySelectRequestBody) other).guestQuantity;
    }

    public int hashCode() {
        return Integer.hashCode(this.guestQuantity);
    }

    public String toString() {
        return "PartySelectRequestBody(guestQuantity=" + this.guestQuantity + ")";
    }

    public PartySelectRequestBody(int i) {
        this.guestQuantity = i;
    }

    public /* synthetic */ PartySelectRequestBody(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final int getGuestQuantity() {
        return this.guestQuantity;
    }

    public final void setGuestQuantity(int i) {
        this.guestQuantity = i;
    }
}
