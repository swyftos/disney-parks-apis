package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_common.analytics;

import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_common/analytics/OrionAnalyticsChangeDetail;", "", "originalOSID", "", "originalExperienceName", "originalExperienceStartTime", "Ljava/time/LocalDateTime;", "newOSID", "newExperienceName", "newExperienceStartTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getOriginalOSID", "()Ljava/lang/String;", "getOriginalExperienceName", "getOriginalExperienceStartTime", "()Ljava/time/LocalDateTime;", "getNewOSID", "getNewExperienceName", "getNewExperienceStartTime", "()Ljava/time/LocalTime;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionAnalyticsChangeDetail {
    public static final int $stable = 8;

    @Nullable
    private final String newExperienceName;

    @Nullable
    private final LocalTime newExperienceStartTime;

    @Nullable
    private final String newOSID;

    @Nullable
    private final String originalExperienceName;

    @Nullable
    private final LocalDateTime originalExperienceStartTime;

    @Nullable
    private final String originalOSID;

    public OrionAnalyticsChangeDetail(@Nullable String str, @Nullable String str2, @Nullable LocalDateTime localDateTime, @Nullable String str3, @Nullable String str4, @Nullable LocalTime localTime) {
        this.originalOSID = str;
        this.originalExperienceName = str2;
        this.originalExperienceStartTime = localDateTime;
        this.newOSID = str3;
        this.newExperienceName = str4;
        this.newExperienceStartTime = localTime;
    }

    public static /* synthetic */ OrionAnalyticsChangeDetail copy$default(OrionAnalyticsChangeDetail orionAnalyticsChangeDetail, String str, String str2, LocalDateTime localDateTime, String str3, String str4, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionAnalyticsChangeDetail.originalOSID;
        }
        if ((i & 2) != 0) {
            str2 = orionAnalyticsChangeDetail.originalExperienceName;
        }
        if ((i & 4) != 0) {
            localDateTime = orionAnalyticsChangeDetail.originalExperienceStartTime;
        }
        if ((i & 8) != 0) {
            str3 = orionAnalyticsChangeDetail.newOSID;
        }
        if ((i & 16) != 0) {
            str4 = orionAnalyticsChangeDetail.newExperienceName;
        }
        if ((i & 32) != 0) {
            localTime = orionAnalyticsChangeDetail.newExperienceStartTime;
        }
        String str5 = str4;
        LocalTime localTime2 = localTime;
        return orionAnalyticsChangeDetail.copy(str, str2, localDateTime, str3, str5, localTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginalOSID() {
        return this.originalOSID;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOriginalExperienceName() {
        return this.originalExperienceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getOriginalExperienceStartTime() {
        return this.originalExperienceStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNewOSID() {
        return this.newOSID;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewExperienceName() {
        return this.newExperienceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getNewExperienceStartTime() {
        return this.newExperienceStartTime;
    }

    @NotNull
    public final OrionAnalyticsChangeDetail copy(@Nullable String originalOSID, @Nullable String originalExperienceName, @Nullable LocalDateTime originalExperienceStartTime, @Nullable String newOSID, @Nullable String newExperienceName, @Nullable LocalTime newExperienceStartTime) {
        return new OrionAnalyticsChangeDetail(originalOSID, originalExperienceName, originalExperienceStartTime, newOSID, newExperienceName, newExperienceStartTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionAnalyticsChangeDetail)) {
            return false;
        }
        OrionAnalyticsChangeDetail orionAnalyticsChangeDetail = (OrionAnalyticsChangeDetail) other;
        return Intrinsics.areEqual(this.originalOSID, orionAnalyticsChangeDetail.originalOSID) && Intrinsics.areEqual(this.originalExperienceName, orionAnalyticsChangeDetail.originalExperienceName) && Intrinsics.areEqual(this.originalExperienceStartTime, orionAnalyticsChangeDetail.originalExperienceStartTime) && Intrinsics.areEqual(this.newOSID, orionAnalyticsChangeDetail.newOSID) && Intrinsics.areEqual(this.newExperienceName, orionAnalyticsChangeDetail.newExperienceName) && Intrinsics.areEqual(this.newExperienceStartTime, orionAnalyticsChangeDetail.newExperienceStartTime);
    }

    @Nullable
    public final String getNewExperienceName() {
        return this.newExperienceName;
    }

    @Nullable
    public final LocalTime getNewExperienceStartTime() {
        return this.newExperienceStartTime;
    }

    @Nullable
    public final String getNewOSID() {
        return this.newOSID;
    }

    @Nullable
    public final String getOriginalExperienceName() {
        return this.originalExperienceName;
    }

    @Nullable
    public final LocalDateTime getOriginalExperienceStartTime() {
        return this.originalExperienceStartTime;
    }

    @Nullable
    public final String getOriginalOSID() {
        return this.originalOSID;
    }

    public int hashCode() {
        String str = this.originalOSID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.originalExperienceName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.originalExperienceStartTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str3 = this.newOSID;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.newExperienceName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LocalTime localTime = this.newExperienceStartTime;
        return iHashCode5 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str;
        String str2;
        DateTimeFormatter analyticsHourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern();
        LocalDateTime localDateTime = this.originalExperienceStartTime;
        if (localDateTime == null || (str = localDateTime.format(analyticsHourMinsAMPMPattern)) == null) {
            str = "";
        }
        LocalTime localTime = this.newExperienceStartTime;
        if (localTime == null || (str2 = localTime.format(analyticsHourMinsAMPMPattern)) == null) {
            str2 = "";
        }
        String str3 = this.originalOSID;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.originalExperienceName;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.newOSID;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = this.newExperienceName;
        return "Existing_" + str3 + "_" + str4 + "_" + str + ":Select_" + str5 + "_" + (str6 != null ? str6 : "") + "_" + str2;
    }
}
