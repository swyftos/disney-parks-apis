package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.ParkLocation;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.FacilityStoresResult;
import com.disney.wdpro.sag.stores.di.StoreListFragmentModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013H\u0086B¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase;", "", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "scanAndGoRepository", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "storeListUpliftRepository", "", "proximityRange", "<init>", "(Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;Lcom/disney/wdpro/commons/monitor/l;Landroid/content/Context;Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;F)V", "", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/ParkLocation;", "parkLocations", "Landroid/location/Location;", "location", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;", "calculateClosestStore", "(Ljava/util/List;Landroid/location/Location;)Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "closestStore", "reorderParkLocations", "(Ljava/util/List;Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;)Ljava/util/List;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recalculate", "(Landroid/location/Location;)Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "Lcom/disney/wdpro/commons/monitor/l;", "Landroid/content/Context;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "F", "cachedParkLocations", "Ljava/util/List;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetFacilityStoresUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFacilityStoresUseCase.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n774#2:137\n865#2,2:138\n1374#2:140\n1460#2,2:141\n1563#2:143\n1634#2,3:144\n1462#2,3:147\n774#2:150\n865#2,2:151\n2423#2,14:153\n774#2:167\n865#2,2:168\n360#2,3:170\n1761#2,3:173\n363#2,4:176\n774#2:180\n865#2,2:181\n*S KotlinDebug\n*F\n+ 1 GetFacilityStoresUseCase.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase\n*L\n44#1:137\n44#1:138,2\n79#1:140\n79#1:141,2\n80#1:143\n80#1:144,3\n79#1:147,3\n84#1:150\n84#1:151,2\n89#1:153,14\n102#1:167\n102#1:168,2\n118#1:170,3\n119#1:173,3\n118#1:176,4\n124#1:180\n124#1:181,2\n*E\n"})
public final class GetFacilityStoresUseCase {

    @NotNull
    private static final String TAG = "GetFacilityStoresUseCase";

    @Nullable
    private volatile List<ParkLocation> cachedParkLocations;

    @NotNull
    private final Context context;

    @NotNull
    private final l locationMonitor;
    private final float proximityRange;

    @NotNull
    private final ScanAndGoRepository scanAndGoRepository;

    @NotNull
    private final StoreListUpliftRepository storeListUpliftRepository;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.domain.usecase.GetFacilityStoresUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.domain.usecase.GetFacilityStoresUseCase", f = "GetFacilityStoresUseCase.kt", i = {0}, l = {40}, m = "invoke", n = {"isLocationPermissionGranted"}, s = {"I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetFacilityStoresUseCase.this.invoke(this);
        }
    }

    @Inject
    public GetFacilityStoresUseCase(@NotNull ScanAndGoRepository scanAndGoRepository, @NotNull l lVar, @NotNull Context context, @NotNull StoreListUpliftRepository storeListUpliftRepository, @Named(StoreListFragmentModule.STORE_PROXIMITY_RANGE) float f) {
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "scanAndGoRepository");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeListUpliftRepository, "storeListUpliftRepository");
        this.scanAndGoRepository = scanAndGoRepository;
        this.locationMonitor = lVar;
        this.context = context;
        this.storeListUpliftRepository = storeListUpliftRepository;
        this.proximityRange = f;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    private final FacilityStoresResult calculateClosestStore(List<ParkLocation> parkLocations, Location location) {
        Object next;
        ScanAndGoInfo.Config.LocationsNearMeConfig storesList;
        ScanAndGoInfo.Config.StoreListConfig locationsNearMe;
        Integer maxDistance;
        ScanAndGoInfo.Config scanAndGoConfiguration = this.scanAndGoRepository.getScanAndGoConfiguration();
        int iIntValue = (scanAndGoConfiguration == null || (storesList = scanAndGoConfiguration.getStoresList()) == null || (locationsNearMe = storesList.getLocationsNearMe()) == null || (maxDistance = locationsNearMe.getMaxDistance()) == null) ? (int) this.proximityRange : maxDistance.intValue();
        ArrayList arrayList = new ArrayList();
        for (ParkLocation parkLocation : parkLocations) {
            List<MMCStore> stores = parkLocation.getStores();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(stores, 10));
            Iterator<T> it = stores.iterator();
            while (it.hasNext()) {
                arrayList2.add(MMCStore.copy$default((MMCStore) it.next(), null, null, parkLocation.getName(), null, null, null, null, 123, null));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            MMCStore mMCStore = (MMCStore) obj;
            Double latitude = mMCStore.getLatitude();
            boolean zF = false;
            if (latitude != null) {
                double dDoubleValue = latitude.doubleValue();
                Double longitude = mMCStore.getLongitude();
                if (longitude != null) {
                    zF = u.f(location, dDoubleValue, longitude.doubleValue(), Integer.valueOf(iIntValue));
                }
            }
            if (zF) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                MMCStore mMCStore2 = (MMCStore) next;
                Double latitude2 = mMCStore2.getLatitude();
                double dDoubleValue2 = latitude2 != null ? latitude2.doubleValue() : 0.0d;
                Double longitude2 = mMCStore2.getLongitude();
                Integer numC = u.c(location, dDoubleValue2, longitude2 != null ? longitude2.doubleValue() : 0.0d);
                int iIntValue2 = numC != null ? numC.intValue() : Integer.MAX_VALUE;
                do {
                    Object next2 = it2.next();
                    MMCStore mMCStore3 = (MMCStore) next2;
                    Double latitude3 = mMCStore3.getLatitude();
                    double dDoubleValue3 = latitude3 != null ? latitude3.doubleValue() : 0.0d;
                    Double longitude3 = mMCStore3.getLongitude();
                    Integer numC2 = u.c(location, dDoubleValue3, longitude3 != null ? longitude3.doubleValue() : 0.0d);
                    int iIntValue3 = numC2 != null ? numC2.intValue() : Integer.MAX_VALUE;
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        MMCStore mMCStore4 = (MMCStore) next;
        if (mMCStore4 == null) {
            return new FacilityStoresResult(null, parkLocations);
        }
        List<ParkLocation> listReorderParkLocations = reorderParkLocations(parkLocations, mMCStore4);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listReorderParkLocations) {
            if (!((ParkLocation) obj2).getStores().isEmpty()) {
                arrayList4.add(obj2);
            }
        }
        return new FacilityStoresResult(mMCStore4, arrayList4);
    }

    private final List<ParkLocation> reorderParkLocations(List<ParkLocation> parkLocations, MMCStore closestStore) {
        Iterator<ParkLocation> it = parkLocations.iterator();
        int i = 0;
        loop0: while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            List<MMCStore> stores = it.next().getStores();
            if (!(stores instanceof Collection) || !stores.isEmpty()) {
                Iterator<T> it2 = stores.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((MMCStore) it2.next()).getFacilityId(), closestStore.getFacilityId())) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (i == -1) {
            return parkLocations;
        }
        ParkLocation parkLocation = parkLocations.get(i);
        List<MMCStore> stores2 = parkLocation.getStores();
        ArrayList arrayList = new ArrayList();
        for (Object obj : stores2) {
            if (!Intrinsics.areEqual(((MMCStore) obj).getFacilityId(), closestStore.getFacilityId())) {
                arrayList.add(obj);
            }
        }
        ParkLocation parkLocationCopy$default = ParkLocation.copy$default(parkLocation, null, null, arrayList, 3, null);
        List<ParkLocation> mutableList = CollectionsKt.toMutableList(parkLocations);
        mutableList.remove(i);
        mutableList.add(0, parkLocationCopy$default);
        return mutableList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super FacilityStoresResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        int i;
        Object obj;
        Location locationC;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            int i4 = !ScanAndGoUtilsKt.isLocationPermissionTotallyDisabled(this.context) ? 1 : 0;
            StoreListUpliftRepository storeListUpliftRepository = this.storeListUpliftRepository;
            anonymousClass1.I$0 = i4;
            anonymousClass1.label = 1;
            Object objMo301getParkLocationsIoAF18A = storeListUpliftRepository.mo301getParkLocationsIoAF18A(anonymousClass1);
            if (objMo301getParkLocationsIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i4;
            obj = objMo301getParkLocationsIoAF18A;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            throw th;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            if (!((ParkLocation) obj3).getStores().isEmpty()) {
                arrayList.add(obj3);
            }
        }
        this.cachedParkLocations = arrayList;
        if (i != 0 && (locationC = this.locationMonitor.c(true)) != null) {
            return calculateClosestStore(arrayList, locationC);
        }
        return new FacilityStoresResult(null, arrayList);
    }

    @Nullable
    public final FacilityStoresResult recalculate(@NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        List<ParkLocation> list = this.cachedParkLocations;
        if (list == null) {
            return null;
        }
        return calculateClosestStore(list, location);
    }
}
