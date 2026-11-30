package com.disney.wdpro.ma.orion.ui.experiences.mods.flex;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.OrionFlexModsNavigationFlows;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.OrionFlexModsNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.di.OrionFlexModsNavigationMachineProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.navigation.BackAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationActivityDelegate;
import com.disney.wdpro.ma.support.navigation.MANavigationDirectionType;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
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
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u00022(\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t0\u0003j\u0002`\n2\u00020\u000b2\u00020\f2\b\u0012\u0004\u0012\u00020\u00070\r2\u00020\u000e:\u0001~B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0018\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0019\u0010 \u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b \u0010!J1\u0010'\u001a\u00020\u00172\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050%H\u0016¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010*\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0017H\u0017¢\u0006\u0004\b/\u0010\u0010J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u0010\u0010J)\u00109\u001a\u00020\u00172\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\b\u00108\u001a\u0004\u0018\u000107H\u0015¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u00172\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170;H\u0016¢\u0006\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010jR,\u0010m\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050kj\u0002`l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR,\u0010q\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050oj\u0002`p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010sR\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010tR\u001b\u0010y\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsGraphActionController;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OnCloseButtonClickListenerSetter;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowViewModel$UiState;", "state", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;", "config", "", "navigateToNextScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowViewModel$UiState;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;)V", "goToModifyExperience", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;)V", "flow", "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "handleBackNavigation", "onCreate", "(Landroid/os/Bundle;)V", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", OrionDeepLinkConstants.FINISH_KEY, "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/Function0;", "closeButtonClickListener", "setOnCloseButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;", "flexModsActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;", "getFlexModsActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;", "setFlexModsActivitySubcomponent", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationMachineProvider;", "getNavigationMachineProvider", "()Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationMachineProvider;", "setNavigationMachineProvider", "(Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;", "Lkotlin/jvm/functions/Function0;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceSubcomponent$Builder;", "getFlexModsModifySubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceSubcomponent$Builder;", "flexModsModifySubcomponentBuilder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,220:1\n9#2,4:221\n34#3,14:225\n16#4,3:239\n19#4:243\n16#5:242\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowActivity\n*L\n90#1:221,4\n147#1:225,14\n78#1:239,3\n78#1:243\n78#1:242\n*E\n"})
public final class OrionFlexModsFlowActivity extends DaggerOptionalFoundationStackActivity implements OrionFlexModsActivitySubcomponentProvider, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction>>, OrionFlexModsModifyExperienceSubcomponentBuilderProvider, ScreenNavigationHelper, MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType>, OnCloseButtonClickListenerSetter {

    @NotNull
    private static final String ARG_PRODUCT_SELECTION = "ARG_PRODUCT_SELECTION";
    public static final int MOD_EXPERIENCE_ACTIVITY_REQUEST_CODE = 20001;
    public static final int MOD_EXPERIENCE_ACTIVITY_RESULT_CODE = 200;

    @NotNull
    public static final String MOD_EXPERIENCE_ACTIVITY_RESULT_KEY = "modExperienceActivityResultKey";

    @Nullable
    private Function0<Unit> closeButtonClickListener;

    @Nullable
    private OrionFlexModsFlowConfig config;
    public OrionFlexModsActivitySubcomponent flexModsActivitySubcomponent;
    private MANavigationFlow<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction> flow;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    private MANavigationStateMachine<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public OrionFlexModsNavigationMachineProvider navigationMachineProvider;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.c
        public final Object invoke() {
            return OrionFlexModsFlowActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexModsFlowViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowActivity$Companion;", "", "<init>", "()V", OrionFlexModsFlowActivity.ARG_PRODUCT_SELECTION, "", "MOD_EXPERIENCE_ACTIVITY_REQUEST_CODE", "", "MOD_EXPERIENCE_ACTIVITY_RESULT_CODE", "MOD_EXPERIENCE_ACTIVITY_RESULT_KEY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "orionFlexModsFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsFlowConfig orionFlexModsFlowConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orionFlexModsFlowConfig, "orionFlexModsFlowConfig");
            Intent intent = new Intent(context, (Class<?>) OrionFlexModsFlowActivity.class);
            intent.putExtra(OrionFlexModsFlowActivity.ARG_PRODUCT_SELECTION, orionFlexModsFlowConfig);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsFlowConfig orionFlexModsFlowConfig) {
        return INSTANCE.createIntent(context, orionFlexModsFlowConfig);
    }

    private final OrionFlexModsFlowViewModel getViewModel() {
        return (OrionFlexModsFlowViewModel) this.viewModel.getValue();
    }

    private final void goToModifyExperience(Bundle savedInstanceState, final OrionFlexModsFlowConfig config) {
        startNav(savedInstanceState, OrionFlexModsNavigationFlows.OrionFlexModsFlow.INSTANCE.flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.b
            public final Object invoke() {
                return OrionFlexModsFlowActivity.goToModifyExperience$lambda$0(config);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsNavigationScreenAction goToModifyExperience$lambda$0(OrionFlexModsFlowConfig orionFlexModsFlowConfig) {
        return new OrionFlexModsNavigationScreenAction.EntitlementSelectedForModification(orionFlexModsFlowConfig.getFacilityInfo(), orionFlexModsFlowConfig.getGuestIds(), orionFlexModsFlowConfig.getOnboardedGuestIds(), orionFlexModsFlowConfig.getPlanId(), orionFlexModsFlowConfig.getShowCloseIcon(), orionFlexModsFlowConfig.getOrionFlex());
    }

    private final void handleBackNavigation() {
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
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
    private final void navigateToNextScreen(Bundle savedInstanceState, OrionFlexModsFlowViewModel.UiState state, OrionFlexModsFlowConfig config) throws NoWhenBranchMatchedException {
        if (state instanceof OrionFlexModsFlowViewModel.UiState.GoToModifyExperience) {
            goToModifyExperience(savedInstanceState, config);
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            ((d) this).crashHelper.recordHandledException(new IllegalStateException("navigateToNextScreen processed a null state"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$0(OrionFlexModsFlowActivity orionFlexModsFlowActivity, Bundle bundle, OrionFlexModsFlowViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionFlexModsFlowConfig orionFlexModsFlowConfig = orionFlexModsFlowActivity.config;
        if (orionFlexModsFlowConfig != null) {
            orionFlexModsFlowActivity.navigateToNextScreen(bundle, uiState, orionFlexModsFlowConfig);
        }
        return Unit.INSTANCE;
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction> flow) {
        this.flow = flow;
        this.navStateMachine = getNavigationMachineProvider().get(this, flow);
        com.disney.wdpro.aligator.c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsFlowViewModel viewModel_delegate$lambda$0(OrionFlexModsFlowActivity orionFlexModsFlowActivity) {
        return (OrionFlexModsFlowViewModel) v1.f(orionFlexModsFlowActivity, orionFlexModsFlowActivity.getViewModelFactory()).a(OrionFlexModsFlowViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        OrionFlexModsFlowConfig orionFlexModsFlowConfig = this.config;
        if (orionFlexModsFlowConfig == null || !orionFlexModsFlowConfig.getShowCloseIcon()) {
            return;
        }
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivitySubcomponentProvider
    @NotNull
    public OrionFlexModsActivitySubcomponent getFlexModsActivitySubcomponent() {
        OrionFlexModsActivitySubcomponent orionFlexModsActivitySubcomponent = this.flexModsActivitySubcomponent;
        if (orionFlexModsActivitySubcomponent != null) {
            return orionFlexModsActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flexModsActivitySubcomponent");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponentBuilderProvider
    @NotNull
    public OrionFlexModsModifyExperienceSubcomponent.Builder getFlexModsModifySubcomponentBuilder() {
        return getFlexModsActivitySubcomponent().getFlexModsModifyExperienceSubcomponentBuilder();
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
    public final OrionFlexModsNavigationMachineProvider getNavigationMachineProvider() {
        OrionFlexModsNavigationMachineProvider orionFlexModsNavigationMachineProvider = this.navigationMachineProvider;
        if (orionFlexModsNavigationMachineProvider != null) {
            return orionFlexModsNavigationMachineProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationMachineProvider");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((d) this).navigator;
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
    public final MAViewModelFactory<OrionFlexModsFlowViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionFlexModsFlowViewModel> mAViewModelFactory = this.viewModelFactory;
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
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexModsNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof OrionFlexModsNavigationScreenAction) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 30001) {
            Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
            if (fragmentN0 != null) {
                fragmentN0.onActivityResult(requestCode, resultCode, data);
                return;
            }
            return;
        }
        if (resultCode == 300) {
            setResult(MOD_EXPERIENCE_ACTIVITY_RESULT_CODE);
            finish();
        }
        if (resultCode == 301) {
            setResult(MOD_EXPERIENCE_ACTIVITY_RESULT_CODE);
            finish();
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        handleBackNavigation();
        getGlobalCtaAnalyticsHelper().trackBackAction("GeniePlusModify", "Genie_Plus_Modification");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        Parcelable parcelable;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        setFlexModsActivitySubcomponent(((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionFlexModsActivityModule(this)));
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        getFlexModsActivitySubcomponent().inject(this);
        setContentView(R.layout.activity_orion_booking_flow);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_PRODUCT_SELECTION, OrionFlexModsFlowConfig.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_PRODUCT_SELECTION);
            if (!(parcelableExtra instanceof OrionFlexModsFlowConfig)) {
                parcelableExtra = null;
            }
            parcelable = (OrionFlexModsFlowConfig) parcelableExtra;
        }
        this.config = (OrionFlexModsFlowConfig) parcelable;
        getUniversalCheckoutDataManager().startContentBundleDownloadProcessForUCBundle(this);
        getViewModel().getState().observe(this, new OrionFlexModsFlowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.a
            public final Object invoke(Object obj) {
                return OrionFlexModsFlowActivity.onCreate$lambda$0(this.a, savedInstanceState, (OrionFlexModsFlowViewModel.UiState) obj);
            }
        }));
        getViewModel().startFlow();
    }

    public void onNavigation(@Nullable OrionNavigationScreenType beforeScreenType, @NotNull OrionNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivitySubcomponentProvider
    public void setFlexModsActivitySubcomponent(@NotNull OrionFlexModsActivitySubcomponent orionFlexModsActivitySubcomponent) {
        Intrinsics.checkNotNullParameter(orionFlexModsActivitySubcomponent, "<set-?>");
        this.flexModsActivitySubcomponent = orionFlexModsActivitySubcomponent;
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider(@NotNull OrionFlexModsNavigationMachineProvider orionFlexModsNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(orionFlexModsNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = orionFlexModsNavigationMachineProvider;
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

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionFlexModsFlowViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
