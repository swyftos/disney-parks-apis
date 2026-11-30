package com.disney.wdpro.ma.orion.ui.booking.flex;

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
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivityModule;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponent;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationFlows;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di.OrionFlexBookingNavigationMachineProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponent;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider;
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
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b0\u0005j\u0002`\f2\u00020\r2\b\u0012\u0004\u0012\u00020\t0\u000e2\u00020\u000f:\u0002\u0089\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u0011J\u0019\u0010!\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b!\u0010\"J1\u0010(\u001a\u00020\u00182\n\u0010$\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010%\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070&H\u0016¢\u0006\u0004\b(\u0010)J)\u0010.\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0018H\u0017¢\u0006\u0004\b0\u0010\u0011J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u0010\u0011J)\u0010:\u001a\u00020\u00182\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00109\u001a\u0004\u0018\u000108H\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010>\u001a\u00020\u00182\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180<H\u0016¢\u0006\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR(\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010yR,\u0010|\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070zj\u0002`{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R/\u0010\u0080\u0001\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070~j\u0002`\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010\u0082\u0001R\u001f\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u0083\u0001R \u0010\u0088\u0001\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingGraphActionController;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OnCloseButtonClickListenerSetter;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowViewModel$UiState;", "state", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "config", "", "navigateToNextScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowViewModel$UiState;Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "launchCreateParty", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "flow", "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "addCloseXNavigationIcon", "onCreate", "(Landroid/os/Bundle;)V", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", OrionDeepLinkConstants.FINISH_KEY, "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/Function0;", "closeButtonClickListener", "setOnCloseButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;", "flexBookingActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;", "getFlexBookingActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;", "setFlexBookingActivitySubcomponent", "(Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "partySelectionSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "getPartySelectionSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "setPartySelectionSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "jamSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "getJamSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "setJamSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationMachineProvider;", "getNavigationMachineProvider", "()Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationMachineProvider;", "setNavigationMachineProvider", "(Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "Lkotlin/jvm/functions/Function0;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowViewModel;", "viewModel", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexBookingFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexBookingFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,250:1\n9#2,4:251\n34#3,14:255\n16#4,3:269\n19#4:273\n16#5:272\n*S KotlinDebug\n*F\n+ 1 OrionFlexBookingFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowActivity\n*L\n103#1:251,4\n161#1:255,14\n88#1:269,3\n88#1:273\n88#1:272\n*E\n"})
public final class OrionFlexBookingFlowActivity extends DaggerOptionalFoundationStackActivity implements OrionFlexBookingActivitySubcomponentProvider, OrionPartySelectionSubcomponentBuilderProvider, OrionJamSubcomponentBuilderProvider, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>, ScreenNavigationHelper, MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType>, OnCloseButtonClickListenerSetter {

    @NotNull
    private static final String ARG_PRODUCT_SELECTION = "ARG_PRODUCT_SELECTION";
    public static final int BOOKING_EXPERIENCE_ACTIVITY_REQUEST_CODE = 10001;
    public static final int BOOKING_EXPERIENCE_ACTIVITY_RESULT_CODE = 100;

    @NotNull
    public static final String BOOKING_EXPERIENCE_ACTIVITY_RESULT_KEY = "bookingExperienceActivityResultKey";

    @Nullable
    private Function0<Unit> closeButtonClickListener;

    @Nullable
    private OrionFlexBookingFlowConfig config;
    public OrionFlexBookingActivitySubcomponent flexBookingActivitySubcomponent;
    private MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> flow;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    public OrionJamSubcomponent.Builder jamSubcomponentBuilder;
    private MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public OrionFlexBookingNavigationMachineProvider navigationMachineProvider;
    public OrionPartySelectionSubcomponent.Builder partySelectionSubcomponentBuilder;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booking.flex.c
        public final Object invoke() {
            return OrionFlexBookingFlowActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexBookingFlowViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowActivity$Companion;", "", "<init>", "()V", OrionFlexBookingFlowActivity.ARG_PRODUCT_SELECTION, "", "BOOKING_EXPERIENCE_ACTIVITY_REQUEST_CODE", "", "BOOKING_EXPERIENCE_ACTIVITY_RESULT_CODE", "BOOKING_EXPERIENCE_ACTIVITY_RESULT_KEY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "orionFlexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orionFlexBookingFlowConfig, "orionFlexBookingFlowConfig");
            Intent intent = new Intent(context, (Class<?>) OrionFlexBookingFlowActivity.class);
            intent.putExtra(OrionFlexBookingFlowActivity.ARG_PRODUCT_SELECTION, orionFlexBookingFlowConfig);
            intent.putExtra(OrionFlexBookingFlowActivity.BOOKING_EXPERIENCE_ACTIVITY_RESULT_KEY, false);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon() {
        MANavigationIcon navigationIcon = getNavigationIconFactory().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booking.flex.a
            public final Object invoke() {
                return OrionFlexBookingFlowActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity) {
        Function0<Unit> function0 = orionFlexBookingFlowActivity.closeButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        orionFlexBookingFlowActivity.getGlobalCtaAnalyticsHelper().trackCloseAction(OrionAnalyticsProductType.FLEX);
        orionFlexBookingFlowActivity.finish();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
        return INSTANCE.createIntent(context, orionFlexBookingFlowConfig);
    }

    private final OrionFlexBookingFlowViewModel getViewModel() {
        return (OrionFlexBookingFlowViewModel) this.viewModel.getValue();
    }

    private final void launchCreateParty(Bundle savedInstanceState, final OrionFlexBookingFlowConfig config) {
        startNav(savedInstanceState, OrionFlexBookingNavigationFlows.OrionFlexBookingFlow.INSTANCE.flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booking.flex.d
            public final Object invoke() {
                return OrionFlexBookingFlowActivity.launchCreateParty$lambda$0(config);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexBookingNavigationScreenAction launchCreateParty$lambda$0(OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
        return new OrionFlexBookingNavigationScreenAction.RoutingAction(orionFlexBookingFlowConfig.getFacilityInfo(), orionFlexBookingFlowConfig.getOnboardedGuestIds(), orionFlexBookingFlowConfig.getHasSeenIntro(), orionFlexBookingFlowConfig.getAvailTime(), orionFlexBookingFlowConfig.getCompletionDeepLink(), orionFlexBookingFlowConfig.getGeniePlusCompletionDeepLink(), orionFlexBookingFlowConfig.getShowCloseIcon());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(Bundle savedInstanceState, OrionFlexBookingFlowViewModel.UiState state, OrionFlexBookingFlowConfig config) throws NoWhenBranchMatchedException {
        if (state instanceof OrionFlexBookingFlowViewModel.UiState.GoToCreateParty) {
            launchCreateParty(savedInstanceState, config);
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("navigateToNextScreen processed a null state"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$0(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity, Bundle bundle, OrionFlexBookingFlowViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = orionFlexBookingFlowActivity.config;
        if (orionFlexBookingFlowConfig != null) {
            orionFlexBookingFlowActivity.navigateToNextScreen(bundle, uiState, orionFlexBookingFlowConfig);
        }
        return Unit.INSTANCE;
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> flow) {
        this.flow = flow;
        this.navStateMachine = getNavigationMachineProvider().get(this, flow);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexBookingFlowViewModel viewModel_delegate$lambda$0(OrionFlexBookingFlowActivity orionFlexBookingFlowActivity) {
        return (OrionFlexBookingFlowViewModel) v1.f(orionFlexBookingFlowActivity, orionFlexBookingFlowActivity.getViewModelFactory()).a(OrionFlexBookingFlowViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.config;
        if (orionFlexBookingFlowConfig == null || !orionFlexBookingFlowConfig.getShowCloseIcon()) {
            return;
        }
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider
    @NotNull
    public OrionFlexBookingActivitySubcomponent getFlexBookingActivitySubcomponent() {
        OrionFlexBookingActivitySubcomponent orionFlexBookingActivitySubcomponent = this.flexBookingActivitySubcomponent;
        if (orionFlexBookingActivitySubcomponent != null) {
            return orionFlexBookingActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flexBookingActivitySubcomponent");
        return null;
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

    @Override // com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider
    @NotNull
    public OrionJamSubcomponent.Builder getJamSubcomponentBuilder() {
        OrionJamSubcomponent.Builder builder = this.jamSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jamSubcomponentBuilder");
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
    public final OrionFlexBookingNavigationMachineProvider getNavigationMachineProvider() {
        OrionFlexBookingNavigationMachineProvider orionFlexBookingNavigationMachineProvider = this.navigationMachineProvider;
        if (orionFlexBookingNavigationMachineProvider != null) {
            return orionFlexBookingNavigationMachineProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationMachineProvider");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider
    @NotNull
    public OrionPartySelectionSubcomponent.Builder getPartySelectionSubcomponentBuilder() {
        OrionPartySelectionSubcomponent.Builder builder = this.partySelectionSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partySelectionSubcomponentBuilder");
        return null;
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
    public final MAViewModelFactory<OrionFlexBookingFlowViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionFlexBookingFlowViewModel> mAViewModelFactory = this.viewModelFactory;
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
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof OrionFlexBookingNavigationScreenAction) {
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
        getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.FLEX);
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate != null) {
            if (mANavigationActivityDelegate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
                mANavigationActivityDelegate = null;
            }
            if (mANavigationActivityDelegate.onBack()) {
                return;
            }
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        Parcelable parcelable;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        setFlexBookingActivitySubcomponent(((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionFlexBookingActivityModule(this)));
        getFlexBookingActivitySubcomponent().inject(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        setPartySelectionSubcomponentBuilder(getFlexBookingActivitySubcomponent().getPartySubComponentBuilder());
        setJamSubcomponentBuilder(getFlexBookingActivitySubcomponent().getJAMSubComponentBuilder());
        setContentView(R.layout.activity_orion_booking_flow);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_PRODUCT_SELECTION, OrionFlexBookingFlowConfig.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_PRODUCT_SELECTION);
            if (!(parcelableExtra instanceof OrionFlexBookingFlowConfig)) {
                parcelableExtra = null;
            }
            parcelable = (OrionFlexBookingFlowConfig) parcelableExtra;
        }
        this.config = (OrionFlexBookingFlowConfig) parcelable;
        getUniversalCheckoutDataManager().startContentBundleDownloadProcessForUCBundle(this);
        getViewModel().getState().observe(this, new OrionFlexBookingFlowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.booking.flex.b
            public final Object invoke(Object obj) {
                return OrionFlexBookingFlowActivity.onCreate$lambda$0(this.a, savedInstanceState, (OrionFlexBookingFlowViewModel.UiState) obj);
            }
        }));
        getViewModel().startFlow();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider
    public void setFlexBookingActivitySubcomponent(@NotNull OrionFlexBookingActivitySubcomponent orionFlexBookingActivitySubcomponent) {
        Intrinsics.checkNotNullParameter(orionFlexBookingActivitySubcomponent, "<set-?>");
        this.flexBookingActivitySubcomponent = orionFlexBookingActivitySubcomponent;
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider
    public void setJamSubcomponentBuilder(@NotNull OrionJamSubcomponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.jamSubcomponentBuilder = builder;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider(@NotNull OrionFlexBookingNavigationMachineProvider orionFlexBookingNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(orionFlexBookingNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = orionFlexBookingNavigationMachineProvider;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter
    public void setOnCloseButtonClickListener(@NotNull Function0<Unit> closeButtonClickListener) {
        Intrinsics.checkNotNullParameter(closeButtonClickListener, "closeButtonClickListener");
        this.closeButtonClickListener = closeButtonClickListener;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider
    public void setPartySelectionSubcomponentBuilder(@NotNull OrionPartySelectionSubcomponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.partySelectionSubcomponentBuilder = builder;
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

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionFlexBookingFlowViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    public void onNavigation(@Nullable OrionNavigationScreenType beforeScreenType, @NotNull OrionNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig;
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> mANavigationFlow = this.flow;
        if (mANavigationFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flow");
            mANavigationFlow = null;
        }
        if (afterScreenType == mANavigationFlow.getStartingScreenType() && directionType == MANavigationDirectionType.BACKWARD) {
            finish();
            return;
        }
        MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> mANavigationFlow2 = this.flow;
        if (mANavigationFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flow");
            mANavigationFlow2 = null;
        }
        if (afterScreenType == mANavigationFlow2.getStartingScreenType() || afterScreenType == OrionNavigationScreenType.SELECTION_CONFIRMED) {
            orionFlexBookingFlowConfig = this.config;
            if (orionFlexBookingFlowConfig != null && orionFlexBookingFlowConfig.getShowCloseIcon()) {
                addCloseXNavigationIcon();
                return;
            }
        } else {
            MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
            if (mANavigationStateMachine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                mANavigationStateMachine = null;
            }
            if (mANavigationStateMachine.getNavigationHistory().isEmpty()) {
                orionFlexBookingFlowConfig = this.config;
                if (orionFlexBookingFlowConfig != null) {
                    addCloseXNavigationIcon();
                    return;
                }
            } else {
                MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine2 = this.navStateMachine;
                if (mANavigationStateMachine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                    mANavigationStateMachine2 = null;
                }
                if (mANavigationStateMachine2.getNavigationHistory().contains(afterScreenType)) {
                    MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine3 = this.navStateMachine;
                    if (mANavigationStateMachine3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                        mANavigationStateMachine3 = null;
                    }
                    if (mANavigationStateMachine3.getNavigationHistory().size() == 1) {
                        orionFlexBookingFlowConfig = this.config;
                        if (orionFlexBookingFlowConfig != null) {
                            addCloseXNavigationIcon();
                            return;
                        }
                    }
                }
            }
        }
        if (afterScreenType == OrionNavigationScreenType.REVIEW_SELECTION) {
            addCloseXNavigationIcon();
            return;
        }
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }
}
