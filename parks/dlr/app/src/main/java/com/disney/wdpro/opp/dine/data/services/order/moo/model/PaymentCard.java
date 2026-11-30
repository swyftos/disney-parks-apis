package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "cardType", "", "lastFourDigits", "cardBrandName", "expirationDate", "isApplePay", "", "amountInCents", "", "token", "transactionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;)V", "getCardType", "()Ljava/lang/String;", "getLastFourDigits", "getCardBrandName", "getExpirationDate", "()Z", "getAmountInCents", "()I", "getToken", "getTransactionType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentCard implements OppSerializable {
    public static final int $stable = 0;
    private final int amountInCents;

    @NotNull
    private final String cardBrandName;

    @NotNull
    private final String cardType;

    @NotNull
    private final String expirationDate;
    private final boolean isApplePay;

    @NotNull
    private final String lastFourDigits;

    @Nullable
    private final String token;

    @Nullable
    private final String transactionType;

    public PaymentCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, int i, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str, "cardType");
        Intrinsics.checkNotNullParameter(str2, "lastFourDigits");
        Intrinsics.checkNotNullParameter(str3, "cardBrandName");
        Intrinsics.checkNotNullParameter(str4, "expirationDate");
        this.cardType = str;
        this.lastFourDigits = str2;
        this.cardBrandName = str3;
        this.expirationDate = str4;
        this.isApplePay = z;
        this.amountInCents = i;
        this.token = str5;
        this.transactionType = str6;
    }

    public final int getAmountInCents() {
        return this.amountInCents;
    }

    @NotNull
    public final String getCardBrandName() {
        return this.cardBrandName;
    }

    @NotNull
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    public final String getLastFourDigits() {
        return this.lastFourDigits;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final String getTransactionType() {
        return this.transactionType;
    }

    /* JADX INFO: renamed from: isApplePay, reason: from getter */
    public final boolean getIsApplePay() {
        return this.isApplePay;
    }
}
