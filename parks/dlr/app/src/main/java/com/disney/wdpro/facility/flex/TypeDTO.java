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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facility/flex/TypeDTO;", "", "componentName", "", "contentType", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", "iconColor", "title", "Lcom/disney/wdpro/facility/flex/TextDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getTitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TypeDTO {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final IconDTO icon;

    @Nullable
    private final String iconColor;

    @Nullable
    private final TextDTO title;

    public TypeDTO(@JsonProperty("componentName") @Nullable String str, @JsonProperty("contentType") @Nullable String str2, @JsonProperty("icon") @Nullable IconDTO iconDTO, @JsonProperty("iconColor") @ColorDeserialize @Nullable String str3, @JsonProperty("title") @Nullable TextDTO textDTO) {
        this.componentName = str;
        this.contentType = str2;
        this.icon = iconDTO;
        this.iconColor = str3;
        this.title = textDTO;
    }

    public static /* synthetic */ TypeDTO copy$default(TypeDTO typeDTO, String str, String str2, IconDTO iconDTO, String str3, TextDTO textDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = typeDTO.componentName;
        }
        if ((i & 2) != 0) {
            str2 = typeDTO.contentType;
        }
        if ((i & 4) != 0) {
            iconDTO = typeDTO.icon;
        }
        if ((i & 8) != 0) {
            str3 = typeDTO.iconColor;
        }
        if ((i & 16) != 0) {
            textDTO = typeDTO.title;
        }
        TextDTO textDTO2 = textDTO;
        IconDTO iconDTO2 = iconDTO;
        return typeDTO.copy(str, str2, iconDTO2, str3, textDTO2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    @NotNull
    public final TypeDTO copy(@JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("icon") @Nullable IconDTO icon, @JsonProperty("iconColor") @ColorDeserialize @Nullable String iconColor, @JsonProperty("title") @Nullable TextDTO title) {
        return new TypeDTO(componentName, contentType, icon, iconColor, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeDTO)) {
            return false;
        }
        TypeDTO typeDTO = (TypeDTO) other;
        return Intrinsics.areEqual(this.componentName, typeDTO.componentName) && Intrinsics.areEqual(this.contentType, typeDTO.contentType) && Intrinsics.areEqual(this.icon, typeDTO.icon) && Intrinsics.areEqual(this.iconColor, typeDTO.iconColor) && Intrinsics.areEqual(this.title, typeDTO.title);
    }

    @Nullable
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IconDTO iconDTO = this.icon;
        int iHashCode3 = (iHashCode2 + (iconDTO == null ? 0 : iconDTO.hashCode())) * 31;
        String str3 = this.iconColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextDTO textDTO = this.title;
        return iHashCode4 + (textDTO != null ? textDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypeDTO(componentName=" + this.componentName + ", contentType=" + this.contentType + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", title=" + this.title + ")";
    }
}
