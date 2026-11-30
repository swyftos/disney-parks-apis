package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBText;", "Ljava/io/Serializable;", "text", "", "hex", "accessibility", "accessibilityIdentifier", "fontWeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getHex", "setHex", "getAccessibility", "setAccessibility", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "getFontWeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBText implements Serializable {

    @Nullable
    private String accessibility;

    @Nullable
    private String accessibilityIdentifier;

    @Nullable
    private final String fontWeight;

    @Nullable
    private String hex;

    @Nullable
    private String text;

    @JsonCreator
    public CBText() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBText copy$default(CBText cBText, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBText.text;
        }
        if ((i & 2) != 0) {
            str2 = cBText.hex;
        }
        if ((i & 4) != 0) {
            str3 = cBText.accessibility;
        }
        if ((i & 8) != 0) {
            str4 = cBText.accessibilityIdentifier;
        }
        if ((i & 16) != 0) {
            str5 = cBText.fontWeight;
        }
        String str6 = str5;
        String str7 = str3;
        return cBText.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHex() {
        return this.hex;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibilityIdentifier() {
        return this.accessibilityIdentifier;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    @NotNull
    public final CBText copy(@JsonProperty("text") @Nullable String text, @JsonProperty("hex") @Nullable String hex, @JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("accessibilityIdentifier") @Nullable String accessibilityIdentifier, @JsonProperty("fontWeight") @Nullable String fontWeight) {
        return new CBText(text, hex, accessibility, accessibilityIdentifier, fontWeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBText)) {
            return false;
        }
        CBText cBText = (CBText) other;
        return Intrinsics.areEqual(this.text, cBText.text) && Intrinsics.areEqual(this.hex, cBText.hex) && Intrinsics.areEqual(this.accessibility, cBText.accessibility) && Intrinsics.areEqual(this.accessibilityIdentifier, cBText.accessibilityIdentifier) && Intrinsics.areEqual(this.fontWeight, cBText.fontWeight);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getAccessibilityIdentifier() {
        return this.accessibilityIdentifier;
    }

    @Nullable
    public final String getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final String getHex() {
        return this.hex;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityIdentifier;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fontWeight;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAccessibility(@Nullable String str) {
        this.accessibility = str;
    }

    public final void setAccessibilityIdentifier(@Nullable String str) {
        this.accessibilityIdentifier = str;
    }

    public final void setHex(@Nullable String str) {
        this.hex = str;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "CBText(text=" + this.text + ", hex=" + this.hex + ", accessibility=" + this.accessibility + ", accessibilityIdentifier=" + this.accessibilityIdentifier + ", fontWeight=" + this.fontWeight + ")";
    }

    @JsonCreator
    public CBText(@JsonProperty("text") @Nullable String str, @JsonProperty("hex") @Nullable String str2, @JsonProperty("accessibility") @Nullable String str3, @JsonProperty("accessibilityIdentifier") @Nullable String str4, @JsonProperty("fontWeight") @Nullable String str5) {
        this.text = str;
        this.hex = str2;
        this.accessibility = str3;
        this.accessibilityIdentifier = str4;
        this.fontWeight = str5;
    }

    public /* synthetic */ CBText(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
