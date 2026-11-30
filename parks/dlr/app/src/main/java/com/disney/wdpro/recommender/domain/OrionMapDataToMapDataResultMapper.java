package com.disney.wdpro.recommender.domain;

import co.a;
import co.f;
import co.h;
import co.i;
import co.j;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapHeader;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapPinModel;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;", "", "Lcom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper;", "mapPinsMapper", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "<init>", "(Lcom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "", "scale", "shrinkBounds", "(Lcom/disney/wdpro/commons/utils/q;D)Lcom/disney/wdpro/commons/utils/q;", "", "parkId", "ensureThemeParkEntityType", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;", "response", "Lco/i;", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;)Lco/i;", "Lcom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionMapDataToMapDataResultMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMapDataToMapDataResultMapper.kt\ncom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1563#3:63\n1634#3,3:64\n*S KotlinDebug\n*F\n+ 1 OrionMapDataToMapDataResultMapper.kt\ncom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper\n*L\n35#1:63\n35#1:64,3\n*E\n"})
public final class OrionMapDataToMapDataResultMapper {
    private static final double BOUNDS_SHRINK_FACTOR = 0.3d;

    @NotNull
    private final FacilityManager facilityManager;

    @NotNull
    private final OrionMapPinsToMapPinsModelMapper mapPinsMapper;
    public static final int $stable = 8;

    @Inject
    public OrionMapDataToMapDataResultMapper(@NotNull OrionMapPinsToMapPinsModelMapper orionMapPinsToMapPinsModelMapper, @NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(orionMapPinsToMapPinsModelMapper, "mapPinsMapper");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        this.mapPinsMapper = orionMapPinsToMapPinsModelMapper;
        this.facilityManager = facilityManager;
    }

    private final String ensureThemeParkEntityType(String parkId) {
        if (StringsKt.contains$default(parkId, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX, false, 2, (Object) null)) {
            return parkId;
        }
        return parkId + RecommenderConstants.THEME_PARK_FACILITY_SUFFIX;
    }

    private final q shrinkBounds(q bounds, double scale) {
        double d = 2;
        double latitude = (bounds.d().getLatitude() + bounds.c().getLatitude()) / d;
        double longitude = (bounds.d().getLongitude() + bounds.c().getLongitude()) / d;
        double latitude2 = ((bounds.c().getLatitude() - bounds.d().getLatitude()) / d) * scale;
        double longitude2 = ((bounds.c().getLongitude() - bounds.d().getLongitude()) / d) * scale;
        return new q(new p(latitude - latitude2, longitude - longitude2), new p(latitude + latitude2, longitude + longitude2));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    @NotNull
    public final i invoke(@NotNull OrionMapData response) {
        q qVarShrinkBounds;
        String strEnsureThemeParkEntityType;
        FacilityLocation bounds;
        Intrinsics.checkNotNullParameter(response, "response");
        String parkId = response.getParkId();
        ArrayList arrayList = null;
        if (parkId == null) {
            qVarShrinkBounds = null;
        } else {
            if (StringsKt.isBlank(parkId)) {
                parkId = null;
            }
            if (parkId == null || (strEnsureThemeParkEntityType = ensureThemeParkEntityType(parkId)) == null) {
                qVarShrinkBounds = null;
            } else {
                Facility facility = this.facilityManager.getFacility(strEnsureThemeParkEntityType);
                q locationBounds = (facility == null || (bounds = facility.getBounds()) == null) ? null : bounds.getLocationBounds();
                if (locationBounds != null) {
                    qVarShrinkBounds = shrinkBounds(locationBounds, BOUNDS_SHRINK_FACTOR);
                } else {
                    qVarShrinkBounds = null;
                }
            }
        }
        OrionMapHeader mapHeader = response.getMapHeader();
        Text title = mapHeader != null ? mapHeader.getTitle() : null;
        OrionMapHeader mapHeader2 = response.getMapHeader();
        h hVar = new h(new f(title, mapHeader2 != null ? mapHeader2.getSubtitle() : null, (ImageDefinition) null, 4, (DefaultConstructorMarker) null), Boolean.valueOf(qVarShrinkBounds == null), false, (Map) null, qVarShrinkBounds, 8, (DefaultConstructorMarker) null);
        List mapData = response.getMapData();
        if (mapData != null) {
            List list = mapData;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.mapPinsMapper.map((OrionMapPinModel) it.next()));
            }
        }
        return new i(arrayList, (j) null, hVar, (a) null, 10, (DefaultConstructorMarker) null);
    }
}
