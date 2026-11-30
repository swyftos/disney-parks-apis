package com.disney.wdpro.opp.dine.ui.widget;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003Jo\u0010#\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006*"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailsStatusCopyModel;", OppStringUtils.EMPTY_STRING, "pleaseArriveBefore", "Lkotlin/Function1;", OppStringUtils.EMPTY_STRING, "arriveMessageInactiveTitle", "arriveMessageInactiveSubtitle", "labelOrderNumber", "labelPickupLocation", "changeArrivalWindowCta", "cancelOrderCta", "arrivalWindowExpiredTitle", "arrivalWindowExpiredSubtitle", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPleaseArriveBefore", "()Lkotlin/jvm/functions/Function1;", "getArriveMessageInactiveTitle", "()Ljava/lang/String;", "getArriveMessageInactiveSubtitle", "getLabelOrderNumber", "getLabelPickupLocation", "getChangeArrivalWindowCta", "getCancelOrderCta", "getArrivalWindowExpiredTitle", "getArrivalWindowExpiredSubtitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderDetailsStatusCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String arrivalWindowExpiredSubtitle;

    @NotNull
    private final String arrivalWindowExpiredTitle;

    @NotNull
    private final String arriveMessageInactiveSubtitle;

    @NotNull
    private final String arriveMessageInactiveTitle;

    @NotNull
    private final String cancelOrderCta;

    @NotNull
    private final String changeArrivalWindowCta;

    @NotNull
    private final String labelOrderNumber;

    @NotNull
    private final String labelPickupLocation;

    @NotNull
    private final Function1<String, String> pleaseArriveBefore;

    /* JADX WARN: Multi-variable type inference failed */
    public OrderDetailsStatusCopyModel(@NotNull Function1<? super String, String> function1, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(function1, "pleaseArriveBefore");
        Intrinsics.checkNotNullParameter(str, "arriveMessageInactiveTitle");
        Intrinsics.checkNotNullParameter(str2, "arriveMessageInactiveSubtitle");
        Intrinsics.checkNotNullParameter(str3, "labelOrderNumber");
        Intrinsics.checkNotNullParameter(str4, "labelPickupLocation");
        Intrinsics.checkNotNullParameter(str5, "changeArrivalWindowCta");
        Intrinsics.checkNotNullParameter(str6, "cancelOrderCta");
        Intrinsics.checkNotNullParameter(str7, "arrivalWindowExpiredTitle");
        Intrinsics.checkNotNullParameter(str8, "arrivalWindowExpiredSubtitle");
        this.pleaseArriveBefore = function1;
        this.arriveMessageInactiveTitle = str;
        this.arriveMessageInactiveSubtitle = str2;
        this.labelOrderNumber = str3;
        this.labelPickupLocation = str4;
        this.changeArrivalWindowCta = str5;
        this.cancelOrderCta = str6;
        this.arrivalWindowExpiredTitle = str7;
        this.arrivalWindowExpiredSubtitle = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderDetailsStatusCopyModel copy$default(OrderDetailsStatusCopyModel orderDetailsStatusCopyModel, Function1 function1, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = orderDetailsStatusCopyModel.pleaseArriveBefore;
        }
        if ((i & 2) != 0) {
            str = orderDetailsStatusCopyModel.arriveMessageInactiveTitle;
        }
        if ((i & 4) != 0) {
            str2 = orderDetailsStatusCopyModel.arriveMessageInactiveSubtitle;
        }
        if ((i & 8) != 0) {
            str3 = orderDetailsStatusCopyModel.labelOrderNumber;
        }
        if ((i & 16) != 0) {
            str4 = orderDetailsStatusCopyModel.labelPickupLocation;
        }
        if ((i & 32) != 0) {
            str5 = orderDetailsStatusCopyModel.changeArrivalWindowCta;
        }
        if ((i & 64) != 0) {
            str6 = orderDetailsStatusCopyModel.cancelOrderCta;
        }
        if ((i & 128) != 0) {
            str7 = orderDetailsStatusCopyModel.arrivalWindowExpiredTitle;
        }
        if ((i & 256) != 0) {
            str8 = orderDetailsStatusCopyModel.arrivalWindowExpiredSubtitle;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return orderDetailsStatusCopyModel.copy(function1, str, str14, str3, str13, str11, str12, str9, str10);
    }

    @NotNull
    public final Function1<String, String> component1() {
        return this.pleaseArriveBefore;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArriveMessageInactiveTitle() {
        return this.arriveMessageInactiveTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArriveMessageInactiveSubtitle() {
        return this.arriveMessageInactiveSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelOrderNumber() {
        return this.labelOrderNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabelPickupLocation() {
        return this.labelPickupLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChangeArrivalWindowCta() {
        return this.changeArrivalWindowCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCancelOrderCta() {
        return this.cancelOrderCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getArrivalWindowExpiredTitle() {
        return this.arrivalWindowExpiredTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getArrivalWindowExpiredSubtitle() {
        return this.arrivalWindowExpiredSubtitle;
    }

    @NotNull
    public final OrderDetailsStatusCopyModel copy(@NotNull Function1<? super String, String> pleaseArriveBefore, @NotNull String arriveMessageInactiveTitle, @NotNull String arriveMessageInactiveSubtitle, @NotNull String labelOrderNumber, @NotNull String labelPickupLocation, @NotNull String changeArrivalWindowCta, @NotNull String cancelOrderCta, @NotNull String arrivalWindowExpiredTitle, @NotNull String arrivalWindowExpiredSubtitle) {
        Intrinsics.checkNotNullParameter(pleaseArriveBefore, "pleaseArriveBefore");
        Intrinsics.checkNotNullParameter(arriveMessageInactiveTitle, "arriveMessageInactiveTitle");
        Intrinsics.checkNotNullParameter(arriveMessageInactiveSubtitle, "arriveMessageInactiveSubtitle");
        Intrinsics.checkNotNullParameter(labelOrderNumber, "labelOrderNumber");
        Intrinsics.checkNotNullParameter(labelPickupLocation, "labelPickupLocation");
        Intrinsics.checkNotNullParameter(changeArrivalWindowCta, "changeArrivalWindowCta");
        Intrinsics.checkNotNullParameter(cancelOrderCta, "cancelOrderCta");
        Intrinsics.checkNotNullParameter(arrivalWindowExpiredTitle, "arrivalWindowExpiredTitle");
        Intrinsics.checkNotNullParameter(arrivalWindowExpiredSubtitle, "arrivalWindowExpiredSubtitle");
        return new OrderDetailsStatusCopyModel(pleaseArriveBefore, arriveMessageInactiveTitle, arriveMessageInactiveSubtitle, labelOrderNumber, labelPickupLocation, changeArrivalWindowCta, cancelOrderCta, arrivalWindowExpiredTitle, arrivalWindowExpiredSubtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailsStatusCopyModel)) {
            return false;
        }
        OrderDetailsStatusCopyModel orderDetailsStatusCopyModel = (OrderDetailsStatusCopyModel) other;
        return Intrinsics.areEqual(this.pleaseArriveBefore, orderDetailsStatusCopyModel.pleaseArriveBefore) && Intrinsics.areEqual(this.arriveMessageInactiveTitle, orderDetailsStatusCopyModel.arriveMessageInactiveTitle) && Intrinsics.areEqual(this.arriveMessageInactiveSubtitle, orderDetailsStatusCopyModel.arriveMessageInactiveSubtitle) && Intrinsics.areEqual(this.labelOrderNumber, orderDetailsStatusCopyModel.labelOrderNumber) && Intrinsics.areEqual(this.labelPickupLocation, orderDetailsStatusCopyModel.labelPickupLocation) && Intrinsics.areEqual(this.changeArrivalWindowCta, orderDetailsStatusCopyModel.changeArrivalWindowCta) && Intrinsics.areEqual(this.cancelOrderCta, orderDetailsStatusCopyModel.cancelOrderCta) && Intrinsics.areEqual(this.arrivalWindowExpiredTitle, orderDetailsStatusCopyModel.arrivalWindowExpiredTitle) && Intrinsics.areEqual(this.arrivalWindowExpiredSubtitle, orderDetailsStatusCopyModel.arrivalWindowExpiredSubtitle);
    }

    @NotNull
    public final String getArrivalWindowExpiredSubtitle() {
        return this.arrivalWindowExpiredSubtitle;
    }

    @NotNull
    public final String getArrivalWindowExpiredTitle() {
        return this.arrivalWindowExpiredTitle;
    }

    @NotNull
    public final String getArriveMessageInactiveSubtitle() {
        return this.arriveMessageInactiveSubtitle;
    }

    @NotNull
    public final String getArriveMessageInactiveTitle() {
        return this.arriveMessageInactiveTitle;
    }

    @NotNull
    public final String getCancelOrderCta() {
        return this.cancelOrderCta;
    }

    @NotNull
    public final String getChangeArrivalWindowCta() {
        return this.changeArrivalWindowCta;
    }

    @NotNull
    public final String getLabelOrderNumber() {
        return this.labelOrderNumber;
    }

    @NotNull
    public final String getLabelPickupLocation() {
        return this.labelPickupLocation;
    }

    @NotNull
    public final Function1<String, String> getPleaseArriveBefore() {
        return this.pleaseArriveBefore;
    }

    public int hashCode() {
        return (((((((((((((((this.pleaseArriveBefore.hashCode() * 31) + this.arriveMessageInactiveTitle.hashCode()) * 31) + this.arriveMessageInactiveSubtitle.hashCode()) * 31) + this.labelOrderNumber.hashCode()) * 31) + this.labelPickupLocation.hashCode()) * 31) + this.changeArrivalWindowCta.hashCode()) * 31) + this.cancelOrderCta.hashCode()) * 31) + this.arrivalWindowExpiredTitle.hashCode()) * 31) + this.arrivalWindowExpiredSubtitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderDetailsStatusCopyModel(pleaseArriveBefore=" + this.pleaseArriveBefore + ", arriveMessageInactiveTitle=" + this.arriveMessageInactiveTitle + ", arriveMessageInactiveSubtitle=" + this.arriveMessageInactiveSubtitle + ", labelOrderNumber=" + this.labelOrderNumber + ", labelPickupLocation=" + this.labelPickupLocation + ", changeArrivalWindowCta=" + this.changeArrivalWindowCta + ", cancelOrderCta=" + this.cancelOrderCta + ", arrivalWindowExpiredTitle=" + this.arrivalWindowExpiredTitle + ", arrivalWindowExpiredSubtitle=" + this.arrivalWindowExpiredSubtitle + ")";
    }
}
