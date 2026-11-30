package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facility/flex/TypeDTO;", "", "componentName", "", "contentType", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", OTUXParamsKeys.OT_UX_ICON_COLOR, "title", "Lcom/disney/wdpro/facility/flex/TextDTO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getTitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TypeDTO {
    private final String componentName;
    private final String contentType;
    private final IconDTO icon;
    private final String iconColor;
    private final TextDTO title;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    public final TypeDTO copy(@JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType, @JsonProperty("icon") IconDTO icon, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String iconColor, @JsonProperty("title") TextDTO title) {
        return new TypeDTO(componentName, contentType, icon, iconColor, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeDTO)) {
            return false;
        }
        TypeDTO typeDTO = (TypeDTO) other;
        return Intrinsics.areEqual(this.componentName, typeDTO.componentName) && Intrinsics.areEqual(this.contentType, typeDTO.contentType) && Intrinsics.areEqual(this.icon, typeDTO.icon) && Intrinsics.areEqual(this.iconColor, typeDTO.iconColor) && Intrinsics.areEqual(this.title, typeDTO.title);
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

    public String toString() {
        return "TypeDTO(componentName=" + this.componentName + ", contentType=" + this.contentType + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", title=" + this.title + ')';
    }

    public TypeDTO(@JsonProperty("componentName") String str, @JsonProperty("contentType") String str2, @JsonProperty("icon") IconDTO iconDTO, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String str3, @JsonProperty("title") TextDTO textDTO) {
        this.componentName = str;
        this.contentType = str2;
        this.icon = iconDTO;
        this.iconColor = str3;
        this.title = textDTO;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final IconDTO getIcon() {
        return this.icon;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final TextDTO getTitle() {
        return this.title;
    }
}
