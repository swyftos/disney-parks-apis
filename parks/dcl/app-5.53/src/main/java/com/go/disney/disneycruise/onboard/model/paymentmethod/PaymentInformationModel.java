package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentInformationModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J±\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentInformationModel;", "", "cardInfoAction", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CardInfoActionModel;", "cashInfoAction", "", "cashInfoActionAccessibility", "guestName", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/MediaModel;", "paymentExpirationDate", "paymentExpirationDateAccessibility", "paymentType", "paymentValue", "paymentValueAccessibility", "expensesPaidStatus", "expensesPaidStatusAccessibility", "chargingPrivilegesStatus", "chargingPrivilegesStatusAccessibility", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CardInfoActionModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/MediaModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardInfoAction", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CardInfoActionModel;", "getCashInfoAction", "()Ljava/lang/String;", "getCashInfoActionAccessibility", "getGuestName", "getMedia", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getPaymentExpirationDate", "getPaymentExpirationDateAccessibility", "getPaymentType", "getPaymentValue", "getPaymentValueAccessibility", "getExpensesPaidStatus", "getExpensesPaidStatusAccessibility", "getChargingPrivilegesStatus", "getChargingPrivilegesStatusAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PaymentInformationModel {
    private final CardInfoActionModel cardInfoAction;
    private final String cashInfoAction;
    private final String cashInfoActionAccessibility;
    private final String chargingPrivilegesStatus;
    private final String chargingPrivilegesStatusAccessibility;
    private final String expensesPaidStatus;
    private final String expensesPaidStatusAccessibility;
    private final String guestName;
    private final MediaModel media;
    private final String paymentExpirationDate;
    private final String paymentExpirationDateAccessibility;
    private final String paymentType;
    private final String paymentValue;
    private final String paymentValueAccessibility;

    public PaymentInformationModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardInfoActionModel getCardInfoAction() {
        return this.cardInfoAction;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaymentValueAccessibility() {
        return this.paymentValueAccessibility;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExpensesPaidStatus() {
        return this.expensesPaidStatus;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getExpensesPaidStatusAccessibility() {
        return this.expensesPaidStatusAccessibility;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getChargingPrivilegesStatus() {
        return this.chargingPrivilegesStatus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getChargingPrivilegesStatusAccessibility() {
        return this.chargingPrivilegesStatusAccessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCashInfoAction() {
        return this.cashInfoAction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCashInfoActionAccessibility() {
        return this.cashInfoActionAccessibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MediaModel getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentExpirationDate() {
        return this.paymentExpirationDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentExpirationDateAccessibility() {
        return this.paymentExpirationDateAccessibility;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentValue() {
        return this.paymentValue;
    }

    public final PaymentInformationModel copy(CardInfoActionModel cardInfoAction, String cashInfoAction, String cashInfoActionAccessibility, String guestName, MediaModel media, String paymentExpirationDate, String paymentExpirationDateAccessibility, String paymentType, String paymentValue, String paymentValueAccessibility, String expensesPaidStatus, String expensesPaidStatusAccessibility, String chargingPrivilegesStatus, String chargingPrivilegesStatusAccessibility) {
        return new PaymentInformationModel(cardInfoAction, cashInfoAction, cashInfoActionAccessibility, guestName, media, paymentExpirationDate, paymentExpirationDateAccessibility, paymentType, paymentValue, paymentValueAccessibility, expensesPaidStatus, expensesPaidStatusAccessibility, chargingPrivilegesStatus, chargingPrivilegesStatusAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInformationModel)) {
            return false;
        }
        PaymentInformationModel paymentInformationModel = (PaymentInformationModel) other;
        return Intrinsics.areEqual(this.cardInfoAction, paymentInformationModel.cardInfoAction) && Intrinsics.areEqual(this.cashInfoAction, paymentInformationModel.cashInfoAction) && Intrinsics.areEqual(this.cashInfoActionAccessibility, paymentInformationModel.cashInfoActionAccessibility) && Intrinsics.areEqual(this.guestName, paymentInformationModel.guestName) && Intrinsics.areEqual(this.media, paymentInformationModel.media) && Intrinsics.areEqual(this.paymentExpirationDate, paymentInformationModel.paymentExpirationDate) && Intrinsics.areEqual(this.paymentExpirationDateAccessibility, paymentInformationModel.paymentExpirationDateAccessibility) && Intrinsics.areEqual(this.paymentType, paymentInformationModel.paymentType) && Intrinsics.areEqual(this.paymentValue, paymentInformationModel.paymentValue) && Intrinsics.areEqual(this.paymentValueAccessibility, paymentInformationModel.paymentValueAccessibility) && Intrinsics.areEqual(this.expensesPaidStatus, paymentInformationModel.expensesPaidStatus) && Intrinsics.areEqual(this.expensesPaidStatusAccessibility, paymentInformationModel.expensesPaidStatusAccessibility) && Intrinsics.areEqual(this.chargingPrivilegesStatus, paymentInformationModel.chargingPrivilegesStatus) && Intrinsics.areEqual(this.chargingPrivilegesStatusAccessibility, paymentInformationModel.chargingPrivilegesStatusAccessibility);
    }

    public int hashCode() {
        CardInfoActionModel cardInfoActionModel = this.cardInfoAction;
        int iHashCode = (cardInfoActionModel == null ? 0 : cardInfoActionModel.hashCode()) * 31;
        String str = this.cashInfoAction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cashInfoActionAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MediaModel mediaModel = this.media;
        int iHashCode5 = (iHashCode4 + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31;
        String str4 = this.paymentExpirationDate;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.paymentExpirationDateAccessibility;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paymentValue;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paymentValueAccessibility;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.expensesPaidStatus;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.expensesPaidStatusAccessibility;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.chargingPrivilegesStatus;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.chargingPrivilegesStatusAccessibility;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "PaymentInformationModel(cardInfoAction=" + this.cardInfoAction + ", cashInfoAction=" + this.cashInfoAction + ", cashInfoActionAccessibility=" + this.cashInfoActionAccessibility + ", guestName=" + this.guestName + ", media=" + this.media + ", paymentExpirationDate=" + this.paymentExpirationDate + ", paymentExpirationDateAccessibility=" + this.paymentExpirationDateAccessibility + ", paymentType=" + this.paymentType + ", paymentValue=" + this.paymentValue + ", paymentValueAccessibility=" + this.paymentValueAccessibility + ", expensesPaidStatus=" + this.expensesPaidStatus + ", expensesPaidStatusAccessibility=" + this.expensesPaidStatusAccessibility + ", chargingPrivilegesStatus=" + this.chargingPrivilegesStatus + ", chargingPrivilegesStatusAccessibility=" + this.chargingPrivilegesStatusAccessibility + ")";
    }

    public PaymentInformationModel(CardInfoActionModel cardInfoActionModel, String str, String str2, String str3, MediaModel mediaModel, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.cardInfoAction = cardInfoActionModel;
        this.cashInfoAction = str;
        this.cashInfoActionAccessibility = str2;
        this.guestName = str3;
        this.media = mediaModel;
        this.paymentExpirationDate = str4;
        this.paymentExpirationDateAccessibility = str5;
        this.paymentType = str6;
        this.paymentValue = str7;
        this.paymentValueAccessibility = str8;
        this.expensesPaidStatus = str9;
        this.expensesPaidStatusAccessibility = str10;
        this.chargingPrivilegesStatus = str11;
        this.chargingPrivilegesStatusAccessibility = str12;
    }

    public /* synthetic */ PaymentInformationModel(CardInfoActionModel cardInfoActionModel, String str, String str2, String str3, MediaModel mediaModel, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cardInfoActionModel, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : mediaModel, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12);
    }

    public final CardInfoActionModel getCardInfoAction() {
        return this.cardInfoAction;
    }

    public final String getCashInfoAction() {
        return this.cashInfoAction;
    }

    public final String getCashInfoActionAccessibility() {
        return this.cashInfoActionAccessibility;
    }

    public final String getGuestName() {
        return this.guestName;
    }

    public final MediaModel getMedia() {
        return this.media;
    }

    public final String getPaymentExpirationDate() {
        return this.paymentExpirationDate;
    }

    public final String getPaymentExpirationDateAccessibility() {
        return this.paymentExpirationDateAccessibility;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getPaymentValue() {
        return this.paymentValue;
    }

    public final String getPaymentValueAccessibility() {
        return this.paymentValueAccessibility;
    }

    public final String getExpensesPaidStatus() {
        return this.expensesPaidStatus;
    }

    public final String getExpensesPaidStatusAccessibility() {
        return this.expensesPaidStatusAccessibility;
    }

    public final String getChargingPrivilegesStatus() {
        return this.chargingPrivilegesStatus;
    }

    public final String getChargingPrivilegesStatusAccessibility() {
        return this.chargingPrivilegesStatusAccessibility;
    }
}
