package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ExperienceExpiredModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.IconWithTextConfig;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAAction;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailBannerState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsDialogState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsUiState;
import com.disney.wdpro.ma.orion.compose.ui.review.model.OrionReviewDetailsItem;
import com.disney.wdpro.ma.orion.domain.repositories.order.LastOrderItemDeletedException;
import com.disney.wdpro.ma.orion.domain.repositories.order.OrderExpiredException;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusDeleteOrderItemUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2OrderCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2UiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.GeniePlusV2ReviewDetailAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.config.OrionGeniePlusReviewPurchaseV2NavData;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.OrionReviewDetailsV2DialogStatesFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.OrionReviewDetailsV2ViewItemsFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.GeniePlusV2PaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.d0;
import po0.h0;
import po0.j0;
import po0.s0;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 Ó\u00012\u00020\u0001:\u0006Ô\u0001Õ\u0001Ó\u0001B·\u0001\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000201H\u0002¢\u0006\u0004\b6\u00105J\u001c\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u00108\u001a\u000207H\u0082@¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u0002092\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000201H\u0002¢\u0006\u0004\b@\u00105J\u0017\u0010C\u001a\u0002012\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u0002012\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u0002012\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u000201H\u0002¢\u0006\u0004\bJ\u00105J\u000f\u0010K\u001a\u000201H\u0002¢\u0006\u0004\bK\u00105J\u0017\u0010N\u001a\u0002012\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u001a\u0010P\u001a\u0004\u0018\u0001092\u0006\u0010M\u001a\u00020LH\u0082@¢\u0006\u0004\bP\u0010QJ\u001d\u0010U\u001a\u0004\u0018\u0001092\n\u0010T\u001a\u00060Rj\u0002`SH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u000209H\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u000201H\u0002¢\u0006\u0004\bY\u00105J\u001d\u0010\\\u001a\u0002092\f\u0010[\u001a\b\u0012\u0004\u0012\u0002010ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u0002092\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0011\u0010c\u001a\u0004\u0018\u00010bH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u000201H\u0002¢\u0006\u0004\bh\u00105J\u0018\u0010j\u001a\u0002012\u0006\u0010i\u001a\u00020LH\u0082@¢\u0006\u0004\bj\u0010QJ\u0018\u0010k\u001a\u0002012\u0006\u0010i\u001a\u00020LH\u0082@¢\u0006\u0004\bk\u0010QJ\u001c\u0010l\u001a\u0002012\n\u0010T\u001a\u00060Rj\u0002`SH\u0082@¢\u0006\u0004\bl\u0010mJ \u0010p\u001a\u0002012\u0006\u0010o\u001a\u00020n2\u0006\u0010i\u001a\u00020LH\u0082@¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020s2\u0006\u0010r\u001a\u00020<H\u0002¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bv\u00103J\u000f\u0010w\u001a\u000201H\u0002¢\u0006\u0004\bw\u00105JG\u0010}\u001a\u0004\u0018\u00010|2\b\b\u0002\u0010x\u001a\u00020L2\b\b\u0002\u0010y\u001a\u0002072\u000e\b\u0002\u0010z\u001a\b\u0012\u0004\u0012\u0002010Z2\u0010\b\u0002\u0010{\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010ZH\u0002¢\u0006\u0004\b}\u0010~J\u001d\u0010\u0081\u0001\u001a\u0002092\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020eH\u0002¢\u0006\u0005\b\u0083\u0001\u0010gJi\u0010\u008e\u0001\u001a\u0002012\u0007\u0010\u0084\u0001\u001a\u00020L2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020L0\u0085\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010L2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u008a\u0001\u001a\u0002072\u0007\u0010\u008b\u0001\u001a\u0002072\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020L0\u0085\u00012\u0007\u0010\u008d\u0001\u001a\u000207¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u000f\u0010\u0090\u0001\u001a\u000201¢\u0006\u0005\b\u0090\u0001\u00105J\u000f\u0010\u0091\u0001\u001a\u000201¢\u0006\u0005\b\u0091\u0001\u00105J\u0010\u0010\u0092\u0001\u001a\u000207¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0094\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0095\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0096\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0097\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0098\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0099\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u009a\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u009b\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u009c\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u009d\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u009e\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u009f\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010 \u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010¡\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010¢\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010£\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010¤\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010¥\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010¦\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010§\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010¨\u0001R \u0010ª\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R \u0010¬\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010|0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010«\u0001R\u0017\u0010\u00ad\u0001\u001a\u0002098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u0002098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010®\u0001R\u001f\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010«\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010\u0084\u0001\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010¸\u0001R \u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020L0\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010»\u0001R \u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020L0\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010º\u0001R\u0019\u0010\u008d\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010¼\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010¸\u0001R\u0019\u0010½\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¼\u0001R\u0019\u0010¾\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¼\u0001R\u0019\u0010¿\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¼\u0001R \u0010À\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010<0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010«\u0001R#\u0010Ã\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Â\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001d\u0010Ê\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090Ç\u00018F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001d\u0010Ì\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010|0Ç\u00018F¢\u0006\b\u001a\u0006\bË\u0001\u0010É\u0001R\u001c\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010Ç\u00018F¢\u0006\b\u001a\u0006\bÍ\u0001\u0010É\u0001R\u001c\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ï\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ö\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;", "orderDetailsUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusDeleteOrderItemUseCase;", "deleteOrderItemUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCase;", "deleteOrderUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2OrderCheckoutUseCase;", "orderCheckoutUseCase", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory;", "dialogStatesFactory", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "getOneClickEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "getGuestAuthTokenUseCase", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "orionBasketCommerceMapper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "loginNavigator", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;", "bannerStateFactory", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/GeniePlusV2PaymentsUniversalCheckoutNavigator;", "universalCheckoutNavigator", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "legalNavigator", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/OrionGenieV2ReviewNavOutputs;", "reviewNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusDeleteOrderItemUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2OrderCheckoutUseCase;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/GeniePlusV2PaymentsUniversalCheckoutNavigator;Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/OrionGenieV2ReviewNavOutputs;Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "orderDetailsFetched", "", "checkWarningStateAnalytics", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;)V", "goBackAction", "()V", "onStartOverListener", "", "isInitialLoad", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "getOrderDetails", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", OrionDeepLinkConstants.TRIPS_DETAILS, "getOrderDetailsSuccessfulViewState", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "emitGeneralErrorBannerState", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "action", "handleCtaAction", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;)V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "orderItem", "onImportantDetailsClicked", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;)V", "onRemoveOrderClicked", "emitDismissDialogState", "onLeftButtonClicked", "", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "onRightButtonClicked", "(Ljava/lang/String;)V", "removeOrderItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "result", "handleOrderItemRemovalException", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "getViewStateForLastOrderItemRemoved", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "reloadDetails", "Lkotlin/Function0;", "reloadListener", "onOrderItemRemovalFailed", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrderExpiredException;", "exception", "onOfferExpired", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrderExpiredException;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "getViewStateForScreenSelectionExpired", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "Lkotlinx/coroutines/f2;", "onContinueCtaClicked", "()Lkotlinx/coroutines/f2;", "onAddAnotherClicked", "returnDeeplink", "continueWithOneClickFlow", "continueWithUCFlow", "makeErrorUiState", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "createdOrder", "proceedWithPayment", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "geniePlusOrderDetailsMapper", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;)Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "checkBasketConflicts", "emitNoBannerState", "bannerKey", "screenInteractive", "onClose", "onRetry", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "getErrorBannerInteractiveState", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "getLoadingState", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "retryFetchProductDetails", OrionDeepLinkConstants.ORDER_ID_KEY, "", "selectedGuests", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "Ljava/time/LocalDate;", "availDate", "oneClickEnabledByConfig", "dayPriorEnabled", "onboardedIds", "cameFromIntroScreen", "initFlow", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/time/LocalDate;ZZLjava/util/Set;Z)V", "onCloseIconClicked", "onOneClickPaymentCancelled", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusDeleteOrderItemUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2OrderCheckoutUseCase;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory;", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/ReviewDetailErrorBannerStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/GeniePlusV2PaymentsUniversalCheckoutNavigator;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/OrionGenieV2ReviewNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Lpo0/d0;", "_uiState", "Lpo0/d0;", "_bannerState", "noDialogScreenState", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "dialogScreenState", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailsTitleDisplayState;", "_screenTitleFlow", "Lpo0/c0;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "_eventsFlow", "Lpo0/c0;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "Ljava/lang/String;", "eligibleGuests", "Ljava/util/Set;", "Ljava/time/LocalDate;", "Z", "oneClickEnabled", "isCartEmpty", "isDayPriorEnabled", "orionGeniePlusOrderDetailsFlow", "", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "analyticsPassThrough", "Ljava/util/List;", "lastOrderDetailsFetched", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "uiStateFlow", "getBannerStateFlow", "bannerStateFlow", "getScreenTitleFlow", "screenTitleFlow", "Lpo0/h0;", "getEventsFlow", "()Lpo0/h0;", "eventsFlow", "Companion", "ReviewDetailsTitleDisplayState", "ReviewDetailEvent", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,924:1\n17#2:925\n19#2:929\n46#3:926\n51#3:928\n105#4:927\n808#5,11:930\n1869#5,2:941\n1563#5:943\n1634#5,2:944\n1761#5,3:946\n1636#5:949\n1563#5:951\n1634#5,2:952\n1617#5,9:954\n1869#5:963\n1870#5:965\n1626#5:966\n1636#5:967\n1#6:950\n1#6:964\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel\n*L\n162#1:925\n162#1:929\n162#1:926\n162#1:928\n162#1:927\n172#1:930,11\n172#1:941,2\n254#1:943\n254#1:944,2\n256#1:946,3\n254#1:949\n816#1:951\n816#1:952,2\n826#1:954,9\n826#1:963\n826#1:965\n826#1:966\n816#1:967\n826#1:964\n*E\n"})
public final class GeniePlusV2ReviewDetailViewModel extends r1 {

    @NotNull
    private static final String BANNER_ERROR_TYPE_BASKET_CONFLICT = "conflictError";

    @NotNull
    private static final String BANNER_ERROR_TYPE_SERVICE = "serviceError";

    @NotNull
    private static final String MULTI_PARK_PRODUCT_ID = "MULTIPLE_PARKS";

    @NotNull
    private final d0<ReviewDetailBannerState> _bannerState;

    @NotNull
    private final c0<ReviewDetailEvent> _eventsFlow;

    @NotNull
    private final d0<ReviewDetailsTitleDisplayState> _screenTitleFlow;

    @NotNull
    private final d0<OrionReviewDetailsScreenState> _uiState;

    @NotNull
    private final GeniePlusV2ReviewDetailAnalyticsHelper analyticsHelper;

    @NotNull
    private List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough;

    @NotNull
    private final AuthenticationManager authenticationManager;
    private LocalDate availDate;

    @NotNull
    private final ReviewDetailErrorBannerStateFactory bannerStateFactory;
    private boolean cameFromIntroScreen;

    @Nullable
    private String completionDeepLink;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final OrionGeniePlusDeleteOrderItemUseCase deleteOrderItemUseCase;

    @NotNull
    private final OrionGeniePlusV2DeleteOrderUseCase deleteOrderUseCase;

    @NotNull
    private final OrionReviewDetailsScreenState dialogScreenState;

    @NotNull
    private final OrionReviewDetailsV2DialogStatesFactory dialogStatesFactory;
    private Set<String> eligibleGuests;

    @NotNull
    private final OrionPaymentGetGuestAuthTokenUseCase getGuestAuthTokenUseCase;

    @NotNull
    private final OrionPaymentGetOneClickEligibilityUseCase getOneClickEligibilityUseCase;

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    private boolean isCartEmpty;
    private boolean isDayPriorEnabled;

    @Nullable
    private ReviewDetailsUiState lastOrderDetailsFetched;

    @NotNull
    private final OrionLegalDetailsScreenV2Navigator legalNavigator;

    @NotNull
    private final MALoginNavigator loginNavigator;

    @NotNull
    private final OrionReviewDetailsScreenState noDialogScreenState;
    private Set<String> onboardedIds;
    private boolean oneClickEnabled;

    @NotNull
    private final OrionGeniePlusV2OrderCheckoutUseCase orderCheckoutUseCase;

    @NotNull
    private final OrionGeniePlusGetOrderDetailsUseCase orderDetailsUseCase;
    private String orderId;

    @NotNull
    private final OrionBasketCommerceMapper orionBasketCommerceMapper;

    @NotNull
    private final d0<OrionGeniePlusOrderDetails> orionGeniePlusOrderDetailsFlow;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final OrionGenieV2ReviewNavOutputs reviewNavOutputs;
    private OrionGenieReviewDetailsV2ScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> screenContentRepository;

    @NotNull
    private final x time;

    @NotNull
    private final GeniePlusV2PaymentsUniversalCheckoutNavigator universalCheckoutNavigator;

    @NotNull
    private final OrionReviewDetailsV2ViewItemsFactory viewItemsFactory;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$2", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<OrionReviewDetailsScreenState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GeniePlusV2ReviewDetailViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(OrionReviewDetailsScreenState orionReviewDetailsScreenState, Continuation<? super Unit> continuation) {
            return create(orionReviewDetailsScreenState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ReviewDetailsUiState.OrderDetailsFetched uiState;
            OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (orionReviewDetailsScreenState != null && (uiState = orionReviewDetailsScreenState.getUiState()) != null) {
                GeniePlusV2ReviewDetailViewModel.this.checkWarningStateAnalytics(uiState);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "", "<init>", "()V", "CloseScreenEvent", "AddAnotherClickEvent", "ProceedToOneClickPayment", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$AddAnotherClickEvent;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$CloseScreenEvent;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$ProceedToOneClickPayment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReviewDetailEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$AddAnotherClickEvent;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AddAnotherClickEvent extends ReviewDetailEvent {
            public static final int $stable = 0;

            @NotNull
            public static final AddAnotherClickEvent INSTANCE = new AddAnotherClickEvent();

            private AddAnotherClickEvent() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$CloseScreenEvent;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CloseScreenEvent extends ReviewDetailEvent {
            public static final int $stable = 0;

            @NotNull
            public static final CloseScreenEvent INSTANCE = new CloseScreenEvent();

            private CloseScreenEvent() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$ProceedToOneClickPayment;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "returnDeeplink", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "reviewPassThroughData", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;)V", "getReturnDeeplink", "()Ljava/lang/String;", "getCompletionDeepLink", "getOrderInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "getReviewPassThroughData", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProceedToOneClickPayment extends ReviewDetailEvent {
            public static final int $stable = 8;

            @Nullable
            private final String completionDeepLink;

            @NotNull
            private final OrionOrderInformation orderInformation;

            @NotNull
            private final String returnDeeplink;

            @NotNull
            private final OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewPassThroughData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProceedToOneClickPayment(@NotNull String str, @Nullable String str2, @NotNull OrionOrderInformation orionOrderInformation, @NotNull OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "returnDeeplink");
                Intrinsics.checkNotNullParameter(orionOrderInformation, "orderInformation");
                Intrinsics.checkNotNullParameter(reviewSelectionPassThroughDataV2, "reviewPassThroughData");
                this.returnDeeplink = str;
                this.completionDeepLink = str2;
                this.orderInformation = orionOrderInformation;
                this.reviewPassThroughData = reviewSelectionPassThroughDataV2;
            }

            public static /* synthetic */ ProceedToOneClickPayment copy$default(ProceedToOneClickPayment proceedToOneClickPayment, String str, String str2, OrionOrderInformation orionOrderInformation, OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = proceedToOneClickPayment.returnDeeplink;
                }
                if ((i & 2) != 0) {
                    str2 = proceedToOneClickPayment.completionDeepLink;
                }
                if ((i & 4) != 0) {
                    orionOrderInformation = proceedToOneClickPayment.orderInformation;
                }
                if ((i & 8) != 0) {
                    reviewSelectionPassThroughDataV2 = proceedToOneClickPayment.reviewPassThroughData;
                }
                return proceedToOneClickPayment.copy(str, str2, orionOrderInformation, reviewSelectionPassThroughDataV2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReturnDeeplink() {
                return this.returnDeeplink;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionOrderInformation getOrderInformation() {
                return this.orderInformation;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 getReviewPassThroughData() {
                return this.reviewPassThroughData;
            }

            @NotNull
            public final ProceedToOneClickPayment copy(@NotNull String returnDeeplink, @Nullable String completionDeepLink, @NotNull OrionOrderInformation orderInformation, @NotNull OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewPassThroughData) {
                Intrinsics.checkNotNullParameter(returnDeeplink, "returnDeeplink");
                Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
                Intrinsics.checkNotNullParameter(reviewPassThroughData, "reviewPassThroughData");
                return new ProceedToOneClickPayment(returnDeeplink, completionDeepLink, orderInformation, reviewPassThroughData);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProceedToOneClickPayment)) {
                    return false;
                }
                ProceedToOneClickPayment proceedToOneClickPayment = (ProceedToOneClickPayment) other;
                return Intrinsics.areEqual(this.returnDeeplink, proceedToOneClickPayment.returnDeeplink) && Intrinsics.areEqual(this.completionDeepLink, proceedToOneClickPayment.completionDeepLink) && Intrinsics.areEqual(this.orderInformation, proceedToOneClickPayment.orderInformation) && Intrinsics.areEqual(this.reviewPassThroughData, proceedToOneClickPayment.reviewPassThroughData);
            }

            @Nullable
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionOrderInformation getOrderInformation() {
                return this.orderInformation;
            }

            @NotNull
            public final String getReturnDeeplink() {
                return this.returnDeeplink;
            }

            @NotNull
            public final OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 getReviewPassThroughData() {
                return this.reviewPassThroughData;
            }

            public int hashCode() {
                int iHashCode = this.returnDeeplink.hashCode() * 31;
                String str = this.completionDeepLink;
                return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.orderInformation.hashCode()) * 31) + this.reviewPassThroughData.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProceedToOneClickPayment(returnDeeplink=" + this.returnDeeplink + ", completionDeepLink=" + this.completionDeepLink + ", orderInformation=" + this.orderInformation + ", reviewPassThroughData=" + this.reviewPassThroughData + ")";
            }
        }

        public /* synthetic */ ReviewDetailEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ReviewDetailEvent() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailsTitleDisplayState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewDetailsTitleDisplayState {
        public static final int $stable = 0;

        @NotNull
        private final TextWithAccessibility title;

        public ReviewDetailsTitleDisplayState(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ ReviewDetailsTitleDisplayState copy$default(ReviewDetailsTitleDisplayState reviewDetailsTitleDisplayState, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = reviewDetailsTitleDisplayState.title;
            }
            return reviewDetailsTitleDisplayState.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final ReviewDetailsTitleDisplayState copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ReviewDetailsTitleDisplayState(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewDetailsTitleDisplayState) && Intrinsics.areEqual(this.title, ((ReviewDetailsTitleDisplayState) other).title);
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
            return "ReviewDetailsTitleDisplayState(title=" + this.title + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$checkBasketConflicts$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$checkBasketConflicts$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {836}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._bannerState;
                ReviewDetailBannerState errorBannerInteractiveState$default = GeniePlusV2ReviewDetailViewModel.getErrorBannerInteractiveState$default(GeniePlusV2ReviewDetailViewModel.this, GeniePlusV2ReviewDetailViewModel.BANNER_ERROR_TYPE_BASKET_CONFLICT, true, null, null, 12, null);
                this.label = 1;
                if (d0Var.emit(errorBannerInteractiveState$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {698, 704, 706, 710}, m = "continueWithOneClickFlow", n = {"returnDeeplink", "returnDeeplink", "primaryGuestId", "returnDeeplink", "primaryGuestId", "checkoutResult", "returnDeeplink", "primaryGuestId", "checkoutResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeniePlusV2ReviewDetailViewModel.this.continueWithOneClickFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$continueWithUCFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 1, 1, 2, 2}, l = {716, 718, 723}, m = "continueWithUCFlow", n = {"returnDeeplink", "returnDeeplink", "result", "returnDeeplink", "result"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C00951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00951(Continuation<? super C00951> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeniePlusV2ReviewDetailViewModel.this.continueWithUCFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitDismissDialogState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitDismissDialogState$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {481}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00961 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00961(Continuation<? super C00961> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C00961(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._uiState;
                OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) GeniePlusV2ReviewDetailViewModel.this._uiState.getValue();
                OrionReviewDetailsScreenState orionReviewDetailsScreenStateCopy$default = orionReviewDetailsScreenState != null ? OrionReviewDetailsScreenState.copy$default(orionReviewDetailsScreenState, (ReviewDetailsUiState) null, ReviewDetailsDialogState.NoDialog.INSTANCE, 1, (Object) null) : null;
                this.label = 1;
                if (d0Var.emit(orionReviewDetailsScreenStateCopy$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitGeneralErrorBannerState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitGeneralErrorBannerState$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {335}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00971 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00971(Continuation<? super C00971> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C00971(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._bannerState;
                ReviewDetailBannerState errorBannerInteractiveState$default = GeniePlusV2ReviewDetailViewModel.getErrorBannerInteractiveState$default(GeniePlusV2ReviewDetailViewModel.this, null, false, null, null, 15, null);
                this.label = 1;
                if (d0Var.emit(errorBannerInteractiveState$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitNoBannerState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$emitNoBannerState$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {845}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00981 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00981(Continuation<? super C00981> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C00981(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._bannerState;
                ReviewDetailBannerState.NoBanner noBanner = ReviewDetailBannerState.NoBanner.INSTANCE;
                this.label = 1;
                if (d0Var.emit(noBanner, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$getOrderDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 1, 1, 2, 2, 2}, l = {250, 253, 284}, m = "getOrderDetails", n = {"isInitialLoad", "result", "isInitialLoad", "result", "exception", "isInitialLoad"}, s = {"Z$0", "L$0", "Z$0", "L$0", "L$1", "Z$0"}, v = 1)
    static final class C00991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeniePlusV2ReviewDetailViewModel.this.getOrderDetails(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$getOrderDetails$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, GeniePlusV2ReviewDetailViewModel.class, "retryFetchProductDetails", "retryFetchProductDetails()Lkotlinx/coroutines/Job;", 8);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m850invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m850invoke() {
            ((GeniePlusV2ReviewDetailViewModel) ((AdaptedFunctionReference) this).receiver).retryFetchProductDetails();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$goBackAction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$goBackAction$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {233, 235}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01001(Continuation<? super C01001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01001(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L57
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L46
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                boolean r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$isCartEmpty$p(r5)
                if (r5 != 0) goto L46
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getDeleteOrderUseCase$p(r5)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                java.lang.String r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getOrderId$p(r1)
                if (r1 != 0) goto L3d
                java.lang.String r1 = "orderId"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r1 = 0
            L3d:
                r4.label = r3
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L46
                goto L56
            L46:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.c0 r5 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_eventsFlow$p(r5)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$CloseScreenEvent r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.CloseScreenEvent.INSTANCE
                r4.label = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01001.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$handleOrderItemRemovalException$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01011 extends FunctionReferenceImpl implements Function0<Unit> {
        C01011(Object obj) {
            super(0, obj, GeniePlusV2ReviewDetailViewModel.class, "reloadDetails", "reloadDetails()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m851invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m851invoke() {
            ((GeniePlusV2ReviewDetailViewModel) ((CallableReference) this).receiver).reloadDetails();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$initFlow$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {1, 2, 3, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS}, l = {OrionFlexModsFlowActivity.MOD_EXPERIENCE_ACTIVITY_RESULT_CODE, OppErrorCodes.CART_VAL_ERR_INVALID_SELECTION, OppErrorCodes.CART_VAL_ERR_MAX_ORDER_AMT, OppErrorCodes.CART_VAL_ERR_ALCOHOL_WARNING, OppErrorCodes.CART_VAL_ERR_ALCOHOL_WARNING, OppErrorCodes.DISNEY_ERR_CODE_REQUEST_FAILED}, m = "invokeSuspend", n = {"contentResult", "contentResult", "contentResult", "contentResult", "contentResult"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class C01021 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<String> $onboardedIds;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01021(Set<String> set, Continuation<? super C01021> continuation) {
            super(2, continuation);
            this.$onboardedIds = set;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01021(this.$onboardedIds, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:10:0x003b A[PHI: r1
  0x003b: PHI (r1v8 com.disney.wdpro.ma.support.core.result.Result) = (r1v5 com.disney.wdpro.ma.support.core.result.Result), (r1v11 com.disney.wdpro.ma.support.core.result.Result) binds: [B:25:0x00b6, B:9:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x0065  */
        /* JADX WARN: Code duplicated, block: B:20:0x0083  */
        /* JADX WARN: Code duplicated, block: B:24:0x009d A[PHI: r1
  0x009d: PHI (r1v5 com.disney.wdpro.ma.support.core.result.Result) = (r1v2 com.disney.wdpro.ma.support.core.result.Result), (r1v7 com.disney.wdpro.ma.support.core.result.Result) binds: [B:22:0x009a, B:11:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00d3 A[PHI: r1 r2 r13
  0x00d3: PHI (r1v12 po0.d0) = (r1v9 po0.d0), (r1v14 po0.d0) binds: [B:28:0x00d0, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x00d3: PHI (r2v6 com.disney.wdpro.ma.support.core.result.Result) = (r2v5 com.disney.wdpro.ma.support.core.result.Result), (r2v10 com.disney.wdpro.ma.support.core.result.Result) binds: [B:28:0x00d0, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x00d3: PHI (r13v20 java.lang.Object) = (r13v19 java.lang.Object), (r13v0 java.lang.Object) binds: [B:28:0x00d0, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:47:0x014d  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00e2, code lost:
        
            if (r1.emit(r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0108, code lost:
        
            if (r13.emit(r3, r12) == r0) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01021.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$makeErrorUiState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {731, 735, 736}, m = "makeErrorUiState", n = {"result", "exception", "result", "exception", "result", "exception"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C01031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01031(Continuation<? super C01031> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeniePlusV2ReviewDetailViewModel.this.makeErrorUiState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onAddAnotherClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onAddAnotherClicked$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01041 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01041(Continuation<? super C01041> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01041(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = GeniePlusV2ReviewDetailViewModel.this._eventsFlow;
                ReviewDetailEvent.AddAnotherClickEvent addAnotherClickEvent = ReviewDetailEvent.AddAnotherClickEvent.INSTANCE;
                this.label = 1;
                if (c0Var.emit(addAnotherClickEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onCloseIconClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onCloseIconClicked$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {464}, m = "invokeSuspend", n = {"productId", "price", "productPerPrice", "guestSize", "orderDate", "dialogResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class C01051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C01051(Continuation<? super C01051> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, Ref.ObjectRef objectRef, Ref.IntRef intRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4) {
            geniePlusV2ReviewDetailViewModel.analyticsHelper.trackActionGeniePlusV2ReviewDetailCloseDialogFlow((String) objectRef.element, intRef.element, (LocalDate) objectRef2.element, GeniePlusV2ReviewDetailAnalyticsHelper.VALUE_LEAVE_FLOW_CLOSE_DIALOG_LEFT_BUTTON_TYPE, (String) objectRef3.element, (String) objectRef4.element);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, Ref.ObjectRef objectRef, Ref.IntRef intRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4) {
            geniePlusV2ReviewDetailViewModel.analyticsHelper.trackActionGeniePlusV2ReviewDetailCloseDialogFlow((String) objectRef.element, intRef.element, (LocalDate) objectRef2.element, GeniePlusV2ReviewDetailAnalyticsHelper.VALUE_LEAVE_FLOW_CLOSE_DIALOG_RIGHT_BUTTON_TYPE, (String) objectRef3.element, (String) objectRef4.element);
            geniePlusV2ReviewDetailViewModel.goBackAction();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01051(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent;
            OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = "";
                final Ref.IntRef intRef = new Ref.IntRef();
                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = TimeExtensionsKt.toLocalDate(GeniePlusV2ReviewDetailViewModel.this.time);
                OrionGeniePlusOrderDetails orionGeniePlusOrderDetails = (OrionGeniePlusOrderDetails) GeniePlusV2ReviewDetailViewModel.this.orionGeniePlusOrderDetailsFlow.getValue();
                if (orionGeniePlusOrderDetails != null && (orionGeniePlusOrderItemDetails = (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) CollectionsKt.firstOrNull(orionGeniePlusOrderDetails.getItems())) != null) {
                    objectRef.element = orionGeniePlusOrderItemDetails.getProductId();
                    objectRef2.element = orionGeniePlusOrderItemDetails.getSubTotalPrice();
                    intRef.element = orionGeniePlusOrderItemDetails.getGuests().size();
                    objectRef4.element = orionGeniePlusOrderItemDetails.getDate();
                    objectRef3.element = orionGeniePlusOrderItemDetails.getProductPricePer();
                }
                OrionReviewDetailsV2DialogStatesFactory orionReviewDetailsV2DialogStatesFactory = GeniePlusV2ReviewDetailViewModel.this.dialogStatesFactory;
                OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent2 = GeniePlusV2ReviewDetailViewModel.this.screenContent;
                if (orionGenieReviewDetailsV2ScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGenieReviewDetailsV2ScreenContent = null;
                } else {
                    orionGenieReviewDetailsV2ScreenContent = orionGenieReviewDetailsV2ScreenContent2;
                }
                final GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel = GeniePlusV2ReviewDetailViewModel.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.l
                    public final Object invoke() {
                        return GeniePlusV2ReviewDetailViewModel.C01051.invokeSuspend$lambda$1(geniePlusV2ReviewDetailViewModel, objectRef2, intRef, objectRef4, objectRef, objectRef3);
                    }
                };
                final GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel2 = GeniePlusV2ReviewDetailViewModel.this;
                Result.Success successInvoke = orionReviewDetailsV2DialogStatesFactory.invoke(new OrionReviewDetailsV2DialogStatesFactory.OrionReviewDetailsDialogStates.CloseConfirmation(orionGenieReviewDetailsV2ScreenContent, function0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.m
                    public final Object invoke() {
                        return GeniePlusV2ReviewDetailViewModel.C01051.invokeSuspend$lambda$2(geniePlusV2ReviewDetailViewModel2, objectRef2, intRef, objectRef4, objectRef, objectRef3);
                    }
                }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.n
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.o
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }));
                if (successInvoke instanceof Result.Success) {
                    d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._uiState;
                    OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) GeniePlusV2ReviewDetailViewModel.this._uiState.getValue();
                    OrionReviewDetailsScreenState orionReviewDetailsScreenStateCopy$default = orionReviewDetailsScreenState != null ? OrionReviewDetailsScreenState.copy$default(orionReviewDetailsScreenState, (ReviewDetailsUiState) null, (ReviewDetailsDialogState) successInvoke.getData(), 1, (Object) null) : null;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef3);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(intRef);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef4);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(successInvoke);
                    this.label = 1;
                    if (d0Var.emit(orionReviewDetailsScreenStateCopy$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    GeniePlusV2ReviewDetailViewModel.this.crashHelper.recordHandledException(new RuntimeException("content is missing in the cms for close dialog"));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onContinueCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onContinueCtaClicked$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {1, 2}, l = {650, 665, 667}, m = "invokeSuspend", n = {"returnDeeplink", "returnDeeplink"}, s = {"L$0", "L$0"}, v = 1)
    static final class C01061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01061(Continuation<? super C01061> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01061(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
        
            if (r1.continueWithOneClickFlow(r15, r14) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
        
            if (r1.continueWithUCFlow(r15, r14) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                java.lang.Object r14 = r14.L$0
                java.lang.String r14 = (java.lang.String) r14
                kotlin.ResultKt.throwOnFailure(r15)
                goto La6
            L23:
                kotlin.ResultKt.throwOnFailure(r15)
                goto L40
            L27:
                kotlin.ResultKt.throwOnFailure(r15)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r15)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                r5 = 0
                com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getLoadingState$default(r1, r5, r4, r5)
                r14.label = r4
                java.lang.Object r15 = r15.emit(r1, r14)
                if (r15 != r0) goto L40
                goto La5
            L40:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getOrionGeniePlusOrderDetailsFlow$p(r15)
                java.lang.Object r15 = r15.getValue()
                com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails r15 = (com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails) r15
                if (r15 == 0) goto L5b
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.GeniePlusV2ReviewDetailAnalyticsHelper r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getAnalyticsHelper$p(r1)
                java.util.List r15 = r15.getItems()
                r1.trackContinueAction(r15)
            L5b:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks r15 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getOrionInternalDeepLinks$p(r15)
                com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks$Links$GeniePlus r4 = new com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks$Links$GeniePlus
                java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                java.lang.String r8 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getCompletionDeepLink$p(r1)
                r12 = 64
                r13 = 0
                r6 = 0
                r7 = 1
                r9 = 1
                r10 = 0
                r11 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                java.lang.String r15 = r15.getString(r4)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                boolean r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getOneClickEnabled$p(r1)
                if (r1 == 0) goto L95
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
                r14.L$0 = r2
                r14.label = r3
                java.lang.Object r14 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$continueWithOneClickFlow(r1, r15, r14)
                if (r14 != r0) goto La6
                goto La5
            L95:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
                r14.L$0 = r3
                r14.label = r2
                java.lang.Object r14 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$continueWithUCFlow(r1, r15, r14)
                if (r14 != r0) goto La6
            La5:
                return r0
            La6:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01061.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onRemoveOrderClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onRemoveOrderClicked$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 0}, l = {400}, m = "invokeSuspend", n = {"productPricePer", "dialogResult"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$onRemoveOrderClicked$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,924:1\n1#2:925\n*E\n"})
    static final class C01071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrderItemDetails $orderItem;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01071(OrderItemDetails orderItemDetails, Continuation<? super C01071> continuation) {
            super(2, continuation);
            this.$orderItem = orderItemDetails;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, OrderItemDetails orderItemDetails, String str) {
            geniePlusV2ReviewDetailViewModel.analyticsHelper.trackActionGeniePlusReviewDetailRemoveProductDialogFlow(orderItemDetails.getSubTotalPrice(), str, orderItemDetails.getGuestSize(), orderItemDetails.getDate(), GeniePlusV2ReviewDetailAnalyticsHelper.VALUE_REVIEW_REMOVE_PRODUCT_DIALOG_LEFT_BUTTON_TYPE, orderItemDetails.getProductId());
            geniePlusV2ReviewDetailViewModel.onLeftButtonClicked();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, OrderItemDetails orderItemDetails, String str) {
            geniePlusV2ReviewDetailViewModel.analyticsHelper.trackActionGeniePlusReviewDetailRemoveProductDialogFlow(orderItemDetails.getSubTotalPrice(), str, orderItemDetails.getGuestSize(), orderItemDetails.getDate(), GeniePlusV2ReviewDetailAnalyticsHelper.VALUE_REVIEW_REMOVE_PRODUCT_DIALOG_RIGHT_BUTTON_TYPE, orderItemDetails.getProductId());
            geniePlusV2ReviewDetailViewModel.onRightButtonClicked(orderItemDetails.getId());
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01071(this.$orderItem, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x0070  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final String productPricePer;
            OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent;
            List items;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGeniePlusOrderDetails orionGeniePlusOrderDetails = (OrionGeniePlusOrderDetails) GeniePlusV2ReviewDetailViewModel.this.orionGeniePlusOrderDetailsFlow.getValue();
                if (orionGeniePlusOrderDetails == null || (items = orionGeniePlusOrderDetails.getItems()) == null) {
                    productPricePer = "";
                } else {
                    OrderItemDetails orderItemDetails = this.$orderItem;
                    Iterator it = items.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next).getId(), orderItemDetails.getId()));
                    OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) next;
                    if (orionGeniePlusOrderItemDetails != null) {
                        GeniePlusV2ReviewDetailViewModel.this.analyticsHelper.trackRemoveProductAction(orionGeniePlusOrderItemDetails);
                        productPricePer = orionGeniePlusOrderItemDetails.getProductPricePer();
                        if (productPricePer == null) {
                            productPricePer = "";
                        }
                    } else {
                        productPricePer = "";
                    }
                }
                OrionReviewDetailsV2DialogStatesFactory orionReviewDetailsV2DialogStatesFactory = GeniePlusV2ReviewDetailViewModel.this.dialogStatesFactory;
                OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent2 = GeniePlusV2ReviewDetailViewModel.this.screenContent;
                if (orionGenieReviewDetailsV2ScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGenieReviewDetailsV2ScreenContent = null;
                } else {
                    orionGenieReviewDetailsV2ScreenContent = orionGenieReviewDetailsV2ScreenContent2;
                }
                final GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel = GeniePlusV2ReviewDetailViewModel.this;
                final OrderItemDetails orderItemDetails2 = this.$orderItem;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.p
                    public final Object invoke() {
                        return GeniePlusV2ReviewDetailViewModel.C01071.invokeSuspend$lambda$2(geniePlusV2ReviewDetailViewModel, orderItemDetails2, productPricePer);
                    }
                };
                final GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel2 = GeniePlusV2ReviewDetailViewModel.this;
                final OrderItemDetails orderItemDetails3 = this.$orderItem;
                Result.Success successInvoke = orionReviewDetailsV2DialogStatesFactory.invoke(new OrionReviewDetailsV2DialogStatesFactory.OrionReviewDetailsDialogStates.RemoveProductConfirmation(orionGenieReviewDetailsV2ScreenContent, function0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.q
                    public final Object invoke() {
                        return GeniePlusV2ReviewDetailViewModel.C01071.invokeSuspend$lambda$3(geniePlusV2ReviewDetailViewModel2, orderItemDetails3, productPricePer);
                    }
                }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.r
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.s
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }));
                if (successInvoke instanceof Result.Success) {
                    GeniePlusV2ReviewDetailViewModel.this.emitNoBannerState();
                    GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel3 = GeniePlusV2ReviewDetailViewModel.this;
                    OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) geniePlusV2ReviewDetailViewModel3._uiState.getValue();
                    ReviewDetailsUiState uiState = orionReviewDetailsScreenState != null ? orionReviewDetailsScreenState.getUiState() : null;
                    geniePlusV2ReviewDetailViewModel3.checkBasketConflicts(uiState instanceof ReviewDetailsUiState.OrderDetailsFetched ? (ReviewDetailsUiState.OrderDetailsFetched) uiState : null);
                    d0 d0Var = GeniePlusV2ReviewDetailViewModel.this._uiState;
                    OrionReviewDetailsScreenState orionReviewDetailsScreenState2 = (OrionReviewDetailsScreenState) GeniePlusV2ReviewDetailViewModel.this._uiState.getValue();
                    OrionReviewDetailsScreenState orionReviewDetailsScreenStateCopy$default = orionReviewDetailsScreenState2 != null ? OrionReviewDetailsScreenState.copy$default(orionReviewDetailsScreenState2, (ReviewDetailsUiState) null, (ReviewDetailsDialogState) successInvoke.getData(), 1, (Object) null) : null;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(productPricePer);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(successInvoke);
                    this.label = 1;
                    if (d0Var.emit(orionReviewDetailsScreenStateCopy$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (!(successInvoke instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    GeniePlusV2ReviewDetailViewModel.this.emitGeneralErrorBannerState();
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onRightButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$onRightButtonClicked$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {496, 497, 497}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $orderItemId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01081(String str, Continuation<? super C01081> continuation) {
            super(2, continuation);
            this.$orderItemId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01081(this.$orderItemId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws kotlin.NoWhenBranchMatchedException {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L67
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1e:
                java.lang.Object r1 = r6.L$0
                po0.d0 r1 = (po0.d0) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5c
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L47
            L2a:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$emitDismissDialogState(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getLoadingState$default(r1, r4, r5, r4)
                r6.label = r5
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L47
                goto L66
            L47:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                java.lang.String r5 = r6.$orderItemId
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$removeOrderItem(r7, r5, r6)
                if (r7 != r0) goto L5c
                goto L66
            L5c:
                r6.L$0 = r4
                r6.label = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01081.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {1}, l = {745, 750}, m = "invokeSuspend", n = {"authTokenResult"}, s = {"L$0"}, v = 1)
    static final class C01092 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionOrderInformation $createdOrder;
        final /* synthetic */ String $returnDeeplink;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01092(OrionOrderInformation orionOrderInformation, String str, Continuation<? super C01092> continuation) {
            super(2, continuation);
            this.$createdOrder = orionOrderInformation;
            this.$returnDeeplink = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01092(this.$createdOrder, this.$returnDeeplink, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x006e, code lost:
        
            if (r1.collect(r3, r7) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws kotlin.NoWhenBranchMatchedException {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r7 = r7.L$0
                com.disney.wdpro.ma.support.core.result.Result r7 = (com.disney.wdpro.ma.support.core.result.Result) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7a
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L34
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r8 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase r8 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getGetGuestAuthTokenUseCase$p(r8)
                r7.label = r3
                java.lang.Object r8 = r8.invoke(r7)
                if (r8 != r0) goto L34
                goto L70
            L34:
                com.disney.wdpro.ma.support.core.result.Result r8 = (com.disney.wdpro.ma.support.core.result.Result) r8
                boolean r1 = r8 instanceof com.disney.wdpro.ma.support.core.result.Result.Success
                if (r1 == 0) goto L71
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$getGetOneClickEligibilityUseCase$p(r1)
                r3 = r8
                com.disney.wdpro.ma.support.core.result.Result$Success r3 = (com.disney.wdpro.ma.support.core.result.Result.Success) r3
                java.lang.Object r3 = r3.getData()
                java.lang.String r3 = (java.lang.String) r3
                com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation r4 = r7.$createdOrder
                com.disney.wdpro.ma.orion.domain.repositories.payment.OrionPaymentsSession r4 = r4.getPaymentSession()
                java.lang.String r4 = r4.getClientID()
                po0.i r1 = r1.invoke(r3, r4)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1 r3 = new com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r4 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation r5 = r7.$createdOrder
                java.lang.String r6 = r7.$returnDeeplink
                r3.<init>(r4, r5, r6)
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r8
                r7.label = r2
                java.lang.Object r7 = r1.collect(r3, r7)
                if (r7 != r0) goto L7a
            L70:
                return r0
            L71:
                boolean r8 = r8 instanceof com.disney.wdpro.ma.support.core.result.Result.Failure
                if (r8 == 0) goto L7d
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$emitGeneralErrorBannerState(r7)
            L7a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L7d:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01092.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,924:1\n774#2:925\n865#2,2:926\n1563#2:928\n1634#2,2:929\n1563#2:931\n1634#2,3:932\n1636#2:935\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1\n*L\n754#1:925\n754#1:926,2\n755#1:928\n755#1:929,2\n760#1:931\n760#1:932,3\n755#1:935\n*E\n"})
        static final class AnonymousClass1<T> implements po0.j {
            final /* synthetic */ OrionOrderInformation $createdOrder;
            final /* synthetic */ String $returnDeeplink;
            final /* synthetic */ GeniePlusV2ReviewDetailViewModel this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[MALoginNavigator.LoginResult.values().length];
                    try {
                        iArr[MALoginNavigator.LoginResult.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[OrionPaymentOneClickEligibility.values().length];
                    try {
                        iArr2[OrionPaymentOneClickEligibility.ELIGIBLE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr2[OrionPaymentOneClickEligibility.HIGH_TRUST_ERROR_ON_ELIGIBILITY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr2[OrionPaymentOneClickEligibility.NOT_ELIGIBLE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            AnonymousClass1(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, OrionOrderInformation orionOrderInformation, String str) {
                this.this$0 = geniePlusV2ReviewDetailViewModel;
                this.$createdOrder = orionOrderInformation;
                this.$returnDeeplink = str;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:41:0x0100  */
            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00b1, code lost:
            
                if (r1.continueWithUCFlow(r0, r2) == r3) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00f9, code lost:
            
                if (r1.proceedWithPayment(r5, r0, r2) == r3) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x011b, code lost:
            
                if (r0.makeErrorUiState(r1, r2) == r3) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x025e, code lost:
            
                if (r1.emit(r13, r2) == r3) goto L72;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) throws kotlin.NoWhenBranchMatchedException {
                /*
                    Method dump skipped, instruction units count: 630
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01092.AnonymousClass1.emit(com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((OrionPaymentOneClickEligibility) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$reloadDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$reloadDetails$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {567, 568, 568}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01101(Continuation<? super C01101> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01101(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1e:
                java.lang.Object r1 = r6.L$0
                po0.d0 r1 = (po0.d0) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L56
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L2a:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getLoadingState$default(r1, r4, r5, r4)
                r6.label = r5
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L42
                goto L60
            L42:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                r6.L$0 = r1
                r6.label = r3
                r3 = 0
                java.lang.Object r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getOrderDetails$default(r7, r3, r6, r5, r4)
                if (r7 != r0) goto L56
                goto L60
            L56:
                r6.L$0 = r4
                r6.label = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L61
            L60:
                return r0
            L61:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01101.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$removeOrderItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 1, 1}, l = {503, 513}, m = "removeOrderItem", n = {OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "result"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C01111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01111(Continuation<? super C01111> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeniePlusV2ReviewDetailViewModel.this.removeOrderItem(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$retryFetchProductDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$retryFetchProductDetails$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {886, 887, 887}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01121(Continuation<? super C01121> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeniePlusV2ReviewDetailViewModel.this.new C01121(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1e:
                java.lang.Object r1 = r6.L$0
                po0.d0 r1 = (po0.d0) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L56
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L2a:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getLoadingState$default(r1, r4, r5, r4)
                r6.label = r5
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L42
                goto L60
            L42:
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                po0.d0 r1 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.access$get_uiState$p(r7)
                com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.this
                r6.L$0 = r1
                r6.label = r3
                r3 = 0
                java.lang.Object r7 = com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.getOrderDetails$default(r7, r3, r6, r5, r4)
                if (r7 != r0) goto L56
                goto L60
            L56:
                r6.L$0 = r4
                r6.label = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L61
            L60:
                return r0
            L61:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.C01121.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public GeniePlusV2ReviewDetailViewModel(@NotNull MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> mAScreenContentSuspendRepository, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase, @NotNull OrionGeniePlusDeleteOrderItemUseCase orionGeniePlusDeleteOrderItemUseCase, @NotNull OrionGeniePlusV2DeleteOrderUseCase orionGeniePlusV2DeleteOrderUseCase, @NotNull OrionGeniePlusV2OrderCheckoutUseCase orionGeniePlusV2OrderCheckoutUseCase, @NotNull OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory, @NotNull OrionReviewDetailsV2DialogStatesFactory orionReviewDetailsV2DialogStatesFactory, @NotNull OrionPaymentGetOneClickEligibilityUseCase orionPaymentGetOneClickEligibilityUseCase, @NotNull OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, @NotNull AuthenticationManager authenticationManager, @NotNull OrionBasketCommerceMapper orionBasketCommerceMapper, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull MALoginNavigator mALoginNavigator, @NotNull ReviewDetailErrorBannerStateFactory reviewDetailErrorBannerStateFactory, @NotNull GeniePlusV2PaymentsUniversalCheckoutNavigator geniePlusV2PaymentsUniversalCheckoutNavigator, @NotNull OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, @NotNull OrionGenieV2ReviewNavOutputs orionGenieV2ReviewNavOutputs, @NotNull GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper, @NotNull x xVar, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGeniePlusGetOrderDetailsUseCase, "orderDetailsUseCase");
        Intrinsics.checkNotNullParameter(orionGeniePlusDeleteOrderItemUseCase, "deleteOrderItemUseCase");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2DeleteOrderUseCase, "deleteOrderUseCase");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2OrderCheckoutUseCase, "orderCheckoutUseCase");
        Intrinsics.checkNotNullParameter(orionReviewDetailsV2ViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionReviewDetailsV2DialogStatesFactory, "dialogStatesFactory");
        Intrinsics.checkNotNullParameter(orionPaymentGetOneClickEligibilityUseCase, "getOneClickEligibilityUseCase");
        Intrinsics.checkNotNullParameter(orionPaymentGetGuestAuthTokenUseCase, "getGuestAuthTokenUseCase");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(orionBasketCommerceMapper, "orionBasketCommerceMapper");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(mALoginNavigator, "loginNavigator");
        Intrinsics.checkNotNullParameter(reviewDetailErrorBannerStateFactory, "bannerStateFactory");
        Intrinsics.checkNotNullParameter(geniePlusV2PaymentsUniversalCheckoutNavigator, "universalCheckoutNavigator");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenV2Navigator, "legalNavigator");
        Intrinsics.checkNotNullParameter(orionGenieV2ReviewNavOutputs, "reviewNavOutputs");
        Intrinsics.checkNotNullParameter(geniePlusV2ReviewDetailAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.crashHelper = oVar;
        this.orderDetailsUseCase = orionGeniePlusGetOrderDetailsUseCase;
        this.deleteOrderItemUseCase = orionGeniePlusDeleteOrderItemUseCase;
        this.deleteOrderUseCase = orionGeniePlusV2DeleteOrderUseCase;
        this.orderCheckoutUseCase = orionGeniePlusV2OrderCheckoutUseCase;
        this.viewItemsFactory = orionReviewDetailsV2ViewItemsFactory;
        this.dialogStatesFactory = orionReviewDetailsV2DialogStatesFactory;
        this.getOneClickEligibilityUseCase = orionPaymentGetOneClickEligibilityUseCase;
        this.getGuestAuthTokenUseCase = orionPaymentGetGuestAuthTokenUseCase;
        this.authenticationManager = authenticationManager;
        this.orionBasketCommerceMapper = orionBasketCommerceMapper;
        this.orionInternalDeepLinks = orionInternalDeepLinks;
        this.loginNavigator = mALoginNavigator;
        this.bannerStateFactory = reviewDetailErrorBannerStateFactory;
        this.universalCheckoutNavigator = geniePlusV2PaymentsUniversalCheckoutNavigator;
        this.legalNavigator = orionLegalDetailsScreenV2Navigator;
        this.reviewNavOutputs = orionGenieV2ReviewNavOutputs;
        this.analyticsHelper = geniePlusV2ReviewDetailAnalyticsHelper;
        this.time = xVar;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
        final d0<OrionReviewDetailsScreenState> d0VarA = s0.a((Object) null);
        this._uiState = d0VarA;
        this._bannerState = s0.a((Object) null);
        this.noDialogScreenState = new OrionReviewDetailsScreenState((ReviewDetailsUiState) null, ReviewDetailsDialogState.NoDialog.INSTANCE);
        this.dialogScreenState = new OrionReviewDetailsScreenState((ReviewDetailsUiState) null, ReviewDetailsDialogState.OfferExpiredDialogObject.INSTANCE);
        this._screenTitleFlow = s0.a(new ReviewDetailsTitleDisplayState(TextWithAccessibility.Companion.empty()));
        this._eventsFlow = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this.orionGeniePlusOrderDetailsFlow = s0.a((Object) null);
        this.analyticsPassThrough = CollectionsKt.emptyList();
        po0.k.P(po0.k.U(new po0.i<OrionReviewDetailsScreenState>() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$special$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 GeniePlusV2ReviewDetailViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel\n*L\n1#1,49:1\n18#2:50\n19#2:52\n163#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements po0.j {
                final /* synthetic */ po0.j $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$special$$inlined$filter$1$2", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {ServicesConstants.VALUE, "$completion", ServicesConstants.VALUE, "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(po0.j jVar) {
                    this.$this_unsafeFlow = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        po0.j jVar = this.$this_unsafeFlow;
                        OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) obj;
                        if ((orionReviewDetailsScreenState != null ? orionReviewDetailsScreenState.getUiState() : null) instanceof ReviewDetailsUiState.OrderDetailsFetched) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (jVar.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(po0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA.collect(new AnonymousClass2(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)), s1.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkBasketConflicts(ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched) {
        if (orderDetailsFetched == null || !orderDetailsFetched.getHasBasketConflict()) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkWarningStateAnalytics(ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetched) {
        List scrollableItems = orderDetailsFetched.getScrollableItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : scrollableItems) {
            if (obj instanceof OrionReviewDetailsItem.OrderItem) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IconWithTextConfig warningMessage = ((OrionReviewDetailsItem.OrderItem) it.next()).getData().getWarningMessage();
            if (warningMessage != null) {
                this.analyticsHelper.trackConflictWarningState(warningMessage.getText().getText());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00da, code lost:
    
        if (proceedWithPayment(r3, r2, r0) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ff, code lost:
    
        if (makeErrorUiState((com.disney.wdpro.ma.support.core.result.Result.Failure) r11, r0) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object continueWithOneClickFlow(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.continueWithOneClickFlow(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if (r9 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bd, code lost:
    
        if (makeErrorUiState((com.disney.wdpro.ma.support.core.result.Result.Failure) r9, r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object continueWithUCFlow(java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.continueWithUCFlow(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitDismissDialogState() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00961(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitGeneralErrorBannerState() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00971(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitNoBannerState() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00981(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails geniePlusOrderDetailsMapper(OrionGeniePlusOrderDetails orderDetails) {
        String id = orderDetails.getId();
        String totalPrice = orderDetails.getTotalPrice();
        List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> items = orderDetails.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails : items) {
            String id2 = orionGeniePlusOrderItemDetails.getId();
            String productContentId = orionGeniePlusOrderItemDetails.getProductContentId();
            String productName = orionGeniePlusOrderItemDetails.getProductName();
            String productId = orionGeniePlusOrderItemDetails.getProductId();
            String productPricePer = orionGeniePlusOrderItemDetails.getProductPricePer();
            LocalDate date = orionGeniePlusOrderItemDetails.getDate();
            String totalPrice2 = orionGeniePlusOrderItemDetails.getTotalPrice();
            String subTotalPrice = orionGeniePlusOrderItemDetails.getSubTotalPrice();
            List guests = orionGeniePlusOrderItemDetails.getGuests();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = guests.iterator();
            while (it.hasNext()) {
                String displayName = ((Guest) it.next()).getDisplayName();
                if (displayName != null) {
                    arrayList2.add(displayName);
                }
            }
            arrayList.add(new OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails(id2, productContentId, productId, productName, date, totalPrice2, subTotalPrice, arrayList2, productPricePer));
        }
        return new OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails(id, totalPrice, arrayList, orderDetails.totalPartySize());
    }

    private final ReviewDetailBannerState getErrorBannerInteractiveState(String bannerKey, boolean screenInteractive, final Function0<Unit> onClose, Function0<Unit> onRetry) {
        Function0<Unit> function0;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = this.screenContent;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent2 = null;
        if (orionGenieReviewDetailsV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        }
        OrionErrorBannerScreenContent orionErrorBannerScreenContent = (OrionErrorBannerScreenContent) orionGenieReviewDetailsV2ScreenContent.getErrorBanners().get(bannerKey);
        if (orionErrorBannerScreenContent == null) {
            return null;
        }
        if (onRetry != null) {
            emitNoBannerState();
            function0 = onRetry;
        } else {
            function0 = null;
        }
        ReviewDetailErrorBannerStateFactory reviewDetailErrorBannerStateFactory = this.bannerStateFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent3 = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionGenieReviewDetailsV2ScreenContent2 = orionGenieReviewDetailsV2ScreenContent3;
        }
        return reviewDetailErrorBannerStateFactory.getUIStateFor((ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput) new ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput.InteractiveBanner(orionGenieReviewDetailsV2ScreenContent2.getScreenTitle(), orionErrorBannerScreenContent, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.j
            public final Object invoke() {
                return GeniePlusV2ReviewDetailViewModel.getErrorBannerInteractiveState$lambda$1$1(this.a, onClose);
            }
        }, function0, screenInteractive));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ReviewDetailBannerState getErrorBannerInteractiveState$default(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, String str, boolean z, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = BANNER_ERROR_TYPE_SERVICE;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.k
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        return geniePlusV2ReviewDetailViewModel.getErrorBannerInteractiveState(str, z, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getErrorBannerInteractiveState$lambda$1$1(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, Function0 function0) {
        geniePlusV2ReviewDetailViewModel.emitNoBannerState();
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final OrionReviewDetailsScreenState getLoadingState(TextWithAccessibility message) {
        return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, new ReviewDetailsUiState.Loading(message), (ReviewDetailsDialogState) null, 2, (Object) null);
    }

    static /* synthetic */ OrionReviewDetailsScreenState getLoadingState$default(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = geniePlusV2ReviewDetailViewModel.screenContent;
            if (orionGenieReviewDetailsV2ScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionGenieReviewDetailsV2ScreenContent = null;
            }
            textWithAccessibility = orionGenieReviewDetailsV2ScreenContent.getLoading();
        }
        return geniePlusV2ReviewDetailViewModel.getLoadingState(textWithAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:1: B:41:0x00df->B:96:?, LOOP_END, SYNTHETIC] */
    public final Object getOrderDetails(boolean z, Continuation<? super OrionReviewDetailsScreenState> continuation) throws NoWhenBranchMatchedException {
        C00991 c00991;
        boolean z2;
        boolean z3;
        boolean z4;
        Result result;
        Result.Success success;
        ArrayList arrayList;
        OrionReviewDetailsScreenState orderDetailsSuccessfulViewState;
        ReviewDetailsUiState.EmptyBasket uiState;
        ReviewDetailsUiState.EmptyBasket emptyBasket;
        String text;
        Set<String> set;
        Set<String> set2;
        TextWithAccessibility stateDescription;
        List guests;
        Iterator it;
        boolean z5;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent;
        OrionErrorBannerScreenContent orionErrorBannerScreenContent;
        OrionErrorBannerScreenContent orionErrorBannerScreenContent2;
        Set<String> set3;
        Set<String> set4;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            int i = c00991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00991.label = i - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        C00991 c00992 = c00991;
        Object objInvoke = c00992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00992.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase = this.orderDetailsUseCase;
            String str = this.orderId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionDeepLinkConstants.ORDER_ID_KEY);
                str = null;
            }
            c00992.Z$0 = z;
            c00992.label = 1;
            objInvoke = orionGeniePlusGetOrderDetailsUseCase.invoke(str, c00992);
            if (objInvoke != coroutine_suspended) {
                z2 = z;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3 = c00992.Z$0;
                ResultKt.throwOnFailure(objInvoke);
                if (z3) {
                    GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper = this.analyticsHelper;
                    List listEmptyList = CollectionsKt.emptyList();
                    orionGenieReviewDetailsV2ScreenContent = this.screenContent;
                    if (orionGenieReviewDetailsV2ScreenContent == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionGenieReviewDetailsV2ScreenContent = null;
                    }
                    orionErrorBannerScreenContent = (OrionErrorBannerScreenContent) orionGenieReviewDetailsV2ScreenContent.getErrorBanners().get(BANNER_ERROR_TYPE_SERVICE);
                    if (orionErrorBannerScreenContent != null) {
                        orionErrorBannerScreenContent2 = new OrionErrorBannerScreenContent(orionErrorBannerScreenContent.getTitle(), orionErrorBannerScreenContent.getMessage());
                    } else {
                        orionErrorBannerScreenContent2 = null;
                    }
                    set3 = this.onboardedIds;
                    if (set3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
                        set4 = null;
                    } else {
                        set4 = set3;
                    }
                    GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper, listEmptyList, null, orionErrorBannerScreenContent2, set4, 2, null);
                }
                return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, ReviewDetailsUiState.NoContentToDisplay.INSTANCE, (ReviewDetailsDialogState) null, 2, (Object) null);
            }
            z4 = c00992.Z$0;
            result = (Result) c00992.L$0;
            ResultKt.throwOnFailure(objInvoke);
            success = (Result.Success) result;
            List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> items = ((OrionGeniePlusOrderDetails) success.getData()).getItems();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            for (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails : items) {
                guests = orionGeniePlusOrderItemDetails.getGuests();
                if (!(guests instanceof Collection) && guests.isEmpty()) {
                    z5 = false;
                    break;
                    break;
                }
                it = guests.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z5 = false;
                        break;
                    }
                    if (Intrinsics.areEqual(((Guest) it.next()).getPrimary(), Boxing.boxBoolean(true))) {
                        z5 = true;
                        break;
                    }
                }
                arrayList.add(new OrionOneClickAnalyticsPassThrough(z5, orionGeniePlusOrderItemDetails.getProductId(), "gplus", orionGeniePlusOrderItemDetails.getGuests().size(), orionGeniePlusOrderItemDetails.getProductPricePer(), ((OrionGeniePlusOrderDetails) success.getData()).getTotalPrice(), (LocalTime) null, new OrionPaymentFacilityInfo(orionGeniePlusOrderItemDetails.getProductId(), "", (OrionPaymentFacilityInfo.PreferenceStatus) null, 4, (DefaultConstructorMarker) null), orionGeniePlusOrderItemDetails.getDate(), 64, (DefaultConstructorMarker) null));
            }
            this.analyticsPassThrough = arrayList;
            orderDetailsSuccessfulViewState = getOrderDetailsSuccessfulViewState((OrionGeniePlusOrderDetails) success.getData());
            if (z4) {
                GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper2 = this.analyticsHelper;
                List items2 = ((OrionGeniePlusOrderDetails) success.getData()).getItems();
                uiState = orderDetailsSuccessfulViewState.getUiState();
                if (uiState instanceof ReviewDetailsUiState.EmptyBasket) {
                    emptyBasket = uiState;
                } else {
                    emptyBasket = null;
                }
                if (emptyBasket != null || (stateDescription = emptyBasket.getStateDescription()) == null) {
                    text = null;
                } else {
                    text = stateDescription.getText();
                }
                set = this.onboardedIds;
                if (set == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
                    set2 = null;
                } else {
                    set2 = set;
                }
                GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper2, items2, text, null, set2, 4, null);
            }
            return orderDetailsSuccessfulViewState;
        }
        boolean z6 = c00992.Z$0;
        ResultKt.throwOnFailure(objInvoke);
        z2 = z6;
        Result result2 = (Result) objInvoke;
        if (result2 instanceof Result.Success) {
            this.isCartEmpty = false;
            d0<OrionGeniePlusOrderDetails> d0Var = this.orionGeniePlusOrderDetailsFlow;
            Object data = ((Result.Success) result2).getData();
            c00992.L$0 = result2;
            c00992.Z$0 = z2;
            c00992.label = 2;
            if (d0Var.emit(data, c00992) != coroutine_suspended) {
                z4 = z2;
                result = result2;
                success = (Result.Success) result;
                List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> items3 = ((OrionGeniePlusOrderDetails) success.getData()).getItems();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
                while (r1.hasNext()) {
                    guests = orionGeniePlusOrderItemDetails.getGuests();
                    if (!(guests instanceof Collection)) {
                        it = guests.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                                break;
                            }
                            if (Intrinsics.areEqual(((Guest) it.next()).getPrimary(), Boxing.boxBoolean(true))) {
                                z5 = true;
                                break;
                                break;
                            }
                        }
                    } else {
                        it = guests.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                                break;
                            }
                            if (Intrinsics.areEqual(((Guest) it.next()).getPrimary(), Boxing.boxBoolean(true))) {
                                z5 = true;
                                break;
                                break;
                            }
                        }
                    }
                    arrayList.add(new OrionOneClickAnalyticsPassThrough(z5, orionGeniePlusOrderItemDetails.getProductId(), "gplus", orionGeniePlusOrderItemDetails.getGuests().size(), orionGeniePlusOrderItemDetails.getProductPricePer(), ((OrionGeniePlusOrderDetails) success.getData()).getTotalPrice(), (LocalTime) null, new OrionPaymentFacilityInfo(orionGeniePlusOrderItemDetails.getProductId(), "", (OrionPaymentFacilityInfo.PreferenceStatus) null, 4, (DefaultConstructorMarker) null), orionGeniePlusOrderItemDetails.getDate(), 64, (DefaultConstructorMarker) null));
                }
                this.analyticsPassThrough = arrayList;
                orderDetailsSuccessfulViewState = getOrderDetailsSuccessfulViewState((OrionGeniePlusOrderDetails) success.getData());
                if (z4) {
                    GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper3 = this.analyticsHelper;
                    List items4 = ((OrionGeniePlusOrderDetails) success.getData()).getItems();
                    uiState = orderDetailsSuccessfulViewState.getUiState();
                    if (uiState instanceof ReviewDetailsUiState.EmptyBasket) {
                        emptyBasket = uiState;
                    } else {
                        emptyBasket = null;
                    }
                    if (emptyBasket != null) {
                        text = null;
                    } else {
                        text = null;
                    }
                    set = this.onboardedIds;
                    if (set == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
                        set2 = null;
                    } else {
                        set2 = set;
                    }
                    GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper3, items4, text, null, set2, 4, null);
                }
                return orderDetailsSuccessfulViewState;
            }
        } else {
            if (!(result2 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Exception exception = ((Result.Failure) result2).getException();
            if (exception instanceof OrderExpiredException) {
                return onOfferExpired((OrderExpiredException) exception);
            }
            d0<ReviewDetailBannerState> d0Var2 = this._bannerState;
            ReviewDetailBannerState errorBannerInteractiveState$default = getErrorBannerInteractiveState$default(this, null, false, null, new AnonymousClass4(this), 7, null);
            c00992.L$0 = SpillingKt.nullOutSpilledVariable(result2);
            c00992.L$1 = SpillingKt.nullOutSpilledVariable(exception);
            c00992.Z$0 = z2;
            c00992.label = 3;
            if (d0Var2.emit(errorBannerInteractiveState$default, c00992) != coroutine_suspended) {
                z3 = z2;
                if (z3) {
                    GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper4 = this.analyticsHelper;
                    List listEmptyList2 = CollectionsKt.emptyList();
                    orionGenieReviewDetailsV2ScreenContent = this.screenContent;
                    if (orionGenieReviewDetailsV2ScreenContent == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionGenieReviewDetailsV2ScreenContent = null;
                    }
                    orionErrorBannerScreenContent = (OrionErrorBannerScreenContent) orionGenieReviewDetailsV2ScreenContent.getErrorBanners().get(BANNER_ERROR_TYPE_SERVICE);
                    if (orionErrorBannerScreenContent != null) {
                        orionErrorBannerScreenContent2 = new OrionErrorBannerScreenContent(orionErrorBannerScreenContent.getTitle(), orionErrorBannerScreenContent.getMessage());
                    } else {
                        orionErrorBannerScreenContent2 = null;
                    }
                    set3 = this.onboardedIds;
                    if (set3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
                        set4 = null;
                    } else {
                        set4 = set3;
                    }
                    GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper4, listEmptyList2, null, orionErrorBannerScreenContent2, set4, 2, null);
                }
                return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, ReviewDetailsUiState.NoContentToDisplay.INSTANCE, (ReviewDetailsDialogState) null, 2, (Object) null);
            }
        }
        return coroutine_suspended;
    }

    static /* synthetic */ Object getOrderDetails$default(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return geniePlusV2ReviewDetailViewModel.getOrderDetails(z, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionReviewDetailsScreenState getOrderDetailsSuccessfulViewState(OrionGeniePlusOrderDetails details) throws NoWhenBranchMatchedException {
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent;
        OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory = this.viewItemsFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent2 = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        } else {
            orionGenieReviewDetailsV2ScreenContent = orionGenieReviewDetailsV2ScreenContent2;
        }
        Result.Success successInvoke = orionReviewDetailsV2ViewItemsFactory.invoke(new OrionReviewDetailsV2ViewItemsFactory.ReviewDetailsScreenState.OrderDetailsFetchSuccessful(details, orionGenieReviewDetailsV2ScreenContent, new GeniePlusV2ReviewDetailViewModel$getOrderDetailsSuccessfulViewState$viewResult$2(this), new GeniePlusV2ReviewDetailViewModel$getOrderDetailsSuccessfulViewState$viewResult$3(this), new GeniePlusV2ReviewDetailViewModel$getOrderDetailsSuccessfulViewState$viewResult$1(this)));
        if (!(successInvoke instanceof Result.Success)) {
            if (!(successInvoke instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            emitGeneralErrorBannerState();
            return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, ReviewDetailsUiState.NoContentToDisplay.INSTANCE, (ReviewDetailsDialogState) null, 2, (Object) null);
        }
        emitNoBannerState();
        Result.Success success = successInvoke;
        Object data = success.getData();
        checkBasketConflicts(data instanceof ReviewDetailsUiState.OrderDetailsFetched ? (ReviewDetailsUiState.OrderDetailsFetched) data : null);
        OrionReviewDetailsScreenState orionReviewDetailsScreenStateCopy$default = OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, (ReviewDetailsUiState) success.getData(), (ReviewDetailsDialogState) null, 2, (Object) null);
        this.lastOrderDetailsFetched = (ReviewDetailsUiState) success.getData();
        return orionReviewDetailsScreenStateCopy$default;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionReviewDetailsScreenState getViewStateForLastOrderItemRemoved() throws NoWhenBranchMatchedException {
        Set<String> set;
        TextWithAccessibility stateDescription;
        OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory = this.viewItemsFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        }
        Result.Success successInvoke = orionReviewDetailsV2ViewItemsFactory.invoke(new OrionReviewDetailsV2ViewItemsFactory.ReviewDetailsScreenState.LastOrderItemRemoved(orionGenieReviewDetailsV2ScreenContent, new GeniePlusV2ReviewDetailViewModel$getViewStateForLastOrderItemRemoved$viewResult$1(this)));
        if (!(successInvoke instanceof Result.Success)) {
            if (!(successInvoke instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            emitGeneralErrorBannerState();
            return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, this.lastOrderDetailsFetched, (ReviewDetailsDialogState) null, 2, (Object) null);
        }
        GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper = this.analyticsHelper;
        List listEmptyList = CollectionsKt.emptyList();
        Result.Success success = successInvoke;
        Object data = success.getData();
        ReviewDetailsUiState.EmptyBasket emptyBasket = data instanceof ReviewDetailsUiState.EmptyBasket ? (ReviewDetailsUiState.EmptyBasket) data : null;
        String text = (emptyBasket == null || (stateDescription = emptyBasket.getStateDescription()) == null) ? null : stateDescription.getText();
        Set<String> set2 = this.onboardedIds;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
            set = null;
        } else {
            set = set2;
        }
        GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper, listEmptyList, text, null, set, 4, null);
        return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, (ReviewDetailsUiState) success.getData(), (ReviewDetailsDialogState) null, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ReviewDetailsUiState getViewStateForScreenSelectionExpired() throws NoWhenBranchMatchedException {
        OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory = this.viewItemsFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        }
        Result.Success successInvoke = orionReviewDetailsV2ViewItemsFactory.invoke(new OrionReviewDetailsV2ViewItemsFactory.ReviewDetailsScreenState.SelectionExpired(orionGenieReviewDetailsV2ScreenContent, new GeniePlusV2ReviewDetailViewModel$getViewStateForScreenSelectionExpired$viewResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            return (ReviewDetailsUiState) successInvoke.getData();
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        emitGeneralErrorBannerState();
        return this.lastOrderDetailsFetched;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goBackAction() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01001(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleCtaAction(MAReviewDetailCTAAction action) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(action, MAReviewDetailCTAAction.PrimaryCTAAction.INSTANCE)) {
            onContinueCtaClicked();
        } else {
            if (!Intrinsics.areEqual(action, MAReviewDetailCTAAction.SecondaryCTAAction.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.analyticsHelper.trackAddAnotherAction();
            onAddAnotherClicked();
        }
    }

    private final OrionReviewDetailsScreenState handleOrderItemRemovalException(Result.Failure result) {
        Exception exception = result.getException();
        if (exception instanceof OrderExpiredException) {
            return onOfferExpired((OrderExpiredException) exception);
        }
        if (!(exception instanceof LastOrderItemDeletedException)) {
            return onOrderItemRemovalFailed(new C01011(this));
        }
        this.isCartEmpty = true;
        return getViewStateForLastOrderItemRemoved();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
    
        if (r2.emit(r11, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c6, code lost:
    
        if (r2.emit(r11, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeErrorUiState(com.disney.wdpro.ma.support.core.result.Result.Failure r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel.makeErrorUiState(com.disney.wdpro.ma.support.core.result.Result$Failure, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void onAddAnotherClicked() {
        String str;
        LocalDate localDate;
        LocalDate localDate2;
        if (this.isCartEmpty) {
            str = null;
        } else {
            String str2 = this.orderId;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionDeepLinkConstants.ORDER_ID_KEY);
                str = null;
            } else {
                str = str2;
            }
        }
        if (this.isDayPriorEnabled) {
            OrionGenieV2ReviewNavOutputs orionGenieV2ReviewNavOutputs = this.reviewNavOutputs;
            LocalDate localDate3 = this.availDate;
            if (localDate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availDate");
                localDate2 = null;
            } else {
                localDate2 = localDate3;
            }
            Set<String> set = this.onboardedIds;
            if (set == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
                set = null;
            }
            orionGenieV2ReviewNavOutputs.navigateToIntroWithDateSelection(str, localDate2, set, this.completionDeepLink, true);
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01041(null), 3, (Object) null);
            return;
        }
        OrionGenieV2ReviewNavOutputs orionGenieV2ReviewNavOutputs2 = this.reviewNavOutputs;
        Set<String> set2 = this.onboardedIds;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
            set2 = null;
        }
        String str3 = this.completionDeepLink;
        LocalDate localDate4 = this.availDate;
        if (localDate4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availDate");
            localDate = null;
        } else {
            localDate = localDate4;
        }
        orionGenieV2ReviewNavOutputs2.navigateToRouting(new OrionGeniePlusReviewPurchaseV2NavData(str, set2, str3, localDate, true));
    }

    private final f2 onContinueCtaClicked() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01061(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onImportantDetailsClicked(OrderItemDetails orderItem) {
        List items;
        Object obj = null;
        this.legalNavigator.navigateToLegalDetails(null, orderItem.getProductContentId(), OrionAnalyticsProductType.GENIE_PLUS, null);
        OrionGeniePlusOrderDetails orionGeniePlusOrderDetails = (OrionGeniePlusOrderDetails) this.orionGeniePlusOrderDetailsFlow.getValue();
        if (orionGeniePlusOrderDetails == null || (items = orionGeniePlusOrderDetails.getItems()) == null) {
            return;
        }
        for (Object obj2 : items) {
            if (Intrinsics.areEqual(((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) obj2).getId(), orderItem.getId())) {
                obj = obj2;
                break;
            }
        }
        OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) obj;
        if (orionGeniePlusOrderItemDetails != null) {
            this.analyticsHelper.trackSeeImportantDetailsAction(orionGeniePlusOrderItemDetails);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLeftButtonClicked() {
        emitDismissDialogState();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionReviewDetailsScreenState onOfferExpired(OrderExpiredException exception) throws NoWhenBranchMatchedException {
        String string;
        MAAnalyticsEventString eventsInformation;
        OrionReviewDetailsV2DialogStatesFactory orionReviewDetailsV2DialogStatesFactory = this.dialogStatesFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        }
        Result.Success successInvoke = orionReviewDetailsV2DialogStatesFactory.invoke(new OrionReviewDetailsV2DialogStatesFactory.OrionReviewDetailsDialogStates.OfferExpired(orionGenieReviewDetailsV2ScreenContent, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.f
            public final Object invoke() {
                return GeniePlusV2ReviewDetailViewModel.onOfferExpired$lambda$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.g
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.h
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }));
        if (!(successInvoke instanceof Result.Success)) {
            if (!(successInvoke instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            emitGeneralErrorBannerState();
            return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, getViewStateForScreenSelectionExpired(), (ReviewDetailsDialogState) null, 2, (Object) null);
        }
        Result.Success success = successInvoke;
        ReviewDetailsDialogState.OfferExpiredDialog offerExpiredDialog = (ReviewDetailsDialogState) success.getData();
        if (offerExpiredDialog instanceof ReviewDetailsDialogState.OfferExpiredDialog) {
            ExperienceExpiredModel dialogModel = offerExpiredDialog.getDialogModel();
            GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper = this.analyticsHelper;
            String strJoinToString$default = CollectionsKt.joinToString$default(this.analyticsPassThrough, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.i
                public final Object invoke(Object obj) {
                    return GeniePlusV2ReviewDetailViewModel.onOfferExpired$lambda$3(this.a, (OrionOneClickAnalyticsPassThrough) obj);
                }
            }, 31, (Object) null);
            OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(this.analyticsPassThrough);
            if (orionOneClickAnalyticsPassThrough == null || (eventsInformation = orionOneClickAnalyticsPassThrough.getEventsInformation()) == null || (string = eventsInformation.toString()) == null) {
                string = "";
            }
            geniePlusV2ReviewDetailAnalyticsHelper.trackActionOfferExpired(strJoinToString$default, string, String.valueOf(exception.getStatusCode()), dialogModel.getMessage().getText(), dialogModel.getTitle().getText());
        }
        return this.dialogScreenState.copy(getViewStateForScreenSelectionExpired(), (ReviewDetailsDialogState) success.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onOfferExpired$lambda$0(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel) {
        geniePlusV2ReviewDetailViewModel.onStartOverListener();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onOfferExpired$lambda$3(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String offerExpiredProductString;
        return (orionOneClickAnalyticsPassThrough == null || (offerExpiredProductString = orionOneClickAnalyticsPassThrough.getOfferExpiredProductString(orionOneClickAnalyticsPassThrough.getTotalPrice(), geniePlusV2ReviewDetailViewModel.time)) == null) ? "" : offerExpiredProductString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionReviewDetailsScreenState onOrderItemRemovalFailed(Function0<Unit> reloadListener) throws NoWhenBranchMatchedException {
        OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory = this.viewItemsFactory;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = this.screenContent;
        if (orionGenieReviewDetailsV2ScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGenieReviewDetailsV2ScreenContent = null;
        }
        Result.Success successInvoke = orionReviewDetailsV2ViewItemsFactory.invoke(new OrionReviewDetailsV2ViewItemsFactory.ReviewDetailsScreenState.OrderItemRemovalFailed(orionGenieReviewDetailsV2ScreenContent, reloadListener));
        if (successInvoke instanceof Result.Success) {
            emitNoBannerState();
            return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, (ReviewDetailsUiState) successInvoke.getData(), (ReviewDetailsDialogState) null, 2, (Object) null);
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        emitGeneralErrorBannerState();
        return OrionReviewDetailsScreenState.copy$default(this.noDialogScreenState, ReviewDetailsUiState.NoContentToDisplay.INSTANCE, (ReviewDetailsDialogState) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRemoveOrderClicked(OrderItemDetails orderItem) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01071(orderItem, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRightButtonClicked(String orderItemId) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01081(orderItemId, null), 3, (Object) null);
    }

    private final void onStartOverListener() {
        this.analyticsHelper.trackActionOfferExpiredStartOver();
        OrionGenieV2ReviewNavOutputs orionGenieV2ReviewNavOutputs = this.reviewNavOutputs;
        String str = this.completionDeepLink;
        Set<String> set = this.onboardedIds;
        LocalDate localDate = null;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
            set = null;
        }
        LocalDate localDate2 = this.availDate;
        if (localDate2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availDate");
        } else {
            localDate = localDate2;
        }
        orionGenieV2ReviewNavOutputs.navigateToPurchaseFlow(str, set, localDate, this.cameFromIntroScreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object proceedWithPayment(OrionOrderInformation orionOrderInformation, String str, Continuation<? super Unit> continuation) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01092(orionOrderInformation, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadDetails() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01101(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object removeOrderItem(String str, Continuation<? super OrionReviewDetailsScreenState> continuation) throws NoWhenBranchMatchedException {
        C01111 c01111;
        Set<String> set;
        Result result;
        if (continuation instanceof C01111) {
            c01111 = (C01111) continuation;
            int i = c01111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01111.label = i - Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuation);
            }
        } else {
            c01111 = new C01111(continuation);
        }
        Object objInvoke = c01111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01111.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c01111.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result = (Result) c01111.L$1;
                ResultKt.throwOnFailure(objInvoke);
            }
            return getOrderDetailsSuccessfulViewState((OrionGeniePlusOrderDetails) ((Result.Success) result).getData());
        }
        ResultKt.throwOnFailure(objInvoke);
        OrionGeniePlusDeleteOrderItemUseCase orionGeniePlusDeleteOrderItemUseCase = this.deleteOrderItemUseCase;
        String str2 = this.orderId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OrionDeepLinkConstants.ORDER_ID_KEY);
            str2 = null;
        }
        c01111.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c01111.label = 1;
        objInvoke = orionGeniePlusDeleteOrderItemUseCase.invoke(str2, str, c01111);
        if (objInvoke != coroutine_suspended) {
        }
        return coroutine_suspended;
        Result result2 = (Result) objInvoke;
        if (!(result2 instanceof Result.Success)) {
            if (result2 instanceof Result.Failure) {
                return handleOrderItemRemovalException((Result.Failure) result2);
            }
            throw new NoWhenBranchMatchedException();
        }
        GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper = this.analyticsHelper;
        Result.Success success = (Result.Success) result2;
        List items = ((OrionGeniePlusOrderDetails) success.getData()).getItems();
        Set<String> set2 = this.onboardedIds;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardedIds");
            set = null;
        } else {
            set = set2;
        }
        GeniePlusV2ReviewDetailAnalyticsHelper.trackScreenLoadState$default(geniePlusV2ReviewDetailAnalyticsHelper, items, null, null, set, 6, null);
        d0<OrionGeniePlusOrderDetails> d0Var = this.orionGeniePlusOrderDetailsFlow;
        Object data = success.getData();
        c01111.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c01111.L$1 = result2;
        c01111.label = 2;
        if (d0Var.emit(data, c01111) != coroutine_suspended) {
            result = result2;
            return getOrderDetailsSuccessfulViewState((OrionGeniePlusOrderDetails) ((Result.Success) result).getData());
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 retryFetchProductDetails() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01121(null), 3, (Object) null);
    }

    @NotNull
    public final StateFlow<ReviewDetailBannerState> getBannerStateFlow() {
        return po0.k.c(this._bannerState);
    }

    @NotNull
    public final h0<ReviewDetailEvent> getEventsFlow() {
        return po0.k.b(this._eventsFlow);
    }

    @NotNull
    public final StateFlow<ReviewDetailsTitleDisplayState> getScreenTitleFlow() {
        return po0.k.c(this._screenTitleFlow);
    }

    @NotNull
    public final StateFlow<OrionReviewDetailsScreenState> getUiStateFlow() {
        return po0.k.c(this._uiState);
    }

    public final void initFlow(@NotNull String orderId, @NotNull Set<String> selectedGuests, @Nullable String completionDeepLink, @NotNull LocalDate availDate, boolean oneClickEnabledByConfig, boolean dayPriorEnabled, @NotNull Set<String> onboardedIds, boolean cameFromIntroScreen) {
        Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        this.orderId = orderId;
        this.eligibleGuests = selectedGuests;
        this.completionDeepLink = completionDeepLink;
        this.availDate = availDate;
        this.oneClickEnabled = oneClickEnabledByConfig;
        this.cameFromIntroScreen = cameFromIntroScreen;
        this.isDayPriorEnabled = dayPriorEnabled;
        this.onboardedIds = onboardedIds;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01021(onboardedIds, null), 3, (Object) null);
    }

    public final boolean onBackPressed() {
        if (!(this._bannerState.getValue() instanceof ReviewDetailBannerState.NoBanner)) {
            return true;
        }
        onCloseIconClicked();
        return true;
    }

    public final void onCloseIconClicked() {
        this.globalCtaAnalyticsHelper.trackCloseAction(OrionAnalyticsProductType.GENIE_PLUS);
        OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) this._uiState.getValue();
        if ((orionReviewDetailsScreenState != null ? orionReviewDetailsScreenState.getUiState() : null) instanceof ReviewDetailsUiState.EmptyBasket) {
            goBackAction();
        } else {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01051(null), 3, (Object) null);
        }
    }

    public final void onOneClickPaymentCancelled() {
        retryFetchProductDetails();
    }
}
