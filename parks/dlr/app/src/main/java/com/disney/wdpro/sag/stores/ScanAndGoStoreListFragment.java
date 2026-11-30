package com.disney.wdpro.sag.stores;

import android.content.Context;
import android.content.res.Resources;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.fnb.commons.util.v;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.MyBagFragment;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.adapter.decoration.SimpleDividerItemDecoration;
import com.disney.wdpro.sag.databinding.FragmentScanandgoStoreListBinding;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.purchases.PastPurchasesFragment;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreListAdapter;
import com.disney.wdpro.sag.stores.di.StoreListFragmentModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.util.decorations.HeaderItemDecoration;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u0019\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010+J-\u00103\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b5\u0010+J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J/\u0010>\u001a\u00020\u00062\u0006\u00109\u001a\u0002082\u000e\u0010;\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0:2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020EH\u0007¢\u0006\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\"\u0010`\u001a\u00020_8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0016\u0010t\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010v\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bv\u0010uR\u001c\u0010x\u001a\u0004\u0018\u00010w8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "trackModuleImpression", "Landroid/location/Location;", "location", "initFragment", "(Landroid/location/Location;)V", "", "header", "purchaseHistoryCta", "initHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "initRecyclerView", "configureStoresListRecyclerViewAccessibility", "Lcom/disney/wdpro/sag/util/decorations/HeaderItemDecoration;", "addHeaderDecoration", "()Lcom/disney/wdpro/sag/util/decorations/HeaderItemDecoration;", "Lcom/disney/wdpro/sag/common/adapter/decoration/SimpleDividerItemDecoration;", "addDividerDecoration", "()Lcom/disney/wdpro/sag/common/adapter/decoration/SimpleDividerItemDecoration;", "initViewModel", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents;", "event", "processViewEvents", "(Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListEvents;)V", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;", "viewState", "processViewState", "(Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel$StoreListViewState;)V", "goBackToPreviousScreen", "goToMyBagFragment", "getStickyEventId", "()Ljava/lang/String;", "registerForLocationUpdates", "unregisterForLocationUpdates", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onResume", "onPause", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onBackPressed", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "model", "onStoreSelected", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)V", "Lcom/disney/wdpro/commons/monitor/m$d;", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "", "didRegisterForLocationUpdates", "Z", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter;", "storeListAdapter", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter;", "getStoreListAdapter$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter;", "setStoreListAdapter$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory$scan_and_go_lib_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory$scan_and_go_lib_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListViewModel;", "viewModel", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor$scan_and_go_lib_release", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor$scan_and_go_lib_release", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "getCrashHelper$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "setCrashHelper$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;)V", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lcom/squareup/otto/StickyEventBus;", "getStickyEventBus$scan_and_go_lib_release", "()Lcom/squareup/otto/StickyEventBus;", "setStickyEventBus$scan_and_go_lib_release", "(Lcom/squareup/otto/StickyEventBus;)V", "stickyListenerId", "Ljava/lang/String;", "STICKY_LISTENER_ID", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "Lcom/disney/wdpro/fnb/commons/util/v;", "positionsSeenScrollListener", "Lcom/disney/wdpro/fnb/commons/util/v;", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoStoreListBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoStoreListBinding;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoStoreListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoStoreListFragment.kt\ncom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,325:1\n1#2:326\n*E\n"})
public final class ScanAndGoStoreListFragment extends ScanAndGoBaseFragment implements ScanAndGoStoreItemDelegateAdapter.OnStoreSelectedListener, OnBackButtonPressedListener {

    @NotNull
    private static final String TAG = "SCAN_AND_GO_STORE_LIST";
    private FragmentScanandgoStoreListBinding binding;

    @Inject
    public ScanAndGoCrashHelper crashHelper;
    private boolean didRegisterForLocationUpdates;

    @Nullable
    private final FullScreenLoaderDialogFragment fullScreenLoader;

    @Inject
    public l locationMonitor;

    @Nullable
    private v positionsSeenScrollListener;

    @Inject
    public StickyEventBus stickyEventBus;
    private String stickyListenerId;

    @Inject
    public ScanAndGoStoreListAdapter storeListAdapter;

    @Inject
    public com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.stores.a
        public final Object invoke() {
            return ScanAndGoStoreListFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/stores/ScanAndGoStoreListFragment$Companion;", "", "<init>", "()V", "TAG", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new ScanAndGoStoreListFragment()).p(ScanAndGoStoreListFragment.TAG).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final SimpleDividerItemDecoration addDividerDecoration() {
        float dimension = getResources().getDimension(R.dimen.margin_normal);
        Resources resources = getResources();
        int i = R.color.hr_gray;
        Context context = getContext();
        return new SimpleDividerItemDecoration(l4.h.d(resources, i, context != null ? context.getTheme() : null), getResources().getDimension(R.dimen.scanngo_divider_height), dimension, dimension, 4203);
    }

    private final HeaderItemDecoration addHeaderDecoration() {
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding = this.binding;
        if (fragmentScanandgoStoreListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoStoreListBinding.storeListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "storeListRecyclerView");
        return new HeaderItemDecoration(recyclerView, false, new Function1() { // from class: com.disney.wdpro.sag.stores.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScanAndGoStoreListFragment.addHeaderDecoration$lambda$0(this.a, ((Integer) obj).intValue()));
            }
        }, 0, false, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addHeaderDecoration$lambda$0(ScanAndGoStoreListFragment scanAndGoStoreListFragment, int i) {
        return scanAndGoStoreListFragment.getStoreListAdapter$scan_and_go_lib_release().getItemViewType(i) == 4203;
    }

    private final void configureStoresListRecyclerViewAccessibility() {
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding = this.binding;
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding2 = null;
        if (fragmentScanandgoStoreListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoStoreListBinding.storeListRecyclerView;
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding3 = this.binding;
        if (fragmentScanandgoStoreListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoStoreListBinding2 = fragmentScanandgoStoreListBinding3;
        }
        recyclerView.setAccessibilityDelegateCompat(new w(fragmentScanandgoStoreListBinding2.storeListRecyclerView) { // from class: com.disney.wdpro.sag.stores.ScanAndGoStoreListFragment.configureStoresListRecyclerViewAccessibility.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (info.s() != null) {
                    info.s0(y4.j.g.d(0, 0, false));
                }
            }
        });
    }

    private final String getStickyEventId() {
        return ScanAndGoStoreListFragment.class.getSimpleName() + ScanAndGoConstantsKt.COLON_CHARACTER + System.currentTimeMillis();
    }

    private final ScanAndGoStoreListViewModel getViewModel() {
        return (ScanAndGoStoreListViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goBackToPreviousScreen() {
        getViewModel().recordCloseBegin();
        getCrashHelper$scan_and_go_lib_release().recordAbandonFlow();
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void goToMyBagFragment() {
        getNavigator().o(MyBagFragment.Companion.createNavigationEntry$default(MyBagFragment.INSTANCE, true, null, true, false, null, null, false, false, 250, null));
    }

    private final void initFragment(Location location) {
        initViewModel(location);
        initRecyclerView();
    }

    private final void initHeader(String header, String purchaseHistoryCta) {
        getHeaderManager().hideActionBarHeaderNoAnimation();
        View view = getView();
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding = null;
        Toolbar toolbar = view != null ? (Toolbar) view.findViewById(R.id.snowballToolbar) : null;
        Intrinsics.checkNotNull(toolbar, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding2 = this.binding;
        if (fragmentScanandgoStoreListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBinding2 = null;
        }
        fragmentScanandgoStoreListBinding2.storeListHeader.snowballHeaderScreenName.setText(header);
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding3 = this.binding;
        if (fragmentScanandgoStoreListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBinding3 = null;
        }
        TextView textView = fragmentScanandgoStoreListBinding3.storeListHeader.snowballHeaderTextButton;
        textView.setText(purchaseHistoryCta);
        textView.setContentDescription(getString(R.string.scanngo_accessibility_purchase_history_button));
        Resources resources = getResources();
        int i = R.drawable.ic_cancel_blue;
        Context context = getContext();
        toolbar.setNavigationIcon(resources.getDrawable(i, context != null ? context.getTheme() : null));
        androidx.appcompat.app.d activity = getActivity();
        if (activity != null) {
            activity.setSupportActionBar(toolbar);
        }
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding4 = this.binding;
        if (fragmentScanandgoStoreListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoStoreListBinding = fragmentScanandgoStoreListBinding4;
        }
        fragmentScanandgoStoreListBinding.storeListHeader.snowballHeaderTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.stores.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ScanAndGoStoreListFragment.initHeader$lambda$2(this.a, view2);
            }
        });
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.stores.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.goBackToPreviousScreen();
            }
        });
        toolbar.setNavigationContentDescription(R.string.close_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initHeader$lambda$2(final ScanAndGoStoreListFragment scanAndGoStoreListFragment, View view) {
        scanAndGoStoreListFragment.getViewModel().handlePurchaseHistoryAnalytics();
        scanAndGoStoreListFragment.navigate(PastPurchasesFragment.Companion.createNavigationEntry$default(PastPurchasesFragment.INSTANCE, false, 1, null), true, new Function0() { // from class: com.disney.wdpro.sag.stores.e
            public final Object invoke() {
                return ScanAndGoStoreListFragment.initHeader$lambda$2$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.sag.stores.f
            public final Object invoke() {
                return ScanAndGoStoreListFragment.initHeader$lambda$2$1(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.sag.stores.g
            public final Object invoke() {
                return ScanAndGoStoreListFragment.initHeader$lambda$2$2(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.sag.stores.h
            public final Object invoke() {
                return ScanAndGoStoreListFragment.initHeader$lambda$2$3(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initHeader$lambda$2$0(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        scanAndGoStoreListFragment.getViewModel().recordPastOrdersSecondaryLoginSuccess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initHeader$lambda$2$1(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        scanAndGoStoreListFragment.getViewModel().recordPastOrdersSecondaryLoginFailure();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initHeader$lambda$2$2(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        scanAndGoStoreListFragment.getViewModel().recordPastOrdersSecondaryLoginBegin();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initHeader$lambda$2$3(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        scanAndGoStoreListFragment.getViewModel().recordPastOrdersSecondaryLoginCancel();
        return Unit.INSTANCE;
    }

    private final void initRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.positionsSeenScrollListener = new v(linearLayoutManager);
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBinding = this.binding;
        if (fragmentScanandgoStoreListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoStoreListBinding.storeListRecyclerView;
        recyclerView.setAdapter(getStoreListAdapter$scan_and_go_lib_release());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(addHeaderDecoration());
        recyclerView.addItemDecoration(addDividerDecoration());
        v vVar = this.positionsSeenScrollListener;
        if (vVar != null) {
            recyclerView.addOnScrollListener(vVar);
        }
        configureStoresListRecyclerViewAccessibility();
    }

    private final void initViewModel(Location location) {
        getViewModel().getStoreListViewLiveData().observe(getViewLifecycleOwner(), new ScanAndGoStoreListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.stores.b
            public final Object invoke(Object obj) {
                return ScanAndGoStoreListFragment.initViewModel$lambda$0(this.a, (ScanAndGoStoreListViewModel.StoreListViewState) obj);
            }
        }));
        getViewModel().getStoreListEventsLiveData().removeObservers(this);
        getViewModel().getStoreListEventsLiveData().observe(getViewLifecycleOwner(), new ScanAndGoStoreListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.stores.c
            public final Object invoke(Object obj) {
                return ScanAndGoStoreListFragment.initViewModel$lambda$1(this.a, (ScanAndGoStoreListViewModel.StoreListEvents) obj);
            }
        }));
        getViewModel().obtainStoreList(location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$0(ScanAndGoStoreListFragment scanAndGoStoreListFragment, ScanAndGoStoreListViewModel.StoreListViewState storeListViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(storeListViewState);
        scanAndGoStoreListFragment.processViewState(storeListViewState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$1(ScanAndGoStoreListFragment scanAndGoStoreListFragment, ScanAndGoStoreListViewModel.StoreListEvents storeListEvents) {
        Intrinsics.checkNotNull(storeListEvents);
        scanAndGoStoreListFragment.processViewEvents(storeListEvents);
        return Unit.INSTANCE;
    }

    private final void processViewEvents(ScanAndGoStoreListViewModel.StoreListEvents event) {
        if (event instanceof ScanAndGoStoreListViewModel.StoreListEvents.StoreSelectedEvent) {
            goToMyBagFragment();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processViewState(ScanAndGoStoreListViewModel.StoreListViewState viewState) throws NoWhenBranchMatchedException {
        if (viewState instanceof ScanAndGoStoreListViewModel.StoreListViewState.ErrorState) {
            goBackToPreviousScreen();
            return;
        }
        if (!(viewState instanceof ScanAndGoStoreListViewModel.StoreListViewState.StoresLoadedState)) {
            throw new NoWhenBranchMatchedException();
        }
        ScanAndGoStoreListViewModel.StoreListViewState.StoresLoadedState storesLoadedState = (ScanAndGoStoreListViewModel.StoreListViewState.StoresLoadedState) viewState;
        initHeader(storesLoadedState.getHeader(), storesLoadedState.getPurchaseHistoryCta());
        List<com.disney.wdpro.commons.adapter.g> views = storesLoadedState.getViews();
        if (views != null) {
            getStoreListAdapter$scan_and_go_lib_release().setItemsAndNotify(views);
        }
    }

    private final void registerForLocationUpdates() {
        this.didRegisterForLocationUpdates = true;
        getLocationMonitor$scan_and_go_lib_release().d(LocationUpdatesProvider.LOCATION_UPDATE_INTERVAL_MS, 2.0f, ScanAndGoStoreListFragment.class.getName(), false);
    }

    private final void trackModuleImpression() {
        List<Integer> listEmptyList;
        v vVar = this.positionsSeenScrollListener;
        if (vVar == null || (listEmptyList = vVar.b()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        getViewModel().trackStoresModuleImpressionAnalytics(getStoreListAdapter$scan_and_go_lib_release().getStoreDelegateModels(listEmptyList));
    }

    private final void unregisterForLocationUpdates() {
        getLocationMonitor$scan_and_go_lib_release().e(ScanAndGoStoreListFragment.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoStoreListViewModel viewModel_delegate$lambda$0(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        return (ScanAndGoStoreListViewModel) v1.d(scanAndGoStoreListFragment, scanAndGoStoreListFragment.getViewModelFactory$scan_and_go_lib_release()).a(ScanAndGoStoreListViewModel.class);
    }

    @NotNull
    public final ScanAndGoCrashHelper getCrashHelper$scan_and_go_lib_release() {
        ScanAndGoCrashHelper scanAndGoCrashHelper = this.crashHelper;
        if (scanAndGoCrashHelper != null) {
            return scanAndGoCrashHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @Nullable
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return this.fullScreenLoader;
    }

    @NotNull
    public final l getLocationMonitor$scan_and_go_lib_release() {
        l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @NotNull
    public final StickyEventBus getStickyEventBus$scan_and_go_lib_release() {
        StickyEventBus stickyEventBus = this.stickyEventBus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickyEventBus");
        return null;
    }

    @NotNull
    public final ScanAndGoStoreListAdapter getStoreListAdapter$scan_and_go_lib_release() {
        ScanAndGoStoreListAdapter scanAndGoStoreListAdapter = this.storeListAdapter;
        if (scanAndGoStoreListAdapter != null) {
            return scanAndGoStoreListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeListAdapter");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel> getViewModelFactory$scan_and_go_lib_release() {
        com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().storeListSubcomponentBuilder().storeListModule(new StoreListFragmentModule(this)).build().inject(this);
        if (getViewModel().isInitialized()) {
            initFragment(null);
            return;
        }
        jm.f fVar = jm.f.LOCATION;
        if (z.i(this, fVar.ordinal(), (s) null, new jm.f[]{fVar})) {
            initFragment(getLocationMonitor$scan_and_go_lib_release().c(true));
            registerForLocationUpdates();
        }
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        goBackToPreviousScreen();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null || (string = savedInstanceState.getString(this.STICKY_LISTENER_ID)) == null) {
            string = getStickyEventId();
        }
        this.stickyListenerId = string;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentScanandgoStoreListBinding fragmentScanandgoStoreListBindingInflate = FragmentScanandgoStoreListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentScanandgoStoreListBindingInflate, "inflate(...)");
        this.binding = fragmentScanandgoStoreListBindingInflate;
        if (fragmentScanandgoStoreListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoStoreListBindingInflate = null;
        }
        return fragmentScanandgoStoreListBindingInflate.getRoot();
    }

    @Subscribe
    public final void onLocationUpdate(@NotNull m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().onLocationUpdate(event);
    }

    public void onPause() {
        super.onPause();
        getStickyEventBus$scan_and_go_lib_release().unregister(this);
        unregisterForLocationUpdates();
        trackModuleImpression();
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == jm.f.LOCATION.ordinal()) {
            if (!(grantResults.length == 0) && ArraysKt.first(grantResults) == 0) {
                registerForLocationUpdates();
            }
            initFragment(getLocationMonitor$scan_and_go_lib_release().c(true));
        }
    }

    public void onResume() {
        super.onResume();
        getStickyEventBus$scan_and_go_lib_release().register(this);
        if (this.didRegisterForLocationUpdates) {
            registerForLocationUpdates();
        }
        v vVar = this.positionsSeenScrollListener;
        if (vVar != null) {
            vVar.c();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        String str = this.STICKY_LISTENER_ID;
        String str2 = this.stickyListenerId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyListenerId");
            str2 = null;
        }
        outState.putString(str, str2);
    }

    @Override // com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter.OnStoreSelectedListener
    public void onStoreSelected(@NotNull ScanAndGoStoreItemDelegateAdapter.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getViewModel().newSelection(model);
    }

    public final void setCrashHelper$scan_and_go_lib_release(@NotNull ScanAndGoCrashHelper scanAndGoCrashHelper) {
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "<set-?>");
        this.crashHelper = scanAndGoCrashHelper;
    }

    public final void setLocationMonitor$scan_and_go_lib_release(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setStickyEventBus$scan_and_go_lib_release(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.stickyEventBus = stickyEventBus;
    }

    public final void setStoreListAdapter$scan_and_go_lib_release(@NotNull ScanAndGoStoreListAdapter scanAndGoStoreListAdapter) {
        Intrinsics.checkNotNullParameter(scanAndGoStoreListAdapter, "<set-?>");
        this.storeListAdapter = scanAndGoStoreListAdapter;
    }

    public final void setViewModelFactory$scan_and_go_lib_release(@NotNull com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
