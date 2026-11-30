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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDescription;", "Ljava/io/Serializable;", "accessibility", "", "linkedTexts", "", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "text", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "setAccessibility", "(Ljava/lang/String;)V", "getLinkedTexts", "()Ljava/util/List;", "getText", "setText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBRestrictionsDescription implements Serializable {

    @Nullable
    private String accessibility;

    @Nullable
    private final List<CBLinkedText> linkedTexts;

    @Nullable
    private String text;

    @JsonCreator
    public CBRestrictionsDescription() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBRestrictionsDescription copy$default(CBRestrictionsDescription cBRestrictionsDescription, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBRestrictionsDescription.accessibility;
        }
        if ((i & 2) != 0) {
            list = cBRestrictionsDescription.linkedTexts;
        }
        if ((i & 4) != 0) {
            str2 = cBRestrictionsDescription.text;
        }
        return cBRestrictionsDescription.copy(str, list, str2);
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
    public final CBRestrictionsDescription copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> linkedTexts, @JsonProperty("text") @Nullable String text) {
        return new CBRestrictionsDescription(accessibility, linkedTexts, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBRestrictionsDescription)) {
            return false;
        }
        CBRestrictionsDescription cBRestrictionsDescription = (CBRestrictionsDescription) other;
        return Intrinsics.areEqual(this.accessibility, cBRestrictionsDescription.accessibility) && Intrinsics.areEqual(this.linkedTexts, cBRestrictionsDescription.linkedTexts) && Intrinsics.areEqual(this.text, cBRestrictionsDescription.text);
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

    public final void setAccessibility(@Nullable String str) {
        this.accessibility = str;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "CBRestrictionsDescription(accessibility=" + this.accessibility + ", linkedTexts=" + this.linkedTexts + ", text=" + this.text + ")";
    }

    @JsonCreator
    public CBRestrictionsDescription(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> list, @JsonProperty("text") @Nullable String str2) {
        this.accessibility = str;
        this.linkedTexts = list;
        this.text = str2;
    }

    public /* synthetic */ CBRestrictionsDescription(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2);
    }
}
