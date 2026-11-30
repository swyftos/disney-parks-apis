package com.disney.wdpro.ma.orion.ui.purchase.individual;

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
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponent;
import com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.di.OrionActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponent;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualPurchaseNavigationFlows;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di.OrionIndividualPurchaseNavigationMachineProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponent;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivityModule;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.model.MAParkExperience;
import com.disney.wdpro.ma.support.navigation.BackAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationActivityDelegate;
import com.disney.wdpro.ma.support.navigation.MANavigationDirectionType;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.time.LocalTime;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 ®\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072(\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e0\bj\u0002`\u000f2\b\u0012\u0004\u0012\u00020\f0\u00102\u00020\u0011:\u0004¯\u0001®\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ1\u0010!\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010\u0013J\u0019\u0010%\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0015¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001aH\u0017¢\u0006\u0004\b.\u0010\u0013J\u000f\u0010/\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u0010\u0013J\u0017\u00101\u001a\u00020\u001a2\u0006\u00100\u001a\u00020*H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J1\u0010;\u001a\u00020\u001a2\n\u00107\u001a\u0006\u0012\u0002\b\u0003062\u0006\u00108\u001a\u00020\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n09H\u0016¢\u0006\u0004\b;\u0010<J)\u0010A\u001a\u00020\u001a2\b\u0010=\u001a\u0004\u0018\u00010\f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u001d\u0010E\u001a\u00020\u001a2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0CH\u0016¢\u0006\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010s\u001a\b\u0012\u0004\u0012\u00020r0j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010m\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b \u0010\u0099\u0001R1\u0010\u009c\u0001\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u009a\u0001j\u0003`\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R1\u0010 \u0001\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u009e\u0001j\u0003`\u009f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001f\u0010D\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010¤\u0001R \u0010©\u0001\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R \u0010\u00ad\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010¦\u0001\u001a\u0006\b«\u0001\u0010¬\u0001¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OnCloseButtonClickListenerSetter;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;", "state", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;", "selectionConfig", "", "navigateToNextScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;)V", "launchEligibilityScreen", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;)V", "launchIntroScreen", "flow", "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "handleBackNavigation", "addCloseXNavigationIcon", "onCreate", "(Landroid/os/Bundle;)V", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", OrionDeepLinkConstants.FINISH_KEY, "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "Lkotlin/Function0;", "closeButtonClickListener", "setOnCloseButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;", "selectionActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;", "getSelectionActivitySubComponent", "()Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;", "setSelectionActivitySubComponent", "(Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "partySelectionSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "getPartySelectionSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "setPartySelectionSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "deadEndSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "getDeadEndSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "setDeadEndSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "jamSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "getJamSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "setJamSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponent$Builder;", "paymentConfirmedSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponent$Builder;", "getPaymentConfirmedSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponent$Builder;", "setPaymentConfirmedSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponent$Builder;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "paymentFailureviewModelFactory", "getPaymentFailureviewModelFactory", "setPaymentFailureviewModelFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/di/OrionIndividualPurchaseNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/di/OrionIndividualPurchaseNavigationMachineProvider;", "getNavigationMachineProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/di/OrionIndividualPurchaseNavigationMachineProvider;", "setNavigationMachineProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/di/OrionIndividualPurchaseNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "maFacilityRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "getMaFacilityRepository", "()Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "setMaFacilityRepository", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;)V", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionMAIndividualNavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "config", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;", "Lkotlin/jvm/functions/Function0;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel;", "viewModel", "paymentFailureViewModel$delegate", "getPaymentFailureViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "paymentFailureViewModel", "Companion", "OrionSelectionConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionIndividualPurchaseFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionIndividualPurchaseFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity\n+ 2 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,345:1\n34#2,14:346\n16#3,3:360\n19#3:364\n16#3,3:365\n19#3:369\n16#4:363\n16#4:368\n*S KotlinDebug\n*F\n+ 1 OrionIndividualPurchaseFlowActivity.kt\ncom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity\n*L\n317#1:346,14\n119#1:360,3\n119#1:364\n122#1:365,3\n122#1:369\n119#1:363\n122#1:368\n*E\n"})
public final class OrionIndividualPurchaseFlowActivity extends DaggerOptionalFoundationStackActivity implements OrionSelectionActivitySubComponentProvider, OrionPartySelectionSubcomponentBuilderProvider, OrionDeadEndSubcomponentBuilderProvider, OrionJamSubcomponentBuilderProvider, OrionPaymentConfirmedSubcomponentBuilderProvider, ScreenNavigationHelper, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>, MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType>, OnCloseButtonClickListenerSetter {

    @NotNull
    private static final String ARG_PRODUCT_SELECTION = "ARG_PRODUCT_SELECTION";

    @Nullable
    private Function0<Unit> closeButtonClickListener;

    @Nullable
    private OrionSelectionConfig config;
    public OrionDeadEndSubcomponent.Builder deadEndSubcomponentBuilder;
    private MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> flow;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    public OrionJamSubcomponent.Builder jamSubcomponentBuilder;

    @Inject
    public MAFacilityRepositoryImpl maFacilityRepository;
    private MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public OrionIndividualPurchaseNavigationMachineProvider navigationMachineProvider;
    public OrionPartySelectionSubcomponent.Builder partySelectionSubcomponentBuilder;
    public OrionPaymentConfirmedSubcomponent.Builder paymentConfirmedSubcomponentBuilder;

    @Inject
    public MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel> paymentFailureviewModelFactory;
    public OrionSelectionActivitySubComponent selectionActivitySubComponent;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Inject
    public MAViewModelFactory<OrionPurchaseFlowViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.f
        public final Object invoke() {
            return OrionIndividualPurchaseFlowActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: paymentFailureViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paymentFailureViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.g
        public final Object invoke() {
            return OrionIndividualPurchaseFlowActivity.paymentFailureViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$Companion;", "", "<init>", "()V", OrionIndividualPurchaseFlowActivity.ARG_PRODUCT_SELECTION, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "orionSelectionConfig", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionSelectionConfig orionSelectionConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orionSelectionConfig, "orionSelectionConfig");
            Intent intent = new Intent(context, (Class<?>) OrionIndividualPurchaseFlowActivity.class);
            intent.putExtra(OrionIndividualPurchaseFlowActivity.ARG_PRODUCT_SELECTION, orionSelectionConfig);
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
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.e
            public final Object invoke() {
                return OrionIndividualPurchaseFlowActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity) {
        Function0<Unit> function0 = orionIndividualPurchaseFlowActivity.closeButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        orionIndividualPurchaseFlowActivity.getGlobalCtaAnalyticsHelper().trackCloseAction(OrionAnalyticsProductType.INDIVIDUAL);
        orionIndividualPurchaseFlowActivity.finish();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionSelectionConfig orionSelectionConfig) {
        return INSTANCE.createIntent(context, orionSelectionConfig);
    }

    private final OrionSelectTimePaymentFailureScreenRefreshViewModel getPaymentFailureViewModel() {
        return (OrionSelectTimePaymentFailureScreenRefreshViewModel) this.paymentFailureViewModel.getValue();
    }

    private final OrionPurchaseFlowViewModel getViewModel() {
        return (OrionPurchaseFlowViewModel) this.viewModel.getValue();
    }

    private final void handleBackNavigation() {
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (mANavigationActivityDelegate.onBack()) {
            return;
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    private final void launchEligibilityScreen(Bundle savedInstanceState, final OrionSelectionConfig selectionConfig) {
        final MAFacility mAFacility = (MAFacility) ResultKt.getData(getMaFacilityRepository().findWithId(selectionConfig.getFacilityInfo().getDbId()));
        if (mAFacility instanceof MAParkExperience) {
            startNav(savedInstanceState, OrionIndividualPurchaseNavigationFlows.OrionIndividualPurchaseHasSeenIntroFlow.INSTANCE.m498flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.d
                public final Object invoke() {
                    return OrionIndividualPurchaseFlowActivity.launchEligibilityScreen$lambda$0(selectionConfig, mAFacility, this);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionIndividualNavigationScreenAction launchEligibilityScreen$lambda$0(OrionSelectionConfig orionSelectionConfig, MAFacility mAFacility, OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity) {
        MAParkExperience mAParkExperience = (MAParkExperience) mAFacility;
        return new OrionIndividualNavigationScreenAction.EligibilityAction(orionSelectionConfig.getProductId(), mAFacility.getName(), TimeExtensionsKt.toLocalDateTime(orionIndividualPurchaseFlowActivity.getTime()).toLocalTime(), mAParkExperience.getParkName(), mAParkExperience.getParkId(), orionSelectionConfig.getCompletionDeepLink(), orionSelectionConfig.getFacilityInfo(), OrionProductType.INDIVIDUAL, orionSelectionConfig.getAvailTime(), orionSelectionConfig.getOnboardedGuestIds());
    }

    private final void launchIntroScreen(Bundle savedInstanceState, final OrionSelectionConfig selectionConfig) {
        final MAFacility mAFacility = (MAFacility) ResultKt.getData(getMaFacilityRepository().findWithId(selectionConfig.getFacilityInfo().getDbId()));
        if (mAFacility instanceof MAParkExperience) {
            startNav(savedInstanceState, OrionIndividualPurchaseNavigationFlows.OrionIndividualPurchaseHasNotSeenIntroFlow.INSTANCE.m497flow(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.a
                public final Object invoke() {
                    return OrionIndividualPurchaseFlowActivity.launchIntroScreen$lambda$0(selectionConfig, mAFacility);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionIndividualNavigationScreenAction launchIntroScreen$lambda$0(OrionSelectionConfig orionSelectionConfig, MAFacility mAFacility) {
        MAParkExperience mAParkExperience = (MAParkExperience) mAFacility;
        return new OrionIndividualNavigationScreenAction.IntroAction(orionSelectionConfig.getFacilityInfo(), mAFacility.getName(), orionSelectionConfig.getAvailTime(), mAParkExperience.getParkName(), mAParkExperience.getParkId(), OrionProductType.INDIVIDUAL, orionSelectionConfig.getOnboardedGuestIds(), orionSelectionConfig.getProductId(), orionSelectionConfig.getAvailTime(), orionSelectionConfig.getCompletionDeepLink(), orionSelectionConfig.getShowCloseIcon(), "0");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(Bundle savedInstanceState, OrionPurchaseFlowViewModel.UiState state, OrionSelectionConfig selectionConfig) throws NoWhenBranchMatchedException {
        if (state instanceof OrionPurchaseFlowViewModel.UiState.GoToIntro) {
            launchIntroScreen(savedInstanceState, selectionConfig);
        } else if (state instanceof OrionPurchaseFlowViewModel.UiState.GoToEligibility) {
            launchEligibilityScreen(savedInstanceState, selectionConfig);
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("navigateToNextScreen processed a null state"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$0(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, Bundle bundle, OrionPurchaseFlowViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionSelectionConfig orionSelectionConfig = orionIndividualPurchaseFlowActivity.config;
        if (orionSelectionConfig != null) {
            orionIndividualPurchaseFlowActivity.navigateToNextScreen(bundle, uiState, orionSelectionConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$1(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity, OrionSelectTimePaymentFailureScreenRefreshViewModel.IndividualPurchaseUiState individualPurchaseUiState) throws NoWhenBranchMatchedException {
        if (!(individualPurchaseUiState instanceof OrionSelectTimePaymentFailureScreenRefreshViewModel.IndividualPurchaseUiState.PurchaseFailed)) {
            throw new NoWhenBranchMatchedException();
        }
        orionIndividualPurchaseFlowActivity.handleBackNavigation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionSelectTimePaymentFailureScreenRefreshViewModel paymentFailureViewModel_delegate$lambda$0(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity) {
        return (OrionSelectTimePaymentFailureScreenRefreshViewModel) v1.f(orionIndividualPurchaseFlowActivity, orionIndividualPurchaseFlowActivity.getPaymentFailureviewModelFactory()).a(OrionSelectTimePaymentFailureScreenRefreshViewModel.class);
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> flow) {
        this.flow = flow;
        this.navStateMachine = getNavigationMachineProvider$orion_ui_release().get(this, flow);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPurchaseFlowViewModel viewModel_delegate$lambda$0(OrionIndividualPurchaseFlowActivity orionIndividualPurchaseFlowActivity) {
        return (OrionPurchaseFlowViewModel) v1.f(orionIndividualPurchaseFlowActivity, orionIndividualPurchaseFlowActivity.getViewModelFactory()).a(OrionPurchaseFlowViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponentBuilderProvider
    @NotNull
    public OrionDeadEndSubcomponent.Builder getDeadEndSubcomponentBuilder() {
        OrionDeadEndSubcomponent.Builder builder = this.deadEndSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deadEndSubcomponentBuilder");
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
    public final MAFacilityRepositoryImpl getMaFacilityRepository() {
        MAFacilityRepositoryImpl mAFacilityRepositoryImpl = this.maFacilityRepository;
        if (mAFacilityRepositoryImpl != null) {
            return mAFacilityRepositoryImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maFacilityRepository");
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
    public final OrionIndividualPurchaseNavigationMachineProvider getNavigationMachineProvider$orion_ui_release() {
        OrionIndividualPurchaseNavigationMachineProvider orionIndividualPurchaseNavigationMachineProvider = this.navigationMachineProvider;
        if (orionIndividualPurchaseNavigationMachineProvider != null) {
            return orionIndividualPurchaseNavigationMachineProvider;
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

    @Override // com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponentBuilderProvider
    @NotNull
    public OrionPaymentConfirmedSubcomponent.Builder getPaymentConfirmedSubcomponentBuilder() {
        OrionPaymentConfirmedSubcomponent.Builder builder = this.paymentConfirmedSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentConfirmedSubcomponentBuilder");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel> getPaymentFailureviewModelFactory() {
        MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel> mAViewModelFactory = this.paymentFailureviewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentFailureviewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider
    @NotNull
    public OrionSelectionActivitySubComponent getSelectionActivitySubComponent() {
        OrionSelectionActivitySubComponent orionSelectionActivitySubComponent = this.selectionActivitySubComponent;
        if (orionSelectionActivitySubComponent != null) {
            return orionSelectionActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectionActivitySubComponent");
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
    public final MAViewModelFactory<OrionPurchaseFlowViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionPurchaseFlowViewModel> mAViewModelFactory = this.viewModelFactory;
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
        MANavigationActivityDelegate<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof OrionIndividualNavigationScreenAction) {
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
        getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.INDIVIDUAL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionActivitySubComponent activitySubComponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        setSelectionActivitySubComponent(activitySubComponent.plus(new OrionSelectionActivityModule(this, cVar)));
        getSelectionActivitySubComponent().inject(this);
        setPartySelectionSubcomponentBuilder(getSelectionActivitySubComponent().getPartySubComponentBuilder());
        setDeadEndSubcomponentBuilder(getSelectionActivitySubComponent().getDeadEndSubComponentBuilder());
        setJamSubcomponentBuilder(getSelectionActivitySubComponent().getJamSubComponentBuilder());
        setPaymentConfirmedSubcomponentBuilder(getSelectionActivitySubComponent().getPaymentConfirmedSubComponentBuilder());
        setContentView(R.layout.activity_orion_purchase_flow);
        this.config = (OrionSelectionConfig) getIntent().getParcelableExtra(ARG_PRODUCT_SELECTION);
        getUniversalCheckoutDataManager().startContentBundleDownloadProcessForUCBundle(this);
        getViewModel().getState().observe(this, new s0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionIndividualPurchaseFlowActivity.onCreate$lambda$0(this.a, savedInstanceState, (OrionPurchaseFlowViewModel.UiState) obj);
            }
        });
        getViewModel().startFlow();
        getPaymentFailureViewModel().getState().observe(this, new OrionIndividualPurchaseFlowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.c
            public final Object invoke(Object obj) {
                return OrionIndividualPurchaseFlowActivity.onCreate$lambda$1(this.a, (OrionSelectTimePaymentFailureScreenRefreshViewModel.IndividualPurchaseUiState) obj);
            }
        }));
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        OrionSelectionConfig orionSelectionConfig = (OrionSelectionConfig) intent.getParcelableExtra(ARG_PRODUCT_SELECTION);
        if (orionSelectionConfig == null || !orionSelectionConfig.getFinish()) {
            return;
        }
        finish();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponentBuilderProvider
    public void setDeadEndSubcomponentBuilder(@NotNull OrionDeadEndSubcomponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.deadEndSubcomponentBuilder = builder;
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

    public final void setMaFacilityRepository(@NotNull MAFacilityRepositoryImpl mAFacilityRepositoryImpl) {
        Intrinsics.checkNotNullParameter(mAFacilityRepositoryImpl, "<set-?>");
        this.maFacilityRepository = mAFacilityRepositoryImpl;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider$orion_ui_release(@NotNull OrionIndividualPurchaseNavigationMachineProvider orionIndividualPurchaseNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(orionIndividualPurchaseNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = orionIndividualPurchaseNavigationMachineProvider;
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

    public void setPaymentConfirmedSubcomponentBuilder(@NotNull OrionPaymentConfirmedSubcomponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.paymentConfirmedSubcomponentBuilder = builder;
    }

    public final void setPaymentFailureviewModelFactory(@NotNull MAViewModelFactory<OrionSelectTimePaymentFailureScreenRefreshViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.paymentFailureviewModelFactory = mAViewModelFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider
    public void setSelectionActivitySubComponent(@NotNull OrionSelectionActivitySubComponent orionSelectionActivitySubComponent) {
        Intrinsics.checkNotNullParameter(orionSelectionActivitySubComponent, "<set-?>");
        this.selectionActivitySubComponent = orionSelectionActivitySubComponent;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionPurchaseFlowViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public void onNavigation(@Nullable OrionNavigationScreenType beforeScreenType, @NotNull OrionNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        OrionSelectionConfig orionSelectionConfig;
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        if (afterScreenType == OrionNavigationScreenType.INDIVIDUAL_ROUTING && directionType == MANavigationDirectionType.BACKWARD) {
            finish();
            return;
        }
        MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> mANavigationFlow = this.flow;
        if (mANavigationFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flow");
            mANavigationFlow = null;
        }
        if (afterScreenType == mANavigationFlow.getStartingScreenType() || afterScreenType == OrionNavigationScreenType.ONE_CLICK_PURCHASE_ORDER_CONFIRMED) {
            orionSelectionConfig = this.config;
            if (orionSelectionConfig != null && orionSelectionConfig.getShowCloseIcon()) {
                addCloseXNavigationIcon();
                return;
            }
        } else {
            MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
            if (mANavigationStateMachine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                mANavigationStateMachine = null;
            }
            if (mANavigationStateMachine.getNavigationHistory().isEmpty()) {
                orionSelectionConfig = this.config;
                if (orionSelectionConfig != null) {
                    addCloseXNavigationIcon();
                    return;
                }
            } else {
                MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine2 = this.navStateMachine;
                if (mANavigationStateMachine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                    mANavigationStateMachine2 = null;
                }
                if (mANavigationStateMachine2.getNavigationHistory().contains(afterScreenType)) {
                    MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> mANavigationStateMachine3 = this.navStateMachine;
                    if (mANavigationStateMachine3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
                        mANavigationStateMachine3 = null;
                    }
                    if (mANavigationStateMachine3.getNavigationHistory().size() == 1) {
                        orionSelectionConfig = this.config;
                        if (orionSelectionConfig != null) {
                            addCloseXNavigationIcon();
                            return;
                        }
                    }
                }
            }
        }
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity$OrionSelectionConfig;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", OrionDeepLinkConstants.FINISH_KEY, "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/util/List;Ljava/lang/String;ZZ)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getOnboardedGuestIds", "()Ljava/util/List;", "getCompletionDeepLink", "getShowCloseIcon", "()Z", "getFinish", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectionConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionSelectionConfig> CREATOR = new Creator();

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;
        private final boolean finish;

        @NotNull
        private final List<String> onboardedGuestIds;

        @NotNull
        private final String productId;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionSelectionConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionSelectionConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string2 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new OrionSelectionConfig(orionFacilityInfoCreateFromParcel, string, localTime, arrayListCreateStringArrayList, string2, z, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionSelectionConfig[] newArray(int i) {
                return new OrionSelectionConfig[i];
            }
        }

        public OrionSelectionConfig(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @NotNull List<String> list, @Nullable String str2, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
            this.facilityInfo = orionFacilityInfo;
            this.productId = str;
            this.availTime = localTime;
            this.onboardedGuestIds = list;
            this.completionDeepLink = str2;
            this.showCloseIcon = z;
            this.finish = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionSelectionConfig copy$default(OrionSelectionConfig orionSelectionConfig, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, List list, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = orionSelectionConfig.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = orionSelectionConfig.productId;
            }
            if ((i & 4) != 0) {
                localTime = orionSelectionConfig.availTime;
            }
            if ((i & 8) != 0) {
                list = orionSelectionConfig.onboardedGuestIds;
            }
            if ((i & 16) != 0) {
                str2 = orionSelectionConfig.completionDeepLink;
            }
            if ((i & 32) != 0) {
                z = orionSelectionConfig.showCloseIcon;
            }
            if ((i & 64) != 0) {
                z2 = orionSelectionConfig.finish;
            }
            boolean z3 = z;
            boolean z4 = z2;
            String str3 = str2;
            LocalTime localTime2 = localTime;
            return orionSelectionConfig.copy(orionFacilityInfo, str, localTime2, list, str3, z3, z4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final List<String> component4() {
            return this.onboardedGuestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getFinish() {
            return this.finish;
        }

        @NotNull
        public final OrionSelectionConfig copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String productId, @NotNull LocalTime availTime, @NotNull List<String> onboardedGuestIds, @Nullable String completionDeepLink, boolean showCloseIcon, boolean finish) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
            return new OrionSelectionConfig(facilityInfo, productId, availTime, onboardedGuestIds, completionDeepLink, showCloseIcon, finish);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectionConfig)) {
                return false;
            }
            OrionSelectionConfig orionSelectionConfig = (OrionSelectionConfig) other;
            return Intrinsics.areEqual(this.facilityInfo, orionSelectionConfig.facilityInfo) && Intrinsics.areEqual(this.productId, orionSelectionConfig.productId) && Intrinsics.areEqual(this.availTime, orionSelectionConfig.availTime) && Intrinsics.areEqual(this.onboardedGuestIds, orionSelectionConfig.onboardedGuestIds) && Intrinsics.areEqual(this.completionDeepLink, orionSelectionConfig.completionDeepLink) && this.showCloseIcon == orionSelectionConfig.showCloseIcon && this.finish == orionSelectionConfig.finish;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        public final boolean getFinish() {
            return this.finish;
        }

        @NotNull
        public final List<String> getOnboardedGuestIds() {
            return this.onboardedGuestIds;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            int iHashCode = ((((((this.facilityInfo.hashCode() * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.onboardedGuestIds.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + Boolean.hashCode(this.finish);
        }

        @NotNull
        public String toString() {
            return "OrionSelectionConfig(facilityInfo=" + this.facilityInfo + ", productId=" + this.productId + ", availTime=" + this.availTime + ", onboardedGuestIds=" + this.onboardedGuestIds + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", finish=" + this.finish + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeStringList(this.onboardedGuestIds);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            dest.writeInt(this.finish ? 1 : 0);
        }

        public /* synthetic */ OrionSelectionConfig(OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, List list, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFacilityInfo, str, localTime, list, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
        }
    }
}
