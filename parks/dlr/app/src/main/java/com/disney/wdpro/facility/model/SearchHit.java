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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facility/model/SearchHit;", "Ljava/io/Serializable;", "metadata", "Lcom/disney/wdpro/facility/model/SearchHitMetadata;", "document", "Lcom/disney/wdpro/facility/model/SearchItem;", "<init>", "(Lcom/disney/wdpro/facility/model/SearchHitMetadata;Lcom/disney/wdpro/facility/model/SearchItem;)V", "getMetadata", "()Lcom/disney/wdpro/facility/model/SearchHitMetadata;", "getDocument", "()Lcom/disney/wdpro/facility/model/SearchItem;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchHit implements Serializable {

    @NotNull
    private final SearchItem document;

    @Nullable
    private final SearchHitMetadata metadata;

    public SearchHit(@JsonProperty("metadata") @Nullable SearchHitMetadata searchHitMetadata, @JsonProperty("document") @NotNull SearchItem searchItem) {
        Intrinsics.checkNotNullParameter(searchItem, "document");
        this.metadata = searchHitMetadata;
        this.document = searchItem;
    }

    public static /* synthetic */ SearchHit copy$default(SearchHit searchHit, SearchHitMetadata searchHitMetadata, SearchItem searchItem, int i, Object obj) {
        if ((i & 1) != 0) {
            searchHitMetadata = searchHit.metadata;
        }
        if ((i & 2) != 0) {
            searchItem = searchHit.document;
        }
        return searchHit.copy(searchHitMetadata, searchItem);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SearchHitMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SearchItem getDocument() {
        return this.document;
    }

    @NotNull
    public final SearchHit copy(@JsonProperty("metadata") @Nullable SearchHitMetadata metadata, @JsonProperty("document") @NotNull SearchItem document) {
        Intrinsics.checkNotNullParameter(document, "document");
        return new SearchHit(metadata, document);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHit)) {
            return false;
        }
        SearchHit searchHit = (SearchHit) other;
        return Intrinsics.areEqual(this.metadata, searchHit.metadata) && Intrinsics.areEqual(this.document, searchHit.document);
    }

    @NotNull
    public final SearchItem getDocument() {
        return this.document;
    }

    @Nullable
    public final SearchHitMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        SearchHitMetadata searchHitMetadata = this.metadata;
        return ((searchHitMetadata == null ? 0 : searchHitMetadata.hashCode()) * 31) + this.document.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchHit(metadata=" + this.metadata + ", document=" + this.document + ")";
    }

    public /* synthetic */ SearchHit(SearchHitMetadata searchHitMetadata, SearchItem searchItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : searchHitMetadata, searchItem);
    }
}
