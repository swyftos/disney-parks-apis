package com.disney.wdpro.sag.confirmation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J³\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001J\u0006\u0010<\u001a\u00020=J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020=HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\u0016\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020=R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006I"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/model/OrderConfirmationCodeContentModel;", "Landroid/os/Parcelable;", "headerDisclaimer", "", "title", "buttonImDone", "headerThankYou", "headerShowThisCode", "labelCurrentTime", "labelPurchased", "labelOrderId", "labelTotalItems", "labelTotalPrice", "paymentSummaryModel", "Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "labelGift", "labelReward", "labelCardFormat", "labelPlacedOn", "errorTitle", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeaderDisclaimer", "()Ljava/lang/String;", "getTitle", "getButtonImDone", "getHeaderThankYou", "getHeaderShowThisCode", "getLabelCurrentTime", "getLabelPurchased", "getLabelOrderId", "getLabelTotalItems", "getLabelTotalPrice", "getPaymentSummaryModel", "()Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "getLabelGift", "getLabelReward", "getLabelCardFormat", "getLabelPlacedOn", "getErrorTitle", "getErrorMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderConfirmationCodeContentModel implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrderConfirmationCodeContentModel> CREATOR = new Creator();

    @NotNull
    private final String buttonImDone;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String errorTitle;

    @NotNull
    private final String headerDisclaimer;

    @NotNull
    private final String headerShowThisCode;

    @NotNull
    private final String headerThankYou;

    @NotNull
    private final String labelCardFormat;

    @NotNull
    private final String labelCurrentTime;

    @NotNull
    private final String labelGift;

    @NotNull
    private final String labelOrderId;

    @NotNull
    private final String labelPlacedOn;

    @NotNull
    private final String labelPurchased;

    @NotNull
    private final String labelReward;

    @NotNull
    private final String labelTotalItems;

    @NotNull
    private final String labelTotalPrice;

    @NotNull
    private final PaymentSummaryModel paymentSummaryModel;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderConfirmationCodeContentModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderConfirmationCodeContentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrderConfirmationCodeContentModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PaymentSummaryModel.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderConfirmationCodeContentModel[] newArray(int i) {
            return new OrderConfirmationCodeContentModel[i];
        }
    }

    public OrderConfirmationCodeContentModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull PaymentSummaryModel paymentSummaryModel, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16) {
        Intrinsics.checkNotNullParameter(str, "headerDisclaimer");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "buttonImDone");
        Intrinsics.checkNotNullParameter(str4, "headerThankYou");
        Intrinsics.checkNotNullParameter(str5, "headerShowThisCode");
        Intrinsics.checkNotNullParameter(str6, "labelCurrentTime");
        Intrinsics.checkNotNullParameter(str7, "labelPurchased");
        Intrinsics.checkNotNullParameter(str8, "labelOrderId");
        Intrinsics.checkNotNullParameter(str9, "labelTotalItems");
        Intrinsics.checkNotNullParameter(str10, "labelTotalPrice");
        Intrinsics.checkNotNullParameter(paymentSummaryModel, "paymentSummaryModel");
        Intrinsics.checkNotNullParameter(str11, "labelGift");
        Intrinsics.checkNotNullParameter(str12, "labelReward");
        Intrinsics.checkNotNullParameter(str13, "labelCardFormat");
        Intrinsics.checkNotNullParameter(str14, "labelPlacedOn");
        Intrinsics.checkNotNullParameter(str15, "errorTitle");
        Intrinsics.checkNotNullParameter(str16, "errorMessage");
        this.headerDisclaimer = str;
        this.title = str2;
        this.buttonImDone = str3;
        this.headerThankYou = str4;
        this.headerShowThisCode = str5;
        this.labelCurrentTime = str6;
        this.labelPurchased = str7;
        this.labelOrderId = str8;
        this.labelTotalItems = str9;
        this.labelTotalPrice = str10;
        this.paymentSummaryModel = paymentSummaryModel;
        this.labelGift = str11;
        this.labelReward = str12;
        this.labelCardFormat = str13;
        this.labelPlacedOn = str14;
        this.errorTitle = str15;
        this.errorMessage = str16;
    }

    public static /* synthetic */ OrderConfirmationCodeContentModel copy$default(OrderConfirmationCodeContentModel orderConfirmationCodeContentModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, PaymentSummaryModel paymentSummaryModel, String str11, String str12, String str13, String str14, String str15, String str16, int i, Object obj) {
        String str17;
        String str18;
        String str19 = (i & 1) != 0 ? orderConfirmationCodeContentModel.headerDisclaimer : str;
        String str20 = (i & 2) != 0 ? orderConfirmationCodeContentModel.title : str2;
        String str21 = (i & 4) != 0 ? orderConfirmationCodeContentModel.buttonImDone : str3;
        String str22 = (i & 8) != 0 ? orderConfirmationCodeContentModel.headerThankYou : str4;
        String str23 = (i & 16) != 0 ? orderConfirmationCodeContentModel.headerShowThisCode : str5;
        String str24 = (i & 32) != 0 ? orderConfirmationCodeContentModel.labelCurrentTime : str6;
        String str25 = (i & 64) != 0 ? orderConfirmationCodeContentModel.labelPurchased : str7;
        String str26 = (i & 128) != 0 ? orderConfirmationCodeContentModel.labelOrderId : str8;
        String str27 = (i & 256) != 0 ? orderConfirmationCodeContentModel.labelTotalItems : str9;
        String str28 = (i & 512) != 0 ? orderConfirmationCodeContentModel.labelTotalPrice : str10;
        PaymentSummaryModel paymentSummaryModel2 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? orderConfirmationCodeContentModel.paymentSummaryModel : paymentSummaryModel;
        String str29 = (i & 2048) != 0 ? orderConfirmationCodeContentModel.labelGift : str11;
        String str30 = (i & 4096) != 0 ? orderConfirmationCodeContentModel.labelReward : str12;
        String str31 = (i & 8192) != 0 ? orderConfirmationCodeContentModel.labelCardFormat : str13;
        String str32 = str19;
        String str33 = (i & 16384) != 0 ? orderConfirmationCodeContentModel.labelPlacedOn : str14;
        String str34 = (i & 32768) != 0 ? orderConfirmationCodeContentModel.errorTitle : str15;
        if ((i & 65536) != 0) {
            str18 = str34;
            str17 = orderConfirmationCodeContentModel.errorMessage;
        } else {
            str17 = str16;
            str18 = str34;
        }
        return orderConfirmationCodeContentModel.copy(str32, str20, str21, str22, str23, str24, str25, str26, str27, str28, paymentSummaryModel2, str29, str30, str31, str33, str18, str17);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderDisclaimer() {
        return this.headerDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLabelTotalPrice() {
        return this.labelTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PaymentSummaryModel getPaymentSummaryModel() {
        return this.paymentSummaryModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLabelGift() {
        return this.labelGift;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLabelReward() {
        return this.labelReward;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLabelCardFormat() {
        return this.labelCardFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getLabelPlacedOn() {
        return this.labelPlacedOn;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonImDone() {
        return this.buttonImDone;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderThankYou() {
        return this.headerThankYou;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeaderShowThisCode() {
        return this.headerShowThisCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLabelCurrentTime() {
        return this.labelCurrentTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLabelPurchased() {
        return this.labelPurchased;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLabelOrderId() {
        return this.labelOrderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabelTotalItems() {
        return this.labelTotalItems;
    }

    @NotNull
    public final OrderConfirmationCodeContentModel copy(@NotNull String headerDisclaimer, @NotNull String title, @NotNull String buttonImDone, @NotNull String headerThankYou, @NotNull String headerShowThisCode, @NotNull String labelCurrentTime, @NotNull String labelPurchased, @NotNull String labelOrderId, @NotNull String labelTotalItems, @NotNull String labelTotalPrice, @NotNull PaymentSummaryModel paymentSummaryModel, @NotNull String labelGift, @NotNull String labelReward, @NotNull String labelCardFormat, @NotNull String labelPlacedOn, @NotNull String errorTitle, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(headerDisclaimer, "headerDisclaimer");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttonImDone, "buttonImDone");
        Intrinsics.checkNotNullParameter(headerThankYou, "headerThankYou");
        Intrinsics.checkNotNullParameter(headerShowThisCode, "headerShowThisCode");
        Intrinsics.checkNotNullParameter(labelCurrentTime, "labelCurrentTime");
        Intrinsics.checkNotNullParameter(labelPurchased, "labelPurchased");
        Intrinsics.checkNotNullParameter(labelOrderId, "labelOrderId");
        Intrinsics.checkNotNullParameter(labelTotalItems, "labelTotalItems");
        Intrinsics.checkNotNullParameter(labelTotalPrice, "labelTotalPrice");
        Intrinsics.checkNotNullParameter(paymentSummaryModel, "paymentSummaryModel");
        Intrinsics.checkNotNullParameter(labelGift, "labelGift");
        Intrinsics.checkNotNullParameter(labelReward, "labelReward");
        Intrinsics.checkNotNullParameter(labelCardFormat, "labelCardFormat");
        Intrinsics.checkNotNullParameter(labelPlacedOn, "labelPlacedOn");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new OrderConfirmationCodeContentModel(headerDisclaimer, title, buttonImDone, headerThankYou, headerShowThisCode, labelCurrentTime, labelPurchased, labelOrderId, labelTotalItems, labelTotalPrice, paymentSummaryModel, labelGift, labelReward, labelCardFormat, labelPlacedOn, errorTitle, errorMessage);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderConfirmationCodeContentModel)) {
            return false;
        }
        OrderConfirmationCodeContentModel orderConfirmationCodeContentModel = (OrderConfirmationCodeContentModel) other;
        return Intrinsics.areEqual(this.headerDisclaimer, orderConfirmationCodeContentModel.headerDisclaimer) && Intrinsics.areEqual(this.title, orderConfirmationCodeContentModel.title) && Intrinsics.areEqual(this.buttonImDone, orderConfirmationCodeContentModel.buttonImDone) && Intrinsics.areEqual(this.headerThankYou, orderConfirmationCodeContentModel.headerThankYou) && Intrinsics.areEqual(this.headerShowThisCode, orderConfirmationCodeContentModel.headerShowThisCode) && Intrinsics.areEqual(this.labelCurrentTime, orderConfirmationCodeContentModel.labelCurrentTime) && Intrinsics.areEqual(this.labelPurchased, orderConfirmationCodeContentModel.labelPurchased) && Intrinsics.areEqual(this.labelOrderId, orderConfirmationCodeContentModel.labelOrderId) && Intrinsics.areEqual(this.labelTotalItems, orderConfirmationCodeContentModel.labelTotalItems) && Intrinsics.areEqual(this.labelTotalPrice, orderConfirmationCodeContentModel.labelTotalPrice) && Intrinsics.areEqual(this.paymentSummaryModel, orderConfirmationCodeContentModel.paymentSummaryModel) && Intrinsics.areEqual(this.labelGift, orderConfirmationCodeContentModel.labelGift) && Intrinsics.areEqual(this.labelReward, orderConfirmationCodeContentModel.labelReward) && Intrinsics.areEqual(this.labelCardFormat, orderConfirmationCodeContentModel.labelCardFormat) && Intrinsics.areEqual(this.labelPlacedOn, orderConfirmationCodeContentModel.labelPlacedOn) && Intrinsics.areEqual(this.errorTitle, orderConfirmationCodeContentModel.errorTitle) && Intrinsics.areEqual(this.errorMessage, orderConfirmationCodeContentModel.errorMessage);
    }

    @NotNull
    public final String getButtonImDone() {
        return this.buttonImDone;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @NotNull
    public final String getHeaderDisclaimer() {
        return this.headerDisclaimer;
    }

    @NotNull
    public final String getHeaderShowThisCode() {
        return this.headerShowThisCode;
    }

    @NotNull
    public final String getHeaderThankYou() {
        return this.headerThankYou;
    }

    @NotNull
    public final String getLabelCardFormat() {
        return this.labelCardFormat;
    }

    @NotNull
    public final String getLabelCurrentTime() {
        return this.labelCurrentTime;
    }

    @NotNull
    public final String getLabelGift() {
        return this.labelGift;
    }

    @NotNull
    public final String getLabelOrderId() {
        return this.labelOrderId;
    }

    @NotNull
    public final String getLabelPlacedOn() {
        return this.labelPlacedOn;
    }

    @NotNull
    public final String getLabelPurchased() {
        return this.labelPurchased;
    }

    @NotNull
    public final String getLabelReward() {
        return this.labelReward;
    }

    @NotNull
    public final String getLabelTotalItems() {
        return this.labelTotalItems;
    }

    @NotNull
    public final String getLabelTotalPrice() {
        return this.labelTotalPrice;
    }

    @NotNull
    public final PaymentSummaryModel getPaymentSummaryModel() {
        return this.paymentSummaryModel;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.headerDisclaimer.hashCode() * 31) + this.title.hashCode()) * 31) + this.buttonImDone.hashCode()) * 31) + this.headerThankYou.hashCode()) * 31) + this.headerShowThisCode.hashCode()) * 31) + this.labelCurrentTime.hashCode()) * 31) + this.labelPurchased.hashCode()) * 31) + this.labelOrderId.hashCode()) * 31) + this.labelTotalItems.hashCode()) * 31) + this.labelTotalPrice.hashCode()) * 31) + this.paymentSummaryModel.hashCode()) * 31) + this.labelGift.hashCode()) * 31) + this.labelReward.hashCode()) * 31) + this.labelCardFormat.hashCode()) * 31) + this.labelPlacedOn.hashCode()) * 31) + this.errorTitle.hashCode()) * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderConfirmationCodeContentModel(headerDisclaimer=" + this.headerDisclaimer + ", title=" + this.title + ", buttonImDone=" + this.buttonImDone + ", headerThankYou=" + this.headerThankYou + ", headerShowThisCode=" + this.headerShowThisCode + ", labelCurrentTime=" + this.labelCurrentTime + ", labelPurchased=" + this.labelPurchased + ", labelOrderId=" + this.labelOrderId + ", labelTotalItems=" + this.labelTotalItems + ", labelTotalPrice=" + this.labelTotalPrice + ", paymentSummaryModel=" + this.paymentSummaryModel + ", labelGift=" + this.labelGift + ", labelReward=" + this.labelReward + ", labelCardFormat=" + this.labelCardFormat + ", labelPlacedOn=" + this.labelPlacedOn + ", errorTitle=" + this.errorTitle + ", errorMessage=" + this.errorMessage + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.headerDisclaimer);
        dest.writeString(this.title);
        dest.writeString(this.buttonImDone);
        dest.writeString(this.headerThankYou);
        dest.writeString(this.headerShowThisCode);
        dest.writeString(this.labelCurrentTime);
        dest.writeString(this.labelPurchased);
        dest.writeString(this.labelOrderId);
        dest.writeString(this.labelTotalItems);
        dest.writeString(this.labelTotalPrice);
        this.paymentSummaryModel.writeToParcel(dest, flags);
        dest.writeString(this.labelGift);
        dest.writeString(this.labelReward);
        dest.writeString(this.labelCardFormat);
        dest.writeString(this.labelPlacedOn);
        dest.writeString(this.errorTitle);
        dest.writeString(this.errorMessage);
    }
}
