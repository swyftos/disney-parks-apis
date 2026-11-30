package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0092\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\b\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\n\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/Resort;", "", "checkInStatus", "", "confirmationNumber", "reservationId", "travelPlanId", "olciEligibilityStatus", "isOlcoEligible", "", "isOwnedbyManagedGuest", "resortGuestType", "resortCardViewModel", "Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "dlrResortItemContract", "Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;", "dlrHotelCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;Ljava/lang/String;)V", "getCheckInStatus", "()Ljava/lang/String;", "setCheckInStatus", "(Ljava/lang/String;)V", "getConfirmationNumber", "setConfirmationNumber", "getReservationId", "setReservationId", "getTravelPlanId", "setTravelPlanId", "getOlciEligibilityStatus", "setOlciEligibilityStatus", "()Ljava/lang/Boolean;", "setOlcoEligible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setOwnedbyManagedGuest", "getResortGuestType", "setResortGuestType", "getResortCardViewModel", "()Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "setResortCardViewModel", "(Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;)V", "getDlrResortItemContract", "()Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;", "setDlrResortItemContract", "(Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;)V", "getDlrHotelCode", "setDlrHotelCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/Resort;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class Resort {

    @Nullable
    private String checkInStatus;

    @Nullable
    private String confirmationNumber;

    @Nullable
    private String dlrHotelCode;

    @Nullable
    private DashboardContract dlrResortItemContract;

    @Nullable
    private Boolean isOlcoEligible;

    @Nullable
    private Boolean isOwnedbyManagedGuest;

    @Nullable
    private String olciEligibilityStatus;

    @Nullable
    private String reservationId;

    @Nullable
    private ResortCardViewModel resortCardViewModel;

    @Nullable
    private String resortGuestType;

    @Nullable
    private String travelPlanId;

    public Resort() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ Resort copy$default(Resort resort, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, ResortCardViewModel resortCardViewModel, DashboardContract dashboardContract, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resort.checkInStatus;
        }
        if ((i & 2) != 0) {
            str2 = resort.confirmationNumber;
        }
        if ((i & 4) != 0) {
            str3 = resort.reservationId;
        }
        if ((i & 8) != 0) {
            str4 = resort.travelPlanId;
        }
        if ((i & 16) != 0) {
            str5 = resort.olciEligibilityStatus;
        }
        if ((i & 32) != 0) {
            bool = resort.isOlcoEligible;
        }
        if ((i & 64) != 0) {
            bool2 = resort.isOwnedbyManagedGuest;
        }
        if ((i & 128) != 0) {
            str6 = resort.resortGuestType;
        }
        if ((i & 256) != 0) {
            resortCardViewModel = resort.resortCardViewModel;
        }
        if ((i & 512) != 0) {
            dashboardContract = resort.dlrResortItemContract;
        }
        if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            str7 = resort.dlrHotelCode;
        }
        DashboardContract dashboardContract2 = dashboardContract;
        String str8 = str7;
        String str9 = str6;
        ResortCardViewModel resortCardViewModel2 = resortCardViewModel;
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str10 = str5;
        String str11 = str3;
        return resort.copy(str, str2, str11, str4, str10, bool3, bool4, str9, resortCardViewModel2, dashboardContract2, str8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCheckInStatus() {
        return this.checkInStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DashboardContract getDlrResortItemContract() {
        return this.dlrResortItemContract;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDlrHotelCode() {
        return this.dlrHotelCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTravelPlanId() {
        return this.travelPlanId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOlciEligibilityStatus() {
        return this.olciEligibilityStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsOlcoEligible() {
        return this.isOlcoEligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsOwnedbyManagedGuest() {
        return this.isOwnedbyManagedGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResortGuestType() {
        return this.resortGuestType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ResortCardViewModel getResortCardViewModel() {
        return this.resortCardViewModel;
    }

    @NotNull
    public final Resort copy(@Nullable String checkInStatus, @Nullable String confirmationNumber, @Nullable String reservationId, @Nullable String travelPlanId, @Nullable String olciEligibilityStatus, @Nullable Boolean isOlcoEligible, @Nullable Boolean isOwnedbyManagedGuest, @Nullable String resortGuestType, @Nullable ResortCardViewModel resortCardViewModel, @Nullable DashboardContract dlrResortItemContract, @Nullable String dlrHotelCode) {
        return new Resort(checkInStatus, confirmationNumber, reservationId, travelPlanId, olciEligibilityStatus, isOlcoEligible, isOwnedbyManagedGuest, resortGuestType, resortCardViewModel, dlrResortItemContract, dlrHotelCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resort)) {
            return false;
        }
        Resort resort = (Resort) other;
        return Intrinsics.areEqual(this.checkInStatus, resort.checkInStatus) && Intrinsics.areEqual(this.confirmationNumber, resort.confirmationNumber) && Intrinsics.areEqual(this.reservationId, resort.reservationId) && Intrinsics.areEqual(this.travelPlanId, resort.travelPlanId) && Intrinsics.areEqual(this.olciEligibilityStatus, resort.olciEligibilityStatus) && Intrinsics.areEqual(this.isOlcoEligible, resort.isOlcoEligible) && Intrinsics.areEqual(this.isOwnedbyManagedGuest, resort.isOwnedbyManagedGuest) && Intrinsics.areEqual(this.resortGuestType, resort.resortGuestType) && Intrinsics.areEqual(this.resortCardViewModel, resort.resortCardViewModel) && Intrinsics.areEqual(this.dlrResortItemContract, resort.dlrResortItemContract) && Intrinsics.areEqual(this.dlrHotelCode, resort.dlrHotelCode);
    }

    @Nullable
    public final String getCheckInStatus() {
        return this.checkInStatus;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getDlrHotelCode() {
        return this.dlrHotelCode;
    }

    @Nullable
    public final DashboardContract getDlrResortItemContract() {
        return this.dlrResortItemContract;
    }

    @Nullable
    public final String getOlciEligibilityStatus() {
        return this.olciEligibilityStatus;
    }

    @Nullable
    public final String getReservationId() {
        return this.reservationId;
    }

    @Nullable
    public final ResortCardViewModel getResortCardViewModel() {
        return this.resortCardViewModel;
    }

    @Nullable
    public final String getResortGuestType() {
        return this.resortGuestType;
    }

    @Nullable
    public final String getTravelPlanId() {
        return this.travelPlanId;
    }

    public int hashCode() {
        String str = this.checkInStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.confirmationNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reservationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.travelPlanId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.olciEligibilityStatus;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isOlcoEligible;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isOwnedbyManagedGuest;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.resortGuestType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ResortCardViewModel resortCardViewModel = this.resortCardViewModel;
        int iHashCode9 = (iHashCode8 + (resortCardViewModel == null ? 0 : resortCardViewModel.hashCode())) * 31;
        DashboardContract dashboardContract = this.dlrResortItemContract;
        int iHashCode10 = (iHashCode9 + (dashboardContract == null ? 0 : dashboardContract.hashCode())) * 31;
        String str7 = this.dlrHotelCode;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    public final Boolean isOlcoEligible() {
        return this.isOlcoEligible;
    }

    @Nullable
    public final Boolean isOwnedbyManagedGuest() {
        return this.isOwnedbyManagedGuest;
    }

    public final void setCheckInStatus(@Nullable String str) {
        this.checkInStatus = str;
    }

    public final void setConfirmationNumber(@Nullable String str) {
        this.confirmationNumber = str;
    }

    public final void setDlrHotelCode(@Nullable String str) {
        this.dlrHotelCode = str;
    }

    public final void setDlrResortItemContract(@Nullable DashboardContract dashboardContract) {
        this.dlrResortItemContract = dashboardContract;
    }

    public final void setOlciEligibilityStatus(@Nullable String str) {
        this.olciEligibilityStatus = str;
    }

    public final void setOlcoEligible(@Nullable Boolean bool) {
        this.isOlcoEligible = bool;
    }

    public final void setOwnedbyManagedGuest(@Nullable Boolean bool) {
        this.isOwnedbyManagedGuest = bool;
    }

    public final void setReservationId(@Nullable String str) {
        this.reservationId = str;
    }

    public final void setResortCardViewModel(@Nullable ResortCardViewModel resortCardViewModel) {
        this.resortCardViewModel = resortCardViewModel;
    }

    public final void setResortGuestType(@Nullable String str) {
        this.resortGuestType = str;
    }

    public final void setTravelPlanId(@Nullable String str) {
        this.travelPlanId = str;
    }

    @NotNull
    public String toString() {
        return "Resort(checkInStatus=" + this.checkInStatus + ", confirmationNumber=" + this.confirmationNumber + ", reservationId=" + this.reservationId + ", travelPlanId=" + this.travelPlanId + ", olciEligibilityStatus=" + this.olciEligibilityStatus + ", isOlcoEligible=" + this.isOlcoEligible + ", isOwnedbyManagedGuest=" + this.isOwnedbyManagedGuest + ", resortGuestType=" + this.resortGuestType + ", resortCardViewModel=" + this.resortCardViewModel + ", dlrResortItemContract=" + this.dlrResortItemContract + ", dlrHotelCode=" + this.dlrHotelCode + ")";
    }

    public Resort(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str6, @Nullable ResortCardViewModel resortCardViewModel, @Nullable DashboardContract dashboardContract, @Nullable String str7) {
        this.checkInStatus = str;
        this.confirmationNumber = str2;
        this.reservationId = str3;
        this.travelPlanId = str4;
        this.olciEligibilityStatus = str5;
        this.isOlcoEligible = bool;
        this.isOwnedbyManagedGuest = bool2;
        this.resortGuestType = str6;
        this.resortCardViewModel = resortCardViewModel;
        this.dlrResortItemContract = dashboardContract;
        this.dlrHotelCode = str7;
    }

    public /* synthetic */ Resort(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, ResortCardViewModel resortCardViewModel, DashboardContract dashboardContract, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : bool2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : resortCardViewModel, (i & 512) != 0 ? null : dashboardContract, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : str7);
    }
}
