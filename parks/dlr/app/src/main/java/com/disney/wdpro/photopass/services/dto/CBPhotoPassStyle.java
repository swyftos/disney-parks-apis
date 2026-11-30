package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotoPassStyle;", "", "text", "", "style", "size", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getStyle", "setStyle", "getSize", "()Ljava/lang/Float;", "setSize", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lcom/disney/wdpro/photopass/services/dto/CBPhotoPassStyle;", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotoPassStyle {

    @Nullable
    private Float size;

    @Nullable
    private String style;

    @Nullable
    private String text;

    @JsonCreator
    public CBPhotoPassStyle() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBPhotoPassStyle copy$default(CBPhotoPassStyle cBPhotoPassStyle, String str, String str2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBPhotoPassStyle.text;
        }
        if ((i & 2) != 0) {
            str2 = cBPhotoPassStyle.style;
        }
        if ((i & 4) != 0) {
            f = cBPhotoPassStyle.size;
        }
        return cBPhotoPassStyle.copy(str, str2, f);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getSize() {
        return this.size;
    }

    @NotNull
    public final CBPhotoPassStyle copy(@JsonProperty("text") @Nullable String text, @JsonProperty("style") @Nullable String style, @JsonProperty("size") @Nullable Float size) {
        return new CBPhotoPassStyle(text, style, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotoPassStyle)) {
            return false;
        }
        CBPhotoPassStyle cBPhotoPassStyle = (CBPhotoPassStyle) other;
        return Intrinsics.areEqual(this.text, cBPhotoPassStyle.text) && Intrinsics.areEqual(this.style, cBPhotoPassStyle.style) && Intrinsics.areEqual(this.size, cBPhotoPassStyle.size);
    }

    @Nullable
    public final Float getSize() {
        return this.size;
    }

    @Nullable
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.style;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.size;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final void setSize(@Nullable Float f) {
        this.size = f;
    }

    public final void setStyle(@Nullable String str) {
        this.style = str;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "CBPhotoPassStyle(text=" + this.text + ", style=" + this.style + ", size=" + this.size + ")";
    }

    @JsonCreator
    public CBPhotoPassStyle(@JsonProperty("text") @Nullable String str, @JsonProperty("style") @Nullable String str2, @JsonProperty("size") @Nullable Float f) {
        this.text = str;
        this.style = str2;
        this.size = f;
    }

    public /* synthetic */ CBPhotoPassStyle(String str, String str2, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : f);
    }
}
