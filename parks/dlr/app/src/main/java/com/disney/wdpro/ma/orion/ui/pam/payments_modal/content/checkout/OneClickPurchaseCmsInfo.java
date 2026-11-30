package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OneClickContainer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Purchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OneClickErrorsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0019\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0015HÆ\u0003J{\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0005HÖ\u0001J\t\u00108\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "", "oneClickPurchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "secondsBeforeExpiryToShowWarning", "", "paymentFullScreenLoader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "oneClickGeniePlusExpiry", "", "confirm", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "paymentCardAssets", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "oneClickErrors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;", "pamOneClickData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "pamPurchaseData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;ILcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;JLcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;)V", "getOneClickPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "getSecondsBeforeExpiryToShowWarning", "()I", "getPaymentFullScreenLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "getOneClickGeniePlusExpiry", "()J", "getConfirm", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "getPaymentCardAssets", "()Ljava/util/Map;", "getOneClickErrors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;", "getPamOneClickData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "getPamPurchaseData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneClickPurchaseCmsInfo {
    public static final int $stable = 8;

    @Nullable
    private final ConfirmRawData confirm;

    @Nullable
    private final OneClickErrorsRawData oneClickErrors;
    private final long oneClickGeniePlusExpiry;

    @NotNull
    private final OneClickPurchase oneClickPurchase;

    @Nullable
    private final OneClickContainer pamOneClickData;

    @Nullable
    private final Purchase pamPurchaseData;

    @Nullable
    private final Map<String, AssetsRawData> paymentCardAssets;

    @NotNull
    private final PaymentFullScreenLoader paymentFullScreenLoader;
    private final int secondsBeforeExpiryToShowWarning;

    public OneClickPurchaseCmsInfo(@NotNull OneClickPurchase oneClickPurchase, int i, @NotNull PaymentFullScreenLoader paymentFullScreenLoader, long j, @Nullable ConfirmRawData confirmRawData, @Nullable Map<String, AssetsRawData> map, @Nullable OneClickErrorsRawData oneClickErrorsRawData, @Nullable OneClickContainer oneClickContainer, @Nullable Purchase purchase) {
        Intrinsics.checkNotNullParameter(oneClickPurchase, "oneClickPurchase");
        Intrinsics.checkNotNullParameter(paymentFullScreenLoader, "paymentFullScreenLoader");
        this.oneClickPurchase = oneClickPurchase;
        this.secondsBeforeExpiryToShowWarning = i;
        this.paymentFullScreenLoader = paymentFullScreenLoader;
        this.oneClickGeniePlusExpiry = j;
        this.confirm = confirmRawData;
        this.paymentCardAssets = map;
        this.oneClickErrors = oneClickErrorsRawData;
        this.pamOneClickData = oneClickContainer;
        this.pamPurchaseData = purchase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OneClickPurchaseCmsInfo copy$default(OneClickPurchaseCmsInfo oneClickPurchaseCmsInfo, OneClickPurchase oneClickPurchase, int i, PaymentFullScreenLoader paymentFullScreenLoader, long j, ConfirmRawData confirmRawData, Map map, OneClickErrorsRawData oneClickErrorsRawData, OneClickContainer oneClickContainer, Purchase purchase, int i2, Object obj) {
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
        if ((i2 & 16) != 0) {
            confirmRawData = oneClickPurchaseCmsInfo.confirm;
        }
        if ((i2 & 32) != 0) {
            map = oneClickPurchaseCmsInfo.paymentCardAssets;
        }
        if ((i2 & 64) != 0) {
            oneClickErrorsRawData = oneClickPurchaseCmsInfo.oneClickErrors;
        }
        if ((i2 & 128) != 0) {
            oneClickContainer = oneClickPurchaseCmsInfo.pamOneClickData;
        }
        if ((i2 & 256) != 0) {
            purchase = oneClickPurchaseCmsInfo.pamPurchaseData;
        }
        Purchase purchase2 = purchase;
        OneClickErrorsRawData oneClickErrorsRawData2 = oneClickErrorsRawData;
        ConfirmRawData confirmRawData2 = confirmRawData;
        long j2 = j;
        PaymentFullScreenLoader paymentFullScreenLoader2 = paymentFullScreenLoader;
        return oneClickPurchaseCmsInfo.copy(oneClickPurchase, i, paymentFullScreenLoader2, j2, confirmRawData2, map, oneClickErrorsRawData2, oneClickContainer, purchase2);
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

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ConfirmRawData getConfirm() {
        return this.confirm;
    }

    @Nullable
    public final Map<String, AssetsRawData> component6() {
        return this.paymentCardAssets;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OneClickErrorsRawData getOneClickErrors() {
        return this.oneClickErrors;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OneClickContainer getPamOneClickData() {
        return this.pamOneClickData;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Purchase getPamPurchaseData() {
        return this.pamPurchaseData;
    }

    @NotNull
    public final OneClickPurchaseCmsInfo copy(@NotNull OneClickPurchase oneClickPurchase, int secondsBeforeExpiryToShowWarning, @NotNull PaymentFullScreenLoader paymentFullScreenLoader, long oneClickGeniePlusExpiry, @Nullable ConfirmRawData confirm, @Nullable Map<String, AssetsRawData> paymentCardAssets, @Nullable OneClickErrorsRawData oneClickErrors, @Nullable OneClickContainer pamOneClickData, @Nullable Purchase pamPurchaseData) {
        Intrinsics.checkNotNullParameter(oneClickPurchase, "oneClickPurchase");
        Intrinsics.checkNotNullParameter(paymentFullScreenLoader, "paymentFullScreenLoader");
        return new OneClickPurchaseCmsInfo(oneClickPurchase, secondsBeforeExpiryToShowWarning, paymentFullScreenLoader, oneClickGeniePlusExpiry, confirm, paymentCardAssets, oneClickErrors, pamOneClickData, pamPurchaseData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickPurchaseCmsInfo)) {
            return false;
        }
        OneClickPurchaseCmsInfo oneClickPurchaseCmsInfo = (OneClickPurchaseCmsInfo) other;
        return Intrinsics.areEqual(this.oneClickPurchase, oneClickPurchaseCmsInfo.oneClickPurchase) && this.secondsBeforeExpiryToShowWarning == oneClickPurchaseCmsInfo.secondsBeforeExpiryToShowWarning && Intrinsics.areEqual(this.paymentFullScreenLoader, oneClickPurchaseCmsInfo.paymentFullScreenLoader) && this.oneClickGeniePlusExpiry == oneClickPurchaseCmsInfo.oneClickGeniePlusExpiry && Intrinsics.areEqual(this.confirm, oneClickPurchaseCmsInfo.confirm) && Intrinsics.areEqual(this.paymentCardAssets, oneClickPurchaseCmsInfo.paymentCardAssets) && Intrinsics.areEqual(this.oneClickErrors, oneClickPurchaseCmsInfo.oneClickErrors) && Intrinsics.areEqual(this.pamOneClickData, oneClickPurchaseCmsInfo.pamOneClickData) && Intrinsics.areEqual(this.pamPurchaseData, oneClickPurchaseCmsInfo.pamPurchaseData);
    }

    @Nullable
    public final ConfirmRawData getConfirm() {
        return this.confirm;
    }

    @Nullable
    public final OneClickErrorsRawData getOneClickErrors() {
        return this.oneClickErrors;
    }

    public final long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @NotNull
    public final OneClickPurchase getOneClickPurchase() {
        return this.oneClickPurchase;
    }

    @Nullable
    public final OneClickContainer getPamOneClickData() {
        return this.pamOneClickData;
    }

    @Nullable
    public final Purchase getPamPurchaseData() {
        return this.pamPurchaseData;
    }

    @Nullable
    public final Map<String, AssetsRawData> getPaymentCardAssets() {
        return this.paymentCardAssets;
    }

    @NotNull
    public final PaymentFullScreenLoader getPaymentFullScreenLoader() {
        return this.paymentFullScreenLoader;
    }

    public final int getSecondsBeforeExpiryToShowWarning() {
        return this.secondsBeforeExpiryToShowWarning;
    }

    public int hashCode() {
        int iHashCode = ((((((this.oneClickPurchase.hashCode() * 31) + Integer.hashCode(this.secondsBeforeExpiryToShowWarning)) * 31) + this.paymentFullScreenLoader.hashCode()) * 31) + Long.hashCode(this.oneClickGeniePlusExpiry)) * 31;
        ConfirmRawData confirmRawData = this.confirm;
        int iHashCode2 = (iHashCode + (confirmRawData == null ? 0 : confirmRawData.hashCode())) * 31;
        Map<String, AssetsRawData> map = this.paymentCardAssets;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        OneClickErrorsRawData oneClickErrorsRawData = this.oneClickErrors;
        int iHashCode4 = (iHashCode3 + (oneClickErrorsRawData == null ? 0 : oneClickErrorsRawData.hashCode())) * 31;
        OneClickContainer oneClickContainer = this.pamOneClickData;
        int iHashCode5 = (iHashCode4 + (oneClickContainer == null ? 0 : oneClickContainer.hashCode())) * 31;
        Purchase purchase = this.pamPurchaseData;
        return iHashCode5 + (purchase != null ? purchase.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneClickPurchaseCmsInfo(oneClickPurchase=" + this.oneClickPurchase + ", secondsBeforeExpiryToShowWarning=" + this.secondsBeforeExpiryToShowWarning + ", paymentFullScreenLoader=" + this.paymentFullScreenLoader + ", oneClickGeniePlusExpiry=" + this.oneClickGeniePlusExpiry + ", confirm=" + this.confirm + ", paymentCardAssets=" + this.paymentCardAssets + ", oneClickErrors=" + this.oneClickErrors + ", pamOneClickData=" + this.pamOneClickData + ", pamPurchaseData=" + this.pamPurchaseData + ")";
    }
}
