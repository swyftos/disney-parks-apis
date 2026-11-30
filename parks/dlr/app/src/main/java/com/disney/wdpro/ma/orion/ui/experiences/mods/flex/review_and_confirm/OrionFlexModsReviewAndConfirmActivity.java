package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.OrionFlexModsNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationFlows;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di.OrionFlexModsReviewAndConfirmNavigationMachineProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.navigation.BackAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationActivityDelegate;
import com.disney.wdpro.ma.support.navigation.MANavigationDirectionType;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022(\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t0\u0003j\u0002`\n2\u00020\u000b2\u00020\f2\u00020\r2\b\u0012\u0004\u0012\u00020\u00070\u000e2\u00020\u000f:\u0002\u0088\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010 \u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0\u0006j\u0002`\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010\u0011J\u0019\u0010&\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b&\u0010'J1\u0010-\u001a\u00020\u00182\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010*\u001a\u00020\u00042\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050+H\u0016¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\u00182\b\u0010/\u001a\u0004\u0018\u00010\u00072\u0006\u00100\u001a\u00020\u00072\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0017¢\u0006\u0004\b5\u0010\u0011J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010\u0011J)\u0010?\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\b\u0010>\u001a\u0004\u0018\u00010=H\u0015¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\u00020\u00182\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180AH\u0016¢\u0006\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR&\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0\u0006j\u0002`\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010pR,\u0010s\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050qj\u0002`r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR,\u0010w\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050uj\u0002`v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010yR\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010zR\u001b\u0010\u007f\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsGraphActionController;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/di/OrionFlexModsSelectionConfirmedSubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OnCloseButtonClickListenerSetter;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmViewModel$UiState;", "state", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;", "config", "", "navigateToNextScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmViewModel$UiState;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;)V", "goToReviewDetails", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlow;", "flow", "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", OrionDeepLinkConstants.SCREEN_TYPE_KEY, "addCloseXNavigationIcon", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;)V", "handleBackNavigation", "onCreate", "(Landroid/os/Bundle;)V", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", OrionDeepLinkConstants.FINISH_KEY, "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/Function0;", "closeButtonClickListener", "setOnCloseButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;", "flexModsReviewAndConfirmActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;", "getFlexModsReviewAndConfirmActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;", "setFlexModsReviewAndConfirmActivitySubcomponent", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationMachineProvider;", "getNavigationMachineProvider", "()Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationMachineProvider;", "setNavigationMachineProvider", "(Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;", "Lkotlin/jvm/functions/Function0;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsSubcomponent$Builder;", "getFlexModsReviewDetailsSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsSubcomponent$Builder;", "flexModsReviewDetailsSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/di/OrionFlexModsSelectionConfirmedSubcomponent$Builder;", "getFlexModsSelectionConfirmedSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/di/OrionFlexModsSelectionConfirmedSubcomponent$Builder;", "flexModsSelectionConfirmedSubcomponentBuilder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewAndConfirmActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewAndConfirmActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,258:1\n9#2,4:259\n34#3,14:263\n16#4,3:277\n19#4:281\n16#5:280\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewAndConfirmActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmActivity\n*L\n100#1:259,4\n161#1:263,14\n88#1:277,3\n88#1:281\n88#1:280\n*E\n"})
public final class OrionFlexModsReviewAndConfirmActivity extends DaggerOptionalFoundationStackActivity implements OrionFlexModsReviewAndConfirmActivitySubcomponentProvider, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction>>, OrionFlexModsReviewDetailsSubcomponentBuilderProvider, OrionFlexModsSelectionConfirmedSubcomponentProvider, ScreenNavigationHelper, MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType>, OnCloseButtonClickListenerSetter {

    @NotNull
    private static final String ARG_PRODUCT_SELECTION = "ARG_PRODUCT_SELECTION";
    public static final int MODS_FLOW_MODIFICATION_CONFIRMED_RESULT_CODE = 300;
    public static final int MODS_FLOW_MODIFICATION_CONFLICT_RESULT_CODE = 301;
    public static final int MODS_FLOW_REVIEW_CONFIRM_ACTIVITY_REQUEST_CODE = 30001;

    @Nullable
    private Function0<Unit> closeButtonClickListener;

    @Nullable
    private OrionFlexModsReviewAndConfirmConfig config;
    public OrionFlexModsReviewAndConfirmActivitySubcomponent flexModsReviewAndConfirmActivitySubcomponent;
    private MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction> flow;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    private MANavigationStateMachine<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public OrionFlexModsReviewAndConfirmNavigationMachineProvider navigationMachineProvider;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.b
        public final Object invoke() {
            return OrionFlexModsReviewAndConfirmActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmActivity$Companion;", "", "<init>", "()V", OrionFlexModsReviewAndConfirmActivity.ARG_PRODUCT_SELECTION, "", "MODS_FLOW_REVIEW_CONFIRM_ACTIVITY_REQUEST_CODE", "", "MODS_FLOW_MODIFICATION_CONFIRMED_RESULT_CODE", "MODS_FLOW_MODIFICATION_CONFLICT_RESULT_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "orionFlexModsFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsReviewAndConfirmConfig orionFlexModsFlowConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orionFlexModsFlowConfig, "orionFlexModsFlowConfig");
            Intent intent = new Intent(context, (Class<?>) OrionFlexModsReviewAndConfirmActivity.class);
            intent.putExtra(OrionFlexModsReviewAndConfirmActivity.ARG_PRODUCT_SELECTION, orionFlexModsFlowConfig);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionNavigationScreenType.values().length];
            try {
                iArr[OrionNavigationScreenType.FLEX_MODS_SELECTION_CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionNavigationScreenType.FLEX_MODS_REVIEW_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon(final OrionNavigationScreenType screenType) {
        MANavigationIcon navigationIcon = getNavigationIconFactory().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.a
            public final Object invoke() {
                return OrionFlexModsReviewAndConfirmActivity.addCloseXNavigationIcon$lambda$0$0(screenType, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(OrionNavigationScreenType orionNavigationScreenType, OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity) {
        int i = WhenMappings.$EnumSwitchMapping$0[orionNavigationScreenType.ordinal()];
        if (i == 1) {
            Function0<Unit> function0 = orionFlexModsReviewAndConfirmActivity.closeButtonClickListener;
            if (function0 != null) {
                function0.invoke();
            }
            orionFlexModsReviewAndConfirmActivity.getGlobalCtaAnalyticsHelper().trackCloseAction(OrionAnalyticsProductType.FLEX_MODS);
            orionFlexModsReviewAndConfirmActivity.finish();
        } else if (i != 2) {
            orionFlexModsReviewAndConfirmActivity.onBackPressed();
        } else {
            Function0<Unit> function1 = orionFlexModsReviewAndConfirmActivity.closeButtonClickListener;
            if (function1 != null) {
                function1.invoke();
            }
            orionFlexModsReviewAndConfirmActivity.getGlobalCtaAnalyticsHelper().trackCloseAction(OrionAnalyticsProductType.FLEX_MODS);
            orionFlexModsReviewAndConfirmActivity.finish();
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig) {
        return INSTANCE.createIntent(context, orionFlexModsReviewAndConfirmConfig);
    }

    private final OrionFlexModsReviewAndConfirmViewModel getViewModel() {
        return (OrionFlexModsReviewAndConfirmViewModel) this.viewModel.getValue();
    }

    private final void goToReviewDetails(Bundle savedInstanceState, final OrionFlexModsReviewAndConfirmConfig config) {
        startNav(savedInstanceState, OrionFlexModsReviewAndConfirmNavigationFlows.OrionFlexModsReviewAndConfirmFlow.INSTANCE.flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.d
            public final Object invoke() {
                return OrionFlexModsReviewAndConfirmActivity.goToReviewDetails$lambda$0(config);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsReviewAndConfirmNavigationScreenAction goToReviewDetails$lambda$0(OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig) {
        return new OrionFlexModsReviewAndConfirmNavigationScreenAction.GuestReadyToReview(orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getExperienceId(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getGuestIds(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getAvailTime(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getModificationType(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getFacilityInfo(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getCompletionDeeplink(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getGeniePlusCompletionDeepLink(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().isOnboarded(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getOriginalPlan(), orionFlexModsReviewAndConfirmConfig.getGuestReadyToReviewAction().getOrionFlex());
    }

    private final void handleBackNavigation() {
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (mANavigationActivityDelegate.onBack()) {
            return;
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(Bundle savedInstanceState, OrionFlexModsReviewAndConfirmViewModel.UiState state, OrionFlexModsReviewAndConfirmConfig config) throws NoWhenBranchMatchedException {
        if (state instanceof OrionFlexModsReviewAndConfirmViewModel.UiState.GoToReviewDetails) {
            goToReviewDetails(savedInstanceState, config);
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("navigateToNextScreen processed a null state"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$0(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity, Bundle bundle, OrionFlexModsReviewAndConfirmViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig = orionFlexModsReviewAndConfirmActivity.config;
        if (orionFlexModsReviewAndConfirmConfig != null) {
            orionFlexModsReviewAndConfirmActivity.navigateToNextScreen(bundle, uiState, orionFlexModsReviewAndConfirmConfig);
        }
        return Unit.INSTANCE;
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction> flow) {
        this.flow = flow;
        this.navStateMachine = getNavigationMachineProvider().get(this, flow);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsReviewAndConfirmViewModel viewModel_delegate$lambda$0(OrionFlexModsReviewAndConfirmActivity orionFlexModsReviewAndConfirmActivity) {
        return (OrionFlexModsReviewAndConfirmViewModel) v1.f(orionFlexModsReviewAndConfirmActivity, orionFlexModsReviewAndConfirmActivity.getViewModelFactory()).a(OrionFlexModsReviewAndConfirmViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig = this.config;
        if (orionFlexModsReviewAndConfirmConfig == null || !orionFlexModsReviewAndConfirmConfig.getShowCloseIcon()) {
            return;
        }
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivitySubcomponentProvider
    @NotNull
    public OrionFlexModsReviewAndConfirmActivitySubcomponent getFlexModsReviewAndConfirmActivitySubcomponent() {
        OrionFlexModsReviewAndConfirmActivitySubcomponent orionFlexModsReviewAndConfirmActivitySubcomponent = this.flexModsReviewAndConfirmActivitySubcomponent;
        if (orionFlexModsReviewAndConfirmActivitySubcomponent != null) {
            return orionFlexModsReviewAndConfirmActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flexModsReviewAndConfirmActivitySubcomponent");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponentBuilderProvider
    @NotNull
    public OrionFlexModsReviewDetailsSubcomponent.Builder getFlexModsReviewDetailsSubcomponentBuilder() {
        return getFlexModsReviewAndConfirmActivitySubcomponent().getFlexModsReviewBookingSubcomponentBuilder();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponentProvider
    @NotNull
    public OrionFlexModsSelectionConfirmedSubcomponent.Builder getFlexModsSelectionConfirmedSubcomponentBuilder() {
        return getFlexModsReviewAndConfirmActivitySubcomponent().getFlexModsSelectionConfirmedSubcomponentBuilder();
    }

    @NotNull
    public final OrionGlobalCtaAnalyticsHelper getGlobalCtaAnalyticsHelper() {
        OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper = this.globalCtaAnalyticsHelper;
        if (orionGlobalCtaAnalyticsHelper != null) {
            return orionGlobalCtaAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCtaAnalyticsHelper");
        return null;
    }

    @NotNull
    public final MANavigationIconFactory getNavigationIconFactory() {
        MANavigationIconFactory mANavigationIconFactory = this.navigationIconFactory;
        if (mANavigationIconFactory != null) {
            return mANavigationIconFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationIconFactory");
        return null;
    }

    @NotNull
    public final OrionFlexModsReviewAndConfirmNavigationMachineProvider getNavigationMachineProvider() {
        OrionFlexModsReviewAndConfirmNavigationMachineProvider orionFlexModsReviewAndConfirmNavigationMachineProvider = this.navigationMachineProvider;
        if (orionFlexModsReviewAndConfirmNavigationMachineProvider != null) {
            return orionFlexModsReviewAndConfirmNavigationMachineProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationMachineProvider");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void handleAction(@NotNull Class<?> currentClass, @NotNull MAGraphAction graphAction, @NotNull List<? extends OrionScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(currentClass, "currentClass");
        Intrinsics.checkNotNullParameter(graphAction, "graphAction");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof OrionFlexModsReviewAndConfirmNavigationScreenAction) {
            mANavigationActivityDelegate.getNavigationMachine().getNextNavState(currentClass, graphAction, actionModifiers).navigate(mANavigationActivityDelegate.getNavigator());
        } else if (graphAction instanceof BackAction) {
            mANavigationActivityDelegate.onBack();
        } else {
            graphAction.getClass();
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 9997) {
            Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
            if (fragmentN0 != null) {
                fragmentN0.onActivityResult(requestCode, resultCode, data);
                return;
            }
            return;
        }
        ChangePartyActivityResultListener changePartyActivityResultListenerN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        ChangePartyActivityResultListener changePartyActivityResultListener = changePartyActivityResultListenerN0 instanceof ChangePartyActivityResultListener ? changePartyActivityResultListenerN0 : null;
        if (changePartyActivityResultListener != null) {
            changePartyActivityResultListener.onChangePartyActivityResult(resultCode, data);
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        handleBackNavigation();
        getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.FLEX_MODS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        Parcelable parcelable;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        setFlexModsReviewAndConfirmActivitySubcomponent(((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionFlexModsReviewAndConfirmActivityModule(this)));
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        getFlexModsReviewAndConfirmActivitySubcomponent().inject(this);
        setContentView(R.layout.activity_orion_booking_flow);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_PRODUCT_SELECTION, OrionFlexModsReviewAndConfirmConfig.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_PRODUCT_SELECTION);
            if (!(parcelableExtra instanceof OrionFlexModsReviewAndConfirmConfig)) {
                parcelableExtra = null;
            }
            parcelable = (OrionFlexModsReviewAndConfirmConfig) parcelableExtra;
        }
        this.config = (OrionFlexModsReviewAndConfirmConfig) parcelable;
        getUniversalCheckoutDataManager().startContentBundleDownloadProcessForUCBundle(this);
        getViewModel().getState().observe(this, new OrionFlexModsReviewAndConfirmActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.c
            public final Object invoke(Object obj) {
                return OrionFlexModsReviewAndConfirmActivity.onCreate$lambda$0(this.a, savedInstanceState, (OrionFlexModsReviewAndConfirmViewModel.UiState) obj);
            }
        }));
        getViewModel().startFlow();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivitySubcomponentProvider
    public void setFlexModsReviewAndConfirmActivitySubcomponent(@NotNull OrionFlexModsReviewAndConfirmActivitySubcomponent orionFlexModsReviewAndConfirmActivitySubcomponent) {
        Intrinsics.checkNotNullParameter(orionFlexModsReviewAndConfirmActivitySubcomponent, "<set-?>");
        this.flexModsReviewAndConfirmActivitySubcomponent = orionFlexModsReviewAndConfirmActivitySubcomponent;
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider(@NotNull OrionFlexModsReviewAndConfirmNavigationMachineProvider orionFlexModsReviewAndConfirmNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(orionFlexModsReviewAndConfirmNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = orionFlexModsReviewAndConfirmNavigationMachineProvider;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter
    public void setOnCloseButtonClickListener(@NotNull Function0<Unit> closeButtonClickListener) {
        Intrinsics.checkNotNullParameter(closeButtonClickListener, "closeButtonClickListener");
        this.closeButtonClickListener = closeButtonClickListener;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionFlexModsReviewAndConfirmViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    public void onNavigation(@Nullable OrionNavigationScreenType beforeScreenType, @NotNull OrionNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig;
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.FLEX_MODS_SELECTION_CONFIRMED;
        if (beforeScreenType == orionNavigationScreenType) {
            finish();
            return;
        }
        if ((afterScreenType == OrionNavigationScreenType.FLEX_MODS_REVIEW_DETAILS || afterScreenType == orionNavigationScreenType) && (orionFlexModsReviewAndConfirmConfig = this.config) != null && orionFlexModsReviewAndConfirmConfig.getShowCloseIcon()) {
            addCloseXNavigationIcon(afterScreenType);
            return;
        }
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }
}
