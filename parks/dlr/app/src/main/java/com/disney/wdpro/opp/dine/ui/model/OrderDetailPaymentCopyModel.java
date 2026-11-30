package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0088\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J$\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J$\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J$\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0096\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u00052#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R,\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R,\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentCopyModel;", OppStringUtils.EMPTY_STRING, "title", OppStringUtils.EMPTY_STRING, "placedOn", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "endingIn", "number", "disneyGiftCard", "disneyRewardsCard", "amountChargedWithApplePay", "amount", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getPlacedOn", "()Lkotlin/jvm/functions/Function1;", "getEndingIn", "getDisneyGiftCard", "getDisneyRewardsCard", "getAmountChargedWithApplePay", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderDetailPaymentCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final Function1<String, String> amountChargedWithApplePay;

    @NotNull
    private final String disneyGiftCard;

    @NotNull
    private final String disneyRewardsCard;

    @NotNull
    private final Function1<String, String> endingIn;

    @NotNull
    private final Function1<String, String> placedOn;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public OrderDetailPaymentCopyModel(@NotNull String str, @NotNull Function1<? super String, String> function1, @NotNull Function1<? super String, String> function2, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super String, String> function3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function1, "placedOn");
        Intrinsics.checkNotNullParameter(function2, "endingIn");
        Intrinsics.checkNotNullParameter(str2, "disneyGiftCard");
        Intrinsics.checkNotNullParameter(str3, "disneyRewardsCard");
        Intrinsics.checkNotNullParameter(function3, "amountChargedWithApplePay");
        this.title = str;
        this.placedOn = function1;
        this.endingIn = function2;
        this.disneyGiftCard = str2;
        this.disneyRewardsCard = str3;
        this.amountChargedWithApplePay = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderDetailPaymentCopyModel copy$default(OrderDetailPaymentCopyModel orderDetailPaymentCopyModel, String str, Function1 function1, Function1 function2, String str2, String str3, Function1 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderDetailPaymentCopyModel.title;
        }
        if ((i & 2) != 0) {
            function1 = orderDetailPaymentCopyModel.placedOn;
        }
        if ((i & 4) != 0) {
            function2 = orderDetailPaymentCopyModel.endingIn;
        }
        if ((i & 8) != 0) {
            str2 = orderDetailPaymentCopyModel.disneyGiftCard;
        }
        if ((i & 16) != 0) {
            str3 = orderDetailPaymentCopyModel.disneyRewardsCard;
        }
        if ((i & 32) != 0) {
            function3 = orderDetailPaymentCopyModel.amountChargedWithApplePay;
        }
        String str4 = str3;
        Function1 function4 = function3;
        return orderDetailPaymentCopyModel.copy(str, function1, function2, str2, str4, function4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final Function1<String, String> component2() {
        return this.placedOn;
    }

    @NotNull
    public final Function1<String, String> component3() {
        return this.endingIn;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisneyGiftCard() {
        return this.disneyGiftCard;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisneyRewardsCard() {
        return this.disneyRewardsCard;
    }

    @NotNull
    public final Function1<String, String> component6() {
        return this.amountChargedWithApplePay;
    }

    @NotNull
    public final OrderDetailPaymentCopyModel copy(@NotNull String title, @NotNull Function1<? super String, String> placedOn, @NotNull Function1<? super String, String> endingIn, @NotNull String disneyGiftCard, @NotNull String disneyRewardsCard, @NotNull Function1<? super String, String> amountChargedWithApplePay) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(placedOn, "placedOn");
        Intrinsics.checkNotNullParameter(endingIn, "endingIn");
        Intrinsics.checkNotNullParameter(disneyGiftCard, "disneyGiftCard");
        Intrinsics.checkNotNullParameter(disneyRewardsCard, "disneyRewardsCard");
        Intrinsics.checkNotNullParameter(amountChargedWithApplePay, "amountChargedWithApplePay");
        return new OrderDetailPaymentCopyModel(title, placedOn, endingIn, disneyGiftCard, disneyRewardsCard, amountChargedWithApplePay);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailPaymentCopyModel)) {
            return false;
        }
        OrderDetailPaymentCopyModel orderDetailPaymentCopyModel = (OrderDetailPaymentCopyModel) other;
        return Intrinsics.areEqual(this.title, orderDetailPaymentCopyModel.title) && Intrinsics.areEqual(this.placedOn, orderDetailPaymentCopyModel.placedOn) && Intrinsics.areEqual(this.endingIn, orderDetailPaymentCopyModel.endingIn) && Intrinsics.areEqual(this.disneyGiftCard, orderDetailPaymentCopyModel.disneyGiftCard) && Intrinsics.areEqual(this.disneyRewardsCard, orderDetailPaymentCopyModel.disneyRewardsCard) && Intrinsics.areEqual(this.amountChargedWithApplePay, orderDetailPaymentCopyModel.amountChargedWithApplePay);
    }

    @NotNull
    public final Function1<String, String> getAmountChargedWithApplePay() {
        return this.amountChargedWithApplePay;
    }

    @NotNull
    public final String getDisneyGiftCard() {
        return this.disneyGiftCard;
    }

    @NotNull
    public final String getDisneyRewardsCard() {
        return this.disneyRewardsCard;
    }

    @NotNull
    public final Function1<String, String> getEndingIn() {
        return this.endingIn;
    }

    @NotNull
    public final Function1<String, String> getPlacedOn() {
        return this.placedOn;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.placedOn.hashCode()) * 31) + this.endingIn.hashCode()) * 31) + this.disneyGiftCard.hashCode()) * 31) + this.disneyRewardsCard.hashCode()) * 31) + this.amountChargedWithApplePay.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderDetailPaymentCopyModel(title=" + this.title + ", placedOn=" + this.placedOn + ", endingIn=" + this.endingIn + ", disneyGiftCard=" + this.disneyGiftCard + ", disneyRewardsCard=" + this.disneyRewardsCard + ", amountChargedWithApplePay=" + this.amountChargedWithApplePay + ")";
    }
}
