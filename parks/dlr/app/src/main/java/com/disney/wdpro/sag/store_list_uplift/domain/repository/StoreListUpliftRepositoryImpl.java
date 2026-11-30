package com.disney.wdpro.sag.store_list_uplift.domain.repository;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.Coordinates;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.FacilityStore;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.OperatingHours;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.OperatingSchedule;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.ParentFacility;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.OperatingHourEntry;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.ParkLocation;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepositoryImpl;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "apiClient", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "scanAndGoRepository", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;)V", "getParkLocations", "Lkotlin/Result;", "", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/ParkLocation;", "getParkLocations-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLearnMoreDeeplink", "", "toMMCStore", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/FacilityStore;", "parkName", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListUpliftRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListUpliftRepositoryImpl.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1563#2:60\n1634#2,2:61\n1563#2:63\n1634#2,3:64\n1636#2:67\n1374#2:68\n1460#2,2:69\n1563#2:71\n1634#2,3:72\n1462#2,3:75\n*S KotlinDebug\n*F\n+ 1 StoreListUpliftRepositoryImpl.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepositoryImpl\n*L\n21#1:60\n21#1:61,2\n25#1:63\n25#1:64,3\n21#1:67\n52#1:68\n52#1:69,2\n53#1:71\n53#1:72,3\n52#1:75,3\n*E\n"})
public final class StoreListUpliftRepositoryImpl implements StoreListUpliftRepository {
    public static final int $stable = 0;

    @NotNull
    private final StoreListUpliftApiClient apiClient;

    @NotNull
    private final ScanAndGoRepository scanAndGoRepository;

    @Inject
    public StoreListUpliftRepositoryImpl(@NotNull StoreListUpliftApiClient storeListUpliftApiClient, @NotNull ScanAndGoRepository scanAndGoRepository) {
        Intrinsics.checkNotNullParameter(storeListUpliftApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "scanAndGoRepository");
        this.apiClient = storeListUpliftApiClient;
        this.scanAndGoRepository = scanAndGoRepository;
    }

    private final MMCStore toMMCStore(FacilityStore facilityStore, String str) {
        Coordinates locationCoordinates = facilityStore.getLocationCoordinates();
        String facilityId = facilityStore.getFacilityId();
        String facilityName = facilityStore.getFacilityName();
        String imageUrl = facilityStore.getImageUrl();
        Double dValueOf = locationCoordinates != null ? Double.valueOf(locationCoordinates.getLatitude()) : null;
        Double dValueOf2 = locationCoordinates != null ? Double.valueOf(locationCoordinates.getLongitude()) : null;
        List<OperatingSchedule> operatingSchedules = facilityStore.getOperatingSchedules();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operatingSchedules.iterator();
        while (it.hasNext()) {
            List<OperatingHours> operatingHours = ((OperatingSchedule) it.next()).getOperatingHours();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(operatingHours, 10));
            for (OperatingHours operatingHours2 : operatingHours) {
                arrayList2.add(new OperatingHourEntry(operatingHours2.getType(), operatingHours2.getStartTime(), operatingHours2.getEndTime()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return new MMCStore(facilityId, facilityName, str, imageUrl, dValueOf, dValueOf2, arrayList);
    }

    @Override // com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository
    @Nullable
    public String getLearnMoreDeeplink() {
        ScanAndGoInfo.Config.StoreListUplift storeListUplift;
        ScanAndGoInfo.Config scanAndGoConfiguration = this.scanAndGoRepository.getScanAndGoConfiguration();
        if (scanAndGoConfiguration == null || (storeListUplift = scanAndGoConfiguration.getStoreListUplift()) == null) {
            return null;
        }
        return storeListUplift.getLearnMoreDeeplink();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository
    @Nullable
    /* JADX INFO: renamed from: getParkLocations-IoAF18A */
    public Object mo301getParkLocationsIoAF18A(@NotNull Continuation<? super Result<? extends List<ParkLocation>>> continuation) {
        StoreListUpliftRepositoryImpl$getParkLocations$1 storeListUpliftRepositoryImpl$getParkLocations$1;
        if (continuation instanceof StoreListUpliftRepositoryImpl$getParkLocations$1) {
            storeListUpliftRepositoryImpl$getParkLocations$1 = (StoreListUpliftRepositoryImpl$getParkLocations$1) continuation;
            int i = storeListUpliftRepositoryImpl$getParkLocations$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                storeListUpliftRepositoryImpl$getParkLocations$1.label = i - Integer.MIN_VALUE;
            } else {
                storeListUpliftRepositoryImpl$getParkLocations$1 = new StoreListUpliftRepositoryImpl$getParkLocations$1(this, continuation);
            }
        } else {
            storeListUpliftRepositoryImpl$getParkLocations$1 = new StoreListUpliftRepositoryImpl$getParkLocations$1(this, continuation);
        }
        Object facilities = storeListUpliftRepositoryImpl$getParkLocations$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = storeListUpliftRepositoryImpl$getParkLocations$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(facilities);
                StoreListUpliftApiClient storeListUpliftApiClient = this.apiClient;
                storeListUpliftRepositoryImpl$getParkLocations$1.label = 1;
                facilities = storeListUpliftApiClient.getFacilities(storeListUpliftRepositoryImpl$getParkLocations$1);
                if (facilities == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(facilities);
            }
            Iterable<ParentFacility> iterable = (Iterable) facilities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (ParentFacility parentFacility : iterable) {
                String id = parentFacility.getId();
                String name = parentFacility.getName();
                List<FacilityStore> stores = parentFacility.getStores();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(stores, 10));
                Iterator<T> it = stores.iterator();
                while (it.hasNext()) {
                    arrayList2.add(toMMCStore((FacilityStore) it.next(), parentFacility.getName()));
                }
                arrayList.add(new ParkLocation(id, name, arrayList2));
            }
            return Result.constructor-impl(arrayList);
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }
}
