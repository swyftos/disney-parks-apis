package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JM\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryContentState;", "", "headerText", "", "headerAccessibility", "bodyItems", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryBodyItem;", "missingPhotosBannerState", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;", "buyPhotosHeader", "buyPhotosDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getHeaderAccessibility", "getBodyItems", "()Ljava/util/List;", "getMissingPhotosBannerState", "()Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;", "getBuyPhotosHeader", "getBuyPhotosDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EmptyGalleryContentState {
    public static final int $stable = 8;

    @NotNull
    private final List<EmptyGalleryBodyItem> bodyItems;

    @NotNull
    private final String buyPhotosDescription;

    @NotNull
    private final String buyPhotosHeader;

    @Nullable
    private final String headerAccessibility;

    @NotNull
    private final String headerText;

    @NotNull
    private final MissingPhotosBannerState missingPhotosBannerState;

    public EmptyGalleryContentState(@NotNull String str, @Nullable String str2, @NotNull List<EmptyGalleryBodyItem> list, @NotNull MissingPhotosBannerState missingPhotosBannerState, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "headerText");
        Intrinsics.checkNotNullParameter(list, "bodyItems");
        Intrinsics.checkNotNullParameter(missingPhotosBannerState, "missingPhotosBannerState");
        Intrinsics.checkNotNullParameter(str3, "buyPhotosHeader");
        Intrinsics.checkNotNullParameter(str4, "buyPhotosDescription");
        this.headerText = str;
        this.headerAccessibility = str2;
        this.bodyItems = list;
        this.missingPhotosBannerState = missingPhotosBannerState;
        this.buyPhotosHeader = str3;
        this.buyPhotosDescription = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmptyGalleryContentState copy$default(EmptyGalleryContentState emptyGalleryContentState, String str, String str2, List list, MissingPhotosBannerState missingPhotosBannerState, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emptyGalleryContentState.headerText;
        }
        if ((i & 2) != 0) {
            str2 = emptyGalleryContentState.headerAccessibility;
        }
        if ((i & 4) != 0) {
            list = emptyGalleryContentState.bodyItems;
        }
        if ((i & 8) != 0) {
            missingPhotosBannerState = emptyGalleryContentState.missingPhotosBannerState;
        }
        if ((i & 16) != 0) {
            str3 = emptyGalleryContentState.buyPhotosHeader;
        }
        if ((i & 32) != 0) {
            str4 = emptyGalleryContentState.buyPhotosDescription;
        }
        String str5 = str3;
        String str6 = str4;
        return emptyGalleryContentState.copy(str, str2, list, missingPhotosBannerState, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderAccessibility() {
        return this.headerAccessibility;
    }

    @NotNull
    public final List<EmptyGalleryBodyItem> component3() {
        return this.bodyItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MissingPhotosBannerState getMissingPhotosBannerState() {
        return this.missingPhotosBannerState;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBuyPhotosHeader() {
        return this.buyPhotosHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBuyPhotosDescription() {
        return this.buyPhotosDescription;
    }

    @NotNull
    public final EmptyGalleryContentState copy(@NotNull String headerText, @Nullable String headerAccessibility, @NotNull List<EmptyGalleryBodyItem> bodyItems, @NotNull MissingPhotosBannerState missingPhotosBannerState, @NotNull String buyPhotosHeader, @NotNull String buyPhotosDescription) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(bodyItems, "bodyItems");
        Intrinsics.checkNotNullParameter(missingPhotosBannerState, "missingPhotosBannerState");
        Intrinsics.checkNotNullParameter(buyPhotosHeader, "buyPhotosHeader");
        Intrinsics.checkNotNullParameter(buyPhotosDescription, "buyPhotosDescription");
        return new EmptyGalleryContentState(headerText, headerAccessibility, bodyItems, missingPhotosBannerState, buyPhotosHeader, buyPhotosDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyGalleryContentState)) {
            return false;
        }
        EmptyGalleryContentState emptyGalleryContentState = (EmptyGalleryContentState) other;
        return Intrinsics.areEqual(this.headerText, emptyGalleryContentState.headerText) && Intrinsics.areEqual(this.headerAccessibility, emptyGalleryContentState.headerAccessibility) && Intrinsics.areEqual(this.bodyItems, emptyGalleryContentState.bodyItems) && Intrinsics.areEqual(this.missingPhotosBannerState, emptyGalleryContentState.missingPhotosBannerState) && Intrinsics.areEqual(this.buyPhotosHeader, emptyGalleryContentState.buyPhotosHeader) && Intrinsics.areEqual(this.buyPhotosDescription, emptyGalleryContentState.buyPhotosDescription);
    }

    @NotNull
    public final List<EmptyGalleryBodyItem> getBodyItems() {
        return this.bodyItems;
    }

    @NotNull
    public final String getBuyPhotosDescription() {
        return this.buyPhotosDescription;
    }

    @NotNull
    public final String getBuyPhotosHeader() {
        return this.buyPhotosHeader;
    }

    @Nullable
    public final String getHeaderAccessibility() {
        return this.headerAccessibility;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final MissingPhotosBannerState getMissingPhotosBannerState() {
        return this.missingPhotosBannerState;
    }

    public int hashCode() {
        int iHashCode = this.headerText.hashCode() * 31;
        String str = this.headerAccessibility;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bodyItems.hashCode()) * 31) + this.missingPhotosBannerState.hashCode()) * 31) + this.buyPhotosHeader.hashCode()) * 31) + this.buyPhotosDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "EmptyGalleryContentState(headerText=" + this.headerText + ", headerAccessibility=" + this.headerAccessibility + ", bodyItems=" + this.bodyItems + ", missingPhotosBannerState=" + this.missingPhotosBannerState + ", buyPhotosHeader=" + this.buyPhotosHeader + ", buyPhotosDescription=" + this.buyPhotosDescription + ")";
    }
}
