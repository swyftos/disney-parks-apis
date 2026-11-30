package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosScreen;", "Ljava/io/Serializable;", "galleryCollage", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "header", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "items", "", "Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosItem;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getGalleryCollage", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getHeader", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getItems", "()Ljava/util/List;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBNoPhotosScreen implements Serializable {

    @Nullable
    private final CBMedia galleryCollage;

    @Nullable
    private final CBText header;

    @Nullable
    private final List<CBNoPhotosItem> items;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @JsonCreator
    public CBNoPhotosScreen(@JsonProperty("galleryCollage") @Nullable CBMedia cBMedia, @JsonProperty("header") @Nullable CBText cBText, @JsonProperty("items") @Nullable List<CBNoPhotosItem> list, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText2) {
        this.galleryCollage = cBMedia;
        this.header = cBText;
        this.items = list;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBNoPhotosScreen copy$default(CBNoPhotosScreen cBNoPhotosScreen, CBMedia cBMedia, CBText cBText, List list, CBAnalytics cBAnalytics, CBText cBText2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBNoPhotosScreen.galleryCollage;
        }
        if ((i & 2) != 0) {
            cBText = cBNoPhotosScreen.header;
        }
        if ((i & 4) != 0) {
            list = cBNoPhotosScreen.items;
        }
        if ((i & 8) != 0) {
            cBAnalytics = cBNoPhotosScreen.screenAnalytics;
        }
        if ((i & 16) != 0) {
            cBText2 = cBNoPhotosScreen.screenTitle;
        }
        CBText cBText3 = cBText2;
        List list2 = list;
        return cBNoPhotosScreen.copy(cBMedia, cBText, list2, cBAnalytics, cBText3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getGalleryCollage() {
        return this.galleryCollage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    public final List<CBNoPhotosItem> component3() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final CBNoPhotosScreen copy(@JsonProperty("galleryCollage") @Nullable CBMedia galleryCollage, @JsonProperty("header") @Nullable CBText header, @JsonProperty("items") @Nullable List<CBNoPhotosItem> items, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle) {
        return new CBNoPhotosScreen(galleryCollage, header, items, screenAnalytics, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBNoPhotosScreen)) {
            return false;
        }
        CBNoPhotosScreen cBNoPhotosScreen = (CBNoPhotosScreen) other;
        return Intrinsics.areEqual(this.galleryCollage, cBNoPhotosScreen.galleryCollage) && Intrinsics.areEqual(this.header, cBNoPhotosScreen.header) && Intrinsics.areEqual(this.items, cBNoPhotosScreen.items) && Intrinsics.areEqual(this.screenAnalytics, cBNoPhotosScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBNoPhotosScreen.screenTitle);
    }

    @Nullable
    public final CBMedia getGalleryCollage() {
        return this.galleryCollage;
    }

    @Nullable
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    public final List<CBNoPhotosItem> getItems() {
        return this.items;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        CBMedia cBMedia = this.galleryCollage;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBText cBText = this.header;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        List<CBNoPhotosItem> list = this.items;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode4 = (iHashCode3 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText2 = this.screenTitle;
        return iHashCode4 + (cBText2 != null ? cBText2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBNoPhotosScreen(galleryCollage=" + this.galleryCollage + ", header=" + this.header + ", items=" + this.items + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ")";
    }

    public /* synthetic */ CBNoPhotosScreen(CBMedia cBMedia, CBText cBText, List list, CBAnalytics cBAnalytics, CBText cBText2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : cBAnalytics, cBText2);
    }
}
