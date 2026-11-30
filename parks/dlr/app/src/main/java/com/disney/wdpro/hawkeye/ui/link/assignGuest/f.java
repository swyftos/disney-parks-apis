package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAEndItemOffsetDecorator;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gu.o;
import gu.p;
import gu.q;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001{B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u00100J)\u00106\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000104H\u0017¢\u0006\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010R\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bR\u0010=\u001a\u0004\bS\u0010?\"\u0004\bT\u0010AR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010 R\u001b\u0010y\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/f;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lgu/f;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/content/Context;", "context", "", "j0", "(Landroid/content/Context;)V", "Landroidx/appcompat/app/d;", "activity", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "initViewModel", "initViews", "", "isImportant", "o0", "(Z)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;", "state", "i0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i$a;)V", "", "id", "n0", "(Ljava/lang/String;)Ljava/lang/String;", "Lwq/e;", "textWithIcon", "Z", "(Lwq/e;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onBackPressed", "()Z", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ltx/a;", "recyclerViewAdapter", "Ltx/a;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "g0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRenderersFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "h0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "e0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "rendererFactory", "f0", "setRendererFactory$hawkeye_ui_release", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "getAccessibilityManager", "()Landroid/view/accessibility/AccessibilityManager;", "setAccessibilityManager", "(Landroid/view/accessibility/AccessibilityManager;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "c0", "()Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "setCrossFadeAnimator", "(Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "Lwu/b;", "binding", "Lwu/b;", "isResortFlowComplete", "assignGuestViewModel$delegate", "Lkotlin/Lazy;", "a0", "()Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/i;", "assignGuestViewModel", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAssignGuestFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignGuestFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,416:1\n257#2,2:417\n257#2,2:419\n257#2,2:421\n257#2,2:423\n257#2,2:425\n257#2,2:427\n257#2,2:429\n257#2,2:431\n257#2,2:433\n257#2,2:435\n257#2,2:437\n257#2,2:439\n257#2,2:441\n257#2,2:443\n257#2,2:445\n257#2,2:447\n257#2,2:449\n257#2,2:451\n257#2,2:453\n257#2,2:455\n257#2,2:457\n257#2,2:459\n257#2,2:461\n257#2,2:463\n257#2,2:465\n257#2,2:467\n257#2,2:469\n257#2,2:471\n257#2,2:473\n257#2,2:475\n257#2,2:477\n257#2,2:479\n10#3,3:481\n13#3:485\n10#4:484\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignGuestFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestFragment\n*L\n231#1:417,2\n233#1:419,2\n234#1:421,2\n235#1:423,2\n236#1:425,2\n237#1:427,2\n238#1:429,2\n239#1:431,2\n242#1:433,2\n244#1:435,2\n245#1:437,2\n246#1:439,2\n247#1:441,2\n248#1:443,2\n249#1:445,2\n250#1:447,2\n290#1:449,2\n292#1:451,2\n293#1:453,2\n294#1:455,2\n295#1:457,2\n296#1:459,2\n297#1:461,2\n322#1:463,2\n327#1:465,2\n335#1:467,2\n345#1:469,2\n349#1:471,2\n352#1:473,2\n355#1:475,2\n357#1:477,2\n358#1:479,2\n120#1:481,3\n120#1:485\n120#1:484\n*E\n"})
public final class f extends Fragment implements MATextViewExtensions, gu.f, MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String ASSIGN_GUEST_PARAMS_ARG = "ASSIGN_GUEST_PARAMS_ARG";

    @NotNull
    private static final String CHARACTER_ID = "characterId";

    @NotNull
    private static final String DISPLAY_NAME = "displayName";
    private static final int FNF_REQUEST_CODE = 10000;
    public Trace _nr_trace;

    @Inject
    public AccessibilityManager accessibilityManager;

    /* JADX INFO: renamed from: assignGuestViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assignGuestViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.e
        public final Object invoke() {
            return f.X(this.a);
        }
    });

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private wu.b binding;

    @Inject
    public MACrossFadeAnimator crossFadeAnimator;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAHeaderHelper headerHelper;
    private boolean isResortFlowComplete;
    private tx.a recyclerViewAdapter;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAAssetTypeRendererFactory renderersFactory;

    @Inject
    public MAViewModelFactory<i> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/f$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;", "assignGuestParams", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "FNF_REQUEST_CODE", "I", "", f.ASSIGN_GUEST_PARAMS_ARG, "Ljava/lang/String;", "CHARACTER_ID", "DISPLAY_NAME", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull HawkeyeAssignGuestActivity.AssignGuestParams assignGuestParams) {
            Intrinsics.checkNotNullParameter(assignGuestParams, "assignGuestParams");
            f fVar = new f();
            Bundle bundle = new Bundle();
            bundle.putParcelable(f.ASSIGN_GUEST_PARAMS_ARG, assignGuestParams);
            fVar.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(fVar).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/link/assignGuest/f$b", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", "", "id", "", "onMessageClicked", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements MADisplayMessageDelegateAdapter.Listener {
        b() {
        }

        public void onMessageClicked(int id) {
            f.this.a0().c0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestFragment$initViewModel$1$2", f = "HawkeyeAssignGuestFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<MABannerConfig, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MABannerConfig mABannerConfig, Continuation<? super Unit> continuation) {
            return create(mABannerConfig, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = f.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            MABannerConfig mABannerConfig = (MABannerConfig) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f.this.b0().showBanner(mABannerConfig);
            return Unit.INSTANCE;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final i X(f fVar) {
        return (i) v1.d(fVar, fVar.h0()).a(i.class);
    }

    private final void Z(wq.e textWithIcon) {
        MAIconWithTextCompoundView mAIconWithTextCompoundView;
        MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(18.0f);
        wu.b bVar = this.binding;
        if (bVar == null || (mAIconWithTextCompoundView = bVar.assignToGuestCompleteCompoundView) == null) {
            return;
        }
        mAIconWithTextCompoundView.configure(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(textWithIcon.d(), Integer.valueOf(q.HawkeyeAssignToGuestCompleteStyle), new MATextStyleConfig.PaddingConfig(e0(), new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(13.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(f0(), e0(), new MASize(mADimensionInDp, mADimensionInDp), textWithIcon.c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i a0() {
        return (i) this.assignGuestViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i0(i.a state) throws NoWhenBranchMatchedException {
        wu.b bVar;
        wu.q qVar;
        MAAssetView mAAssetView;
        wu.b bVar2 = this.binding;
        if (bVar2 != null) {
            if (state instanceof i.a.e) {
                MALoaderLayout mALoaderLayout = bVar2.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "loaderLayout");
                mALoaderLayout.setVisibility(8);
                CollapsingToolbarLayout collapsingToolbarLayout = bVar2.toolbarLayout;
                Intrinsics.checkNotNullExpressionValue(collapsingToolbarLayout, "toolbarLayout");
                collapsingToolbarLayout.setVisibility(0);
                TextView textView = bVar2.assignGuestDescriptionTextView;
                Intrinsics.checkNotNullExpressionValue(textView, "assignGuestDescriptionTextView");
                textView.setVisibility(0);
                TextView textView2 = bVar2.assignGuestHeaderTextView;
                Intrinsics.checkNotNullExpressionValue(textView2, "assignGuestHeaderTextView");
                textView2.setVisibility(0);
                RecyclerView recyclerView = bVar2.guestListRecyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "guestListRecyclerView");
                recyclerView.setVisibility(0);
                FrameLayout frameLayout = bVar2.continueButtonContainer;
                Intrinsics.checkNotNullExpressionValue(frameLayout, "continueButtonContainer");
                frameLayout.setVisibility(0);
                MAAssetView mAAssetView2 = bVar2.hawkeyeSectionHeaderAssignGuest.magicBandPlusAssetView;
                Intrinsics.checkNotNullExpressionValue(mAAssetView2, "magicBandPlusAssetView");
                mAAssetView2.setVisibility(0);
                MAIconWithTextCompoundView mAIconWithTextCompoundView = bVar2.assignToGuestCompleteCompoundView;
                Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "assignToGuestCompleteCompoundView");
                mAIconWithTextCompoundView.setVisibility(8);
                return;
            }
            if (state instanceof i.a.Loading) {
                MALoaderLayout mALoaderLayout2 = bVar2.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "loaderLayout");
                mALoaderLayout2.setVisibility(0);
                CollapsingToolbarLayout collapsingToolbarLayout2 = bVar2.toolbarLayout;
                Intrinsics.checkNotNullExpressionValue(collapsingToolbarLayout2, "toolbarLayout");
                collapsingToolbarLayout2.setVisibility(8);
                TextView textView3 = bVar2.assignGuestDescriptionTextView;
                Intrinsics.checkNotNullExpressionValue(textView3, "assignGuestDescriptionTextView");
                textView3.setVisibility(8);
                TextView textView4 = bVar2.assignGuestHeaderTextView;
                Intrinsics.checkNotNullExpressionValue(textView4, "assignGuestHeaderTextView");
                textView4.setVisibility(8);
                RecyclerView recyclerView2 = bVar2.guestListRecyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView2, "guestListRecyclerView");
                recyclerView2.setVisibility(8);
                FrameLayout frameLayout2 = bVar2.continueButtonContainer;
                Intrinsics.checkNotNullExpressionValue(frameLayout2, "continueButtonContainer");
                frameLayout2.setVisibility(8);
                MAAssetView mAAssetView3 = bVar2.hawkeyeSectionHeaderAssignGuest.magicBandPlusAssetView;
                Intrinsics.checkNotNullExpressionValue(mAAssetView3, "magicBandPlusAssetView");
                mAAssetView3.setVisibility(8);
                MAIconWithTextCompoundView mAIconWithTextCompoundView2 = bVar2.assignToGuestCompleteCompoundView;
                Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView2, "assignToGuestCompleteCompoundView");
                mAIconWithTextCompoundView2.setVisibility(8);
                bVar2.loaderLayout.setConfiguration(new MALoaderLayout.Config(e0(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), f0(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, new MAPadding((MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null), (String) null, 40, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(((i.a.Loading) state).getLoadingMessage(), Integer.valueOf(q.HawkeyeMbpConnectionLoaderText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(8.0f), MALoaderLayout.DescriptionPosition.BELOW_LOADER, (MALoaderLayout.ElapsedTimeMessage) null, 8, (DefaultConstructorMarker) null)));
                return;
            }
            if (state instanceof i.a.CompletionMessage) {
                if (this.isResortFlowComplete) {
                    return;
                }
                Z(((i.a.CompletionMessage) state).getTextWithIcon());
                MACrossFadeAnimator mACrossFadeAnimatorC0 = c0();
                MAIconWithTextCompoundView mAIconWithTextCompoundView3 = bVar2.assignToGuestCompleteCompoundView;
                Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView3, "assignToGuestCompleteCompoundView");
                MALoaderLayout mALoaderLayout3 = bVar2.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout3, "loaderLayout");
                MACrossFadeAnimator.crossFade$default(mACrossFadeAnimatorC0, mAIconWithTextCompoundView3, mALoaderLayout3, 0L, (Function0) null, 12, (Object) null);
                return;
            }
            if (state instanceof i.a.ResortResult) {
                Intent intent = new Intent(HawkeyeAssignGuestActivity.LINK_MB);
                i.a.ResortResult hVar = (i.a.ResortResult) state;
                if (hVar.a().isEmpty()) {
                    return;
                }
                intent.putExtra(CHARACTER_ID, hVar.a().get(0));
                intent.putExtra(DISPLAY_NAME, hVar.a().get(1));
                d6.a.b(bVar2.b().getContext()).d(intent);
                this.isResortFlowComplete = true;
                a0().h0();
                return;
            }
            if (!(state instanceof i.a.WithGuests)) {
                if (state instanceof i.a.GuestSelected) {
                    bVar2.continueBtn.setEnabled(true);
                    MAIconWithTextCompoundView mAIconWithTextCompoundView4 = bVar2.assignToGuestCompleteCompoundView;
                    Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView4, "assignToGuestCompleteCompoundView");
                    mAIconWithTextCompoundView4.setVisibility(8);
                    return;
                }
                if (state instanceof i.a.b) {
                    MABannerFactory mABannerFactoryB0 = b0();
                    String string = getString(p.hawkeye_default_general_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mABannerFactoryB0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
                    MAIconWithTextCompoundView mAIconWithTextCompoundView5 = bVar2.assignToGuestCompleteCompoundView;
                    Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView5, "assignToGuestCompleteCompoundView");
                    mAIconWithTextCompoundView5.setVisibility(8);
                    return;
                }
                if (state instanceof i.a.f) {
                    a aVarRequireActivity = requireActivity();
                    if (aVarRequireActivity != null) {
                        aVarRequireActivity.f();
                    }
                    MAIconWithTextCompoundView mAIconWithTextCompoundView6 = bVar2.assignToGuestCompleteCompoundView;
                    Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView6, "assignToGuestCompleteCompoundView");
                    mAIconWithTextCompoundView6.setVisibility(8);
                    return;
                }
                if (state instanceof i.a.g) {
                    MAIconWithTextCompoundView mAIconWithTextCompoundView7 = bVar2.assignToGuestCompleteCompoundView;
                    Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView7, "assignToGuestCompleteCompoundView");
                    mAIconWithTextCompoundView7.setVisibility(8);
                    return;
                } else {
                    if (!(state instanceof i.a.getGuestsServiceError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MALoaderLayout mALoaderLayout4 = bVar2.loaderLayout;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout4, "loaderLayout");
                    mALoaderLayout4.setVisibility(8);
                    getHeaderHelper().setTitle(((i.a.getGuestsServiceError) state).getScreenTitle());
                    CollapsingToolbarLayout collapsingToolbarLayout3 = bVar2.toolbarLayout;
                    Intrinsics.checkNotNullExpressionValue(collapsingToolbarLayout3, "toolbarLayout");
                    collapsingToolbarLayout3.setVisibility(0);
                    MAIconWithTextCompoundView mAIconWithTextCompoundView8 = bVar2.assignToGuestCompleteCompoundView;
                    Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView8, "assignToGuestCompleteCompoundView");
                    mAIconWithTextCompoundView8.setVisibility(8);
                    return;
                }
            }
            bVar2.b().setEnabled(true ^ this.isResortFlowComplete);
            MALoaderLayout mALoaderLayout5 = bVar2.loaderLayout;
            Intrinsics.checkNotNullExpressionValue(mALoaderLayout5, "loaderLayout");
            mALoaderLayout5.setVisibility(8);
            CollapsingToolbarLayout collapsingToolbarLayout4 = bVar2.toolbarLayout;
            Intrinsics.checkNotNullExpressionValue(collapsingToolbarLayout4, "toolbarLayout");
            collapsingToolbarLayout4.setVisibility(0);
            TextView textView5 = bVar2.assignGuestDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView5, "assignGuestDescriptionTextView");
            textView5.setVisibility(0);
            TextView textView6 = bVar2.assignGuestHeaderTextView;
            Intrinsics.checkNotNullExpressionValue(textView6, "assignGuestHeaderTextView");
            textView6.setVisibility(0);
            RecyclerView recyclerView3 = bVar2.guestListRecyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView3, "guestListRecyclerView");
            recyclerView3.setVisibility(0);
            FrameLayout frameLayout3 = bVar2.continueButtonContainer;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "continueButtonContainer");
            frameLayout3.setVisibility(0);
            MAAssetView mAAssetView4 = bVar2.hawkeyeSectionHeaderAssignGuest.magicBandPlusAssetView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView4, "magicBandPlusAssetView");
            mAAssetView4.setVisibility(0);
            r rVar = this.recyclerViewAdapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerViewAdapter");
                rVar = null;
            }
            i.a.WithGuests c0093i = (i.a.WithGuests) state;
            rVar.submitList(c0093i.f());
            bVar2.guestListRecyclerView.addItemDecoration(new MAEndItemOffsetDecorator(new MADimensionSpec.MADimensionRes(gu.i.hawkeye_assign_guest_list_bottom_space), e0()));
            bVar2.continueBtn.configure(iu.a.b(e0(), c0093i.getContinueButtonText()));
            MAAssetType mAAssetTypeG = c0093i.getMagicBandPlusImage();
            if (mAAssetTypeG != null && (bVar = this.binding) != null && (qVar = bVar.hawkeyeSectionHeaderAssignGuest) != null && (mAAssetView = qVar.magicBandPlusAssetView) != null) {
                mAAssetView.drawAsset(mAAssetTypeG);
            }
            bVar2.hawkeyeSectionHeaderAssignGuest.backgroundAssetView.drawAsset(c0093i.getBackground());
            bVar2.assignGuestHeaderTextView.setText(c0093i.getGuestListTitle().getText());
            TextWithAccessibility textWithAccessibilityD = c0093i.getGuestListDescription();
            if (textWithAccessibilityD != null) {
                bVar2.assignGuestDescriptionTextView.setText(textWithAccessibilityD.getText());
            } else {
                TextView textView7 = bVar2.assignGuestDescriptionTextView;
                Intrinsics.checkNotNullExpressionValue(textView7, "assignGuestDescriptionTextView");
                textView7.setVisibility(8);
            }
            bVar2.hawkeyeSectionHeaderAssignGuest.assignGuestBandID.setContentDescription(n0(c0093i.getBandIdText()));
            bVar2.hawkeyeSectionHeaderAssignGuest.assignGuestBandID.setText(c0093i.getBandIdText());
            getHeaderHelper().setTitle(c0093i.getScreenTitle());
            MAIconWithTextCompoundView mAIconWithTextCompoundView9 = bVar2.assignToGuestCompleteCompoundView;
            Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView9, "assignToGuestCompleteCompoundView");
            mAIconWithTextCompoundView9.setVisibility(8);
            if (this.isResortFlowComplete) {
                androidx.fragment.app.r activity = getActivity();
                if (activity != null) {
                    activity.finish();
                }
                androidx.fragment.app.r activity2 = getActivity();
                if (activity2 != null) {
                    activity2.overridePendingTransition(gu.g.fade_in, gu.g.fade_out);
                }
            }
        }
    }

    private final void initDependencyInjection(androidx.appcompat.app.d activity) {
        com.disney.wdpro.hawkeye.ui.di.l application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        application.h().a().b(new vx.k(activity, getViewLifecycleOwner().getLifecycle())).a(this);
    }

    private final void initViewModel() {
        HawkeyeAssignGuestActivity.AssignGuestParams assignGuestParams;
        Bundle arguments = getArguments();
        if (arguments == null || (assignGuestParams = (HawkeyeAssignGuestActivity.AssignGuestParams) arguments.getParcelable(ASSIGN_GUEST_PARAMS_ARG)) == null) {
            return;
        }
        a0().T().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.b
            public final Object invoke(Object obj) {
                return f.k0(this.a, (i.a) obj);
            }
        }));
        zm0.k.P(zm0.k.U(a0().Q(), new c(null)), f0.a(this));
        a0().U(assignGuestParams.getVid(), assignGuestParams.getProductId(), assignGuestParams.getDisplayVid(), assignGuestParams.d());
    }

    private final void initViews() {
        TextSwitcher textSwitcher;
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (textSwitcher = (TextSwitcher) activity.findViewById(gu.l.snowball_header_screen_name)) != null) {
            textSwitcher.setAccessibilityTraversalBefore(gu.l.guestListRecyclerView);
        }
        final wu.b bVar = this.binding;
        if (bVar != null) {
            bVar.hawkeyeSectionHeaderAssignGuest.backgroundAssetView.configure(new MAAssetView.MAAssetViewConfig(g0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            bVar.hawkeyeSectionHeaderAssignGuest.magicBandPlusAssetView.configure(new MAAssetView.MAAssetViewConfig(g0(), new MADrawable.MADrawableRes(gu.j.hawkeye_mbp_placeholder), (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
            MAHyperionButton mAHyperionButton = bVar.continueBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "continueBtn");
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.c
                public final Object invoke() {
                    return f.l0(this.a);
                }
            }, 1, (Object) null);
            androidx.fragment.app.r activity2 = getActivity();
            final AppBarLayout appBarLayout = activity2 != null ? (AppBarLayout) activity2.findViewById(gu.l.toolbar_container) : null;
            bVar.appBar.addOnOffsetChangedListener(new AppBarLayout.h() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.d
                public final void a(AppBarLayout appBarLayout2, int i) {
                    f.m0(bVar, appBarLayout, this, appBarLayout2, i);
                }
            });
        }
    }

    private final void j0(Context context) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        tx.a aVar = new tx.a(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(g0())), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(f0())), TuplesKt.to(Integer.valueOf(MARadioButtonGroupDelegateAdapter.Companion.getVIEW_TYPE()), new MARadioButtonGroupDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter(new b()))}));
        this.recyclerViewAdapter = aVar;
        wu.b bVar = this.binding;
        if (bVar != null && (recyclerView2 = bVar.guestListRecyclerView) != null) {
            recyclerView2.setAdapter(aVar);
        }
        wu.b bVar2 = this.binding;
        if (bVar2 == null || (recyclerView = bVar2.guestListRecyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k0(f fVar, i.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        fVar.i0(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(f fVar) {
        fVar.a0().N();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(wu.b bVar, AppBarLayout appBarLayout, f fVar, AppBarLayout appBarLayout2, int i) {
        float fAbs = (i == 0 ? 1 : Math.abs(i)) / bVar.appBar.getTotalScrollRange();
        if (appBarLayout != null) {
            appBarLayout.setAlpha(fAbs);
        }
        fVar.o0(((double) fAbs) < 0.7d);
    }

    private final String n0(String id) {
        if (id.length() <= 0) {
            return "";
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(id, ":", (String) null, 2, (Object) null);
        char[] charArray = StringsKt.substringAfter$default(id, ":", (String) null, 2, (Object) null).toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return strSubstringBefore$default + ArraysKt.joinToString$default(charArray, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final void o0(boolean isImportant) {
        TextSwitcher textSwitcher;
        wu.b bVar = this.binding;
        if (bVar != null) {
            TextView textView = bVar.hawkeyeSectionHeaderAssignGuest.assignGuestBandID;
            Intrinsics.checkNotNullExpressionValue(textView, "assignGuestBandID");
            com.disney.wdpro.hawkeye.ui.common.a.a(textView, isImportant);
            TextView textView2 = bVar.assignGuestHeaderTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "assignGuestHeaderTextView");
            com.disney.wdpro.hawkeye.ui.common.a.a(textView2, isImportant);
            TextView textView3 = bVar.assignGuestHeaderTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "assignGuestHeaderTextView");
            String string = requireContext().getString(p.ma_hawkeye_header_accessibility_role);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setRoleDescription(textView3, string);
            TextView textView4 = bVar.assignGuestDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "assignGuestDescriptionTextView");
            com.disney.wdpro.hawkeye.ui.common.a.a(textView4, isImportant);
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity == null || (textSwitcher = (TextSwitcher) activity.findViewById(gu.l.snowball_header_screen_name)) == null) {
            return;
        }
        com.disney.wdpro.hawkeye.ui.common.a.a(textSwitcher, !isImportant);
    }

    @NotNull
    public final MABannerFactory b0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MACrossFadeAnimator c0() {
        MACrossFadeAnimator mACrossFadeAnimator = this.crossFadeAnimator;
        if (mACrossFadeAnimator != null) {
            return mACrossFadeAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crossFadeAnimator");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory f0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory g0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.renderersFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("renderersFactory");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<i> h0() {
        MAViewModelFactory<i> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == FNF_REQUEST_CODE && resultCode == -1 && this.viewModelFactory != null) {
            a0().d0();
        }
    }

    public boolean onBackPressed() {
        a0().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeAssignGuestFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeAssignGuestFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.b bVarC = wu.b.c(inflater, container, false);
        this.binding = bVarC;
        CoordinatorLayout coordinatorLayoutB = bVarC != null ? bVarC.b() : null;
        TraceMachine.exitMethod();
        return coordinatorLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar != null) {
            initDependencyInjection(dVar);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            j0(context);
            initViewModel();
            initViews();
        }
    }
}
