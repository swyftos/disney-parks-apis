package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWCSGraphQLModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/GraphQLResponse;", "", "data", "Lcom/go/disney/disneycruise/athome/ewcs/ResponseData;", "errors", "", "Lcom/go/disney/disneycruise/athome/ewcs/GraphQLErrorItem;", "<init>", "(Lcom/go/disney/disneycruise/athome/ewcs/ResponseData;Ljava/util/List;)V", "getData", "()Lcom/go/disney/disneycruise/athome/ewcs/ResponseData;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GraphQLResponse {
    public static final int $stable = 8;
    private final ResponseData data;
    private final List<GraphQLErrorItem> errors;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphQLResponse copy$default(GraphQLResponse graphQLResponse, ResponseData responseData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            responseData = graphQLResponse.data;
        }
        if ((i & 2) != 0) {
            list = graphQLResponse.errors;
        }
        return graphQLResponse.copy(responseData, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseData getData() {
        return this.data;
    }

    public final List<GraphQLErrorItem> component2() {
        return this.errors;
    }

    public final GraphQLResponse copy(ResponseData data, List<GraphQLErrorItem> errors) {
        return new GraphQLResponse(data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQLResponse)) {
            return false;
        }
        GraphQLResponse graphQLResponse = (GraphQLResponse) other;
        return Intrinsics.areEqual(this.data, graphQLResponse.data) && Intrinsics.areEqual(this.errors, graphQLResponse.errors);
    }

    public int hashCode() {
        ResponseData responseData = this.data;
        int iHashCode = (responseData == null ? 0 : responseData.hashCode()) * 31;
        List<GraphQLErrorItem> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GraphQLResponse(data=" + this.data + ", errors=" + this.errors + ")";
    }

    public GraphQLResponse(ResponseData responseData, List<GraphQLErrorItem> list) {
        this.data = responseData;
        this.errors = list;
    }

    public final ResponseData getData() {
        return this.data;
    }

    public final List<GraphQLErrorItem> getErrors() {
        return this.errors;
    }
}
