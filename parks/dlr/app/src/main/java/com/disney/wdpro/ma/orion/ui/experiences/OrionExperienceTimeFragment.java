package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityContract;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityResult;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.common.HideViewScrollListener;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.views.NestedScrollingPtrContainer;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionExperienceTimeBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceSomethingWentWrongDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTimeAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTypeSelectorDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionGenieNoExperiencesDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionGenieOnboardingDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionLegalDisclaimerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionLightningLaneToggleDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardExperienceComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardParkPickerComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardSectionHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerSmarterDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerStaticDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerUnavailableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.multi_pass.OrionTipBoardHasMultiPassBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.premium.OrionTipBoardHasPremiumBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.OrionTipBoardNotPurchasedBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.purchased.OrionTipBoardPurchasedBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentModule;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorScreenNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerItemDecoration;
import com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader;
import com.disney.wdpro.ma.orion.ui.hub.CheckCanDoPullToRefreshExtraConditionProvider;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import com.disney.wdpro.ma.orion.ui.tipboard.OrionStatusBarColorHelper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u0019\u0010(\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J)\u00102\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020$0\u000fH\u0016¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020$0\u000fH\u0016¢\u0006\u0004\b9\u00108R(\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR2\u0010F\u001a\u0012\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Bj\u0002`E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010M\u001a\b\u0012\u0004\u0012\u00020L0:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010=\u001a\u0004\bN\u0010?\"\u0004\bO\u0010AR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001f\u0010\u0083\u0001\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R'\u0010\u0086\u0001\u001a\u0012\u0012\r\u0012\u000b \u0085\u0001*\u0004\u0018\u000104040\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008b\u0001\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0080\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u008e\u0001\u001a\u00020y8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceTimeFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubExperienceModalNavigationHelper;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "", "injectDependencies", "configureExperienceTimeLoader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingText", "showExperienceTimeLoader", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTimeAdapter;", "orionExperienceTimeAdapter", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "listItems", "", "indexToScrollTo", "", "refreshUsingCache", "displayContent", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTimeAdapter;Ljava/util/List;Ljava/lang/Integer;Z)V", ServicesConstants.PRODUCTS, "colorStatusBar", "(Ljava/util/List;)V", "configureMoveToTopFAB", "setupRecyclerView", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTimeAdapter;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "openHalfStack", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;)V", "getInsetTargetViews", "()Ljava/util/List;", "getInsetMarginViews", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "orionHubViewModelFactory", "getOrionHubViewModelFactory", "setOrionHubViewModelFactory", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "orionHubActions", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "getOrionHubActions", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "setOrionHubActions", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "parkSelectorScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "getParkSelectorScreenNavigator", "()Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "setParkSelectorScreenNavigator", "(Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;)V", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "getParkAppConfiguration", "()Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "setParkAppConfiguration", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/ma/orion/ui/common/HideViewScrollListener;", "fabScrollListener", "Lcom/disney/wdpro/ma/orion/ui/common/HideViewScrollListener;", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionExperienceTimeBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionExperienceTimeBinding;", "Landroid/view/ViewPropertyAnimator;", "transparentLoaderAnimation", "Landroid/view/ViewPropertyAnimator;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel;", "viewModel", "Lg/c;", "kotlin.jvm.PlatformType", "orionExperienceModalActivityLauncher", "Lg/c;", "orionHubViewModel$delegate", "getOrionHubViewModel", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "orionHubViewModel", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionExperienceTimeBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionExperienceTimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceTimeFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceTimeFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 6 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 7 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$3\n*L\n1#1,570:1\n295#2,2:571\n9#3,4:573\n10#4,3:577\n13#4:581\n22#4,7:584\n29#4:592\n10#5:580\n62#6,2:582\n25#7:591\n*S KotlinDebug\n*F\n+ 1 OrionExperienceTimeFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceTimeFragment\n*L\n378#1:571,2\n435#1:573,4\n139#1:577,3\n139#1:581\n151#1:584,7\n151#1:592\n139#1:580\n145#1:582,2\n151#1:591\n*E\n"})
public final class OrionExperienceTimeFragment extends Fragment implements OrionHubExperienceModalNavigationHelper, com.disney.wdpro.support.bottombar.b0, TraceFieldInterface {

    @NotNull
    private static final String EXPERIENCE_TIME_LOADER_TAG = "OrionExperienceTimeLoader";

    @Nullable
    private FragmentOrionExperienceTimeBinding _binding;
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    @Nullable
    private HideViewScrollListener fabScrollListener;
    private LinearLayoutManager layoutManager;

    @NotNull
    private final g.c<OrionBookedExperienceModalNavData> orionExperienceModalActivityLauncher;

    @Inject
    public OrionHubActions orionHubActions;

    /* JADX INFO: renamed from: orionHubViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orionHubViewModel;

    @Inject
    public MAViewModelFactory<OrionHubViewModel> orionHubViewModelFactory;

    @Inject
    public MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public OrionParkSelectorScreenNavigator parkSelectorScreenNavigator;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Nullable
    private ViewPropertyAnimator transparentLoaderAnimation;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.j
        public final Object invoke() {
            return OrionExperienceTimeFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionExperienceViewModel> viewModelFactory;
    public static final int $stable = 8;

    public OrionExperienceTimeFragment() {
        g.c<OrionBookedExperienceModalNavData> cVarRegisterForActivityResult = registerForActivityResult(new OrionBookedExperienceModalActivityContract(), new g.a() { // from class: com.disney.wdpro.ma.orion.ui.experiences.k
            public final void a(Object obj) {
                OrionExperienceTimeFragment.orionExperienceModalActivityLauncher$lambda$0(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.orionExperienceModalActivityLauncher = cVarRegisterForActivityResult;
        this.orionHubViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.l
            public final Object invoke() {
                return OrionExperienceTimeFragment.orionHubViewModel_delegate$lambda$0(this.a);
            }
        });
    }

    private final void colorStatusBar(List<? extends MADiffUtilAdapterItem> items) {
        Object next;
        Unit unit;
        Iterator<T> it = items.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((MADiffUtilAdapterItem) next) instanceof OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel));
        MADiffUtilAdapterItem mADiffUtilAdapterItem = (MADiffUtilAdapterItem) next;
        if (mADiffUtilAdapterItem != null) {
            int statusBarColor = ((OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel) mADiffUtilAdapterItem).getModel().getStatusBarColor();
            OrionStatusBarColorHelper activity = getActivity();
            OrionStatusBarColorHelper orionStatusBarColorHelper = activity instanceof OrionStatusBarColorHelper ? activity : null;
            if (orionStatusBarColorHelper != null) {
                orionStatusBarColorHelper.setStatusBarColor(new MAColorType.MAIntColor(statusBarColor));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        androidx.fragment.app.r activity2 = getActivity();
        OrionStatusBarColorHelper orionStatusBarColorHelper2 = activity2 instanceof OrionStatusBarColorHelper ? (OrionStatusBarColorHelper) activity2 : null;
        if (orionStatusBarColorHelper2 != null) {
            orionStatusBarColorHelper2.resetStatusBarColor();
        }
    }

    private final void configureExperienceTimeLoader() {
        VistaRadialLoader vistaRadialLoader = getBinding().transparentLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "transparentLoader");
        VistaRadialLoader.j(vistaRadialLoader, (com.disney.wdpro.support.radial_spinner.g) null, new com.disney.wdpro.support.radial_spinner.a(EXPERIENCE_TIME_LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionExperienceTimeFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null), 1, (Object) null);
    }

    private final void configureMoveToTopFAB() {
        HideViewScrollListener hideViewScrollListener = new HideViewScrollListener(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.b
            public final Object invoke() {
                return OrionExperienceTimeFragment.configureMoveToTopFAB$lambda$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.e
            public final Object invoke() {
                return OrionExperienceTimeFragment.configureMoveToTopFAB$lambda$1(this.a);
            }
        });
        this.fabScrollListener = hideViewScrollListener;
        getBinding().rvExperienceList.addOnScrollListener(hideViewScrollListener);
        MaterialCardView materialCardView = getBinding().topFab;
        Intrinsics.checkNotNullExpressionValue(materialCardView, "topFab");
        ViewExtensionsKt.setOnDebouncedClickListener$default(materialCardView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.f
            public final Object invoke() {
                return OrionExperienceTimeFragment.configureMoveToTopFAB$lambda$3(this.a);
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureMoveToTopFAB$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        orionExperienceTimeFragment.getBinding().topFab.show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureMoveToTopFAB$lambda$1(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        orionExperienceTimeFragment.getBinding().topFab.hide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureMoveToTopFAB$lambda$3(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        orionExperienceTimeFragment.getOrionHubActions().setToolbarExpanded(true);
        orionExperienceTimeFragment.getBinding().rvExperienceList.smoothScrollToPosition(0);
        return Unit.INSTANCE;
    }

    private final void displayContent(OrionExperienceTimeAdapter orionExperienceTimeAdapter, List<? extends MADiffUtilAdapterItem> listItems, final Integer indexToScrollTo, boolean refreshUsingCache) {
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = this._binding;
        if (fragmentOrionExperienceTimeBinding == null) {
            return;
        }
        if (fragmentOrionExperienceTimeBinding.experiencesPtr.isRefreshing()) {
            orionExperienceTimeAdapter.submitList(listItems, new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.g
                @Override // java.lang.Runnable
                public final void run() {
                    OrionExperienceTimeFragment.displayContent$lambda$0(this.a);
                }
            });
        }
        if (fragmentOrionExperienceTimeBinding.transparentLoaderOverlay.getVisibility() != 8) {
            orionExperienceTimeAdapter.submitList((List) null);
            colorStatusBar(listItems);
            orionExperienceTimeAdapter.submitList(listItems, new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.h
                @Override // java.lang.Runnable
                public final void run() {
                    OrionExperienceTimeFragment.displayContent$lambda$1(this.a, indexToScrollTo);
                }
            });
        } else if (refreshUsingCache) {
            orionExperienceTimeAdapter.submitList(listItems);
        }
    }

    static /* synthetic */ void displayContent$default(OrionExperienceTimeFragment orionExperienceTimeFragment, OrionExperienceTimeAdapter orionExperienceTimeAdapter, List list, Integer num, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        orionExperienceTimeFragment.displayContent(orionExperienceTimeAdapter, list, num, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayContent$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        NestedScrollingPtrContainer nestedScrollingPtrContainer;
        LinearLayoutManager linearLayoutManager = orionExperienceTimeFragment.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = linearLayoutManager instanceof MAStickyHeaderLinearLayoutManager ? (MAStickyHeaderLinearLayoutManager) linearLayoutManager : null;
        if (mAStickyHeaderLinearLayoutManager != null) {
            mAStickyHeaderLinearLayoutManager.invalidate();
        }
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = orionExperienceTimeFragment._binding;
        if (fragmentOrionExperienceTimeBinding == null || (nestedScrollingPtrContainer = fragmentOrionExperienceTimeBinding.experiencesPtr) == null) {
            return;
        }
        nestedScrollingPtrContainer.refreshComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayContent$lambda$1(final OrionExperienceTimeFragment orionExperienceTimeFragment, Integer num) {
        final FrameLayout frameLayout;
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = orionExperienceTimeFragment._binding;
        if (fragmentOrionExperienceTimeBinding != null && (frameLayout = fragmentOrionExperienceTimeBinding.transparentLoaderOverlay) != null && frameLayout.getVisibility() != 8) {
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = frameLayout.animate().alpha(0.0f).setStartDelay(200L).setDuration(500L).withEndAction(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.i
                @Override // java.lang.Runnable
                public final void run() {
                    OrionExperienceTimeFragment.displayContent$lambda$1$0$0(this.a, frameLayout);
                }
            });
            orionExperienceTimeFragment.transparentLoaderAnimation = viewPropertyAnimatorWithEndAction;
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            LinearLayoutManager linearLayoutManager = orionExperienceTimeFragment.layoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            linearLayoutManager.scrollToPositionWithOffset(iIntValue, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayContent$lambda$1$0$0(OrionExperienceTimeFragment orionExperienceTimeFragment, FrameLayout frameLayout) {
        VistaRadialLoader vistaRadialLoader;
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = orionExperienceTimeFragment._binding;
        if (fragmentOrionExperienceTimeBinding != null && (vistaRadialLoader = fragmentOrionExperienceTimeBinding.transparentLoader) != null) {
            vistaRadialLoader.stop();
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentOrionExperienceTimeBinding getBinding() {
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionExperienceTimeBinding);
        return fragmentOrionExperienceTimeBinding;
    }

    private final OrionHubViewModel getOrionHubViewModel() {
        return (OrionHubViewModel) this.orionHubViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionExperienceViewModel getViewModel() {
        return (OrionExperienceViewModel) this.viewModel.getValue();
    }

    private final void injectDependencies() {
        OrionExperienceTimeFragmentSubcomponentBuilderProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider");
        activity.getExperienceTimeFragmentSubcomponentBuilder().experienceTimeFragmentModule(new OrionExperienceTimeFragmentModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit onViewCreated$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment, Integer num) {
        if (num != null) {
            orionExperienceTimeFragment.getBinding().topFab.setTranslationY(-num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$1(final OrionExperienceTimeFragment orionExperienceTimeFragment, OrionExperiencesPtrHeader orionExperiencesPtrHeader, OrionExperienceTimeAdapter orionExperienceTimeAdapter, OrionExperienceViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        SnowballHeader snowballHeaderFindViewById;
        if (uiState instanceof OrionExperienceViewModel.UiState.ScreenContentRetrieved) {
            androidx.fragment.app.r activity = orionExperienceTimeFragment.getActivity();
            if (activity != null && (snowballHeaderFindViewById = activity.findViewById(R.id.toolbar)) != null) {
                snowballHeaderFindViewById.setHeaderTitle(((OrionExperienceViewModel.UiState.ScreenContentRetrieved) uiState).getScreenContent().getScreenTitle().getText());
            }
            OrionExperienceViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionExperienceViewModel.UiState.ScreenContentRetrieved) uiState;
            orionExperiencesPtrHeader.setScreenContent(screenContentRetrieved.getScreenContent().getPtrStates());
            orionExperienceTimeFragment.getBinding().topFab.setText(screenContentRetrieved.getScreenContent().getBackToTopCta().getText());
            Context contextRequireContext = orionExperienceTimeFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            orionExperienceTimeFragment.getBinding().topFab.setDrawable(new r70.a(contextRequireContext, 0, R.string.icon_move_go_up, 16.0f, Integer.valueOf(R.color.hyperion_blue_700), 2, (DefaultConstructorMarker) null));
            OrionExperienceViewModel.loadParks$default(orionExperienceTimeFragment.getViewModel(), null, 1, null);
        } else if (uiState instanceof OrionExperienceViewModel.UiState.Loading) {
            orionExperienceTimeAdapter.notifyItemChanged(3);
            orionExperienceTimeFragment.showExperienceTimeLoader(((OrionExperienceViewModel.UiState.Loading) uiState).getLoadingText());
            orionExperienceTimeFragment.getBinding().topFab.hide();
        } else if (uiState instanceof OrionExperienceViewModel.UiState.ParksRetrieved) {
            orionExperienceTimeFragment.getBinding().experiencesPtr.setEnablePtr(true);
            orionExperienceTimeFragment.getBinding().experiencesPtr.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceTimeFragment$onViewCreated$2$1
                public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                    CheckCanDoPullToRefreshExtraConditionProvider activity2 = this.this$0.getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.hub.CheckCanDoPullToRefreshExtraConditionProvider");
                    return super.checkCanDoRefresh(frame, content, header) && activity2.canDoPullToRefresh();
                }

                public void onRefreshBegin(PtrBaseContainer frame) {
                    this.this$0.getBinding().experiencesPtr.setEnabled(false);
                    this.this$0.getBinding().experiencesPtr.showLoadingHeader();
                    this.this$0.getViewModel().closeSmartBanner();
                    OrionExperienceViewModel.refreshAvailability$default(this.this$0.getViewModel(), false, 1, null);
                    this.this$0.getViewModel().trackActionPullToRefresh();
                }

                public void onRefreshFinish() {
                    androidx.core.view.a0 a0Var;
                    FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = this.this$0._binding;
                    if (fragmentOrionExperienceTimeBinding == null || (a0Var = fragmentOrionExperienceTimeBinding.experiencesPtr) == null) {
                        return;
                    }
                    a0Var.setEnabled(true);
                }
            });
        } else if (uiState instanceof OrionExperienceViewModel.UiState.ChangeParkSelected) {
            OrionExperienceViewModel.UiState.ChangeParkSelected changeParkSelected = (OrionExperienceViewModel.UiState.ChangeParkSelected) uiState;
            orionExperienceTimeFragment.getParkSelectorScreenNavigator().navigateToParkSelection(changeParkSelected.getModalTitle().getText(), changeParkSelected.getParks());
        } else if (uiState instanceof OrionExperienceViewModel.UiState.AttractionsRetrieved) {
            OrionExperienceViewModel.UiState.AttractionsRetrieved attractionsRetrieved = (OrionExperienceViewModel.UiState.AttractionsRetrieved) uiState;
            orionExperienceTimeFragment.displayContent(orionExperienceTimeAdapter, attractionsRetrieved.getListItems(), attractionsRetrieved.getScrollToIndex(), attractionsRetrieved.getRefreshedUsingCache());
        } else if (uiState instanceof OrionExperienceViewModel.UiState.AvailabilityServiceFailure) {
            displayContent$default(orionExperienceTimeFragment, orionExperienceTimeAdapter, ((OrionExperienceViewModel.UiState.AvailabilityServiceFailure) uiState).getListItems(), null, false, 12, null);
        } else if (uiState instanceof OrionExperienceViewModel.UiState.OnAccessibleRefresh) {
            orionExperienceTimeFragment.getBinding().experiencesPtr.performRefresh(true);
        } else {
            if (!(uiState instanceof OrionExperienceViewModel.UiState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            orionExperienceTimeFragment.getBinding().experiencesPtr.refreshComplete();
            OrionExperienceViewModel.UiState.Error error = (OrionExperienceViewModel.UiState.Error) uiState;
            orionExperienceTimeFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(error.getErrorType(), error.getThrowable(), error.getBannerActionListener());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(OrionExperienceTimeFragment orionExperienceTimeFragment, Boolean bool) {
        if (bool.booleanValue()) {
            orionExperienceTimeFragment.getViewModel().refreshAvailability(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void orionExperienceModalActivityLauncher$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment, Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Result.Success) {
            orionExperienceTimeFragment.getViewModel().saveBookedModalNavigation((OrionBookedExperienceModalActivityResult) ((Result.Success) result).getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionHubViewModel orionHubViewModel_delegate$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        androidx.fragment.app.r rVarRequireActivity = orionExperienceTimeFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return v1.f(rVarRequireActivity, orionExperienceTimeFragment.getOrionHubViewModelFactory()).a(OrionHubViewModel.class);
    }

    private final OrionExperienceTimeAdapter setupRecyclerView() {
        if (getAccessibilityManager().isScreenReaderOn()) {
            this.layoutManager = new LinearLayoutManager(requireContext(), 1, false);
            RecyclerView recyclerView = getBinding().rvExperienceList;
            MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
            RecyclerView recyclerView2 = getBinding().rvExperienceList;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "rvExperienceList");
            recyclerView.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView2));
        } else {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.layoutManager = new MAStickyHeaderLinearLayoutManager(contextRequireContext, 1, false);
        }
        RecyclerView recyclerView3 = getBinding().rvExperienceList;
        RecyclerView.q qVar = this.layoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView3.setLayoutManager(qVar);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Pair pair = TuplesKt.to(814, new OrionPurchaseBannerStaticDelegateAdapter(contextRequireContext2));
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        Pair pair2 = TuplesKt.to(815, new OrionPurchaseBannerSmarterDelegateAdapter(contextRequireContext3));
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        Pair pair3 = TuplesKt.to(816, new OrionPurchaseBannerUnavailableDelegateAdapter(contextRequireContext4));
        OrionTipBoardPurchasedBundleBannerDelegateAdapter.Companion companion = OrionTipBoardPurchasedBundleBannerDelegateAdapter.INSTANCE;
        Pair pair4 = TuplesKt.to(Integer.valueOf(companion.getVIEW_TYPE()), new OrionTipBoardPurchasedBundleBannerDelegateAdapter());
        OrionTipBoardNotPurchasedBundleBannerDelegateAdapter.Companion companion2 = OrionTipBoardNotPurchasedBundleBannerDelegateAdapter.INSTANCE;
        Pair pair5 = TuplesKt.to(Integer.valueOf(companion2.getVIEW_TYPE()), new OrionTipBoardNotPurchasedBundleBannerDelegateAdapter());
        OrionTipBoardHasMultiPassBundleBannerDelegateAdapter.Companion companion3 = OrionTipBoardHasMultiPassBundleBannerDelegateAdapter.INSTANCE;
        Pair pair6 = TuplesKt.to(Integer.valueOf(companion3.getVIEW_TYPE()), new OrionTipBoardHasMultiPassBundleBannerDelegateAdapter());
        Pair pair7 = TuplesKt.to(Integer.valueOf(companion2.getVIEW_TYPE()), new OrionTipBoardNotPurchasedBundleBannerDelegateAdapter());
        OrionTipBoardHasPremiumBundleBannerDelegateAdapter.Companion companion4 = OrionTipBoardHasPremiumBundleBannerDelegateAdapter.INSTANCE;
        Pair pair8 = TuplesKt.to(Integer.valueOf(companion4.getVIEW_TYPE()), new OrionTipBoardHasPremiumBundleBannerDelegateAdapter());
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        Pair pair9 = TuplesKt.to(850, new OrionLightningLaneToggleDelegateAdapter(contextRequireContext5));
        Pair pair10 = TuplesKt.to(836, new OrionExperienceTypeSelectorDelegateAdapter());
        MAStickyHeaderDelegateAdapter.Companion companion5 = MAStickyHeaderDelegateAdapter.Companion;
        Pair pair11 = TuplesKt.to(Integer.valueOf(companion5.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter());
        OrionTipBoardSectionHeaderDelegateAdapter.Companion companion6 = OrionTipBoardSectionHeaderDelegateAdapter.INSTANCE;
        OrionExperienceTimeAdapter orionExperienceTimeAdapter = new OrionExperienceTimeAdapter(MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, TuplesKt.to(Integer.valueOf(companion6.getVIEW_TYPE()), new OrionTipBoardSectionHeaderDelegateAdapter()), TuplesKt.to(808, new OrionGenieOnboardingDelegateAdapter()), TuplesKt.to(833, new OrionGenieNoExperiencesDelegateAdapter()), TuplesKt.to(835, new OrionExperienceSomethingWentWrongDelegateAdapter()), TuplesKt.to(834, new OrionLegalDisclaimerDelegateAdapter()), TuplesKt.to(817, new OrionTipBoardExperienceComposeDelegateAdapter()), TuplesKt.to(818, new OrionTipBoardParkPickerComposeDelegateAdapter())}));
        getBinding().rvExperienceList.setAdapter(orionExperienceTimeAdapter);
        ColorDrawable colorDrawable = new ColorDrawable(androidx.core.content.a.getColor(requireContext(), R.color.hyperion_cool_gray_100));
        RecyclerView recyclerView4 = getBinding().rvExperienceList;
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        recyclerView4.addItemDecoration(new MADividerItemDecoration(contextRequireContext6, R.dimen.orion_heavy_divider_8dp, colorDrawable, MapsKt.mapOf(new Pair[]{TuplesKt.to(818, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(814, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(815, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion2.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion3.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion2.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion4.getVIEW_TYPE()), Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(850, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion2.getVIEW_TYPE()), Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(850, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(816, Integer.valueOf(R.dimen.zero_dimen)), TuplesKt.to(Integer.valueOf(companion5.getVIEW_TYPE()), Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(Integer.valueOf(companion6.getVIEW_TYPE()), Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(808, Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(833, Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(835, Integer.valueOf(R.dimen.orion_thin_divider_1dp)), TuplesKt.to(834, Integer.valueOf(R.dimen.zero_dimen))})));
        return orionExperienceTimeAdapter;
    }

    private final void showExperienceTimeLoader(TextWithAccessibility loadingText) {
        getBinding().transparentLoader.stop();
        VistaRadialLoader vistaRadialLoader = getBinding().transparentLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "transparentLoader");
        VistaRadialLoader.j(vistaRadialLoader, new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(loadingText.getText(), loadingText.getAccessibilityText(), (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), (com.disney.wdpro.support.radial_spinner.a) null, 2, (Object) null);
        getBinding().transparentLoaderOverlay.setVisibility(0);
        getBinding().transparentLoaderOverlay.setAlpha(1.0f);
        getBinding().transparentLoader.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionExperienceViewModel viewModel_delegate$lambda$0(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        return (OrionExperienceViewModel) v1.d(orionExperienceTimeFragment, orionExperienceTimeFragment.getViewModelFactory$orion_ui_release()).a(OrionExperienceViewModel.class);
    }

    @NotNull
    public final MAAccessibilityManager getAccessibilityManager() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public List<View> getInsetMarginViews() {
        return CollectionsKt.listOf(getBinding().topFab);
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        return CollectionsKt.listOfNotNull(getBinding().rvExperienceList);
    }

    @NotNull
    public final OrionHubActions getOrionHubActions() {
        OrionHubActions orionHubActions = this.orionHubActions;
        if (orionHubActions != null) {
            return orionHubActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionHubActions");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionHubViewModel> getOrionHubViewModelFactory() {
        MAViewModelFactory<OrionHubViewModel> mAViewModelFactory = this.orionHubViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionHubViewModelFactory");
        return null;
    }

    @NotNull
    public final MAParkAppConfiguration getParkAppConfiguration() {
        MAParkAppConfiguration mAParkAppConfiguration = this.parkAppConfiguration;
        if (mAParkAppConfiguration != null) {
            return mAParkAppConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final OrionParkSelectorScreenNavigator getParkSelectorScreenNavigator() {
        OrionParkSelectorScreenNavigator orionParkSelectorScreenNavigator = this.parkSelectorScreenNavigator;
        if (orionParkSelectorScreenNavigator != null) {
            return orionParkSelectorScreenNavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkSelectorScreenNavigator");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionExperienceViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionExperienceViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Parcelable parcelable;
        List listListOf = CollectionsKt.listOf(new Integer[]{2000, 2001, 20010, Integer.valueOf(OrionParkSelectorModalActivity.SELECT_PARK_REQUEST_CODE)});
        List listListOf2 = CollectionsKt.listOf(new Integer[]{10, 10, 20011});
        if (!listListOf.contains(Integer.valueOf(requestCode))) {
            if ((requestCode == 10001 && resultCode == 100) || ((requestCode == 20001 && resultCode == 200) || (requestCode == 1002 && resultCode == 1003))) {
                getViewModel().reloadAllDataForCurrentPark();
                return;
            }
            return;
        }
        if (listListOf2.contains(Integer.valueOf(resultCode))) {
            getViewModel().reloadAllDataForCurrentPark();
            return;
        }
        if (resultCode == 55) {
            Parcelable parcelable2 = null;
            if (data != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) data.getParcelableExtra(OrionParkSelectorModalActivity.SELECTED_PARK_KEY, OrionParkUiModel.class);
                } else {
                    Parcelable parcelableExtra = data.getParcelableExtra(OrionParkSelectorModalActivity.SELECTED_PARK_KEY);
                    parcelable = (OrionParkUiModel) (parcelableExtra instanceof OrionParkUiModel ? parcelableExtra : null);
                }
                parcelable2 = (OrionParkUiModel) parcelable;
            }
            if (parcelable2 != null) {
                getViewModel().onParkSelected(parcelable2);
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionExperienceTimeFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionExperienceTimeFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionExperienceTimeFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        injectDependencies();
        TraceMachine.exitMethod();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionExperienceTimeFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionExperienceTimeFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionExperienceTimeBinding.inflate(inflater, container, false);
        ConstraintLayout constraintLayoutM119getRoot = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM119getRoot, "getRoot(...)");
        TraceMachine.exitMethod();
        return constraintLayoutM119getRoot;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader;
        super.onDestroyView();
        ViewPropertyAnimator viewPropertyAnimator = this.transparentLoaderAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        FragmentOrionExperienceTimeBinding fragmentOrionExperienceTimeBinding = this._binding;
        if (fragmentOrionExperienceTimeBinding != null && (vistaRadialLoader = fragmentOrionExperienceTimeBinding.transparentLoader) != null) {
            vistaRadialLoader.stop();
        }
        this._binding = null;
    }

    public void onResume() {
        super.onResume();
        getViewModel().onResume();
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
        configureExperienceTimeLoader();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final OrionExperiencesPtrHeader orionExperiencesPtrHeader = new OrionExperiencesPtrHeader(contextRequireContext);
        getBinding().experiencesPtr.addPtrUIHandler(orionExperiencesPtrHeader);
        getBinding().experiencesPtr.setHeaderView(orionExperiencesPtrHeader);
        configureMoveToTopFAB();
        getOrionHubViewModel().getAppBarPositionOffsetLiveData().observe(getViewLifecycleOwner(), new OrionExperienceTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.m
            public final Object invoke(Object obj) {
                return OrionExperienceTimeFragment.onViewCreated$lambda$0(this.a, (Integer) obj);
            }
        }));
        final OrionExperienceTimeAdapter orionExperienceTimeAdapter = setupRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionExperienceTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.c
            public final Object invoke(Object obj) {
                return OrionExperienceTimeFragment.onViewCreated$lambda$1(this.a, orionExperiencesPtrHeader, orionExperienceTimeAdapter, (OrionExperienceViewModel.UiState) obj);
            }
        }));
        getViewModel().getWaitTimeReceiver().observe(getViewLifecycleOwner(), new OrionExperienceTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.d
            public final Object invoke(Object obj) {
                return OrionExperienceTimeFragment.onViewCreated$lambda$2(this.a, (Boolean) obj);
            }
        }));
        getViewModel().initFlow();
    }

    @Override // com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper
    public void openHalfStack(@NotNull OrionBookedExperienceModalNavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.orionExperienceModalActivityLauncher.a(data);
    }

    public final void setAccessibilityManager(@NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "<set-?>");
        this.accessibilityManager = mAAccessibilityManager;
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setOrionHubActions(@NotNull OrionHubActions orionHubActions) {
        Intrinsics.checkNotNullParameter(orionHubActions, "<set-?>");
        this.orionHubActions = orionHubActions;
    }

    public final void setOrionHubViewModelFactory(@NotNull MAViewModelFactory<OrionHubViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.orionHubViewModelFactory = mAViewModelFactory;
    }

    public final void setParkAppConfiguration(@NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "<set-?>");
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    public final void setParkSelectorScreenNavigator(@NotNull OrionParkSelectorScreenNavigator orionParkSelectorScreenNavigator) {
        Intrinsics.checkNotNullParameter(orionParkSelectorScreenNavigator, "<set-?>");
        this.parkSelectorScreenNavigator = orionParkSelectorScreenNavigator;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionExperienceViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
