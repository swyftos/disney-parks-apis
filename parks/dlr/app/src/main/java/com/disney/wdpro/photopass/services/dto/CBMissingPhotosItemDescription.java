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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItemDescription;", "Ljava/io/Serializable;", "accessibility", "", "linkedTexts", "", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "text", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getLinkedTexts", "()Ljava/util/List;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBMissingPhotosItemDescription implements Serializable {

    @Nullable
    private final String accessibility;

    @Nullable
    private final List<CBLinkedText> linkedTexts;

    @Nullable
    private final String text;

    @JsonCreator
    public CBMissingPhotosItemDescription() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBMissingPhotosItemDescription copy$default(CBMissingPhotosItemDescription cBMissingPhotosItemDescription, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBMissingPhotosItemDescription.accessibility;
        }
        if ((i & 2) != 0) {
            list = cBMissingPhotosItemDescription.linkedTexts;
        }
        if ((i & 4) != 0) {
            str2 = cBMissingPhotosItemDescription.text;
        }
        return cBMissingPhotosItemDescription.copy(str, list, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final List<CBLinkedText> component2() {
        return this.linkedTexts;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final CBMissingPhotosItemDescription copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> linkedTexts, @JsonProperty("text") @Nullable String text) {
        return new CBMissingPhotosItemDescription(accessibility, linkedTexts, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBMissingPhotosItemDescription)) {
            return false;
        }
        CBMissingPhotosItemDescription cBMissingPhotosItemDescription = (CBMissingPhotosItemDescription) other;
        return Intrinsics.areEqual(this.accessibility, cBMissingPhotosItemDescription.accessibility) && Intrinsics.areEqual(this.linkedTexts, cBMissingPhotosItemDescription.linkedTexts) && Intrinsics.areEqual(this.text, cBMissingPhotosItemDescription.text);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final List<CBLinkedText> getLinkedTexts() {
        return this.linkedTexts;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CBLinkedText> list = this.linkedTexts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.text;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBMissingPhotosItemDescription(accessibility=" + this.accessibility + ", linkedTexts=" + this.linkedTexts + ", text=" + this.text + ")";
    }

    @JsonCreator
    public CBMissingPhotosItemDescription(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> list, @JsonProperty("text") @Nullable String str2) {
        this.accessibility = str;
        this.linkedTexts = list;
        this.text = str2;
    }

    public /* synthetic */ CBMissingPhotosItemDescription(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2);
    }
}
