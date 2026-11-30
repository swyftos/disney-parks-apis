package com.disney.wdpro.hawkeye.ui.hub.manage.media.simple;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.HawkeyePageTransformerConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewPagerExtensions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import jx.HawkeyeDateAddedUIModel;
import jx.HawkeyeDefaultMedia;
import jx.HawkeyeManageViewGuestSelection;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0097\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0098\u0001\u0099\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$*\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b%\u0010&J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0006J\u000f\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0006R,\u00107\u001a\f\u0012\u0004\u0012\u00020\u0015\u0012\u0002\b\u0003068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001b0S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0089\u0001\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R!\u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R!\u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0086\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Lix/b;", "simpleMediaType", "", "T0", "(Lix/b;)V", "initViews", "", "mediaNameAccessibility", "U0", "(Ljava/lang/String;)V", "Lvs/a;", "action", "a1", "(Lvs/a;)V", "Lix/a;", "mediaModel", "x0", "(Lix/a;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "C0", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Q0", "v0", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;", "state", "R0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m$b;)V", "Lcv/b;", "c1", "(Lix/b;)Lcv/b;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStop", "onDestroyView", "Landroidx/recyclerview/widget/r;", "adapter", "Landroidx/recyclerview/widget/r;", "z0", "()Landroidx/recyclerview/widget/r;", "setAdapter$hawkeye_ui_release", "(Landroidx/recyclerview/widget/r;)V", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "pageTransformerFactory", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "K0", "()Lcom/disney/wdpro/hawkeye/ui/common/c;", "setPageTransformerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/common/c;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "L0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "D0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lbv/a;", "loaderConfigurationProvider", "Lbv/a;", "E0", "()Lbv/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lbv/a;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "P0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/l;", "manageUiModelToManageDetailSectionAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/l;", "F0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/l;", "setManageUiModelToManageDetailSectionAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/l;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", "pageTransformerConfiguration", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", "G0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", "setPageTransformerConfiguration$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "y0", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "B0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lix/b;", "", "noMediaDrawable", "Ljava/lang/Integer;", "Ljv/j;", "binding", "Ljv/j;", "viewModel$delegate", "Lkotlin/Lazy;", "O0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/m;", "viewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel$delegate", "M0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig$delegate", "A0", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig", "", "shouldSelectFirstMedia", "Z", "Companion", "ManageSimpleMediaFragmentParams", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeManageSimpleMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageSimpleMediaFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,488:1\n1#2:489\n10#3,3:490\n13#3:494\n10#4:493\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageSimpleMediaFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment\n*L\n129#1:490,3\n129#1:494\n129#1:493\n*E\n"})
public final class HawkeyeManageSimpleMediaFragment extends Fragment implements MATextViewExtensions, MAViewPagerExtensions, MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String MEDIA_NAME_ACCESSIBILITY = "MEDIA_NAME_ACCESSIBILITY";

    @NotNull
    private static final String MEDIA_TYPE_ARG = "MEDIA_TYPE_ARG";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;

    @Inject
    public androidx.recyclerview.widget.r<ix.a, ?> adapter;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.j binding;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public bv.a<MALoaderLayout.Config> loaderConfigurationProvider;

    @Inject
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.l manageUiModelToManageDetailSectionAdapter;

    @Nullable
    private Integer noMediaDrawable;

    @Inject
    public HawkeyePageTransformerConfiguration pageTransformerConfiguration;

    @Inject
    public com.disney.wdpro.hawkeye.ui.common.c pageTransformerFactory;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Nullable
    private ix.b simpleMediaType;

    @Inject
    public MAViewModelFactory<m> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.e
        public final Object invoke() {
            return HawkeyeManageSimpleMediaFragment.d1(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.f
        public final Object invoke() {
            return HawkeyeManageSimpleMediaFragment.b1(this.a);
        }
    });

    /* JADX INFO: renamed from: assetViewConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assetViewConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.g
        public final Object invoke() {
            return HawkeyeManageSimpleMediaFragment.u0(this.a);
        }
    });
    private boolean shouldSelectFirstMedia = true;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment$ManageSimpleMediaFragmentParams;", "Landroid/os/Parcelable;", "Lix/b;", uy.c.MEDIA_TYPE, "", "mediaNameAccessibility", "<init>", "(Lix/b;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lix/b;", "b", "()Lix/b;", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageSimpleMediaFragmentParams implements Parcelable {

        @NotNull
        private final String mediaNameAccessibility;

        @NotNull
        private final ix.b mediaType;

        @NotNull
        public static final Parcelable.Creator<ManageSimpleMediaFragmentParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ManageSimpleMediaFragmentParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ManageSimpleMediaFragmentParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ManageSimpleMediaFragmentParams(ix.b.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManageSimpleMediaFragmentParams[] newArray(int i) {
                return new ManageSimpleMediaFragmentParams[i];
            }
        }

        public ManageSimpleMediaFragmentParams(@NotNull ix.b bVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(bVar, uy.c.MEDIA_TYPE);
            Intrinsics.checkNotNullParameter(str, "mediaNameAccessibility");
            this.mediaType = bVar;
            this.mediaNameAccessibility = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMediaNameAccessibility() {
            return this.mediaNameAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ix.b getMediaType() {
            return this.mediaType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageSimpleMediaFragmentParams)) {
                return false;
            }
            ManageSimpleMediaFragmentParams manageSimpleMediaFragmentParams = (ManageSimpleMediaFragmentParams) other;
            return this.mediaType == manageSimpleMediaFragmentParams.mediaType && Intrinsics.areEqual(this.mediaNameAccessibility, manageSimpleMediaFragmentParams.mediaNameAccessibility);
        }

        public int hashCode() {
            return (this.mediaType.hashCode() * 31) + this.mediaNameAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageSimpleMediaFragmentParams(mediaType=" + this.mediaType + ", mediaNameAccessibility=" + this.mediaNameAccessibility + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mediaType.name());
            dest.writeString(this.mediaNameAccessibility);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.HawkeyeManageSimpleMediaFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment$ManageSimpleMediaFragmentParams;", "params", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment$ManageSimpleMediaFragmentParams;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment;", "", HawkeyeManageSimpleMediaFragment.MEDIA_TYPE_ARG, "Ljava/lang/String;", HawkeyeManageSimpleMediaFragment.MEDIA_NAME_ACCESSIBILITY, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeManageSimpleMediaFragment a(@NotNull ManageSimpleMediaFragmentParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment = new HawkeyeManageSimpleMediaFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(HawkeyeManageSimpleMediaFragment.MEDIA_TYPE_ARG, params.getMediaType().ordinal());
            bundle.putString(HawkeyeManageSimpleMediaFragment.MEDIA_NAME_ACCESSIBILITY, params.getMediaNameAccessibility());
            hawkeyeManageSimpleMediaFragment.setArguments(bundle);
            return hawkeyeManageSimpleMediaFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ix.b.values().length];
            try {
                iArr[ix.b.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ix.b.ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ix.b.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[vs.a.values().length];
            try {
                iArr2[vs.a.ACTIVATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[vs.a.DEACTIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[vs.a.LOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[vs.a.RECOVERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment$c", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "onPageSelected", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ViewPager2.i {
        c() {
        }

        public void onPageSelected(int position) {
            super.onPageSelected(position);
            HawkeyeManageSimpleMediaFragment.this.O0().j0(position);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final MAAssetView.MAAssetViewConfig A0() {
        return (MAAssetView.MAAssetViewConfig) this.assetViewConfig.getValue();
    }

    private final MALoaderLayout.Config C0(TextWithAccessibility loaderText) {
        return new MALoaderLayout.Config(D0(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(tu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), L0(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, new MAPadding((MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null), (String) null, 40, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, Integer.valueOf(tu.q.HawkeyeMbpConnectionLoaderText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(8.0f), MALoaderLayout.DescriptionPosition.BELOW_LOADER, (MALoaderLayout.ElapsedTimeMessage) null, 8, (DefaultConstructorMarker) null));
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.l M0() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m O0() {
        return (m) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void Q0(ix.a mediaModel) throws NoWhenBranchMatchedException {
        CharSequence text;
        String accessibilityText;
        jv.j jVar = this.binding;
        if (jVar != null) {
            TextView textView = jVar.mediaNameTv;
            Intrinsics.checkNotNullExpressionValue(textView, "mediaNameTv");
            setTextAndContentDescription(textView, mediaModel.getMediaName());
            TextView textView2 = jVar.mediaIdTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "mediaIdTv");
            setTextAndContentDescription(textView2, mediaModel.getId());
            jVar.itemPositionIndicatorTv.setText(mediaModel.getMediaPosition().getText());
            TextView textView3 = jVar.mediaAddedDateTv;
            HawkeyeDateAddedUIModel addedDate = mediaModel.getAddedDate();
            String str = "";
            if (addedDate == null || (text = addedDate.getText()) == null) {
                text = "";
            }
            textView3.setText(text);
            TextView textView4 = jVar.mediaAddedDateTv;
            HawkeyeDateAddedUIModel addedDate2 = mediaModel.getAddedDate();
            if (addedDate2 != null && (accessibilityText = addedDate2.getAccessibilityText()) != null) {
                str = accessibilityText;
            }
            textView4.setContentDescription(str);
            x0(mediaModel);
            jVar.linkMediaBtn.setVisibility(mediaModel.getIsMediaLinkable() ? 0 : 4);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void R0(m.b state) throws NoWhenBranchMatchedException {
        jv.j jVar;
        MALoaderLayout mALoaderLayout;
        jv.j jVar2;
        MAHyperionButton mAHyperionButton;
        jv.j jVar3 = this.binding;
        if (jVar3 != null) {
            if (state instanceof m.b.HasMedia) {
                m.b.HasMedia hasMedia = (m.b.HasMedia) state;
                if (hasMedia.getLinkMore() != null && (jVar2 = this.binding) != null && (mAHyperionButton = jVar2.linkMediaBtn) != null) {
                    mAHyperionButton.configure(vu.a.a(hasMedia.getLinkMore().getText(), hasMedia.getLinkMore().getIcon(), L0(), D0()));
                }
                z0().submitList(hasMedia.b());
                v0();
                jVar3.mediaViewPager.m(hasMedia.getPositionToSelect(), true);
                ix.a aVar = hasMedia.b().get(hasMedia.getPositionToSelect());
                jVar3.itemPositionIndicatorTv.setText(aVar.getMediaPosition().getText());
                Q0(aVar);
            } else if (state instanceof m.b.UpdateMedia) {
                m.b.UpdateMedia updateMedia = (m.b.UpdateMedia) state;
                z0().submitList(updateMedia.a());
                Q0(updateMedia.a().get(updateMedia.getPosition()));
                a1(updateMedia.getUpdatedaction());
            } else {
                if (state instanceof m.b.LoadingDetails) {
                    m.b.LoadingDetails loadingDetails = (m.b.LoadingDetails) state;
                    if (loadingDetails.getIsMediaLinkable()) {
                        jVar3.constraintLayoutWithStates.setState(tu.l.loadingBandDetails, 0, 0);
                    } else {
                        jVar3.constraintLayoutWithStates.setState(tu.l.loadingNoLinkDetails, 0, 0);
                    }
                    jVar3.connectToMediaLoader.setConfiguration(C0(loadingDetails.getLoaderText()));
                    MALoaderLayout mALoaderLayout2 = jVar3.connectToMediaLoader;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "connectToMediaLoader");
                    announceForAccessibilityIfScreenReaderOn(mALoaderLayout2, loadingDetails.getLoaderText().getAccessibilityText());
                } else if (state instanceof m.b.Loading) {
                    m.b.Loading loading = (m.b.Loading) state;
                    jVar3.loaderLayout.setConfiguration((MALoaderLayout.Config) E0().a(loading.getLoaderText()));
                    jVar3.loaderLayout.setVisibility(0);
                    jVar3.constraintLayoutWithStates.setState(tu.l.loading, -1, -2);
                    if (isResumed() && (jVar = this.binding) != null && (mALoaderLayout = jVar.loaderLayout) != null) {
                        announceForAccessibilityIfScreenReaderOn(mALoaderLayout, loading.getLoaderText().getAccessibilityText());
                    }
                } else if (state instanceof m.b.NoMedia) {
                    jVar3.constraintLayoutWithStates.setState(tu.l.empty, 0, 0);
                    m.b.NoMedia noMedia = (m.b.NoMedia) state;
                    jVar3.linkMediaBtn.configure(vu.a.a(noMedia.getLinkMoreText(), noMedia.getLinkMoreIcon(), L0(), D0()));
                    z0().submitList((List) null);
                    TextView textView = jVar3.noMediaTv;
                    Intrinsics.checkNotNullExpressionValue(textView, "noMediaTv");
                    setTextAndContentDescription(textView, noMedia.getLinkMediaMessage());
                    MAAssetView mAAssetView = jVar3.emptyMediaIcon;
                    Integer num = this.noMediaDrawable;
                    mAAssetView.setBackground(num != null ? l4.h.f(getResources(), num.intValue(), requireContext().getTheme()) : null);
                    jVar3.emptyMediaIcon.setContentDescription(noMedia.getNoMediaAssetAccessibility());
                } else if (Intrinsics.areEqual(state, m.b.i.INSTANCE)) {
                    jVar3.loaderLayout.setVisibility(8);
                    Toast.makeText(getContext(), "Wrong Content Error!", 1).show();
                } else if (state instanceof m.b.HideView) {
                    View view = getView();
                    if (view != null) {
                        view.setVisibility(((m.b.HideView) state).getHide() ? 8 : 0);
                    }
                } else if (state instanceof m.b.GeneralError) {
                    jVar3.loaderLayout.setVisibility(8);
                    if (((m.b.GeneralError) state).getShowBanner()) {
                        MABannerFactory mABannerFactoryB0 = B0();
                        String string = getString(tu.p.hawkeye_default_general_error);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        mABannerFactoryB0.showBanner(new MABannerConfig(string, (String) null, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.i
                            public final Object invoke(Object obj) {
                                return HawkeyeManageSimpleMediaFragment.S0(this.a, (MABannerAction) obj);
                            }
                        }), (Throwable) null, 10, (DefaultConstructorMarker) null));
                    }
                } else {
                    if (!(state instanceof m.b.ProductFetchError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m.b.ProductFetchError productFetchError = (m.b.ProductFetchError) state;
                    B0().showBanner(new MABannerConfig(productFetchError.getMessage(), productFetchError.getTitle(), new MABannerConfig.CtaConfig(true, productFetchError.a()), (Throwable) null, 8, (DefaultConstructorMarker) null));
                    M0().A(new com.disney.wdpro.hawkeye.ui.hub.manage.l.b.ErrorWhenObtaining(c1(this.simpleMediaType), productFetchError.getEmptyScreenError().c(), productFetchError.getEmptyScreenError().d()));
                }
            }
        }
        M0().z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit S0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MABannerAction mABannerAction) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            hawkeyeManageSimpleMediaFragment.O0().m0();
        } else if (!(mABannerAction instanceof MABannerAction.Dismiss)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private final void T0(ix.b simpleMediaType) {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        gx.r.a aVarE = activity.w0().e();
        androidx.appcompat.app.d activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        aVarE.c(new gx.h(simpleMediaType, activity2, getViewLifecycleOwner().getLifecycle())).a(new gx.s(simpleMediaType)).b(new gx.a(simpleMediaType)).build().a(this);
    }

    private final void U0(final String mediaNameAccessibility) {
        O0().Z().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.a
            public final Object invoke(Object obj) {
                return HawkeyeManageSimpleMediaFragment.V0(this.a, (m.b) obj);
            }
        }));
        O0().Y().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.b
            public final Object invoke(Object obj) {
                return HawkeyeManageSimpleMediaFragment.W0(this.a, (ix.a) obj);
            }
        }));
        M0().r().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.c
            public final Object invoke(Object obj) {
                return HawkeyeManageSimpleMediaFragment.X0(this.a, mediaNameAccessibility, (HawkeyeManageViewGuestSelection) obj);
            }
        }));
        M0().v().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.d
            public final Object invoke(Object obj) {
                return HawkeyeManageSimpleMediaFragment.Y0(this.a, (cv.b) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit V0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, m.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(bVar);
        hawkeyeManageSimpleMediaFragment.R0(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit W0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, ix.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        hawkeyeManageSimpleMediaFragment.Q0(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, String str, HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        String vid;
        m mVarO0 = hawkeyeManageSimpleMediaFragment.O0();
        HawkeyeHubGuest guest = hawkeyeManageViewGuestSelection.getGuest();
        ix.b bVar = hawkeyeManageSimpleMediaFragment.simpleMediaType;
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = new HawkeyeSettingsModalAnalyticsData(hawkeyeManageSimpleMediaFragment.M0().getNumberOfUsers(), hawkeyeManageSimpleMediaFragment.M0().getPositionOfUser(), null, 4, null);
        HawkeyeDefaultMedia defaultMedia = hawkeyeManageViewGuestSelection.getDefaultMedia();
        if (defaultMedia == null || (vid = defaultMedia.getVid()) == null) {
            vid = "";
        }
        mVarO0.b0(guest, str, bVar, hawkeyeSettingsModalAnalyticsData, vid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Y0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, cv.b bVar) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
        hawkeyeManageSimpleMediaFragment.O0().W(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment) {
        hawkeyeManageSimpleMediaFragment.O0().f0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void a1(vs.a action) throws NoWhenBranchMatchedException {
        if (y0().isScreenReaderOn()) {
            int i = b.$EnumSwitchMapping$1[action.ordinal()];
            HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = null;
            if (i == 1) {
                jv.j jVar = this.binding;
                if (jVar != null) {
                    hawkeyeManageDetailsSectionView = jVar.mediaActivationOrLostStatusSection;
                }
            } else if (i == 2) {
                jv.j jVar2 = this.binding;
                if (jVar2 != null) {
                    hawkeyeManageDetailsSectionView = jVar2.mediaActivationOrLostStatusSection;
                }
            } else if (i == 3) {
                jv.j jVar3 = this.binding;
                if (jVar3 != null) {
                    hawkeyeManageDetailsSectionView = jVar3.mediaActivationOrLostStatusSection;
                }
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                jv.j jVar4 = this.binding;
                if (jVar4 != null) {
                    hawkeyeManageDetailsSectionView = jVar4.mediaActivationOrLostStatusSection;
                }
            }
            if (hawkeyeManageDetailsSectionView != null) {
                hawkeyeManageDetailsSectionView.setAccessibilityFocusOnCta(y0());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.l b1(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) v1.c(hawkeyeManageSimpleMediaFragment.requireParentFragment()).a(com.disney.wdpro.hawkeye.ui.hub.manage.l.class);
    }

    private final cv.b c1(ix.b bVar) {
        int i = bVar == null ? -1 : b.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            return cv.b.MAGIC_BANDS;
        }
        if (i != 2) {
            return i != 3 ? cv.b.MAGIC_BAND_PLUS : cv.b.MEP;
        }
        return cv.b.MATCHED_ADMISSION;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d1(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment) {
        return (m) v1.d(hawkeyeManageSimpleMediaFragment, hawkeyeManageSimpleMediaFragment.P0()).a(m.class);
    }

    private final void initViews() {
        jv.j jVar = this.binding;
        if (jVar != null) {
            jVar.emptyMediaIcon.configure(A0());
            jVar.constraintLayoutWithStates.loadLayoutDescription(tu.r.hawkeye_constraint_layout_states_simple_media);
            jVar.mediaViewPager.setAdapter(z0());
            jVar.mediaViewPager.setClipChildren(false);
            jVar.mediaViewPager.setClipToPadding(false);
            TextView textView = jVar.mediaNameTv;
            Intrinsics.checkNotNullExpressionValue(textView, "mediaNameTv");
            setMAAccessibilityHeading(textView, true);
            MAHyperionButton mAHyperionButton = jVar.linkMediaBtn;
            mAHyperionButton.setPadding(mAHyperionButton.getPaddingLeft(), 0, jVar.linkMediaBtn.getPaddingRight(), 0);
            MAHyperionButton mAHyperionButton2 = jVar.linkMediaBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton2, "linkMediaBtn");
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton2, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.h
                public final Object invoke() {
                    return HawkeyeManageSimpleMediaFragment.Z0(this.a);
                }
            }, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAAssetView.MAAssetViewConfig u0(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment) {
        return new MAAssetView.MAAssetViewConfig(hawkeyeManageSimpleMediaFragment.L0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null);
    }

    private final void v0() {
        final jv.j jVar = this.binding;
        if (jVar != null) {
            jVar.mediaViewPager.j(new c());
            jVar.mediaViewPager.setOffscreenPageLimit(2);
            View childAt = jVar.mediaViewPager.getChildAt(0);
            if (childAt != null) {
                childAt.setOverScrollMode(2);
            }
            jVar.mediaViewPager.setPageTransformer(K0().b(G0()));
            ViewPager2 viewPager2 = jVar.mediaViewPager;
            Intrinsics.checkNotNullExpressionValue(viewPager2, "mediaViewPager");
            View view = jVar.mediaListBackground;
            Intrinsics.checkNotNullExpressionValue(view, "mediaListBackground");
            receiveFakeDragsFrom(viewPager2, view);
            ViewPager2 viewPager3 = jVar.mediaViewPager;
            Intrinsics.checkNotNullExpressionValue(viewPager3, "mediaViewPager");
            com.disney.wdpro.hawkeye.ui.common.i.b(viewPager3, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.j
                public final Object invoke(Object obj) {
                    return HawkeyeManageSimpleMediaFragment.w0(jVar, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(jv.j jVar, boolean z) {
        if (z) {
            ViewPager2 viewPager2 = jVar.mediaViewPager;
            viewPager2.m(viewPager2.getCurrentItem() + 1, true);
        } else {
            ViewPager2 viewPager3 = jVar.mediaViewPager;
            viewPager3.m(viewPager3.getCurrentItem() - 1, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void x0(ix.a mediaModel) throws NoWhenBranchMatchedException {
        jv.j jVar = this.binding;
        if (jVar != null) {
            if (mediaModel instanceof ix.a.HawkeyeSimpleMediaActive) {
                jVar.constraintLayoutWithStates.setState(tu.l.mediaLoadedActivated, 0, 0);
                ix.a.HawkeyeSimpleMediaActive hawkeyeSimpleMediaActive = (ix.a.HawkeyeSimpleMediaActive) mediaModel;
                if (hawkeyeSimpleMediaActive.getReportLost() != null) {
                    jVar.mediaActivationOrLostStatusSection.setUpView(F0().a(hawkeyeSimpleMediaActive.getReportLost()));
                } else {
                    jVar.mediaActivationOrLostStatusSection.setVisibility(8);
                }
            } else if (mediaModel instanceof ix.a.HawkeyeSimpleMediaInactive) {
                jVar.constraintLayoutWithStates.setState(tu.l.mediaLoadedDeactivated, 0, 0);
                ix.a.HawkeyeSimpleMediaInactive hawkeyeSimpleMediaInactive = (ix.a.HawkeyeSimpleMediaInactive) mediaModel;
                if (hawkeyeSimpleMediaInactive.getActivateBand() != null) {
                    jVar.mediaActivationOrLostStatusSection.setUpView(F0().a(hawkeyeSimpleMediaInactive.getActivateBand()));
                    jVar.divider1.setVisibility(0);
                } else {
                    jVar.mediaActivationOrLostStatusSection.setVisibility(8);
                    jVar.divider1.setVisibility(8);
                }
            } else {
                if (!(mediaModel instanceof ix.a.HawkeyeSimpleMediaLost)) {
                    throw new NoWhenBranchMatchedException();
                }
                jVar.constraintLayoutWithStates.setState(tu.l.mediaLoadedActivated, 0, 0);
                jx.c activateBand = ((ix.a.HawkeyeSimpleMediaLost) mediaModel).getActivateBand();
                if (activateBand != null) {
                    jVar.mediaActivationOrLostStatusSection.setUpView(F0().a(activateBand));
                }
            }
        }
        M0().z();
    }

    @NotNull
    public final MABannerFactory B0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> D0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final bv.a<MALoaderLayout.Config> E0() {
        bv.a<MALoaderLayout.Config> aVar = this.loaderConfigurationProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfigurationProvider");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.l F0() {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.l lVar = this.manageUiModelToManageDetailSectionAdapter;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("manageUiModelToManageDetailSectionAdapter");
        return null;
    }

    @NotNull
    public final HawkeyePageTransformerConfiguration G0() {
        HawkeyePageTransformerConfiguration hawkeyePageTransformerConfiguration = this.pageTransformerConfiguration;
        if (hawkeyePageTransformerConfiguration != null) {
            return hawkeyePageTransformerConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformerConfiguration");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.common.c K0() {
        com.disney.wdpro.hawkeye.ui.common.c cVar = this.pageTransformerFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformerFactory");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory L0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<m> P0() {
        MAViewModelFactory<m> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeManageSimpleMediaFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeManageSimpleMediaFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.j jVarC = jv.j.c(inflater, container, false);
        this.binding = jVarC;
        ScrollView scrollViewB = jVarC != null ? jVarC.b() : null;
        TraceMachine.exitMethod();
        return scrollViewB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onResume() {
        ViewPager2 viewPager2;
        super.onResume();
        if (this.shouldSelectFirstMedia) {
            jv.j jVar = this.binding;
            if (jVar != null && (viewPager2 = jVar.mediaViewPager) != null) {
                viewPager2.setCurrentItem(0);
            }
            O0().o0();
        }
        this.shouldSelectFirstMedia = true;
    }

    protected void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
        this.shouldSelectFirstMedia = false;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.simpleMediaType = ix.b.values()[arguments.getInt(MEDIA_TYPE_ARG)];
            String string = arguments.getString(MEDIA_NAME_ACCESSIBILITY);
            if (string == null) {
                string = "";
            }
            ix.b bVar = this.simpleMediaType;
            if (bVar != null) {
                T0(bVar);
                initViews();
                U0(string);
                int i = b.$EnumSwitchMapping$0[bVar.ordinal()];
                if (i != 1) {
                    numValueOf = i != 2 ? null : Integer.valueOf(tu.j.no_admission_card);
                } else {
                    numValueOf = Integer.valueOf(tu.j.no_magic_band);
                }
                this.noMediaDrawable = numValueOf;
            }
        }
    }

    @NotNull
    public final MAAccessibilityManager y0() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final androidx.recyclerview.widget.r<ix.a, ?> z0() {
        androidx.recyclerview.widget.r<ix.a, ?> rVar = this.adapter;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }
}
