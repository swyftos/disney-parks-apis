package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "Ljava/io/Serializable;", "originalExperienceId", "", "dspFacilityDbId", HybridConstant.SBP_CATEGORY_CODE, "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "guests", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "guestsWithConflict", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;Ljava/util/List;Ljava/util/List;)V", "getOriginalExperienceId", "()Ljava/lang/String;", "getDspFacilityDbId", "getCategoryCode", "getOfferState", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "getGuests", "()Ljava/util/List;", "getGuestsWithConflict", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRReviewAndConfirmArguments implements Serializable {
    private final String categoryCode;
    private final String dspFacilityDbId;
    private final List<SHDRGuestInfo> guests;
    private final List<SHDRGuestInfo> guestsWithConflict;
    private final SHDRReviewAndConfirmOfferState offerState;
    private final String originalExperienceId;

    public SHDRReviewAndConfirmArguments(String originalExperienceId, String dspFacilityDbId, String categoryCode, SHDRReviewAndConfirmOfferState offerState, List<SHDRGuestInfo> guests, List<SHDRGuestInfo> list) {
        Intrinsics.checkNotNullParameter(originalExperienceId, "originalExperienceId");
        Intrinsics.checkNotNullParameter(dspFacilityDbId, "dspFacilityDbId");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(offerState, "offerState");
        Intrinsics.checkNotNullParameter(guests, "guests");
        this.originalExperienceId = originalExperienceId;
        this.dspFacilityDbId = dspFacilityDbId;
        this.categoryCode = categoryCode;
        this.offerState = offerState;
        this.guests = guests;
        this.guestsWithConflict = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRReviewAndConfirmArguments copy$default(SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments, String str, String str2, String str3, SHDRReviewAndConfirmOfferState sHDRReviewAndConfirmOfferState, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRReviewAndConfirmArguments.originalExperienceId;
        }
        if ((i & 2) != 0) {
            str2 = sHDRReviewAndConfirmArguments.dspFacilityDbId;
        }
        if ((i & 4) != 0) {
            str3 = sHDRReviewAndConfirmArguments.categoryCode;
        }
        if ((i & 8) != 0) {
            sHDRReviewAndConfirmOfferState = sHDRReviewAndConfirmArguments.offerState;
        }
        if ((i & 16) != 0) {
            list = sHDRReviewAndConfirmArguments.guests;
        }
        if ((i & 32) != 0) {
            list2 = sHDRReviewAndConfirmArguments.guestsWithConflict;
        }
        List list3 = list;
        List list4 = list2;
        return sHDRReviewAndConfirmArguments.copy(str, str2, str3, sHDRReviewAndConfirmOfferState, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDspFacilityDbId() {
        return this.dspFacilityDbId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SHDRReviewAndConfirmOfferState getOfferState() {
        return this.offerState;
    }

    public final List<SHDRGuestInfo> component5() {
        return this.guests;
    }

    public final List<SHDRGuestInfo> component6() {
        return this.guestsWithConflict;
    }

    public final SHDRReviewAndConfirmArguments copy(String originalExperienceId, String dspFacilityDbId, String categoryCode, SHDRReviewAndConfirmOfferState offerState, List<SHDRGuestInfo> guests, List<SHDRGuestInfo> guestsWithConflict) {
        Intrinsics.checkNotNullParameter(originalExperienceId, "originalExperienceId");
        Intrinsics.checkNotNullParameter(dspFacilityDbId, "dspFacilityDbId");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(offerState, "offerState");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new SHDRReviewAndConfirmArguments(originalExperienceId, dspFacilityDbId, categoryCode, offerState, guests, guestsWithConflict);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRReviewAndConfirmArguments)) {
            return false;
        }
        SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments = (SHDRReviewAndConfirmArguments) other;
        return Intrinsics.areEqual(this.originalExperienceId, sHDRReviewAndConfirmArguments.originalExperienceId) && Intrinsics.areEqual(this.dspFacilityDbId, sHDRReviewAndConfirmArguments.dspFacilityDbId) && Intrinsics.areEqual(this.categoryCode, sHDRReviewAndConfirmArguments.categoryCode) && Intrinsics.areEqual(this.offerState, sHDRReviewAndConfirmArguments.offerState) && Intrinsics.areEqual(this.guests, sHDRReviewAndConfirmArguments.guests) && Intrinsics.areEqual(this.guestsWithConflict, sHDRReviewAndConfirmArguments.guestsWithConflict);
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final String getDspFacilityDbId() {
        return this.dspFacilityDbId;
    }

    public final List<SHDRGuestInfo> getGuests() {
        return this.guests;
    }

    public final List<SHDRGuestInfo> getGuestsWithConflict() {
        return this.guestsWithConflict;
    }

    public final SHDRReviewAndConfirmOfferState getOfferState() {
        return this.offerState;
    }

    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.originalExperienceId.hashCode() * 31) + this.dspFacilityDbId.hashCode()) * 31) + this.categoryCode.hashCode()) * 31) + this.offerState.hashCode()) * 31) + this.guests.hashCode()) * 31;
        List<SHDRGuestInfo> list = this.guestsWithConflict;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "SHDRReviewAndConfirmArguments(originalExperienceId=" + this.originalExperienceId + ", dspFacilityDbId=" + this.dspFacilityDbId + ", categoryCode=" + this.categoryCode + ", offerState=" + this.offerState + ", guests=" + this.guests + ", guestsWithConflict=" + this.guestsWithConflict + ")";
    }
}
