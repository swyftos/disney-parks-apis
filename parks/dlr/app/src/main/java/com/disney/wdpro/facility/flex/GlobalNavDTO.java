package com.disney.wdpro.facility.flex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facility/flex/GlobalNavDTO;", "", "id", "", "componentName", "contentType", "name", "tabs", "", "Lcom/disney/wdpro/facility/flex/GlobalNavTabDTO;", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getComponentName", "getContentType", "getName", "getTabs", "()Ljava/util/List;", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GlobalNavDTO {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final List<GlobalNavTabDTO> tabs;

    @Nullable
    private final String version;

    public GlobalNavDTO(@JsonProperty("_id") @Nullable String str, @JsonProperty("componentName") @Nullable String str2, @JsonProperty("contentType") @Nullable String str3, @JsonProperty("name") @Nullable String str4, @JsonProperty("tabs") @Nullable List<GlobalNavTabDTO> list, @JsonProperty("version") @Nullable String str5) {
        this.id = str;
        this.componentName = str2;
        this.contentType = str3;
        this.name = str4;
        this.tabs = list;
        this.version = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GlobalNavDTO copy$default(GlobalNavDTO globalNavDTO, String str, String str2, String str3, String str4, List list, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = globalNavDTO.id;
        }
        if ((i & 2) != 0) {
            str2 = globalNavDTO.componentName;
        }
        if ((i & 4) != 0) {
            str3 = globalNavDTO.contentType;
        }
        if ((i & 8) != 0) {
            str4 = globalNavDTO.name;
        }
        if ((i & 16) != 0) {
            list = globalNavDTO.tabs;
        }
        if ((i & 32) != 0) {
            str5 = globalNavDTO.version;
        }
        List list2 = list;
        String str6 = str5;
        return globalNavDTO.copy(str, str2, str3, str4, list2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<GlobalNavTabDTO> component5() {
        return this.tabs;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final GlobalNavDTO copy(@JsonProperty("_id") @Nullable String id, @JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("name") @Nullable String name, @JsonProperty("tabs") @Nullable List<GlobalNavTabDTO> tabs, @JsonProperty("version") @Nullable String version) {
        return new GlobalNavDTO(id, componentName, contentType, name, tabs, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalNavDTO)) {
            return false;
        }
        GlobalNavDTO globalNavDTO = (GlobalNavDTO) other;
        return Intrinsics.areEqual(this.id, globalNavDTO.id) && Intrinsics.areEqual(this.componentName, globalNavDTO.componentName) && Intrinsics.areEqual(this.contentType, globalNavDTO.contentType) && Intrinsics.areEqual(this.name, globalNavDTO.name) && Intrinsics.areEqual(this.tabs, globalNavDTO.tabs) && Intrinsics.areEqual(this.version, globalNavDTO.version);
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
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<GlobalNavTabDTO> getTabs() {
        return this.tabs;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<GlobalNavTabDTO> list = this.tabs;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.version;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GlobalNavDTO(id=" + this.id + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", name=" + this.name + ", tabs=" + this.tabs + ", version=" + this.version + ")";
    }
}
