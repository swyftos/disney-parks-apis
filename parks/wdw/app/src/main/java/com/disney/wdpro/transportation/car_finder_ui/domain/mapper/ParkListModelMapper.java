package com.disney.wdpro.transportation.car_finder_ui.domain.mapper;

import com.disney.wdpro.transportation.car_finder_ui.data.model.Image;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Location;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkingLotProperties;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Text;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.base.BaseMapper;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkingItemModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0012¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkListModelMapper;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/base/BaseMapper;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkingLotProperties;", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingItemModel;", "<init>", "()V", "map", "data", "mapLocation", "location", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Location;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkListModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkListModelMapper.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkListModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n774#2:27\n865#2,2:28\n1563#2:30\n1634#2,3:31\n*S KotlinDebug\n*F\n+ 1 ParkListModelMapper.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkListModelMapper\n*L\n14#1:27\n14#1:28,2\n14#1:30\n14#1:31,3\n*E\n"})
public class ParkListModelMapper extends BaseMapper<ParkingLotProperties, List<? extends ParkingItemModel>> {
    @Inject
    public ParkListModelMapper() {
    }

    private ParkingItemModel mapLocation(Location location) {
        String id = location.getId();
        if (id == null) {
            id = "";
        }
        Text title = location.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null) {
            text = "";
        }
        Image image = location.getImage();
        String src = image != null ? image.getSrc() : null;
        if (src == null) {
            src = "";
        }
        Image imageSelected = location.getImageSelected();
        String src2 = imageSelected != null ? imageSelected.getSrc() : null;
        return new ParkingItemModel(id, text, src, src2 != null ? src2 : "");
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.domain.mapper.base.BaseMapper
    @Nullable
    public List<ParkingItemModel> map(@NotNull ParkingLotProperties data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<Location> locations = data.getLocations();
        if (locations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : locations) {
            Location location = (Location) obj;
            if (location.getActive() == null || Intrinsics.areEqual(location.getActive(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(mapLocation((Location) it.next()));
        }
        return arrayList2;
    }
}
