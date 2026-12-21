package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentCtaSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCtaSectionItem;", "", "", "ctaText", "", "enabled", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCtaText", "Z", "getEnabled", "()Z", "setEnabled", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentCtaSectionItem {
    private final String ctaText;
    private boolean enabled;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentCtaSectionItem)) {
            return false;
        }
        DepositPaymentCtaSectionItem depositPaymentCtaSectionItem = (DepositPaymentCtaSectionItem) other;
        return Intrinsics.areEqual(this.ctaText, depositPaymentCtaSectionItem.ctaText) && this.enabled == depositPaymentCtaSectionItem.enabled;
    }

    public int hashCode() {
        return (this.ctaText.hashCode() * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "DepositPaymentCtaSectionItem(ctaText=" + this.ctaText + ", enabled=" + this.enabled + ')';
    }

    public DepositPaymentCtaSectionItem(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "ctaText");
        this.ctaText = str;
        this.enabled = z;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }
}
