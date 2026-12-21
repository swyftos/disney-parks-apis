package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Details.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0099\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006J"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/Details;", "", "buttonLabelAddTip", "", "buttonLabelAdjustTip", "detailsHeader", "labelExpire", "labelTotalCharge", "overviewHeader", "paymentSuccessIcon", "paymentSuccessMessage", "confirmationMedia", "Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "buttons", "Lcom/go/disney/disneycruise/onboard/model/folio/DetailsButtons;", "stateAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "dismissAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;Lcom/go/disney/disneycruise/onboard/model/folio/DetailsButtons;Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "getButtonLabelAddTip", "()Ljava/lang/String;", "setButtonLabelAddTip", "(Ljava/lang/String;)V", "getButtonLabelAdjustTip", "setButtonLabelAdjustTip", "getDetailsHeader", "setDetailsHeader", "getLabelExpire", "setLabelExpire", "getLabelTotalCharge", "setLabelTotalCharge", "getOverviewHeader", "setOverviewHeader", "getPaymentSuccessIcon", "setPaymentSuccessIcon", "getPaymentSuccessMessage", "setPaymentSuccessMessage", "getConfirmationMedia", "()Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "setConfirmationMedia", "(Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;)V", "getButtons", "()Lcom/go/disney/disneycruise/onboard/model/folio/DetailsButtons;", "setButtons", "(Lcom/go/disney/disneycruise/onboard/model/folio/DetailsButtons;)V", "getStateAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "setStateAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;)V", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "setDismissAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Details {
    private String buttonLabelAddTip;
    private String buttonLabelAdjustTip;
    private DetailsButtons buttons;
    private MediaData confirmationMedia;
    private String detailsHeader;
    private DismissAnalytics dismissAnalytics;
    private String labelExpire;
    private String labelTotalCharge;
    private String overviewHeader;
    private String paymentSuccessIcon;
    private String paymentSuccessMessage;
    private StateAnalytics stateAnalytics;

    public Details() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ Details copy$default(Details details, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, MediaData mediaData, DetailsButtons detailsButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = details.buttonLabelAddTip;
        }
        if ((i & 2) != 0) {
            str2 = details.buttonLabelAdjustTip;
        }
        if ((i & 4) != 0) {
            str3 = details.detailsHeader;
        }
        if ((i & 8) != 0) {
            str4 = details.labelExpire;
        }
        if ((i & 16) != 0) {
            str5 = details.labelTotalCharge;
        }
        if ((i & 32) != 0) {
            str6 = details.overviewHeader;
        }
        if ((i & 64) != 0) {
            str7 = details.paymentSuccessIcon;
        }
        if ((i & 128) != 0) {
            str8 = details.paymentSuccessMessage;
        }
        if ((i & 256) != 0) {
            mediaData = details.confirmationMedia;
        }
        if ((i & 512) != 0) {
            detailsButtons = details.buttons;
        }
        if ((i & 1024) != 0) {
            stateAnalytics = details.stateAnalytics;
        }
        if ((i & 2048) != 0) {
            dismissAnalytics = details.dismissAnalytics;
        }
        StateAnalytics stateAnalytics2 = stateAnalytics;
        DismissAnalytics dismissAnalytics2 = dismissAnalytics;
        MediaData mediaData2 = mediaData;
        DetailsButtons detailsButtons2 = detailsButtons;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return details.copy(str, str2, str3, str4, str11, str12, str9, str10, mediaData2, detailsButtons2, stateAnalytics2, dismissAnalytics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getButtonLabelAddTip() {
        return this.buttonLabelAddTip;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DetailsButtons getButtons() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonLabelAdjustTip() {
        return this.buttonLabelAdjustTip;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetailsHeader() {
        return this.detailsHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelExpire() {
        return this.labelExpire;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabelTotalCharge() {
        return this.labelTotalCharge;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOverviewHeader() {
        return this.overviewHeader;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentSuccessIcon() {
        return this.paymentSuccessIcon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPaymentSuccessMessage() {
        return this.paymentSuccessMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MediaData getConfirmationMedia() {
        return this.confirmationMedia;
    }

    public final Details copy(String buttonLabelAddTip, String buttonLabelAdjustTip, String detailsHeader, String labelExpire, String labelTotalCharge, String overviewHeader, String paymentSuccessIcon, String paymentSuccessMessage, MediaData confirmationMedia, DetailsButtons buttons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        return new Details(buttonLabelAddTip, buttonLabelAdjustTip, detailsHeader, labelExpire, labelTotalCharge, overviewHeader, paymentSuccessIcon, paymentSuccessMessage, confirmationMedia, buttons, stateAnalytics, dismissAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Details)) {
            return false;
        }
        Details details = (Details) other;
        return Intrinsics.areEqual(this.buttonLabelAddTip, details.buttonLabelAddTip) && Intrinsics.areEqual(this.buttonLabelAdjustTip, details.buttonLabelAdjustTip) && Intrinsics.areEqual(this.detailsHeader, details.detailsHeader) && Intrinsics.areEqual(this.labelExpire, details.labelExpire) && Intrinsics.areEqual(this.labelTotalCharge, details.labelTotalCharge) && Intrinsics.areEqual(this.overviewHeader, details.overviewHeader) && Intrinsics.areEqual(this.paymentSuccessIcon, details.paymentSuccessIcon) && Intrinsics.areEqual(this.paymentSuccessMessage, details.paymentSuccessMessage) && Intrinsics.areEqual(this.confirmationMedia, details.confirmationMedia) && Intrinsics.areEqual(this.buttons, details.buttons) && Intrinsics.areEqual(this.stateAnalytics, details.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, details.dismissAnalytics);
    }

    public int hashCode() {
        String str = this.buttonLabelAddTip;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonLabelAdjustTip;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.detailsHeader;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.labelExpire;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.labelTotalCharge;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.overviewHeader;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paymentSuccessIcon;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paymentSuccessMessage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        MediaData mediaData = this.confirmationMedia;
        int iHashCode9 = (iHashCode8 + (mediaData == null ? 0 : mediaData.hashCode())) * 31;
        DetailsButtons detailsButtons = this.buttons;
        int iHashCode10 = (iHashCode9 + (detailsButtons == null ? 0 : detailsButtons.hashCode())) * 31;
        StateAnalytics stateAnalytics = this.stateAnalytics;
        int iHashCode11 = (iHashCode10 + (stateAnalytics == null ? 0 : stateAnalytics.hashCode())) * 31;
        DismissAnalytics dismissAnalytics = this.dismissAnalytics;
        return iHashCode11 + (dismissAnalytics != null ? dismissAnalytics.hashCode() : 0);
    }

    public String toString() {
        return "Details(buttonLabelAddTip=" + this.buttonLabelAddTip + ", buttonLabelAdjustTip=" + this.buttonLabelAdjustTip + ", detailsHeader=" + this.detailsHeader + ", labelExpire=" + this.labelExpire + ", labelTotalCharge=" + this.labelTotalCharge + ", overviewHeader=" + this.overviewHeader + ", paymentSuccessIcon=" + this.paymentSuccessIcon + ", paymentSuccessMessage=" + this.paymentSuccessMessage + ", confirmationMedia=" + this.confirmationMedia + ", buttons=" + this.buttons + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }

    public Details(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, MediaData mediaData, DetailsButtons detailsButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        this.buttonLabelAddTip = str;
        this.buttonLabelAdjustTip = str2;
        this.detailsHeader = str3;
        this.labelExpire = str4;
        this.labelTotalCharge = str5;
        this.overviewHeader = str6;
        this.paymentSuccessIcon = str7;
        this.paymentSuccessMessage = str8;
        this.confirmationMedia = mediaData;
        this.buttons = detailsButtons;
        this.stateAnalytics = stateAnalytics;
        this.dismissAnalytics = dismissAnalytics;
    }

    public /* synthetic */ Details(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, MediaData mediaData, DetailsButtons detailsButtons, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : mediaData, (i & 512) != 0 ? null : detailsButtons, (i & 1024) != 0 ? null : stateAnalytics, (i & 2048) != 0 ? null : dismissAnalytics);
    }

    public final String getButtonLabelAddTip() {
        return this.buttonLabelAddTip;
    }

    public final void setButtonLabelAddTip(String str) {
        this.buttonLabelAddTip = str;
    }

    public final String getButtonLabelAdjustTip() {
        return this.buttonLabelAdjustTip;
    }

    public final void setButtonLabelAdjustTip(String str) {
        this.buttonLabelAdjustTip = str;
    }

    public final String getDetailsHeader() {
        return this.detailsHeader;
    }

    public final void setDetailsHeader(String str) {
        this.detailsHeader = str;
    }

    public final String getLabelExpire() {
        return this.labelExpire;
    }

    public final void setLabelExpire(String str) {
        this.labelExpire = str;
    }

    public final String getLabelTotalCharge() {
        return this.labelTotalCharge;
    }

    public final void setLabelTotalCharge(String str) {
        this.labelTotalCharge = str;
    }

    public final String getOverviewHeader() {
        return this.overviewHeader;
    }

    public final void setOverviewHeader(String str) {
        this.overviewHeader = str;
    }

    public final String getPaymentSuccessIcon() {
        return this.paymentSuccessIcon;
    }

    public final void setPaymentSuccessIcon(String str) {
        this.paymentSuccessIcon = str;
    }

    public final String getPaymentSuccessMessage() {
        return this.paymentSuccessMessage;
    }

    public final void setPaymentSuccessMessage(String str) {
        this.paymentSuccessMessage = str;
    }

    public final MediaData getConfirmationMedia() {
        return this.confirmationMedia;
    }

    public final void setConfirmationMedia(MediaData mediaData) {
        this.confirmationMedia = mediaData;
    }

    public final DetailsButtons getButtons() {
        return this.buttons;
    }

    public final void setButtons(DetailsButtons detailsButtons) {
        this.buttons = detailsButtons;
    }

    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final void setStateAnalytics(StateAnalytics stateAnalytics) {
        this.stateAnalytics = stateAnalytics;
    }

    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final void setDismissAnalytics(DismissAnalytics dismissAnalytics) {
        this.dismissAnalytics = dismissAnalytics;
    }
}
