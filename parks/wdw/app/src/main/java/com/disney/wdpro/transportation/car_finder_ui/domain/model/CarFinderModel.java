package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.ValidationUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u000206H\u0012J\b\u0010E\u001a\u00020FH\u0016J\u0010\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u000fH\u0016J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0015\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003Jy\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0001J\u0013\u0010R\u001a\u00020F2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020UHÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010=\u001a\u0004\u0018\u00010<2\b\u0010;\u001a\u0004\u0018\u00010<@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006W"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "", "title", "", "toggles", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "findParkingLocationCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "aboutCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "locationInfoCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "parkListCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "parkingList", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingItemModel;", "parkListByPark", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;Ljava/util/List;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getToggles", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "setToggles", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;)V", "getFindParkingLocationCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "setFindParkingLocationCopiesModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;)V", "getAboutCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "setAboutCopiesModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;)V", "getLocationInfoCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "setLocationInfoCopiesModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;)V", "getParkListCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "setParkListCopiesModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;)V", "getParkingList", "()Ljava/util/List;", "setParkingList", "(Ljava/util/List;)V", "getParkListByPark", "()Ljava/util/Map;", "setParkListByPark", "(Ljava/util/Map;)V", "status", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;", "getStatus", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;", "setStatus", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;)V", "value", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "guestParkingModel", "getGuestParkingModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "setGuestParkingModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)V", "checkIsValid", "", "checkStatus", "hasSavedParkingInfo", "", "getGridModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarFinderModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarFinderModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1#2:254\n1563#3:255\n1634#3,3:256\n*S KotlinDebug\n*F\n+ 1 CarFinderModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel\n*L\n44#1:255\n44#1:256,3\n*E\n"})
public /* data */ class CarFinderModel {

    @Nullable
    private AboutCopiesModel aboutCopiesModel;

    @Nullable
    private FindParkingLocationCopiesModel findParkingLocationCopiesModel;

    @Nullable
    private GuestParkingModel guestParkingModel;

    @Nullable
    private LocationInfoCopiesModel locationInfoCopiesModel;

    @NotNull
    private Map<String, ? extends ParkListCopiesModel> parkListByPark;

    @Nullable
    private ParkListCopiesModel parkListCopiesModel;

    @Nullable
    private List<? extends ParkingItemModel> parkingList;

    @NotNull
    private ParkingStatus status;

    @Nullable
    private String title;

    @Nullable
    private CarFinderToggles toggles;

    public CarFinderModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    private ParkingStatus checkStatus() {
        ParkingStatus parkingStatus;
        return (getGuestParkingModel() == null || (parkingStatus = ParkingStatus.SAVED) == null) ? ParkingStatus.NO_DATA_LOCATION : parkingStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CarFinderModel copy$default(CarFinderModel carFinderModel, String str, CarFinderToggles carFinderToggles, FindParkingLocationCopiesModel findParkingLocationCopiesModel, AboutCopiesModel aboutCopiesModel, LocationInfoCopiesModel locationInfoCopiesModel, ParkListCopiesModel parkListCopiesModel, List list, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = carFinderModel.getTitle();
        }
        if ((i & 2) != 0) {
            carFinderToggles = carFinderModel.getToggles();
        }
        if ((i & 4) != 0) {
            findParkingLocationCopiesModel = carFinderModel.getFindParkingLocationCopiesModel();
        }
        if ((i & 8) != 0) {
            aboutCopiesModel = carFinderModel.getAboutCopiesModel();
        }
        if ((i & 16) != 0) {
            locationInfoCopiesModel = carFinderModel.getLocationInfoCopiesModel();
        }
        if ((i & 32) != 0) {
            parkListCopiesModel = carFinderModel.getParkListCopiesModel();
        }
        if ((i & 64) != 0) {
            list = carFinderModel.getParkingList();
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            map = carFinderModel.getParkListByPark();
        }
        List list2 = list;
        Map map2 = map;
        LocationInfoCopiesModel locationInfoCopiesModel2 = locationInfoCopiesModel;
        ParkListCopiesModel parkListCopiesModel2 = parkListCopiesModel;
        return carFinderModel.copy(str, carFinderToggles, findParkingLocationCopiesModel, aboutCopiesModel, locationInfoCopiesModel2, parkListCopiesModel2, list2, map2);
    }

    public void checkIsValid() {
        ValidationUtilsKt.checkNotNull(getTitle());
        ValidationUtilsKt.checkNotNullValues(getToggles());
        ValidationUtilsKt.checkNotNullValues(getFindParkingLocationCopiesModel());
        ValidationUtilsKt.checkNotNullValues(getAboutCopiesModel());
        ValidationUtilsKt.checkNotNullValues(getLocationInfoCopiesModel());
        ValidationUtilsKt.checkNotNullValues(getParkListCopiesModel());
        ValidationUtilsKt.checkNotNullValues((List<? extends Object>) getParkingList());
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final CarFinderToggles component2() {
        return getToggles();
    }

    @Nullable
    public final FindParkingLocationCopiesModel component3() {
        return getFindParkingLocationCopiesModel();
    }

    @Nullable
    public final AboutCopiesModel component4() {
        return getAboutCopiesModel();
    }

    @Nullable
    public final LocationInfoCopiesModel component5() {
        return getLocationInfoCopiesModel();
    }

    @Nullable
    public final ParkListCopiesModel component6() {
        return getParkListCopiesModel();
    }

    @Nullable
    public final List<ParkingItemModel> component7() {
        return getParkingList();
    }

    @NotNull
    public final Map<String, ParkListCopiesModel> component8() {
        return getParkListByPark();
    }

    @NotNull
    public final CarFinderModel copy(@Nullable String title, @Nullable CarFinderToggles toggles, @Nullable FindParkingLocationCopiesModel findParkingLocationCopiesModel, @Nullable AboutCopiesModel aboutCopiesModel, @Nullable LocationInfoCopiesModel locationInfoCopiesModel, @Nullable ParkListCopiesModel parkListCopiesModel, @Nullable List<? extends ParkingItemModel> parkingList, @NotNull Map<String, ? extends ParkListCopiesModel> parkListByPark) {
        Intrinsics.checkNotNullParameter(parkListByPark, "parkListByPark");
        return new CarFinderModel(title, toggles, findParkingLocationCopiesModel, aboutCopiesModel, locationInfoCopiesModel, parkListCopiesModel, parkingList, parkListByPark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarFinderModel)) {
            return false;
        }
        CarFinderModel carFinderModel = (CarFinderModel) other;
        return Intrinsics.areEqual(getTitle(), carFinderModel.getTitle()) && Intrinsics.areEqual(getToggles(), carFinderModel.getToggles()) && Intrinsics.areEqual(getFindParkingLocationCopiesModel(), carFinderModel.getFindParkingLocationCopiesModel()) && Intrinsics.areEqual(getAboutCopiesModel(), carFinderModel.getAboutCopiesModel()) && Intrinsics.areEqual(getLocationInfoCopiesModel(), carFinderModel.getLocationInfoCopiesModel()) && Intrinsics.areEqual(getParkListCopiesModel(), carFinderModel.getParkListCopiesModel()) && Intrinsics.areEqual(getParkingList(), carFinderModel.getParkingList()) && Intrinsics.areEqual(getParkListByPark(), carFinderModel.getParkListByPark());
    }

    @Nullable
    public AboutCopiesModel getAboutCopiesModel() {
        return this.aboutCopiesModel;
    }

    @Nullable
    public FindParkingLocationCopiesModel getFindParkingLocationCopiesModel() {
        return this.findParkingLocationCopiesModel;
    }

    @Nullable
    public List<GridModel> getGridModel() {
        List<ParkingItemModel> parkingList = getParkingList();
        if (parkingList == null) {
            return null;
        }
        List<ParkingItemModel> list = parkingList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ParkingItemModel parkingItemModel : list) {
            arrayList.add(new GridModel(parkingItemModel.getId(), parkingItemModel.getTitle(), parkingItemModel.getImage(), parkingItemModel.getImageSelected(), GridType.PARK));
        }
        return arrayList;
    }

    @Nullable
    public GuestParkingModel getGuestParkingModel() {
        return this.guestParkingModel;
    }

    @Nullable
    public LocationInfoCopiesModel getLocationInfoCopiesModel() {
        return this.locationInfoCopiesModel;
    }

    @NotNull
    public Map<String, ParkListCopiesModel> getParkListByPark() {
        return this.parkListByPark;
    }

    @Nullable
    public ParkListCopiesModel getParkListCopiesModel() {
        return this.parkListCopiesModel;
    }

    @Nullable
    public List<ParkingItemModel> getParkingList() {
        return this.parkingList;
    }

    @NotNull
    public ParkingStatus getStatus() {
        return this.status;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public CarFinderToggles getToggles() {
        return this.toggles;
    }

    public boolean hasSavedParkingInfo() {
        return getStatus() == ParkingStatus.SAVED;
    }

    public int hashCode() {
        return ((((((((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getToggles() == null ? 0 : getToggles().hashCode())) * 31) + (getFindParkingLocationCopiesModel() == null ? 0 : getFindParkingLocationCopiesModel().hashCode())) * 31) + (getAboutCopiesModel() == null ? 0 : getAboutCopiesModel().hashCode())) * 31) + (getLocationInfoCopiesModel() == null ? 0 : getLocationInfoCopiesModel().hashCode())) * 31) + (getParkListCopiesModel() == null ? 0 : getParkListCopiesModel().hashCode())) * 31) + (getParkingList() != null ? getParkingList().hashCode() : 0)) * 31) + getParkListByPark().hashCode();
    }

    public void setAboutCopiesModel(@Nullable AboutCopiesModel aboutCopiesModel) {
        this.aboutCopiesModel = aboutCopiesModel;
    }

    public void setFindParkingLocationCopiesModel(@Nullable FindParkingLocationCopiesModel findParkingLocationCopiesModel) {
        this.findParkingLocationCopiesModel = findParkingLocationCopiesModel;
    }

    public void setGuestParkingModel(@Nullable GuestParkingModel guestParkingModel) {
        if (ValidationUtilsKt.isNullOrEmpty(guestParkingModel)) {
            guestParkingModel = null;
        }
        this.guestParkingModel = guestParkingModel;
        setStatus(checkStatus());
    }

    public void setLocationInfoCopiesModel(@Nullable LocationInfoCopiesModel locationInfoCopiesModel) {
        this.locationInfoCopiesModel = locationInfoCopiesModel;
    }

    public void setParkListByPark(@NotNull Map<String, ? extends ParkListCopiesModel> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.parkListByPark = map;
    }

    public void setParkListCopiesModel(@Nullable ParkListCopiesModel parkListCopiesModel) {
        this.parkListCopiesModel = parkListCopiesModel;
    }

    public void setParkingList(@Nullable List<? extends ParkingItemModel> list) {
        this.parkingList = list;
    }

    public void setStatus(@NotNull ParkingStatus parkingStatus) {
        Intrinsics.checkNotNullParameter(parkingStatus, "<set-?>");
        this.status = parkingStatus;
    }

    public void setTitle(@Nullable String str) {
        this.title = str;
    }

    public void setToggles(@Nullable CarFinderToggles carFinderToggles) {
        this.toggles = carFinderToggles;
    }

    @NotNull
    public String toString() {
        return "CarFinderModel(title=" + getTitle() + ", toggles=" + getToggles() + ", findParkingLocationCopiesModel=" + getFindParkingLocationCopiesModel() + ", aboutCopiesModel=" + getAboutCopiesModel() + ", locationInfoCopiesModel=" + getLocationInfoCopiesModel() + ", parkListCopiesModel=" + getParkListCopiesModel() + ", parkingList=" + getParkingList() + ", parkListByPark=" + getParkListByPark() + ")";
    }

    public CarFinderModel(@Nullable String str, @Nullable CarFinderToggles carFinderToggles, @Nullable FindParkingLocationCopiesModel findParkingLocationCopiesModel, @Nullable AboutCopiesModel aboutCopiesModel, @Nullable LocationInfoCopiesModel locationInfoCopiesModel, @Nullable ParkListCopiesModel parkListCopiesModel, @Nullable List<? extends ParkingItemModel> list, @NotNull Map<String, ? extends ParkListCopiesModel> map) {
        Intrinsics.checkNotNullParameter(map, "parkListByPark");
        this.title = str;
        this.toggles = carFinderToggles;
        this.findParkingLocationCopiesModel = findParkingLocationCopiesModel;
        this.aboutCopiesModel = aboutCopiesModel;
        this.locationInfoCopiesModel = locationInfoCopiesModel;
        this.parkListCopiesModel = parkListCopiesModel;
        this.parkingList = list;
        this.parkListByPark = map;
        this.status = checkStatus();
    }

    public /* synthetic */ CarFinderModel(String str, CarFinderToggles carFinderToggles, FindParkingLocationCopiesModel findParkingLocationCopiesModel, AboutCopiesModel aboutCopiesModel, LocationInfoCopiesModel locationInfoCopiesModel, ParkListCopiesModel parkListCopiesModel, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : carFinderToggles, (i & 4) != 0 ? null : findParkingLocationCopiesModel, (i & 8) != 0 ? null : aboutCopiesModel, (i & 16) != 0 ? null : locationInfoCopiesModel, (i & 32) != 0 ? null : parkListCopiesModel, (i & 64) != 0 ? null : list, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? MapsKt.emptyMap() : map);
    }
}
