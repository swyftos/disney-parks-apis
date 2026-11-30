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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facility/flex/BackgroundDTO;", "", "componentName", "", "contentType", "groutColor", "shadowColor", "statusBarColor", "statusBarTextStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getGroutColor", "getShadowColor", "getStatusBarColor", "getStatusBarTextStyle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BackgroundDTO {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String groutColor;

    @Nullable
    private final String shadowColor;

    @Nullable
    private final String statusBarColor;

    @Nullable
    private final String statusBarTextStyle;

    public BackgroundDTO(@JsonProperty("componentName") @Nullable String str, @JsonProperty("contentType") @Nullable String str2, @JsonProperty("groutColor") @ColorDeserialize @Nullable String str3, @JsonProperty("shadowColor") @ColorDeserialize @Nullable String str4, @JsonProperty("statusBarColor") @ColorDeserialize @Nullable String str5, @JsonProperty("statusBarTextStyle") @Nullable String str6) {
        this.componentName = str;
        this.contentType = str2;
        this.groutColor = str3;
        this.shadowColor = str4;
        this.statusBarColor = str5;
        this.statusBarTextStyle = str6;
    }

    public static /* synthetic */ BackgroundDTO copy$default(BackgroundDTO backgroundDTO, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backgroundDTO.componentName;
        }
        if ((i & 2) != 0) {
            str2 = backgroundDTO.contentType;
        }
        if ((i & 4) != 0) {
            str3 = backgroundDTO.groutColor;
        }
        if ((i & 8) != 0) {
            str4 = backgroundDTO.shadowColor;
        }
        if ((i & 16) != 0) {
            str5 = backgroundDTO.statusBarColor;
        }
        if ((i & 32) != 0) {
            str6 = backgroundDTO.statusBarTextStyle;
        }
        String str7 = str5;
        String str8 = str6;
        return backgroundDTO.copy(str, str2, str3, str4, str7, str8);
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
    public final String getGroutColor() {
        return this.groutColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShadowColor() {
        return this.shadowColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusBarTextStyle() {
        return this.statusBarTextStyle;
    }

    @NotNull
    public final BackgroundDTO copy(@JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("groutColor") @ColorDeserialize @Nullable String groutColor, @JsonProperty("shadowColor") @ColorDeserialize @Nullable String shadowColor, @JsonProperty("statusBarColor") @ColorDeserialize @Nullable String statusBarColor, @JsonProperty("statusBarTextStyle") @Nullable String statusBarTextStyle) {
        return new BackgroundDTO(componentName, contentType, groutColor, shadowColor, statusBarColor, statusBarTextStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundDTO)) {
            return false;
        }
        BackgroundDTO backgroundDTO = (BackgroundDTO) other;
        return Intrinsics.areEqual(this.componentName, backgroundDTO.componentName) && Intrinsics.areEqual(this.contentType, backgroundDTO.contentType) && Intrinsics.areEqual(this.groutColor, backgroundDTO.groutColor) && Intrinsics.areEqual(this.shadowColor, backgroundDTO.shadowColor) && Intrinsics.areEqual(this.statusBarColor, backgroundDTO.statusBarColor) && Intrinsics.areEqual(this.statusBarTextStyle, backgroundDTO.statusBarTextStyle);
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
    public final String getGroutColor() {
        return this.groutColor;
    }

    @Nullable
    public final String getShadowColor() {
        return this.shadowColor;
    }

    @Nullable
    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    @Nullable
    public final String getStatusBarTextStyle() {
        return this.statusBarTextStyle;
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groutColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shadowColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.statusBarColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.statusBarTextStyle;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BackgroundDTO(componentName=" + this.componentName + ", contentType=" + this.contentType + ", groutColor=" + this.groutColor + ", shadowColor=" + this.shadowColor + ", statusBarColor=" + this.statusBarColor + ", statusBarTextStyle=" + this.statusBarTextStyle + ")";
    }
}
