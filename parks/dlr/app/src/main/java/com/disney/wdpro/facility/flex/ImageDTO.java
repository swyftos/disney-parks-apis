package com.disney.wdpro.facility.flex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facility/flex/ImageDTO;", "", "accessibility", "", "componentName", "contentType", "placeholder", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "src", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ItemDTO;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getComponentName", "getContentType", "getPlaceholder", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "getSrc", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageDTO {

    @Nullable
    private final String accessibility;

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final ItemDTO placeholder;

    @Nullable
    private final String src;

    @Nullable
    private final String type;

    public ImageDTO(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("componentName") @Nullable String str2, @JsonProperty("contentType") @Nullable String str3, @JsonProperty("placeholder") @Nullable ItemDTO itemDTO, @JsonProperty("src") @Nullable String str4, @JsonProperty("type") @Nullable String str5) {
        this.accessibility = str;
        this.componentName = str2;
        this.contentType = str3;
        this.placeholder = itemDTO;
        this.src = str4;
        this.type = str5;
    }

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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ItemDTO getPlaceholder() {
        return this.placeholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final ImageDTO copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("placeholder") @Nullable ItemDTO placeholder, @JsonProperty("src") @Nullable String src, @JsonProperty("type") @Nullable String type) {
        return new ImageDTO(accessibility, componentName, contentType, placeholder, src, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDTO)) {
            return false;
        }
        ImageDTO imageDTO = (ImageDTO) other;
        return Intrinsics.areEqual(this.accessibility, imageDTO.accessibility) && Intrinsics.areEqual(this.componentName, imageDTO.componentName) && Intrinsics.areEqual(this.contentType, imageDTO.contentType) && Intrinsics.areEqual(this.placeholder, imageDTO.placeholder) && Intrinsics.areEqual(this.src, imageDTO.src) && Intrinsics.areEqual(this.type, imageDTO.type);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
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
    public final ItemDTO getPlaceholder() {
        return this.placeholder;
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    public final String getType() {
        return this.type;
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

    @NotNull
    public String toString() {
        return "ImageDTO(accessibility=" + this.accessibility + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", placeholder=" + this.placeholder + ", src=" + this.src + ", type=" + this.type + ")";
    }
}
