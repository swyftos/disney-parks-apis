package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0004\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0005\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "isPaymentCardInfoAvailable", "isPrepaymentRequired", "isModsFlow", "", "cardEntryText", "cardImageUrl", "", "paymentDpayWidgetLayoutId", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getCardEntryText", "()Ljava/lang/String;", "getCardImageUrl", "I", "getPaymentDpayWidgetLayoutId", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentInfoRecyclerModel implements g {

    @Nullable
    private final String cardEntryText;

    @Nullable
    private final String cardImageUrl;

    @Nullable
    private final Boolean isModsFlow;

    @Nullable
    private final Boolean isPaymentCardInfoAvailable;

    @Nullable
    private final Boolean isPrepaymentRequired;
    private final int paymentDpayWidgetLayoutId;

    public PaymentInfoRecyclerModel() {
        this(null, null, null, null, null, 0, 63, null);
    }

    @Nullable
    public final String getCardEntryText() {
        return this.cardEntryText;
    }

    @Nullable
    public final String getCardImageUrl() {
        return this.cardImageUrl;
    }

    public final int getPaymentDpayWidgetLayoutId() {
        return this.paymentDpayWidgetLayoutId;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 104;
    }

    @Nullable
    /* JADX INFO: renamed from: isModsFlow, reason: from getter */
    public final Boolean getIsModsFlow() {
        return this.isModsFlow;
    }

    @Nullable
    /* JADX INFO: renamed from: isPaymentCardInfoAvailable, reason: from getter */
    public final Boolean getIsPaymentCardInfoAvailable() {
        return this.isPaymentCardInfoAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: isPrepaymentRequired, reason: from getter */
    public final Boolean getIsPrepaymentRequired() {
        return this.isPrepaymentRequired;
    }

    public PaymentInfoRecyclerModel(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str, @Nullable String str2, int i) {
        this.isPaymentCardInfoAvailable = bool;
        this.isPrepaymentRequired = bool2;
        this.isModsFlow = bool3;
        this.cardEntryText = str;
        this.cardImageUrl = str2;
        this.paymentDpayWidgetLayoutId = i;
    }

    public /* synthetic */ PaymentInfoRecyclerModel(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Boolean.FALSE : bool, (i2 & 2) != 0 ? Boolean.FALSE : bool2, (i2 & 4) != 0 ? Boolean.FALSE : bool3, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? R.id.payment_dpay_widget_fragment : i);
    }
}
