package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.AboutCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderToggles;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.FindParkingLocationCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationInfoCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkListCopiesModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÂ\u0003J!\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006-"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel;", "", "toggles", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Toggles;", "strings", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Strings;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Toggles;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Strings;)V", "title", "", "getTitle", "()Ljava/lang/String;", "findParkingLocationCopies", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "getFindParkingLocationCopies", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "aboutCopies", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "getAboutCopies", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "locationInfoCopies", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "getLocationInfoCopies", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "parkListCopies", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "getParkListCopies", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "parkListCopiesByPark", "", "getParkListCopiesByPark", "()Ljava/util/Map;", "configuration", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "getConfiguration", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nDataModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel\n+ 2 TransformationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/TransformationUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,48:1\n51#2,3:49\n54#2:56\n56#2,2:58\n51#2,3:60\n54#2:67\n56#2,2:69\n51#2,3:71\n54#2:78\n56#2,2:80\n51#2,3:82\n54#2:89\n56#2,2:91\n51#2,3:97\n54#2:104\n56#2,2:106\n1285#3,2:52\n1299#3,2:54\n1302#3:57\n1285#3,2:63\n1299#3,2:65\n1302#3:68\n1285#3,2:74\n1299#3,2:76\n1302#3:79\n1285#3,2:85\n1299#3,2:87\n1302#3:90\n1252#3,2:95\n1285#3,2:100\n1299#3,2:102\n1302#3:105\n1255#3:108\n463#4:93\n413#4:94\n*S KotlinDebug\n*F\n+ 1 DataModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel\n*L\n20#1:49,3\n20#1:56\n20#1:58,2\n21#1:60,3\n21#1:67\n21#1:69,2\n22#1:71,3\n22#1:78\n22#1:80,2\n23#1:82,3\n23#1:89\n23#1:91,2\n26#1:97,3\n26#1:104\n26#1:106,2\n20#1:52,2\n20#1:54,2\n20#1:57\n21#1:63,2\n21#1:65,2\n21#1:68\n22#1:74,2\n22#1:76,2\n22#1:79\n23#1:85,2\n23#1:87,2\n23#1:90\n25#1:95,2\n26#1:100,2\n26#1:102,2\n26#1:105\n25#1:108\n25#1:93\n25#1:94\n*E\n"})
public /* data */ class ConfigurationModel {

    @Nullable
    private final Strings strings;

    @Nullable
    private final Toggles toggles;

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigurationModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Toggles getToggles() {
        return this.toggles;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Strings getStrings() {
        return this.strings;
    }

    public static /* synthetic */ ConfigurationModel copy$default(ConfigurationModel configurationModel, Toggles toggles, Strings strings, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            toggles = configurationModel.toggles;
        }
        if ((i & 2) != 0) {
            strings = configurationModel.strings;
        }
        return configurationModel.copy(toggles, strings);
    }

    @NotNull
    public final ConfigurationModel copy(@Nullable Toggles toggles, @Nullable Strings strings) {
        return new ConfigurationModel(toggles, strings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigurationModel)) {
            return false;
        }
        ConfigurationModel configurationModel = (ConfigurationModel) other;
        return Intrinsics.areEqual(this.toggles, configurationModel.toggles) && Intrinsics.areEqual(this.strings, configurationModel.strings);
    }

    @Nullable
    public AboutCopiesModel getAboutCopies() {
        ScreenContentNew carFinder;
        Map<String, String> about;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null || (about = carFinder.getAbout()) == null) {
            return null;
        }
        KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(AboutCopiesModel.class).getConstructors());
        List parameters = kFunction.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
        for (Object obj : parameters) {
            KParameter kParameter = (KParameter) obj;
            linkedHashMap.put(obj, (String) TuplesKt.to(kParameter, about.get(kParameter.getName())).getSecond());
        }
        return (AboutCopiesModel) kFunction.callBy(linkedHashMap);
    }

    @Nullable
    public CarFinderToggles getConfiguration() {
        Toggles toggles = this.toggles;
        if (toggles != null) {
            return toggles.getCarFinder();
        }
        return null;
    }

    @Nullable
    public FindParkingLocationCopiesModel getFindParkingLocationCopies() {
        ScreenContentNew carFinder;
        Map<String, String> findParkingLocation;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null || (findParkingLocation = carFinder.getFindParkingLocation()) == null) {
            return null;
        }
        KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(FindParkingLocationCopiesModel.class).getConstructors());
        List parameters = kFunction.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
        for (Object obj : parameters) {
            KParameter kParameter = (KParameter) obj;
            linkedHashMap.put(obj, (String) TuplesKt.to(kParameter, findParkingLocation.get(kParameter.getName())).getSecond());
        }
        return (FindParkingLocationCopiesModel) kFunction.callBy(linkedHashMap);
    }

    @Nullable
    public LocationInfoCopiesModel getLocationInfoCopies() {
        ScreenContentNew carFinder;
        Map<String, String> locationInfo;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null || (locationInfo = carFinder.getLocationInfo()) == null) {
            return null;
        }
        KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(LocationInfoCopiesModel.class).getConstructors());
        List parameters = kFunction.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
        for (Object obj : parameters) {
            KParameter kParameter = (KParameter) obj;
            linkedHashMap.put(obj, (String) TuplesKt.to(kParameter, locationInfo.get(kParameter.getName())).getSecond());
        }
        return (LocationInfoCopiesModel) kFunction.callBy(linkedHashMap);
    }

    @Nullable
    public ParkListCopiesModel getParkListCopies() {
        ScreenContentNew carFinder;
        Map<String, String> parkList;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null || (parkList = carFinder.getParkList()) == null) {
            return null;
        }
        KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(ParkListCopiesModel.class).getConstructors());
        List parameters = kFunction.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
        for (Object obj : parameters) {
            KParameter kParameter = (KParameter) obj;
            linkedHashMap.put(obj, (String) TuplesKt.to(kParameter, parkList.get(kParameter.getName())).getSecond());
        }
        return (ParkListCopiesModel) kFunction.callBy(linkedHashMap);
    }

    @NotNull
    public Map<String, ParkListCopiesModel> getParkListCopiesByPark() {
        ScreenContentNew carFinder;
        Map<String, Map<String, String>> parkListByPark;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null || (parkListByPark = carFinder.getParkListByPark()) == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(parkListByPark.size()));
        Iterator<T> it = parkListByPark.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Map map = (Map) entry.getValue();
            KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(ParkListCopiesModel.class).getConstructors());
            List parameters = kFunction.getParameters();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
            for (Object obj : parameters) {
                KParameter kParameter = (KParameter) obj;
                linkedHashMap2.put(obj, (String) TuplesKt.to(kParameter, map.get(kParameter.getName())).getSecond());
            }
            linkedHashMap.put(key, (ParkListCopiesModel) kFunction.callBy(linkedHashMap2));
        }
        return linkedHashMap;
    }

    @Nullable
    public String getTitle() {
        ScreenContentNew carFinder;
        Strings strings = this.strings;
        if (strings == null || (carFinder = strings.getCarFinder()) == null) {
            return null;
        }
        return carFinder.getTitle();
    }

    public int hashCode() {
        Toggles toggles = this.toggles;
        int iHashCode = (toggles == null ? 0 : toggles.hashCode()) * 31;
        Strings strings = this.strings;
        return iHashCode + (strings != null ? strings.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigurationModel(toggles=" + this.toggles + ", strings=" + this.strings + ")";
    }

    public ConfigurationModel(@Nullable Toggles toggles, @Nullable Strings strings) {
        this.toggles = toggles;
        this.strings = strings;
    }

    public /* synthetic */ ConfigurationModel(Toggles toggles, Strings strings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : toggles, (i & 2) != 0 ? null : strings);
    }
}
