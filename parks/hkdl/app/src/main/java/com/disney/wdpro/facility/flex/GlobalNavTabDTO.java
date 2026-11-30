package com.disney.wdpro.facility.flex;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.android.gms.vision.barcode.Barcode;
import hs.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0017J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0017J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0017J¬\u0001\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0017J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b6\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b7\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b\t\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010!R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b=\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b>\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b?\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b@\u0010\u0017R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\bA\u0010\u0017R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\bB\u0010\u0017¨\u0006C"}, d2 = {"Lcom/disney/wdpro/facility/flex/GlobalNavTabDTO;", "Lhs/a;", "", UXProxyConstants.FlowControl.TYPE_KEY, "Lcom/disney/wdpro/facility/flex/LabelDTO;", "label", "hasNotificationSingular", "hasNotificationPlural", "", "isDefault", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "selectedImage", "unselectedImage", "localImageType", "flag", "inverseFlag", "componentName", "contentType", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/LabelDTO;Lcom/disney/wdpro/facility/flex/LabelDTO;Lcom/disney/wdpro/facility/flex/LabelDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/facility/flex/LabelDTO;", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "component7", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/LabelDTO;Lcom/disney/wdpro/facility/flex/LabelDTO;Lcom/disney/wdpro/facility/flex/LabelDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/flex/GlobalNavTabDTO;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Lcom/disney/wdpro/facility/flex/LabelDTO;", "getLabel", "getHasNotificationSingular", "getHasNotificationPlural", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getAnalytics", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "getSelectedImage", "getUnselectedImage", "getLocalImageType", "getFlag", "getInverseFlag", "getComponentName", "getContentType", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlobalNavTabDTO implements a {
    private final DynamicAnalyticsDTO analytics;
    private final String componentName;
    private final String contentType;
    private final String flag;
    private final LabelDTO hasNotificationPlural;
    private final LabelDTO hasNotificationSingular;
    private final String inverseFlag;
    private final Boolean isDefault;
    private final LabelDTO label;
    private final String localImageType;
    private final ImageDTO selectedImage;
    private final String type;
    private final ImageDTO unselectedImage;

    public GlobalNavTabDTO(@JsonProperty(UXProxyConstants.FlowControl.TYPE_KEY) String str, @JsonProperty("label") LabelDTO labelDTO, @JsonProperty("hasNotificationSingular") LabelDTO labelDTO2, @JsonProperty("hasNotificationPlural") LabelDTO labelDTO3, @JsonProperty("isDefault") Boolean bool, @JsonProperty("analytics") DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("selectedImage") ImageDTO imageDTO, @JsonProperty("unselectedImage") ImageDTO imageDTO2, @JsonProperty("localImageType") String str2, @JsonProperty("flag") String str3, @JsonProperty("inverseFlag") String str4, @JsonProperty("componentName") String str5, @JsonProperty("contentType") String str6) {
        this.type = str;
        this.label = labelDTO;
        this.hasNotificationSingular = labelDTO2;
        this.hasNotificationPlural = labelDTO3;
        this.isDefault = bool;
        this.analytics = dynamicAnalyticsDTO;
        this.selectedImage = imageDTO;
        this.unselectedImage = imageDTO2;
        this.localImageType = str2;
        this.flag = str3;
        this.inverseFlag = str4;
        this.componentName = str5;
        this.contentType = str6;
    }

    public static /* synthetic */ GlobalNavTabDTO copy$default(GlobalNavTabDTO globalNavTabDTO, String str, LabelDTO labelDTO, LabelDTO labelDTO2, LabelDTO labelDTO3, Boolean bool, DynamicAnalyticsDTO dynamicAnalyticsDTO, ImageDTO imageDTO, ImageDTO imageDTO2, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = globalNavTabDTO.type;
        }
        return globalNavTabDTO.copy(str, (i & 2) != 0 ? globalNavTabDTO.label : labelDTO, (i & 4) != 0 ? globalNavTabDTO.hasNotificationSingular : labelDTO2, (i & 8) != 0 ? globalNavTabDTO.hasNotificationPlural : labelDTO3, (i & 16) != 0 ? globalNavTabDTO.isDefault : bool, (i & 32) != 0 ? globalNavTabDTO.analytics : dynamicAnalyticsDTO, (i & 64) != 0 ? globalNavTabDTO.selectedImage : imageDTO, (i & Barcode.ITF) != 0 ? globalNavTabDTO.unselectedImage : imageDTO2, (i & 256) != 0 ? globalNavTabDTO.localImageType : str2, (i & Barcode.UPC_A) != 0 ? globalNavTabDTO.flag : str3, (i & Barcode.UPC_E) != 0 ? globalNavTabDTO.inverseFlag : str4, (i & Barcode.PDF417) != 0 ? globalNavTabDTO.componentName : str5, (i & Barcode.AZTEC) != 0 ? globalNavTabDTO.contentType : str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFlag() {
        return this.flag;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInverseFlag() {
        return this.inverseFlag;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LabelDTO getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LabelDTO getHasNotificationSingular() {
        return this.hasNotificationSingular;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LabelDTO getHasNotificationPlural() {
        return this.hasNotificationPlural;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsDefault() {
        return this.isDefault;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDTO getSelectedImage() {
        return this.selectedImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDTO getUnselectedImage() {
        return this.unselectedImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocalImageType() {
        return this.localImageType;
    }

    public final GlobalNavTabDTO copy(@JsonProperty(UXProxyConstants.FlowControl.TYPE_KEY) String type, @JsonProperty("label") LabelDTO label, @JsonProperty("hasNotificationSingular") LabelDTO hasNotificationSingular, @JsonProperty("hasNotificationPlural") LabelDTO hasNotificationPlural, @JsonProperty("isDefault") Boolean isDefault, @JsonProperty("analytics") DynamicAnalyticsDTO analytics, @JsonProperty("selectedImage") ImageDTO selectedImage, @JsonProperty("unselectedImage") ImageDTO unselectedImage, @JsonProperty("localImageType") String localImageType, @JsonProperty("flag") String flag, @JsonProperty("inverseFlag") String inverseFlag, @JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType) {
        return new GlobalNavTabDTO(type, label, hasNotificationSingular, hasNotificationPlural, isDefault, analytics, selectedImage, unselectedImage, localImageType, flag, inverseFlag, componentName, contentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalNavTabDTO)) {
            return false;
        }
        GlobalNavTabDTO globalNavTabDTO = (GlobalNavTabDTO) other;
        return Intrinsics.areEqual(this.type, globalNavTabDTO.type) && Intrinsics.areEqual(this.label, globalNavTabDTO.label) && Intrinsics.areEqual(this.hasNotificationSingular, globalNavTabDTO.hasNotificationSingular) && Intrinsics.areEqual(this.hasNotificationPlural, globalNavTabDTO.hasNotificationPlural) && Intrinsics.areEqual(this.isDefault, globalNavTabDTO.isDefault) && Intrinsics.areEqual(this.analytics, globalNavTabDTO.analytics) && Intrinsics.areEqual(this.selectedImage, globalNavTabDTO.selectedImage) && Intrinsics.areEqual(this.unselectedImage, globalNavTabDTO.unselectedImage) && Intrinsics.areEqual(this.localImageType, globalNavTabDTO.localImageType) && Intrinsics.areEqual(this.flag, globalNavTabDTO.flag) && Intrinsics.areEqual(this.inverseFlag, globalNavTabDTO.inverseFlag) && Intrinsics.areEqual(this.componentName, globalNavTabDTO.componentName) && Intrinsics.areEqual(this.contentType, globalNavTabDTO.contentType);
    }

    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    @Override // hs.a
    public String getFlag() {
        return this.flag;
    }

    public final LabelDTO getHasNotificationPlural() {
        return this.hasNotificationPlural;
    }

    public final LabelDTO getHasNotificationSingular() {
        return this.hasNotificationSingular;
    }

    @Override // hs.a
    public String getInverseFlag() {
        return this.inverseFlag;
    }

    public final LabelDTO getLabel() {
        return this.label;
    }

    public final String getLocalImageType() {
        return this.localImageType;
    }

    public final ImageDTO getSelectedImage() {
        return this.selectedImage;
    }

    public final String getType() {
        return this.type;
    }

    public final ImageDTO getUnselectedImage() {
        return this.unselectedImage;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LabelDTO labelDTO = this.label;
        int iHashCode2 = (iHashCode + (labelDTO == null ? 0 : labelDTO.hashCode())) * 31;
        LabelDTO labelDTO2 = this.hasNotificationSingular;
        int iHashCode3 = (iHashCode2 + (labelDTO2 == null ? 0 : labelDTO2.hashCode())) * 31;
        LabelDTO labelDTO3 = this.hasNotificationPlural;
        int iHashCode4 = (iHashCode3 + (labelDTO3 == null ? 0 : labelDTO3.hashCode())) * 31;
        Boolean bool = this.isDefault;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode6 = (iHashCode5 + (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode())) * 31;
        ImageDTO imageDTO = this.selectedImage;
        int iHashCode7 = (iHashCode6 + (imageDTO == null ? 0 : imageDTO.hashCode())) * 31;
        ImageDTO imageDTO2 = this.unselectedImage;
        int iHashCode8 = (iHashCode7 + (imageDTO2 == null ? 0 : imageDTO2.hashCode())) * 31;
        String str2 = this.localImageType;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flag;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inverseFlag;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.componentName;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contentType;
        return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
    }

    public final Boolean isDefault() {
        return this.isDefault;
    }

    public String toString() {
        return "GlobalNavTabDTO(type=" + this.type + ", label=" + this.label + ", hasNotificationSingular=" + this.hasNotificationSingular + ", hasNotificationPlural=" + this.hasNotificationPlural + ", isDefault=" + this.isDefault + ", analytics=" + this.analytics + ", selectedImage=" + this.selectedImage + ", unselectedImage=" + this.unselectedImage + ", localImageType=" + this.localImageType + ", flag=" + this.flag + ", inverseFlag=" + this.inverseFlag + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ")";
    }
}
