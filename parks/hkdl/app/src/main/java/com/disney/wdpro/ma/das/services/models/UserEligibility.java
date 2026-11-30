package com.disney.wdpro.ma.das.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/UserEligibility;", "", "eligible", "", "parkId", "", "<init>", "(ZLjava/lang/String;)V", "getEligible", "()Z", "getParkId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserEligibility {
    private final boolean eligible;
    private final String parkId;

    public UserEligibility(boolean z, String str) {
        this.eligible = z;
        this.parkId = str;
    }

    public static /* synthetic */ UserEligibility copy$default(UserEligibility userEligibility, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = userEligibility.eligible;
        }
        if ((i & 2) != 0) {
            str = userEligibility.parkId;
        }
        return userEligibility.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEligible() {
        return this.eligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    public final UserEligibility copy(boolean eligible, String parkId) {
        return new UserEligibility(eligible, parkId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEligibility)) {
            return false;
        }
        UserEligibility userEligibility = (UserEligibility) other;
        return this.eligible == userEligibility.eligible && Intrinsics.areEqual(this.parkId, userEligibility.parkId);
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eligible) * 31;
        String str = this.parkId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UserEligibility(eligible=" + this.eligible + ", parkId=" + this.parkId + ")";
    }
}
