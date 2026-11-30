package com.disney.wdpro.sag.data.repository.facilities;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u000f2\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0004\u0012\u00020\u000f0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b%\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R>\u0010*\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b/\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0012¨\u00062"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository;", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "config", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "scanAndGoApiClient", "<init>", "(Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;Lcom/disney/wdpro/facilityui/manager/n;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;)V", "Lkotlin/Function1;", "", "Lro/x;", "", "callback", "getStoreList", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/facilityui/manager/n$c;", "facilitiesEvent", "onFacilitiesRetrieved", "(Lcom/disney/wdpro/facilityui/manager/n$c;)V", "", "storeId", "", "isStoreOpen", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "distanceInMeters", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "listOfCoordinates", "Landroid/location/Location;", "currentUserLocation", "isStoreInAllowedDistance", "(ILjava/util/List;Landroid/location/Location;)Z", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "getStoreSettings", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "storeListCallback", "Lkotlin/jvm/functions/Function1;", "getStoreListCallback", "()Lkotlin/jvm/functions/Function1;", "setStoreListCallback", "getStoreListCallback$annotations", "()V", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoStoresRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoStoresRepository.kt\ncom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1761#2,3:101\n*S KotlinDebug\n*F\n+ 1 ScanAndGoStoresRepository.kt\ncom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository\n*L\n80#1:101,3\n*E\n"})
public final class ScanAndGoFinderStoresWrapperRepository implements ScanAndGoStoresRepository {
    private static boolean HARDCODE_STORE = false;

    @NotNull
    public static final String TAG = "ScanAndGoFinderStoresWrapperRepository";

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final ScanAndGoConfiguration config;

    @NotNull
    private final n facilityUIManager;

    @NotNull
    private final ScanAndGoApiClient scanAndGoApiClient;

    @Nullable
    private Function1<? super List<? extends x>, Unit> storeListCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository$Companion;", "", "<init>", "()V", "TAG", "", "HARDCODE_STORE", "", "getHARDCODE_STORE", "()Z", "setHARDCODE_STORE", "(Z)V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getHARDCODE_STORE() {
            return ScanAndGoFinderStoresWrapperRepository.HARDCODE_STORE;
        }

        public final void setHARDCODE_STORE(boolean z) {
            ScanAndGoFinderStoresWrapperRepository.HARDCODE_STORE = z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.facilities.ScanAndGoFinderStoresWrapperRepository$isStoreOpen$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.facilities.ScanAndGoFinderStoresWrapperRepository$isStoreOpen$2", f = "ScanAndGoStoresRepository.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $storeId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$storeId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoFinderStoresWrapperRepository.this.new AnonymousClass2(this.$storeId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ScanAndGoApiClient scanAndGoApiClient = ScanAndGoFinderStoresWrapperRepository.this.scanAndGoApiClient;
            String str = this.$storeId;
            this.label = 1;
            Object storeStatus = scanAndGoApiClient.getStoreStatus(str, this);
            return storeStatus == coroutine_suspended ? coroutine_suspended : storeStatus;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ScanAndGoFinderStoresWrapperRepository(@NotNull ScanAndGoConfiguration scanAndGoConfiguration, @NotNull n nVar, @NotNull StickyEventBus stickyEventBus, @NotNull ScanAndGoApiClient scanAndGoApiClient) {
        Intrinsics.checkNotNullParameter(scanAndGoConfiguration, "config");
        Intrinsics.checkNotNullParameter(nVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(scanAndGoApiClient, "scanAndGoApiClient");
        this.config = scanAndGoConfiguration;
        this.facilityUIManager = nVar;
        this.bus = stickyEventBus;
        this.scanAndGoApiClient = scanAndGoApiClient;
    }

    public static /* synthetic */ void getStoreListCallback$annotations() {
    }

    @Override // com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository
    public void getStoreList(@NotNull Function1<? super List<? extends x>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.bus.register(this);
        this.storeListCallback = callback;
        this.facilityUIManager.p(CollectionsKt.listOf(Facility.FacilityDataType.SHOPPING), new String[]{this.config.getFacetId()});
    }

    @Nullable
    public final Function1<List<? extends x>, Unit> getStoreListCallback() {
        return this.storeListCallback;
    }

    @Override // com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository
    @Nullable
    public Object getStoreSettings(@NotNull String str, @NotNull Continuation<? super StoreSettings> continuation) {
        return this.scanAndGoApiClient.getLocationSettings(str, continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository
    public boolean isStoreInAllowedDistance(int distanceInMeters, @NotNull List<Coordinates> listOfCoordinates, @Nullable Location currentUserLocation) {
        Intrinsics.checkNotNullParameter(listOfCoordinates, "listOfCoordinates");
        if (listOfCoordinates.isEmpty()) {
            return false;
        }
        List<Coordinates> list = listOfCoordinates;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Coordinates coordinates : list) {
                Location location = currentUserLocation;
                if (u.f(location, coordinates.a(), coordinates.b(), Integer.valueOf(distanceInMeters))) {
                    return true;
                }
                currentUserLocation = location;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository
    @Nullable
    public Object isStoreOpen(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    @Subscribe
    public final void onFacilitiesRetrieved(@NotNull n.c facilitiesEvent) {
        Intrinsics.checkNotNullParameter(facilitiesEvent, "facilitiesEvent");
        if (facilitiesEvent.isSuccess()) {
            Function1<? super List<? extends x>, Unit> function1 = this.storeListCallback;
            if (function1 != null) {
                function1.invoke(facilitiesEvent.getPayload());
            }
        } else {
            Throwable throwable = facilitiesEvent.getThrowable();
            if (throwable != null) {
                throwable.getLocalizedMessage();
            }
            Function1<? super List<? extends x>, Unit> function2 = this.storeListCallback;
            if (function2 != null) {
                function2.invoke((Object) null);
            }
        }
        this.storeListCallback = null;
        this.bus.unregister(this);
    }

    public final void setStoreListCallback(@Nullable Function1<? super List<? extends x>, Unit> function1) {
        this.storeListCallback = function1;
    }
}
