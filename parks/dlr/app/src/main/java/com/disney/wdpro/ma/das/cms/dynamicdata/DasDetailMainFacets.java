package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainFacets;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "agesTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestsMustBeTitle", "operatingHoursTitle", "thrillTypeTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgesTitle", "()Ljava/lang/String;", "getGuestsMustBeTitle", "getOperatingHoursTitle", "getThrillTypeTitle", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasDetailMainFacets {

    @Nullable
    private final String agesTitle;

    @Nullable
    private final String guestsMustBeTitle;

    @Nullable
    private final String operatingHoursTitle;

    @Nullable
    private final String thrillTypeTitle;

    public DasDetailMainFacets(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.agesTitle = str;
        this.guestsMustBeTitle = str2;
        this.operatingHoursTitle = str3;
        this.thrillTypeTitle = str4;
    }

    public static /* synthetic */ DasDetailMainFacets copy$default(DasDetailMainFacets dasDetailMainFacets, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasDetailMainFacets.agesTitle;
        }
        if ((i & 2) != 0) {
            str2 = dasDetailMainFacets.guestsMustBeTitle;
        }
        if ((i & 4) != 0) {
            str3 = dasDetailMainFacets.operatingHoursTitle;
        }
        if ((i & 8) != 0) {
            str4 = dasDetailMainFacets.thrillTypeTitle;
        }
        return dasDetailMainFacets.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestsMustBeTitle() {
        return this.guestsMustBeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOperatingHoursTitle() {
        return this.operatingHoursTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThrillTypeTitle() {
        return this.thrillTypeTitle;
    }

    @NotNull
    public final DasDetailMainFacets copy(@Nullable String agesTitle, @Nullable String guestsMustBeTitle, @Nullable String operatingHoursTitle, @Nullable String thrillTypeTitle) {
        return new DasDetailMainFacets(agesTitle, guestsMustBeTitle, operatingHoursTitle, thrillTypeTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasDetailMainFacets)) {
            return false;
        }
        DasDetailMainFacets dasDetailMainFacets = (DasDetailMainFacets) other;
        return Intrinsics.areEqual(this.agesTitle, dasDetailMainFacets.agesTitle) && Intrinsics.areEqual(this.guestsMustBeTitle, dasDetailMainFacets.guestsMustBeTitle) && Intrinsics.areEqual(this.operatingHoursTitle, dasDetailMainFacets.operatingHoursTitle) && Intrinsics.areEqual(this.thrillTypeTitle, dasDetailMainFacets.thrillTypeTitle);
    }

    @Nullable
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @Nullable
    public final String getGuestsMustBeTitle() {
        return this.guestsMustBeTitle;
    }

    @Nullable
    public final String getOperatingHoursTitle() {
        return this.operatingHoursTitle;
    }

    @Nullable
    public final String getThrillTypeTitle() {
        return this.thrillTypeTitle;
    }

    public int hashCode() {
        String str = this.agesTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.guestsMustBeTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.operatingHoursTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thrillTypeTitle;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasDetailMainFacets(agesTitle=" + this.agesTitle + ", guestsMustBeTitle=" + this.guestsMustBeTitle + ", operatingHoursTitle=" + this.operatingHoursTitle + ", thrillTypeTitle=" + this.thrillTypeTitle + ")";
    }
}
