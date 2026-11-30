package com.disney.wdpro.sag.stores.di;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.common.adapter.ScanAndGoStoreSectionDelegateAdapter;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
import com.disney.wdpro.sag.stores.ScanAndGoStoreListFragment;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory;
import com.disney.wdpro.sag.stores.factory.StoreListViewFactory;
import com.disney.wdpro.sag.stores.location.ScanAndGoStoreLocationMonitorProximityValidator;
import com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/sag/stores/di/StoreListFragmentModule;", "", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment;", "storeListFragment", "<init>", "(Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment;)V", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter;", "storeSectionDelegateAdapter", "Lcom/disney/wdpro/commons/adapter/c;", "provideSectionTitleDelegateAdapter", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideScanAndGoStoreItemDelegateAdapter", "()Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/stores/factory/LocationAwareStoreListViewFactory;", "simpleStoreListViewFactory", "Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;", "provideStoreListViewFactory", "(Lcom/disney/wdpro/sag/stores/factory/LocationAwareStoreListViewFactory;)Lcom/disney/wdpro/sag/stores/factory/StoreListViewFactory;", "Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreLocationMonitorProximityValidator;", "proximityValidator", "Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;", "provideStoreProximityValidator", "(Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreLocationMonitorProximityValidator;)Lcom/disney/wdpro/sag/stores/location/ScanAndGoStoreProximityValidator;", "Landroid/content/Context;", "context", "", "provideStoreProximityRange", "(Landroid/content/Context;)F", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;", "impl", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "mobileCheckoutStoreListEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "providePastOrdersEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoreListFragmentModule {

    @NotNull
    public static final String STORE_LIST_ADAPTER_MAP = "STORE_LIST_ADAPTER_MAP";

    @NotNull
    public static final String STORE_PROXIMITY_RANGE = "STORE_PROXIMITY_RANGE";

    @NotNull
    private final ScanAndGoStoreListFragment storeListFragment;
    public static final int $stable = 8;

    public StoreListFragmentModule(@NotNull ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        Intrinsics.checkNotNullParameter(scanAndGoStoreListFragment, "storeListFragment");
        this.storeListFragment = scanAndGoStoreListFragment;
    }

    @NotNull
    public final MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder(@NotNull MobileCheckoutStoreListEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.storeListFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(@NotNull MobileCheckoutPastOrdersEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(STORE_LIST_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideScanAndGoStoreItemDelegateAdapter() {
        return new ScanAndGoStoreItemDelegateAdapter(this.storeListFragment);
    }

    @Named(STORE_LIST_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSectionTitleDelegateAdapter(@NotNull ScanAndGoStoreSectionDelegateAdapter storeSectionDelegateAdapter) {
        Intrinsics.checkNotNullParameter(storeSectionDelegateAdapter, "storeSectionDelegateAdapter");
        return storeSectionDelegateAdapter;
    }

    @NotNull
    public final StoreListViewFactory provideStoreListViewFactory(@NotNull LocationAwareStoreListViewFactory simpleStoreListViewFactory) {
        Intrinsics.checkNotNullParameter(simpleStoreListViewFactory, "simpleStoreListViewFactory");
        return simpleStoreListViewFactory;
    }

    @Named(STORE_PROXIMITY_RANGE)
    public final float provideStoreProximityRange(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(R.dimen.scanngo_store_proximity_range_in_meters, typedValue, true);
        return typedValue.getFloat();
    }

    @NotNull
    public final ScanAndGoStoreProximityValidator provideStoreProximityValidator(@NotNull ScanAndGoStoreLocationMonitorProximityValidator proximityValidator) {
        Intrinsics.checkNotNullParameter(proximityValidator, "proximityValidator");
        return proximityValidator;
    }
}
