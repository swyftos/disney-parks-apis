package com.disney.wdpro.facility.flex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facility/flex/LabelDTO;", "", "componentName", "", "contentType", "hint", "title", "Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getHint", "getTitle", "()Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "text", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LabelDTO {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String hint;

    @Nullable
    private final com.disney.wdpro.facility.feature.dashsecure.TextDTO title;

    public LabelDTO(@JsonProperty("componentName") @Nullable String str, @JsonProperty("contentType") @Nullable String str2, @JsonProperty("hint") @Nullable String str3, @JsonProperty("title") @Nullable com.disney.wdpro.facility.feature.dashsecure.TextDTO textDTO) {
        this.componentName = str;
        this.contentType = str2;
        this.hint = str3;
        this.title = textDTO;
    }

    public static /* synthetic */ LabelDTO copy$default(LabelDTO labelDTO, String str, String str2, String str3, com.disney.wdpro.facility.feature.dashsecure.TextDTO textDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = labelDTO.componentName;
        }
        if ((i & 2) != 0) {
            str2 = labelDTO.contentType;
        }
        if ((i & 4) != 0) {
            str3 = labelDTO.hint;
        }
        if ((i & 8) != 0) {
            textDTO = labelDTO.title;
        }
        return labelDTO.copy(str, str2, str3, textDTO);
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
    public final String getHint() {
        return this.hint;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final com.disney.wdpro.facility.feature.dashsecure.TextDTO getTitle() {
        return this.title;
    }

    @NotNull
    public final LabelDTO copy(@JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("hint") @Nullable String hint, @JsonProperty("title") @Nullable com.disney.wdpro.facility.feature.dashsecure.TextDTO title) {
        return new LabelDTO(componentName, contentType, hint, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelDTO)) {
            return false;
        }
        LabelDTO labelDTO = (LabelDTO) other;
        return Intrinsics.areEqual(this.componentName, labelDTO.componentName) && Intrinsics.areEqual(this.contentType, labelDTO.contentType) && Intrinsics.areEqual(this.hint, labelDTO.hint) && Intrinsics.areEqual(this.title, labelDTO.title);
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
    public final String getHint() {
        return this.hint;
    }

    @Nullable
    public final String getText() {
        com.disney.wdpro.facility.feature.dashsecure.TextDTO textDTO = this.title;
        if (textDTO != null) {
            return textDTO.getText();
        }
        return null;
    }

    @Nullable
    public final com.disney.wdpro.facility.feature.dashsecure.TextDTO getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hint;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        com.disney.wdpro.facility.feature.dashsecure.TextDTO textDTO = this.title;
        return iHashCode3 + (textDTO != null ? textDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LabelDTO(componentName=" + this.componentName + ", contentType=" + this.contentType + ", hint=" + this.hint + ", title=" + this.title + ")";
    }
}
