package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "", "title", "", "descriptionNotSelected", "primaryButtonText", "requiredError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescriptionNotSelected", "getPrimaryButtonText", "getRequiredError", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalTimeCard {
    public static final int $stable = 0;

    @Nullable
    private final String descriptionNotSelected;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String requiredError;

    @Nullable
    private final String title;

    public ArrivalTimeCard(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.title = str;
        this.descriptionNotSelected = str2;
        this.primaryButtonText = str3;
        this.requiredError = str4;
    }

    public static /* synthetic */ ArrivalTimeCard copy$default(ArrivalTimeCard arrivalTimeCard, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arrivalTimeCard.title;
        }
        if ((i & 2) != 0) {
            str2 = arrivalTimeCard.descriptionNotSelected;
        }
        if ((i & 4) != 0) {
            str3 = arrivalTimeCard.primaryButtonText;
        }
        if ((i & 8) != 0) {
            str4 = arrivalTimeCard.requiredError;
        }
        return arrivalTimeCard.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionNotSelected() {
        return this.descriptionNotSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequiredError() {
        return this.requiredError;
    }

    @NotNull
    public final ArrivalTimeCard copy(@Nullable String title, @Nullable String descriptionNotSelected, @Nullable String primaryButtonText, @Nullable String requiredError) {
        return new ArrivalTimeCard(title, descriptionNotSelected, primaryButtonText, requiredError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalTimeCard)) {
            return false;
        }
        ArrivalTimeCard arrivalTimeCard = (ArrivalTimeCard) other;
        return Intrinsics.areEqual(this.title, arrivalTimeCard.title) && Intrinsics.areEqual(this.descriptionNotSelected, arrivalTimeCard.descriptionNotSelected) && Intrinsics.areEqual(this.primaryButtonText, arrivalTimeCard.primaryButtonText) && Intrinsics.areEqual(this.requiredError, arrivalTimeCard.requiredError);
    }

    @Nullable
    public final String getDescriptionNotSelected() {
        return this.descriptionNotSelected;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getRequiredError() {
        return this.requiredError;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionNotSelected;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requiredError;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArrivalTimeCard(title=" + this.title + ", descriptionNotSelected=" + this.descriptionNotSelected + ", primaryButtonText=" + this.primaryButtonText + ", requiredError=" + this.requiredError + ")";
    }
}
