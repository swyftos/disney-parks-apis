package com.disney.wdpro.sag.stores.location;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.p;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.stores.di.StoreListFragmentModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J>\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0002\u0010\u000fJ>\u0010\u0010\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreLocationMonitorProximityValidator;", "Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;", "proximityRange", "", "repository", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "<init>", "(FLcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;)V", "getNearbyAndNonNearbyStores", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/facility/model/Facility;", "userLocation", "Landroid/location/Location;", "finderItems", "(Landroid/location/Location;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNearbyAndAllStores", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreProximityValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreProximityValidator.kt\ncom/disney/wdpro/sag/stores/location/ScanAndGoStoreLocationMonitorProximityValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n3301#2,10:75\n1056#2:85\n774#2:86\n865#2,2:87\n*S KotlinDebug\n*F\n+ 1 StoreProximityValidator.kt\ncom/disney/wdpro/sag/stores/location/ScanAndGoStoreLocationMonitorProximityValidator\n*L\n39#1:75,10\n57#1:85\n63#1:86\n63#1:87,2\n*E\n"})
public final class ScanAndGoStoreLocationMonitorProximityValidator implements ScanAndGoStoreProximityValidator {
    public static final int $stable = 8;
    private final float proximityRange;

    @NotNull
    private final ScanAndGoRepository repository;

    @Inject
    public ScanAndGoStoreLocationMonitorProximityValidator(@Named(StoreListFragmentModule.STORE_PROXIMITY_RANGE) float f, @NotNull ScanAndGoRepository scanAndGoRepository) {
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "repository");
        this.proximityRange = f;
        this.repository = scanAndGoRepository;
    }

    @Override // com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator
    @Nullable
    public Object getNearbyAndAllStores(@Nullable final Location location, @NotNull List<? extends Facility> list, @NotNull Continuation<? super Pair<? extends List<? extends Facility>, ? extends List<? extends Facility>>> continuation) {
        ScanAndGoInfo.Config.LocationsNearMeConfig storesList;
        ScanAndGoInfo.Config scanAndGoConfiguration = this.repository.getScanAndGoConfiguration();
        ScanAndGoInfo.Config.StoreListConfig locationsNearMe = (scanAndGoConfiguration == null || (storesList = scanAndGoConfiguration.getStoresList()) == null) ? null : storesList.getLocationsNearMe();
        Integer maxDistance = locationsNearMe != null ? locationsNearMe.getMaxDistance() : null;
        Integer maxLocations = locationsNearMe != null ? locationsNearMe.getMaxLocations() : null;
        if (maxDistance == null || maxLocations == null) {
            return getNearbyAndNonNearbyStores(location, list, continuation);
        }
        List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.sag.stores.location.ScanAndGoStoreLocationMonitorProximityValidator$getNearbyAndAllStores$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Facility facility = (Facility) t;
                Integer numC = u.c(location, facility.getLatitude(), facility.getLongitude());
                Integer numValueOf = Integer.valueOf(numC != null ? numC.intValue() : Integer.MAX_VALUE);
                Facility facility2 = (Facility) t2;
                Integer numC2 = u.c(location, facility2.getLatitude(), facility2.getLongitude());
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(numC2 != null ? numC2.intValue() : Integer.MAX_VALUE));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (location != null ? p.b((Facility) obj, location, maxDistance.intValue()) : false) {
                arrayList.add(obj);
            }
        }
        return new Pair(CollectionsKt.take(arrayList, maxLocations.intValue()), listSortedWith);
    }

    @Override // com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator
    @Nullable
    public Object getNearbyAndNonNearbyStores(@Nullable Location location, @NotNull List<? extends Facility> list, @NotNull Continuation<? super Pair<? extends List<? extends Facility>, ? extends List<? extends Facility>>> continuation) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (location != null ? p.b((Facility) obj, location, (int) this.proximityRange) : false) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return new Pair(arrayList, arrayList2);
    }
}
