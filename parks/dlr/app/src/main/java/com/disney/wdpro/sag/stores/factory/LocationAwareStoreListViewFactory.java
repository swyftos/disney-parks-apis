package com.disney.wdpro.sag.stores.factory;

import android.location.Location;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.adapter.ScanAndGoStoreSectionDelegateAdapter;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.di.DefaultCoroutineDispatcher;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator;
import com.disney.wdpro.sag.util.FacilityUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J0\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010%\u001a\u0004\u0018\u00010$2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fH\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/sag/stores/factory/LocationAwareStoreListViewFactory;", "Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;", "Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;", "proximityValidator", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "scanAndGoFeatureToggles", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lkotlinx/coroutines/l0;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "itemsDelegates", "", "setIndexesInScanAndGoStoreItemDelegateAdapterModel", "(Ljava/util/List;)V", "", "titleGroup", "Lcom/disney/wdpro/facility/model/Facility;", "stores", "", "groupStoresWithTitle", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "storeList", "groupStoresByProperty", "(Ljava/util/List;)Ljava/util/List;", ScanAndGoApiPathConstants.PATH_FACILITY, "sectionTitle", "", "indexInSection", "total", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "mapFacilityToViewData", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;II)Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "Landroid/location/Location;", "userLocation", "facilityList", "createStoreViews", "(Landroid/location/Location;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lkotlinx/coroutines/l0;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListViewFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListViewFactory.kt\ncom/disney/wdpro/sag/stores/factory/LocationAwareStoreListViewFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n808#2,11:155\n1878#2,3:166\n1056#2:169\n1573#2:170\n1604#2,4:171\n1491#2:175\n1516#2,3:176\n1519#2,3:186\n1056#2:189\n1056#2:191\n1573#2:192\n1604#2,4:193\n382#3,7:179\n1#4:190\n*S KotlinDebug\n*F\n+ 1 StoreListViewFactory.kt\ncom/disney/wdpro/sag/stores/factory/LocationAwareStoreListViewFactory\n*L\n73#1:155,11\n73#1:166,3\n90#1:169\n91#1:170\n91#1:171,4\n105#1:175\n105#1:176,3\n105#1:186,3\n108#1:189\n124#1:191\n125#1:192\n125#1:193,4\n105#1:179,7\n*E\n"})
public final class LocationAwareStoreListViewFactory implements StoreListViewFactory {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final l0 dispatcher;

    @NotNull
    private final ScanAndGoStoreProximityValidator proximityValidator;

    @NotNull
    private final ScanAndGoFeatureToggles scanAndGoFeatureToggles;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory$createStoreViews$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/commons/adapter/g;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory$createStoreViews$2", f = "StoreListViewFactory.kt", i = {0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {45, 48}, m = "invokeSuspend", n = {"resultList", "storeListNearMeFeatureToggle", "resultList", "storeListNearMeFeatureToggle"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends g>>, Object> {
        final /* synthetic */ List<Facility> $facilityList;
        final /* synthetic */ Location $userLocation;
        Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ LocationAwareStoreListViewFactory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<? extends Facility> list, LocationAwareStoreListViewFactory locationAwareStoreListViewFactory, Location location, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$facilityList = list;
            this.this$0 = locationAwareStoreListViewFactory;
            this.$userLocation = location;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$facilityList, this.this$0, this.$userLocation, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x006a  */
        /* JADX WARN: Code duplicated, block: B:30:0x0095  */
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            boolean z;
            Pair pair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Facility> list = this.$facilityList;
                if (list == null || list.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                arrayList = new ArrayList();
                boolean zIsStoreListNearMeFeatureEnabled = this.this$0.scanAndGoFeatureToggles.isStoreListNearMeFeatureEnabled();
                if (zIsStoreListNearMeFeatureEnabled) {
                    ScanAndGoStoreProximityValidator scanAndGoStoreProximityValidator = this.this$0.proximityValidator;
                    Location location = this.$userLocation;
                    List<Facility> list2 = this.$facilityList;
                    this.L$0 = arrayList;
                    this.Z$0 = zIsStoreListNearMeFeatureEnabled;
                    this.label = 1;
                    Object nearbyAndAllStores = scanAndGoStoreProximityValidator.getNearbyAndAllStores(location, list2, this);
                    if (nearbyAndAllStores != coroutine_suspended) {
                        z = zIsStoreListNearMeFeatureEnabled;
                        obj = nearbyAndAllStores;
                        pair = (Pair) obj;
                        if (pair == null) {
                            pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                        }
                    }
                } else {
                    ScanAndGoStoreProximityValidator scanAndGoStoreProximityValidator2 = this.this$0.proximityValidator;
                    Location location2 = this.$userLocation;
                    List<Facility> list3 = this.$facilityList;
                    this.L$0 = arrayList;
                    this.Z$0 = zIsStoreListNearMeFeatureEnabled;
                    this.label = 2;
                    Object nearbyAndNonNearbyStores = scanAndGoStoreProximityValidator2.getNearbyAndNonNearbyStores(location2, list3, this);
                    if (nearbyAndNonNearbyStores != coroutine_suspended) {
                        z = zIsStoreListNearMeFeatureEnabled;
                        obj = nearbyAndNonNearbyStores;
                        pair = (Pair) obj;
                        if (pair == null) {
                            pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                z = this.Z$0;
                arrayList = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                pair = (Pair) obj;
                if (pair == null) {
                    pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$0;
                arrayList = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                pair = (Pair) obj;
                if (pair == null) {
                    pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                }
            }
            List list4 = (List) pair.component1();
            List list5 = (List) pair.component2();
            List list6 = list4;
            if (list6 != null && !list6.isEmpty()) {
                if (z) {
                    LocationAwareStoreListViewFactory locationAwareStoreListViewFactory = this.this$0;
                    arrayList.addAll(locationAwareStoreListViewFactory.groupStoresWithTitle(locationAwareStoreListViewFactory.copyProvider.getTitleSectionStoresNearMe(), list4));
                } else {
                    arrayList.addAll(this.this$0.groupStoresByProperty(list4));
                }
            }
            List list7 = list5;
            if (list7 != null && !list7.isEmpty()) {
                arrayList.addAll(this.this$0.groupStoresByProperty(list5));
            }
            this.this$0.setIndexesInScanAndGoStoreItemDelegateAdapterModel(arrayList);
            return arrayList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<? extends g>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public LocationAwareStoreListViewFactory(@NotNull ScanAndGoStoreProximityValidator scanAndGoStoreProximityValidator, @NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @DefaultCoroutineDispatcher @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(scanAndGoStoreProximityValidator, "proximityValidator");
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "scanAndGoFeatureToggles");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.proximityValidator = scanAndGoStoreProximityValidator;
        this.scanAndGoFeatureToggles = scanAndGoFeatureToggles;
        this.copyProvider = scanAndGoCopyProvider;
        this.dispatcher = l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<g> groupStoresByProperty(List<? extends Facility> storeList) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : storeList) {
            String ancestorId = FacilityExtensionsKt.getAncestorId((Facility) obj);
            Object arrayList2 = linkedHashMap.get(ancestorId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ancestorId, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        List mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(linkedHashMap.keySet(), new Comparator() { // from class: com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory$groupStoresByProperty$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FacilityUtils facilityUtils = FacilityUtils.INSTANCE;
                return ComparisonsKt.compareValues(Integer.valueOf(facilityUtils.getPropertyOrderPriority((String) t)), Integer.valueOf(facilityUtils.getPropertyOrderPriority((String) t2)));
            }
        }));
        CollectionsKt.reverse(mutableList);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            List list = (List) linkedHashMap.get((String) it.next());
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                String ancestorName = FacilityExtensionsKt.getAncestorName((Facility) CollectionsKt.first(list));
                arrayList.add(new ScanAndGoStoreSectionDelegateAdapter.Model(ancestorName, list.size()));
                List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory$groupStoresByProperty$$inlined$sortedBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(FacilityExtensionsKt.getAncestorSimpleName((Facility) t), FacilityExtensionsKt.getAncestorSimpleName((Facility) t2));
                    }
                });
                List list3 = listSortedWith;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                int i = 0;
                for (Object obj2 : list3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList3.add(mapFacilityToViewData((Facility) obj2, ancestorName, i, listSortedWith.size()));
                    i = i2;
                }
                arrayList.addAll(arrayList3);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<g> groupStoresWithTitle(String titleGroup, List<? extends Facility> stores) {
        ArrayList arrayList = new ArrayList();
        if (!stores.isEmpty()) {
            arrayList.add(new ScanAndGoStoreSectionDelegateAdapter.Model(titleGroup, stores.size()));
            List listSortedWith = CollectionsKt.sortedWith(stores, new Comparator() { // from class: com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory$groupStoresWithTitle$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(FacilityExtensionsKt.getAncestorSimpleName((Facility) t), FacilityExtensionsKt.getAncestorSimpleName((Facility) t2));
                }
            });
            List list = listSortedWith;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList2.add(mapFacilityToViewData((Facility) obj, titleGroup, i, listSortedWith.size()));
                i = i2;
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    private final ScanAndGoStoreItemDelegateAdapter.Model mapFacilityToViewData(Facility facility, String sectionTitle, int indexInSection, int total) {
        String id = facility.getId();
        String str = id == null ? "" : id;
        String name = facility.getName();
        String str2 = name == null ? "" : name;
        String ancestorName = FacilityExtensionsKt.getAncestorName(facility);
        String listImageUrl = facility.getListImageUrl();
        return new ScanAndGoStoreItemDelegateAdapter.Model(indexInSection, sectionTitle, str, str2, ancestorName, listImageUrl == null ? "" : listImageUrl, total);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIndexesInScanAndGoStoreItemDelegateAdapterModel(List<? extends g> itemsDelegates) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : itemsDelegates) {
            if (obj instanceof ScanAndGoStoreItemDelegateAdapter.Model) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((ScanAndGoStoreItemDelegateAdapter.Model) obj2).setIndexInList(i);
            i = i2;
        }
    }

    @Override // com.disney.wdpro.sag.stores.factory.StoreListViewFactory
    @Nullable
    public Object createStoreViews(@Nullable Location location, @Nullable List<? extends Facility> list, @NotNull Continuation<? super List<? extends g>> continuation) {
        return i.g(this.dispatcher, new AnonymousClass2(list, this, location, null), continuation);
    }
}
