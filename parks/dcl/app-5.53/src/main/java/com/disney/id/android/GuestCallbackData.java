package com.disney.id.android;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\\\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b/\u0010\u0016¨\u00060"}, d2 = {"Lcom/disney/id/android/GuestCallbackData;", "Lcom/disney/id/android/OneIDCallbackData;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "Lcom/disney/id/android/Guest;", "guest", "accountCreated", "", "", "ppus", "didReauth", "<init>", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Lcom/disney/id/android/Guest;", "component4", "()Ljava/lang/Boolean;", "component5", "()Ljava/util/List;", "component6", "copy", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/id/android/GuestCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Lcom/disney/id/android/Guest;", "getGuest", "Ljava/lang/Boolean;", "getAccountCreated", "Ljava/util/List;", "getPpus", "getDidReauth", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestCallbackData extends OneIDCallbackData {
    private final Boolean accountCreated;
    private final Boolean didReauth;
    private final OneIDError error;
    private final Guest guest;
    private final List<Object> ppus;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestCallbackData copy$default(GuestCallbackData guestCallbackData, boolean z, OneIDError oneIDError, Guest guest, Boolean bool, List list, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = guestCallbackData.success;
        }
        if ((i & 2) != 0) {
            oneIDError = guestCallbackData.error;
        }
        if ((i & 4) != 0) {
            guest = guestCallbackData.guest;
        }
        if ((i & 8) != 0) {
            bool = guestCallbackData.accountCreated;
        }
        if ((i & 16) != 0) {
            list = guestCallbackData.ppus;
        }
        if ((i & 32) != 0) {
            bool2 = guestCallbackData.didReauth;
        }
        List list2 = list;
        Boolean bool3 = bool2;
        return guestCallbackData.copy(z, oneIDError, guest, bool, list2, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OneIDError getError() {
        return this.error;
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
        return this.success == guestCallbackData.success && Intrinsics.areEqual(this.error, guestCallbackData.error) && Intrinsics.areEqual(this.guest, guestCallbackData.guest) && Intrinsics.areEqual(this.accountCreated, guestCallbackData.accountCreated) && Intrinsics.areEqual(this.ppus, guestCallbackData.ppus) && Intrinsics.areEqual(this.didReauth, guestCallbackData.didReauth);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        OneIDError oneIDError = this.error;
        int iHashCode2 = (iHashCode + (oneIDError == null ? 0 : oneIDError.hashCode())) * 31;
        Guest guest = this.guest;
        int iHashCode3 = (iHashCode2 + (guest == null ? 0 : guest.hashCode())) * 31;
        Boolean bool = this.accountCreated;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Object> list = this.ppus;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.didReauth;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "GuestCallbackData(success=" + this.success + ", error=" + this.error + ", guest=" + this.guest + ", accountCreated=" + this.accountCreated + ", ppus=" + this.ppus + ", didReauth=" + this.didReauth + ")";
    }

    @Override // com.disney.id.android.OneIDCallbackData
    public boolean getSuccess() {
        return this.success;
    }

    @Override // com.disney.id.android.OneIDCallbackData
    public OneIDError getError() {
        return this.error;
    }

    public final Guest getGuest() {
        return this.guest;
    }

    public /* synthetic */ GuestCallbackData(boolean z, OneIDError oneIDError, Guest guest, Boolean bool, List list, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : oneIDError, (i & 4) != 0 ? null : guest, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? null : list, (i & 32) != 0 ? Boolean.FALSE : bool2);
    }

    public final Boolean getAccountCreated() {
        return this.accountCreated;
    }

    public final List<Object> getPpus() {
        return this.ppus;
    }

    public final Boolean getDidReauth() {
        return this.didReauth;
    }

    public GuestCallbackData(boolean z, OneIDError oneIDError, Guest guest, Boolean bool, List<Object> list, Boolean bool2) {
        super(z, oneIDError);
        this.success = z;
        this.error = oneIDError;
        this.guest = guest;
        this.accountCreated = bool;
        this.ppus = list;
        this.didReauth = bool2;
    }
}
