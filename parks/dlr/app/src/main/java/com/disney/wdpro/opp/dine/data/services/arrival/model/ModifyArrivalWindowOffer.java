package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowOffer;", "Ljava/io/Serializable;", OrionDeepLinkConstants.ID_KEY, "", "startDateTime", "endDateTime", OrionCommonAnalyticsConstants.KEY_STATUS, "earlyGracePeriod", "", "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getStatus", "getEarlyGracePeriod", "()I", "getLateGracePeriod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModifyArrivalWindowOffer implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;
    private final int earlyGracePeriod;

    @Nullable
    private final String endDateTime;

    @NotNull
    private final String id;
    private final int lateGracePeriod;

    @Nullable
    private final String startDateTime;

    @Nullable
    private final String status;

    public ModifyArrivalWindowOffer(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
        this.id = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.status = str4;
        this.earlyGracePeriod = i;
        this.lateGracePeriod = i2;
    }

    public static /* synthetic */ ModifyArrivalWindowOffer copy$default(ModifyArrivalWindowOffer modifyArrivalWindowOffer, String str, String str2, String str3, String str4, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = modifyArrivalWindowOffer.id;
        }
        if ((i3 & 2) != 0) {
            str2 = modifyArrivalWindowOffer.startDateTime;
        }
        if ((i3 & 4) != 0) {
            str3 = modifyArrivalWindowOffer.endDateTime;
        }
        if ((i3 & 8) != 0) {
            str4 = modifyArrivalWindowOffer.status;
        }
        if ((i3 & 16) != 0) {
            i = modifyArrivalWindowOffer.earlyGracePeriod;
        }
        if ((i3 & 32) != 0) {
            i2 = modifyArrivalWindowOffer.lateGracePeriod;
        }
        int i4 = i;
        int i5 = i2;
        return modifyArrivalWindowOffer.copy(str, str2, str3, str4, i4, i5);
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

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final ModifyArrivalWindowOffer copy(@NotNull String id, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable String status, int earlyGracePeriod, int lateGracePeriod) {
        Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
        return new ModifyArrivalWindowOffer(id, startDateTime, endDateTime, status, earlyGracePeriod, lateGracePeriod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifyArrivalWindowOffer)) {
            return false;
        }
        ModifyArrivalWindowOffer modifyArrivalWindowOffer = (ModifyArrivalWindowOffer) other;
        return Intrinsics.areEqual(this.id, modifyArrivalWindowOffer.id) && Intrinsics.areEqual(this.startDateTime, modifyArrivalWindowOffer.startDateTime) && Intrinsics.areEqual(this.endDateTime, modifyArrivalWindowOffer.endDateTime) && Intrinsics.areEqual(this.status, modifyArrivalWindowOffer.status) && this.earlyGracePeriod == modifyArrivalWindowOffer.earlyGracePeriod && this.lateGracePeriod == modifyArrivalWindowOffer.lateGracePeriod;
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
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.earlyGracePeriod)) * 31) + Integer.hashCode(this.lateGracePeriod);
    }

    @NotNull
    public String toString() {
        return "ModifyArrivalWindowOffer(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", status=" + this.status + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }

    public /* synthetic */ ModifyArrivalWindowOffer(String str, String str2, String str3, String str4, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2);
    }
}
