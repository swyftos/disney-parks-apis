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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosItem;", "Ljava/io/Serializable;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "linkedTexts", "", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;)V", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getLinkedTexts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBNoPhotosItem implements Serializable {

    @Nullable
    private final CBText description;

    @Nullable
    private final List<CBLinkedText> linkedTexts;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBNoPhotosItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBNoPhotosItem copy$default(CBNoPhotosItem cBNoPhotosItem, CBText cBText, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBNoPhotosItem.description;
        }
        if ((i & 2) != 0) {
            list = cBNoPhotosItem.linkedTexts;
        }
        return cBNoPhotosItem.copy(cBText, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final List<CBLinkedText> component2() {
        return this.linkedTexts;
    }

    @NotNull
    public final CBNoPhotosItem copy(@JsonProperty("description") @Nullable CBText description, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> linkedTexts) {
        return new CBNoPhotosItem(description, linkedTexts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBNoPhotosItem)) {
            return false;
        }
        CBNoPhotosItem cBNoPhotosItem = (CBNoPhotosItem) other;
        return Intrinsics.areEqual(this.description, cBNoPhotosItem.description) && Intrinsics.areEqual(this.linkedTexts, cBNoPhotosItem.linkedTexts);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final List<CBLinkedText> getLinkedTexts() {
        return this.linkedTexts;
    }

    public int hashCode() {
        CBText cBText = this.description;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        List<CBLinkedText> list = this.linkedTexts;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBNoPhotosItem(description=" + this.description + ", linkedTexts=" + this.linkedTexts + ")";
    }

    @JsonCreator
    public CBNoPhotosItem(@JsonProperty("description") @Nullable CBText cBText, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> list) {
        this.description = cBText;
        this.linkedTexts = list;
    }

    public /* synthetic */ CBNoPhotosItem(CBText cBText, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : list);
    }
}
