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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0003J\u0092\u0001\u00107\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)¨\u0006@"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "Ljava/io/Serializable;", "hex", "", "text", "size", "", "style", "accessibility", "position", "padding", "alignment", "styled", "", "Lcom/disney/wdpro/photopass/services/dto/CBPhotoPassStyle;", "linkedTexts", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getHex", "()Ljava/lang/String;", "setHex", "(Ljava/lang/String;)V", "getText", "setText", "getSize", "()Ljava/lang/Float;", "setSize", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getStyle", "setStyle", "getAccessibility", "setAccessibility", "getPosition", "setPosition", "getPadding", "setPadding", "getAlignment", "setAlignment", "getStyled", "()Ljava/util/List;", "setStyled", "(Ljava/util/List;)V", "getLinkedTexts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCustomizableText implements Serializable {

    @Nullable
    private String accessibility;

    @Nullable
    private String alignment;

    @Nullable
    private String hex;

    @Nullable
    private final List<CBLinkedText> linkedTexts;

    @Nullable
    private String padding;

    @Nullable
    private String position;

    @Nullable
    private Float size;

    @Nullable
    private String style;

    @Nullable
    private List<CBPhotoPassStyle> styled;

    @Nullable
    private String text;

    @JsonCreator
    public CBCustomizableText() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBCustomizableText copy$default(CBCustomizableText cBCustomizableText, String str, String str2, Float f, String str3, String str4, String str5, String str6, String str7, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBCustomizableText.hex;
        }
        if ((i & 2) != 0) {
            str2 = cBCustomizableText.text;
        }
        if ((i & 4) != 0) {
            f = cBCustomizableText.size;
        }
        if ((i & 8) != 0) {
            str3 = cBCustomizableText.style;
        }
        if ((i & 16) != 0) {
            str4 = cBCustomizableText.accessibility;
        }
        if ((i & 32) != 0) {
            str5 = cBCustomizableText.position;
        }
        if ((i & 64) != 0) {
            str6 = cBCustomizableText.padding;
        }
        if ((i & 128) != 0) {
            str7 = cBCustomizableText.alignment;
        }
        if ((i & 256) != 0) {
            list = cBCustomizableText.styled;
        }
        if ((i & 512) != 0) {
            list2 = cBCustomizableText.linkedTexts;
        }
        List list3 = list;
        List list4 = list2;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return cBCustomizableText.copy(str, str2, f, str3, str10, str11, str8, str9, list3, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHex() {
        return this.hex;
    }

    @Nullable
    public final List<CBLinkedText> component10() {
        return this.linkedTexts;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getSize() {
        return this.size;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPadding() {
        return this.padding;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAlignment() {
        return this.alignment;
    }

    @Nullable
    public final List<CBPhotoPassStyle> component9() {
        return this.styled;
    }

    @NotNull
    public final CBCustomizableText copy(@JsonProperty("hex") @Nullable String hex, @JsonProperty("text") @Nullable String text, @JsonProperty("size") @Nullable Float size, @JsonProperty("style") @Nullable String style, @JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("position") @Nullable String position, @JsonProperty("padding") @Nullable String padding, @JsonProperty("alignment") @Nullable String alignment, @JsonProperty("styled") @Nullable List<CBPhotoPassStyle> styled, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> linkedTexts) {
        return new CBCustomizableText(hex, text, size, style, accessibility, position, padding, alignment, styled, linkedTexts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCustomizableText)) {
            return false;
        }
        CBCustomizableText cBCustomizableText = (CBCustomizableText) other;
        return Intrinsics.areEqual(this.hex, cBCustomizableText.hex) && Intrinsics.areEqual(this.text, cBCustomizableText.text) && Intrinsics.areEqual(this.size, cBCustomizableText.size) && Intrinsics.areEqual(this.style, cBCustomizableText.style) && Intrinsics.areEqual(this.accessibility, cBCustomizableText.accessibility) && Intrinsics.areEqual(this.position, cBCustomizableText.position) && Intrinsics.areEqual(this.padding, cBCustomizableText.padding) && Intrinsics.areEqual(this.alignment, cBCustomizableText.alignment) && Intrinsics.areEqual(this.styled, cBCustomizableText.styled) && Intrinsics.areEqual(this.linkedTexts, cBCustomizableText.linkedTexts);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getAlignment() {
        return this.alignment;
    }

    @Nullable
    public final String getHex() {
        return this.hex;
    }

    @Nullable
    public final List<CBLinkedText> getLinkedTexts() {
        return this.linkedTexts;
    }

    @Nullable
    public final String getPadding() {
        return this.padding;
    }

    @Nullable
    public final String getPosition() {
        return this.position;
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
    public final List<CBPhotoPassStyle> getStyled() {
        return this.styled;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.hex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.size;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.style;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.position;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.padding;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.alignment;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<CBPhotoPassStyle> list = this.styled;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<CBLinkedText> list2 = this.linkedTexts;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setAccessibility(@Nullable String str) {
        this.accessibility = str;
    }

    public final void setAlignment(@Nullable String str) {
        this.alignment = str;
    }

    public final void setHex(@Nullable String str) {
        this.hex = str;
    }

    public final void setPadding(@Nullable String str) {
        this.padding = str;
    }

    public final void setPosition(@Nullable String str) {
        this.position = str;
    }

    public final void setSize(@Nullable Float f) {
        this.size = f;
    }

    public final void setStyle(@Nullable String str) {
        this.style = str;
    }

    public final void setStyled(@Nullable List<CBPhotoPassStyle> list) {
        this.styled = list;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "CBCustomizableText(hex=" + this.hex + ", text=" + this.text + ", size=" + this.size + ", style=" + this.style + ", accessibility=" + this.accessibility + ", position=" + this.position + ", padding=" + this.padding + ", alignment=" + this.alignment + ", styled=" + this.styled + ", linkedTexts=" + this.linkedTexts + ")";
    }

    @JsonCreator
    public CBCustomizableText(@JsonProperty("hex") @Nullable String str, @JsonProperty("text") @Nullable String str2, @JsonProperty("size") @Nullable Float f, @JsonProperty("style") @Nullable String str3, @JsonProperty("accessibility") @Nullable String str4, @JsonProperty("position") @Nullable String str5, @JsonProperty("padding") @Nullable String str6, @JsonProperty("alignment") @Nullable String str7, @JsonProperty("styled") @Nullable List<CBPhotoPassStyle> list, @JsonProperty("linkedTexts") @Nullable List<CBLinkedText> list2) {
        this.hex = str;
        this.text = str2;
        this.size = f;
        this.style = str3;
        this.accessibility = str4;
        this.position = str5;
        this.padding = str6;
        this.alignment = str7;
        this.styled = list;
        this.linkedTexts = list2;
    }

    public /* synthetic */ CBCustomizableText(String str, String str2, Float f, String str3, String str4, String str5, String str6, String str7, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : list, (i & 512) != 0 ? null : list2);
    }
}
