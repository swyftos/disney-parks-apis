package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ParkItem;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\u008e\u0001\u00101\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", "items", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryDate", "", RecommenderConstants.ID, "parks", "Lcom/disney/wdpro/recommender/services/model/ParkItem;", "conflicts", "Lcom/disney/wdpro/recommender/services/model/IItinerary$Conflicts;", "multipleQueuesOpen", "", "hasAllMustDos", "failureToLoadItinerary", "genieDayDate", "Ljava/time/LocalDate;", "itineraryConflicted", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Z)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItineraryDate", "()Ljava/lang/String;", "getId", "getParks", "getConflicts", "getMultipleQueuesOpen", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasAllMustDos", "getFailureToLoadItinerary", "getGenieDayDate", "()Ljava/time/LocalDate;", "getItineraryConflicted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Z)Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "equals", "other", "", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderItinerary implements IItinerary {
    public static final int $stable = 8;

    @Nullable
    private final List<IItinerary.Conflicts> conflicts;

    @Nullable
    private final Boolean failureToLoadItinerary;

    @Nullable
    private final LocalDate genieDayDate;

    @Nullable
    private final Boolean hasAllMustDos;

    @NotNull
    private final String id;

    @NotNull
    private List<ItineraryItem> items;
    private final boolean itineraryConflicted;

    @NotNull
    private final String itineraryDate;

    @Nullable
    private final Boolean multipleQueuesOpen;

    @NotNull
    private final List<ParkItem> parks;

    public RecommenderItinerary(@NotNull List<ItineraryItem> list, @NotNull String str, @NotNull String str2, @NotNull List<ParkItem> list2, @Nullable List<? extends IItinerary.Conflicts> list3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable LocalDate localDate, boolean z) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str, "itineraryDate");
        Intrinsics.checkNotNullParameter(str2, RecommenderConstants.ID);
        Intrinsics.checkNotNullParameter(list2, "parks");
        this.items = list;
        this.itineraryDate = str;
        this.id = str2;
        this.parks = list2;
        this.conflicts = list3;
        this.multipleQueuesOpen = bool;
        this.hasAllMustDos = bool2;
        this.failureToLoadItinerary = bool3;
        this.genieDayDate = localDate;
        this.itineraryConflicted = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderItinerary copy$default(RecommenderItinerary recommenderItinerary, List list, String str, String str2, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, LocalDate localDate, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommenderItinerary.items;
        }
        if ((i & 2) != 0) {
            str = recommenderItinerary.itineraryDate;
        }
        if ((i & 4) != 0) {
            str2 = recommenderItinerary.id;
        }
        if ((i & 8) != 0) {
            list2 = recommenderItinerary.parks;
        }
        if ((i & 16) != 0) {
            list3 = recommenderItinerary.conflicts;
        }
        if ((i & 32) != 0) {
            bool = recommenderItinerary.multipleQueuesOpen;
        }
        if ((i & 64) != 0) {
            bool2 = recommenderItinerary.hasAllMustDos;
        }
        if ((i & 128) != 0) {
            bool3 = recommenderItinerary.failureToLoadItinerary;
        }
        if ((i & 256) != 0) {
            localDate = recommenderItinerary.genieDayDate;
        }
        if ((i & 512) != 0) {
            z = recommenderItinerary.itineraryConflicted;
        }
        LocalDate localDate2 = localDate;
        boolean z2 = z;
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        List list4 = list3;
        Boolean bool6 = bool;
        return recommenderItinerary.copy(list, str, str2, list2, list4, bool6, bool4, bool5, localDate2, z2);
    }

    @NotNull
    public final List<ItineraryItem> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getItineraryConflicted() {
        return this.itineraryConflicted;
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

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDate getGenieDayDate() {
        return this.genieDayDate;
    }

    @NotNull
    public final RecommenderItinerary copy(@NotNull List<ItineraryItem> items, @NotNull String itineraryDate, @NotNull String id, @NotNull List<ParkItem> parks, @Nullable List<? extends IItinerary.Conflicts> conflicts, @Nullable Boolean multipleQueuesOpen, @Nullable Boolean hasAllMustDos, @Nullable Boolean failureToLoadItinerary, @Nullable LocalDate genieDayDate, boolean itineraryConflicted) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        Intrinsics.checkNotNullParameter(parks, "parks");
        return new RecommenderItinerary(items, itineraryDate, id, parks, conflicts, multipleQueuesOpen, hasAllMustDos, failureToLoadItinerary, genieDayDate, itineraryConflicted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderItinerary)) {
            return false;
        }
        RecommenderItinerary recommenderItinerary = (RecommenderItinerary) other;
        return Intrinsics.areEqual(this.items, recommenderItinerary.items) && Intrinsics.areEqual(this.itineraryDate, recommenderItinerary.itineraryDate) && Intrinsics.areEqual(this.id, recommenderItinerary.id) && Intrinsics.areEqual(this.parks, recommenderItinerary.parks) && Intrinsics.areEqual(this.conflicts, recommenderItinerary.conflicts) && Intrinsics.areEqual(this.multipleQueuesOpen, recommenderItinerary.multipleQueuesOpen) && Intrinsics.areEqual(this.hasAllMustDos, recommenderItinerary.hasAllMustDos) && Intrinsics.areEqual(this.failureToLoadItinerary, recommenderItinerary.failureToLoadItinerary) && Intrinsics.areEqual(this.genieDayDate, recommenderItinerary.genieDayDate) && this.itineraryConflicted == recommenderItinerary.itineraryConflicted;
    }

    @Nullable
    public List<IItinerary.Conflicts> getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public Boolean getFailureToLoadItinerary() {
        return this.failureToLoadItinerary;
    }

    @Nullable
    public final LocalDate getGenieDayDate() {
        return this.genieDayDate;
    }

    @Nullable
    public Boolean getHasAllMustDos() {
        return this.hasAllMustDos;
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public List<ItineraryItem> getItems() {
        return this.items;
    }

    public final boolean getItineraryConflicted() {
        return this.itineraryConflicted;
    }

    @NotNull
    public String getItineraryDate() {
        return this.itineraryDate;
    }

    @Nullable
    public Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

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
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        LocalDate localDate = this.genieDayDate;
        return ((iHashCode5 + (localDate != null ? localDate.hashCode() : 0)) * 31) + Boolean.hashCode(this.itineraryConflicted);
    }

    public void setItems(@NotNull List<ItineraryItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @NotNull
    public String toString() {
        return "RecommenderItinerary(items=" + this.items + ", itineraryDate=" + this.itineraryDate + ", id=" + this.id + ", parks=" + this.parks + ", conflicts=" + this.conflicts + ", multipleQueuesOpen=" + this.multipleQueuesOpen + ", hasAllMustDos=" + this.hasAllMustDos + ", failureToLoadItinerary=" + this.failureToLoadItinerary + ", genieDayDate=" + this.genieDayDate + ", itineraryConflicted=" + this.itineraryConflicted + ")";
    }
}
