package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AlreadyCheckedInScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopiesCommons;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ConfirmationScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsCopies;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "", "commonCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "checkInMainScreenCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;", "checkInMainErrorScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "checkInMainConfirmationCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "checkInMainAlreadyChecked", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "checkInMainReservationTitle", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "checkInMainTermsAndConditionsCtaCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;)V", "getCommonCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "getCheckInMainScreenCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;", "getCheckInMainErrorScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "getCheckInMainConfirmationCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "getCheckInMainAlreadyChecked", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "getCheckInMainReservationTitle", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "getCheckInMainTermsAndConditionsCtaCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInMainScreenCopies {
    public static final int $stable = 0;

    @Nullable
    private final AlreadyCheckedInScreen checkInMainAlreadyChecked;

    @Nullable
    private final ConfirmationScreen checkInMainConfirmationCopies;

    @Nullable
    private final ErrorScreen checkInMainErrorScreen;

    @Nullable
    private final ReservationInfo checkInMainReservationTitle;

    @Nullable
    private final MainScreen checkInMainScreenCopies;

    @Nullable
    private final TermsAndConditionsCopies checkInMainTermsAndConditionsCtaCopies;

    @Nullable
    private final CheckInStaticCopiesCommons commonCopies;

    public CheckInMainScreenCopies(@Nullable CheckInStaticCopiesCommons checkInStaticCopiesCommons, @Nullable MainScreen mainScreen, @Nullable ErrorScreen errorScreen, @Nullable ConfirmationScreen confirmationScreen, @Nullable AlreadyCheckedInScreen alreadyCheckedInScreen, @Nullable ReservationInfo reservationInfo, @Nullable TermsAndConditionsCopies termsAndConditionsCopies) {
        this.commonCopies = checkInStaticCopiesCommons;
        this.checkInMainScreenCopies = mainScreen;
        this.checkInMainErrorScreen = errorScreen;
        this.checkInMainConfirmationCopies = confirmationScreen;
        this.checkInMainAlreadyChecked = alreadyCheckedInScreen;
        this.checkInMainReservationTitle = reservationInfo;
        this.checkInMainTermsAndConditionsCtaCopies = termsAndConditionsCopies;
    }

    public static /* synthetic */ CheckInMainScreenCopies copy$default(CheckInMainScreenCopies checkInMainScreenCopies, CheckInStaticCopiesCommons checkInStaticCopiesCommons, MainScreen mainScreen, ErrorScreen errorScreen, ConfirmationScreen confirmationScreen, AlreadyCheckedInScreen alreadyCheckedInScreen, ReservationInfo reservationInfo, TermsAndConditionsCopies termsAndConditionsCopies, int i, Object obj) {
        if ((i & 1) != 0) {
            checkInStaticCopiesCommons = checkInMainScreenCopies.commonCopies;
        }
        if ((i & 2) != 0) {
            mainScreen = checkInMainScreenCopies.checkInMainScreenCopies;
        }
        if ((i & 4) != 0) {
            errorScreen = checkInMainScreenCopies.checkInMainErrorScreen;
        }
        if ((i & 8) != 0) {
            confirmationScreen = checkInMainScreenCopies.checkInMainConfirmationCopies;
        }
        if ((i & 16) != 0) {
            alreadyCheckedInScreen = checkInMainScreenCopies.checkInMainAlreadyChecked;
        }
        if ((i & 32) != 0) {
            reservationInfo = checkInMainScreenCopies.checkInMainReservationTitle;
        }
        if ((i & 64) != 0) {
            termsAndConditionsCopies = checkInMainScreenCopies.checkInMainTermsAndConditionsCtaCopies;
        }
        ReservationInfo reservationInfo2 = reservationInfo;
        TermsAndConditionsCopies termsAndConditionsCopies2 = termsAndConditionsCopies;
        AlreadyCheckedInScreen alreadyCheckedInScreen2 = alreadyCheckedInScreen;
        ErrorScreen errorScreen2 = errorScreen;
        return checkInMainScreenCopies.copy(checkInStaticCopiesCommons, mainScreen, errorScreen2, confirmationScreen, alreadyCheckedInScreen2, reservationInfo2, termsAndConditionsCopies2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckInStaticCopiesCommons getCommonCopies() {
        return this.commonCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MainScreen getCheckInMainScreenCopies() {
        return this.checkInMainScreenCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorScreen getCheckInMainErrorScreen() {
        return this.checkInMainErrorScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ConfirmationScreen getCheckInMainConfirmationCopies() {
        return this.checkInMainConfirmationCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AlreadyCheckedInScreen getCheckInMainAlreadyChecked() {
        return this.checkInMainAlreadyChecked;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ReservationInfo getCheckInMainReservationTitle() {
        return this.checkInMainReservationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TermsAndConditionsCopies getCheckInMainTermsAndConditionsCtaCopies() {
        return this.checkInMainTermsAndConditionsCtaCopies;
    }

    @NotNull
    public final CheckInMainScreenCopies copy(@Nullable CheckInStaticCopiesCommons commonCopies, @Nullable MainScreen checkInMainScreenCopies, @Nullable ErrorScreen checkInMainErrorScreen, @Nullable ConfirmationScreen checkInMainConfirmationCopies, @Nullable AlreadyCheckedInScreen checkInMainAlreadyChecked, @Nullable ReservationInfo checkInMainReservationTitle, @Nullable TermsAndConditionsCopies checkInMainTermsAndConditionsCtaCopies) {
        return new CheckInMainScreenCopies(commonCopies, checkInMainScreenCopies, checkInMainErrorScreen, checkInMainConfirmationCopies, checkInMainAlreadyChecked, checkInMainReservationTitle, checkInMainTermsAndConditionsCtaCopies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInMainScreenCopies)) {
            return false;
        }
        CheckInMainScreenCopies checkInMainScreenCopies = (CheckInMainScreenCopies) other;
        return Intrinsics.areEqual(this.commonCopies, checkInMainScreenCopies.commonCopies) && Intrinsics.areEqual(this.checkInMainScreenCopies, checkInMainScreenCopies.checkInMainScreenCopies) && Intrinsics.areEqual(this.checkInMainErrorScreen, checkInMainScreenCopies.checkInMainErrorScreen) && Intrinsics.areEqual(this.checkInMainConfirmationCopies, checkInMainScreenCopies.checkInMainConfirmationCopies) && Intrinsics.areEqual(this.checkInMainAlreadyChecked, checkInMainScreenCopies.checkInMainAlreadyChecked) && Intrinsics.areEqual(this.checkInMainReservationTitle, checkInMainScreenCopies.checkInMainReservationTitle) && Intrinsics.areEqual(this.checkInMainTermsAndConditionsCtaCopies, checkInMainScreenCopies.checkInMainTermsAndConditionsCtaCopies);
    }

    @Nullable
    public final AlreadyCheckedInScreen getCheckInMainAlreadyChecked() {
        return this.checkInMainAlreadyChecked;
    }

    @Nullable
    public final ConfirmationScreen getCheckInMainConfirmationCopies() {
        return this.checkInMainConfirmationCopies;
    }

    @Nullable
    public final ErrorScreen getCheckInMainErrorScreen() {
        return this.checkInMainErrorScreen;
    }

    @Nullable
    public final ReservationInfo getCheckInMainReservationTitle() {
        return this.checkInMainReservationTitle;
    }

    @Nullable
    public final MainScreen getCheckInMainScreenCopies() {
        return this.checkInMainScreenCopies;
    }

    @Nullable
    public final TermsAndConditionsCopies getCheckInMainTermsAndConditionsCtaCopies() {
        return this.checkInMainTermsAndConditionsCtaCopies;
    }

    @Nullable
    public final CheckInStaticCopiesCommons getCommonCopies() {
        return this.commonCopies;
    }

    public int hashCode() {
        CheckInStaticCopiesCommons checkInStaticCopiesCommons = this.commonCopies;
        int iHashCode = (checkInStaticCopiesCommons == null ? 0 : checkInStaticCopiesCommons.hashCode()) * 31;
        MainScreen mainScreen = this.checkInMainScreenCopies;
        int iHashCode2 = (iHashCode + (mainScreen == null ? 0 : mainScreen.hashCode())) * 31;
        ErrorScreen errorScreen = this.checkInMainErrorScreen;
        int iHashCode3 = (iHashCode2 + (errorScreen == null ? 0 : errorScreen.hashCode())) * 31;
        ConfirmationScreen confirmationScreen = this.checkInMainConfirmationCopies;
        int iHashCode4 = (iHashCode3 + (confirmationScreen == null ? 0 : confirmationScreen.hashCode())) * 31;
        AlreadyCheckedInScreen alreadyCheckedInScreen = this.checkInMainAlreadyChecked;
        int iHashCode5 = (iHashCode4 + (alreadyCheckedInScreen == null ? 0 : alreadyCheckedInScreen.hashCode())) * 31;
        ReservationInfo reservationInfo = this.checkInMainReservationTitle;
        int iHashCode6 = (iHashCode5 + (reservationInfo == null ? 0 : reservationInfo.hashCode())) * 31;
        TermsAndConditionsCopies termsAndConditionsCopies = this.checkInMainTermsAndConditionsCtaCopies;
        return iHashCode6 + (termsAndConditionsCopies != null ? termsAndConditionsCopies.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInMainScreenCopies(commonCopies=" + this.commonCopies + ", checkInMainScreenCopies=" + this.checkInMainScreenCopies + ", checkInMainErrorScreen=" + this.checkInMainErrorScreen + ", checkInMainConfirmationCopies=" + this.checkInMainConfirmationCopies + ", checkInMainAlreadyChecked=" + this.checkInMainAlreadyChecked + ", checkInMainReservationTitle=" + this.checkInMainReservationTitle + ", checkInMainTermsAndConditionsCtaCopies=" + this.checkInMainTermsAndConditionsCtaCopies + ")";
    }
}
