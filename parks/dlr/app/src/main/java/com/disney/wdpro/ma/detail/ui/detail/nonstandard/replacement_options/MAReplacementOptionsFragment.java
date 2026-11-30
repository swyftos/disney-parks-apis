package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.provider.google.GoogleMapWrapperLayout;
import com.disney.wdpro.facilityui.maps.provider.i;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.databinding.FragmentMaReplacementOptionsBinding;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.MAReplacementOptionsExperienceAdapter;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.delegates.MAReplacementExperienceDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di.MAReplacementOptionsFragmentModule;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.ext.MapProviderExtensionsKt;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.MADetailMapFragment;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.w0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import y4.j;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u0082\u00012\u00020\u0001:\b\u0083\u0001\u0084\u0001\u0085\u0001\u0082\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003R(\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR2\u0010S\u001a\u0012\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020Q0Oj\u0002`R8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R,\u0010c\u001a\f\u0012\u0004\u0012\u00020a0`j\u0002`b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010o\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020n0l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u001b\u0010u\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010}\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020i8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "injectDependencies", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Initialization;", "state", "configureTabs", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Initialization;)V", "setupRecyclerView", "Landroid/view/View;", "mapViewWrapper", "", "Lro/x;", "finderItems", "setPins", "(Landroid/view/View;Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onPause", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "onDestroy", "onLowMemory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/r;", "getMapConfiguration", "()Lcom/disney/wdpro/facilityui/maps/r;", "setMapConfiguration", "(Lcom/disney/wdpro/facilityui/maps/r;)V", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "getMapProvider", "()Lcom/disney/wdpro/facilityui/maps/provider/b;", "setMapProvider", "(Lcom/disney/wdpro/facilityui/maps/provider/b;)V", "Lcom/disney/wdpro/facilityui/maps/provider/i;", "mapProviderDelegate", "Lcom/disney/wdpro/facilityui/maps/provider/i;", "getMapProviderDelegate", "()Lcom/disney/wdpro/facilityui/maps/provider/i;", "setMapProviderDelegate", "(Lcom/disney/wdpro/facilityui/maps/provider/i;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "destinationSpecificHandler", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "getDestinationSpecificHandler$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "setDestinationSpecificHandler$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;)V", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "getDynamicData", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "setDynamicData", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaReplacementOptionsBinding;", "_binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaReplacementOptionsBinding;", "", "", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementExperienceParkTab;", "parkIdToTabMap", "Ljava/util/Map;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel;", "viewModel", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/MAReplacementOptionsExperienceAdapter;", "adapter", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/MAReplacementOptionsExperienceAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "layoutManager", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "getBinding", "()Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaReplacementOptionsBinding;", "binding", "Companion", "MAReplacementExperienceParkTab", "MAReplacementParkInfo", "Config", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMAReplacementOptionsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReplacementOptionsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,326:1\n9#2,4:327\n1915#3,2:331\n1220#3,2:333\n1249#3,4:335\n221#4,2:339\n10#5,3:341\n13#5:345\n10#6:344\n*S KotlinDebug\n*F\n+ 1 MAReplacementOptionsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment\n*L\n136#1:327,4\n187#1:331,2\n256#1:333,2\n256#1:335,4\n258#1:339,2\n97#1:341,3\n97#1:345\n97#1:344\n*E\n"})
public final class MAReplacementOptionsFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String ARG_CONFIG = "ARG_CONFIG";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private FragmentMaReplacementOptionsBinding _binding;
    public Trace _nr_trace;
    private MAReplacementOptionsExperienceAdapter adapter;

    @Inject
    public BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public ParkDestinationSpecificHandler destinationSpecificHandler;

    @Inject
    public MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public MAImageLoader imageLoader;
    private MAStickyHeaderLinearLayoutManager layoutManager;

    @Inject
    public r mapConfiguration;
    public com.disney.wdpro.facilityui.maps.provider.b mapProvider;

    @Inject
    @Named("legacyDisneyMapProviderDelegate")
    public i mapProviderDelegate;
    private Map<String, MAReplacementExperienceParkTab> parkIdToTabMap;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Nullable
    private SnowballHeader snowballHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.a
        public final Object invoke() {
            return MAReplacementOptionsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MAReplacementOptionsViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$Companion;", "", "<init>", "()V", MAReplacementOptionsFragment.ARG_CONFIG, "", "newInstance", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment;", "config", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$Config;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MAReplacementOptionsFragment newInstance(@NotNull Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            MAReplacementOptionsFragment mAReplacementOptionsFragment = new MAReplacementOptionsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MAReplacementOptionsFragment.ARG_CONFIG, config);
            mAReplacementOptionsFragment.setArguments(bundle);
            return mAReplacementOptionsFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$Config;", "Landroid/os/Parcelable;", "entitlementParks", "", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementParkInfo;", "<init>", "(Ljava/util/List;)V", "getEntitlementParks", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new Creator();

        @NotNull
        private final List<MAReplacementParkInfo> entitlementParks;

        @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Config> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(MAReplacementParkInfo.CREATOR.createFromParcel(parcel));
                }
                return new Config(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Config[] newArray(int i) {
                return new Config[i];
            }
        }

        public Config(@NotNull List<MAReplacementParkInfo> list) {
            Intrinsics.checkNotNullParameter(list, "entitlementParks");
            this.entitlementParks = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = config.entitlementParks;
            }
            return config.copy(list);
        }

        @NotNull
        public final List<MAReplacementParkInfo> component1() {
            return this.entitlementParks;
        }

        @NotNull
        public final Config copy(@NotNull List<MAReplacementParkInfo> entitlementParks) {
            Intrinsics.checkNotNullParameter(entitlementParks, "entitlementParks");
            return new Config(entitlementParks);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Config) && Intrinsics.areEqual(this.entitlementParks, ((Config) other).entitlementParks);
        }

        @NotNull
        public final List<MAReplacementParkInfo> getEntitlementParks() {
            return this.entitlementParks;
        }

        public int hashCode() {
            return this.entitlementParks.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(entitlementParks=" + this.entitlementParks + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<MAReplacementParkInfo> list = this.entitlementParks;
            dest.writeInt(list.size());
            Iterator<MAReplacementParkInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementExperienceParkTab;", "", "selectedIconRes", "", "unselectedIconRes", "tabIndicatorColorRes", "<init>", "(III)V", "getSelectedIconRes", "()I", "getUnselectedIconRes", "getTabIndicatorColorRes", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MAReplacementExperienceParkTab {
        private final int selectedIconRes;
        private final int tabIndicatorColorRes;
        private final int unselectedIconRes;

        public MAReplacementExperienceParkTab(int i, int i2, int i3) {
            this.selectedIconRes = i;
            this.unselectedIconRes = i2;
            this.tabIndicatorColorRes = i3;
        }

        public static /* synthetic */ MAReplacementExperienceParkTab copy$default(MAReplacementExperienceParkTab mAReplacementExperienceParkTab, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = mAReplacementExperienceParkTab.selectedIconRes;
            }
            if ((i4 & 2) != 0) {
                i2 = mAReplacementExperienceParkTab.unselectedIconRes;
            }
            if ((i4 & 4) != 0) {
                i3 = mAReplacementExperienceParkTab.tabIndicatorColorRes;
            }
            return mAReplacementExperienceParkTab.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSelectedIconRes() {
            return this.selectedIconRes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUnselectedIconRes() {
            return this.unselectedIconRes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTabIndicatorColorRes() {
            return this.tabIndicatorColorRes;
        }

        @NotNull
        public final MAReplacementExperienceParkTab copy(int selectedIconRes, int unselectedIconRes, int tabIndicatorColorRes) {
            return new MAReplacementExperienceParkTab(selectedIconRes, unselectedIconRes, tabIndicatorColorRes);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAReplacementExperienceParkTab)) {
                return false;
            }
            MAReplacementExperienceParkTab mAReplacementExperienceParkTab = (MAReplacementExperienceParkTab) other;
            return this.selectedIconRes == mAReplacementExperienceParkTab.selectedIconRes && this.unselectedIconRes == mAReplacementExperienceParkTab.unselectedIconRes && this.tabIndicatorColorRes == mAReplacementExperienceParkTab.tabIndicatorColorRes;
        }

        public final int getSelectedIconRes() {
            return this.selectedIconRes;
        }

        public final int getTabIndicatorColorRes() {
            return this.tabIndicatorColorRes;
        }

        public final int getUnselectedIconRes() {
            return this.unselectedIconRes;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.selectedIconRes) * 31) + Integer.hashCode(this.unselectedIconRes)) * 31) + Integer.hashCode(this.tabIndicatorColorRes);
        }

        @NotNull
        public String toString() {
            return "MAReplacementExperienceParkTab(selectedIconRes=" + this.selectedIconRes + ", unselectedIconRes=" + this.unselectedIconRes + ", tabIndicatorColorRes=" + this.tabIndicatorColorRes + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementParkInfo;", "Landroid/os/Parcelable;", "parkId", "", "includedExperienceIds", "", "excludedExperienceIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getIncludedExperienceIds", "()Ljava/util/List;", "getExcludedExperienceIds", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MAReplacementParkInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<MAReplacementParkInfo> CREATOR = new Creator();

        @NotNull
        private final List<String> excludedExperienceIds;

        @NotNull
        private final List<String> includedExperienceIds;

        @NotNull
        private final String parkId;

        @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAReplacementParkInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAReplacementParkInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAReplacementParkInfo(parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAReplacementParkInfo[] newArray(int i) {
                return new MAReplacementParkInfo[i];
            }
        }

        public MAReplacementParkInfo(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            Intrinsics.checkNotNullParameter(list, "includedExperienceIds");
            Intrinsics.checkNotNullParameter(list2, "excludedExperienceIds");
            this.parkId = str;
            this.includedExperienceIds = list;
            this.excludedExperienceIds = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAReplacementParkInfo copy$default(MAReplacementParkInfo mAReplacementParkInfo, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAReplacementParkInfo.parkId;
            }
            if ((i & 2) != 0) {
                list = mAReplacementParkInfo.includedExperienceIds;
            }
            if ((i & 4) != 0) {
                list2 = mAReplacementParkInfo.excludedExperienceIds;
            }
            return mAReplacementParkInfo.copy(str, list, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final List<String> component2() {
            return this.includedExperienceIds;
        }

        @NotNull
        public final List<String> component3() {
            return this.excludedExperienceIds;
        }

        @NotNull
        public final MAReplacementParkInfo copy(@NotNull String parkId, @NotNull List<String> includedExperienceIds, @NotNull List<String> excludedExperienceIds) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(includedExperienceIds, "includedExperienceIds");
            Intrinsics.checkNotNullParameter(excludedExperienceIds, "excludedExperienceIds");
            return new MAReplacementParkInfo(parkId, includedExperienceIds, excludedExperienceIds);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAReplacementParkInfo)) {
                return false;
            }
            MAReplacementParkInfo mAReplacementParkInfo = (MAReplacementParkInfo) other;
            return Intrinsics.areEqual(this.parkId, mAReplacementParkInfo.parkId) && Intrinsics.areEqual(this.includedExperienceIds, mAReplacementParkInfo.includedExperienceIds) && Intrinsics.areEqual(this.excludedExperienceIds, mAReplacementParkInfo.excludedExperienceIds);
        }

        @NotNull
        public final List<String> getExcludedExperienceIds() {
            return this.excludedExperienceIds;
        }

        @NotNull
        public final List<String> getIncludedExperienceIds() {
            return this.includedExperienceIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (((this.parkId.hashCode() * 31) + this.includedExperienceIds.hashCode()) * 31) + this.excludedExperienceIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "MAReplacementParkInfo(parkId=" + this.parkId + ", includedExperienceIds=" + this.includedExperienceIds + ", excludedExperienceIds=" + this.excludedExperienceIds + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.parkId);
            dest.writeStringList(this.includedExperienceIds);
            dest.writeStringList(this.excludedExperienceIds);
        }
    }

    private final void configureTabs(final MAReplacementOptionsViewModel.UiState.Initialization state) {
        Map<String, MAReplacementExperienceParkTab> map = null;
        if (getBinding().parkTabLayout.getTabCount() == 0) {
            for (MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel : state.getParks()) {
                Map<String, MAReplacementExperienceParkTab> map2 = this.parkIdToTabMap;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkIdToTabMap");
                    map2 = null;
                }
                MAReplacementExperienceParkTab mAReplacementExperienceParkTab = map2.get(mAReplacementParkInfoUiModel.getParkId());
                if (mAReplacementExperienceParkTab != null) {
                    if (Intrinsics.areEqual(mAReplacementParkInfoUiModel, state.getInitialParkSelected())) {
                        TabLayout.f fVarNewTab = getBinding().parkTabLayout.newTab();
                        fVarNewTab.q(mAReplacementExperienceParkTab.getSelectedIconRes());
                        Intrinsics.checkNotNullExpressionValue(fVarNewTab, "apply(...)");
                        getBinding().parkTabLayout.addTab(fVarNewTab);
                        fVarNewTab.n(mAReplacementParkInfoUiModel.getContentDescription());
                    } else {
                        TabLayout.f fVarNewTab2 = getBinding().parkTabLayout.newTab();
                        fVarNewTab2.q(mAReplacementExperienceParkTab.getUnselectedIconRes());
                        Intrinsics.checkNotNullExpressionValue(fVarNewTab2, "apply(...)");
                        getBinding().parkTabLayout.addTab(fVarNewTab2);
                        fVarNewTab2.n(mAReplacementParkInfoUiModel.getContentDescription());
                    }
                }
            }
            getBinding().parkTabLayout.addOnTabSelectedListener(new TabLayout.d() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment.configureTabs.2
                public void onTabReselected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                public void onTabSelected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel2 = state.getParks().get(tab.g());
                    Map map3 = this.parkIdToTabMap;
                    if (map3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkIdToTabMap");
                        map3 = null;
                    }
                    MAReplacementExperienceParkTab mAReplacementExperienceParkTab2 = (MAReplacementExperienceParkTab) map3.get(mAReplacementParkInfoUiModel2.getParkId());
                    if (mAReplacementExperienceParkTab2 != null) {
                        MAReplacementOptionsFragment mAReplacementOptionsFragment = this;
                        tab.q(mAReplacementExperienceParkTab2.getSelectedIconRes());
                        mAReplacementOptionsFragment.getBinding().parkTabLayout.setSelectedTabIndicatorColor(androidx.core.content.a.getColor(mAReplacementOptionsFragment.requireContext(), mAReplacementExperienceParkTab2.getTabIndicatorColorRes()));
                    }
                    this.getViewModel().onParkSelected(mAReplacementParkInfoUiModel2);
                }

                public void onTabUnselected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel2 = state.getParks().get(tab.g());
                    Map map3 = this.parkIdToTabMap;
                    if (map3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkIdToTabMap");
                        map3 = null;
                    }
                    MAReplacementExperienceParkTab mAReplacementExperienceParkTab2 = (MAReplacementExperienceParkTab) map3.get(mAReplacementParkInfoUiModel2.getParkId());
                    if (mAReplacementExperienceParkTab2 != null) {
                        tab.q(mAReplacementExperienceParkTab2.getUnselectedIconRes());
                    }
                }
            });
            if (state.getParks().size() > 1) {
                getBinding().parkTabLayout.setVisibility(0);
            } else {
                getBinding().parkTabLayout.setVisibility(8);
            }
        }
        Map<String, MAReplacementExperienceParkTab> map3 = this.parkIdToTabMap;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkIdToTabMap");
        } else {
            map = map3;
        }
        MAReplacementExperienceParkTab mAReplacementExperienceParkTab2 = map.get(state.getInitialParkSelected().getParkId());
        if (mAReplacementExperienceParkTab2 != null) {
            getBinding().parkTabLayout.setSelectedTabIndicatorColor(androidx.core.content.a.getColor(requireContext(), mAReplacementExperienceParkTab2.getTabIndicatorColorRes()));
        }
        TabLayout.f tabAt = getBinding().parkTabLayout.getTabAt(state.getParks().indexOf(state.getInitialParkSelected()));
        if (tabAt != null) {
            tabAt.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentMaReplacementOptionsBinding getBinding() {
        FragmentMaReplacementOptionsBinding fragmentMaReplacementOptionsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentMaReplacementOptionsBinding);
        return fragmentMaReplacementOptionsBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAReplacementOptionsViewModel getViewModel() {
        return (MAReplacementOptionsViewModel) this.viewModel.getValue();
    }

    private final void injectDependencies() {
        MADetailsActivitySubComponentProvider mADetailsActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(mADetailsActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider");
        mADetailsActivitySubComponentProviderRequireActivity.getDetailsActivitySubComponent().getReplacementOptionsFragmentSubcomponentBuilder().fragmentModule(new MAReplacementOptionsFragmentModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$2(final MAReplacementOptionsFragment mAReplacementOptionsFragment, final MAReplacementOptionsViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        androidx.recyclerview.widget.r rVar = null;
        if (uiState instanceof MAReplacementOptionsViewModel.UiState.Initialization) {
            androidx.recyclerview.widget.r rVar2 = mAReplacementOptionsFragment.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar2;
            }
            MAReplacementOptionsViewModel.UiState.Initialization initialization = (MAReplacementOptionsViewModel.UiState.Initialization) uiState;
            rVar.submitList(initialization.getViewTypes(), new Runnable() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.d
                @Override // java.lang.Runnable
                public final void run() {
                    MAReplacementOptionsFragment.onActivityCreated$lambda$2$0(this.a);
                }
            });
            mAReplacementOptionsFragment.getBinding().mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.e
                public final void onMapReady(GoogleMap googleMap) {
                    MAReplacementOptionsFragment.onActivityCreated$lambda$2$1(this.a, uiState, googleMap);
                }
            });
            mAReplacementOptionsFragment.configureTabs(initialization);
            SnowballHeader snowballHeader = mAReplacementOptionsFragment.snowballHeader;
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(initialization.getScreenTitle().getText());
            }
        } else if (uiState instanceof MAReplacementOptionsViewModel.UiState.ParkSelected) {
            GoogleMapWrapperLayout googleMapWrapperLayout = mAReplacementOptionsFragment.getBinding().mapWrapper;
            if (googleMapWrapperLayout != null) {
                mAReplacementOptionsFragment.setPins(googleMapWrapperLayout, ((MAReplacementOptionsViewModel.UiState.ParkSelected) uiState).getFinderItems());
            }
            androidx.recyclerview.widget.r rVar3 = mAReplacementOptionsFragment.adapter;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar3;
            }
            rVar.submitList(((MAReplacementOptionsViewModel.UiState.ParkSelected) uiState).getViewTypes(), new Runnable() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.f
                @Override // java.lang.Runnable
                public final void run() {
                    MAReplacementOptionsFragment.onActivityCreated$lambda$2$3(this.a);
                }
            });
        } else {
            if (!Intrinsics.areEqual(uiState, MAReplacementOptionsViewModel.UiState.Error.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            BannerFactory.showBannerForMessageType$default(mAReplacementOptionsFragment.getBannerFactory$ma_detail_ui_release(), new MADetailsErrors.General(false, 1, null), (Function1) null, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2$0(MAReplacementOptionsFragment mAReplacementOptionsFragment) {
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = mAReplacementOptionsFragment.layoutManager;
        if (mAStickyHeaderLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            mAStickyHeaderLinearLayoutManager = null;
        }
        mAStickyHeaderLinearLayoutManager.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2$1(MAReplacementOptionsFragment mAReplacementOptionsFragment, MAReplacementOptionsViewModel.UiState uiState, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        GoogleMapWrapperLayout googleMapWrapperLayout = mAReplacementOptionsFragment.getBinding().mapWrapper;
        Intrinsics.checkNotNullExpressionValue(googleMapWrapperLayout, "mapWrapper");
        mAReplacementOptionsFragment.setPins(googleMapWrapperLayout, ((MAReplacementOptionsViewModel.UiState.Initialization) uiState).getFinderItems());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2$3(MAReplacementOptionsFragment mAReplacementOptionsFragment) {
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = mAReplacementOptionsFragment.layoutManager;
        if (mAStickyHeaderLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            mAStickyHeaderLinearLayoutManager = null;
        }
        mAStickyHeaderLinearLayoutManager.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$4(final MAReplacementOptionsFragment mAReplacementOptionsFragment) {
        mAReplacementOptionsFragment.getViewModel().onMapSelected(new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.g
            public final Object invoke(Object obj) {
                return MAReplacementOptionsFragment.onActivityCreated$lambda$4$0(this.a, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$4$0(MAReplacementOptionsFragment mAReplacementOptionsFragment, List list) {
        FragmentNavigationEntry.b bVarV;
        FragmentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(list, "it");
        com.disney.wdpro.aligator.c navigator = mAReplacementOptionsFragment.getScreenNavigationHelper().getNavigator();
        if (navigator != null && (bVarV = navigator.v(MADetailMapFragment.INSTANCE.newInstance(list, true))) != null && (bVarWithAnimations = bVarV.withAnimations(new com.disney.wdpro.support.anim.e())) != null) {
            bVarWithAnimations.navigate();
        }
        return Unit.INSTANCE;
    }

    private final void setPins(View mapViewWrapper, List<? extends x> finderItems) {
        List<? extends x> list = finderItems;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            x xVar = (x) obj;
            linkedHashMap.put(new p(xVar.getLatitude(), xVar.getLongitude()), obj);
        }
        w0.a aVarE = w0.E();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            aVarE.f(entry.getKey(), entry.getValue());
        }
        com.disney.wdpro.facilityui.maps.provider.a mapProvider = getMapProvider();
        com.disney.wdpro.facilityui.maps.provider.a aVar = mapProvider instanceof com.disney.wdpro.facilityui.maps.provider.a ? mapProvider : null;
        if (aVar != null) {
            aVar.setFacilities(aVarE.e());
        }
        com.disney.wdpro.facilityui.maps.provider.b mapProvider2 = getMapProvider();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MapProviderExtensionsKt.moveFacilitiesIntoView(mapProvider2, contextRequireContext, getMapConfiguration(), linkedHashMap.values(), mapViewWrapper);
    }

    private final void setupRecyclerView() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.layoutManager = new MAStickyHeaderLinearLayoutManager(contextRequireContext, 0, false, 6, (DefaultConstructorMarker) null);
        RecyclerView recyclerView = getBinding().replacementOptionsRecyclerView;
        RecyclerView.q qVar = this.layoutManager;
        RecyclerView.h hVar = null;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView.setLayoutManager(qVar);
        this.adapter = new MAReplacementOptionsExperienceAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickySectionTitleDelegateAdapter()), TuplesKt.to(707, new MAReplacementExperienceDelegateAdapter(getImageLoader())), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter())}));
        RecyclerView recyclerView2 = getBinding().replacementOptionsRecyclerView;
        RecyclerView.h hVar2 = this.adapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            hVar = hVar2;
        }
        recyclerView2.setAdapter(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAReplacementOptionsViewModel viewModel_delegate$lambda$0(MAReplacementOptionsFragment mAReplacementOptionsFragment) {
        return (MAReplacementOptionsViewModel) v1.d(mAReplacementOptionsFragment, mAReplacementOptionsFragment.getViewModelFactory()).a(MAReplacementOptionsViewModel.class);
    }

    @NotNull
    public final BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> getBannerFactory$ma_detail_ui_release() {
        BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final ParkDestinationSpecificHandler getDestinationSpecificHandler$ma_detail_ui_release() {
        ParkDestinationSpecificHandler parkDestinationSpecificHandler = this.destinationSpecificHandler;
        if (parkDestinationSpecificHandler != null) {
            return parkDestinationSpecificHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationSpecificHandler");
        return null;
    }

    @NotNull
    public final MagicAccessDynamicData<MADetailCMSDocument> getDynamicData() {
        MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData = this.dynamicData;
        if (magicAccessDynamicData != null) {
            return magicAccessDynamicData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dynamicData");
        return null;
    }

    @NotNull
    public final MAImageLoader getImageLoader() {
        MAImageLoader mAImageLoader = this.imageLoader;
        if (mAImageLoader != null) {
            return mAImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final r getMapConfiguration() {
        r rVar = this.mapConfiguration;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapConfiguration");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.maps.provider.b getMapProvider() {
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapProvider");
        return null;
    }

    @NotNull
    public final i getMapProviderDelegate() {
        i iVar = this.mapProviderDelegate;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapProviderDelegate");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<MAReplacementOptionsViewModel> getViewModelFactory() {
        MAViewModelFactory<MAReplacementOptionsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        View view;
        MADetailCMSCommon common;
        String mapAccessibility;
        Parcelable parcelable;
        super.onActivityCreated(savedInstanceState);
        injectDependencies();
        setMapProvider(getMapProviderDelegate().a());
        boolean z = getMapProvider() instanceof com.disney.wdpro.facilityui.maps.provider.e;
        this.parkIdToTabMap = getDestinationSpecificHandler$ma_detail_ui_release().getParkMap();
        androidx.fragment.app.r activity = getActivity();
        this.snowballHeader = activity != null ? (SnowballHeader) activity.findViewById(R.id.toolbar) : null;
        setupRecyclerView();
        if (z) {
            view = getBinding().mapUnavailableWrapper;
            view.setVisibility(0);
        } else {
            view = getBinding().mapWrapper;
        }
        Intrinsics.checkNotNull(view);
        getMapProvider().onCreate(savedInstanceState, view, this);
        getMapProvider().onResume();
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_CONFIG, Config.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_CONFIG);
                if (!(parcelable2 instanceof Config)) {
                    parcelable2 = null;
                }
                parcelable = (Config) parcelable2;
            }
            Config config = (Config) parcelable;
            if (config != null) {
                getViewModel().initFlow(config.getEntitlementParks());
            }
        }
        getViewModel().getState().observe(getViewLifecycleOwner(), new MAReplacementOptionsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.b
            public final Object invoke(Object obj) {
                return MAReplacementOptionsFragment.onActivityCreated$lambda$2(this.a, (MAReplacementOptionsViewModel.UiState) obj);
            }
        }));
        r0.n0(getBinding().mapClickInterceptor, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment.onActivityCreated.3
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) getDynamicData().getDocument();
        if (mADetailCMSDocument != null && (common = mADetailCMSDocument.getCommon()) != null && (mapAccessibility = common.getMapAccessibility()) != null) {
            getBinding().mapClickInterceptor.setContentDescription(mapAccessibility);
        }
        View view2 = getBinding().mapClickInterceptor;
        Intrinsics.checkNotNullExpressionValue(view2, "mapClickInterceptor");
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.c
            public final Object invoke() {
                return MAReplacementOptionsFragment.onActivityCreated$lambda$4(this.a);
            }
        }, 1, (Object) null);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MAReplacementOptionsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MAReplacementOptionsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentMaReplacementOptionsBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroy() {
        super.onDestroy();
        GoogleMapWrapperLayout googleMapWrapperLayout = getBinding().mapWrapper;
        getMapProvider().onDestroy();
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        GoogleMapWrapperLayout googleMapWrapperLayout = getBinding().mapWrapper;
        getMapProvider().onHiddenChanged(hidden);
    }

    public void onLowMemory() {
        super.onLowMemory();
        GoogleMapWrapperLayout googleMapWrapperLayout = getBinding().mapWrapper;
        getMapProvider().onLowMemory();
    }

    public void onPause() {
        super.onPause();
        GoogleMapWrapperLayout googleMapWrapperLayout = getBinding().mapWrapper;
        getMapProvider().onPause();
    }

    public void onResume() {
        super.onResume();
        GoogleMapWrapperLayout googleMapWrapperLayout = getBinding().mapWrapper;
        getMapProvider().onResume();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setBannerFactory$ma_detail_ui_release(@NotNull BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setDestinationSpecificHandler$ma_detail_ui_release(@NotNull ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        Intrinsics.checkNotNullParameter(parkDestinationSpecificHandler, "<set-?>");
        this.destinationSpecificHandler = parkDestinationSpecificHandler;
    }

    public final void setDynamicData(@NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "<set-?>");
        this.dynamicData = magicAccessDynamicData;
    }

    public final void setImageLoader(@NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "<set-?>");
        this.imageLoader = mAImageLoader;
    }

    public final void setMapConfiguration(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<set-?>");
        this.mapConfiguration = rVar;
    }

    public final void setMapProvider(@NotNull com.disney.wdpro.facilityui.maps.provider.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.mapProvider = bVar;
    }

    public final void setMapProviderDelegate(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<set-?>");
        this.mapProviderDelegate = iVar;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<MAReplacementOptionsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
