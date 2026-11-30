package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facility/model/SearchResultsCollection;", "Ljava/io/Serializable;", "pagination", "Lcom/disney/wdpro/facility/model/Pagination;", "hits", "", "Lcom/disney/wdpro/facility/model/SearchHit;", "<init>", "(Lcom/disney/wdpro/facility/model/Pagination;Ljava/util/List;)V", "getPagination", "()Lcom/disney/wdpro/facility/model/Pagination;", "getHits", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchResultsCollection implements Serializable {

    @NotNull
    private final List<SearchHit> hits;

    @Nullable
    private final Pagination pagination;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsCollection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResultsCollection copy$default(SearchResultsCollection searchResultsCollection, Pagination pagination, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            pagination = searchResultsCollection.pagination;
        }
        if ((i & 2) != 0) {
            list = searchResultsCollection.hits;
        }
        return searchResultsCollection.copy(pagination, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    @NotNull
    public final List<SearchHit> component2() {
        return this.hits;
    }

    @NotNull
    public final SearchResultsCollection copy(@JsonProperty("pagination") @Nullable Pagination pagination, @JsonProperty("hits") @NotNull List<SearchHit> hits) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        return new SearchResultsCollection(pagination, hits);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultsCollection)) {
            return false;
        }
        SearchResultsCollection searchResultsCollection = (SearchResultsCollection) other;
        return Intrinsics.areEqual(this.pagination, searchResultsCollection.pagination) && Intrinsics.areEqual(this.hits, searchResultsCollection.hits);
    }

    @NotNull
    public final List<SearchHit> getHits() {
        return this.hits;
    }

    @Nullable
    public final Pagination getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        Pagination pagination = this.pagination;
        return ((pagination == null ? 0 : pagination.hashCode()) * 31) + this.hits.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchResultsCollection(pagination=" + this.pagination + ", hits=" + this.hits + ")";
    }

    public SearchResultsCollection(@JsonProperty("pagination") @Nullable Pagination pagination, @JsonProperty("hits") @NotNull List<SearchHit> list) {
        Intrinsics.checkNotNullParameter(list, "hits");
        this.pagination = pagination;
        this.hits = list;
    }

    public /* synthetic */ SearchResultsCollection(Pagination pagination, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pagination, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
