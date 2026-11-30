package com.disney.wdpro.ma.das.domain.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.google.android.gms.vision.barcode.Barcode;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Ja\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "entitlementId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, "facilityType", "validOn", "Ljava/time/LocalDate;", "redeemPeriod", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", "type", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailType;", "guests", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "experienceEndsBeforeParkClose", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailType;Ljava/util/List;Z)V", "getEntitlementId", "()Ljava/lang/String;", "getFacilityId", "getFacilityType", "getValidOn", "()Ljava/time/LocalDate;", "getRedeemPeriod", "()Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", "getType", "()Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailType;", "getGuests", "()Ljava/util/List;", "getExperienceEndsBeforeParkClose", "()Z", "canCancel", "getCanCancel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasEntitlementDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasEntitlementDetail.kt\ncom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1761#2,3:83\n*S KotlinDebug\n*F\n+ 1 DasEntitlementDetail.kt\ncom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail\n*L\n24#1:83,3\n*E\n"})
public final /* data */ class DasEntitlementDetail {

    @NotNull
    private final String entitlementId;
    private final boolean experienceEndsBeforeParkClose;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityType;

    @NotNull
    private final List<DasEntitlementDetailGuest> guests;

    @NotNull
    private final DasRedeemPeriod redeemPeriod;

    @NotNull
    private final DasEntitlementDetailType type;

    @Nullable
    private final LocalDate validOn;

    public DasEntitlementDetail(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable LocalDate localDate, @NotNull DasRedeemPeriod dasRedeemPeriod, @NotNull DasEntitlementDetailType dasEntitlementDetailType, @NotNull List<DasEntitlementDetailGuest> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "entitlementId");
        Intrinsics.checkNotNullParameter(str2, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID);
        Intrinsics.checkNotNullParameter(str3, "facilityType");
        Intrinsics.checkNotNullParameter(dasRedeemPeriod, "redeemPeriod");
        Intrinsics.checkNotNullParameter(dasEntitlementDetailType, "type");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.entitlementId = str;
        this.facilityId = str2;
        this.facilityType = str3;
        this.validOn = localDate;
        this.redeemPeriod = dasRedeemPeriod;
        this.type = dasEntitlementDetailType;
        this.guests = list;
        this.experienceEndsBeforeParkClose = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasEntitlementDetail copy$default(DasEntitlementDetail dasEntitlementDetail, String str, String str2, String str3, LocalDate localDate, DasRedeemPeriod dasRedeemPeriod, DasEntitlementDetailType dasEntitlementDetailType, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasEntitlementDetail.entitlementId;
        }
        if ((i & 2) != 0) {
            str2 = dasEntitlementDetail.facilityId;
        }
        if ((i & 4) != 0) {
            str3 = dasEntitlementDetail.facilityType;
        }
        if ((i & 8) != 0) {
            localDate = dasEntitlementDetail.validOn;
        }
        if ((i & 16) != 0) {
            dasRedeemPeriod = dasEntitlementDetail.redeemPeriod;
        }
        if ((i & 32) != 0) {
            dasEntitlementDetailType = dasEntitlementDetail.type;
        }
        if ((i & 64) != 0) {
            list = dasEntitlementDetail.guests;
        }
        if ((i & Barcode.ITF) != 0) {
            z = dasEntitlementDetail.experienceEndsBeforeParkClose;
        }
        List list2 = list;
        boolean z2 = z;
        DasRedeemPeriod dasRedeemPeriod2 = dasRedeemPeriod;
        DasEntitlementDetailType dasEntitlementDetailType2 = dasEntitlementDetailType;
        return dasEntitlementDetail.copy(str, str2, str3, localDate, dasRedeemPeriod2, dasEntitlementDetailType2, list2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getValidOn() {
        return this.validOn;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DasRedeemPeriod getRedeemPeriod() {
        return this.redeemPeriod;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DasEntitlementDetailType getType() {
        return this.type;
    }

    @NotNull
    public final List<DasEntitlementDetailGuest> component7() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final DasEntitlementDetail copy(@NotNull String entitlementId, @NotNull String facilityId, @NotNull String facilityType, @Nullable LocalDate validOn, @NotNull DasRedeemPeriod redeemPeriod, @NotNull DasEntitlementDetailType type, @NotNull List<DasEntitlementDetailGuest> guests, boolean experienceEndsBeforeParkClose) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(facilityId, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID);
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(redeemPeriod, "redeemPeriod");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new DasEntitlementDetail(entitlementId, facilityId, facilityType, validOn, redeemPeriod, type, guests, experienceEndsBeforeParkClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasEntitlementDetail)) {
            return false;
        }
        DasEntitlementDetail dasEntitlementDetail = (DasEntitlementDetail) other;
        return Intrinsics.areEqual(this.entitlementId, dasEntitlementDetail.entitlementId) && Intrinsics.areEqual(this.facilityId, dasEntitlementDetail.facilityId) && Intrinsics.areEqual(this.facilityType, dasEntitlementDetail.facilityType) && Intrinsics.areEqual(this.validOn, dasEntitlementDetail.validOn) && Intrinsics.areEqual(this.redeemPeriod, dasEntitlementDetail.redeemPeriod) && this.type == dasEntitlementDetail.type && Intrinsics.areEqual(this.guests, dasEntitlementDetail.guests) && this.experienceEndsBeforeParkClose == dasEntitlementDetail.experienceEndsBeforeParkClose;
    }

    public final boolean getCanCancel() {
        List<DasEntitlementDetailGuest> list = this.guests;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((DasEntitlementDetailGuest) it.next()).getCanCancel()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final List<DasEntitlementDetailGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final DasRedeemPeriod getRedeemPeriod() {
        return this.redeemPeriod;
    }

    @NotNull
    public final DasEntitlementDetailType getType() {
        return this.type;
    }

    @Nullable
    public final LocalDate getValidOn() {
        return this.validOn;
    }

    public int hashCode() {
        int iHashCode = ((((this.entitlementId.hashCode() * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31;
        LocalDate localDate = this.validOn;
        return ((((((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.redeemPeriod.hashCode()) * 31) + this.type.hashCode()) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.experienceEndsBeforeParkClose);
    }

    @NotNull
    public String toString() {
        return "DasEntitlementDetail(entitlementId=" + this.entitlementId + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", validOn=" + this.validOn + ", redeemPeriod=" + this.redeemPeriod + ", type=" + this.type + ", guests=" + this.guests + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
    }

    public /* synthetic */ DasEntitlementDetail(String str, String str2, String str3, LocalDate localDate, DasRedeemPeriod dasRedeemPeriod, DasEntitlementDetailType dasEntitlementDetailType, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, localDate, dasRedeemPeriod, dasEntitlementDetailType, list, (i & Barcode.ITF) != 0 ? false : z);
    }
}
