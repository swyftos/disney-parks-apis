package com.disney.wdpro.ma.orion.services.ea.models.response;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibility;", "", "guestId", "", p.TYPE, "eligibleAfter", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getGuestId", "()Ljava/lang/String;", "getType", "getEligibleAfter", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestEligibility {

    @Nullable
    private final LocalDateTime eligibleAfter;

    @Nullable
    private final String guestId;

    @Nullable
    private final String type;

    public GuestEligibility(@Nullable String str, @Nullable String str2, @Nullable LocalDateTime localDateTime) {
        this.guestId = str;
        this.type = str2;
        this.eligibleAfter = localDateTime;
    }

    public static /* synthetic */ GuestEligibility copy$default(GuestEligibility guestEligibility, String str, String str2, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestEligibility.guestId;
        }
        if ((i & 2) != 0) {
            str2 = guestEligibility.type;
        }
        if ((i & 4) != 0) {
            localDateTime = guestEligibility.eligibleAfter;
        }
        return guestEligibility.copy(str, str2, localDateTime);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getEligibleAfter() {
        return this.eligibleAfter;
    }

    @NotNull
    public final GuestEligibility copy(@Nullable String guestId, @Nullable String type, @Nullable LocalDateTime eligibleAfter) {
        return new GuestEligibility(guestId, type, eligibleAfter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestEligibility)) {
            return false;
        }
        GuestEligibility guestEligibility = (GuestEligibility) other;
        return Intrinsics.areEqual(this.guestId, guestEligibility.guestId) && Intrinsics.areEqual(this.type, guestEligibility.type) && Intrinsics.areEqual(this.eligibleAfter, guestEligibility.eligibleAfter);
    }

    @Nullable
    public final LocalDateTime getEligibleAfter() {
        return this.eligibleAfter;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.eligibleAfter;
        return iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestEligibility(guestId=" + this.guestId + ", type=" + this.type + ", eligibleAfter=" + this.eligibleAfter + ")";
    }
}
