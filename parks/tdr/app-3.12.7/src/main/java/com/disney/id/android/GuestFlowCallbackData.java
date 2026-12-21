package com.disney.id.android;

import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GuestFlowCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/id/android/GuestFlowCallbackData;", "Lcom/disney/id/android/v;", "Lcom/disney/id/android/j;", "guestFlow", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(Lcom/disney/id/android/j;ZLcom/disney/id/android/OneIDError;)V", "component1", "()Lcom/disney/id/android/j;", "component2", "()Z", "component3", "()Lcom/disney/id/android/OneIDError;", "copy", "(Lcom/disney/id/android/j;ZLcom/disney/id/android/OneIDError;)Lcom/disney/id/android/GuestFlowCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/id/android/j;", "getGuestFlow", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class GuestFlowCallbackData extends C2557v {
    private final OneIDError error;
    private final EnumC2541j guestFlow;
    private final boolean success;

    public /* synthetic */ GuestFlowCallbackData(EnumC2541j enumC2541j, boolean z10, OneIDError oneIDError, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : enumC2541j, z10, (i10 & 4) != 0 ? null : oneIDError);
    }

    public static /* synthetic */ GuestFlowCallbackData copy$default(GuestFlowCallbackData guestFlowCallbackData, EnumC2541j enumC2541j, boolean z10, OneIDError oneIDError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC2541j = guestFlowCallbackData.guestFlow;
        }
        if ((i10 & 2) != 0) {
            z10 = guestFlowCallbackData.getSuccess();
        }
        if ((i10 & 4) != 0) {
            oneIDError = guestFlowCallbackData.getError();
        }
        return guestFlowCallbackData.copy(enumC2541j, z10, oneIDError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnumC2541j getGuestFlow() {
        return this.guestFlow;
    }

    public final boolean component2() {
        return getSuccess();
    }

    public final OneIDError component3() {
        return getError();
    }

    public final GuestFlowCallbackData copy(EnumC2541j guestFlow, boolean success, OneIDError error) {
        return new GuestFlowCallbackData(guestFlow, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestFlowCallbackData)) {
            return false;
        }
        GuestFlowCallbackData guestFlowCallbackData = (GuestFlowCallbackData) other;
        return this.guestFlow == guestFlowCallbackData.guestFlow && getSuccess() == guestFlowCallbackData.getSuccess() && C4448t.a(getError(), guestFlowCallbackData.getError());
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    public final EnumC2541j getGuestFlow() {
        return this.guestFlow;
    }

    @Override // com.disney.id.android.C2557v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        EnumC2541j enumC2541j = this.guestFlow;
        int iHashCode = (enumC2541j == null ? 0 : enumC2541j.hashCode()) * 31;
        boolean success = getSuccess();
        int i10 = success;
        if (success) {
            i10 = 1;
        }
        return ((iHashCode + i10) * 31) + (getError() != null ? getError().hashCode() : 0);
    }

    public String toString() {
        return "GuestFlowCallbackData(guestFlow=" + this.guestFlow + ", success=" + getSuccess() + ", error=" + getError() + ")";
    }

    public GuestFlowCallbackData(EnumC2541j enumC2541j, boolean z10, OneIDError oneIDError) {
        super(z10, oneIDError);
        this.guestFlow = enumC2541j;
        this.success = z10;
        this.error = oneIDError;
    }
}
