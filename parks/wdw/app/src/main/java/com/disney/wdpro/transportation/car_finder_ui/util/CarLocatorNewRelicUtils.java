package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GarageModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LevelModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkingItemModel;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u0000 (2\u00020\u0001:\u0003()*B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000f2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ#\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u0019\u0010 J=\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b\u0019\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorType;", CarLocatorNewRelicUtils.ERROR_TYPE, "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorCode;", CarLocatorNewRelicUtils.ERROR_CODE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "logError", "(Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorType;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorCode;Ljava/lang/Exception;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationModel", "logAutoLocate", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;)V", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingItemModel;", "parkList", "logManualEnter", "(Ljava/util/List;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "park", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "garage", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)V", "", "", "list", "key", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;[Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "ErrorType", "ErrorCode", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarLocatorNewRelicUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarLocatorNewRelicUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public class CarLocatorNewRelicUtils {

    @NotNull
    public static final String CAR_LOCATOR_AUTO_LOCATION = "CarLocatorAutoLocate";

    @NotNull
    public static final String CAR_LOCATOR_ERROR = "CarLocatorError";

    @NotNull
    public static final String CAR_LOCATOR_MANUAL_ENTER = "CarLocatorManualEnter";

    @NotNull
    public static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    public static final String ERROR_CODE = "errorCode";

    @NotNull
    public static final String ERROR_MSG = "errorMessage";

    @NotNull
    public static final String ERROR_TYPE = "errorType";

    @NotNull
    public static final String LOCATION_GARAGES_KEY = "locationGarages";

    @NotNull
    public static final String LOCATION_ID_KEY = "locationIdentifiers";

    @NotNull
    public static final String LOCATION_LEVELS_KEY = "locationLevels";

    @NotNull
    public static final String LOCATION_LOTS_KEY = "locationLots";

    @NotNull
    public static final String LOCATION_PARK_KEY = "locationParkId";

    @NotNull
    public static final String LOCATION_ROWS_KEY = "locationRows";

    @NotNull
    public static final String NULL_STRING = "null";

    @NotNull
    public static final String SWID_KEY = "swid";

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final o crashHelper;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "COPIES", "TOGGLES", "PROPERTIES", "GET", "POST", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public enum ErrorCode {
        COPIES,
        TOGGLES,
        PROPERTIES,
        GET,
        POST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils$ErrorType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "LOCATION_EXCEPTION", "DATA_EXCEPTION", "SERVICE_EXCEPTION", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public enum ErrorType {
        LOCATION_EXCEPTION("LocationServiceSDK"),
        DATA_EXCEPTION("DScribeData"),
        SERVICE_EXCEPTION("GuestParkingService");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String type;

        ErrorType(String str) {
            this.type = str;
        }

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.type;
        }
    }

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GarageModel.Type.values().length];
            try {
                iArr[GarageModel.Type.LOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarageModel.Type.GARAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public CarLocatorNewRelicUtils(@NotNull o oVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        this.crashHelper = oVar;
        this.authManager = authenticationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logManualEnter$lambda$0$0(ParkingItemModel parkingItemModel) {
        Intrinsics.checkNotNullParameter(parkingItemModel, "it");
        String id = parkingItemModel.getId();
        return id != null ? id : NULL_STRING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logManualEnter$lambda$1$0$0(GarageModel garageModel) {
        Intrinsics.checkNotNullParameter(garageModel, "it");
        return garageModel.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logManualEnter$lambda$1$1$0(GarageModel garageModel) {
        Intrinsics.checkNotNullParameter(garageModel, "it");
        return garageModel.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logManualEnter$lambda$2$0$0(LevelModel levelModel) {
        Intrinsics.checkNotNullParameter(levelModel, "it");
        return levelModel.getId();
    }

    public void logAutoLocate(@NotNull LocationModel locationModel) {
        Intrinsics.checkNotNullParameter(locationModel, "locationModel");
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        map.put(LOCATION_ID_KEY, locationModel.toString());
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_AUTO_LOCATION, map);
    }

    public void logError(@NotNull ErrorType errorType, @Nullable ErrorCode errorCode, @NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(errorType, ERROR_TYPE);
        Intrinsics.checkNotNullParameter(exception, "exception");
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        map.put(ERROR_TYPE, errorType.toString());
        if (errorCode != null) {
            map.put(ERROR_CODE, errorCode.toString());
        }
        map.put(ERROR_MSG, exception.getMessage());
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_ERROR, map);
    }

    public void logManualEnter(@Nullable List<? extends ParkingItemModel> parkList) {
        String strJoinToString$default;
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        if (parkList == null || (strJoinToString$default = CollectionsKt.joinToString$default(parkList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.d
            public final Object invoke(Object obj) {
                return CarLocatorNewRelicUtils.logManualEnter$lambda$0$0((ParkingItemModel) obj);
            }
        }, 31, (Object) null)) == null) {
            strJoinToString$default = NULL_STRING;
        }
        map.put(LOCATION_PARK_KEY, strJoinToString$default);
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_MANUAL_ENTER, map);
    }

    public void logManualEnter(@Nullable ParkModel park) {
        String id;
        List<GarageModel> garages;
        List<GarageModel> garages2;
        GarageModel garageModel;
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        if (park == null || (id = park.getId()) == null) {
            id = NULL_STRING;
        }
        map.put(LOCATION_PARK_KEY, id);
        GarageModel.Type type = (park == null || (garages2 = park.getGarages()) == null || (garageModel = (GarageModel) CollectionsKt.first(garages2)) == null) ? null : garageModel.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            List<GarageModel> garages3 = park.getGarages();
            if (garages3 != null) {
                map.put(LOCATION_LOTS_KEY, CollectionsKt.joinToString$default(garages3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.b
                    public final Object invoke(Object obj) {
                        return CarLocatorNewRelicUtils.logManualEnter$lambda$1$0$0((GarageModel) obj);
                    }
                }, 31, (Object) null));
            }
        } else if (i == 2 && (garages = park.getGarages()) != null) {
            map.put(LOCATION_GARAGES_KEY, CollectionsKt.joinToString$default(garages, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.c
                public final Object invoke(Object obj) {
                    return CarLocatorNewRelicUtils.logManualEnter$lambda$1$1$0((GarageModel) obj);
                }
            }, 31, (Object) null));
        }
        if (park != null && park.getRowsPicker() != null) {
            map.put(LOCATION_ROWS_KEY, ArraysKt.joinToString$default(park.getRowsPicker(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_MANUAL_ENTER, map);
    }

    public void logManualEnter(@Nullable ParkModel park, @Nullable GarageModel garage) {
        String id;
        String[] rowsPicker;
        List<LevelModel> levels;
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        if (park == null || (id = park.getId()) == null) {
            id = NULL_STRING;
        }
        map.put(LOCATION_PARK_KEY, id);
        GarageModel.Type type = garage != null ? garage.getType() : null;
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            map.put(LOCATION_LOTS_KEY, garage.getId());
        } else if (i == 2) {
            map.put(LOCATION_GARAGES_KEY, garage.getId());
        }
        if (garage != null && (levels = garage.getLevels()) != null) {
            map.put(LOCATION_LEVELS_KEY, CollectionsKt.joinToString$default(levels, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.a
                public final Object invoke(Object obj) {
                    return CarLocatorNewRelicUtils.logManualEnter$lambda$2$0$0((LevelModel) obj);
                }
            }, 31, (Object) null));
        }
        if (garage != null && (rowsPicker = garage.getRowsPicker()) != null) {
            map.put(LOCATION_ROWS_KEY, ArraysKt.joinToString$default(rowsPicker, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_MANUAL_ENTER, map);
    }

    public void logManualEnter(@Nullable ParkModel park, @Nullable GarageModel garage, @Nullable String[] list, @Nullable String key) {
        String id;
        String id2;
        HashMap map = new HashMap();
        map.put("swid", this.authManager.getUserSwid());
        if (park == null || (id = park.getId()) == null) {
            id = NULL_STRING;
        }
        map.put(LOCATION_PARK_KEY, id);
        if (garage == null || (id2 = garage.getId()) == null) {
            id2 = NULL_STRING;
        }
        map.put(LOCATION_GARAGES_KEY, id2);
        if (key == null) {
            key = NULL_STRING;
        }
        map.put(LOCATION_LEVELS_KEY, key);
        if (list != null) {
            map.put(LOCATION_ROWS_KEY, ArraysKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, CAR_LOCATOR_MANUAL_ENTER, map);
    }
}
