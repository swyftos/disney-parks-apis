package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import android.net.Uri;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.PaymentConfirmedUiState;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamTransactionFlowType;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterViewModel;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.OrionPamPaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import j3.g3;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002cdBY\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\"J'\u0010(\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010\"J\u0011\u0010+\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u00100\u001a\u00020/2\b\b\u0002\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u0019H\u0002¢\u0006\u0004\b3\u0010\"J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u000204¢\u0006\u0004\b7\u00108R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00109R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010;R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010<R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010=R\u001e\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010>R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010@R\u0016\u0010A\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020$0H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020$0H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020$0W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020$0W8F¢\u0006\u0006\u001a\u0004\b[\u0010YR\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020M0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0019\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0]8F¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "legalNavigator", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/navigation/OrionPamPaymentConfirmationNavOutputs;", "navOutputs", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/OrionPamPaymentConfirmedAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/navigation/OrionPamPaymentConfirmationNavOutputs;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/OrionPamPaymentConfirmedAnalyticsHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderItemDetails;", "orderItemDetails", "", "trackImportantDetailAction", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderItemDetails;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "screenState", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "getConfirmedState", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dialActionClicked", "()V", "accessibilityDialActionClicked", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "productContentId", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "onSeeImportantDetailsClicked", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "handleCtaAction", "getNavigationDeeplink", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Loading;", "getLoadingState", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Loading;", "handleViewMyDayAction", "handlePlanAnotherDayAction", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "data", "Lkotlinx/coroutines/f2;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/navigation/OrionPamPaymentConfirmationNavOutputs;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/OrionPamPaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "navData", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "", "initialized", "Z", "Landroidx/lifecycle/r0;", "_phoneNumber", "Landroidx/lifecycle/r0;", "_accessibilityPhoneNumber", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;", "_screenTitleFlow", "Lzm0/d0;", "_uiState", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$LegalDetailInfo;", "legalDetailInfo$delegate", "Lkotlin/Lazy;", "getLegalDetailInfo", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$LegalDetailInfo;", "legalDetailInfo", "Landroidx/lifecycle/m0;", "getPhoneNumber", "()Landroidx/lifecycle/m0;", "phoneNumber", "getAccessibilityPhoneNumber", "accessibilityPhoneNumber", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenTitleFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "screenTitleFlow", "getUiStateFlow", "uiStateFlow", "PaymentConfirmedTitleDisplayState", "LegalDetailInfo", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,295:1\n295#2,2:296\n1563#2:298\n1634#2,3:299\n295#2,2:304\n295#2,2:306\n27#3,2:302\n29#3,3:308\n27#3,5:311\n27#3,5:316\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel\n*L\n163#1:296,2\n168#1:298\n168#1:299,3\n217#1:304,2\n218#1:306,2\n214#1:302,2\n214#1:308,3\n247#1:311,5\n269#1:316,5\n*E\n"})
public final class OrionPamPaymentConfirmedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<String> _accessibilityPhoneNumber;

    @NotNull
    private r0<String> _phoneNumber;

    @NotNull
    private final d0<PaymentConfirmedTitleDisplayState> _screenTitleFlow;

    @NotNull
    private final d0<PaymentConfirmedUiState> _uiState;

    @NotNull
    private final OrionPamPaymentConfirmedAnalyticsHelper analyticsHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @NotNull
    private final o crashHelper;
    private boolean initialized;

    /* JADX INFO: renamed from: legalDetailInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalDetailInfo;

    @NotNull
    private final OrionLegalDetailsScreenV2Navigator legalNavigator;
    private OrionPamPaymentConfirmedNavData navData;

    @NotNull
    private final OrionPamPaymentConfirmationNavOutputs navOutputs;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;
    private OrionPamPaymentConfirmedScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> screenContentRepository;

    @NotNull
    private final OrionPamPaymentConfirmedV2ViewTypeFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$LegalDetailInfo;", "", "flowType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;)V", "getFlowType", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDetailInfo {
        public static final int $stable = 0;

        @NotNull
        private final OrionPamPaymentAnalyticsConstants.FlowType flowType;

        public LegalDetailInfo(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            this.flowType = flowType;
        }

        public static /* synthetic */ LegalDetailInfo copy$default(LegalDetailInfo legalDetailInfo, OrionPamPaymentAnalyticsConstants.FlowType flowType, int i, Object obj) {
            if ((i & 1) != 0) {
                flowType = legalDetailInfo.flowType;
            }
            return legalDetailInfo.copy(flowType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPamPaymentAnalyticsConstants.FlowType getFlowType() {
            return this.flowType;
        }

        @NotNull
        public final LegalDetailInfo copy(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            return new LegalDetailInfo(flowType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegalDetailInfo) && this.flowType == ((LegalDetailInfo) other).flowType;
        }

        @NotNull
        public final OrionPamPaymentAnalyticsConstants.FlowType getFlowType() {
            return this.flowType;
        }

        public int hashCode() {
            return this.flowType.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegalDetailInfo(flowType=" + this.flowType + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentConfirmedTitleDisplayState {
        public static final int $stable = 0;

        @NotNull
        private final TextWithAccessibility title;

        public PaymentConfirmedTitleDisplayState(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ PaymentConfirmedTitleDisplayState copy$default(PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = paymentConfirmedTitleDisplayState.title;
            }
            return paymentConfirmedTitleDisplayState.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final PaymentConfirmedTitleDisplayState copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new PaymentConfirmedTitleDisplayState(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentConfirmedTitleDisplayState) && Intrinsics.areEqual(this.title, ((PaymentConfirmedTitleDisplayState) other).title);
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentConfirmedTitleDisplayState(title=" + this.title + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionPamPaymentConfirmedNavData.PurchaseType.values().length];
            try {
                iArr[OrionPamPaymentConfirmedNavData.PurchaseType.PAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPamPaymentConfirmedNavData.PurchaseType.PAM_PREMIER_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedViewModel$getConfirmedState$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedViewModel", f = "OrionPamPaymentConfirmedViewModel.kt", i = {0, 0}, l = {159}, m = "getConfirmedState", n = {"screenState", "orderDate"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamPaymentConfirmedViewModel.this.getConfirmedState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedViewModel$initFlow$1", f = "OrionPamPaymentConfirmedViewModel.kt", i = {1, 1, 2, 2, 3, 3, 4, 4}, l = {OppErrorCodes.SERVICES_UNAVAILABLE, 130, 132, 134, 134}, m = "invokeSuspend", n = {"result", "screenState", "result", "screenState", "result", "screenState", "result", "screenState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C01311 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionPamPaymentConfirmedNavData $data;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01311(OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData, Continuation<? super C01311> continuation) {
            super(2, continuation);
            this.$data = orionPamPaymentConfirmedNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamPaymentConfirmedViewModel.this.new C01311(this.$data, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:64:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:68:0x01ea A[PHI: r2 r3 r4 r5
  0x01ea: PHI (r2v16 zm0.d0) = (r2v15 zm0.d0), (r2v23 zm0.d0) binds: [B:66:0x01e7, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r3v34 java.lang.Object) = (r3v33 java.lang.Object), (r3v35 java.lang.Object) binds: [B:66:0x01e7, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r4v7 com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful) = 
  (r4v6 com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful)
  (r4v11 com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful)
 binds: [B:66:0x01e7, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r5v14 com.disney.wdpro.ma.support.core.result.Result) = (r5v13 com.disney.wdpro.ma.support.core.result.Result), (r5v19 com.disney.wdpro.ma.support.core.result.Result) binds: [B:66:0x01e7, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0200, code lost:
        
            if (r2.emit(r3, r28) == r1) goto L70;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object screenContent;
            OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent;
            Result result;
            OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful;
            d0 d0Var;
            PaymentConfirmedUiState.Loading loadingState$default;
            Result result2;
            OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful2;
            d0 d0Var2;
            Object confirmedState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (OrionPamPaymentConfirmedViewModel.this.initialized) {
                    return Unit.INSTANCE;
                }
                OrionPamPaymentConfirmedViewModel.this.navData = this.$data;
                Objects.toString(this.$data);
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionPamPaymentConfirmedViewModel.this.screenContentRepository;
                this.label = 1;
                screenContent = mAScreenContentSuspendRepository.getScreenContent(this);
                if (screenContent != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                screenContent = obj;
            } else {
                if (i == 2) {
                    orderConfirmedFetchSuccessful = (OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful) this.L$1;
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    d0Var = OrionPamPaymentConfirmedViewModel.this._uiState;
                    loadingState$default = OrionPamPaymentConfirmedViewModel.getLoadingState$default(OrionPamPaymentConfirmedViewModel.this, null, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderConfirmedFetchSuccessful;
                    this.label = 3;
                    if (d0Var.emit(loadingState$default, this) != coroutine_suspended) {
                        result2 = result;
                        orderConfirmedFetchSuccessful2 = orderConfirmedFetchSuccessful;
                        d0Var2 = OrionPamPaymentConfirmedViewModel.this._uiState;
                        OrionPamPaymentConfirmedViewModel orionPamPaymentConfirmedViewModel = OrionPamPaymentConfirmedViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                        this.L$2 = d0Var2;
                        this.label = 4;
                        confirmedState = orionPamPaymentConfirmedViewModel.getConfirmedState(orderConfirmedFetchSuccessful2, this);
                        if (confirmedState != coroutine_suspended) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                            this.L$2 = null;
                            this.label = 5;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    orderConfirmedFetchSuccessful = (OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful) this.L$1;
                    result2 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    orderConfirmedFetchSuccessful2 = orderConfirmedFetchSuccessful;
                    d0Var2 = OrionPamPaymentConfirmedViewModel.this._uiState;
                    OrionPamPaymentConfirmedViewModel orionPamPaymentConfirmedViewModel2 = OrionPamPaymentConfirmedViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                    this.L$2 = d0Var2;
                    this.label = 4;
                    confirmedState = orionPamPaymentConfirmedViewModel2.getConfirmedState(orderConfirmedFetchSuccessful2, this);
                    if (confirmedState != coroutine_suspended) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                        this.L$2 = null;
                        this.label = 5;
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    d0Var2 = (d0) this.L$2;
                    orderConfirmedFetchSuccessful2 = (OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful) this.L$1;
                    result2 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    confirmedState = obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                    this.L$2 = null;
                    this.label = 5;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            Result result3 = (Result) screenContent;
            if (result3 instanceof Result.Success) {
                OrionPamPaymentConfirmedViewModel.this.screenContent = (OrionPamPaymentConfirmedScreenContent) ((Result.Success) result3).getData();
                OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent2 = OrionPamPaymentConfirmedViewModel.this.screenContent;
                if (orionPamPaymentConfirmedScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPamPaymentConfirmedScreenContent = null;
                } else {
                    orionPamPaymentConfirmedScreenContent = orionPamPaymentConfirmedScreenContent2;
                }
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData = null;
                }
                PlanningOrderDomainModel purchasedProductDetails = orionPamPaymentConfirmedNavData.getPurchasedProductDetails();
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData2 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData2 = null;
                }
                OrionPamPaymentConfirmedNavData.OrderDetails orderDetails = orionPamPaymentConfirmedNavData2.getOrderDetails();
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$1 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$1 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$1(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$2 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$2 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$2(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData3 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData3 = null;
                }
                OrionPamPaymentConfirmedNavData.ContactDetails contactDetails = orionPamPaymentConfirmedNavData3.getContactDetails();
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData4 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData4 = null;
                }
                OrionPamPaymentConfirmedNavData.PriceDetails priceDetails = orionPamPaymentConfirmedNavData4.getPriceDetails();
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData5 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData5 = null;
                }
                List<OrionPamPaymentConfirmedNavData.PaymentDetails> paymentDetails = orionPamPaymentConfirmedNavData5.getPaymentDetails();
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData6 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData6 = null;
                }
                OrionPamPaymentConfirmedNavData.PurchaseType purchaseType = orionPamPaymentConfirmedNavData6.getPurchaseType();
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData7 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData7 = null;
                }
                String completionDeeplink = orionPamPaymentConfirmedNavData7.getCompletionDeeplink();
                boolean zIsModifyFlow = OrionPamPaymentConfirmedViewModel.this.pamFlowTypeRepository.getFlowType().isModifyFlow();
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$3 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$3 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$3(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$4 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$4 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$4(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$5 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$5 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$5(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$6 orionPamPaymentConfirmedViewModel$initFlow$1$screenState$6 = new OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$6(OrionPamPaymentConfirmedViewModel.this);
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData8 = OrionPamPaymentConfirmedViewModel.this.navData;
                if (orionPamPaymentConfirmedNavData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData8 = null;
                }
                OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful3 = new OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful(orionPamPaymentConfirmedScreenContent, orderDetails, purchasedProductDetails, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$1, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$2, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$5, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$6, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink, zIsModifyFlow, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$3, orionPamPaymentConfirmedViewModel$initFlow$1$screenState$4, orionPamPaymentConfirmedNavData8.getHasPaymentsUsed());
                d0 d0Var3 = OrionPamPaymentConfirmedViewModel.this._screenTitleFlow;
                OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent3 = OrionPamPaymentConfirmedViewModel.this.screenContent;
                if (orionPamPaymentConfirmedScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPamPaymentConfirmedScreenContent3 = null;
                }
                PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState = new PaymentConfirmedTitleDisplayState(orionPamPaymentConfirmedScreenContent3.getScreenTitle());
                this.L$0 = SpillingKt.nullOutSpilledVariable(result3);
                this.L$1 = orderConfirmedFetchSuccessful3;
                this.label = 2;
                if (d0Var3.emit(paymentConfirmedTitleDisplayState, this) != coroutine_suspended) {
                    result = result3;
                    orderConfirmedFetchSuccessful = orderConfirmedFetchSuccessful3;
                    d0Var = OrionPamPaymentConfirmedViewModel.this._uiState;
                    loadingState$default = OrionPamPaymentConfirmedViewModel.getLoadingState$default(OrionPamPaymentConfirmedViewModel.this, null, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderConfirmedFetchSuccessful;
                    this.label = 3;
                    if (d0Var.emit(loadingState$default, this) != coroutine_suspended) {
                        result2 = result;
                        orderConfirmedFetchSuccessful2 = orderConfirmedFetchSuccessful;
                        d0Var2 = OrionPamPaymentConfirmedViewModel.this._uiState;
                        OrionPamPaymentConfirmedViewModel orionPamPaymentConfirmedViewModel3 = OrionPamPaymentConfirmedViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                        this.L$2 = d0Var2;
                        this.label = 4;
                        confirmedState = orionPamPaymentConfirmedViewModel3.getConfirmedState(orderConfirmedFetchSuccessful2, this);
                        if (confirmedState != coroutine_suspended) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful2);
                            this.L$2 = null;
                            this.label = 5;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (!(result3 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionPamPaymentConfirmedViewModel.this.crashHelper.recordHandledException(((Result.Failure) result3).getException());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPamPaymentConfirmedViewModel(@NotNull MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> mAScreenContentSuspendRepository, @NotNull OrionPamPaymentConfirmedV2ViewTypeFactory orionPamPaymentConfirmedV2ViewTypeFactory, @NotNull OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, @NotNull OrionPamPaymentConfirmationNavOutputs orionPamPaymentConfirmationNavOutputs, @NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull OrionPamPaymentConfirmedAnalyticsHelper orionPamPaymentConfirmedAnalyticsHelper, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionPamPaymentConfirmedV2ViewTypeFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenV2Navigator, "legalNavigator");
        Intrinsics.checkNotNullParameter(orionPamPaymentConfirmationNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(orionPamPaymentConfirmedAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = orionPamPaymentConfirmedV2ViewTypeFactory;
        this.legalNavigator = orionLegalDetailsScreenV2Navigator;
        this.navOutputs = orionPamPaymentConfirmationNavOutputs;
        this.crashHelper = oVar;
        this.cmsDynamicData = magicAccessDynamicData;
        this.analyticsHelper = orionPamPaymentConfirmedAnalyticsHelper;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this._phoneNumber = new r0<>();
        this._accessibilityPhoneNumber = new r0<>();
        this._screenTitleFlow = s0.a(new PaymentConfirmedTitleDisplayState(TextWithAccessibility.Companion.empty()));
        this._uiState = s0.a((Object) null);
        this.legalDetailInfo = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.e
            public final Object invoke() {
                return OrionPamPaymentConfirmedViewModel.legalDetailInfo_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accessibilityDialActionClicked() {
        r0<String> r0Var = this._accessibilityPhoneNumber;
        OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent = this.screenContent;
        if (orionPamPaymentConfirmedScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPamPaymentConfirmedScreenContent = null;
        }
        r0Var.setValue(orionPamPaymentConfirmedScreenContent.getContactUsPhoneNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dialActionClicked() {
        r0<String> r0Var = this._phoneNumber;
        OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent = this.screenContent;
        if (orionPamPaymentConfirmedScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPamPaymentConfirmedScreenContent = null;
        }
        r0Var.setValue(orionPamPaymentConfirmedScreenContent.getContactUsPhoneNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getConfirmedState(OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful, Continuation<? super PaymentConfirmedUiState> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        LocalDate localDate;
        String loadingScreenErrorTitle;
        String loadingScreenErrorMessage;
        CommonContent.CommonErrorBanners errorBanners;
        CommonContent.CommonErrorBanners errorBanners2;
        LocalDate localDate2;
        PlanningOrderItemDomainModel planningOrderItemDomainModel;
        List guestIds;
        String totalAmountPaid;
        Object next;
        LocalDate date;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        OrionPamPaymentConfirmedNavData common = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = this.navData;
            if (orionPamPaymentConfirmedNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPamPaymentConfirmedNavData = null;
            }
            LocalDate localDate3 = orionPamPaymentConfirmedNavData.getOrderDetails().getOrderDate().toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate3, "toLocalDate(...)");
            OrionPamPaymentConfirmedV2ViewTypeFactory orionPamPaymentConfirmedV2ViewTypeFactory = this.viewItemsFactory;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful);
            anonymousClass1.L$1 = localDate3;
            anonymousClass1.label = 1;
            Object objInvoke = orionPamPaymentConfirmedV2ViewTypeFactory.invoke(orderConfirmedFetchSuccessful, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            localDate = localDate3;
            obj = objInvoke;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate = (LocalDate) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        Result.Success success = (Result) obj;
        if (!(success instanceof Result.Success)) {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            common = orionCMSDocument != null ? orionCMSDocument.getCommon() : null;
            if (common == null || (errorBanners2 = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners2.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Error";
            }
            if (common == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorMessage = errorBanners.getLoadingScreenErrorMessage()) == null) {
                loadingScreenErrorMessage = OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE;
            }
            return new PaymentConfirmedUiState.Error(new MABannerConfig.BannerMessage(new MATextStyleConfig(new TextWithAccessibility(loadingScreenErrorTitle, loadingScreenErrorTitle), 0, (g3) null, (MAPadding) null, 14, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility(loadingScreenErrorMessage, loadingScreenErrorMessage), 0, (g3) null, (MAPadding) null, 14, (DefaultConstructorMarker) null), new Visibility(true), false, (Function0) null, 24, (DefaultConstructorMarker) null));
        }
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData2 = this.navData;
        if (orionPamPaymentConfirmedNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData2 = null;
        }
        List items = orionPamPaymentConfirmedNavData2.getPurchasedProductDetails().getItems();
        if (items != null) {
            Iterator it = items.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PlanningOrderItemDomainModel) next).getDate() == null);
            PlanningOrderItemDomainModel planningOrderItemDomainModel2 = (PlanningOrderItemDomainModel) next;
            if (planningOrderItemDomainModel2 == null || (date = planningOrderItemDomainModel2.getDate()) == null) {
                localDate2 = localDate;
            } else {
                localDate2 = date;
            }
        } else {
            localDate2 = localDate;
        }
        OrionPamPaymentConfirmedAnalyticsHelper orionPamPaymentConfirmedAnalyticsHelper = this.analyticsHelper;
        PamTransactionFlowType flowType = this.pamFlowTypeRepository.getFlowType();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData3 = this.navData;
        if (orionPamPaymentConfirmedNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData3 = null;
        }
        OrionPamPaymentConfirmedNavData.PaymentDetails paymentDetails = (OrionPamPaymentConfirmedNavData.PaymentDetails) CollectionsKt.firstOrNull(orionPamPaymentConfirmedNavData3.getPaymentDetails());
        String str = (paymentDetails == null || (totalAmountPaid = paymentDetails.getTotalAmountPaid()) == null) ? "" : totalAmountPaid;
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData4 = this.navData;
        if (orionPamPaymentConfirmedNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData4 = null;
        }
        String confirmationNumber = orionPamPaymentConfirmedNavData4.getOrderDetails().getConfirmationNumber();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData5 = this.navData;
        if (orionPamPaymentConfirmedNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData5 = null;
        }
        List<OrionPamPaymentConfirmedNavData.PaymentDetails> paymentDetails2 = orionPamPaymentConfirmedNavData5.getPaymentDetails();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(paymentDetails2, 10));
        Iterator<T> it2 = paymentDetails2.iterator();
        while (it2.hasNext()) {
            String cardIssuer = ((OrionPamPaymentConfirmedNavData.PaymentDetails) it2.next()).getCardType().getCardIssuer();
            if (cardIssuer == null) {
                cardIssuer = "";
            }
            arrayList.add(cardIssuer);
        }
        List<String> list = CollectionsKt.toList(arrayList);
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData6 = this.navData;
        if (orionPamPaymentConfirmedNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData6 = null;
        }
        PlanningOrderDomainModel purchasedProductDetails = orionPamPaymentConfirmedNavData6.getPurchasedProductDetails();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData7 = this.navData;
        if (orionPamPaymentConfirmedNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData7 = null;
        }
        List items2 = orionPamPaymentConfirmedNavData7.getPurchasedProductDetails().getItems();
        int size = (items2 == null || (planningOrderItemDomainModel = (PlanningOrderItemDomainModel) CollectionsKt.firstOrNull(items2)) == null || (guestIds = planningOrderItemDomainModel.getGuestIds()) == null) ? 0 : guestIds.size();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData8 = this.navData;
        if (orionPamPaymentConfirmedNavData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            common = orionPamPaymentConfirmedNavData8;
        }
        orionPamPaymentConfirmedAnalyticsHelper.trackStateConfirmationScreenLoad(flowType, str, confirmationNumber, list, localDate2, true, purchasedProductDetails, size, common.getFlutterAnalyticsData());
        return (PaymentConfirmedUiState) success.getData();
    }

    private final LegalDetailInfo getLegalDetailInfo() {
        return (LegalDetailInfo) this.legalDetailInfo.getValue();
    }

    private final PaymentConfirmedUiState.Loading getLoadingState(TextWithAccessibility message) {
        return new PaymentConfirmedUiState.Loading(message);
    }

    static /* synthetic */ PaymentConfirmedUiState.Loading getLoadingState$default(OrionPamPaymentConfirmedViewModel orionPamPaymentConfirmedViewModel, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        CommonContent common;
        CommonContent.LoaderDocument loader;
        if ((i & 1) != 0) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) orionPamPaymentConfirmedViewModel.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (loader = common.getLoader()) == null) {
                textWithAccessibility = new TextWithAccessibility("Loading...", "Loading...");
            } else {
                String text = loader.getText();
                if (text == null) {
                    text = "Loading...";
                }
                String textAccessibility = loader.getTextAccessibility();
                textWithAccessibility = new TextWithAccessibility(text, textAccessibility != null ? textAccessibility : "Loading...");
            }
        }
        return orionPamPaymentConfirmedViewModel.getLoadingState(textWithAccessibility);
    }

    private final String getNavigationDeeplink() {
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = this.navData;
        if (orionPamPaymentConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData = null;
        }
        return orionPamPaymentConfirmedNavData.getCompletionDeeplink();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCtaAction() {
        o oVar = this.crashHelper;
        try {
            String navigationDeeplink = getNavigationDeeplink();
            this.analyticsHelper.trackChooseExperiencesClickAction(getLegalDetailInfo().getFlowType());
            OrionPamPaymentConfirmationNavOutputs.navigateToCompletion$default(this.navOutputs, navigationDeeplink, false, 2, null);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePlanAnotherDayAction() {
        this.analyticsHelper.trackPlanAnotherDayClickAction();
        OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent = this.screenContent;
        if (orionPamPaymentConfirmedScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPamPaymentConfirmedScreenContent = null;
        }
        this.navOutputs.navigateToCompletion(orionPamPaymentConfirmedScreenContent.getPlanAnotherDayCtaDeeplink(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x005f A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:3:0x0002, B:6:0x000e, B:9:0x0015, B:11:0x001b, B:13:0x001f, B:14:0x0025, B:16:0x002f, B:18:0x0037, B:20:0x003d, B:22:0x0049, B:25:0x0051, B:32:0x006c, B:27:0x005f, B:29:0x0063, B:31:0x0068), top: B:36:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0063 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:3:0x0002, B:6:0x000e, B:9:0x0015, B:11:0x001b, B:13:0x001f, B:14:0x0025, B:16:0x002f, B:18:0x0037, B:20:0x003d, B:22:0x0049, B:25:0x0051, B:32:0x006c, B:27:0x005f, B:29:0x0063, B:31:0x0068), top: B:36:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    public final void handleViewMyDayAction() {
        OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent;
        String viewMyDayCtaDeeplink;
        String string;
        PlanningOrderItemDomainModel planningOrderItemDomainModel;
        o oVar = this.crashHelper;
        try {
            this.analyticsHelper.trackViewMyDayClickAction();
            OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent2 = this.screenContent;
            OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent3 = null;
            if (orionPamPaymentConfirmedScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionPamPaymentConfirmedScreenContent2 = null;
            }
            String viewMyDayCtaDeeplink2 = orionPamPaymentConfirmedScreenContent2.getViewMyDayCtaDeeplink();
            if (viewMyDayCtaDeeplink2 == null) {
                orionPamPaymentConfirmedScreenContent = this.screenContent;
                if (orionPamPaymentConfirmedScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionPamPaymentConfirmedScreenContent3 = orionPamPaymentConfirmedScreenContent;
                }
                viewMyDayCtaDeeplink = orionPamPaymentConfirmedScreenContent3.getViewMyDayCtaDeeplink();
            } else {
                OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = this.navData;
                if (orionPamPaymentConfirmedNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData = null;
                }
                List items = orionPamPaymentConfirmedNavData.getPurchasedProductDetails().getItems();
                LocalDate date = (items == null || (planningOrderItemDomainModel = (PlanningOrderItemDomainModel) CollectionsKt.firstOrNull(items)) == null) ? null : planningOrderItemDomainModel.getDate();
                Uri.Builder builderBuildUpon = Uri.parse(viewMyDayCtaDeeplink2).buildUpon();
                if (date == null || (string = date.toString()) == null) {
                    string = "";
                }
                viewMyDayCtaDeeplink = builderBuildUpon.appendQueryParameter(OrionDeepLinkConstants.DISPLAY_DATE_KEY, string).build().toString();
                if (viewMyDayCtaDeeplink == null) {
                    orionPamPaymentConfirmedScreenContent = this.screenContent;
                    if (orionPamPaymentConfirmedScreenContent == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionPamPaymentConfirmedScreenContent3 = orionPamPaymentConfirmedScreenContent;
                    }
                    viewMyDayCtaDeeplink = orionPamPaymentConfirmedScreenContent3.getViewMyDayCtaDeeplink();
                }
            }
            this.navOutputs.navigateToCompletion(viewMyDayCtaDeeplink, false);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final LegalDetailInfo legalDetailInfo_delegate$lambda$0(OrionPamPaymentConfirmedViewModel orionPamPaymentConfirmedViewModel) throws NoWhenBranchMatchedException {
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = orionPamPaymentConfirmedViewModel.navData;
        if (orionPamPaymentConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[orionPamPaymentConfirmedNavData.getPurchaseType().ordinal()];
        if (i == 1) {
            return new LegalDetailInfo(OrionPamPaymentAnalyticsConstants.FlowType.PAM);
        }
        if (i == 2) {
            return new LegalDetailInfo(OrionPamPaymentAnalyticsConstants.FlowType.ULTIMATE);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[Catch: Exception -> 0x0010, TryCatch #0 {Exception -> 0x0010, blocks: (B:3:0x0004, B:6:0x000b, B:9:0x0013, B:11:0x001d, B:12:0x0023, B:14:0x0029, B:18:0x0038, B:20:0x003c, B:27:0x005e, B:29:0x0062, B:30:0x0066, B:32:0x0070, B:33:0x0076, B:35:0x007c, B:39:0x0091, B:42:0x0097, B:43:0x00f3, B:45:0x00f9, B:47:0x00ff, B:48:0x0103, B:23:0x0044, B:25:0x0048, B:26:0x004c), top: B:52:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[Catch: Exception -> 0x0010, TryCatch #0 {Exception -> 0x0010, blocks: (B:3:0x0004, B:6:0x000b, B:9:0x0013, B:11:0x001d, B:12:0x0023, B:14:0x0029, B:18:0x0038, B:20:0x003c, B:27:0x005e, B:29:0x0062, B:30:0x0066, B:32:0x0070, B:33:0x0076, B:35:0x007c, B:39:0x0091, B:42:0x0097, B:43:0x00f3, B:45:0x00f9, B:47:0x00ff, B:48:0x0103, B:23:0x0044, B:25:0x0048, B:26:0x004c), top: B:52:0x0004 }] */
    public final void onSeeImportantDetailsClicked(String productName, String productContentId, String orderItemId) {
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData;
        LocalDate localDate;
        PlanningOrderItemDomainModel planningOrderItemDomainModel;
        PlanningOrderProductDomainModel planningProduct;
        Object next;
        Object next2;
        o oVar = this.crashHelper;
        try {
            OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData2 = this.navData;
            PlanningOrderProductDomainModel.ProductType productType = null;
            if (orionPamPaymentConfirmedNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPamPaymentConfirmedNavData2 = null;
            }
            List items = orionPamPaymentConfirmedNavData2.getPurchasedProductDetails().getItems();
            if (items != null) {
                Iterator it = items.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (((PlanningOrderItemDomainModel) next2).getDate() == null);
                PlanningOrderItemDomainModel planningOrderItemDomainModel2 = (PlanningOrderItemDomainModel) next2;
                if (planningOrderItemDomainModel2 == null || (localDate = planningOrderItemDomainModel2.getDate()) == null) {
                    orionPamPaymentConfirmedNavData = this.navData;
                    if (orionPamPaymentConfirmedNavData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionPamPaymentConfirmedNavData = null;
                    }
                    localDate = orionPamPaymentConfirmedNavData.getOrderDetails().getOrderDate().toLocalDate();
                    Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
                }
            } else {
                orionPamPaymentConfirmedNavData = this.navData;
                if (orionPamPaymentConfirmedNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamPaymentConfirmedNavData = null;
                }
                localDate = orionPamPaymentConfirmedNavData.getOrderDetails().getOrderDate().toLocalDate();
                Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            }
            LocalDate localDate2 = localDate;
            OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData3 = this.navData;
            if (orionPamPaymentConfirmedNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPamPaymentConfirmedNavData3 = null;
            }
            List items2 = orionPamPaymentConfirmedNavData3.getPurchasedProductDetails().getItems();
            if (items2 != null) {
                Iterator it2 = items2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((PlanningOrderItemDomainModel) next).getId(), orderItemId));
                planningOrderItemDomainModel = (PlanningOrderItemDomainModel) next;
            } else {
                planningOrderItemDomainModel = null;
            }
            if (planningOrderItemDomainModel != null) {
                String id = planningOrderItemDomainModel.getId();
                String productId = planningOrderItemDomainModel.getPlanningProduct().getProductId();
                PlanningOrderProductDomainModel.ProductType productType2 = planningOrderItemDomainModel.getPlanningProduct().getProductType();
                String facilityId = planningOrderItemDomainModel.getPlanningProduct().getFacilityId();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(planningOrderItemDomainModel.getTotal())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                trackImportantDetailAction(new OrionPamPaymentConfirmedNavData.OrderItemDetails(id, productContentId, productId, productName, productType2, facilityId, localDate2, str, String.valueOf(planningOrderItemDomainModel.getSubtotal()), planningOrderItemDomainModel.getGuestIds(), String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer())));
            }
            OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator = this.legalNavigator;
            OrionAnalyticsProductType orionAnalyticsProductType = OrionAnalyticsProductType.GENIE_PLUS;
            if (planningOrderItemDomainModel != null && (planningProduct = planningOrderItemDomainModel.getPlanningProduct()) != null) {
                productType = planningProduct.getProductType();
            }
            orionLegalDetailsScreenV2Navigator.navigateToLegalDetails(productName, productContentId, orionAnalyticsProductType, productType);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    private final void trackImportantDetailAction(OrionPamPaymentConfirmedNavData.OrderItemDetails orderItemDetails) {
        OrionPamPaymentConfirmedAnalyticsHelper orionPamPaymentConfirmedAnalyticsHelper = this.analyticsHelper;
        String productPricePer = orderItemDetails.getProductPricePer();
        String analyticsPriceFormat = OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orderItemDetails.getTotalPrice());
        int size = orderItemDetails.getGuests().size();
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = this.navData;
        if (orionPamPaymentConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPamPaymentConfirmedNavData = null;
        }
        orionPamPaymentConfirmedAnalyticsHelper.trackImportantDetailsClickAction(productPricePer, analyticsPriceFormat, size, orionPamPaymentConfirmedNavData.getOrderDetails().getConfirmationNumber(), orderItemDetails.getProductType(), orderItemDetails.getProductId(), orderItemDetails.getProductName(), orderItemDetails.getFacilityId(), orderItemDetails.getDate());
    }

    @NotNull
    public final m0<String> getAccessibilityPhoneNumber() {
        return this._accessibilityPhoneNumber;
    }

    @NotNull
    public final m0<String> getPhoneNumber() {
        return this._phoneNumber;
    }

    @NotNull
    public final StateFlow<PaymentConfirmedTitleDisplayState> getScreenTitleFlow() {
        return k.c(this._screenTitleFlow);
    }

    @NotNull
    public final StateFlow<PaymentConfirmedUiState> getUiStateFlow() {
        return k.c(this._uiState);
    }

    @NotNull
    public final f2 initFlow(@NotNull OrionPamPaymentConfirmedNavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01311(data, null), 3, (Object) null);
    }
}
