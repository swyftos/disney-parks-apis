package com.disney.wdpro.transportation.car_finder_ui.domain.mapper;

import com.disney.wdpro.transportation.car_finder_ui.data.model.Garage;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Image;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Level;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Lot;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Section;
import com.disney.wdpro.transportation.car_finder_ui.data.model.Text;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.base.BaseMapper;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GarageModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.Gradient;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LevelModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SectionModel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J@\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tH\u0013J\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0017J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0017J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\fH\u0017J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0012J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0012J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0002H\u0012J2\u0010%\u001a\u001c\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\t\u0018\u00010&j\u0004\u0018\u0001`'2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\tH\u0017¨\u0006)"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkModelMapper;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/base/BaseMapper;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "<init>", "()V", "map", "data", "mapGarages", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "garages", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Garage;", "lots", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Lot;", "levels", "mapLot", "lot", "type", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel$Type;", "mapSection", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "section", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Section;", "mapGarage", "garage", "mapLevel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;", "level", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Level;", "getGradientColor", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "gradient", "", "getType", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel$Type;", "parkDataModel", "sectionsToHashMap", "Ljava/util/HashMap;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DlrSectionMap;", "sections", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkModelMapper.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1563#2:156\n1634#2,3:157\n774#2:160\n865#2,2:161\n1563#2:163\n1634#2,3:164\n774#2:167\n865#2,2:168\n1563#2:170\n1634#2,3:171\n774#2:174\n865#2,2:175\n1563#2:177\n1634#2,3:178\n774#2:182\n865#2,2:183\n1563#2:185\n1634#2,3:186\n1056#2:189\n1563#2:190\n1634#2,3:191\n1563#2:194\n1634#2,3:195\n1563#2:198\n1634#2,3:199\n1563#2:202\n1634#2,3:203\n1803#2,2:206\n1869#2,2:208\n1805#2:210\n1#3:181\n*S KotlinDebug\n*F\n+ 1 ParkModelMapper.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkModelMapper\n*L\n34#1:156\n34#1:157,3\n51#1:160\n51#1:161,2\n51#1:163\n51#1:164,3\n56#1:167\n56#1:168,2\n56#1:170\n56#1:171,3\n62#1:174\n62#1:175,2\n62#1:177\n62#1:178,3\n63#1:182\n63#1:183,2\n63#1:185\n63#1:186,3\n64#1:189\n76#1:190\n76#1:191,3\n102#1:194\n102#1:195,3\n112#1:198\n112#1:199,3\n137#1:202\n137#1:203,3\n137#1:206,2\n138#1:208,2\n137#1:210\n*E\n"})
public class ParkModelMapper extends BaseMapper<ParkDataModel, ParkModel> {
    @Inject
    public ParkModelMapper() {
    }

    private Gradient getGradientColor(String gradient) {
        List listSplit$default = StringsKt.split$default(gradient, new String[]{","}, false, 0, 6, (Object) null);
        return new Gradient((String) CollectionsKt.first(listSplit$default), (String) listSplit$default.get(1));
    }

    private ParkModel.Type getType(ParkDataModel parkDataModel) {
        List<Lot> listLotsModel;
        List<Lot> listLevelsModel;
        List<Garage> listGaragesModel = parkDataModel.garagesModel();
        if ((listGaragesModel != null && !listGaragesModel.isEmpty()) || (((listLotsModel = parkDataModel.lotsModel()) != null && !listLotsModel.isEmpty()) || ((listLevelsModel = parkDataModel.levelsModel()) != null && !listLevelsModel.isEmpty()))) {
            return ParkModel.Type.THREE_TIER_PARK;
        }
        List<Section> sections = parkDataModel.getSections();
        return (sections == null || sections.isEmpty()) ? ParkModel.Type.THREE_TIER_PARK : ParkModel.Type.TWO_TIER_PARK;
    }

    private List<GarageModel> mapGarages(List<? extends Garage> garages, List<? extends Lot> lots, List<? extends Lot> levels) {
        List<? extends Lot> list;
        List<? extends Lot> list2;
        List<? extends Lot> list3;
        List<? extends Garage> list4 = garages;
        if ((list4 == null || list4.isEmpty()) && (((list = lots) == null || list.isEmpty()) && ((list2 = levels) == null || list2.isEmpty()))) {
            return null;
        }
        if ((list4 == null || list4.isEmpty()) && (list3 = lots) != null && !list3.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : lots) {
                if (((Lot) obj).getActive()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(mapLot$default(this, (Lot) it.next(), null, 2, null));
            }
            return arrayList2;
        }
        List<? extends Lot> list5 = levels;
        if (list5 != null && !list5.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : levels) {
                if (((Lot) obj2).getActive()) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(mapLot((Lot) it2.next(), GarageModel.Type.GARAGE));
            }
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        if (garages != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : garages) {
                if (((Garage) obj3).getActive()) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList7.add(mapGarage((Garage) it3.next()));
            }
            arrayList5.addAll(arrayList7);
        }
        if (lots != null) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : lots) {
                if (((Lot) obj4).getActive()) {
                    arrayList8.add(obj4);
                }
            }
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            Iterator it4 = arrayList8.iterator();
            while (it4.hasNext()) {
                arrayList9.add(mapLot$default(this, (Lot) it4.next(), null, 2, null));
            }
            arrayList5.addAll(arrayList9);
        }
        return CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.disney.wdpro.transportation.car_finder_ui.domain.mapper.ParkModelMapper$mapGarages$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((GarageModel) t).getTitle(), ((GarageModel) t2).getTitle());
            }
        });
    }

    private LevelModel mapLevel(Level level) {
        String id = level.getId();
        if (id == null) {
            id = "";
        }
        Text title = level.getTitle();
        ArrayList arrayList = null;
        String text = title != null ? title.getText() : null;
        String str = text != null ? text : "";
        List<Section> sections = level.getSections();
        if (sections != null) {
            List<Section> list = sections;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(mapSection((Section) it.next()));
            }
        }
        return new LevelModel(id, str, arrayList);
    }

    public static /* synthetic */ GarageModel mapLot$default(ParkModelMapper parkModelMapper, Lot lot, GarageModel.Type type, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mapLot");
        }
        if ((i & 2) != 0) {
            type = GarageModel.Type.LOT;
        }
        return parkModelMapper.mapLot(lot, type);
    }

    @NotNull
    public GarageModel mapGarage(@NotNull Garage garage) {
        Intrinsics.checkNotNullParameter(garage, "garage");
        String id = garage.getId();
        String str = id == null ? "" : id;
        Text title = garage.getTitle();
        ArrayList arrayList = null;
        String text = title != null ? title.getText() : null;
        String str2 = text == null ? "" : text;
        Image image = garage.getImage();
        String src = image != null ? image.getSrc() : null;
        String str3 = src == null ? "" : src;
        List<Level> levels = garage.getLevels();
        if (levels != null) {
            List<Level> list = levels;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(mapLevel((Level) it.next()));
            }
        }
        return new GarageModel(str, str2, str3, null, null, arrayList, GarageModel.Type.GARAGE, null);
    }

    @NotNull
    public GarageModel mapLot(@NotNull Lot lot, @NotNull GarageModel.Type type) {
        Intrinsics.checkNotNullParameter(lot, "lot");
        Intrinsics.checkNotNullParameter(type, "type");
        String id = lot.getId();
        String str = id == null ? "" : id;
        Text title = lot.getTitle();
        ArrayList arrayList = null;
        String text = title != null ? title.getText() : null;
        String str2 = text == null ? "" : text;
        Image image = lot.getImage();
        String src = image != null ? image.getSrc() : null;
        String str3 = src == null ? "" : src;
        Text description = lot.getDescription();
        String text2 = description != null ? description.getText() : null;
        List<Section> sections = lot.getSections();
        if (sections != null) {
            List<Section> list = sections;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(mapSection((Section) it.next()));
            }
        }
        return new GarageModel(str, str2, str3, text2, arrayList, null, type, sectionsToHashMap(lot.getSections()));
    }

    @NotNull
    public SectionModel mapSection(@NotNull Section section) {
        Intrinsics.checkNotNullParameter(section, "section");
        String id = section.getId();
        if (id == null) {
            id = "";
        }
        Text title = section.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null) {
            text = "";
        }
        List<String> rows = section.getRows();
        if (rows == null) {
            rows = CollectionsKt.emptyList();
        }
        List<String> list = rows;
        List<String> aisles = section.getAisles();
        if (aisles == null) {
            aisles = CollectionsKt.emptyList();
        }
        List<String> list2 = aisles;
        List<String> sections = section.getSections();
        if (sections == null) {
            sections = CollectionsKt.emptyList();
        }
        return new SectionModel(id, text, list, list2, sections);
    }

    @Nullable
    public HashMap<String, List<String>> sectionsToHashMap(@Nullable List<? extends Section> sections) {
        List<String> sections2;
        if (sections == null) {
            return null;
        }
        List<? extends Section> list = sections;
        ArrayList<SectionModel> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mapSection((Section) it.next()));
        }
        HashMap<String, List<String>> map = new HashMap<>();
        for (SectionModel sectionModel : arrayList) {
            for (String str : sectionModel.getAisles()) {
                if (map.containsKey(str)) {
                    List<String> list2 = map.get(str);
                    if (list2 == null || (sections2 = CollectionsKt.plus(list2, sectionModel.getSections())) == null) {
                        sections2 = sectionModel.getSections();
                    }
                    map.replace(str, CollectionsKt.toList(CollectionsKt.toSortedSet(sections2)));
                } else {
                    map.put(str, sectionModel.getSections());
                }
            }
        }
        return map;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.domain.mapper.base.BaseMapper
    @NotNull
    public ParkModel map(@NotNull ParkDataModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String id = data.getId();
        String str = id == null ? "" : id;
        Text title = data.getTitle();
        ArrayList arrayList = null;
        String text = title != null ? title.getText() : null;
        String str2 = text == null ? "" : text;
        String gradientColor = data.getGradientColor();
        if (gradientColor == null) {
            gradientColor = "";
        }
        Gradient gradientColor2 = getGradientColor(gradientColor);
        Image image = data.getImage();
        String src = image != null ? image.getSrc() : null;
        String str3 = src == null ? "" : src;
        Image lotImage = data.getLotImage();
        String src2 = lotImage != null ? lotImage.getSrc() : null;
        String str4 = src2 == null ? "" : src2;
        List<GarageModel> listMapGarages = mapGarages(data.garagesModel(), data.lotsModel(), data.levelsModel());
        List<Section> sections = data.getSections();
        if (sections != null) {
            List<Section> list = sections;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(mapSection((Section) it.next()));
            }
        }
        return new ParkModel(str, str2, gradientColor2, str3, str4, listMapGarages, arrayList, getType(data), sectionsToHashMap(data.getSections()));
    }
}
