package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"filterCarFinderLocation", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "car-locator-ui_release"}, k = 2, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n774#2:99\n865#2,2:100\n1563#2:102\n1634#2,3:103\n*S KotlinDebug\n*F\n+ 1 LocationModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModelKt\n*L\n68#1:99\n68#1:100,2\n70#1:102\n70#1:103,3\n*E\n"})
public final class LocationModelKt {
    @NotNull
    public static final LocationModel filterCarFinderLocation(@NotNull Set<Region> set) {
        LocationModel garage;
        String str;
        Intrinsics.checkNotNullParameter(set, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Map thirdPartyIdentifiers = ((Region) next).getThirdPartyIdentifiers();
            if (thirdPartyIdentifiers != null ? thirdPartyIdentifiers.containsKey(LocationModel.CAR_FINDER_ID) : false) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Region region = (Region) it2.next();
            Map thirdPartyIdentifiers2 = region.getThirdPartyIdentifiers();
            String str2 = thirdPartyIdentifiers2 != null ? (String) thirdPartyIdentifiers2.get(LocationModel.CAR_FINDER_ID) : null;
            Map thirdPartyIdentifiers3 = region.getThirdPartyIdentifiers();
            List listSplit$default = (thirdPartyIdentifiers3 == null || (str = (String) thirdPartyIdentifiers3.get(LocationModel.CAR_FINDER_ID)) == null) ? null : StringsKt.split$default(str, new String[]{LocationModel.DELIMITER}, false, 0, 6, (Object) null);
            Integer numValueOf = listSplit$default != null ? Integer.valueOf(listSplit$default.size()) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                garage = new LocationModel.WaterPark(str2, (String) listSplit$default.get(0), (String) listSplit$default.get(1));
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                garage = new LocationModel.ThemePark(str2, (String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2));
            } else {
                garage = (numValueOf != null && numValueOf.intValue() == 4) ? new LocationModel.Garage(str2, (String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3)) : new LocationModel.Empty(str2);
            }
            arrayList2.add(garage);
        }
        LocationModel locationModel = (LocationModel) CollectionsKt.lastOrNull(arrayList2);
        return locationModel == null ? new LocationModel.Empty(null) : locationModel;
    }
}
