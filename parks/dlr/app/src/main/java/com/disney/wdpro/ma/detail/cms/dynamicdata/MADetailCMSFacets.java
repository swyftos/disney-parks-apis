package com.disney.wdpro.ma.detail.cms.dynamicdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSFacets;", "", "guestsMustBeTitle", "", "guestsCanBeTitle", "agesTitle", "thrillTypeTitle", "operatingHoursTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestsMustBeTitle", "()Ljava/lang/String;", "getGuestsCanBeTitle", "getAgesTitle", "getThrillTypeTitle", "getOperatingHoursTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSFacets {

    @Nullable
    private final String agesTitle;

    @Nullable
    private final String guestsCanBeTitle;

    @Nullable
    private final String guestsMustBeTitle;

    @Nullable
    private final String operatingHoursTitle;

    @Nullable
    private final String thrillTypeTitle;

    public MADetailCMSFacets(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.guestsMustBeTitle = str;
        this.guestsCanBeTitle = str2;
        this.agesTitle = str3;
        this.thrillTypeTitle = str4;
        this.operatingHoursTitle = str5;
    }

    public static /* synthetic */ MADetailCMSFacets copy$default(MADetailCMSFacets mADetailCMSFacets, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mADetailCMSFacets.guestsMustBeTitle;
        }
        if ((i & 2) != 0) {
            str2 = mADetailCMSFacets.guestsCanBeTitle;
        }
        if ((i & 4) != 0) {
            str3 = mADetailCMSFacets.agesTitle;
        }
        if ((i & 8) != 0) {
            str4 = mADetailCMSFacets.thrillTypeTitle;
        }
        if ((i & 16) != 0) {
            str5 = mADetailCMSFacets.operatingHoursTitle;
        }
        String str6 = str5;
        String str7 = str3;
        return mADetailCMSFacets.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestsMustBeTitle() {
        return this.guestsMustBeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestsCanBeTitle() {
        return this.guestsCanBeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThrillTypeTitle() {
        return this.thrillTypeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperatingHoursTitle() {
        return this.operatingHoursTitle;
    }

    @NotNull
    public final MADetailCMSFacets copy(@Nullable String guestsMustBeTitle, @Nullable String guestsCanBeTitle, @Nullable String agesTitle, @Nullable String thrillTypeTitle, @Nullable String operatingHoursTitle) {
        return new MADetailCMSFacets(guestsMustBeTitle, guestsCanBeTitle, agesTitle, thrillTypeTitle, operatingHoursTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSFacets)) {
            return false;
        }
        MADetailCMSFacets mADetailCMSFacets = (MADetailCMSFacets) other;
        return Intrinsics.areEqual(this.guestsMustBeTitle, mADetailCMSFacets.guestsMustBeTitle) && Intrinsics.areEqual(this.guestsCanBeTitle, mADetailCMSFacets.guestsCanBeTitle) && Intrinsics.areEqual(this.agesTitle, mADetailCMSFacets.agesTitle) && Intrinsics.areEqual(this.thrillTypeTitle, mADetailCMSFacets.thrillTypeTitle) && Intrinsics.areEqual(this.operatingHoursTitle, mADetailCMSFacets.operatingHoursTitle);
    }

    @Nullable
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @Nullable
    public final String getGuestsCanBeTitle() {
        return this.guestsCanBeTitle;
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
        String str = this.guestsMustBeTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.guestsCanBeTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.agesTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thrillTypeTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.operatingHoursTitle;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MADetailCMSFacets(guestsMustBeTitle=" + this.guestsMustBeTitle + ", guestsCanBeTitle=" + this.guestsCanBeTitle + ", agesTitle=" + this.agesTitle + ", thrillTypeTitle=" + this.thrillTypeTitle + ", operatingHoursTitle=" + this.operatingHoursTitle + ")";
    }
}
