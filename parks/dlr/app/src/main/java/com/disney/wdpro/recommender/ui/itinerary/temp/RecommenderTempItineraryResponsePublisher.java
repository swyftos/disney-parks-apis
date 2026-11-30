package com.disney.wdpro.recommender.ui.itinerary.temp;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\t\nJ \u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;", "", "publishItineraryResponse", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseEvent;", "itineraryResponse", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "existingItineraryItemsResponse", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "RecommenderTempItineraryResponseEvent", "RecommenderTempItineraryResponseData", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderTempItineraryResponsePublisher {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseData;", "", "itineraryResponse", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "existingItineraryItemsResponse", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;Ljava/util/List;)V", "getItineraryResponse", "()Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "getExistingItineraryItemsResponse", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class RecommenderTempItineraryResponseData {
        public static final int $stable = 8;

        @NotNull
        private final List<ItineraryItem> existingItineraryItemsResponse;

        @Nullable
        private final V1ItineraryResponse itineraryResponse;

        public RecommenderTempItineraryResponseData(@Nullable V1ItineraryResponse v1ItineraryResponse, @NotNull List<? extends ItineraryItem> list) {
            Intrinsics.checkNotNullParameter(list, "existingItineraryItemsResponse");
            this.itineraryResponse = v1ItineraryResponse;
            this.existingItineraryItemsResponse = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommenderTempItineraryResponseData copy$default(RecommenderTempItineraryResponseData recommenderTempItineraryResponseData, V1ItineraryResponse v1ItineraryResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                v1ItineraryResponse = recommenderTempItineraryResponseData.itineraryResponse;
            }
            if ((i & 2) != 0) {
                list = recommenderTempItineraryResponseData.existingItineraryItemsResponse;
            }
            return recommenderTempItineraryResponseData.copy(v1ItineraryResponse, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final V1ItineraryResponse getItineraryResponse() {
            return this.itineraryResponse;
        }

        @NotNull
        public final List<ItineraryItem> component2() {
            return this.existingItineraryItemsResponse;
        }

        @NotNull
        public final RecommenderTempItineraryResponseData copy(@Nullable V1ItineraryResponse itineraryResponse, @NotNull List<? extends ItineraryItem> existingItineraryItemsResponse) {
            Intrinsics.checkNotNullParameter(existingItineraryItemsResponse, "existingItineraryItemsResponse");
            return new RecommenderTempItineraryResponseData(itineraryResponse, existingItineraryItemsResponse);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderTempItineraryResponseData)) {
                return false;
            }
            RecommenderTempItineraryResponseData recommenderTempItineraryResponseData = (RecommenderTempItineraryResponseData) other;
            return Intrinsics.areEqual(this.itineraryResponse, recommenderTempItineraryResponseData.itineraryResponse) && Intrinsics.areEqual(this.existingItineraryItemsResponse, recommenderTempItineraryResponseData.existingItineraryItemsResponse);
        }

        @NotNull
        public final List<ItineraryItem> getExistingItineraryItemsResponse() {
            return this.existingItineraryItemsResponse;
        }

        @Nullable
        public final V1ItineraryResponse getItineraryResponse() {
            return this.itineraryResponse;
        }

        public int hashCode() {
            V1ItineraryResponse v1ItineraryResponse = this.itineraryResponse;
            return ((v1ItineraryResponse == null ? 0 : v1ItineraryResponse.hashCode()) * 31) + this.existingItineraryItemsResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderTempItineraryResponseData(itineraryResponse=" + this.itineraryResponse + ", existingItineraryItemsResponse=" + this.existingItineraryItemsResponse + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseData;", "<init>", "()V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class RecommenderTempItineraryResponseEvent extends t<RecommenderTempItineraryResponseData> {
        public static final int $stable = 8;
    }

    @UIEvent
    @NotNull
    RecommenderTempItineraryResponseEvent publishItineraryResponse(@Nullable V1ItineraryResponse itineraryResponse, @NotNull List<? extends ItineraryItem> existingItineraryItemsResponse);
}
