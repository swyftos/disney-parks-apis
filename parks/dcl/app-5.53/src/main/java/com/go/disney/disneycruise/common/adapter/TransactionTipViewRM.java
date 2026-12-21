package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransactionTipViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0007\u0010!\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001fR\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b\u000b\u0010!\"\u0004\b*\u0010#R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b\f\u0010!\"\u0004\b+\u0010#R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100¨\u00063"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "tipButtonText", "confirmButtonText", "disclaimerText", "", "isConfirmButtonEnabled", "tipButtonContentDescription", "expiryDisclaimerContentDescription", "confirmButtonContentDescription", "isTipButtonFocusedForAccessibility", "isConfirmButtonFocusedForAccessibility", "", "marginTop", "marginBottom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getTipButtonText", "()Ljava/lang/String;", "getConfirmButtonText", "getDisclaimerText", "setDisclaimerText", "(Ljava/lang/String;)V", "Z", "()Z", "setConfirmButtonEnabled", "(Z)V", "getTipButtonContentDescription", "setTipButtonContentDescription", "getExpiryDisclaimerContentDescription", "setExpiryDisclaimerContentDescription", "getConfirmButtonContentDescription", "setConfirmButtonContentDescription", "setTipButtonFocusedForAccessibility", "setConfirmButtonFocusedForAccessibility", "Ljava/lang/Integer;", "getMarginTop", "()Ljava/lang/Integer;", "setMarginTop", "(Ljava/lang/Integer;)V", "getMarginBottom", "setMarginBottom", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TransactionTipViewRM implements RecyclerViewType {
    private String confirmButtonContentDescription;
    private final String confirmButtonText;
    private String disclaimerText;
    private String expiryDisclaimerContentDescription;
    private boolean isConfirmButtonEnabled;
    private boolean isConfirmButtonFocusedForAccessibility;
    private boolean isTipButtonFocusedForAccessibility;
    private Integer marginBottom;
    private Integer marginTop;
    private String tipButtonContentDescription;
    private final String tipButtonText;

    public int getViewType() {
        return 138;
    }

    public TransactionTipViewRM(String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, boolean z3, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "tipButtonText");
        Intrinsics.checkNotNullParameter(str3, "disclaimerText");
        this.tipButtonText = str;
        this.confirmButtonText = str2;
        this.disclaimerText = str3;
        this.isConfirmButtonEnabled = z;
        this.tipButtonContentDescription = str4;
        this.expiryDisclaimerContentDescription = str5;
        this.confirmButtonContentDescription = str6;
        this.isTipButtonFocusedForAccessibility = z2;
        this.isConfirmButtonFocusedForAccessibility = z3;
        this.marginTop = num;
        this.marginBottom = num2;
    }

    public final String getTipButtonText() {
        return this.tipButtonText;
    }

    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    /* JADX INFO: renamed from: isConfirmButtonEnabled, reason: from getter */
    public final boolean getIsConfirmButtonEnabled() {
        return this.isConfirmButtonEnabled;
    }

    public final String getTipButtonContentDescription() {
        return this.tipButtonContentDescription;
    }

    public final String getExpiryDisclaimerContentDescription() {
        return this.expiryDisclaimerContentDescription;
    }

    public final String getConfirmButtonContentDescription() {
        return this.confirmButtonContentDescription;
    }

    /* JADX INFO: renamed from: isTipButtonFocusedForAccessibility, reason: from getter */
    public final boolean getIsTipButtonFocusedForAccessibility() {
        return this.isTipButtonFocusedForAccessibility;
    }

    /* JADX INFO: renamed from: isConfirmButtonFocusedForAccessibility, reason: from getter */
    public final boolean getIsConfirmButtonFocusedForAccessibility() {
        return this.isConfirmButtonFocusedForAccessibility;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public boolean equals(Object other) {
        if (other instanceof TransactionTipViewRM) {
            return ((TransactionTipViewRM) other).getViewType() == getViewType();
        }
        return super.equals(other);
    }

    public int hashCode() {
        int iHashCode = this.tipButtonText.hashCode() * 31;
        String str = this.confirmButtonText;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.disclaimerText.hashCode()) * 31) + Boolean.hashCode(this.isConfirmButtonEnabled)) * 31;
        Integer num = this.marginTop;
        int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.marginBottom;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }
}
