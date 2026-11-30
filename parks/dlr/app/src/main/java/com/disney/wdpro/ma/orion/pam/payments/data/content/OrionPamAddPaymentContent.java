package com.disney.wdpro.ma.orion.pam.payments.data.content;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "", "forwardAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardIcons", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getForwardAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardIcons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamAddPaymentContent {
    public static final int $stable = 8;

    @NotNull
    private final List<MAAssetType> cardIcons;

    @NotNull
    private final TextWithAccessibility forwardAccessibility;

    public OrionPamAddPaymentContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MAAssetType> list) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "forwardAccessibility");
        Intrinsics.checkNotNullParameter(list, "cardIcons");
        this.forwardAccessibility = textWithAccessibility;
        this.cardIcons = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamAddPaymentContent copy$default(OrionPamAddPaymentContent orionPamAddPaymentContent, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionPamAddPaymentContent.forwardAccessibility;
        }
        if ((i & 2) != 0) {
            list = orionPamAddPaymentContent.cardIcons;
        }
        return orionPamAddPaymentContent.copy(textWithAccessibility, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getForwardAccessibility() {
        return this.forwardAccessibility;
    }

    @NotNull
    public final List<MAAssetType> component2() {
        return this.cardIcons;
    }

    @NotNull
    public final OrionPamAddPaymentContent copy(@NotNull TextWithAccessibility forwardAccessibility, @NotNull List<? extends MAAssetType> cardIcons) {
        Intrinsics.checkNotNullParameter(forwardAccessibility, "forwardAccessibility");
        Intrinsics.checkNotNullParameter(cardIcons, "cardIcons");
        return new OrionPamAddPaymentContent(forwardAccessibility, cardIcons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamAddPaymentContent)) {
            return false;
        }
        OrionPamAddPaymentContent orionPamAddPaymentContent = (OrionPamAddPaymentContent) other;
        return Intrinsics.areEqual(this.forwardAccessibility, orionPamAddPaymentContent.forwardAccessibility) && Intrinsics.areEqual(this.cardIcons, orionPamAddPaymentContent.cardIcons);
    }

    @NotNull
    public final List<MAAssetType> getCardIcons() {
        return this.cardIcons;
    }

    @NotNull
    public final TextWithAccessibility getForwardAccessibility() {
        return this.forwardAccessibility;
    }

    public int hashCode() {
        return (this.forwardAccessibility.hashCode() * 31) + this.cardIcons.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamAddPaymentContent(forwardAccessibility=" + this.forwardAccessibility + ", cardIcons=" + this.cardIcons + ")";
    }
}
