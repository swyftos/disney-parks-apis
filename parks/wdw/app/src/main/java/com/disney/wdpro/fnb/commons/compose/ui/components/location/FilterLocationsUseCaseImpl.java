package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.location.Location;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "isGuestOnPropertyUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", "themeParksAndResortsFilter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "locationsList", "availableNowFilter", "nearbyFilter", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl$NearbyFilterResult;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterThemeParksAndResorts", "listMobileOrderLocations", "filterAvailableNow", "filterNearBy", "minDistance", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "guestLocation", "Landroid/location/Location;", "NearbyFilterResult", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterLocationsUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterLocationsUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1563#2:105\n1634#2,3:106\n774#2:109\n865#2,2:110\n774#2:112\n865#2,2:113\n774#2:115\n865#2,2:116\n1056#2:118\n*S KotlinDebug\n*F\n+ 1 FilterLocationsUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl\n*L\n62#1:105\n62#1:106,3\n64#1:109\n64#1:110,2\n73#1:112\n73#1:113,2\n85#1:115\n85#1:116,2\n93#1:118\n*E\n"})
public final class FilterLocationsUseCaseImpl implements FilterLocationsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final IsGuestOnPropertyUseCase isGuestOnPropertyUseCase;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl$NearbyFilterResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applied", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "isGuestOnPropertyResult", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "<init>", "(ZLjava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;)V", "getApplied", "()Z", "getLocationList", "()Ljava/util/List;", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NearbyFilterResult {
        public static final int $stable = 8;
        private final boolean applied;

        @Nullable
        private final IsGuestOnPropertyUseCase.OnPropertyResult isGuestOnPropertyResult;

        @NotNull
        private final List<MobileOrderLocation> locationList;

        public NearbyFilterResult(boolean z, @NotNull List<MobileOrderLocation> list, @Nullable IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult) {
            Intrinsics.checkNotNullParameter(list, "locationList");
            this.applied = z;
            this.locationList = list;
            this.isGuestOnPropertyResult = onPropertyResult;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NearbyFilterResult copy$default(NearbyFilterResult nearbyFilterResult, boolean z, List list, IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult, int i, Object obj) {
            if ((i & 1) != 0) {
                z = nearbyFilterResult.applied;
            }
            if ((i & 2) != 0) {
                list = nearbyFilterResult.locationList;
            }
            if ((i & 4) != 0) {
                onPropertyResult = nearbyFilterResult.isGuestOnPropertyResult;
            }
            return nearbyFilterResult.copy(z, list, onPropertyResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getApplied() {
            return this.applied;
        }

        @NotNull
        public final List<MobileOrderLocation> component2() {
            return this.locationList;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final IsGuestOnPropertyUseCase.OnPropertyResult getIsGuestOnPropertyResult() {
            return this.isGuestOnPropertyResult;
        }

        @NotNull
        public final NearbyFilterResult copy(boolean applied, @NotNull List<MobileOrderLocation> locationList, @Nullable IsGuestOnPropertyUseCase.OnPropertyResult isGuestOnPropertyResult) {
            Intrinsics.checkNotNullParameter(locationList, "locationList");
            return new NearbyFilterResult(applied, locationList, isGuestOnPropertyResult);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NearbyFilterResult)) {
                return false;
            }
            NearbyFilterResult nearbyFilterResult = (NearbyFilterResult) other;
            return this.applied == nearbyFilterResult.applied && Intrinsics.areEqual(this.locationList, nearbyFilterResult.locationList) && Intrinsics.areEqual(this.isGuestOnPropertyResult, nearbyFilterResult.isGuestOnPropertyResult);
        }

        public final boolean getApplied() {
            return this.applied;
        }

        @NotNull
        public final List<MobileOrderLocation> getLocationList() {
            return this.locationList;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.applied) * 31) + this.locationList.hashCode()) * 31;
            IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult = this.isGuestOnPropertyResult;
            return iHashCode + (onPropertyResult == null ? 0 : onPropertyResult.hashCode());
        }

        @Nullable
        public final IsGuestOnPropertyUseCase.OnPropertyResult isGuestOnPropertyResult() {
            return this.isGuestOnPropertyResult;
        }

        @NotNull
        public String toString() {
            return "NearbyFilterResult(applied=" + this.applied + ", locationList=" + this.locationList + ", isGuestOnPropertyResult=" + this.isGuestOnPropertyResult + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FilterLocationsUseCaseImpl$nearbyFilter$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FilterLocationsUseCaseImpl", f = "FilterLocationsUseCaseImpl.kt", i = {0, 0}, l = {33}, m = "nearbyFilter", n = {"locationsList", "nearbyFilter"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilterLocationsUseCaseImpl.this.nearbyFilter(null, this);
        }
    }

    @Inject
    public FilterLocationsUseCaseImpl(@NotNull IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(isGuestOnPropertyUseCase, "isGuestOnPropertyUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        this.isGuestOnPropertyUseCase = isGuestOnPropertyUseCase;
        this.filtersRepository = mobileOrderFiltersRepository;
        this.oppTimeFormatter = oppTimeFormatter;
    }

    private final List<MobileOrderLocation> filterAvailableNow(List<MobileOrderLocation> listMobileOrderLocations) {
        MobileOrderFilter filter = this.filtersRepository.getFilter(MobileOrderFilterId.AVAILABLE_NOW.getId());
        if (filter == null || !filter.getEnable()) {
            return listMobileOrderLocations;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMobileOrderLocations) {
            if (((MobileOrderLocation) obj).hasAvailableNowArrivalWindow(this.oppTimeFormatter)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<MobileOrderLocation> filterNearBy(double minDistance, List<MobileOrderLocation> listMobileOrderLocations, Location guestLocation) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMobileOrderLocations) {
            MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) obj;
            Integer numC = u.c(guestLocation, mobileOrderLocation.getFinderItem().getLatitude(), mobileOrderLocation.getFinderItem().getLongitude());
            if (numC != null) {
                int iIntValue = numC.intValue();
                linkedHashMap.put(mobileOrderLocation.getLocationId(), Integer.valueOf(iIntValue));
                if (iIntValue <= minDistance) {
                    arrayList.add(obj);
                }
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FilterLocationsUseCaseImpl$filterNearBy$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Integer) linkedHashMap.get(((MobileOrderLocation) t).getLocationId()), (Integer) linkedHashMap.get(((MobileOrderLocation) t2).getLocationId()));
            }
        });
    }

    private final List<MobileOrderLocation> filterThemeParksAndResorts(List<MobileOrderLocation> listMobileOrderLocations) {
        List<MobileOrderFilter> locationsAndResortsFiltersEnabled = this.filtersRepository.getLocationsAndResortsFiltersEnabled();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(locationsAndResortsFiltersEnabled, 10));
        Iterator<T> it = locationsAndResortsFiltersEnabled.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileOrderFilter) it.next()).getId());
        }
        if (arrayList.isEmpty()) {
            return listMobileOrderLocations;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listMobileOrderLocations) {
            if (arrayList.contains(((MobileOrderLocation) obj).getAncestorId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase
    @NotNull
    public List<MobileOrderLocation> availableNowFilter(@NotNull List<MobileOrderLocation> locationsList) {
        Intrinsics.checkNotNullParameter(locationsList, "locationsList");
        return filterAvailableNow(locationsList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase
    @Nullable
    public Object nearbyFilter(@NotNull List<MobileOrderLocation> list, @NotNull Continuation<? super NearbyFilterResult> continuation) {
        AnonymousClass1 anonymousClass1;
        List<MobileOrderLocation> list2;
        MobileOrderFilter mobileOrderFilter;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MobileOrderFilter filter = this.filtersRepository.getFilter(MobileOrderFilterId.NEAR_BY.getId());
            if (filter == null || !filter.getEnable()) {
                return new NearbyFilterResult(false, list, null);
            }
            IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = this.isGuestOnPropertyUseCase;
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = filter;
            anonymousClass1.label = 1;
            Object onPropertyResult = isGuestOnPropertyUseCase.getOnPropertyResult(anonymousClass1);
            if (onPropertyResult == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
            mobileOrderFilter = filter;
            obj = onPropertyResult;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mobileOrderFilter = (MobileOrderFilter) anonymousClass1.L$1;
            list2 = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult2 = (IsGuestOnPropertyUseCase.OnPropertyResult) obj;
        if (!onPropertyResult2.isOnProperty() || onPropertyResult2.getLocation() == null) {
            return new NearbyFilterResult(true, CollectionsKt.emptyList(), onPropertyResult2);
        }
        Double value = mobileOrderFilter.getValue();
        return new NearbyFilterResult(true, filterNearBy(value != null ? value.doubleValue() : 152.4d, list2, onPropertyResult2.getLocation()), onPropertyResult2);
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase
    @NotNull
    public List<MobileOrderLocation> themeParksAndResortsFilter(@NotNull List<MobileOrderLocation> locationsList) {
        Intrinsics.checkNotNullParameter(locationsList, "locationsList");
        return filterThemeParksAndResorts(locationsList);
    }
}
