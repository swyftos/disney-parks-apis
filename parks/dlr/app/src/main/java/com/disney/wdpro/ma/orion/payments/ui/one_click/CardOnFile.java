package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", MAAnalyticsSList.EMPTY, "cardOnFileTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardOnFile", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "cardIssuer", MAAnalyticsSList.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;Ljava/lang/String;)V", "getCardOnFileTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardOnFile", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "getCardIssuer", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardOnFile {

    @Nullable
    private final String cardIssuer;

    @NotNull
    private final TextWithIcon cardOnFile;

    @NotNull
    private final TextWithAccessibility cardOnFileTitle;

    public CardOnFile(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithIcon textWithIcon, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "cardOnFileTitle");
        Intrinsics.checkNotNullParameter(textWithIcon, "cardOnFile");
        this.cardOnFileTitle = textWithAccessibility;
        this.cardOnFile = textWithIcon;
        this.cardIssuer = str;
    }

    public static /* synthetic */ CardOnFile copy$default(CardOnFile cardOnFile, TextWithAccessibility textWithAccessibility, TextWithIcon textWithIcon, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = cardOnFile.cardOnFileTitle;
        }
        if ((i & 2) != 0) {
            textWithIcon = cardOnFile.cardOnFile;
        }
        if ((i & 4) != 0) {
            str = cardOnFile.cardIssuer;
        }
        return cardOnFile.copy(textWithAccessibility, textWithIcon, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getCardOnFileTitle() {
        return this.cardOnFileTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithIcon getCardOnFile() {
        return this.cardOnFile;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardIssuer() {
        return this.cardIssuer;
    }

    @NotNull
    public final CardOnFile copy(@NotNull TextWithAccessibility cardOnFileTitle, @NotNull TextWithIcon cardOnFile, @Nullable String cardIssuer) {
        Intrinsics.checkNotNullParameter(cardOnFileTitle, "cardOnFileTitle");
        Intrinsics.checkNotNullParameter(cardOnFile, "cardOnFile");
        return new CardOnFile(cardOnFileTitle, cardOnFile, cardIssuer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardOnFile)) {
            return false;
        }
        CardOnFile cardOnFile = (CardOnFile) other;
        return Intrinsics.areEqual(this.cardOnFileTitle, cardOnFile.cardOnFileTitle) && Intrinsics.areEqual(this.cardOnFile, cardOnFile.cardOnFile) && Intrinsics.areEqual(this.cardIssuer, cardOnFile.cardIssuer);
    }

    @Nullable
    public final String getCardIssuer() {
        return this.cardIssuer;
    }

    @NotNull
    public final TextWithIcon getCardOnFile() {
        return this.cardOnFile;
    }

    @NotNull
    public final TextWithAccessibility getCardOnFileTitle() {
        return this.cardOnFileTitle;
    }

    public int hashCode() {
        int iHashCode = ((this.cardOnFileTitle.hashCode() * 31) + this.cardOnFile.hashCode()) * 31;
        String str = this.cardIssuer;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CardOnFile(cardOnFileTitle=" + this.cardOnFileTitle + ", cardOnFile=" + this.cardOnFile + ", cardIssuer=" + this.cardIssuer + ")";
    }
}
