package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;", "", "title", "", "descriptionNotSelected", "descriptionSelected", "descriptionSelectedBoth", "primaryButtonText", "requiredError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescriptionNotSelected", "getDescriptionSelected", "getDescriptionSelectedBoth", "getPrimaryButtonText", "getRequiredError", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortMessagingCard {
    public static final int $stable = 0;

    @Nullable
    private final String descriptionNotSelected;

    @Nullable
    private final String descriptionSelected;

    @Nullable
    private final String descriptionSelectedBoth;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String requiredError;

    @Nullable
    private final String title;

    public ResortMessagingCard(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.title = str;
        this.descriptionNotSelected = str2;
        this.descriptionSelected = str3;
        this.descriptionSelectedBoth = str4;
        this.primaryButtonText = str5;
        this.requiredError = str6;
    }

    public static /* synthetic */ ResortMessagingCard copy$default(ResortMessagingCard resortMessagingCard, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resortMessagingCard.title;
        }
        if ((i & 2) != 0) {
            str2 = resortMessagingCard.descriptionNotSelected;
        }
        if ((i & 4) != 0) {
            str3 = resortMessagingCard.descriptionSelected;
        }
        if ((i & 8) != 0) {
            str4 = resortMessagingCard.descriptionSelectedBoth;
        }
        if ((i & 16) != 0) {
            str5 = resortMessagingCard.primaryButtonText;
        }
        if ((i & 32) != 0) {
            str6 = resortMessagingCard.requiredError;
        }
        String str7 = str5;
        String str8 = str6;
        return resortMessagingCard.copy(str, str2, str3, str4, str7, str8);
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
    public final String getDescriptionSelected() {
        return this.descriptionSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionSelectedBoth() {
        return this.descriptionSelectedBoth;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequiredError() {
        return this.requiredError;
    }

    @NotNull
    public final ResortMessagingCard copy(@Nullable String title, @Nullable String descriptionNotSelected, @Nullable String descriptionSelected, @Nullable String descriptionSelectedBoth, @Nullable String primaryButtonText, @Nullable String requiredError) {
        return new ResortMessagingCard(title, descriptionNotSelected, descriptionSelected, descriptionSelectedBoth, primaryButtonText, requiredError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortMessagingCard)) {
            return false;
        }
        ResortMessagingCard resortMessagingCard = (ResortMessagingCard) other;
        return Intrinsics.areEqual(this.title, resortMessagingCard.title) && Intrinsics.areEqual(this.descriptionNotSelected, resortMessagingCard.descriptionNotSelected) && Intrinsics.areEqual(this.descriptionSelected, resortMessagingCard.descriptionSelected) && Intrinsics.areEqual(this.descriptionSelectedBoth, resortMessagingCard.descriptionSelectedBoth) && Intrinsics.areEqual(this.primaryButtonText, resortMessagingCard.primaryButtonText) && Intrinsics.areEqual(this.requiredError, resortMessagingCard.requiredError);
    }

    @Nullable
    public final String getDescriptionNotSelected() {
        return this.descriptionNotSelected;
    }

    @Nullable
    public final String getDescriptionSelected() {
        return this.descriptionSelected;
    }

    @Nullable
    public final String getDescriptionSelectedBoth() {
        return this.descriptionSelectedBoth;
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
        String str3 = this.descriptionSelected;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionSelectedBoth;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.primaryButtonText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.requiredError;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResortMessagingCard(title=" + this.title + ", descriptionNotSelected=" + this.descriptionNotSelected + ", descriptionSelected=" + this.descriptionSelected + ", descriptionSelectedBoth=" + this.descriptionSelectedBoth + ", primaryButtonText=" + this.primaryButtonText + ", requiredError=" + this.requiredError + ")";
    }
}
