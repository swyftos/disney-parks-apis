package com.disney.wdpro.locationservices.location_regions.log;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.commons.models.RegionMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J$\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H\u0002J\u0016\u0010\u0013\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H'J\u0016\u0010\u0015\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H'R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationRegionsEventHandler;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "desiredRegionIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locationServicesEventHandler", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", "<init>", "(Ljava/util/Set;Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;)V", "regionMapper", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper;", "logEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "event", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "notifyRegionTransitions", "enteredRegions", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "exitedRegions", "onRegionsEntered", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "onRegionsExited", "exitRegions", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyLocationLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyLocationLogger.kt\ncom/disney/wdpro/locationservices/location_regions/log/DisneyLocationRegionsEventHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n774#2:140\n865#2,2:141\n774#2:143\n865#2,2:144\n*S KotlinDebug\n*F\n+ 1 DisneyLocationLogger.kt\ncom/disney/wdpro/locationservices/location_regions/log/DisneyLocationRegionsEventHandler\n*L\n89#1:140\n89#1:141,2\n90#1:143\n90#1:144,2\n*E\n"})
public abstract class DisneyLocationRegionsEventHandler implements DisneyLocationEventHandler {

    @NotNull
    private final Set<String> desiredRegionIds;

    @NotNull
    private final LocationServicesEventHandler locationServicesEventHandler;

    @NotNull
    private final RegionMapper regionMapper;

    public DisneyLocationRegionsEventHandler(@NotNull Set<String> set, @NotNull LocationServicesEventHandler locationServicesEventHandler) {
        Intrinsics.checkNotNullParameter(set, "desiredRegionIds");
        Intrinsics.checkNotNullParameter(locationServicesEventHandler, "locationServicesEventHandler");
        this.desiredRegionIds = set;
        this.locationServicesEventHandler = locationServicesEventHandler;
        this.regionMapper = new RegionMapper();
    }

    private final void notifyRegionTransitions(Set<RegionDTO> enteredRegions, Set<RegionDTO> exitedRegions) {
        if (!enteredRegions.isEmpty()) {
            this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.ON_ENTER_REGION), TuplesKt.to(LSEventsConstantsKt.MESSAGE, LSEventsConstantsKt.LS_ENTERED_REGION + enteredRegions)}));
            onRegionsEntered(this.regionMapper.map2(enteredRegions));
        }
        if (exitedRegions.isEmpty()) {
            return;
        }
        this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.ON_EXIT_REGION), TuplesKt.to(LSEventsConstantsKt.MESSAGE, LSEventsConstantsKt.LS_EXIT_REGION + enteredRegions)}));
        onRegionsExited(this.regionMapper.map2(exitedRegions));
    }

    @Override // com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler
    public void logEvent(@NotNull DisneyLocationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof DisneyLocationEvent.OnUserRegionsChanged) {
            if (this.desiredRegionIds.isEmpty()) {
                DisneyLocationEvent.OnUserRegionsChanged onUserRegionsChanged = (DisneyLocationEvent.OnUserRegionsChanged) event;
                notifyRegionTransitions(CollectionsKt.toSet(onUserRegionsChanged.getRegionsEntered()), CollectionsKt.toSet(onUserRegionsChanged.getRegionsExited()));
                return;
            }
            DisneyLocationEvent.OnUserRegionsChanged onUserRegionsChanged2 = (DisneyLocationEvent.OnUserRegionsChanged) event;
            Set<RegionDTO> regionsEntered = onUserRegionsChanged2.getRegionsEntered();
            ArrayList arrayList = new ArrayList();
            for (Object obj : regionsEntered) {
                if (this.desiredRegionIds.contains(((RegionDTO) obj).getRegionId())) {
                    arrayList.add(obj);
                }
            }
            Set<RegionDTO> set = CollectionsKt.toSet(arrayList);
            Set<RegionDTO> regionsExited = onUserRegionsChanged2.getRegionsExited();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : regionsExited) {
                if (this.desiredRegionIds.contains(((RegionDTO) obj2).getRegionId())) {
                    arrayList2.add(obj2);
                }
            }
            notifyRegionTransitions(set, CollectionsKt.toSet(arrayList2));
        }
    }

    public abstract void onRegionsEntered(@NotNull Set<Region> enteredRegions);

    public abstract void onRegionsExited(@NotNull Set<Region> exitRegions);

    public /* synthetic */ DisneyLocationRegionsEventHandler(Set set, LocationServicesEventHandler locationServicesEventHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, locationServicesEventHandler);
    }
}
