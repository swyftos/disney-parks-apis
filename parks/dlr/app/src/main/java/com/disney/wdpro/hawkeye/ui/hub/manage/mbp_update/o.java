package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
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
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.Sequence;
import yv.HawkeyeMbpUpdateCta;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u009f\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002 \u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J#\u00102\u001a\u00020\u0007*\u00020*2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00107\u001a\u00020\u0007*\u0002042\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u00020\u0007*\u0002042\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020?2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bB\u0010AJ\u001b\u0010F\u001a\u00020\u0007*\u00020C2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0013\u0010I\u001a\u00020\u0007*\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ-\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010L\u001a\u00020K2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\u00072\u0006\u0010T\u001a\u00020Q2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020DH\u0016¢\u0006\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R(\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR(\u0010y\u001a\b\u0012\u0004\u0012\u00020x0w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0080\u0001\u001a\u00020\u007f8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0094\u0001\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010\u009d\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/o;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lgu/f;", "<init>", "()V", "", "Z", "Lyv/e;", "screenState", "", "s0", "(Lyv/e;)I", "initDependencyInjection", "initViews", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateConfiguration", "w0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "state", "v0", "(Lyv/e;)V", "Lyv/e$a;", "z0", "(Lyv/e$a;)V", "Lyv/e$d;", "e0", "(Lyv/e$d;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "y0", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "Lyv/e$e;", "C0", "(Lyv/e$e;)V", "Lyv/e$c;", "A0", "(Lyv/e$c;)V", "Lyv/e$f;", "B0", "(Lyv/e$f;)V", "Lyv/d;", "skipCtaConfig", "i0", "(Lyv/d;)V", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "button", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "style", "f0", "(Lyv/d;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "asset", "x0", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;)V", "", "toProgress", "b0", "(Lcom/airbnb/lottie/LottieAnimationView;F)V", "Lwq/e;", "textWithIcon", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "o0", "(Lwq/e;)Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "n0", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "isEnabled", "j0", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Z)V", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "k0", "(Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "q0", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/t;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "u0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "r0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "getDrawableFactory$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "setDrawableFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "p0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "m0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "l0", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lwu/k;", "binding", "Lwu/k;", "viewModel$delegate", "Lkotlin/Lazy;", "t0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/t;", "viewModel", "Luv/a;", "troubleShootingAdapter", "Luv/a;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Landroid/animation/ValueAnimator;", "progressAnimation", "Landroid/animation/ValueAnimator;", "previousProgress", "F", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusUpdateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusUpdateFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,519:1\n106#2,15:520\n257#3,2:535\n257#3,2:537\n257#3,2:539\n257#3,2:541\n257#3,2:543\n257#3,2:545\n257#3,2:547\n257#3,2:549\n257#3,2:551\n255#3:553\n257#3,2:554\n257#3,2:556\n257#3,2:558\n257#3,2:560\n255#3,4:562\n257#3,2:566\n257#3,2:568\n257#3,2:570\n257#3,2:572\n257#3,2:578\n257#3,2:580\n257#3,2:582\n255#3,4:584\n1563#4:574\n1634#4,3:575\n183#5,2:588\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusUpdateFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateFragment\n*L\n112#1:520,15\n208#1:535,2\n209#1:537,2\n210#1:539,2\n211#1:541,2\n245#1:543,2\n254#1:545,2\n265#1:547,2\n268#1:549,2\n269#1:551,2\n279#1:553\n280#1:554,2\n282#1:556,2\n291#1:558,2\n292#1:560,2\n301#1:562,4\n315#1:566,2\n316#1:568,2\n317#1:570,2\n320#1:572,2\n363#1:578,2\n364#1:580,2\n365#1:582,2\n374#1:584,4\n339#1:574\n339#1:575,3\n500#1:588,2\n*E\n"})
public final class o extends Fragment implements MATextViewExtensions, MAViewAccessibilityExtensions, gu.f, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private wu.k binding;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MADrawableFactoryProvider drawableFactory;

    @Inject
    public MAHeaderHelper headerHelper;
    private float previousProgress;

    @Nullable
    private ValueAnimator progressAnimation;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Nullable
    private SnowballHeader snowballHeader;

    @NotNull
    private final uv.a troubleShootingAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<t> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/o$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateConfig", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull HawkeyeOtaUpdateScreenConfig updateConfig) {
            Intrinsics.checkNotNullParameter(updateConfig, "updateConfig");
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeMagicBandPlusUpdateActivity.UPDATE_CONFIG_ARG_KEY, updateConfig);
            oVar.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(oVar).withAnimations(new NavigationEntry.b(0, 0)).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAHyperionButton.Style.values().length];
            try {
                iArr[MAHyperionButton.Style.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAHyperionButton.Style.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<yv.e, Unit> {
        c(Object obj) {
            super(1, obj, o.class, "handleUiSateData", "handleUiSateData(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/models/HawkeyeMbpUpdateScreenState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(yv.e eVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(eVar, "p0");
            ((o) ((CallableReference) this).receiver).v0(eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((yv.e) obj);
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m608invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m609invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m610invoke() {
            return androidx.fragment.app.s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class h extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(this.$owner$delegate);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public o() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.n
            public final Object invoke() {
                return o.D0(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e(this)));
        this.viewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(t.class), new g(lazy), new h(null, lazy), function0);
        this.troubleShootingAdapter = new uv.a(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(uv.b.INSTANCE.a()), new uv.b())}));
    }

    private final void A0(yv.e.Troubleshoot state) {
        MAWarningView mAWarningView;
        MAWarningView mAWarningView2;
        MAWarningView mAWarningView3;
        RecyclerView recyclerView;
        wu.p pVar;
        ConstraintLayout constraintLayoutB;
        MALoaderLayout mALoaderLayout;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            j0(snowballHeader, true);
        }
        wu.k kVar = this.binding;
        if (kVar != null && (mALoaderLayout = kVar.connectionLoaderLayout) != null) {
            mALoaderLayout.setVisibility(8);
        }
        wu.k kVar2 = this.binding;
        if (kVar2 != null && (pVar = kVar2.normalViewGroup) != null && (constraintLayoutB = pVar.b()) != null) {
            constraintLayoutB.setVisibility(8);
        }
        wu.k kVar3 = this.binding;
        if (kVar3 != null && (recyclerView = kVar3.troubleshootingGuideRv) != null) {
            recyclerView.setVisibility(0);
        }
        wu.k kVar4 = this.binding;
        if (kVar4 != null && (mAWarningView3 = kVar4.informationMessage) != null) {
            mAWarningView3.setConfig(n0(state.getErrorMessage()));
        }
        wu.k kVar5 = this.binding;
        if (kVar5 != null && (mAWarningView2 = kVar5.informationMessage) != null) {
            mAWarningView2.setVisibility(0);
        }
        wu.k kVar6 = this.binding;
        if (kVar6 != null && (mAWarningView = kVar6.informationMessage) != null) {
            k0(mAWarningView);
        }
        uv.b.AbstractC0150b.ConfigurableText configurableText = new uv.b.AbstractC0150b.ConfigurableText(new MATextStyleConfig(state.getTroubleshootingLink().getTextWithAccessibility(), Integer.valueOf(gu.q.HawkeyeTroubleshootingGuideLink), new MATextStyleConfig.PaddingConfig(p0(), new MAPadding(new MADimensionSpec.MADimensionInDp(16.0f), (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), 2, (DefaultConstructorMarker) null))), state.getTroubleshootingLink().a());
        List<TextWithAccessibility> listA = state.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (TextWithAccessibility textWithAccessibility : listA) {
            SpannableString spannableString = new SpannableString(textWithAccessibility.getText());
            spannableString.setSpan(new BulletSpan(MathKt.roundToInt(getResources().getDimension(gu.i.margin_medium))), 0, textWithAccessibility.getText().length(), 17);
            arrayList.add(new uv.b.AbstractC0150b.SpannableText(spannableString, textWithAccessibility.getAccessibilityText(), gu.q.TWDCFont_Light_B3_HawkeyeSlate900, null, 8, null));
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(configurableText);
        this.troubleShootingAdapter.submitList(CollectionsKt.toList(mutableList));
        wu.k kVar7 = this.binding;
        if (kVar7 != null) {
            HawkeyeMbpUpdateCta mainCtaText = state.getMainCtaText();
            MAHyperionButton mAHyperionButton = kVar7.mbPlusUpdateCta;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "mbPlusUpdateCta");
            f0(mainCtaText, mAHyperionButton, MAHyperionButton.Style.PRIMARY);
        }
        i0(state.getSkipCta());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void B0(yv.e.UpdateSucceeded state) throws NoWhenBranchMatchedException {
        q0().setTitle(state.getScreenTitle());
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            j0(snowballHeader, true);
        }
        wu.k kVar = this.binding;
        if (kVar != null) {
            MALoaderLayout mALoaderLayout = kVar.connectionLoaderLayout;
            Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "connectionLoaderLayout");
            mALoaderLayout.setVisibility(8);
            ConstraintLayout constraintLayoutB = kVar.normalViewGroup.b();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
            constraintLayoutB.setVisibility(0);
            MAWarningView mAWarningView = kVar.informationMessage;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "informationMessage");
            mAWarningView.setVisibility(8);
            TextView textView = kVar.normalViewGroup.mbPlusUpdateTitleTv;
            Intrinsics.checkNotNullExpressionValue(textView, "mbPlusUpdateTitleTv");
            setTextAndContentDescription(textView, state.getBandUpToDateHeader());
            kVar.normalViewGroup.mbpIdTv.setVisibility(4);
            kVar.normalViewGroup.mbpReleaseNotesTv.setVisibility(4);
            LottieAnimationView lottieAnimationView = kVar.normalViewGroup.mbpUpdateLottieView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "mbpUpdateLottieView");
            x0(lottieAnimationView, state.getUpdateCompleteAsset());
            kVar.normalViewGroup.mbpUpdateLottieView.setRepeatCount(0);
            kVar.normalViewGroup.mbpUpdateLottieView.u();
            TextView textView2 = kVar.normalViewGroup.updateStepTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "updateStepTv");
            setTextAndContentDescription(textView2, state.getLoadingStage().getTextWithAccessibility());
            TextView textView3 = kVar.normalViewGroup.updateStepTv;
            Intrinsics.checkNotNullExpressionValue(textView3, "updateStepTv");
            announceForAccessibilityIfScreenReaderOn(textView3, kVar.normalViewGroup.updateStepTv.getContentDescription().toString());
            LottieAnimationView lottieAnimationView2 = kVar.normalViewGroup.loaderUpdateLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "loaderUpdateLottie");
            if (lottieAnimationView2.getVisibility() != 0) {
                LottieAnimationView lottieAnimationView3 = kVar.normalViewGroup.loaderUpdateLottie;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "loaderUpdateLottie");
                lottieAnimationView3.setVisibility(0);
            }
            if (!kVar.normalViewGroup.loaderUpdateLottie.s()) {
                LottieAnimationView lottieAnimationView4 = kVar.normalViewGroup.loaderUpdateLottie;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView4, "loaderUpdateLottie");
                x0(lottieAnimationView4, state.getLoadingStage().getLottieAsset());
            }
            LottieAnimationView lottieAnimationView5 = kVar.normalViewGroup.loaderUpdateLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView5, "loaderUpdateLottie");
            b0(lottieAnimationView5, state.getLoadingStage().getProgress() / 100);
            kVar.normalViewGroup.estimatedTimeTv.setVisibility(4);
            HawkeyeMbpUpdateCta mainCtaText = state.getMainCtaText();
            MAHyperionButton mAHyperionButton = kVar.mbPlusUpdateCta;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "mbPlusUpdateCta");
            f0(mainCtaText, mAHyperionButton, MAHyperionButton.Style.PRIMARY);
        }
        i0(null);
        t0().P0();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.setResult(s0(state));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void C0(yv.e.UpdateInProgress state) throws NoWhenBranchMatchedException {
        q0().setTitle(state.getScreenTitle());
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            j0(snowballHeader, false);
        }
        wu.k kVar = this.binding;
        if (kVar != null) {
            MAWarningView mAWarningView = kVar.informationMessage;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "informationMessage");
            if (mAWarningView.getVisibility() == 0 && state.getProblemInformation() == null) {
                MAWarningView mAWarningView2 = kVar.informationMessage;
                Intrinsics.checkNotNullExpressionValue(mAWarningView2, "informationMessage");
                mAWarningView2.setVisibility(8);
            } else if (state.getProblemInformation() != null) {
                MAWarningView mAWarningView3 = kVar.informationMessage;
                Intrinsics.checkNotNullExpressionValue(mAWarningView3, "informationMessage");
                mAWarningView3.setVisibility(0);
                kVar.informationMessage.setConfig(o0(state.getProblemInformation()));
                MAWarningView mAWarningView4 = kVar.informationMessage;
                Intrinsics.checkNotNullExpressionValue(mAWarningView4, "informationMessage");
                k0(mAWarningView4);
            }
            TextView textView = kVar.normalViewGroup.mbPlusUpdateTitleTv;
            Intrinsics.checkNotNullExpressionValue(textView, "mbPlusUpdateTitleTv");
            setTextAndContentDescription(textView, state.getUpdateAvailableHeader());
            TextView textView2 = kVar.normalViewGroup.mbpIdTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "mbpIdTv");
            setTextAndContentDescription(textView2, state.getMbpIdText());
            TextView textView3 = kVar.normalViewGroup.mbpReleaseNotesTv;
            Intrinsics.checkNotNullExpressionValue(textView3, "mbpReleaseNotesTv");
            setTextAndContentDescription(textView3, state.getReleaseNotes());
            if (!kVar.normalViewGroup.mbpUpdateLottieView.s()) {
                LottieAnimationView lottieAnimationView = kVar.normalViewGroup.mbpUpdateLottieView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "mbpUpdateLottieView");
                lottieAnimationView.setVisibility(0);
                MAAssetView mAAssetView = kVar.normalViewGroup.mbpUpdateFailedAssetView;
                Intrinsics.checkNotNullExpressionValue(mAAssetView, "mbpUpdateFailedAssetView");
                mAAssetView.setVisibility(8);
                LottieAnimationView lottieAnimationView2 = kVar.normalViewGroup.mbpUpdateLottieView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "mbpUpdateLottieView");
                MAAssetType mbpAsset = state.getMbpAsset();
                Intrinsics.checkNotNull(mbpAsset, "null cannot be cast to non-null type com.disney.wdpro.ma.support.assets.MAAssetType.MALottieAsset");
                x0(lottieAnimationView2, (MAAssetType.MALottieAsset) mbpAsset);
                kVar.normalViewGroup.mbpUpdateLottieView.u();
                kVar.normalViewGroup.mbpUpdateLottieView.setRepeatCount(-1);
            }
            TextView textView4 = kVar.normalViewGroup.updateStepTv;
            Intrinsics.checkNotNullExpressionValue(textView4, "updateStepTv");
            setTextAndContentDescription(textView4, state.getLoadingStage().getTextWithAccessibility());
            TextView textView5 = kVar.normalViewGroup.updateStepTv;
            Intrinsics.checkNotNullExpressionValue(textView5, "updateStepTv");
            announceForAccessibilityIfScreenReaderOn(textView5, kVar.normalViewGroup.updateStepTv.getContentDescription().toString());
            LottieAnimationView lottieAnimationView3 = kVar.normalViewGroup.loaderUpdateLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "loaderUpdateLottie");
            if (lottieAnimationView3.getVisibility() != 0) {
                LottieAnimationView lottieAnimationView4 = kVar.normalViewGroup.loaderUpdateLottie;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView4, "loaderUpdateLottie");
                lottieAnimationView4.setVisibility(0);
            }
            if (!kVar.normalViewGroup.loaderUpdateLottie.s()) {
                LottieAnimationView lottieAnimationView5 = kVar.normalViewGroup.loaderUpdateLottie;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView5, "loaderUpdateLottie");
                x0(lottieAnimationView5, state.getLoadingStage().getLottieAsset());
            }
            LottieAnimationView lottieAnimationView6 = kVar.normalViewGroup.loaderUpdateLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView6, "loaderUpdateLottie");
            b0(lottieAnimationView6, state.getLoadingStage().getProgress() / 100);
            TextView textView6 = kVar.normalViewGroup.estimatedTimeTv;
            Intrinsics.checkNotNullExpressionValue(textView6, "estimatedTimeTv");
            setTextAndContentDescription(textView6, state.getEstimatedTimeText());
            i0(state.getSkipCta());
            HawkeyeMbpUpdateCta mainCtaText = state.getMainCtaText();
            MAHyperionButton mAHyperionButton = kVar.mbPlusUpdateCta;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "mbPlusUpdateCta");
            f0(mainCtaText, mAHyperionButton, MAHyperionButton.Style.PRIMARY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c D0(o oVar) {
        return oVar.u0();
    }

    private final void Z() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MANavigationIcon mANavigationIcon = new MANavigationIcon(new r70.a(contextRequireContext, gu.k.peptasia, h70.l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null), 17.0f, gu.h.disney_blue, "Close");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            MANavigationIconKt.setNavigationIconStyle(snowballHeader, mANavigationIcon, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.j
                public final Object invoke() {
                    return o.a0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(o oVar) {
        androidx.fragment.app.r activity = oVar.getActivity();
        if (activity == null) {
            return null;
        }
        activity.setResult(oVar.s0((yv.e) oVar.t0().getScreenState().getValue()));
        activity.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void b0(final LottieAnimationView lottieAnimationView, float f2) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.progressAnimation;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.progressAnimation) != null) {
            valueAnimator.end();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.previousProgress, f2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                o.c0(lottieAnimationView, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.start();
        this.previousProgress = f2;
        this.progressAnimation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(LottieAnimationView lottieAnimationView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void e0(yv.e.UpdateAvailable state) throws NoWhenBranchMatchedException {
        q0().setTitle(state.getScreenTitle());
        wu.k kVar = this.binding;
        if (kVar != null) {
            yv.e.UpdateAvailable.ProblemInformation problemInformation = state.getProblemInformation();
            if (problemInformation != null) {
                kVar.informationMessage.setConfig(problemInformation.getIsError() ? n0(problemInformation.getContent()) : o0(problemInformation.getContent()));
                MAWarningView mAWarningView = kVar.informationMessage;
                Intrinsics.checkNotNullExpressionValue(mAWarningView, "informationMessage");
                mAWarningView.setVisibility(0);
                MAWarningView mAWarningView2 = kVar.informationMessage;
                Intrinsics.checkNotNullExpressionValue(mAWarningView2, "informationMessage");
                k0(mAWarningView2);
            }
            TextView textView = kVar.normalViewGroup.mbPlusUpdateTitleTv;
            Intrinsics.checkNotNullExpressionValue(textView, "mbPlusUpdateTitleTv");
            setTextAndContentDescription(textView, state.getUpdateAvailableHeader());
            TextView textView2 = kVar.normalViewGroup.mbpIdTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "mbpIdTv");
            setTextAndContentDescription(textView2, state.getMbpIdText());
            TextView textView3 = kVar.normalViewGroup.mbpReleaseNotesTv;
            Intrinsics.checkNotNullExpressionValue(textView3, "mbpReleaseNotesTv");
            setTextAndContentDescription(textView3, state.getReleaseNotes());
            y0(state.getMbpAsset());
            kVar.normalViewGroup.updateStepTv.setText((CharSequence) null);
            kVar.normalViewGroup.updateStepTv.setContentDescription(null);
            LottieAnimationView lottieAnimationView = kVar.normalViewGroup.loaderUpdateLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "loaderUpdateLottie");
            lottieAnimationView.setVisibility(8);
            TextView textView4 = kVar.normalViewGroup.estimatedTimeTv;
            Intrinsics.checkNotNullExpressionValue(textView4, "estimatedTimeTv");
            setTextAndContentDescription(textView4, state.getUpdateInformation());
            HawkeyeMbpUpdateCta mainCtaText = state.getMainCtaText();
            MAHyperionButton mAHyperionButton = kVar.mbPlusUpdateCta;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "mbPlusUpdateCta");
            f0(mainCtaText, mAHyperionButton, MAHyperionButton.Style.PRIMARY);
        }
        i0(state.getSkipCta());
        t0().Q0();
    }

    private final void f0(HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta, MAHyperionButton mAHyperionButton, MAHyperionButton.Style style) {
        int i = b.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            mAHyperionButton.configure(iu.a.b(p0(), hawkeyeMbpUpdateCta.getCtaText()));
            mAHyperionButton.setEnabled(hawkeyeMbpUpdateCta.getIsEnabled());
            final Function0<Unit> function0A = hawkeyeMbpUpdateCta.a();
            if (function0A != null) {
                ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.k
                    public final Object invoke() {
                        return o.g0(function0A);
                    }
                }, 1, (Object) null);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        mAHyperionButton.configure(iu.a.c(p0(), hawkeyeMbpUpdateCta.getCtaText()));
        mAHyperionButton.setEnabled(hawkeyeMbpUpdateCta.getIsEnabled());
        final Function0<Unit> function0A2 = hawkeyeMbpUpdateCta.a();
        if (function0A2 != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.l
                public final Object invoke() {
                    return o.h0(function0A2);
                }
            }, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void i0(HawkeyeMbpUpdateCta skipCtaConfig) {
        MAHyperionButton mAHyperionButton;
        MAHyperionButton mAHyperionButton2;
        if (skipCtaConfig == null) {
            wu.k kVar = this.binding;
            if (kVar == null || (mAHyperionButton2 = kVar.otaUpdateSkipBtn) == null) {
                return;
            }
            mAHyperionButton2.setVisibility(8);
            return;
        }
        wu.k kVar2 = this.binding;
        if (kVar2 != null && (mAHyperionButton = kVar2.otaUpdateSkipBtn) != null) {
            mAHyperionButton.setVisibility(0);
        }
        wu.k kVar3 = this.binding;
        if (kVar3 != null) {
            MAHyperionButton mAHyperionButton3 = kVar3.otaUpdateSkipBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton3, "otaUpdateSkipBtn");
            f0(skipCtaConfig, mAHyperionButton3, MAHyperionButton.Style.SECONDARY);
        }
    }

    private final void initDependencyInjection() {
        xv.b activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.di.HawkeyeMBPlusUpdateActivitySubcomponentProvider");
        xv.c.a aVarA = activity.x().a();
        androidx.appcompat.app.d activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        aVarA.a(new xv.d(activity2, getViewLifecycleOwner().getLifecycle())).build().a(this);
    }

    private final void initViews() {
        wu.k kVar = this.binding;
        if (kVar != null) {
            kVar.troubleshootingGuideRv.setAdapter(this.troubleShootingAdapter);
            kVar.troubleshootingGuideRv.setLayoutManager(new LinearLayoutManager(getContext()));
            kVar.normalViewGroup.mbpUpdateFailedAssetView.configure(new MAAssetView.MAAssetViewConfig(r0(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }
    }

    private final void j0(SnowballHeader snowballHeader, boolean z) {
        if (z) {
            Integer num = (Integer) ResultKt.getData(new MAColorType.MAHexColor("#FF0079BC").toColorInt(snowballHeader.getContext()));
            if (num != null) {
                snowballHeader.setNavigationIconColor(num.intValue());
                return;
            }
            return;
        }
        Integer num2 = (Integer) ResultKt.getData(new MAColorType.MAHexColor("#880079BC").toColorInt(snowballHeader.getContext()));
        if (num2 != null) {
            snowballHeader.setNavigationIconColor(num2.intValue());
        }
    }

    private final void k0(MAWarningView mAWarningView) {
        MAWarningView mAWarningView2;
        Sequence sequenceA;
        Object next;
        wu.k kVar = this.binding;
        if (kVar == null || (mAWarningView2 = kVar.informationMessage) == null || (sequenceA = x0.a(mAWarningView2)) == null) {
            return;
        }
        Iterator it = sequenceA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((View) next).getImportantForAccessibility() != 1);
        View view = (View) next;
        if (view != null) {
            com.disney.wdpro.hawkeye.ui.common.f.a(view, l0());
        }
    }

    private final MAWarningView.Config n0(wq.e textWithIcon) {
        return new MAWarningView.Config(textWithIcon.c(), gu.h.hyperion_orange_700, gu.h.hyperion_orange_100, textWithIcon.d(), r0(), (ViewMargins) null, false, gu.q.HawkeyeErrorMessage, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null);
    }

    private final MAWarningView.Config o0(wq.e textWithIcon) {
        return new MAWarningView.Config(textWithIcon.c(), gu.h.hawkeye_warning_icon_color, gu.h.hawkeye_warning_icon_background, textWithIcon.d(), r0(), (ViewMargins) null, false, gu.q.HawkeyeWarningMessage, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null);
    }

    private final int s0(yv.e screenState) {
        if (screenState instanceof yv.e.UpdateSucceeded) {
            return 1;
        }
        if (screenState instanceof yv.e.UpdateAvailable) {
            return ((yv.e.UpdateAvailable) screenState).getProblemInformation() != null ? 2 : 0;
        }
        return screenState instanceof yv.e.Troubleshoot ? 2 : 0;
    }

    private final t t0() {
        return (t) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void v0(yv.e state) throws NoWhenBranchMatchedException {
        if (state instanceof yv.e.UpdateAvailable) {
            e0((yv.e.UpdateAvailable) state);
            return;
        }
        if (state instanceof yv.e.UpdateInProgress) {
            C0((yv.e.UpdateInProgress) state);
            return;
        }
        if (state instanceof yv.e.UpdateSucceeded) {
            B0((yv.e.UpdateSucceeded) state);
            return;
        }
        if (state instanceof yv.e.Troubleshoot) {
            A0((yv.e.Troubleshoot) state);
        } else if (state instanceof yv.e.FindingBand) {
            z0((yv.e.FindingBand) state);
        } else {
            if (!(state instanceof yv.e.GeneralErrorState)) {
                throw new NoWhenBranchMatchedException();
            }
            m0().showBanner(((yv.e.GeneralErrorState) state).getBannerConfig());
        }
    }

    private final void w0(HawkeyeOtaUpdateScreenConfig updateConfiguration) {
        t0().getScreenState().observe(getViewLifecycleOwner(), new d(new c(this)));
        t0().F0(updateConfiguration);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void x0(LottieAnimationView lottieAnimationView, MAAssetType.MALottieAsset mALottieAsset) throws NoWhenBranchMatchedException {
        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            lottieAnimationView.setAnimationFromUrl(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl());
        } else {
            if (!(mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset)) {
                throw new NoWhenBranchMatchedException();
            }
            lottieAnimationView.setAnimation(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void y0(MAAssetType mbpAsset) throws NoWhenBranchMatchedException {
        wu.k kVar = this.binding;
        if (kVar != null) {
            if (mbpAsset instanceof MAAssetType.MALottieAsset) {
                LottieAnimationView lottieAnimationView = kVar.normalViewGroup.mbpUpdateLottieView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "mbpUpdateLottieView");
                lottieAnimationView.setVisibility(0);
                LottieAnimationView lottieAnimationView2 = kVar.normalViewGroup.mbpUpdateLottieView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "mbpUpdateLottieView");
                x0(lottieAnimationView2, (MAAssetType.MALottieAsset) mbpAsset);
                return;
            }
            LottieAnimationView lottieAnimationView3 = kVar.normalViewGroup.mbpUpdateLottieView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "mbpUpdateLottieView");
            lottieAnimationView3.setVisibility(8);
            MAAssetView mAAssetView = kVar.normalViewGroup.mbpUpdateFailedAssetView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView, "mbpUpdateFailedAssetView");
            mAAssetView.setVisibility(0);
            kVar.normalViewGroup.mbpUpdateFailedAssetView.drawAsset(mbpAsset);
        }
    }

    private final void z0(yv.e.FindingBand state) {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            j0(snowballHeader, true);
        }
        wu.k kVar = this.binding;
        if (kVar != null) {
            MAWarningView mAWarningView = kVar.informationMessage;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "informationMessage");
            mAWarningView.setVisibility(8);
            RecyclerView recyclerView = kVar.troubleshootingGuideRv;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "troubleshootingGuideRv");
            recyclerView.setVisibility(8);
            ConstraintLayout constraintLayoutB = kVar.normalViewGroup.b();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
            constraintLayoutB.setVisibility(8);
            MALoaderLayout mALoaderLayout = kVar.connectionLoaderLayout;
            Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "connectionLoaderLayout");
            mALoaderLayout.setVisibility(0);
            kVar.connectionLoaderLayout.setConfiguration(new MALoaderLayout.Config(p0(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), r0(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(state.getLoaderText(), Integer.valueOf(gu.q.TWDCFont_Heavy_B1_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(18.0f), (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null)));
            MALoaderLayout mALoaderLayout2 = kVar.connectionLoaderLayout;
            Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "connectionLoaderLayout");
            announceForAccessibilityIfScreenReaderOn(mALoaderLayout2, state.getLoaderText().getAccessibilityText());
            HawkeyeMbpUpdateCta mainCtaText = state.getMainCtaText();
            MAHyperionButton mAHyperionButton = kVar.mbPlusUpdateCta;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "mbPlusUpdateCta");
            f0(mainCtaText, mAHyperionButton, MAHyperionButton.Style.PRIMARY);
        }
        i0(state.getSkipCta());
    }

    @NotNull
    public final MAAccessibilityManager l0() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final MABannerFactory m0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    public boolean onBackPressed() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.setResult(s0((yv.e) t0().getScreenState().getValue()));
        activity.finish();
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMagicBandPlusUpdateFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMagicBandPlusUpdateFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.k kVarC = wu.k.c(inflater, container, false);
        this.binding = kVarC;
        ConstraintLayout constraintLayoutB = kVarC != null ? kVarC.b() : null;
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
        androidx.fragment.app.r activity = getActivity();
        this.snowballHeader = activity != null ? (SnowballHeader) activity.findViewById(gu.l.toolbar) : null;
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get(HawkeyeMagicBandPlusUpdateActivity.UPDATE_CONFIG_ARG_KEY) : null;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = obj instanceof HawkeyeOtaUpdateScreenConfig ? (HawkeyeOtaUpdateScreenConfig) obj : null;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (hawkeyeOtaUpdateScreenConfig instanceof HawkeyeOtaUpdateScreenConfig.ManageFlowType) {
            Z();
        }
        initDependencyInjection();
        initViews();
        w0(hawkeyeOtaUpdateScreenConfig);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> p0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAHeaderHelper q0() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory r0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<t> u0() {
        MAViewModelFactory<t> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
