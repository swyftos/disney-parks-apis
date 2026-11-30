package com.disney.wdpro.hawkeye.ui.link.assignAdmission;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gy.j;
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
import ms.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.k;
import tu.o;
import tu.p;
import tu.q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u008d\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#J-\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010N\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u00109\u001a\u0004\bO\u0010;\"\u0004\bP\u0010=R\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010}\u001a\u0004\u0018\u00010|8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008c\u0001\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/c;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Ltu/f;", "<init>", "()V", "Landroid/content/Context;", "context", "", "w0", "(Landroid/content/Context;)V", "Landroidx/appcompat/app/d;", "activity", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "initViewModel", "initViews", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;", "state", "v0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;", "m0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$h;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$b;", "A0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e$a$b;)V", "", "resultCode", "y0", "(I)V", "requestCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "Lhy/a;", "availableAdmissionsRecyclerViewAdapter", "Lhy/a;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRenderersFactory$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRenderersFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "u0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "r0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "rendererFactory", "t0", "setRendererFactory$hawkeye_ui_release", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "getAccessibilityManager", "()Landroid/view/accessibility/AccessibilityManager;", "setAccessibilityManager", "(Landroid/view/accessibility/AccessibilityManager;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "p0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "getAssetCache", "()Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "setAssetCache", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "crossfadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "q0", "()Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "setCrossfadeAnimator", "(Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "params", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "s0", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "z0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)V", "", "lastLoaderText", "Ljava/lang/String;", "getLastLoaderText", "()Ljava/lang/String;", "setLastLoaderText", "(Ljava/lang/String;)V", "shortAnimationDuration", "I", "Ljv/a;", "binding", "Ljv/a;", "assignAdmissionViewModel$delegate", "Lkotlin/Lazy;", "o0", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/e;", "assignAdmissionViewModel", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,320:1\n257#2,2:321\n257#2,2:323\n257#2,2:325\n257#2,2:327\n257#2,2:329\n257#2,2:331\n257#2,2:333\n257#2,2:335\n257#2,2:337\n10#3,3:339\n13#3:343\n10#4:342\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionFragment\n*L\n226#1:321,2\n237#1:323,2\n239#1:325,2\n242#1:327,2\n243#1:329,2\n256#1:331,2\n260#1:333,2\n294#1:335,2\n298#1:337,2\n125#1:339,3\n125#1:343\n125#1:342\n*E\n"})
public final class c extends Fragment implements MATextViewExtensions, tu.f, TraceFieldInterface {

    @NotNull
    private static final String ASSIGN_ADMISSION_PARAMS_ARG = "ASSIGN_ADMISSION_PARAMS_ARG";
    public Trace _nr_trace;

    @Inject
    public AccessibilityManager accessibilityManager;

    @Inject
    public MAAssetCache<l> assetCache;

    /* JADX INFO: renamed from: assignAdmissionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assignAdmissionViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.a
        public final Object invoke() {
            return c.l0(this.a);
        }
    });
    private hy.a availableAdmissionsRecyclerViewAdapter;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.a binding;

    @Inject
    public MACrossFadeAnimator crossfadeAnimator;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAHeaderHelper headerHelper;

    @Nullable
    private String lastLoaderText;
    public HawkeyeAssignAdmissionActivity.AssignAdmissionParams params;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAAssetTypeRendererFactory renderersFactory;
    private int shortAnimationDuration;

    @Inject
    public MAViewModelFactory<e> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/c$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "assignAdmissionParams", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", c.ASSIGN_ADMISSION_PARAMS_ARG, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams) {
            Intrinsics.checkNotNullParameter(assignAdmissionParams, "assignAdmissionParams");
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putParcelable(c.ASSIGN_ADMISSION_PARAMS_ARG, assignAdmissionParams);
            cVar.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(cVar).withLoginCheck().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionFragment$initViewModel$2", f = "HawkeyeAssignAdmissionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionFragment$initViewModel$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,320:1\n257#2,2:321\n257#2,2:323\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionFragment$initViewModel$2\n*L\n182#1:321,2\n183#1:323,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<MABannerConfig, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MABannerConfig mABannerConfig, Continuation<? super Unit> continuation) {
            return create(mABannerConfig, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = c.this.new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            RecyclerView recyclerView;
            MALoaderLayout mALoaderLayout;
            MABannerConfig mABannerConfig = (MABannerConfig) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            jv.a aVar = c.this.binding;
            if (aVar != null && (mALoaderLayout = aVar.loaderLayout) != null) {
                mALoaderLayout.setVisibility(8);
            }
            jv.a aVar2 = c.this.binding;
            if (aVar2 != null && (recyclerView = aVar2.admissionsListRecyclerView) != null) {
                recyclerView.setVisibility(0);
            }
            c.this.p0().showBanner(mABannerConfig);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class C0078c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        C0078c(Function1 function1) {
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

    private final void A0(e.a.b state) {
        RecyclerView recyclerView;
        jv.a aVar = this.binding;
        if (aVar != null && (recyclerView = aVar.admissionsListRecyclerView) != null) {
            recyclerView.setVisibility(0);
        }
        r rVar = this.availableAdmissionsRecyclerViewAdapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableAdmissionsRecyclerViewAdapter");
            rVar = null;
        }
        rVar.submitList(state.a());
        getHeaderHelper().setTitle(state.getScreenTitle());
    }

    private final void initDependencyInjection(androidx.appcompat.app.d activity) {
        com.disney.wdpro.hawkeye.ui.di.l application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        application.i().e().d(new j(activity, getViewLifecycleOwner().getLifecycle())).a(this);
    }

    private final void initViewModel() {
        o0().X().observe(getViewLifecycleOwner(), new C0078c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.b
            public final Object invoke(Object obj) {
                return c.x0(this.a, (e.a) obj);
            }
        }));
        k.P(k.U(o0().W(), new b(null)), f0.a(this));
        o0().Y(s0());
    }

    private final void initViews() {
        MAAssetView mAAssetView;
        this.shortAnimationDuration = getResources().getInteger(R.integer.config_shortAnimTime);
        jv.a aVar = this.binding;
        if (aVar == null || (mAAssetView = aVar.errorLayoutIcon) == null) {
            return;
        }
        mAAssetView.configure(new MAAssetView.MAAssetViewConfig(t0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l0(c cVar) {
        return (e) v1.d(cVar, cVar.u0()).a(e.class);
    }

    private final void m0(e.a.h state) {
        MALoaderLayout mALoaderLayout;
        MALoaderLayout mALoaderLayout2;
        if (!Intrinsics.areEqual(this.lastLoaderText, state.getLoadingMessage().getText())) {
            this.lastLoaderText = state.getLoadingMessage().getText();
            jv.a aVar = this.binding;
            if (aVar != null && (mALoaderLayout2 = aVar.loaderLayout) != null) {
                mALoaderLayout2.setConfiguration(new MALoaderLayout.Config(r0(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), t0(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, new MAPadding((MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null), (String) null, 40, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(state.getLoadingMessage(), Integer.valueOf(q.HawkeyeMbpConnectionLoaderText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(8.0f), MALoaderLayout.DescriptionPosition.BELOW_LOADER, (MALoaderLayout.ElapsedTimeMessage) null, 8, (DefaultConstructorMarker) null)));
            }
        }
        jv.a aVar2 = this.binding;
        if (aVar2 == null || (mALoaderLayout = aVar2.loaderLayout) == null) {
            return;
        }
        mALoaderLayout.setVisibility(0);
    }

    private final e o0() {
        return (e) this.assignAdmissionViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void v0(e.a state) throws NoWhenBranchMatchedException {
        jv.a aVar = this.binding;
        if (aVar != null) {
            if (state instanceof e.a.AssignmentCompleteState) {
                MACrossFadeAnimator mACrossFadeAnimatorQ0 = q0();
                LinearLayoutCompat linearLayoutCompat = aVar.admissionCompleteContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "admissionCompleteContainer");
                MALoaderLayout mALoaderLayout = aVar.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "loaderLayout");
                MACrossFadeAnimator.crossFade$default(mACrossFadeAnimatorQ0, linearLayoutCompat, mALoaderLayout, 0L, (Function0) null, 12, (Object) null);
                e.a.AssignmentCompleteState dVar = (e.a.AssignmentCompleteState) state;
                MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(dVar.getCompletionMessage().d(), Integer.valueOf(q.HawkeyeAssignAdmissionCompleteStyle), new MATextStyleConfig.PaddingConfig(r0(), new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionRes(tu.i.hawkeye_assign_admission_complete_text_padding), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null)));
                MAAssetType.MAImageAsset mAImageAssetC = dVar.getCompletionMessage().c();
                if (mAImageAssetC == null) {
                    mAImageAssetC = jr.c.INSTANCE.c();
                }
                aVar.admissionCompleteCompoundView.configure(new MAIconWithTextCompoundView.Config(mATextStyleConfig, new MAAssetTypeConfig(t0(), r0(), new MASize(new MADimensionSpec.MADimensionRes(tu.i.hawkeye_assign_admission_complete_icon_size), new MADimensionSpec.MADimensionRes(tu.i.hawkeye_assign_admission_complete_icon_size)), mAImageAssetC)));
                return;
            }
            if (state instanceof e.a.h) {
                RecyclerView recyclerView = aVar.admissionsListRecyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "admissionsListRecyclerView");
                recyclerView.setVisibility(8);
                m0((e.a.h) state);
                return;
            }
            if (state instanceof e.a.f) {
                androidx.fragment.app.r activity = getActivity();
                HawkeyeAssignAdmissionActivity hawkeyeAssignAdmissionActivity = activity instanceof HawkeyeAssignAdmissionActivity ? (HawkeyeAssignAdmissionActivity) activity : null;
                if (hawkeyeAssignAdmissionActivity != null) {
                    y0(-1);
                    hawkeyeAssignAdmissionActivity.f1(true);
                    hawkeyeAssignAdmissionActivity.finish();
                    return;
                }
                return;
            }
            if (state instanceof e.a.WithAdmissions) {
                RecyclerView recyclerView2 = aVar.admissionsListRecyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView2, "admissionsListRecyclerView");
                recyclerView2.setVisibility(0);
                A0((e.a.b) state);
                MALoaderLayout mALoaderLayout2 = aVar.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "loaderLayout");
                mALoaderLayout2.setVisibility(8);
                return;
            }
            if (state instanceof e.a.C0080e) {
                LinearLayoutCompat linearLayoutCompat2 = aVar.errorLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "errorLayout");
                linearLayoutCompat2.setVisibility(0);
                MALoaderLayout mALoaderLayout3 = aVar.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout3, "loaderLayout");
                mALoaderLayout3.setVisibility(8);
                MABannerFactory mABannerFactoryP0 = p0();
                String string = getString(p.hawkeye_admissions_content_missing_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryP0.showBanner(new MABannerConfig(string, getString(p.hawkeye_admissions_content_missing_error_title), new MABannerConfig.CtaConfig(false, (Function1) null, 2, (DefaultConstructorMarker) null), (Throwable) null, 8, (DefaultConstructorMarker) null));
                y0(0);
                return;
            }
            if (!(state instanceof e.a.AdmissionFetchFailed)) {
                throw new NoWhenBranchMatchedException();
            }
            e.a.AdmissionFetchFailed c0079a = (e.a.AdmissionFetchFailed) state;
            getHeaderHelper().setTitle(c0079a.getScreenTitle());
            LinearLayoutCompat linearLayoutCompat3 = aVar.errorLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat3, "errorLayout");
            linearLayoutCompat3.setVisibility(0);
            aVar.errorLayoutIcon.drawAsset(c0079a.getBackgroundErrorMessage().c());
            TextView textView = aVar.backgroundErrorMessage;
            Intrinsics.checkNotNullExpressionValue(textView, "backgroundErrorMessage");
            setTextAndContentDescription(textView, c0079a.getBackgroundErrorMessage().d());
            MALoaderLayout mALoaderLayout4 = aVar.loaderLayout;
            Intrinsics.checkNotNullExpressionValue(mALoaderLayout4, "loaderLayout");
            mALoaderLayout4.setVisibility(8);
            y0(0);
        }
    }

    private final void w0(Context context) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        hy.a aVar = new hy.a(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.j.INSTANCE.a()), new com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.j()), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.i.INSTANCE.a()), new com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.i()), TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(t0())), TuplesKt.to(Integer.valueOf(MARadioButtonGroupDelegateAdapter.Companion.getVIEW_TYPE()), new MARadioButtonGroupDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.h.VIEW_TYPE), new com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.h())}));
        this.availableAdmissionsRecyclerViewAdapter = aVar;
        jv.a aVar2 = this.binding;
        if (aVar2 != null && (recyclerView2 = aVar2.admissionsListRecyclerView) != null) {
            recyclerView2.setAdapter(aVar);
        }
        jv.a aVar3 = this.binding;
        if (aVar3 == null || (recyclerView = aVar3.admissionsListRecyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit x0(c cVar, e.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        cVar.v0(aVar);
        return Unit.INSTANCE;
    }

    private final void y0(int resultCode) {
        requireActivity().setResult(resultCode);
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

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode != -1 || this.viewModelFactory == null) {
            return;
        }
        o0().j0();
    }

    public boolean onBackPressed() {
        o0().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeAssignAdmissionFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeAssignAdmissionFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.a aVarC = jv.a.c(inflater, container, false);
        this.binding = aVarC;
        ConstraintLayout constraintLayoutB = aVarC != null ? aVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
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
        Parcelable parcelable = requireArguments().getParcelable(ASSIGN_ADMISSION_PARAMS_ARG);
        Intrinsics.checkNotNull(parcelable);
        z0((HawkeyeAssignAdmissionActivity.AssignAdmissionParams) parcelable);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar != null) {
            initDependencyInjection(dVar);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            w0(context);
            initViewModel();
            initViews();
        }
    }

    @NotNull
    public final MABannerFactory p0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MACrossFadeAnimator q0() {
        MACrossFadeAnimator mACrossFadeAnimator = this.crossfadeAnimator;
        if (mACrossFadeAnimator != null) {
            return mACrossFadeAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crossfadeAnimator");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> r0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final HawkeyeAssignAdmissionActivity.AssignAdmissionParams s0() {
        HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams = this.params;
        if (assignAdmissionParams != null) {
            return assignAdmissionParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory t0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<e> u0() {
        MAViewModelFactory<e> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void z0(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams assignAdmissionParams) {
        Intrinsics.checkNotNullParameter(assignAdmissionParams, "<set-?>");
        this.params = assignAdmissionParams;
    }
}
