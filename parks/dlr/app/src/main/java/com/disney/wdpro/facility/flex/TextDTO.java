package com.disney.wdpro.facility.flex;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facility/flex/TextDTO;", "", "accessibility", "", "backgroundColor", "text", "richText", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getBackgroundColor", "getText", "getRichText", "getTextColor", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TextDTO {

    @Nullable
    private final String accessibility;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String richText;

    @Nullable
    private final String text;

    @Nullable
    private final String textColor;

    public TextDTO(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str2, @JsonProperty("text") @Nullable String str3, @JsonProperty("richText") @Nullable String str4, @JsonProperty("textColor") @ColorDeserialize @Nullable String str5) {
        this.accessibility = str;
        this.backgroundColor = str2;
        this.text = str3;
        this.richText = str4;
        this.textColor = str5;
    }

    public static /* synthetic */ TextDTO copy$default(TextDTO textDTO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textDTO.accessibility;
        }
        if ((i & 2) != 0) {
            str2 = textDTO.backgroundColor;
        }
        if ((i & 4) != 0) {
            str3 = textDTO.text;
        }
        if ((i & 8) != 0) {
            str4 = textDTO.richText;
        }
        if ((i & 16) != 0) {
            str5 = textDTO.textColor;
        }
        String str6 = str5;
        String str7 = str3;
        return textDTO.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRichText() {
        return this.richText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final TextDTO copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("text") @Nullable String text, @JsonProperty("richText") @Nullable String richText, @JsonProperty("textColor") @ColorDeserialize @Nullable String textColor) {
        return new TextDTO(accessibility, backgroundColor, text, richText, textColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextDTO)) {
            return false;
        }
        TextDTO textDTO = (TextDTO) other;
        return Intrinsics.areEqual(this.accessibility, textDTO.accessibility) && Intrinsics.areEqual(this.backgroundColor, textDTO.backgroundColor) && Intrinsics.areEqual(this.text, textDTO.text) && Intrinsics.areEqual(this.richText, textDTO.richText) && Intrinsics.areEqual(this.textColor, textDTO.textColor);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getRichText() {
        return this.richText;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.richText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColor;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextDTO(accessibility=" + this.accessibility + ", backgroundColor=" + this.backgroundColor + ", text=" + this.text + ", richText=" + this.richText + ", textColor=" + this.textColor + ")";
    }
}
