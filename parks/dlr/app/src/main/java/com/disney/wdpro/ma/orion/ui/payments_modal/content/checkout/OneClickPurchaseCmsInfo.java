package com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "", "oneClickPurchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "secondsBeforeExpiryToShowWarning", "", "paymentFullScreenLoader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "oneClickGeniePlusExpiry", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;ILcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;J)V", "getOneClickPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "getSecondsBeforeExpiryToShowWarning", "()I", "getPaymentFullScreenLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "getOneClickGeniePlusExpiry", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneClickPurchaseCmsInfo {
    public static final int $stable = 8;
    private final long oneClickGeniePlusExpiry;

    @NotNull
    private final OneClickPurchase oneClickPurchase;

    @NotNull
    private final PaymentFullScreenLoader paymentFullScreenLoader;
    private final int secondsBeforeExpiryToShowWarning;

    public OneClickPurchaseCmsInfo(@NotNull OneClickPurchase oneClickPurchase, int i, @NotNull PaymentFullScreenLoader paymentFullScreenLoader, long j) {
        Intrinsics.checkNotNullParameter(oneClickPurchase, "oneClickPurchase");
        Intrinsics.checkNotNullParameter(paymentFullScreenLoader, "paymentFullScreenLoader");
        this.oneClickPurchase = oneClickPurchase;
        this.secondsBeforeExpiryToShowWarning = i;
        this.paymentFullScreenLoader = paymentFullScreenLoader;
        this.oneClickGeniePlusExpiry = j;
    }

    public static /* synthetic */ OneClickPurchaseCmsInfo copy$default(OneClickPurchaseCmsInfo oneClickPurchaseCmsInfo, OneClickPurchase oneClickPurchase, int i, PaymentFullScreenLoader paymentFullScreenLoader, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            oneClickPurchase = oneClickPurchaseCmsInfo.oneClickPurchase;
        }
        if ((i2 & 2) != 0) {
            i = oneClickPurchaseCmsInfo.secondsBeforeExpiryToShowWarning;
        }
        if ((i2 & 4) != 0) {
            paymentFullScreenLoader = oneClickPurchaseCmsInfo.paymentFullScreenLoader;
        }
        if ((i2 & 8) != 0) {
            j = oneClickPurchaseCmsInfo.oneClickGeniePlusExpiry;
        }
        PaymentFullScreenLoader paymentFullScreenLoader2 = paymentFullScreenLoader;
        return oneClickPurchaseCmsInfo.copy(oneClickPurchase, i, paymentFullScreenLoader2, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OneClickPurchase getOneClickPurchase() {
        return this.oneClickPurchase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSecondsBeforeExpiryToShowWarning() {
        return this.secondsBeforeExpiryToShowWarning;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentFullScreenLoader getPaymentFullScreenLoader() {
        return this.paymentFullScreenLoader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @NotNull
    public final OneClickPurchaseCmsInfo copy(@NotNull OneClickPurchase oneClickPurchase, int secondsBeforeExpiryToShowWarning, @NotNull PaymentFullScreenLoader paymentFullScreenLoader, long oneClickGeniePlusExpiry) {
        Intrinsics.checkNotNullParameter(oneClickPurchase, "oneClickPurchase");
        Intrinsics.checkNotNullParameter(paymentFullScreenLoader, "paymentFullScreenLoader");
        return new OneClickPurchaseCmsInfo(oneClickPurchase, secondsBeforeExpiryToShowWarning, paymentFullScreenLoader, oneClickGeniePlusExpiry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickPurchaseCmsInfo)) {
            return false;
        }
        OneClickPurchaseCmsInfo oneClickPurchaseCmsInfo = (OneClickPurchaseCmsInfo) other;
        return Intrinsics.areEqual(this.oneClickPurchase, oneClickPurchaseCmsInfo.oneClickPurchase) && this.secondsBeforeExpiryToShowWarning == oneClickPurchaseCmsInfo.secondsBeforeExpiryToShowWarning && Intrinsics.areEqual(this.paymentFullScreenLoader, oneClickPurchaseCmsInfo.paymentFullScreenLoader) && this.oneClickGeniePlusExpiry == oneClickPurchaseCmsInfo.oneClickGeniePlusExpiry;
    }

    public final long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @NotNull
    public final OneClickPurchase getOneClickPurchase() {
        return this.oneClickPurchase;
    }

    @NotNull
    public final PaymentFullScreenLoader getPaymentFullScreenLoader() {
        return this.paymentFullScreenLoader;
    }

    public final int getSecondsBeforeExpiryToShowWarning() {
        return this.secondsBeforeExpiryToShowWarning;
    }

    public int hashCode() {
        return (((((this.oneClickPurchase.hashCode() * 31) + Integer.hashCode(this.secondsBeforeExpiryToShowWarning)) * 31) + this.paymentFullScreenLoader.hashCode()) * 31) + Long.hashCode(this.oneClickGeniePlusExpiry);
    }

    @NotNull
    public String toString() {
        return "OneClickPurchaseCmsInfo(oneClickPurchase=" + this.oneClickPurchase + ", secondsBeforeExpiryToShowWarning=" + this.secondsBeforeExpiryToShowWarning + ", paymentFullScreenLoader=" + this.paymentFullScreenLoader + ", oneClickGeniePlusExpiry=" + this.oneClickGeniePlusExpiry + ")";
    }
}
