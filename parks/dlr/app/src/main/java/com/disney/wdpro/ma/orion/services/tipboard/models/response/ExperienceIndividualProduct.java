package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceIndividualProduct;", "", "id", "", "available", "", "statusInfo", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;", "price", "", "displayPrice", "preexistingPlan", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "enrollmentStartTime", "displayEnrollmentStartTime", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatusInfo", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPrice", "getPreexistingPlan", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "getEnrollmentStartTime", "getDisplayEnrollmentStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ProductStatusInfo;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceIndividualProduct;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceIndividualProduct {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayEnrollmentStartTime;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final String displayPrice;

    @Nullable
    private final LocalTime enrollmentStartTime;

    @Nullable
    private final String id;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final Float price;

    @Nullable
    private final ProductStatusInfo statusInfo;

    public ExperienceIndividualProduct(@Nullable String str, @Nullable Boolean bool, @Nullable ProductStatusInfo productStatusInfo, @Nullable Float f, @Nullable String str2, @Nullable Boolean bool2, @Nullable LocalTime localTime, @Nullable String str3, @Nullable LocalTime localTime2, @Nullable String str4) {
        this.id = str;
        this.available = bool;
        this.statusInfo = productStatusInfo;
        this.price = f;
        this.displayPrice = str2;
        this.preexistingPlan = bool2;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str3;
        this.enrollmentStartTime = localTime2;
        this.displayEnrollmentStartTime = str4;
    }

    public static /* synthetic */ ExperienceIndividualProduct copy$default(ExperienceIndividualProduct experienceIndividualProduct, String str, Boolean bool, ProductStatusInfo productStatusInfo, Float f, String str2, Boolean bool2, LocalTime localTime, String str3, LocalTime localTime2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceIndividualProduct.id;
        }
        if ((i & 2) != 0) {
            bool = experienceIndividualProduct.available;
        }
        if ((i & 4) != 0) {
            productStatusInfo = experienceIndividualProduct.statusInfo;
        }
        if ((i & 8) != 0) {
            f = experienceIndividualProduct.price;
        }
        if ((i & 16) != 0) {
            str2 = experienceIndividualProduct.displayPrice;
        }
        if ((i & 32) != 0) {
            bool2 = experienceIndividualProduct.preexistingPlan;
        }
        if ((i & 64) != 0) {
            localTime = experienceIndividualProduct.nextAvailableTime;
        }
        if ((i & 128) != 0) {
            str3 = experienceIndividualProduct.displayNextAvailableTime;
        }
        if ((i & 256) != 0) {
            localTime2 = experienceIndividualProduct.enrollmentStartTime;
        }
        if ((i & 512) != 0) {
            str4 = experienceIndividualProduct.displayEnrollmentStartTime;
        }
        LocalTime localTime3 = localTime2;
        String str5 = str4;
        LocalTime localTime4 = localTime;
        String str6 = str3;
        String str7 = str2;
        Boolean bool3 = bool2;
        return experienceIndividualProduct.copy(str, bool, productStatusInfo, f, str7, bool3, localTime4, str6, localTime3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProductStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @NotNull
    public final ExperienceIndividualProduct copy(@Nullable String id, @Nullable Boolean available, @Nullable ProductStatusInfo statusInfo, @Nullable Float price, @Nullable String displayPrice, @Nullable Boolean preexistingPlan, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable LocalTime enrollmentStartTime, @Nullable String displayEnrollmentStartTime) {
        return new ExperienceIndividualProduct(id, available, statusInfo, price, displayPrice, preexistingPlan, nextAvailableTime, displayNextAvailableTime, enrollmentStartTime, displayEnrollmentStartTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceIndividualProduct)) {
            return false;
        }
        ExperienceIndividualProduct experienceIndividualProduct = (ExperienceIndividualProduct) other;
        return Intrinsics.areEqual(this.id, experienceIndividualProduct.id) && Intrinsics.areEqual(this.available, experienceIndividualProduct.available) && Intrinsics.areEqual(this.statusInfo, experienceIndividualProduct.statusInfo) && Intrinsics.areEqual(this.price, experienceIndividualProduct.price) && Intrinsics.areEqual(this.displayPrice, experienceIndividualProduct.displayPrice) && Intrinsics.areEqual(this.preexistingPlan, experienceIndividualProduct.preexistingPlan) && Intrinsics.areEqual(this.nextAvailableTime, experienceIndividualProduct.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, experienceIndividualProduct.displayNextAvailableTime) && Intrinsics.areEqual(this.enrollmentStartTime, experienceIndividualProduct.enrollmentStartTime) && Intrinsics.areEqual(this.displayEnrollmentStartTime, experienceIndividualProduct.displayEnrollmentStartTime);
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
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    @Nullable
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    public final String getId() {
        return this.id;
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
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    public final ProductStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.available;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ProductStatusInfo productStatusInfo = this.statusInfo;
        int iHashCode3 = (iHashCode2 + (productStatusInfo == null ? 0 : productStatusInfo.hashCode())) * 31;
        Float f = this.price;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.displayPrice;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode7 = (iHashCode6 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str3 = this.displayNextAvailableTime;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalTime localTime2 = this.enrollmentStartTime;
        int iHashCode9 = (iHashCode8 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str4 = this.displayEnrollmentStartTime;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceIndividualProduct(id=" + this.id + ", available=" + this.available + ", statusInfo=" + this.statusInfo + ", price=" + this.price + ", displayPrice=" + this.displayPrice + ", preexistingPlan=" + this.preexistingPlan + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", enrollmentStartTime=" + this.enrollmentStartTime + ", displayEnrollmentStartTime=" + this.displayEnrollmentStartTime + ")";
    }
}
