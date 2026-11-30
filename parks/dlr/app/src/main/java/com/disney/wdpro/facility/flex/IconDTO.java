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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facility/flex/IconDTO;", "", "accessibility", "", "hexCharacter", "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getHexCharacter", "getIconColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IconDTO {

    @Nullable
    private final String accessibility;

    @Nullable
    private final String hexCharacter;

    @Nullable
    private final String iconColor;

    public IconDTO(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("hexCharacter") @Nullable String str2, @JsonProperty("iconColor") @ColorDeserialize @Nullable String str3) {
        this.accessibility = str;
        this.hexCharacter = str2;
        this.iconColor = str3;
    }

    public static /* synthetic */ IconDTO copy$default(IconDTO iconDTO, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iconDTO.accessibility;
        }
        if ((i & 2) != 0) {
            str2 = iconDTO.hexCharacter;
        }
        if ((i & 4) != 0) {
            str3 = iconDTO.iconColor;
        }
        return iconDTO.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @NotNull
    public final IconDTO copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("hexCharacter") @Nullable String hexCharacter, @JsonProperty("iconColor") @ColorDeserialize @Nullable String iconColor) {
        return new IconDTO(accessibility, hexCharacter, iconColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconDTO)) {
            return false;
        }
        IconDTO iconDTO = (IconDTO) other;
        return Intrinsics.areEqual(this.accessibility, iconDTO.accessibility) && Intrinsics.areEqual(this.hexCharacter, iconDTO.hexCharacter) && Intrinsics.areEqual(this.iconColor, iconDTO.iconColor);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hexCharacter;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IconDTO(accessibility=" + this.accessibility + ", hexCharacter=" + this.hexCharacter + ", iconColor=" + this.iconColor + ")";
    }
}
