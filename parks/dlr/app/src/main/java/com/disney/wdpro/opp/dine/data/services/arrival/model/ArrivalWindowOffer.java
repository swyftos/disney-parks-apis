package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003Ja\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u000bHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowBaseModel;", OrionDeepLinkConstants.ID_KEY, "", "startDateTime", "endDateTime", "isLocked", "", "lockedUntil", OrionCommonAnalyticsConstants.KEY_STATUS, "earlyGracePeriod", "", "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "()Z", "getLockedUntil", "getStatus", "getEarlyGracePeriod", "()I", "getLateGracePeriod", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowOffer extends ArrivalWindowBaseModel {
    private static final long serialVersionUID = 1;
    private final int earlyGracePeriod;

    @Nullable
    private final String endDateTime;

    @NotNull
    private final String id;
    private final boolean isLocked;
    private final int lateGracePeriod;

    @Nullable
    private final String lockedUntil;

    @Nullable
    private final String startDateTime;

    @Nullable
    private final String status;
    public static final int $stable = 8;

    public ArrivalWindowOffer(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable String str4, @Nullable String str5, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
        this.id = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.isLocked = z;
        this.lockedUntil = str4;
        this.status = str5;
        this.earlyGracePeriod = i;
        this.lateGracePeriod = i2;
    }

    public static /* synthetic */ ArrivalWindowOffer copy$default(ArrivalWindowOffer arrivalWindowOffer, String str, String str2, String str3, boolean z, String str4, String str5, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = arrivalWindowOffer.id;
        }
        if ((i3 & 2) != 0) {
            str2 = arrivalWindowOffer.startDateTime;
        }
        if ((i3 & 4) != 0) {
            str3 = arrivalWindowOffer.endDateTime;
        }
        if ((i3 & 8) != 0) {
            z = arrivalWindowOffer.isLocked;
        }
        if ((i3 & 16) != 0) {
            str4 = arrivalWindowOffer.lockedUntil;
        }
        if ((i3 & 32) != 0) {
            str5 = arrivalWindowOffer.status;
        }
        if ((i3 & 64) != 0) {
            i = arrivalWindowOffer.earlyGracePeriod;
        }
        if ((i3 & 128) != 0) {
            i2 = arrivalWindowOffer.lateGracePeriod;
        }
        int i4 = i;
        int i5 = i2;
        String str6 = str4;
        String str7 = str5;
        return arrivalWindowOffer.copy(str, str2, str3, z, str6, str7, i4, i5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLockedUntil() {
        return this.lockedUntil;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final ArrivalWindowOffer copy(@NotNull String id, @Nullable String startDateTime, @Nullable String endDateTime, boolean isLocked, @Nullable String lockedUntil, @Nullable String status, int earlyGracePeriod, int lateGracePeriod) {
        Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
        return new ArrivalWindowOffer(id, startDateTime, endDateTime, isLocked, lockedUntil, status, earlyGracePeriod, lateGracePeriod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowOffer)) {
            return false;
        }
        ArrivalWindowOffer arrivalWindowOffer = (ArrivalWindowOffer) other;
        return Intrinsics.areEqual(this.id, arrivalWindowOffer.id) && Intrinsics.areEqual(this.startDateTime, arrivalWindowOffer.startDateTime) && Intrinsics.areEqual(this.endDateTime, arrivalWindowOffer.endDateTime) && this.isLocked == arrivalWindowOffer.isLocked && Intrinsics.areEqual(this.lockedUntil, arrivalWindowOffer.lockedUntil) && Intrinsics.areEqual(this.status, arrivalWindowOffer.status) && this.earlyGracePeriod == arrivalWindowOffer.earlyGracePeriod && this.lateGracePeriod == arrivalWindowOffer.lateGracePeriod;
    }

    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @Nullable
    public final String getLockedUntil() {
        return this.lockedUntil;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.startDateTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDateTime;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isLocked)) * 31;
        String str3 = this.lockedUntil;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.earlyGracePeriod)) * 31) + Integer.hashCode(this.lateGracePeriod);
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    @NotNull
    public String toString() {
        return "ArrivalWindowOffer(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", isLocked=" + this.isLocked + ", lockedUntil=" + this.lockedUntil + ", status=" + this.status + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }

    public /* synthetic */ ArrivalWindowOffer(String str, String str2, String str3, boolean z, String str4, String str5, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? false : z, str4, str5, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2);
    }
}
