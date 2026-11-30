package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facility/model/MetadataKnowledgeBase;", "Ljava/io/Serializable;", "name", "", "index", "datastore", "indexVersion", "datastoreVersion", "sourceName", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getIndex", "getDatastore", "getIndexVersion", "getDatastoreVersion", "getSourceName", "getLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetadataKnowledgeBase implements Serializable {

    @Nullable
    private final String datastore;

    @Nullable
    private final String datastoreVersion;

    @Nullable
    private final String index;

    @Nullable
    private final String indexVersion;

    @Nullable
    private final String link;

    @Nullable
    private final String name;

    @Nullable
    private final String sourceName;

    public MetadataKnowledgeBase() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ MetadataKnowledgeBase copy$default(MetadataKnowledgeBase metadataKnowledgeBase, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metadataKnowledgeBase.name;
        }
        if ((i & 2) != 0) {
            str2 = metadataKnowledgeBase.index;
        }
        if ((i & 4) != 0) {
            str3 = metadataKnowledgeBase.datastore;
        }
        if ((i & 8) != 0) {
            str4 = metadataKnowledgeBase.indexVersion;
        }
        if ((i & 16) != 0) {
            str5 = metadataKnowledgeBase.datastoreVersion;
        }
        if ((i & 32) != 0) {
            str6 = metadataKnowledgeBase.sourceName;
        }
        if ((i & 64) != 0) {
            str7 = metadataKnowledgeBase.link;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return metadataKnowledgeBase.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIndex() {
        return this.index;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDatastore() {
        return this.datastore;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIndexVersion() {
        return this.indexVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDatastoreVersion() {
        return this.datastoreVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final MetadataKnowledgeBase copy(@JsonProperty("name") @Nullable String name, @JsonProperty("index") @Nullable String index, @JsonProperty("datastore") @Nullable String datastore, @JsonProperty("indexVersion") @Nullable String indexVersion, @JsonProperty("datastoreVersion") @Nullable String datastoreVersion, @JsonProperty("sourceName") @Nullable String sourceName, @JsonProperty("link") @Nullable String link) {
        return new MetadataKnowledgeBase(name, index, datastore, indexVersion, datastoreVersion, sourceName, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataKnowledgeBase)) {
            return false;
        }
        MetadataKnowledgeBase metadataKnowledgeBase = (MetadataKnowledgeBase) other;
        return Intrinsics.areEqual(this.name, metadataKnowledgeBase.name) && Intrinsics.areEqual(this.index, metadataKnowledgeBase.index) && Intrinsics.areEqual(this.datastore, metadataKnowledgeBase.datastore) && Intrinsics.areEqual(this.indexVersion, metadataKnowledgeBase.indexVersion) && Intrinsics.areEqual(this.datastoreVersion, metadataKnowledgeBase.datastoreVersion) && Intrinsics.areEqual(this.sourceName, metadataKnowledgeBase.sourceName) && Intrinsics.areEqual(this.link, metadataKnowledgeBase.link);
    }

    @Nullable
    public final String getDatastore() {
        return this.datastore;
    }

    @Nullable
    public final String getDatastoreVersion() {
        return this.datastoreVersion;
    }

    @Nullable
    public final String getIndex() {
        return this.index;
    }

    @Nullable
    public final String getIndexVersion() {
        return this.indexVersion;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSourceName() {
        return this.sourceName;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.index;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.datastore;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.indexVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.datastoreVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sourceName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.link;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MetadataKnowledgeBase(name=" + this.name + ", index=" + this.index + ", datastore=" + this.datastore + ", indexVersion=" + this.indexVersion + ", datastoreVersion=" + this.datastoreVersion + ", sourceName=" + this.sourceName + ", link=" + this.link + ")";
    }

    public MetadataKnowledgeBase(@JsonProperty("name") @Nullable String str, @JsonProperty("index") @Nullable String str2, @JsonProperty("datastore") @Nullable String str3, @JsonProperty("indexVersion") @Nullable String str4, @JsonProperty("datastoreVersion") @Nullable String str5, @JsonProperty("sourceName") @Nullable String str6, @JsonProperty("link") @Nullable String str7) {
        this.name = str;
        this.index = str2;
        this.datastore = str3;
        this.indexVersion = str4;
        this.datastoreVersion = str5;
        this.sourceName = str6;
        this.link = str7;
    }

    public /* synthetic */ MetadataKnowledgeBase(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
