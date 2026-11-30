package com.disney.wdpro.sag.stores;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.stores.factory.StoreListViewFactory;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002PQBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0016J\u001b\u0010*\u001a\u00020\u00142\f\u0010)\u001a\b\u0012\u0004\u0012\u00020$0\u0017¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010\u0016J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\u0016J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u0010\u0016J\r\u00106\u001a\u00020\u0014¢\u0006\u0004\b6\u0010\u0016J\r\u00107\u001a\u00020\u0014¢\u0006\u0004\b7\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010HR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010IR\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020A0J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020E0J8F¢\u0006\u0006\u001a\u0004\bN\u0010L¨\u0006R"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "scanAndGoStoresRepository", "Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;", "storeListViewFactory", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "analyticsHelper", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "pastOrdersEventRecorder", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lyn/l;Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "", "sendStoreListBeginLog", "()V", "", "Lcom/disney/wdpro/facility/model/Facility;", "facilityList", "Landroid/location/Location;", "userLocation", "Lkotlinx/coroutines/f2;", "processStoreList", "(Ljava/util/List;Landroid/location/Location;)Lkotlinx/coroutines/f2;", "location", "obtainStoreList", "(Landroid/location/Location;)V", "checkIfThereIsCachedStore", "(Landroid/location/Location;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "storeItemSelected", "newSelection", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)Lkotlinx/coroutines/f2;", "handlePurchaseHistoryAnalytics", "storesShownInAdapter", "trackStoresModuleImpressionAnalytics", "(Ljava/util/List;)V", "", "isInitialized", "()Z", "Lcom/disney/wdpro/commons/monitor/m$d;", "event", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "recordCloseBegin", "recordPastOrdersSecondaryLoginBegin", "recordPastOrdersSecondaryLoginSuccess", "recordPastOrdersSecondaryLoginFailure", "recordPastOrdersSecondaryLoginCancel", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lyn/l;", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;", "mutableStoreListViewLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents;", "mutableStoreListEventsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Ljava/util/List;", "Landroid/location/Location;", "Landroidx/lifecycle/m0;", "getStoreListViewLiveData", "()Landroidx/lifecycle/m0;", "storeListViewLiveData", "getStoreListEventsLiveData", "storeListEventsLiveData", "StoreListViewState", "StoreListEvents", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoStoreListViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoAnalyticsHelper analyticsHelper;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final MobileCheckoutStoreListEventRecorder eventRecorder;

    @Nullable
    private List<? extends Facility> facilityList;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<StoreListEvents> mutableStoreListEventsLiveData;

    @NotNull
    private final r0<StoreListViewState> mutableStoreListViewLiveData;

    @NotNull
    private final MobileCheckoutPastOrdersEventRecorder pastOrdersEventRecorder;

    @NotNull
    private final ScanAndGoStoresRepository scanAndGoStoresRepository;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final StoreListViewFactory storeListViewFactory;

    @Nullable
    private Location userLocation;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents;", "", "<init>", "()V", "StoreSelectedEvent", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents$StoreSelectedEvent;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class StoreListEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents$StoreSelectedEvent;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoreSelectedEvent extends StoreListEvents {
            public static final int $stable = 0;

            @NotNull
            public static final StoreSelectedEvent INSTANCE = new StoreSelectedEvent();

            private StoreSelectedEvent() {
                super(null);
            }
        }

        public /* synthetic */ StoreListEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private StoreListEvents() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;", "", "<init>", "()V", "StoresLoadedState", "ErrorState", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState$ErrorState;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState$StoresLoadedState;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class StoreListViewState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState$ErrorState;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorState extends StoreListViewState {
            public static final int $stable = 0;

            @NotNull
            public static final ErrorState INSTANCE = new ErrorState();

            private ErrorState() {
                super(null);
            }
        }

        public /* synthetic */ StoreListViewState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private StoreListViewState() {
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState$StoresLoadedState;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;", "", "header", "purchaseHistoryCta", "", "Lcom/disney/wdpro/commons/adapter/g;", "views", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "getPurchaseHistoryCta", "Ljava/util/List;", "getViews", "()Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoresLoadedState extends StoreListViewState {
            public static final int $stable = 8;

            @NotNull
            private final String header;

            @NotNull
            private final String purchaseHistoryCta;

            @Nullable
            private final List<com.disney.wdpro.commons.adapter.g> views;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoresLoadedState(@NotNull String str, @NotNull String str2, @Nullable List<? extends com.disney.wdpro.commons.adapter.g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                Intrinsics.checkNotNullParameter(str2, "purchaseHistoryCta");
                this.header = str;
                this.purchaseHistoryCta = str2;
                this.views = list;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            @NotNull
            public final String getPurchaseHistoryCta() {
                return this.purchaseHistoryCta;
            }

            @Nullable
            public final List<com.disney.wdpro.commons.adapter.g> getViews() {
                return this.views;
            }

            public /* synthetic */ StoresLoadedState(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$checkIfThereIsCachedStore$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$checkIfThereIsCachedStore$1", f = "ScanAndGoStoreListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Location $userLocation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Location location, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userLocation = location;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoStoreListViewModel.this.new AnonymousClass1(this.$userLocation, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ScanAndGoStoreListViewModel.this.mutableStoreListEventsLiveData.getValue() == null) {
                Facility facility = ScanAndGoStoreListViewModel.this.session.getFacility();
                String id = facility != null ? facility.getId() : null;
                if (id == null || StringsKt.isBlank(id)) {
                    ScanAndGoStoreListViewModel.this.obtainStoreList(this.$userLocation);
                } else {
                    ScanAndGoStoreListViewModel.this.mutableStoreListEventsLiveData.setValue(StoreListEvents.StoreSelectedEvent.INSTANCE);
                }
            } else {
                ScanAndGoStoreListViewModel.this.obtainStoreList(this.$userLocation);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$newSelection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$newSelection$1", f = "ScanAndGoStoreListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00811 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScanAndGoStoreItemDelegateAdapter.Model $storeItemSelected;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00811(ScanAndGoStoreItemDelegateAdapter.Model model, Continuation<? super C00811> continuation) {
            super(2, continuation);
            this.$storeItemSelected = model;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoStoreListViewModel.this.new C00811(this.$storeItemSelected, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Facility facilityFindWithId = ScanAndGoStoreListViewModel.this.facilityRepository.findWithId(this.$storeItemSelected.getStoreId());
            ScanAndGoStoreListViewModel.this.session.start(facilityFindWithId);
            ScanAndGoStoreListViewModel.this.session.getShoppingBag().clear();
            ScanAndGoStoreListViewModel.this.mutableStoreListEventsLiveData.setValue(StoreListEvents.StoreSelectedEvent.INSTANCE);
            ScanAndGoStoreListViewModel.this.analyticsHelper.trackActionSelectedStore(this.$storeItemSelected);
            MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder = ScanAndGoStoreListViewModel.this.eventRecorder;
            String id = facilityFindWithId.getId();
            String str = id == null ? "" : id;
            String name = facilityFindWithId.getName();
            mobileCheckoutStoreListEventRecorder.selectStore(new MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin(null, null, name == null ? "" : name, str, 3, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$processStoreList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.stores.ScanAndGoStoreListViewModel$processStoreList$1", f = "ScanAndGoStoreListViewModel.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00821 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Facility> $facilityList;
        final /* synthetic */ Location $userLocation;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ScanAndGoStoreListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00821(List<? extends Facility> list, ScanAndGoStoreListViewModel scanAndGoStoreListViewModel, Location location, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$facilityList = list;
            this.this$0 = scanAndGoStoreListViewModel;
            this.$userLocation = location;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00821(this.$facilityList, this.this$0, this.$userLocation, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String storeListScreenHeader;
            r0 r0Var;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Facility> list = this.$facilityList;
                if (list == null || list.isEmpty()) {
                    this.this$0.mutableStoreListViewLiveData.postValue(StoreListViewState.ErrorState.INSTANCE);
                    this.this$0.eventRecorder.initialization(new MobileCheckoutStoreListEventRecorder.InitializationParams.Failure(null, null, null, 7, null));
                } else {
                    r0 r0Var2 = this.this$0.mutableStoreListViewLiveData;
                    storeListScreenHeader = this.this$0.copyProvider.getStoreListScreenHeader();
                    String storeListPurchaseHistoryCta = this.this$0.copyProvider.getStoreListPurchaseHistoryCta();
                    StoreListViewFactory storeListViewFactory = this.this$0.storeListViewFactory;
                    Location location = this.$userLocation;
                    List<Facility> list2 = this.$facilityList;
                    this.L$0 = r0Var2;
                    this.L$1 = storeListScreenHeader;
                    this.L$2 = storeListPurchaseHistoryCta;
                    this.label = 1;
                    Object objCreateStoreViews = storeListViewFactory.createStoreViews(location, list2, this);
                    if (objCreateStoreViews == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0Var = r0Var2;
                    obj = objCreateStoreViews;
                    str = storeListPurchaseHistoryCta;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$2;
            storeListScreenHeader = (String) this.L$1;
            r0Var = (r0) this.L$0;
            ResultKt.throwOnFailure(obj);
            r0Var.postValue(new StoreListViewState.StoresLoadedState(storeListScreenHeader, str, (List) obj));
            this.this$0.eventRecorder.initialization(new MobileCheckoutStoreListEventRecorder.InitializationParams.Success(null, null, 3, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ScanAndGoStoreListViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ScanAndGoStoresRepository scanAndGoStoresRepository, @NotNull StoreListViewFactory storeListViewFactory, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull l lVar, @NotNull MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, @NotNull MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(scanAndGoStoresRepository, "scanAndGoStoresRepository");
        Intrinsics.checkNotNullParameter(storeListViewFactory, "storeListViewFactory");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mobileCheckoutStoreListEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutPastOrdersEventRecorder, "pastOrdersEventRecorder");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.session = scanAndGoSession;
        this.scanAndGoStoresRepository = scanAndGoStoresRepository;
        this.storeListViewFactory = storeListViewFactory;
        this.analyticsHelper = scanAndGoAnalyticsHelper;
        this.facilityRepository = lVar;
        this.eventRecorder = mobileCheckoutStoreListEventRecorder;
        this.pastOrdersEventRecorder = mobileCheckoutPastOrdersEventRecorder;
        this.copyProvider = scanAndGoCopyProvider;
        r0<StoreListViewState> r0Var = new r0<>();
        this.mutableStoreListViewLiveData = r0Var;
        this.mutableStoreListEventsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        r0Var.postValue(new StoreListViewState.StoresLoadedState(scanAndGoCopyProvider.getStoreListScreenHeader(), scanAndGoCopyProvider.getStoreListPurchaseHistoryCta(), null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit obtainStoreList$lambda$0(ScanAndGoStoreListViewModel scanAndGoStoreListViewModel, Location location, List list) {
        List<Facility> facilitiesWithAncestors = list != null ? FacilityExtensionsKt.toFacilitiesWithAncestors(list) : null;
        scanAndGoStoreListViewModel.facilityList = facilitiesWithAncestors;
        if (location == null) {
            location = scanAndGoStoreListViewModel.userLocation;
        }
        scanAndGoStoreListViewModel.processStoreList(facilitiesWithAncestors, location);
        return Unit.INSTANCE;
    }

    private final f2 processStoreList(List<? extends Facility> facilityList, Location userLocation) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00821(facilityList, this, userLocation, null), 3, (Object) null);
    }

    private final void sendStoreListBeginLog() {
        this.eventRecorder.initialization(new MobileCheckoutStoreListEventRecorder.InitializationParams.Begin(null, null, 3, null));
    }

    @NotNull
    public final f2 checkIfThereIsCachedStore(@Nullable Location userLocation) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(userLocation, null), 3, (Object) null);
    }

    @NotNull
    public final m0<StoreListEvents> getStoreListEventsLiveData() {
        return this.mutableStoreListEventsLiveData;
    }

    @NotNull
    public final m0<StoreListViewState> getStoreListViewLiveData() {
        return this.mutableStoreListViewLiveData;
    }

    public final void handlePurchaseHistoryAnalytics() {
        this.analyticsHelper.trackActionPurchaseHistory();
        this.eventRecorder.purchaseHistory(new MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin(null, null, 3, null));
    }

    public final boolean isInitialized() {
        return this.facilityList != null;
    }

    @NotNull
    public final f2 newSelection(@NotNull ScanAndGoStoreItemDelegateAdapter.Model storeItemSelected) {
        Intrinsics.checkNotNullParameter(storeItemSelected, "storeItemSelected");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00811(storeItemSelected, null), 3, (Object) null);
    }

    public final void obtainStoreList(@Nullable final Location location) {
        sendStoreListBeginLog();
        this.scanAndGoStoresRepository.getStoreList(new Function1() { // from class: com.disney.wdpro.sag.stores.k
            public final Object invoke(Object obj) {
                return ScanAndGoStoreListViewModel.obtainStoreList$lambda$0(this.a, location, (List) obj);
            }
        });
        this.analyticsHelper.trackStateStoreList();
        this.eventRecorder.initialization(new MobileCheckoutStoreListEventRecorder.InitializationParams.Begin(null, null, 3, null));
    }

    public final void onLocationUpdate(@NotNull m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.userLocation = event.a();
        List<? extends Facility> list = this.facilityList;
        if (list != null) {
            sendStoreListBeginLog();
            processStoreList(list, event.a());
        }
    }

    public final void recordCloseBegin() {
        this.eventRecorder.close(new MobileCheckoutStoreListEventRecorder.CloseParams.Begin(null, null, 3, null));
    }

    public final void recordPastOrdersSecondaryLoginBegin() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin(null, null, null, 7, null));
    }

    public final void recordPastOrdersSecondaryLoginCancel() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure(null, null, ScanAndGoConstantsKt.LOGIN_CANCELED_ERROR_DESCRIPTION, 3, null));
    }

    public final void recordPastOrdersSecondaryLoginFailure() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure(null, null, null, 7, null));
    }

    public final void recordPastOrdersSecondaryLoginSuccess() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success(null, null, null, 7, null));
    }

    public final void trackStoresModuleImpressionAnalytics(@NotNull List<ScanAndGoStoreItemDelegateAdapter.Model> storesShownInAdapter) {
        Intrinsics.checkNotNullParameter(storesShownInAdapter, "storesShownInAdapter");
        this.analyticsHelper.trackActionModuleImpression(storesShownInAdapter);
    }
}
