package com.disney.wdpro.sag.store_list_uplift.di;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorderImpl;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClientImpl;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepositoryImpl;
import com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment;
import com.disney.wdpro.sag.stores.di.StoreListFragmentModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.otto.StickyEventBus;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/di/StoreListUpliftModule;", "", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment;)V", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClientImpl;", "impl", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "provideStoreListUpliftApiClient", "(Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClientImpl;)Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepositoryImpl;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "provideStoreListUpliftRepository", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepositoryImpl;)Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "Landroid/content/Context;", "context", "", "provideStoreProximityRange", "(Landroid/content/Context;)F", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "mobileCheckoutStoreListEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "providePastOrdersEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "provideMobileCheckoutStoreListUpLiftEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;", "provideLocationUpdatesProvider", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/squareup/otto/StickyEventBus;)Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoreListUpliftModule {
    public static final int $stable = 8;

    @NotNull
    private final StoreListUpliftFragment fragment;

    public StoreListUpliftModule(@NotNull StoreListUpliftFragment storeListUpliftFragment) {
        Intrinsics.checkNotNullParameter(storeListUpliftFragment, "fragment");
        this.fragment = storeListUpliftFragment;
    }

    @NotNull
    public final MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder(@NotNull MobileCheckoutStoreListEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final LocationUpdatesProvider provideLocationUpdatesProvider(@NotNull l locationMonitor, @NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(locationMonitor, "locationMonitor");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        return new LocationUpdatesProvider(locationMonitor, stickyEventBus);
    }

    @NotNull
    public final MobileCheckoutStoreListUpLiftEventRecorder provideMobileCheckoutStoreListUpLiftEventRecorder(@NotNull MobileCheckoutStoreListUpLiftEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(@NotNull MobileCheckoutPastOrdersEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final StoreListUpliftApiClient provideStoreListUpliftApiClient(@NotNull StoreListUpliftApiClientImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final StoreListUpliftRepository provideStoreListUpliftRepository(@NotNull StoreListUpliftRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(StoreListFragmentModule.STORE_PROXIMITY_RANGE)
    public final float provideStoreProximityRange(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(R.dimen.scanngo_store_proximity_range_in_meters, typedValue, true);
        return typedValue.getFloat();
    }
}
