package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.q;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.di.OrionActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationFlows;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationMachineProvider;
import com.disney.wdpro.ma.orion.ui.pricing_segments.mapper.OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivityModule;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.support.core.R;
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
import java.time.LocalDate;
import java.util.ArrayList;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u008d\u00012\u00020\u00012\u00020\u00022\u00020\u00032(\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u0002`\n0\u0004j\u0002`\u000b2\b\u0012\u0004\u0012\u00020\b0\f:\u0004\u008e\u0001\u008d\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u0002`\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0017\u0010\"\u001a\n !*\u0004\u0018\u00010 0 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u000eJ\u0019\u0010%\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b%\u0010\u0013J)\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0015¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0011H\u0017¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010\u000eJ\u0017\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020)H\u0014¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J1\u0010:\u001a\u00020\u00112\n\u00106\u001a\u0006\u0012\u0002\b\u0003052\u0006\u00107\u001a\u00020\u00052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000608H\u0016¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u00010\b2\u0006\u0010=\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u0002`\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010{R,\u0010~\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060|j\u0002`}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR1\u0010\u0082\u0001\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u0080\u0001j\u0003`\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010\u0084\u0001R \u0010\u0089\u0001\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initializeNavigator", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowViewModel$UiState;", "state", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;", "config", "navigateToNextScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowViewModel$UiState;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;)V", "launchRouter", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;)V", "flow", "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "handleBackNavigation", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "kotlin.jvm.PlatformType", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "addCloseXNavigationIcon", "onCreate", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", OrionDeepLinkConstants.FINISH_KEY, "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;", "geniePlusPurchaseActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;", "getGeniePlusPurchaseActivitySubComponent", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;", "setGeniePlusPurchaseActivitySubComponent", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationMachineProvider;", "getNavigationMachineProvider", "()Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationMachineProvider;", "setNavigationMachineProvider", "(Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "guestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "getGuestModelMapper", "()Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "setGuestModelMapper", "(Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;)V", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;", "listOfSegmentsMapper", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;", "getListOfSegmentsMapper", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;", "setListOfSegmentsMapper", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;)V", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionMAGeniePlusV2PurchaseNavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowViewModel;", "viewModel", "", "isOrderConfirmed", "Z", "Companion", "OrionGeniePlusV2PurchaseFlowConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2PurchaseFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PurchaseFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity\n+ 2 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,318:1\n34#2,14:319\n16#3,3:333\n19#3:337\n16#4:336\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PurchaseFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity\n*L\n290#1:319,14\n90#1:333,3\n90#1:337\n90#1:336\n*E\n"})
public final class OrionGeniePlusV2PurchaseFlowActivity extends DaggerOptionalFoundationStackActivity implements OrionGeniePlusV2PurchaseActivitySubcomponentProvider, ScreenNavigationHelper, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>, MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType> {

    @NotNull
    private static final String ARG_PRODUCT_SELECTION = "ARG_PRODUCT_SELECTION";
    public static final int CHECKOUT_CANCELED_RESULT_CODE = 100;
    public static final int FLOW_CANCELED_REQUEST_CODE = 10000;
    public static final int ORDER_COMPLETED_RESULT_CODE = 101;

    @Nullable
    private OrionGeniePlusV2PurchaseFlowConfig config;
    private MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> flow;
    public OrionGeniePlusV2PurchaseActivitySubcomponent geniePlusPurchaseActivitySubComponent;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @Inject
    public OrionDomainGuestModelToUiGuestModelMapper guestModelMapper;
    private boolean isOrderConfirmed;

    @Inject
    public OrionListOfSegmentsToMAPricingSegmentsNavDataMapper listOfSegmentsMapper;
    private MANavigationStateMachine<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public OrionGeniePlusV2PurchaseNavigationMachineProvider navigationMachineProvider;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.d
        public final Object invoke() {
            return OrionGeniePlusV2PurchaseFlowActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$Companion;", "", "<init>", "()V", OrionGeniePlusV2PurchaseFlowActivity.ARG_PRODUCT_SELECTION, "", "FLOW_CANCELED_REQUEST_CODE", "", "CHECKOUT_CANCELED_RESULT_CODE", "ORDER_COMPLETED_RESULT_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "orionGeniePlusPurchaseFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusPurchaseFlowConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orionGeniePlusPurchaseFlowConfig, "orionGeniePlusPurchaseFlowConfig");
            Intent intent = new Intent(context, (Class<?>) OrionGeniePlusV2PurchaseFlowActivity.class);
            intent.putExtra(OrionGeniePlusV2PurchaseFlowActivity.ARG_PRODUCT_SELECTION, orionGeniePlusPurchaseFlowConfig);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon() {
        MANavigationIcon navigationIcon = getNavigationIconFactory().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = getHeader();
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.e
            public final Object invoke() {
                return OrionGeniePlusV2PurchaseFlowActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity) {
        orionGeniePlusV2PurchaseFlowActivity.getGlobalCtaAnalyticsHelper().trackCloseAction(OrionAnalyticsProductType.GENIE_PLUS);
        if (orionGeniePlusV2PurchaseFlowActivity.isOrderConfirmed) {
            orionGeniePlusV2PurchaseFlowActivity.setResult(101);
        }
        orionGeniePlusV2PurchaseFlowActivity.finish();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig) {
        return INSTANCE.createIntent(context, orionGeniePlusV2PurchaseFlowConfig);
    }

    private final SnowballHeader getHeader() {
        return findViewById(R.id.toolbar);
    }

    private final OrionGeniePlusV2PurchaseFlowViewModel getViewModel() {
        return (OrionGeniePlusV2PurchaseFlowViewModel) this.viewModel.getValue();
    }

    private final void handleBackNavigation() {
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (mANavigationActivityDelegate.onBack()) {
            return;
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeNavigator(Bundle savedInstanceState) {
        com.disney.wdpro.commons.di.b application = getApplication();
        com.disney.wdpro.commons.di.b bVar = application instanceof com.disney.wdpro.commons.di.b ? application : null;
        com.disney.wdpro.commons.di.a aVarU = bVar != null ? bVar.u() : null;
        ((com.disney.wdpro.commons.d) this).navigator = new com.disney.wdpro.aligator.c(this, savedInstanceState, q.fragment_container, aVarU != null ? aVarU.d() : null);
    }

    private final void launchRouter(Bundle savedInstanceState, final OrionGeniePlusV2PurchaseFlowConfig config) {
        startNav(savedInstanceState, config.getHasSeenIntro() ? OrionGeniePlusV2PurchaseNavigationFlows.OrionGeniePlusV2PurchaseFlowWithoutIntro.INSTANCE.m490flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.b
            public final Object invoke() {
                return OrionGeniePlusV2PurchaseFlowActivity.launchRouter$lambda$0(config);
            }
        }) : OrionGeniePlusV2PurchaseNavigationFlows.OrionGeniePlusV2PurchaseFlowWithIntro.INSTANCE.m489flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.c
            public final Object invoke() {
                return OrionGeniePlusV2PurchaseFlowActivity.launchRouter$lambda$1(config);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseNavigationScreenAction launchRouter$lambda$0(OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig) {
        return new OrionGeniePlusV2PurchaseNavigationScreenAction.ViewedIntroAction(null, null, orionGeniePlusV2PurchaseFlowConfig.getOnboardedIds(), orionGeniePlusV2PurchaseFlowConfig.getCompletionDeepLink(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseNavigationScreenAction launchRouter$lambda$1(OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig) {
        return new OrionGeniePlusV2PurchaseNavigationScreenAction.GeniePlusV2Intro(null, orionGeniePlusV2PurchaseFlowConfig.getDateToSelect(), orionGeniePlusV2PurchaseFlowConfig.getOnboardedIds(), orionGeniePlusV2PurchaseFlowConfig.getCompletionDeepLink(), orionGeniePlusV2PurchaseFlowConfig.getShowCloseIcon(), orionGeniePlusV2PurchaseFlowConfig.getCollapseInfoSection(), orionGeniePlusV2PurchaseFlowConfig.getFlexBookingFlowConfig());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(Bundle savedInstanceState, OrionGeniePlusV2PurchaseFlowViewModel.UiState state, OrionGeniePlusV2PurchaseFlowConfig config) throws NoWhenBranchMatchedException {
        if (state instanceof OrionGeniePlusV2PurchaseFlowViewModel.UiState.GoToRouter) {
            launchRouter(savedInstanceState, config);
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("navigateToNextScreen processed null state"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$0(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity, Bundle bundle, OrionGeniePlusV2PurchaseFlowViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig = orionGeniePlusV2PurchaseFlowActivity.config;
        if (orionGeniePlusV2PurchaseFlowConfig != null) {
            orionGeniePlusV2PurchaseFlowActivity.navigateToNextScreen(bundle, uiState, orionGeniePlusV2PurchaseFlowConfig);
        }
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> flow) {
        this.flow = flow;
        this.navStateMachine = getNavigationMachineProvider().get(this, flow, getGuestModelMapper(), getListOfSegmentsMapper());
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseFlowViewModel viewModel_delegate$lambda$0(OrionGeniePlusV2PurchaseFlowActivity orionGeniePlusV2PurchaseFlowActivity) {
        return (OrionGeniePlusV2PurchaseFlowViewModel) v1.f(orionGeniePlusV2PurchaseFlowActivity, orionGeniePlusV2PurchaseFlowActivity.getViewModelFactory()).a(OrionGeniePlusV2PurchaseFlowViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig = this.config;
        if ((orionGeniePlusV2PurchaseFlowConfig == null || !orionGeniePlusV2PurchaseFlowConfig.getShowCloseIcon()) && !this.isOrderConfirmed) {
            return;
        }
        overridePendingTransition(com.disney.wdpro.ma.orion.ui.R.anim.do_nothing, com.disney.wdpro.ma.orion.ui.R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider
    @NotNull
    public OrionGeniePlusV2PurchaseActivitySubcomponent getGeniePlusPurchaseActivitySubComponent() {
        OrionGeniePlusV2PurchaseActivitySubcomponent orionGeniePlusV2PurchaseActivitySubcomponent = this.geniePlusPurchaseActivitySubComponent;
        if (orionGeniePlusV2PurchaseActivitySubcomponent != null) {
            return orionGeniePlusV2PurchaseActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geniePlusPurchaseActivitySubComponent");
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

    @NotNull
    public final OrionDomainGuestModelToUiGuestModelMapper getGuestModelMapper() {
        OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper = this.guestModelMapper;
        if (orionDomainGuestModelToUiGuestModelMapper != null) {
            return orionDomainGuestModelToUiGuestModelMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestModelMapper");
        return null;
    }

    @NotNull
    public final OrionListOfSegmentsToMAPricingSegmentsNavDataMapper getListOfSegmentsMapper() {
        OrionListOfSegmentsToMAPricingSegmentsNavDataMapper orionListOfSegmentsToMAPricingSegmentsNavDataMapper = this.listOfSegmentsMapper;
        if (orionListOfSegmentsToMAPricingSegmentsNavDataMapper != null) {
            return orionListOfSegmentsToMAPricingSegmentsNavDataMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listOfSegmentsMapper");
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
    public final OrionGeniePlusV2PurchaseNavigationMachineProvider getNavigationMachineProvider() {
        OrionGeniePlusV2PurchaseNavigationMachineProvider orionGeniePlusV2PurchaseNavigationMachineProvider = this.navigationMachineProvider;
        if (orionGeniePlusV2PurchaseNavigationMachineProvider != null) {
            return orionGeniePlusV2PurchaseNavigationMachineProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationMachineProvider");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @NotNull
    public com.disney.wdpro.aligator.c getNavigator() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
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
    public final MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel> mAViewModelFactory = this.viewModelFactory;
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
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof OrionGeniePlusV2PurchaseNavigationScreenAction) {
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
            Fragment fragmentN0 = getSupportFragmentManager().n0(com.disney.wdpro.ma.orion.ui.R.id.fragment_container);
            if (fragmentN0 != null) {
                fragmentN0.onActivityResult(requestCode, resultCode, data);
                return;
            }
            return;
        }
        ChangePartyActivityResultListener changePartyActivityResultListenerN0 = getSupportFragmentManager().n0(com.disney.wdpro.ma.orion.ui.R.id.fragment_container);
        ChangePartyActivityResultListener changePartyActivityResultListener = changePartyActivityResultListenerN0 instanceof ChangePartyActivityResultListener ? changePartyActivityResultListenerN0 : null;
        if (changePartyActivityResultListener != null) {
            changePartyActivityResultListener.onChangePartyActivityResult(resultCode, data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        if (this.isOrderConfirmed) {
            setResult(101);
        }
        handleBackNavigation();
        getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.GENIE_PLUS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        initializeNavigator(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionActivitySubComponent activitySubComponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        setGeniePlusPurchaseActivitySubComponent(activitySubComponent.plus(new OrionGeniePlusV2PurchaseActivityModule(this, cVar)));
        getGeniePlusPurchaseActivitySubComponent().inject(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        setContentView(com.disney.wdpro.ma.orion.ui.R.layout.activity_orion_purchase_flow);
        this.config = (OrionGeniePlusV2PurchaseFlowConfig) getIntent().getParcelableExtra(ARG_PRODUCT_SELECTION);
        getUniversalCheckoutDataManager().startContentBundleDownloadProcessForUCBundle(this);
        getViewModel().getState().observe(this, new s0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionGeniePlusV2PurchaseFlowActivity.onCreate$lambda$0(this.a, savedInstanceState, (OrionGeniePlusV2PurchaseFlowViewModel.UiState) obj);
            }
        });
        getViewModel().startFlow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig = (OrionGeniePlusV2PurchaseFlowConfig) intent.getParcelableExtra(ARG_PRODUCT_SELECTION);
        if (orionGeniePlusV2PurchaseFlowConfig == null || !orionGeniePlusV2PurchaseFlowConfig.getFinish()) {
            return;
        }
        setResult(100);
        finish();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider
    public void setGeniePlusPurchaseActivitySubComponent(@NotNull OrionGeniePlusV2PurchaseActivitySubcomponent orionGeniePlusV2PurchaseActivitySubcomponent) {
        Intrinsics.checkNotNullParameter(orionGeniePlusV2PurchaseActivitySubcomponent, "<set-?>");
        this.geniePlusPurchaseActivitySubComponent = orionGeniePlusV2PurchaseActivitySubcomponent;
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public final void setGuestModelMapper(@NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "<set-?>");
        this.guestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
    }

    public final void setListOfSegmentsMapper(@NotNull OrionListOfSegmentsToMAPricingSegmentsNavDataMapper orionListOfSegmentsToMAPricingSegmentsNavDataMapper) {
        Intrinsics.checkNotNullParameter(orionListOfSegmentsToMAPricingSegmentsNavDataMapper, "<set-?>");
        this.listOfSegmentsMapper = orionListOfSegmentsToMAPricingSegmentsNavDataMapper;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider(@NotNull OrionGeniePlusV2PurchaseNavigationMachineProvider orionGeniePlusV2PurchaseNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(orionGeniePlusV2PurchaseNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = orionGeniePlusV2PurchaseNavigationMachineProvider;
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

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionGeniePlusV2PurchaseFlowViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    public void onNavigation(@Nullable OrionNavigationScreenType beforeScreenType, @NotNull OrionNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig;
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        if (afterScreenType == OrionNavigationScreenType.GENIE_PLUS_PURCHASE_ROUTING_V2 && directionType == MANavigationDirectionType.BACKWARD) {
            finish();
            return;
        }
        if (afterScreenType == OrionNavigationScreenType.ONE_CLICK_PURCHASE_ORDER_CONFIRMED) {
            this.isOrderConfirmed = true;
            addCloseXNavigationIcon();
            return;
        }
        MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> mANavigationFlow = this.flow;
        if (mANavigationFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flow");
            mANavigationFlow = null;
        }
        if (afterScreenType == mANavigationFlow.getStartingScreenType()) {
            orionGeniePlusV2PurchaseFlowConfig = this.config;
            if (orionGeniePlusV2PurchaseFlowConfig != null && orionGeniePlusV2PurchaseFlowConfig.getShowCloseIcon()) {
                addCloseXNavigationIcon();
                return;
            }
        } else {
            MANavigationStateMachine<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
            if (mANavigationStateMachine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                mANavigationStateMachine = null;
            }
            if (mANavigationStateMachine.getNavigationHistory().isEmpty()) {
                orionGeniePlusV2PurchaseFlowConfig = this.config;
                if (orionGeniePlusV2PurchaseFlowConfig != null) {
                    addCloseXNavigationIcon();
                    return;
                }
            } else {
                MANavigationStateMachine<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine2 = this.navStateMachine;
                if (mANavigationStateMachine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                    mANavigationStateMachine2 = null;
                }
                if (mANavigationStateMachine2.getNavigationHistory().contains(afterScreenType)) {
                    MANavigationStateMachine<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine3 = this.navStateMachine;
                    if (mANavigationStateMachine3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                        mANavigationStateMachine3 = null;
                    }
                    if (mANavigationStateMachine3.getNavigationHistory().size() == 1) {
                        orionGeniePlusV2PurchaseFlowConfig = this.config;
                        if (orionGeniePlusV2PurchaseFlowConfig != null) {
                            addCloseXNavigationIcon();
                            return;
                        }
                    }
                }
            }
        }
        if (afterScreenType == OrionNavigationScreenType.GENIE_PLUS_REVIEW_DETAILS_V2) {
            addCloseXNavigationIcon();
            return;
        }
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003Je\u0010&\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity$OrionGeniePlusV2PurchaseFlowConfig;", "Landroid/os/Parcelable;", "onboardedIds", "", "", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "Ljava/time/LocalDate;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.FINISH_KEY, "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY, "<init>", "(Ljava/util/List;ZZLjava/time/LocalDate;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;Z)V", "getOnboardedIds", "()Ljava/util/List;", "getHasSeenIntro", "()Z", "getShowCloseIcon", "getDateToSelect", "()Ljava/time/LocalDate;", "getCompletionDeepLink", "()Ljava/lang/String;", "getFinish", "getFlexBookingFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "getCollapseInfoSection", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusV2PurchaseFlowConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionGeniePlusV2PurchaseFlowConfig> CREATOR = new Creator();
        private final boolean collapseInfoSection;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final LocalDate dateToSelect;
        private final boolean finish;

        @Nullable
        private final OrionFlexBookingFlowConfig flexBookingFlowConfig;
        private final boolean hasSeenIntro;

        @NotNull
        private final List<String> onboardedIds;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGeniePlusV2PurchaseFlowConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusV2PurchaseFlowConfig createFromParcel(Parcel parcel) {
                OrionFlexBookingFlowConfig orionFlexBookingFlowConfig;
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                boolean z2 = false;
                boolean z3 = true;
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                if (parcel.readInt() == 0) {
                    z3 = z2;
                }
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                boolean z4 = true;
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    z4 = z2;
                }
                OrionFlexBookingFlowConfig orionFlexBookingFlowConfigCreateFromParcel = parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() != 0) {
                    z = true;
                    orionFlexBookingFlowConfig = orionFlexBookingFlowConfigCreateFromParcel;
                } else {
                    orionFlexBookingFlowConfig = orionFlexBookingFlowConfigCreateFromParcel;
                    z = false;
                }
                return new OrionGeniePlusV2PurchaseFlowConfig(arrayListCreateStringArrayList, z2, z3, localDate, string, z4, orionFlexBookingFlowConfig, z);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusV2PurchaseFlowConfig[] newArray(int i) {
                return new OrionGeniePlusV2PurchaseFlowConfig[i];
            }
        }

        public OrionGeniePlusV2PurchaseFlowConfig(@NotNull List<String> list, boolean z, boolean z2, @Nullable LocalDate localDate, @Nullable String str, boolean z3, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z4) {
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.onboardedIds = list;
            this.hasSeenIntro = z;
            this.showCloseIcon = z2;
            this.dateToSelect = localDate;
            this.completionDeepLink = str;
            this.finish = z3;
            this.flexBookingFlowConfig = orionFlexBookingFlowConfig;
            this.collapseInfoSection = z4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusV2PurchaseFlowConfig copy$default(OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig, List list, boolean z, boolean z2, LocalDate localDate, String str, boolean z3, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orionGeniePlusV2PurchaseFlowConfig.onboardedIds;
            }
            if ((i & 2) != 0) {
                z = orionGeniePlusV2PurchaseFlowConfig.hasSeenIntro;
            }
            if ((i & 4) != 0) {
                z2 = orionGeniePlusV2PurchaseFlowConfig.showCloseIcon;
            }
            if ((i & 8) != 0) {
                localDate = orionGeniePlusV2PurchaseFlowConfig.dateToSelect;
            }
            if ((i & 16) != 0) {
                str = orionGeniePlusV2PurchaseFlowConfig.completionDeepLink;
            }
            if ((i & 32) != 0) {
                z3 = orionGeniePlusV2PurchaseFlowConfig.finish;
            }
            if ((i & 64) != 0) {
                orionFlexBookingFlowConfig = orionGeniePlusV2PurchaseFlowConfig.flexBookingFlowConfig;
            }
            if ((i & 128) != 0) {
                z4 = orionGeniePlusV2PurchaseFlowConfig.collapseInfoSection;
            }
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
            boolean z5 = z4;
            String str2 = str;
            boolean z6 = z3;
            return orionGeniePlusV2PurchaseFlowConfig.copy(list, z, z2, localDate, str2, z6, orionFlexBookingFlowConfig2, z5);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getFinish() {
            return this.finish;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getCollapseInfoSection() {
            return this.collapseInfoSection;
        }

        @NotNull
        public final OrionGeniePlusV2PurchaseFlowConfig copy(@NotNull List<String> onboardedIds, boolean hasSeenIntro, boolean showCloseIcon, @Nullable LocalDate dateToSelect, @Nullable String completionDeepLink, boolean finish, @Nullable OrionFlexBookingFlowConfig flexBookingFlowConfig, boolean collapseInfoSection) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new OrionGeniePlusV2PurchaseFlowConfig(onboardedIds, hasSeenIntro, showCloseIcon, dateToSelect, completionDeepLink, finish, flexBookingFlowConfig, collapseInfoSection);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusV2PurchaseFlowConfig)) {
                return false;
            }
            OrionGeniePlusV2PurchaseFlowConfig orionGeniePlusV2PurchaseFlowConfig = (OrionGeniePlusV2PurchaseFlowConfig) other;
            return Intrinsics.areEqual(this.onboardedIds, orionGeniePlusV2PurchaseFlowConfig.onboardedIds) && this.hasSeenIntro == orionGeniePlusV2PurchaseFlowConfig.hasSeenIntro && this.showCloseIcon == orionGeniePlusV2PurchaseFlowConfig.showCloseIcon && Intrinsics.areEqual(this.dateToSelect, orionGeniePlusV2PurchaseFlowConfig.dateToSelect) && Intrinsics.areEqual(this.completionDeepLink, orionGeniePlusV2PurchaseFlowConfig.completionDeepLink) && this.finish == orionGeniePlusV2PurchaseFlowConfig.finish && Intrinsics.areEqual(this.flexBookingFlowConfig, orionGeniePlusV2PurchaseFlowConfig.flexBookingFlowConfig) && this.collapseInfoSection == orionGeniePlusV2PurchaseFlowConfig.collapseInfoSection;
        }

        public final boolean getCollapseInfoSection() {
            return this.collapseInfoSection;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        public final boolean getFinish() {
            return this.finish;
        }

        @Nullable
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            int iHashCode = ((((this.onboardedIds.hashCode() * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
            LocalDate localDate = this.dateToSelect;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            String str = this.completionDeepLink;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.finish)) * 31;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            return ((iHashCode3 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0)) * 31) + Boolean.hashCode(this.collapseInfoSection);
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusV2PurchaseFlowConfig(onboardedIds=" + this.onboardedIds + ", hasSeenIntro=" + this.hasSeenIntro + ", showCloseIcon=" + this.showCloseIcon + ", dateToSelect=" + this.dateToSelect + ", completionDeepLink=" + this.completionDeepLink + ", finish=" + this.finish + ", flexBookingFlowConfig=" + this.flexBookingFlowConfig + ", collapseInfoSection=" + this.collapseInfoSection + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.onboardedIds);
            dest.writeInt(this.hasSeenIntro ? 1 : 0);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            dest.writeSerializable(this.dateToSelect);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.finish ? 1 : 0);
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            if (orionFlexBookingFlowConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFlexBookingFlowConfig.writeToParcel(dest, flags);
            }
            dest.writeInt(this.collapseInfoSection ? 1 : 0);
        }

        public /* synthetic */ OrionGeniePlusV2PurchaseFlowConfig(List list, boolean z, boolean z2, LocalDate localDate, String str, boolean z3, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, z, z2, (i & 8) != 0 ? null : localDate, (i & 16) != 0 ? null : str, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? null : orionFlexBookingFlowConfig, (i & 128) != 0 ? false : z4);
        }
    }
}
