package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001cJx\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001c¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "items", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryDate", "", "id", "parks", "Lcom/disney/wdpro/recommender/services/model/ParkItem;", "conflicts", "Lcom/disney/wdpro/recommender/services/model/IItinerary$Conflicts;", "multipleQueuesOpen", "", "hasAllMustDos", "failureToLoadItinerary", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItineraryDate", "()Ljava/lang/String;", "getId", "getParks", "getConflicts", "getMultipleQueuesOpen", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasAllMustDos", "getFailureToLoadItinerary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "equals", "other", "", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3Itinerary implements IItinerary {

    @Nullable
    private final List<IItinerary.Conflicts> conflicts;

    @Nullable
    private final Boolean failureToLoadItinerary;

    @Nullable
    private final Boolean hasAllMustDos;

    @NotNull
    private final String id;

    @NotNull
    private List<ItineraryItem> items;

    @NotNull
    private final String itineraryDate;

    @Nullable
    private final Boolean multipleQueuesOpen;

    @NotNull
    private final List<ParkItem> parks;

    public V3Itinerary() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V3Itinerary copy$default(V3Itinerary v3Itinerary, List list, String str, String str2, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = v3Itinerary.items;
        }
        if ((i & 2) != 0) {
            str = v3Itinerary.itineraryDate;
        }
        if ((i & 4) != 0) {
            str2 = v3Itinerary.id;
        }
        if ((i & 8) != 0) {
            list2 = v3Itinerary.parks;
        }
        if ((i & 16) != 0) {
            list3 = v3Itinerary.conflicts;
        }
        if ((i & 32) != 0) {
            bool = v3Itinerary.multipleQueuesOpen;
        }
        if ((i & 64) != 0) {
            bool2 = v3Itinerary.hasAllMustDos;
        }
        if ((i & 128) != 0) {
            bool3 = v3Itinerary.failureToLoadItinerary;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        List list4 = list3;
        Boolean bool6 = bool;
        return v3Itinerary.copy(list, str, str2, list2, list4, bool6, bool4, bool5);
    }

    @NotNull
    public final List<ItineraryItem> component1() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ParkItem> component4() {
        return this.parks;
    }

    @Nullable
    public final List<IItinerary.Conflicts> component5() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHasAllMustDos() {
        return this.hasAllMustDos;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getFailureToLoadItinerary() {
        return this.failureToLoadItinerary;
    }

    @NotNull
    public final V3Itinerary copy(@NotNull List<ItineraryItem> items, @NotNull String itineraryDate, @NotNull String id, @NotNull List<ParkItem> parks, @Nullable List<? extends IItinerary.Conflicts> conflicts, @Nullable Boolean multipleQueuesOpen, @Nullable Boolean hasAllMustDos, @Nullable Boolean failureToLoadItinerary) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parks, "parks");
        return new V3Itinerary(items, itineraryDate, id, parks, conflicts, multipleQueuesOpen, hasAllMustDos, failureToLoadItinerary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3Itinerary)) {
            return false;
        }
        V3Itinerary v3Itinerary = (V3Itinerary) other;
        return Intrinsics.areEqual(this.items, v3Itinerary.items) && Intrinsics.areEqual(this.itineraryDate, v3Itinerary.itineraryDate) && Intrinsics.areEqual(this.id, v3Itinerary.id) && Intrinsics.areEqual(this.parks, v3Itinerary.parks) && Intrinsics.areEqual(this.conflicts, v3Itinerary.conflicts) && Intrinsics.areEqual(this.multipleQueuesOpen, v3Itinerary.multipleQueuesOpen) && Intrinsics.areEqual(this.hasAllMustDos, v3Itinerary.hasAllMustDos) && Intrinsics.areEqual(this.failureToLoadItinerary, v3Itinerary.failureToLoadItinerary);
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @Nullable
    public List<IItinerary.Conflicts> getConflicts() {
        return this.conflicts;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @Nullable
    public Boolean getFailureToLoadItinerary() {
        return this.failureToLoadItinerary;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @Nullable
    public Boolean getHasAllMustDos() {
        return this.hasAllMustDos;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @NotNull
    public List<ItineraryItem> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @NotNull
    public String getItineraryDate() {
        return this.itineraryDate;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @Nullable
    public Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    @NotNull
    public List<ParkItem> getParks() {
        return this.parks;
    }

    public int hashCode() {
        int iHashCode = ((((((this.items.hashCode() * 31) + this.itineraryDate.hashCode()) * 31) + this.id.hashCode()) * 31) + this.parks.hashCode()) * 31;
        List<IItinerary.Conflicts> list = this.conflicts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.multipleQueuesOpen;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasAllMustDos;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.failureToLoadItinerary;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Override // com.disney.wdpro.recommender.services.model.IItinerary
    public void setItems(@NotNull List<ItineraryItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @NotNull
    public String toString() {
        return "V3Itinerary(items=" + this.items + ", itineraryDate=" + this.itineraryDate + ", id=" + this.id + ", parks=" + this.parks + ", conflicts=" + this.conflicts + ", multipleQueuesOpen=" + this.multipleQueuesOpen + ", hasAllMustDos=" + this.hasAllMustDos + ", failureToLoadItinerary=" + this.failureToLoadItinerary + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V3Itinerary(@NotNull List<ItineraryItem> list, @NotNull String str, @NotNull String str2, @NotNull List<ParkItem> list2, @Nullable List<? extends IItinerary.Conflicts> list3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str, "itineraryDate");
        Intrinsics.checkNotNullParameter(str2, "id");
        Intrinsics.checkNotNullParameter(list2, "parks");
        this.items = list;
        this.itineraryDate = str;
        this.id = str2;
        this.parks = list2;
        this.conflicts = list3;
        this.multipleQueuesOpen = bool;
        this.hasAllMustDos = bool2;
        this.failureToLoadItinerary = bool3;
    }

    public /* synthetic */ V3Itinerary(List list, String str, String str2, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? null : list3, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : bool2, (i & 128) != 0 ? null : bool3);
    }
}
