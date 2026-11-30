package a60;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import i50.V1ItineraryResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a60.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"La60/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Li50/d0;", "itineraryResponse", "Li50/d0;", "b", "()Li50/d0;", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "existingItineraryItemsResponse", "Ljava/util/List;", "a", "()Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderTempItineraryResponseData {
    private final List<ItineraryItem> existingItineraryItemsResponse;
    private final V1ItineraryResponse itineraryResponse;

    public final List<ItineraryItem> a() {
        return this.existingItineraryItemsResponse;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final V1ItineraryResponse getItineraryResponse() {
        return this.itineraryResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderTempItineraryResponseData)) {
            return false;
        }
        RecommenderTempItineraryResponseData recommenderTempItineraryResponseData = (RecommenderTempItineraryResponseData) other;
        return Intrinsics.areEqual(this.itineraryResponse, recommenderTempItineraryResponseData.itineraryResponse) && Intrinsics.areEqual(this.existingItineraryItemsResponse, recommenderTempItineraryResponseData.existingItineraryItemsResponse);
    }

    public int hashCode() {
        V1ItineraryResponse v1ItineraryResponse = this.itineraryResponse;
        return ((v1ItineraryResponse == null ? 0 : v1ItineraryResponse.hashCode()) * 31) + this.existingItineraryItemsResponse.hashCode();
    }

    public String toString() {
        return "RecommenderTempItineraryResponseData(itineraryResponse=" + this.itineraryResponse + ", existingItineraryItemsResponse=" + this.existingItineraryItemsResponse + ")";
    }
}
