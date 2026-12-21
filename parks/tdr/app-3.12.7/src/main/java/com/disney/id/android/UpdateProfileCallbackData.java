package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: UpdateProfileCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u0003\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u0003\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JT\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u0003\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0013R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u0003\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017¨\u0006-"}, d2 = {"Lcom/disney/id/android/UpdateProfileCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "Lcom/disney/id/android/Guest;", "guest", "", "", "changes", "didReauth", "<init>", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/util/Map;Ljava/lang/Boolean;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Lcom/disney/id/android/Guest;", "component4", "()Ljava/util/Map;", "component5", "()Ljava/lang/Boolean;", "copy", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/Guest;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/disney/id/android/UpdateProfileCallbackData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Lcom/disney/id/android/Guest;", "getGuest", "Ljava/util/Map;", "getChanges", "Ljava/lang/Boolean;", "getDidReauth", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class UpdateProfileCallbackData extends C2557v {
    private final Map<String, ?> changes;
    private final Boolean didReauth;
    private final OneIDError error;
    private final Guest guest;
    private final boolean success;

    public /* synthetic */ UpdateProfileCallbackData(boolean z10, OneIDError oneIDError, Guest guest, Map map, Boolean bool, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError, (i10 & 4) != 0 ? null : guest, (i10 & 8) != 0 ? null : map, (i10 & 16) != 0 ? null : bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateProfileCallbackData copy$default(UpdateProfileCallbackData updateProfileCallbackData, boolean z10, OneIDError oneIDError, Guest guest, Map map, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = updateProfileCallbackData.getSuccess();
        }
        if ((i10 & 2) != 0) {
            oneIDError = updateProfileCallbackData.getError();
        }
        if ((i10 & 4) != 0) {
            guest = updateProfileCallbackData.guest;
        }
        if ((i10 & 8) != 0) {
            map = updateProfileCallbackData.changes;
        }
        if ((i10 & 16) != 0) {
            bool = updateProfileCallbackData.didReauth;
        }
        Boolean bool2 = bool;
        Guest guest2 = guest;
        return updateProfileCallbackData.copy(z10, oneIDError, guest2, map, bool2);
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

    public final Map<String, ?> component4() {
        return this.changes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDidReauth() {
        return this.didReauth;
    }

    public final UpdateProfileCallbackData copy(boolean success, OneIDError error, Guest guest, Map<String, ?> changes, Boolean didReauth) {
        return new UpdateProfileCallbackData(success, error, guest, changes, didReauth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateProfileCallbackData)) {
            return false;
        }
        UpdateProfileCallbackData updateProfileCallbackData = (UpdateProfileCallbackData) other;
        return getSuccess() == updateProfileCallbackData.getSuccess() && C4448t.a(getError(), updateProfileCallbackData.getError()) && C4448t.a(this.guest, updateProfileCallbackData.guest) && C4448t.a(this.changes, updateProfileCallbackData.changes) && C4448t.a(this.didReauth, updateProfileCallbackData.didReauth);
    }

    public final Map<String, ?> getChanges() {
        return this.changes;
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
        Map<String, ?> map = this.changes;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.didReauth;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "UpdateProfileCallbackData(success=" + getSuccess() + ", error=" + getError() + ", guest=" + this.guest + ", changes=" + this.changes + ", didReauth=" + this.didReauth + ")";
    }

    public UpdateProfileCallbackData(boolean z10, OneIDError oneIDError, Guest guest, Map<String, ?> map, Boolean bool) {
        super(z10, oneIDError);
        this.success = z10;
        this.error = oneIDError;
        this.guest = guest;
        this.changes = map;
        this.didReauth = bool;
    }
}
