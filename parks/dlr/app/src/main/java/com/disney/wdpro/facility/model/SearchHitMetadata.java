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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facility/model/SearchHitMetadata;", "Ljava/io/Serializable;", "relevanceScore", "", "brand", "", "knowledgeBase", "Lcom/disney/wdpro/facility/model/MetadataKnowledgeBase;", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Lcom/disney/wdpro/facility/model/MetadataKnowledgeBase;)V", "getRelevanceScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBrand", "()Ljava/lang/String;", "getKnowledgeBase", "()Lcom/disney/wdpro/facility/model/MetadataKnowledgeBase;", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/String;Lcom/disney/wdpro/facility/model/MetadataKnowledgeBase;)Lcom/disney/wdpro/facility/model/SearchHitMetadata;", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchHitMetadata implements Serializable {

    @Nullable
    private final String brand;

    @Nullable
    private final MetadataKnowledgeBase knowledgeBase;

    @Nullable
    private final Double relevanceScore;

    public SearchHitMetadata() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SearchHitMetadata copy$default(SearchHitMetadata searchHitMetadata, Double d, String str, MetadataKnowledgeBase metadataKnowledgeBase, int i, Object obj) {
        if ((i & 1) != 0) {
            d = searchHitMetadata.relevanceScore;
        }
        if ((i & 2) != 0) {
            str = searchHitMetadata.brand;
        }
        if ((i & 4) != 0) {
            metadataKnowledgeBase = searchHitMetadata.knowledgeBase;
        }
        return searchHitMetadata.copy(d, str, metadataKnowledgeBase);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRelevanceScore() {
        return this.relevanceScore;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetadataKnowledgeBase getKnowledgeBase() {
        return this.knowledgeBase;
    }

    @NotNull
    public final SearchHitMetadata copy(@JsonProperty("relevanceScore") @Nullable Double relevanceScore, @JsonProperty("brand") @Nullable String brand, @JsonProperty("kb") @Nullable MetadataKnowledgeBase knowledgeBase) {
        return new SearchHitMetadata(relevanceScore, brand, knowledgeBase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHitMetadata)) {
            return false;
        }
        SearchHitMetadata searchHitMetadata = (SearchHitMetadata) other;
        return Intrinsics.areEqual(this.relevanceScore, searchHitMetadata.relevanceScore) && Intrinsics.areEqual(this.brand, searchHitMetadata.brand) && Intrinsics.areEqual(this.knowledgeBase, searchHitMetadata.knowledgeBase);
    }

    @Nullable
    public final String getBrand() {
        return this.brand;
    }

    @Nullable
    public final MetadataKnowledgeBase getKnowledgeBase() {
        return this.knowledgeBase;
    }

    @Nullable
    public final Double getRelevanceScore() {
        return this.relevanceScore;
    }

    public int hashCode() {
        Double d = this.relevanceScore;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        String str = this.brand;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MetadataKnowledgeBase metadataKnowledgeBase = this.knowledgeBase;
        return iHashCode2 + (metadataKnowledgeBase != null ? metadataKnowledgeBase.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchHitMetadata(relevanceScore=" + this.relevanceScore + ", brand=" + this.brand + ", knowledgeBase=" + this.knowledgeBase + ")";
    }

    public SearchHitMetadata(@JsonProperty("relevanceScore") @Nullable Double d, @JsonProperty("brand") @Nullable String str, @JsonProperty("kb") @Nullable MetadataKnowledgeBase metadataKnowledgeBase) {
        this.relevanceScore = d;
        this.brand = str;
        this.knowledgeBase = metadataKnowledgeBase;
    }

    public /* synthetic */ SearchHitMetadata(Double d, String str, MetadataKnowledgeBase metadataKnowledgeBase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : metadataKnowledgeBase);
    }
}
