package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facility/flex/ImageDTO;", "", "accessibility", "", "componentName", "contentType", "placeholder", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "src", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ItemDTO;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getComponentName", "getContentType", "getPlaceholder", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "getSrc", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ImageDTO {
    private final String accessibility;
    private final String componentName;
    private final String contentType;
    private final ItemDTO placeholder;
    private final String src;
    private final String type;

    public static /* synthetic */ ImageDTO copy$default(ImageDTO imageDTO, String str, String str2, String str3, ItemDTO itemDTO, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageDTO.accessibility;
        }
        if ((i & 2) != 0) {
            str2 = imageDTO.componentName;
        }
        if ((i & 4) != 0) {
            str3 = imageDTO.contentType;
        }
        if ((i & 8) != 0) {
            itemDTO = imageDTO.placeholder;
        }
        if ((i & 16) != 0) {
            str4 = imageDTO.src;
        }
        if ((i & 32) != 0) {
            str5 = imageDTO.type;
        }
        String str6 = str4;
        String str7 = str5;
        return imageDTO.copy(str, str2, str3, itemDTO, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ItemDTO getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final ImageDTO copy(@JsonProperty("accessibility") String accessibility, @JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType, @JsonProperty("placeholder") ItemDTO placeholder, @JsonProperty("src") String src, @JsonProperty("type") String type) {
        return new ImageDTO(accessibility, componentName, contentType, placeholder, src, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDTO)) {
            return false;
        }
        ImageDTO imageDTO = (ImageDTO) other;
        return Intrinsics.areEqual(this.accessibility, imageDTO.accessibility) && Intrinsics.areEqual(this.componentName, imageDTO.componentName) && Intrinsics.areEqual(this.contentType, imageDTO.contentType) && Intrinsics.areEqual(this.placeholder, imageDTO.placeholder) && Intrinsics.areEqual(this.src, imageDTO.src) && Intrinsics.areEqual(this.type, imageDTO.type);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ItemDTO itemDTO = this.placeholder;
        int iHashCode4 = (iHashCode3 + (itemDTO == null ? 0 : itemDTO.hashCode())) * 31;
        String str4 = this.src;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ImageDTO(accessibility=" + this.accessibility + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", placeholder=" + this.placeholder + ", src=" + this.src + ", type=" + this.type + ')';
    }

    public ImageDTO(@JsonProperty("accessibility") String str, @JsonProperty("componentName") String str2, @JsonProperty("contentType") String str3, @JsonProperty("placeholder") ItemDTO itemDTO, @JsonProperty("src") String str4, @JsonProperty("type") String str5) {
        this.accessibility = str;
        this.componentName = str2;
        this.contentType = str3;
        this.placeholder = itemDTO;
        this.src = str4;
        this.type = str5;
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final ItemDTO getPlaceholder() {
        return this.placeholder;
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getType() {
        return this.type;
    }
}
