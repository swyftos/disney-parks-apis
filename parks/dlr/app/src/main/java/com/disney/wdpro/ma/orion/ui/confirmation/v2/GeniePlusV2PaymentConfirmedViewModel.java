package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import android.net.Uri;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PaymentConfirmedUiState;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002`aBY\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\"J\u001f\u0010'\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010\"J\u0011\u0010*\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010/\u001a\u00020.2\b\b\u0002\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00104\u001a\u0002032\u0006\u00102\u001a\u000201¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u001e\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010<R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010=R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020$0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020$0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001c\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010LR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020$0T8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020$0T8F¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020J0Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0Z8F¢\u0006\u0006\u001a\u0004\b^\u0010\\¨\u0006b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "legalNavigator", "Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;", "navOutputs", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsHelper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "orionGeniePlusOrderItemDetails", "", "trackImportantDetailAction", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "screenState", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;", "getConfirmedState", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;)Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;", "dialActionClicked", "()V", "accessibilityDialActionClicked", "", "productContentId", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "onSeeImportantDetailsClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "handleCtaAction", "getNavigationDeeplink", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState$Loading;", "getLoadingState", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "data", "Lkotlinx/coroutines/f2;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/factory/OrionPaymentConfirmedV2ViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "navData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "", "initialized", "Z", "Landroidx/lifecycle/r0;", "_phoneNumber", "Landroidx/lifecycle/r0;", "_accessibilityPhoneNumber", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;", "_screenTitleFlow", "Lzm0/d0;", "_uiState", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$LegalDetailInfo;", "legalDetailInfo$delegate", "Lkotlin/Lazy;", "getLegalDetailInfo", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$LegalDetailInfo;", "legalDetailInfo", "Landroidx/lifecycle/m0;", "getPhoneNumber", "()Landroidx/lifecycle/m0;", "phoneNumber", "getAccessibilityPhoneNumber", "accessibilityPhoneNumber", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenTitleFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "screenTitleFlow", "getUiStateFlow", "uiStateFlow", "PaymentConfirmedTitleDisplayState", "LegalDetailInfo", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2PaymentConfirmedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2PaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n27#2,2:221\n29#2,3:227\n27#2,5:230\n295#3,2:223\n295#3,2:225\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2PaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel\n*L\n171#1:221,2\n171#1:227,3\n186#1:230,5\n172#1:223,2\n177#1:225,2\n*E\n"})
public final class GeniePlusV2PaymentConfirmedViewModel extends r1 {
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
    private final GenieOrionV2PaymentConfirmedAnalyticsHelper analyticsHelper;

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
    private OrionGeniePlusPaymentConfirmedV2NavData navData;

    @NotNull
    private final OrionPaymentConfirmationNavOutputs navOutputs;
    private OrionPaymentOrderConfirmedV2ScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> screenContentRepository;

    @NotNull
    private final x time;

    @NotNull
    private final OrionPaymentConfirmedV2ViewTypeFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$LegalDetailInfo;", "", "flowType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;)V", "getFlowType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDetailInfo {
        public static final int $stable = 0;

        @NotNull
        private final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType;

        public LegalDetailInfo(@NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            this.flowType = flowType;
        }

        public static /* synthetic */ LegalDetailInfo copy$default(LegalDetailInfo legalDetailInfo, GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType, int i, Object obj) {
            if ((i & 1) != 0) {
                flowType = legalDetailInfo.flowType;
            }
            return legalDetailInfo.copy(flowType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
            return this.flowType;
        }

        @NotNull
        public final LegalDetailInfo copy(@NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType) {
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
        public final GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType getFlowType() {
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/GeniePlusV2PaymentConfirmedViewModel$PaymentConfirmedTitleDisplayState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            int[] iArr = new int[OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.values().length];
            try {
                iArr[OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.GENIE_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.LIGHTNING_LANE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirmation.v2.GeniePlusV2PaymentConfirmedViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirmation.v2.GeniePlusV2PaymentConfirmedViewModel$initFlow$1", f = "GeniePlusV2PaymentConfirmedViewModel.kt", i = {1, 1, 2, 2, 3, 3}, l = {100, 119, 121, 123}, m = "invokeSuspend", n = {"result", "screenState", "result", "screenState", "result", "screenState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionGeniePlusPaymentConfirmedV2NavData $data;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = orionGeniePlusPaymentConfirmedV2NavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2PaymentConfirmedViewModel.this.new AnonymousClass1(this.$data, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
        /* JADX WARN: Code duplicated, block: B:61:0x018b A[PHI: r2 r4
  0x018b: PHI (r2v11 com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful) = 
  (r2v10 com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful)
  (r2v18 com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful)
 binds: [B:59:0x0188, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x018b: PHI (r4v5 com.disney.wdpro.ma.support.core.result.Result) = (r4v4 com.disney.wdpro.ma.support.core.result.Result), (r4v9 com.disney.wdpro.ma.support.core.result.Result) binds: [B:59:0x0188, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x01aa, code lost:
        
            if (r3.emit(r5, r24) == r1) goto L63;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
            Object screenContent;
            OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent;
            Result result;
            OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful;
            d0 d0Var;
            PaymentConfirmedUiState.Loading loadingState$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (GeniePlusV2PaymentConfirmedViewModel.this.initialized) {
                    return Unit.INSTANCE;
                }
                GeniePlusV2PaymentConfirmedViewModel.this.navData = this.$data;
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = GeniePlusV2PaymentConfirmedViewModel.this.screenContentRepository;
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
                    orderConfirmedFetchSuccessful = (OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful) this.L$1;
                    Result result2 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    result = result2;
                    d0Var = GeniePlusV2PaymentConfirmedViewModel.this._uiState;
                    loadingState$default = GeniePlusV2PaymentConfirmedViewModel.getLoadingState$default(GeniePlusV2PaymentConfirmedViewModel.this, null, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderConfirmedFetchSuccessful;
                    this.label = 3;
                    if (d0Var.emit(loadingState$default, this) != coroutine_suspended) {
                        d0 d0Var2 = GeniePlusV2PaymentConfirmedViewModel.this._uiState;
                        PaymentConfirmedUiState confirmedState = GeniePlusV2PaymentConfirmedViewModel.this.getConfirmedState(orderConfirmedFetchSuccessful);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful);
                        this.label = 4;
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    orderConfirmedFetchSuccessful = (OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful) this.L$1;
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    d0 d0Var3 = GeniePlusV2PaymentConfirmedViewModel.this._uiState;
                    PaymentConfirmedUiState confirmedState2 = GeniePlusV2PaymentConfirmedViewModel.this.getConfirmedState(orderConfirmedFetchSuccessful);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful);
                    this.label = 4;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            Result result3 = (Result) screenContent;
            if (result3 instanceof Result.Success) {
                GeniePlusV2PaymentConfirmedViewModel.this.screenContent = (OrionPaymentOrderConfirmedV2ScreenContent) ((Result.Success) result3).getData();
                OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent2 = GeniePlusV2PaymentConfirmedViewModel.this.screenContent;
                if (orionPaymentOrderConfirmedV2ScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPaymentOrderConfirmedV2ScreenContent = null;
                } else {
                    orionPaymentOrderConfirmedV2ScreenContent = orionPaymentOrderConfirmedV2ScreenContent2;
                }
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData = null;
                }
                List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails = orionGeniePlusPaymentConfirmedV2NavData.getPurchasedProductDetails();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData2 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails details = orionGeniePlusPaymentConfirmedV2NavData2.getDetails();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData3 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData3 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails orderDetails = orionGeniePlusPaymentConfirmedV2NavData3.getOrderDetails();
                GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1 geniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1 = new GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1(GeniePlusV2PaymentConfirmedViewModel.this);
                GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$2 geniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$2 = new GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$2(GeniePlusV2PaymentConfirmedViewModel.this);
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData4 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData4 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails contactDetails = orionGeniePlusPaymentConfirmedV2NavData4.getContactDetails();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData5 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData5 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails priceDetails = orionGeniePlusPaymentConfirmedV2NavData5.getPriceDetails();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData6 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData6 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails paymentDetails = orionGeniePlusPaymentConfirmedV2NavData6.getPaymentDetails();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData7 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData7 = null;
                }
                OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType = orionGeniePlusPaymentConfirmedV2NavData7.getPurchaseType();
                OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData8 = GeniePlusV2PaymentConfirmedViewModel.this.navData;
                if (orionGeniePlusPaymentConfirmedV2NavData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionGeniePlusPaymentConfirmedV2NavData8 = null;
                }
                OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful2 = new OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful(orionPaymentOrderConfirmedV2ScreenContent, details, orderDetails, purchasedProductDetails, geniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1, geniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$2, contactDetails, priceDetails, paymentDetails, purchaseType, orionGeniePlusPaymentConfirmedV2NavData8.getCompletionDeeplink(), new GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$3(GeniePlusV2PaymentConfirmedViewModel.this), new GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$4(GeniePlusV2PaymentConfirmedViewModel.this));
                d0 d0Var4 = GeniePlusV2PaymentConfirmedViewModel.this._screenTitleFlow;
                OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent3 = GeniePlusV2PaymentConfirmedViewModel.this.screenContent;
                if (orionPaymentOrderConfirmedV2ScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPaymentOrderConfirmedV2ScreenContent3 = null;
                }
                PaymentConfirmedTitleDisplayState paymentConfirmedTitleDisplayState = new PaymentConfirmedTitleDisplayState(orionPaymentOrderConfirmedV2ScreenContent3.getScreenTitle());
                this.L$0 = SpillingKt.nullOutSpilledVariable(result3);
                this.L$1 = orderConfirmedFetchSuccessful2;
                this.label = 2;
                if (d0Var4.emit(paymentConfirmedTitleDisplayState, this) != coroutine_suspended) {
                    result = result3;
                    orderConfirmedFetchSuccessful = orderConfirmedFetchSuccessful2;
                    d0Var = GeniePlusV2PaymentConfirmedViewModel.this._uiState;
                    loadingState$default = GeniePlusV2PaymentConfirmedViewModel.getLoadingState$default(GeniePlusV2PaymentConfirmedViewModel.this, null, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderConfirmedFetchSuccessful;
                    this.label = 3;
                    if (d0Var.emit(loadingState$default, this) != coroutine_suspended) {
                        d0 d0Var5 = GeniePlusV2PaymentConfirmedViewModel.this._uiState;
                        PaymentConfirmedUiState confirmedState3 = GeniePlusV2PaymentConfirmedViewModel.this.getConfirmedState(orderConfirmedFetchSuccessful);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderConfirmedFetchSuccessful);
                        this.label = 4;
                    }
                }
                return coroutine_suspended;
            }
            if (!(result3 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public GeniePlusV2PaymentConfirmedViewModel(@NotNull MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> mAScreenContentSuspendRepository, @NotNull OrionPaymentConfirmedV2ViewTypeFactory orionPaymentConfirmedV2ViewTypeFactory, @NotNull OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, @NotNull OrionPaymentConfirmationNavOutputs orionPaymentConfirmationNavOutputs, @NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull GenieOrionV2PaymentConfirmedAnalyticsHelper genieOrionV2PaymentConfirmedAnalyticsHelper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmedV2ViewTypeFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenV2Navigator, "legalNavigator");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmationNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(genieOrionV2PaymentConfirmedAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = orionPaymentConfirmedV2ViewTypeFactory;
        this.legalNavigator = orionLegalDetailsScreenV2Navigator;
        this.navOutputs = orionPaymentConfirmationNavOutputs;
        this.crashHelper = oVar;
        this.cmsDynamicData = magicAccessDynamicData;
        this.analyticsHelper = genieOrionV2PaymentConfirmedAnalyticsHelper;
        this.time = xVar;
        this._phoneNumber = new r0<>();
        this._accessibilityPhoneNumber = new r0<>();
        this._screenTitleFlow = s0.a(new PaymentConfirmedTitleDisplayState(TextWithAccessibility.Companion.empty()));
        this._uiState = s0.a((Object) null);
        this.legalDetailInfo = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.v2.e
            public final Object invoke() {
                return GeniePlusV2PaymentConfirmedViewModel.legalDetailInfo_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accessibilityDialActionClicked() {
        r0<String> r0Var = this._accessibilityPhoneNumber;
        OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent = this.screenContent;
        if (orionPaymentOrderConfirmedV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPaymentOrderConfirmedV2ScreenContent = null;
        }
        r0Var.setValue(orionPaymentOrderConfirmedV2ScreenContent.getContactUsPhoneNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dialActionClicked() {
        r0<String> r0Var = this._phoneNumber;
        OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent = this.screenContent;
        if (orionPaymentOrderConfirmedV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPaymentOrderConfirmedV2ScreenContent = null;
        }
        r0Var.setValue(orionPaymentOrderConfirmedV2ScreenContent.getContactUsPhoneNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public final PaymentConfirmedUiState getConfirmedState(OrionPaymentConfirmedV2ViewTypeFactory.ScreenState.OrderConfirmedFetchSuccessful screenState) throws NoWhenBranchMatchedException, NotImplementedError {
        Result.Success successInvoke = this.viewItemsFactory.invoke(screenState);
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = null;
        if (!(successInvoke instanceof Result.Success)) {
            if (successInvoke instanceof Result.Failure) {
                throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
            }
            throw new NoWhenBranchMatchedException();
        }
        GenieOrionV2PaymentConfirmedAnalyticsHelper genieOrionV2PaymentConfirmedAnalyticsHelper = this.analyticsHelper;
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData2 = null;
        }
        String totalAmountPaid = orionGeniePlusPaymentConfirmedV2NavData2.getPaymentDetails().getTotalAmountPaid();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData3 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData3 = null;
        }
        String confirmationNumber = orionGeniePlusPaymentConfirmedV2NavData3.getOrderDetails().getConfirmationNumber();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData4 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData4 = null;
        }
        String cardIssuer = orionGeniePlusPaymentConfirmedV2NavData4.getPaymentDetails().getCardType().getCardIssuer();
        if (cardIssuer == null) {
            cardIssuer = "";
        }
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData5 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData5 = null;
        }
        OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType = orionGeniePlusPaymentConfirmedV2NavData5.getPurchaseType();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData6 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData6 = null;
        }
        LocalDate localDate = orionGeniePlusPaymentConfirmedV2NavData6.getOrderDetails().getOrderDate().toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData7 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData7 = null;
        }
        List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails = orionGeniePlusPaymentConfirmedV2NavData7.getPurchasedProductDetails();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData8 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionGeniePlusPaymentConfirmedV2NavData = orionGeniePlusPaymentConfirmedV2NavData8;
        }
        genieOrionV2PaymentConfirmedAnalyticsHelper.trackStateConfirmationScreenLoad(totalAmountPaid, confirmationNumber, cardIssuer, purchaseType, localDate, true, purchasedProductDetails, orionGeniePlusPaymentConfirmedV2NavData.getDetails().getItems());
        return (PaymentConfirmedUiState) successInvoke.getData();
    }

    private final LegalDetailInfo getLegalDetailInfo() {
        return (LegalDetailInfo) this.legalDetailInfo.getValue();
    }

    private final PaymentConfirmedUiState.Loading getLoadingState(TextWithAccessibility message) {
        return new PaymentConfirmedUiState.Loading(message);
    }

    static /* synthetic */ PaymentConfirmedUiState.Loading getLoadingState$default(GeniePlusV2PaymentConfirmedViewModel geniePlusV2PaymentConfirmedViewModel, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        CommonContent common;
        CommonContent.LoaderDocument loader;
        if ((i & 1) != 0) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) geniePlusV2PaymentConfirmedViewModel.cmsDynamicData.getDocument();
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
        return geniePlusV2PaymentConfirmedViewModel.getLoadingState(textWithAccessibility);
    }

    private final String getNavigationDeeplink() {
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = this.navData;
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = null;
        if (orionGeniePlusPaymentConfirmedV2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData = null;
        }
        OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails purchasedProductDetails = (OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails) CollectionsKt.firstOrNull(orionGeniePlusPaymentConfirmedV2NavData.getPurchasedProductDetails());
        if (!(purchasedProductDetails instanceof OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct)) {
            OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData3 = this.navData;
            if (orionGeniePlusPaymentConfirmedV2NavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionGeniePlusPaymentConfirmedV2NavData2 = orionGeniePlusPaymentConfirmedV2NavData3;
            }
            return orionGeniePlusPaymentConfirmedV2NavData2.getCompletionDeeplink();
        }
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData4 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData4 = null;
        }
        String completionDeeplink = orionGeniePlusPaymentConfirmedV2NavData4.getCompletionDeeplink();
        if (completionDeeplink == null) {
            return null;
        }
        OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct geniePlusProduct = (OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct) purchasedProductDetails;
        if (geniePlusProduct.getParkId() == null) {
            return completionDeeplink;
        }
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData5 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionGeniePlusPaymentConfirmedV2NavData2 = orionGeniePlusPaymentConfirmedV2NavData5;
        }
        return Uri.parse(orionGeniePlusPaymentConfirmedV2NavData2.getCompletionDeeplink()).buildUpon().appendQueryParameter("parkId", geniePlusProduct.getParkId()).build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCtaAction() {
        o oVar = this.crashHelper;
        try {
            String navigationDeeplink = getNavigationDeeplink();
            this.analyticsHelper.trackChooseExperiencesClickAction(getLegalDetailInfo().getFlowType());
            this.navOutputs.navigateToCompletion(navigationDeeplink);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final LegalDetailInfo legalDetailInfo_delegate$lambda$0(GeniePlusV2PaymentConfirmedViewModel geniePlusV2PaymentConfirmedViewModel) throws NoWhenBranchMatchedException {
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = geniePlusV2PaymentConfirmedViewModel.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[orionGeniePlusPaymentConfirmedV2NavData.getPurchaseType().ordinal()];
        if (i == 1) {
            return new LegalDetailInfo(GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.GENIE);
        }
        if (i == 2) {
            return new LegalDetailInfo(GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.INDIVIDUAL);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked(String productContentId, String orderItemId) {
        Object next;
        Object next2;
        o oVar = this.crashHelper;
        try {
            OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = this.navData;
            if (orionGeniePlusPaymentConfirmedV2NavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionGeniePlusPaymentConfirmedV2NavData = null;
            }
            Iterator<T> it = orionGeniePlusPaymentConfirmedV2NavData.getDetails().getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next).getId(), orderItemId));
            OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next;
            if (orionGeniePlusOrderItemDetails != null) {
                trackImportantDetailAction(orionGeniePlusOrderItemDetails);
            }
            OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator = this.legalNavigator;
            OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = this.navData;
            if (orionGeniePlusPaymentConfirmedV2NavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionGeniePlusPaymentConfirmedV2NavData2 = null;
            }
            Iterator<T> it2 = orionGeniePlusPaymentConfirmedV2NavData2.getDetails().getItems().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next2).getId(), orderItemId));
            OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails2 = (OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next2;
            orionLegalDetailsScreenV2Navigator.navigateToLegalDetails(orionGeniePlusOrderItemDetails2 != null ? orionGeniePlusOrderItemDetails2.getProductName() : null, productContentId, OrionAnalyticsProductType.GENIE_PLUS, null);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    private final void trackImportantDetailAction(OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails) {
        GenieOrionV2PaymentConfirmedAnalyticsHelper genieOrionV2PaymentConfirmedAnalyticsHelper = this.analyticsHelper;
        String productPricePer = orionGeniePlusOrderItemDetails.getProductPricePer();
        String analyticsPriceFormat = OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionGeniePlusOrderItemDetails.getTotalPrice());
        int size = orionGeniePlusOrderItemDetails.getGuests().size();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = this.navData;
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData2 = null;
        if (orionGeniePlusPaymentConfirmedV2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionGeniePlusPaymentConfirmedV2NavData = null;
        }
        String confirmationNumber = orionGeniePlusPaymentConfirmedV2NavData.getOrderDetails().getConfirmationNumber();
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData3 = this.navData;
        if (orionGeniePlusPaymentConfirmedV2NavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionGeniePlusPaymentConfirmedV2NavData2 = orionGeniePlusPaymentConfirmedV2NavData3;
        }
        genieOrionV2PaymentConfirmedAnalyticsHelper.trackImportantDetailsClickAction(productPricePer, analyticsPriceFormat, size, confirmationNumber, orionGeniePlusPaymentConfirmedV2NavData2.getPurchaseType(), orionGeniePlusOrderItemDetails.getProductId(), orionGeniePlusOrderItemDetails.getDate());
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
    public final f2 initFlow(@NotNull OrionGeniePlusPaymentConfirmedV2NavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(data, null), 3, (Object) null);
    }
}
