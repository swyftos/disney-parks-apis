package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003Jb\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceFlexProduct;", "", "available", "", "preexistingPlan", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "", "enrollmentStartTime", "displayEnrollmentStartTime", "statusInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductStatusInfo;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductStatusInfo;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPreexistingPlan", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "()Ljava/lang/String;", "getEnrollmentStartTime", "getDisplayEnrollmentStartTime", "getStatusInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductStatusInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductStatusInfo;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceFlexProduct;", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceFlexProduct {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayEnrollmentStartTime;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final String enrollmentStartTime;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final ProductStatusInfo statusInfo;

    public ExperienceFlexProduct(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable LocalTime localTime, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ProductStatusInfo productStatusInfo) {
        this.available = bool;
        this.preexistingPlan = bool2;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str;
        this.enrollmentStartTime = str2;
        this.displayEnrollmentStartTime = str3;
        this.statusInfo = productStatusInfo;
    }

    public static /* synthetic */ ExperienceFlexProduct copy$default(ExperienceFlexProduct experienceFlexProduct, Boolean bool, Boolean bool2, LocalTime localTime, String str, String str2, String str3, ProductStatusInfo productStatusInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = experienceFlexProduct.available;
        }
        if ((i & 2) != 0) {
            bool2 = experienceFlexProduct.preexistingPlan;
        }
        if ((i & 4) != 0) {
            localTime = experienceFlexProduct.nextAvailableTime;
        }
        if ((i & 8) != 0) {
            str = experienceFlexProduct.displayNextAvailableTime;
        }
        if ((i & 16) != 0) {
            str2 = experienceFlexProduct.enrollmentStartTime;
        }
        if ((i & 32) != 0) {
            str3 = experienceFlexProduct.displayEnrollmentStartTime;
        }
        if ((i & 64) != 0) {
            productStatusInfo = experienceFlexProduct.statusInfo;
        }
        String str4 = str3;
        ProductStatusInfo productStatusInfo2 = productStatusInfo;
        String str5 = str2;
        LocalTime localTime2 = localTime;
        return experienceFlexProduct.copy(bool, bool2, localTime2, str, str5, str4, productStatusInfo2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ProductStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    @NotNull
    public final ExperienceFlexProduct copy(@Nullable Boolean available, @Nullable Boolean preexistingPlan, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable String enrollmentStartTime, @Nullable String displayEnrollmentStartTime, @Nullable ProductStatusInfo statusInfo) {
        return new ExperienceFlexProduct(available, preexistingPlan, nextAvailableTime, displayNextAvailableTime, enrollmentStartTime, displayEnrollmentStartTime, statusInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceFlexProduct)) {
            return false;
        }
        ExperienceFlexProduct experienceFlexProduct = (ExperienceFlexProduct) other;
        return Intrinsics.areEqual(this.available, experienceFlexProduct.available) && Intrinsics.areEqual(this.preexistingPlan, experienceFlexProduct.preexistingPlan) && Intrinsics.areEqual(this.nextAvailableTime, experienceFlexProduct.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, experienceFlexProduct.displayNextAvailableTime) && Intrinsics.areEqual(this.enrollmentStartTime, experienceFlexProduct.enrollmentStartTime) && Intrinsics.areEqual(this.displayEnrollmentStartTime, experienceFlexProduct.displayEnrollmentStartTime) && Intrinsics.areEqual(this.statusInfo, experienceFlexProduct.statusInfo);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final String getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final ProductStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enrollmentStartTime;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayEnrollmentStartTime;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ProductStatusInfo productStatusInfo = this.statusInfo;
        return iHashCode6 + (productStatusInfo != null ? productStatusInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceFlexProduct(available=" + this.available + ", preexistingPlan=" + this.preexistingPlan + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", enrollmentStartTime=" + this.enrollmentStartTime + ", displayEnrollmentStartTime=" + this.displayEnrollmentStartTime + ", statusInfo=" + this.statusInfo + ")";
    }
}
