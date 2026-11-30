package com.disney.wdpro.ma.orion.compose.ui.review;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/PartyGuestModel;", "", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "", "messageText", "contentDescription", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "()Ljava/lang/String;", "getMessageText", "getContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartyGuestModel {
    public static final int $stable = 8;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final String displayedText;

    @NotNull
    private final MAAssetType guestImage;

    @Nullable
    private final String messageText;

    public PartyGuestModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
        Intrinsics.checkNotNullParameter(str, "displayedText");
        Intrinsics.checkNotNullParameter(str3, "contentDescription");
        this.guestImage = mAAssetType;
        this.displayedText = str;
        this.messageText = str2;
        this.contentDescription = str3;
    }

    public static /* synthetic */ PartyGuestModel copy$default(PartyGuestModel partyGuestModel, MAAssetType mAAssetType, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = partyGuestModel.guestImage;
        }
        if ((i & 2) != 0) {
            str = partyGuestModel.displayedText;
        }
        if ((i & 4) != 0) {
            str2 = partyGuestModel.messageText;
        }
        if ((i & 8) != 0) {
            str3 = partyGuestModel.contentDescription;
        }
        return partyGuestModel.copy(mAAssetType, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessageText() {
        return this.messageText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final PartyGuestModel copy(@NotNull MAAssetType guestImage, @NotNull String displayedText, @Nullable String messageText, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(guestImage, "guestImage");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new PartyGuestModel(guestImage, displayedText, messageText, contentDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGuestModel)) {
            return false;
        }
        PartyGuestModel partyGuestModel = (PartyGuestModel) other;
        return Intrinsics.areEqual(this.guestImage, partyGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, partyGuestModel.displayedText) && Intrinsics.areEqual(this.messageText, partyGuestModel.messageText) && Intrinsics.areEqual(this.contentDescription, partyGuestModel.contentDescription);
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @Nullable
    public final String getMessageText() {
        return this.messageText;
    }

    public int hashCode() {
        int iHashCode = ((this.guestImage.hashCode() * 31) + this.displayedText.hashCode()) * 31;
        String str = this.messageText;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartyGuestModel(guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", messageText=" + this.messageText + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ PartyGuestModel(MAAssetType mAAssetType, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, str, (i & 4) != 0 ? null : str2, str3);
    }
}
