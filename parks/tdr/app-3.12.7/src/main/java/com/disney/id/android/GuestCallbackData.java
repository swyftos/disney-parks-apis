package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GuestCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\\\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b/\u0010\u0016¨\u00060"}, d2 = {"Lcom/disney/id/android/GuestCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "Lcom/disney/id/android/Guest;", "guest", "accountCreated", "", "", "ppus", "didReauth", "<init>", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Lcom/disney/id/android/Guest;", "component4", "()Ljava/lang/Boolean;", "component5", "()Ljava/util/List;", "component6", "copy", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/id/android/GuestCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Lcom/disney/id/android/Guest;", "getGuest", "Ljava/lang/Boolean;", "getAccountCreated", "Ljava/util/List;", "getPpus", "getDidReauth", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class GuestCallbackData extends C2557v {
    private final Boolean accountCreated;
    private final Boolean didReauth;
    private final OneIDError error;
    private final Guest guest;
    private final List<Object> ppus;
    private final boolean success;

    public /* synthetic */ GuestCallbackData(boolean z10, OneIDError oneIDError, Guest guest, Boolean bool, List list, Boolean bool2, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError, (i10 & 4) != 0 ? null : guest, (i10 & 8) != 0 ? Boolean.FALSE : bool, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? Boolean.FALSE : bool2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestCallbackData copy$default(GuestCallbackData guestCallbackData, boolean z10, OneIDError oneIDError, Guest guest, Boolean bool, List list, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = guestCallbackData.getSuccess();
        }
        if ((i10 & 2) != 0) {
            oneIDError = guestCallbackData.getError();
        }
        if ((i10 & 4) != 0) {
            guest = guestCallbackData.guest;
        }
        if ((i10 & 8) != 0) {
            bool = guestCallbackData.accountCreated;
        }
        if ((i10 & 16) != 0) {
            list = guestCallbackData.ppus;
        }
        if ((i10 & 32) != 0) {
            bool2 = guestCallbackData.didReauth;
        }
        List list2 = list;
        Boolean bool3 = bool2;
        return guestCallbackData.copy(z10, oneIDError, guest, bool, list2, bool3);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAccountCreated() {
        return this.accountCreated;
    }

    public final List<Object> component5() {
        return this.ppus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getDidReauth() {
        return this.didReauth;
    }

    public final GuestCallbackData copy(boolean success, OneIDError error, Guest guest, Boolean accountCreated, List<Object> ppus, Boolean didReauth) {
        return new GuestCallbackData(success, error, guest, accountCreated, ppus, didReauth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestCallbackData)) {
            return false;
        }
        GuestCallbackData guestCallbackData = (GuestCallbackData) other;
        return getSuccess() == guestCallbackData.getSuccess() && C4448t.a(getError(), guestCallbackData.getError()) && C4448t.a(this.guest, guestCallbackData.guest) && C4448t.a(this.accountCreated, guestCallbackData.accountCreated) && C4448t.a(this.ppus, guestCallbackData.ppus) && C4448t.a(this.didReauth, guestCallbackData.didReauth);
    }

    public final Boolean getAccountCreated() {
        return this.accountCreated;
    }

    public final Boolean getDidReauth() {
        return this.didReauth;
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    public final Guest getGuest() {
        return this.guest;
    }

    public final List<Object> getPpus() {
        return this.ppus;
    }

    @Override // com.disney.id.android.C2557v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        boolean success = getSuccess();
        int i10 = success;
        if (success) {
            i10 = 1;
        }
        int iHashCode = ((i10 * 31) + (getError() == null ? 0 : getError().hashCode())) * 31;
        Guest guest = this.guest;
        int iHashCode2 = (iHashCode + (guest == null ? 0 : guest.hashCode())) * 31;
        Boolean bool = this.accountCreated;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Object> list = this.ppus;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.didReauth;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "GuestCallbackData(success=" + getSuccess() + ", error=" + getError() + ", guest=" + this.guest + ", accountCreated=" + this.accountCreated + ", ppus=" + this.ppus + ", didReauth=" + this.didReauth + ")";
    }

    public GuestCallbackData(boolean z10, OneIDError oneIDError, Guest guest, Boolean bool, List<Object> list, Boolean bool2) {
        super(z10, oneIDError);
        this.success = z10;
        this.error = oneIDError;
        this.guest = guest;
        this.accountCreated = bool;
        this.ppus = list;
        this.didReauth = bool2;
    }
}
