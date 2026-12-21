package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentMethodCtaRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PaymentMethodCtaRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "cardInfoMediaUrl", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "cardInfo", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "", "getViewType", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getCardInfoMediaUrl", "()Ljava/lang/String;", "setCardInfoMediaUrl", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getCardInfo", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "setCardInfo", "(Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PaymentMethodCtaRM implements RecyclerViewType, Serializable {
    private AssemblyButtonModel cardInfo;
    private String cardInfoMediaUrl;

    public int getViewType() {
        return 161;
    }

    public PaymentMethodCtaRM(String str, AssemblyButtonModel assemblyButtonModel) {
        this.cardInfoMediaUrl = str;
        this.cardInfo = assemblyButtonModel;
    }

    public final String getCardInfoMediaUrl() {
        return this.cardInfoMediaUrl;
    }

    public final AssemblyButtonModel getCardInfo() {
        return this.cardInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(PaymentMethodCtaRM.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.PaymentMethodCtaRM");
        PaymentMethodCtaRM paymentMethodCtaRM = (PaymentMethodCtaRM) other;
        AssemblyButtonModel assemblyButtonModel = this.cardInfo;
        String label = assemblyButtonModel != null ? assemblyButtonModel.getLabel() : null;
        AssemblyButtonModel assemblyButtonModel2 = paymentMethodCtaRM.cardInfo;
        if (!Intrinsics.areEqual(label, assemblyButtonModel2 != null ? assemblyButtonModel2.getLabel() : null) || !Intrinsics.areEqual(this.cardInfoMediaUrl, paymentMethodCtaRM.cardInfoMediaUrl)) {
            return false;
        }
        AssemblyButtonModel assemblyButtonModel3 = this.cardInfo;
        String alt = assemblyButtonModel3 != null ? assemblyButtonModel3.getAlt() : null;
        AssemblyButtonModel assemblyButtonModel4 = paymentMethodCtaRM.cardInfo;
        return Intrinsics.areEqual(alt, assemblyButtonModel4 != null ? assemblyButtonModel4.getAlt() : null);
    }

    public int hashCode() {
        String alt;
        String label;
        AssemblyButtonModel assemblyButtonModel = this.cardInfo;
        int iHashCode = 0;
        int iHashCode2 = ((assemblyButtonModel == null || (label = assemblyButtonModel.getLabel()) == null) ? 0 : label.hashCode()) * 31;
        String str = this.cardInfoMediaUrl;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        AssemblyButtonModel assemblyButtonModel2 = this.cardInfo;
        if (assemblyButtonModel2 != null && (alt = assemblyButtonModel2.getAlt()) != null) {
            iHashCode = alt.hashCode();
        }
        return iHashCode3 + iHashCode;
    }
}
