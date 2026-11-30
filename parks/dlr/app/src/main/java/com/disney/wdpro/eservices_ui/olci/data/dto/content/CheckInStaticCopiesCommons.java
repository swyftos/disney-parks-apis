package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "", "cardStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;", "cardButtons", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;", "errors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonsErrors;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonsErrors;)V", "getCardStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;", "getCardButtons", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;", "getErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonsErrors;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInStaticCopiesCommons {
    public static final int $stable = 0;

    @Nullable
    private final CardButtonsCopies cardButtons;

    @Nullable
    private final CardStatusCopies cardStatus;

    @Nullable
    private final CommonsErrors errors;

    public CheckInStaticCopiesCommons(@Nullable CardStatusCopies cardStatusCopies, @Nullable CardButtonsCopies cardButtonsCopies, @Nullable CommonsErrors commonsErrors) {
        this.cardStatus = cardStatusCopies;
        this.cardButtons = cardButtonsCopies;
        this.errors = commonsErrors;
    }

    public static /* synthetic */ CheckInStaticCopiesCommons copy$default(CheckInStaticCopiesCommons checkInStaticCopiesCommons, CardStatusCopies cardStatusCopies, CardButtonsCopies cardButtonsCopies, CommonsErrors commonsErrors, int i, Object obj) {
        if ((i & 1) != 0) {
            cardStatusCopies = checkInStaticCopiesCommons.cardStatus;
        }
        if ((i & 2) != 0) {
            cardButtonsCopies = checkInStaticCopiesCommons.cardButtons;
        }
        if ((i & 4) != 0) {
            commonsErrors = checkInStaticCopiesCommons.errors;
        }
        return checkInStaticCopiesCommons.copy(cardStatusCopies, cardButtonsCopies, commonsErrors);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardStatusCopies getCardStatus() {
        return this.cardStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardButtonsCopies getCardButtons() {
        return this.cardButtons;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CommonsErrors getErrors() {
        return this.errors;
    }

    @NotNull
    public final CheckInStaticCopiesCommons copy(@Nullable CardStatusCopies cardStatus, @Nullable CardButtonsCopies cardButtons, @Nullable CommonsErrors errors) {
        return new CheckInStaticCopiesCommons(cardStatus, cardButtons, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInStaticCopiesCommons)) {
            return false;
        }
        CheckInStaticCopiesCommons checkInStaticCopiesCommons = (CheckInStaticCopiesCommons) other;
        return Intrinsics.areEqual(this.cardStatus, checkInStaticCopiesCommons.cardStatus) && Intrinsics.areEqual(this.cardButtons, checkInStaticCopiesCommons.cardButtons) && Intrinsics.areEqual(this.errors, checkInStaticCopiesCommons.errors);
    }

    @Nullable
    public final CardButtonsCopies getCardButtons() {
        return this.cardButtons;
    }

    @Nullable
    public final CardStatusCopies getCardStatus() {
        return this.cardStatus;
    }

    @Nullable
    public final CommonsErrors getErrors() {
        return this.errors;
    }

    public int hashCode() {
        CardStatusCopies cardStatusCopies = this.cardStatus;
        int iHashCode = (cardStatusCopies == null ? 0 : cardStatusCopies.hashCode()) * 31;
        CardButtonsCopies cardButtonsCopies = this.cardButtons;
        int iHashCode2 = (iHashCode + (cardButtonsCopies == null ? 0 : cardButtonsCopies.hashCode())) * 31;
        CommonsErrors commonsErrors = this.errors;
        return iHashCode2 + (commonsErrors != null ? commonsErrors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInStaticCopiesCommons(cardStatus=" + this.cardStatus + ", cardButtons=" + this.cardButtons + ", errors=" + this.errors + ")";
    }
}
