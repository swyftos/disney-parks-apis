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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItem;", "Ljava/io/Serializable;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItemDescription;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "linkedTexts", "", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItemDescription;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/util/List;)V", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItemDescription;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getLinkedTexts", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBMissingPhotosItem implements Serializable {

    @Nullable
    private final CBMissingPhotosItemDescription description;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final List<CBLinkedText> linkedTexts;

    @JsonCreator
    public CBMissingPhotosItem() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBMissingPhotosItem copy$default(CBMissingPhotosItem cBMissingPhotosItem, CBMissingPhotosItemDescription cBMissingPhotosItemDescription, CBMedia cBMedia, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMissingPhotosItemDescription = cBMissingPhotosItem.description;
        }
        if ((i & 2) != 0) {
            cBMedia = cBMissingPhotosItem.icon;
        }
        if ((i & 4) != 0) {
            list = cBMissingPhotosItem.linkedTexts;
        }
        return cBMissingPhotosItem.copy(cBMissingPhotosItemDescription, cBMedia, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMissingPhotosItemDescription getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final List<CBLinkedText> component3() {
        return this.linkedTexts;
    }

    @NotNull
    public final CBMissingPhotosItem copy(@JsonProperty("description") @Nullable CBMissingPhotosItemDescription description, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> linkedTexts) {
        return new CBMissingPhotosItem(description, icon, linkedTexts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBMissingPhotosItem)) {
            return false;
        }
        CBMissingPhotosItem cBMissingPhotosItem = (CBMissingPhotosItem) other;
        return Intrinsics.areEqual(this.description, cBMissingPhotosItem.description) && Intrinsics.areEqual(this.icon, cBMissingPhotosItem.icon) && Intrinsics.areEqual(this.linkedTexts, cBMissingPhotosItem.linkedTexts);
    }

    @Nullable
    public final CBMissingPhotosItemDescription getDescription() {
        return this.description;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final List<CBLinkedText> getLinkedTexts() {
        return this.linkedTexts;
    }

    public int hashCode() {
        CBMissingPhotosItemDescription cBMissingPhotosItemDescription = this.description;
        int iHashCode = (cBMissingPhotosItemDescription == null ? 0 : cBMissingPhotosItemDescription.hashCode()) * 31;
        CBMedia cBMedia = this.icon;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        List<CBLinkedText> list = this.linkedTexts;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBMissingPhotosItem(description=" + this.description + ", icon=" + this.icon + ", linkedTexts=" + this.linkedTexts + ")";
    }

    @JsonCreator
    public CBMissingPhotosItem(@JsonProperty("description") @Nullable CBMissingPhotosItemDescription cBMissingPhotosItemDescription, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> list) {
        this.description = cBMissingPhotosItemDescription;
        this.icon = cBMedia;
        this.linkedTexts = list;
    }

    public /* synthetic */ CBMissingPhotosItem(CBMissingPhotosItemDescription cBMissingPhotosItemDescription, CBMedia cBMedia, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMissingPhotosItemDescription, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : list);
    }
}
