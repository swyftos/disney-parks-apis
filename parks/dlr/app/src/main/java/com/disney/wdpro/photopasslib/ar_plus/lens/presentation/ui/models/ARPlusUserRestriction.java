package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.wdpro.photopass.services.model.ARAffilliation;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JZ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0002\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0007\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "", "isUserUnderAge", "", "isConsentApproved", "hasEntitlement", "isInBipaJurisdiction", "isInRestrictedLocationForLens", AnalyticsConstants.AFFILIATIONS, "", "Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "()Ljava/lang/Boolean;", "setUserUnderAge", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setConsentApproved", "getHasEntitlement", "setHasEntitlement", "setInBipaJurisdiction", "setInRestrictedLocationForLens", "getAffiliations", "()Ljava/util/List;", "setAffiliations", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "equals", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ARPlusUserRestriction {
    public static final int $stable = 8;

    @NotNull
    private List<ARAffilliation> affiliations;

    @Nullable
    private Boolean hasEntitlement;

    @Nullable
    private Boolean isConsentApproved;

    @Nullable
    private Boolean isInBipaJurisdiction;

    @Nullable
    private Boolean isInRestrictedLocationForLens;

    @Nullable
    private Boolean isUserUnderAge;

    public ARPlusUserRestriction() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ARPlusUserRestriction copy$default(ARPlusUserRestriction aRPlusUserRestriction, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = aRPlusUserRestriction.isUserUnderAge;
        }
        if ((i & 2) != 0) {
            bool2 = aRPlusUserRestriction.isConsentApproved;
        }
        if ((i & 4) != 0) {
            bool3 = aRPlusUserRestriction.hasEntitlement;
        }
        if ((i & 8) != 0) {
            bool4 = aRPlusUserRestriction.isInBipaJurisdiction;
        }
        if ((i & 16) != 0) {
            bool5 = aRPlusUserRestriction.isInRestrictedLocationForLens;
        }
        if ((i & 32) != 0) {
            list = aRPlusUserRestriction.affiliations;
        }
        Boolean bool6 = bool5;
        List list2 = list;
        return aRPlusUserRestriction.copy(bool, bool2, bool3, bool4, bool6, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsUserUnderAge() {
        return this.isUserUnderAge;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsConsentApproved() {
        return this.isConsentApproved;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasEntitlement() {
        return this.hasEntitlement;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsInBipaJurisdiction() {
        return this.isInBipaJurisdiction;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsInRestrictedLocationForLens() {
        return this.isInRestrictedLocationForLens;
    }

    @NotNull
    public final List<ARAffilliation> component6() {
        return this.affiliations;
    }

    @NotNull
    public final ARPlusUserRestriction copy(@Nullable Boolean isUserUnderAge, @Nullable Boolean isConsentApproved, @Nullable Boolean hasEntitlement, @Nullable Boolean isInBipaJurisdiction, @Nullable Boolean isInRestrictedLocationForLens, @NotNull List<ARAffilliation> affiliations) {
        Intrinsics.checkNotNullParameter(affiliations, AnalyticsConstants.AFFILIATIONS);
        return new ARPlusUserRestriction(isUserUnderAge, isConsentApproved, hasEntitlement, isInBipaJurisdiction, isInRestrictedLocationForLens, affiliations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARPlusUserRestriction)) {
            return false;
        }
        ARPlusUserRestriction aRPlusUserRestriction = (ARPlusUserRestriction) other;
        return Intrinsics.areEqual(this.isUserUnderAge, aRPlusUserRestriction.isUserUnderAge) && Intrinsics.areEqual(this.isConsentApproved, aRPlusUserRestriction.isConsentApproved) && Intrinsics.areEqual(this.hasEntitlement, aRPlusUserRestriction.hasEntitlement) && Intrinsics.areEqual(this.isInBipaJurisdiction, aRPlusUserRestriction.isInBipaJurisdiction) && Intrinsics.areEqual(this.isInRestrictedLocationForLens, aRPlusUserRestriction.isInRestrictedLocationForLens) && Intrinsics.areEqual(this.affiliations, aRPlusUserRestriction.affiliations);
    }

    @NotNull
    public final List<ARAffilliation> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final Boolean getHasEntitlement() {
        return this.hasEntitlement;
    }

    public int hashCode() {
        Boolean bool = this.isUserUnderAge;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isConsentApproved;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasEntitlement;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isInBipaJurisdiction;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isInRestrictedLocationForLens;
        return ((iHashCode4 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + this.affiliations.hashCode();
    }

    @Nullable
    public final Boolean isConsentApproved() {
        return this.isConsentApproved;
    }

    @Nullable
    public final Boolean isInBipaJurisdiction() {
        return this.isInBipaJurisdiction;
    }

    @Nullable
    public final Boolean isInRestrictedLocationForLens() {
        return this.isInRestrictedLocationForLens;
    }

    @Nullable
    public final Boolean isUserUnderAge() {
        return this.isUserUnderAge;
    }

    public final void setAffiliations(@NotNull List<ARAffilliation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.affiliations = list;
    }

    public final void setConsentApproved(@Nullable Boolean bool) {
        this.isConsentApproved = bool;
    }

    public final void setHasEntitlement(@Nullable Boolean bool) {
        this.hasEntitlement = bool;
    }

    public final void setInBipaJurisdiction(@Nullable Boolean bool) {
        this.isInBipaJurisdiction = bool;
    }

    public final void setInRestrictedLocationForLens(@Nullable Boolean bool) {
        this.isInRestrictedLocationForLens = bool;
    }

    public final void setUserUnderAge(@Nullable Boolean bool) {
        this.isUserUnderAge = bool;
    }

    @NotNull
    public String toString() {
        return "ARPlusUserRestriction(isUserUnderAge=" + this.isUserUnderAge + ", isConsentApproved=" + this.isConsentApproved + ", hasEntitlement=" + this.hasEntitlement + ", isInBipaJurisdiction=" + this.isInBipaJurisdiction + ", isInRestrictedLocationForLens=" + this.isInRestrictedLocationForLens + ", affiliations=" + this.affiliations + ")";
    }

    public ARPlusUserRestriction(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @NotNull List<ARAffilliation> list) {
        Intrinsics.checkNotNullParameter(list, AnalyticsConstants.AFFILIATIONS);
        this.isUserUnderAge = bool;
        this.isConsentApproved = bool2;
        this.hasEntitlement = bool3;
        this.isInBipaJurisdiction = bool4;
        this.isInRestrictedLocationForLens = bool5;
        this.affiliations = list;
    }

    public /* synthetic */ ARPlusUserRestriction(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : bool4, (i & 16) != 0 ? null : bool5, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
