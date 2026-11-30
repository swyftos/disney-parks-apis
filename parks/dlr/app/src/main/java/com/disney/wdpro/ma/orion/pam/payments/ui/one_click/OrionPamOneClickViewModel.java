package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerState;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionRetryBannerModel;
import com.disney.wdpro.ma.orion.domain.repositories.common.model.OrionCommonScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamTransactionFlowType;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PaymentResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetContentUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.Booking;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.GuestContactInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsLoginNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentCardInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimer;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimerDialogFactory;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimerDialogFactory.Builder;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsOutput;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 ¸\u00012\u00020\u0001:\b¹\u0001º\u0001»\u0001¸\u0001BÅ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0010\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u00190\u0018j\u0002`\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0013\u00104\u001a\u000203*\u000202H\u0002¢\u0006\u0004\b4\u00105JA\u0010<\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00106*\u0004\u0018\u00010\u00162!\u0010;\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(:\u0012\u0004\u0012\u00028\u000007H\u0082\b¢\u0006\u0004\b<\u0010=J\u0017\u0010A\u001a\u00020@2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bI\u0010JJ\u001d\u0010M\u001a\u00020@2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0GH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020@H\u0002¢\u0006\u0004\bO\u0010DJ\u000f\u0010P\u001a\u00020@H\u0002¢\u0006\u0004\bP\u0010DJ\u000f\u0010Q\u001a\u00020@H\u0002¢\u0006\u0004\bQ\u0010DJ\u000f\u0010R\u001a\u00020@H\u0002¢\u0006\u0004\bR\u0010DJ\u000f\u0010S\u001a\u00020@H\u0002¢\u0006\u0004\bS\u0010DJ\u0017\u0010U\u001a\u00020@2\u0006\u0010L\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Z\u001a\u00020@2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020WH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020@H\u0002¢\u0006\u0004\b\\\u0010DJ\u000f\u0010]\u001a\u00020@H\u0002¢\u0006\u0004\b]\u0010DJ\u000f\u0010^\u001a\u00020@H\u0002¢\u0006\u0004\b^\u0010DJ\u000f\u0010_\u001a\u00020@H\u0002¢\u0006\u0004\b_\u0010DJ,\u0010b\u001a\u00020@2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020W0G2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020W0GH\u0082@¢\u0006\u0004\bb\u0010cJ'\u0010f\u001a\u00020@\"\u0004\b\u0000\u00106*\b\u0012\u0004\u0012\u00028\u00000d2\u0006\u0010e\u001a\u00028\u0000H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020@2\u0006\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bj\u0010kJ\u0015\u0010n\u001a\u00020@2\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\u0015\u0010r\u001a\u00020@2\u0006\u0010q\u001a\u00020p¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020@¢\u0006\u0004\bt\u0010DJ\r\u0010u\u001a\u00020@¢\u0006\u0004\bu\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010vR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010wR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010xR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010yR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010zR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010{R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010|R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010}R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010~R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u007fR\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0080\u0001R\u001f\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u00190\u0018j\u0002`\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0081\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0082\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0083\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u0084\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u0085\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0086\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u0087\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u0088\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0089\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010\u008a\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010\u008b\u0001R\u0017\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bF\u0010\u008c\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R$\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010\u0093\u00018\u0006¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R \u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010G8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R&\u0010¤\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030£\u00010¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R+\u0010§\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030£\u00010¢\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010«\u0001\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010¥\u0001R$\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¨\u0001\u001a\u0006\b¶\u0001\u0010ª\u0001R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020K0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u009a\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010²\u0001¨\u0006¼\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;", "screenStateFactoryProvider", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "getGuestAuthToken", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "getJwtToken", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;", "loginNavigator", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "getGuestEmail", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "getGuestPhone", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentIsOntarioAddressUseCase;", "isOntarioAddress", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRenderer", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer;", "timerHelper", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;", "confirmationNavigator", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "termsAndConditionsNavigator", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCase;", "purchaseOrdersCheckoutUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetContentUseCase;", "commonScreenContent", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "orionPamNewRelicReporter", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentIsOntarioAddressUseCase;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCase;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetContentUseCase;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "toFlow", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "T", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "content", "block", "letOrContentError", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "failureType", "", "processFailureType", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;)V", "loginSuccess", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "orderInformation", "", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "getAnalyticsPassThrough", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;)Ljava/util/List;", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "cardsReadyToProcess", "(Ljava/util/List;)V", "onTermsAndConditionsClicked", "emitGeneralError", "emitSessionLoadingError", "retryPaymentSession", "processPayment", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "paymentSuccessful", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "", "title", "message", "trackBookingOrderFailureAnalytics", "(Ljava/lang/String;Ljava/lang/String;)V", "trackBookingOrderFailureStartOverAnalytics", "showBookingFailurePopup", "onStartOverClick", "generateGeneralPaymentError", "confirmationCode", "authorizationCode", "fulfillOrder", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/d0;", "value", "emitInViewModelScope", "(Lzm0/d0;Ljava/lang/Object;)V", "", "offerRemainingSeconds", "startTimerWithRemainingSeconds", "(I)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "paymentConfig", "init", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "paymentEvent", "onPaymentBtnEvent", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;)V", "onClose", "resetScreenState", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentIsOntarioAddressUseCase;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCase;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetContentUseCase;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "paymentSessionData", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "_screenState", "Lzm0/d0;", "Lzm0/i;", "screenState", "Lzm0/i;", "getScreenState", "()Lzm0/i;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentCardInformation;", "cardInformation", "Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;", "guestInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;", "Ljava/time/LocalDateTime;", "searchTime", "Ljava/time/LocalDateTime;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "_paymentProcessEvents", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "paymentProcessEvents", "Landroidx/lifecycle/m0;", "getPaymentProcessEvents", "()Landroidx/lifecycle/m0;", "paymentConfiguration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", OrionPamPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "Lkotlinx/coroutines/f2;", "timerJob", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;", "_vmTimerState", "vmTimerState", "getVmTimerState", "noCardsJob", "Companion", "ScreenState", "OneClickPaymentEvent", "VMTimerState", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,967:1\n410#1,2:968\n413#1,4:971\n410#1,7:975\n410#1,2:986\n413#1,4:992\n410#1,7:996\n410#1,7:1003\n410#1,7:1010\n1#2:970\n1563#3:982\n1634#3,3:983\n1563#3:988\n1634#3,3:989\n62#4,2:1017\n71#4,2:1019\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel\n*L\n314#1:968,2\n314#1:971,4\n515#1:975,7\n583#1:986,2\n583#1:992,4\n683#1:996,7\n761#1:1003,7\n870#1:1010,7\n559#1:982\n559#1:983,3\n598#1:988\n598#1:989,3\n904#1:1017,2\n924#1:1019,2\n*E\n"})
public final class OrionPamOneClickViewModel extends r1 {

    @NotNull
    private static final String ANALYTICS_SCHEME_KEY_TEMPLATE = "{scheme}";

    @NotNull
    private static final String LOADER_ICON_ASPECT_RATIO = "w, 1:1";

    @NotNull
    private static final String MODIFICATION_KEY = "modification";

    @NotNull
    private final r0<MAConsumeOnceEvent<OneClickPaymentEvent>> _paymentProcessEvents;

    @NotNull
    private final d0<ScreenState> _screenState;

    @NotNull
    private final r0<VMTimerState> _vmTimerState;

    @NotNull
    private final OrionPamPaymentCheckoutAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAAssetTypeRendererFactory assetRenderer;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private List<PaymentCardInformation> cardInformation;

    @NotNull
    private List<BasicCardDetails> cards;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @NotNull
    private final OrionGeniePlusV2GetContentUseCase commonScreenContent;

    @NotNull
    private final OrionPamPaymentConfirmationNavigator confirmationNavigator;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final OrionPaymentGetGuestAuthTokenUseCase getGuestAuthToken;

    @NotNull
    private final OrionGetGuestEmailUseCase getGuestEmail;

    @NotNull
    private final OrionGetGuestPhoneNumberUseCase getGuestPhone;

    @NotNull
    private final OrionRefreshJwtTokenUseCase getJwtToken;
    private GuestContactInformation guestInformation;

    @NotNull
    private final OrionPamPaymentIsOntarioAddressUseCase isOntarioAddress;
    private Location location;

    @NotNull
    private final OrionPamPaymentsLoginNavigator loginNavigator;

    @Nullable
    private f2 noCardsJob;
    private PlanningOrderDomainModel orderInformation;

    @NotNull
    private final OrionPamNewRelicReporter orionPamNewRelicReporter;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;
    private OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentConfiguration;

    @NotNull
    private final m0<MAConsumeOnceEvent<OneClickPaymentEvent>> paymentProcessEvents;
    private ScreenState.LoadingPaymentInformation.PaymentSessionData paymentSessionData;

    @NotNull
    private final UltimateAndPamPurchaseOrdersCheckoutUseCase purchaseOrdersCheckoutUseCase;

    @Nullable
    private final OrionPamOneClickPaymentScreenContent screenContent;

    @NotNull
    private final zm0.i<ScreenState> screenState;

    @NotNull
    private final OrionPamOneClickScreenStateFactoryProvider screenStateFactoryProvider;

    @NotNull
    private LocalDateTime searchTime;

    @NotNull
    private final OrionTermsAndConditionsNavigator termsAndConditionsNavigator;

    @NotNull
    private final x time;

    @NotNull
    private final OrionPamOneClickTimer timerHelper;

    @Nullable
    private f2 timerJob;

    @NotNull
    private final m0<VMTimerState> vmTimerState;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "", "<init>", "()V", OrionPamPaymentAnalyticsConstants.PAYMENT_ERROR_ACTION, "UpdateAuthToken", "ProcessingPayment", "PaymentProcessedSuccessfully", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentProcessedSuccessfully;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$ProcessingPayment;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$UpdateAuthToken;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OneClickPaymentEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentProcessedSuccessfully;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PaymentProcessedSuccessfully extends OneClickPaymentEvent {
            public static final int $stable = 0;

            @NotNull
            public static final PaymentProcessedSuccessfully INSTANCE = new PaymentProcessedSuccessfully();

            private PaymentProcessedSuccessfully() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$ProcessingPayment;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "loaderType", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "loaderDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLoaderType", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "getLoaderDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProcessingPayment extends OneClickPaymentEvent {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loaderDescription;

            @NotNull
            private final MALoaderLayout.LoaderType loaderType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProcessingPayment(@NotNull MALoaderLayout.LoaderType loaderType, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(loaderType, "loaderType");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderDescription");
                this.loaderType = loaderType;
                this.loaderDescription = textWithAccessibility;
            }

            public static /* synthetic */ ProcessingPayment copy$default(ProcessingPayment processingPayment, MALoaderLayout.LoaderType loaderType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    loaderType = processingPayment.loaderType;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = processingPayment.loaderDescription;
                }
                return processingPayment.copy(loaderType, textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MALoaderLayout.LoaderType getLoaderType() {
                return this.loaderType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getLoaderDescription() {
                return this.loaderDescription;
            }

            @NotNull
            public final ProcessingPayment copy(@NotNull MALoaderLayout.LoaderType loaderType, @NotNull TextWithAccessibility loaderDescription) {
                Intrinsics.checkNotNullParameter(loaderType, "loaderType");
                Intrinsics.checkNotNullParameter(loaderDescription, "loaderDescription");
                return new ProcessingPayment(loaderType, loaderDescription);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProcessingPayment)) {
                    return false;
                }
                ProcessingPayment processingPayment = (ProcessingPayment) other;
                return Intrinsics.areEqual(this.loaderType, processingPayment.loaderType) && Intrinsics.areEqual(this.loaderDescription, processingPayment.loaderDescription);
            }

            @NotNull
            public final TextWithAccessibility getLoaderDescription() {
                return this.loaderDescription;
            }

            @NotNull
            public final MALoaderLayout.LoaderType getLoaderType() {
                return this.loaderType;
            }

            public int hashCode() {
                return (this.loaderType.hashCode() * 31) + this.loaderDescription.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProcessingPayment(loaderType=" + this.loaderType + ", loaderDescription=" + this.loaderDescription + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$UpdateAuthToken;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", "newToken", "", "<init>", "(Ljava/lang/String;)V", "getNewToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateAuthToken extends OneClickPaymentEvent {
            public static final int $stable = 0;

            @NotNull
            private final String newToken;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAuthToken(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "newToken");
                this.newToken = str;
            }

            public static /* synthetic */ UpdateAuthToken copy$default(UpdateAuthToken updateAuthToken, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateAuthToken.newToken;
                }
                return updateAuthToken.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getNewToken() {
                return this.newToken;
            }

            @NotNull
            public final UpdateAuthToken copy(@NotNull String newToken) {
                Intrinsics.checkNotNullParameter(newToken, "newToken");
                return new UpdateAuthToken(newToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateAuthToken) && Intrinsics.areEqual(this.newToken, ((UpdateAuthToken) other).newToken);
            }

            @NotNull
            public final String getNewToken() {
                return this.newToken;
            }

            public int hashCode() {
                return this.newToken.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateAuthToken(newToken=" + this.newToken + ")";
            }
        }

        public /* synthetic */ OneClickPaymentEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OneClickPaymentEvent() {
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent;", OrionPamPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ErrorType", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PaymentError extends OneClickPaymentEvent {
            public static final int $stable = 8;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final Location location;

            @NotNull
            private final TextWithAccessibility message;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "DECLINED", "OTHER", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public enum ErrorType {
                DECLINED,
                OTHER;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                @NotNull
                public static EnumEntries<ErrorType> getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaymentError(@NotNull Location location, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull ErrorType errorType) {
                super(null);
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                this.location = location;
                this.icon = mAAssetType;
                this.message = textWithAccessibility;
                this.errorType = errorType;
            }

            public static /* synthetic */ PaymentError copy$default(PaymentError paymentError, Location location, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ErrorType errorType, int i, Object obj) {
                if ((i & 1) != 0) {
                    location = paymentError.location;
                }
                if ((i & 2) != 0) {
                    mAAssetType = paymentError.icon;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = paymentError.message;
                }
                if ((i & 8) != 0) {
                    errorType = paymentError.errorType;
                }
                return paymentError.copy(location, mAAssetType, textWithAccessibility, errorType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Location getLocation() {
                return this.location;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final PaymentError copy(@NotNull Location location, @NotNull MAAssetType icon, @NotNull TextWithAccessibility message, @NotNull ErrorType errorType) {
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new PaymentError(location, icon, message, errorType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PaymentError)) {
                    return false;
                }
                PaymentError paymentError = (PaymentError) other;
                return this.location == paymentError.location && Intrinsics.areEqual(this.icon, paymentError.icon) && Intrinsics.areEqual(this.message, paymentError.message) && this.errorType == paymentError.errorType;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            public final Location getLocation() {
                return this.location;
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return (((((this.location.hashCode() * 31) + this.icon.hashCode()) * 31) + this.message.hashCode()) * 31) + this.errorType.hashCode();
            }

            @NotNull
            public String toString() {
                return "PaymentError(location=" + this.location + ", icon=" + this.icon + ", message=" + this.message + ", errorType=" + this.errorType + ")";
            }

            public /* synthetic */ PaymentError(Location location, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ErrorType errorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(location, mAAssetType, textWithAccessibility, (i & 8) != 0 ? ErrorType.OTHER : errorType);
            }
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "", "<init>", "()V", "InitialState", "LoadingPaymentInformation", "LoadedState", "TermsAndConditions", "ContentError", "UpdatePaymentHeader", "Error", "BookingFailure", "SessionLoadingFailure", "AddPaymentScreen", "RetryPaymentScreen", "IsViewCompact", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$AddPaymentScreen;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$BookingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$ContentError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$Error;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$InitialState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$IsViewCompact;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$RetryPaymentScreen;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$SessionLoadingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$TermsAndConditions;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$UpdatePaymentHeader;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$AddPaymentScreen;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AddPaymentScreen extends ScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final AddPaymentScreen INSTANCE = new AddPaymentScreen();

            private AddPaymentScreen() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$ContentError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentError extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentError(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.message = textWithAccessibility;
            }

            public static /* synthetic */ ContentError copy$default(ContentError contentError, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = contentError.message;
                }
                return contentError.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final ContentError copy(@NotNull TextWithAccessibility message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new ContentError(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentError) && Intrinsics.areEqual(this.message, ((ContentError) other).message);
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentError(message=" + this.message + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$Error;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadedState", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoadedState", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final LoadedState loadedState;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull LoadedState loadedState) {
                super(null);
                Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                Intrinsics.checkNotNullParameter(loadedState, "loadedState");
                this.icon = mAAssetType;
                this.message = textWithAccessibility;
                this.loadedState = loadedState;
            }

            public static /* synthetic */ Error copy$default(Error error, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, LoadedState loadedState, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAAssetType = error.icon;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = error.message;
                }
                if ((i & 4) != 0) {
                    loadedState = error.loadedState;
                }
                return error.copy(mAAssetType, textWithAccessibility, loadedState);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LoadedState getLoadedState() {
                return this.loadedState;
            }

            @NotNull
            public final Error copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility message, @NotNull LoadedState loadedState) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(loadedState, "loadedState");
                return new Error(icon, message, loadedState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.icon, error.icon) && Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.loadedState, error.loadedState);
            }

            @NotNull
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            public final LoadedState getLoadedState() {
                return this.loadedState;
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return (((this.icon.hashCode() * 31) + this.message.hashCode()) * 31) + this.loadedState.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(icon=" + this.icon + ", message=" + this.message + ", loadedState=" + this.loadedState + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$InitialState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InitialState extends ScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final InitialState INSTANCE = new InitialState();

            private InitialState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$IsViewCompact;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "isCompact", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IsViewCompact extends ScreenState {
            public static final int $stable = 0;
            private final boolean isCompact;

            public IsViewCompact(boolean z) {
                super(null);
                this.isCompact = z;
            }

            public static /* synthetic */ IsViewCompact copy$default(IsViewCompact isViewCompact, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = isViewCompact.isCompact;
                }
                return isViewCompact.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsCompact() {
                return this.isCompact;
            }

            @NotNull
            public final IsViewCompact copy(boolean isCompact) {
                return new IsViewCompact(isCompact);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof IsViewCompact) && this.isCompact == ((IsViewCompact) other).isCompact;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isCompact);
            }

            public final boolean isCompact() {
                return this.isCompact;
            }

            @NotNull
            public String toString() {
                return "IsViewCompact(isCompact=" + this.isCompact + ")";
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002'(BW\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019\u0082\u0001\u0002)*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "closeCtaAccessibility", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "cardSection", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "purchaseCta", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "getCardSection", "()Ljava/util/List;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "getPurchaseCta", "NotOntarioState", "OntarioState", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState$NotOntarioState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState$OntarioState;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class LoadedState extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<CardOnFile> cardSection;

            @NotNull
            private final String closeCtaAccessibility;

            @NotNull
            private final ContactInformation contactInformation;

            @NotNull
            private final DifferentPaymentMethodCta differentPaymentMethodCta;

            @NotNull
            private final PriceBreakDownSection priceBreakDownSection;

            @NotNull
            private final TextWithAccessibility purchaseCta;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final TextWithIcon sponsoredCard;

            @NotNull
            private final SupportedCardList supportedCards;

            @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0015HÆ\u0003Js\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState$NotOntarioState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "closeCtaAccessibility", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "cardSection", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "purchaseCta", "disclaimer", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "getCardSection", "()Ljava/util/List;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "getPurchaseCta", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class NotOntarioState extends LoadedState {
                public static final int $stable = 8;

                @NotNull
                private final List<CardOnFile> cardSection;

                @NotNull
                private final String closeCtaAccessibility;

                @NotNull
                private final ContactInformation contactInformation;

                @NotNull
                private final DifferentPaymentMethodCta differentPaymentMethodCta;

                @NotNull
                private final Disclaimer disclaimer;

                @NotNull
                private final PriceBreakDownSection priceBreakDownSection;

                @NotNull
                private final TextWithAccessibility purchaseCta;

                @NotNull
                private final TextWithAccessibility screenTitle;

                @NotNull
                private final TextWithIcon sponsoredCard;

                @NotNull
                private final SupportedCardList supportedCards;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public NotOntarioState(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> list, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Disclaimer disclaimer) {
                    super(str, textWithAccessibility, contactInformation, list, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList, textWithAccessibility2, null);
                    Intrinsics.checkNotNullParameter(str, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(list, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
                    Intrinsics.checkNotNullParameter(textWithAccessibility2, "purchaseCta");
                    Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
                    this.closeCtaAccessibility = str;
                    this.screenTitle = textWithAccessibility;
                    this.contactInformation = contactInformation;
                    this.cardSection = list;
                    this.priceBreakDownSection = priceBreakDownSection;
                    this.sponsoredCard = textWithIcon;
                    this.differentPaymentMethodCta = differentPaymentMethodCta;
                    this.supportedCards = supportedCardList;
                    this.purchaseCta = textWithAccessibility2;
                    this.disclaimer = disclaimer;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ NotOntarioState copy$default(NotOntarioState notOntarioState, String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, List list, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, TextWithAccessibility textWithAccessibility2, Disclaimer disclaimer, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = notOntarioState.closeCtaAccessibility;
                    }
                    if ((i & 2) != 0) {
                        textWithAccessibility = notOntarioState.screenTitle;
                    }
                    if ((i & 4) != 0) {
                        contactInformation = notOntarioState.contactInformation;
                    }
                    if ((i & 8) != 0) {
                        list = notOntarioState.cardSection;
                    }
                    if ((i & 16) != 0) {
                        priceBreakDownSection = notOntarioState.priceBreakDownSection;
                    }
                    if ((i & 32) != 0) {
                        textWithIcon = notOntarioState.sponsoredCard;
                    }
                    if ((i & 64) != 0) {
                        differentPaymentMethodCta = notOntarioState.differentPaymentMethodCta;
                    }
                    if ((i & 128) != 0) {
                        supportedCardList = notOntarioState.supportedCards;
                    }
                    if ((i & 256) != 0) {
                        textWithAccessibility2 = notOntarioState.purchaseCta;
                    }
                    if ((i & 512) != 0) {
                        disclaimer = notOntarioState.disclaimer;
                    }
                    TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
                    Disclaimer disclaimer2 = disclaimer;
                    DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
                    SupportedCardList supportedCardList2 = supportedCardList;
                    PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
                    TextWithIcon textWithIcon2 = textWithIcon;
                    return notOntarioState.copy(str, textWithAccessibility, contactInformation, list, priceBreakDownSection2, textWithIcon2, differentPaymentMethodCta2, supportedCardList2, textWithAccessibility3, disclaimer2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @NotNull
                /* JADX INFO: renamed from: component10, reason: from getter */
                public final Disclaimer getDisclaimer() {
                    return this.disclaimer;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @NotNull
                public final List<CardOnFile> component4() {
                    return this.cardSection;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @NotNull
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @NotNull
                /* JADX INFO: renamed from: component7, reason: from getter */
                public final DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @NotNull
                /* JADX INFO: renamed from: component8, reason: from getter */
                public final SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                @NotNull
                /* JADX INFO: renamed from: component9, reason: from getter */
                public final TextWithAccessibility getPurchaseCta() {
                    return this.purchaseCta;
                }

                @NotNull
                public final NotOntarioState copy(@NotNull String closeCtaAccessibility, @NotNull TextWithAccessibility screenTitle, @NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards, @NotNull TextWithAccessibility purchaseCta, @NotNull Disclaimer disclaimer) {
                    Intrinsics.checkNotNullParameter(closeCtaAccessibility, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardSection, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
                    Intrinsics.checkNotNullParameter(purchaseCta, "purchaseCta");
                    Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
                    return new NotOntarioState(closeCtaAccessibility, screenTitle, contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards, purchaseCta, disclaimer);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof NotOntarioState)) {
                        return false;
                    }
                    NotOntarioState notOntarioState = (NotOntarioState) other;
                    return Intrinsics.areEqual(this.closeCtaAccessibility, notOntarioState.closeCtaAccessibility) && Intrinsics.areEqual(this.screenTitle, notOntarioState.screenTitle) && Intrinsics.areEqual(this.contactInformation, notOntarioState.contactInformation) && Intrinsics.areEqual(this.cardSection, notOntarioState.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, notOntarioState.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, notOntarioState.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, notOntarioState.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, notOntarioState.supportedCards) && Intrinsics.areEqual(this.purchaseCta, notOntarioState.purchaseCta) && Intrinsics.areEqual(this.disclaimer, notOntarioState.disclaimer);
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public List<CardOnFile> getCardSection() {
                    return this.cardSection;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @NotNull
                public final Disclaimer getDisclaimer() {
                    return this.disclaimer;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getPurchaseCta() {
                    return this.purchaseCta;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                public int hashCode() {
                    return (((((((((((((((((this.closeCtaAccessibility.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.contactInformation.hashCode()) * 31) + this.cardSection.hashCode()) * 31) + this.priceBreakDownSection.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.differentPaymentMethodCta.hashCode()) * 31) + this.supportedCards.hashCode()) * 31) + this.purchaseCta.hashCode()) * 31) + this.disclaimer.hashCode();
                }

                @NotNull
                public String toString() {
                    return "NotOntarioState(closeCtaAccessibility=" + this.closeCtaAccessibility + ", screenTitle=" + this.screenTitle + ", contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ", purchaseCta=" + this.purchaseCta + ", disclaimer=" + this.disclaimer + ")";
                }
            }

            @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003Ji\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0005HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState$OntarioState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadedState;", "closeCtaAccessibility", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "cardSection", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "purchaseCta", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "getCardSection", "()Ljava/util/List;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "getPurchaseCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class OntarioState extends LoadedState {
                public static final int $stable = 8;

                @NotNull
                private final List<CardOnFile> cardSection;

                @NotNull
                private final String closeCtaAccessibility;

                @NotNull
                private final ContactInformation contactInformation;

                @NotNull
                private final DifferentPaymentMethodCta differentPaymentMethodCta;

                @NotNull
                private final PriceBreakDownSection priceBreakDownSection;

                @NotNull
                private final TextWithAccessibility purchaseCta;

                @NotNull
                private final TextWithAccessibility screenTitle;

                @NotNull
                private final TextWithIcon sponsoredCard;

                @NotNull
                private final SupportedCardList supportedCards;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public OntarioState(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> list, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList, @NotNull TextWithAccessibility textWithAccessibility2) {
                    super(str, textWithAccessibility, contactInformation, list, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList, textWithAccessibility2, null);
                    Intrinsics.checkNotNullParameter(str, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(list, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
                    Intrinsics.checkNotNullParameter(textWithAccessibility2, "purchaseCta");
                    this.closeCtaAccessibility = str;
                    this.screenTitle = textWithAccessibility;
                    this.contactInformation = contactInformation;
                    this.cardSection = list;
                    this.priceBreakDownSection = priceBreakDownSection;
                    this.sponsoredCard = textWithIcon;
                    this.differentPaymentMethodCta = differentPaymentMethodCta;
                    this.supportedCards = supportedCardList;
                    this.purchaseCta = textWithAccessibility2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ OntarioState copy$default(OntarioState ontarioState, String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, List list, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = ontarioState.closeCtaAccessibility;
                    }
                    if ((i & 2) != 0) {
                        textWithAccessibility = ontarioState.screenTitle;
                    }
                    if ((i & 4) != 0) {
                        contactInformation = ontarioState.contactInformation;
                    }
                    if ((i & 8) != 0) {
                        list = ontarioState.cardSection;
                    }
                    if ((i & 16) != 0) {
                        priceBreakDownSection = ontarioState.priceBreakDownSection;
                    }
                    if ((i & 32) != 0) {
                        textWithIcon = ontarioState.sponsoredCard;
                    }
                    if ((i & 64) != 0) {
                        differentPaymentMethodCta = ontarioState.differentPaymentMethodCta;
                    }
                    if ((i & 128) != 0) {
                        supportedCardList = ontarioState.supportedCards;
                    }
                    if ((i & 256) != 0) {
                        textWithAccessibility2 = ontarioState.purchaseCta;
                    }
                    SupportedCardList supportedCardList2 = supportedCardList;
                    TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
                    TextWithIcon textWithIcon2 = textWithIcon;
                    DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
                    PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
                    ContactInformation contactInformation2 = contactInformation;
                    return ontarioState.copy(str, textWithAccessibility, contactInformation2, list, priceBreakDownSection2, textWithIcon2, differentPaymentMethodCta2, supportedCardList2, textWithAccessibility3);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @NotNull
                public final List<CardOnFile> component4() {
                    return this.cardSection;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @NotNull
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @NotNull
                /* JADX INFO: renamed from: component7, reason: from getter */
                public final DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @NotNull
                /* JADX INFO: renamed from: component8, reason: from getter */
                public final SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                @NotNull
                /* JADX INFO: renamed from: component9, reason: from getter */
                public final TextWithAccessibility getPurchaseCta() {
                    return this.purchaseCta;
                }

                @NotNull
                public final OntarioState copy(@NotNull String closeCtaAccessibility, @NotNull TextWithAccessibility screenTitle, @NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards, @NotNull TextWithAccessibility purchaseCta) {
                    Intrinsics.checkNotNullParameter(closeCtaAccessibility, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardSection, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
                    Intrinsics.checkNotNullParameter(purchaseCta, "purchaseCta");
                    return new OntarioState(closeCtaAccessibility, screenTitle, contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards, purchaseCta);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof OntarioState)) {
                        return false;
                    }
                    OntarioState ontarioState = (OntarioState) other;
                    return Intrinsics.areEqual(this.closeCtaAccessibility, ontarioState.closeCtaAccessibility) && Intrinsics.areEqual(this.screenTitle, ontarioState.screenTitle) && Intrinsics.areEqual(this.contactInformation, ontarioState.contactInformation) && Intrinsics.areEqual(this.cardSection, ontarioState.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, ontarioState.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, ontarioState.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, ontarioState.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, ontarioState.supportedCards) && Intrinsics.areEqual(this.purchaseCta, ontarioState.purchaseCta);
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public List<CardOnFile> getCardSection() {
                    return this.cardSection;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getPurchaseCta() {
                    return this.purchaseCta;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                public int hashCode() {
                    return (((((((((((((((this.closeCtaAccessibility.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.contactInformation.hashCode()) * 31) + this.cardSection.hashCode()) * 31) + this.priceBreakDownSection.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.differentPaymentMethodCta.hashCode()) * 31) + this.supportedCards.hashCode()) * 31) + this.purchaseCta.hashCode();
                }

                @NotNull
                public String toString() {
                    return "OntarioState(closeCtaAccessibility=" + this.closeCtaAccessibility + ", screenTitle=" + this.screenTitle + ", contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ", purchaseCta=" + this.purchaseCta + ")";
                }
            }

            public /* synthetic */ LoadedState(String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, List list, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, TextWithAccessibility textWithAccessibility2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, textWithAccessibility, contactInformation, list, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList, textWithAccessibility2);
            }

            @NotNull
            public List<CardOnFile> getCardSection() {
                return this.cardSection;
            }

            @NotNull
            public String getCloseCtaAccessibility() {
                return this.closeCtaAccessibility;
            }

            @NotNull
            public ContactInformation getContactInformation() {
                return this.contactInformation;
            }

            @NotNull
            public DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                return this.differentPaymentMethodCta;
            }

            @NotNull
            public PriceBreakDownSection getPriceBreakDownSection() {
                return this.priceBreakDownSection;
            }

            @NotNull
            public TextWithAccessibility getPurchaseCta() {
                return this.purchaseCta;
            }

            @NotNull
            public TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public TextWithIcon getSponsoredCard() {
                return this.sponsoredCard;
            }

            @NotNull
            public SupportedCardList getSupportedCards() {
                return this.supportedCards;
            }

            private LoadedState(String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, List<CardOnFile> list, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, TextWithAccessibility textWithAccessibility2) {
                super(null);
                this.closeCtaAccessibility = str;
                this.screenTitle = textWithAccessibility;
                this.contactInformation = contactInformation;
                this.cardSection = list;
                this.priceBreakDownSection = priceBreakDownSection;
                this.sponsoredCard = textWithIcon;
                this.differentPaymentMethodCta = differentPaymentMethodCta;
                this.supportedCards = supportedCardList;
                this.purchaseCta = textWithAccessibility2;
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paymentSession", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;)V", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "PaymentSessionData", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadingPaymentInformation extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loaderText;

            @NotNull
            private final PaymentSessionData paymentSession;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "", "authenticationToken", "", "clientId", "sessionToken", "hmacToken", "hmacVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthenticationToken", "()Ljava/lang/String;", "getClientId", "getSessionToken", "getHmacToken", "getHmacVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PaymentSessionData {
                public static final int $stable = 0;

                @NotNull
                private final String authenticationToken;

                @NotNull
                private final String clientId;

                @NotNull
                private final String hmacToken;

                @NotNull
                private final String hmacVersion;

                @NotNull
                private final String sessionToken;

                public PaymentSessionData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                    Intrinsics.checkNotNullParameter(str, "authenticationToken");
                    Intrinsics.checkNotNullParameter(str2, "clientId");
                    Intrinsics.checkNotNullParameter(str3, "sessionToken");
                    Intrinsics.checkNotNullParameter(str4, "hmacToken");
                    Intrinsics.checkNotNullParameter(str5, "hmacVersion");
                    this.authenticationToken = str;
                    this.clientId = str2;
                    this.sessionToken = str3;
                    this.hmacToken = str4;
                    this.hmacVersion = str5;
                }

                public static /* synthetic */ PaymentSessionData copy$default(PaymentSessionData paymentSessionData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = paymentSessionData.authenticationToken;
                    }
                    if ((i & 2) != 0) {
                        str2 = paymentSessionData.clientId;
                    }
                    if ((i & 4) != 0) {
                        str3 = paymentSessionData.sessionToken;
                    }
                    if ((i & 8) != 0) {
                        str4 = paymentSessionData.hmacToken;
                    }
                    if ((i & 16) != 0) {
                        str5 = paymentSessionData.hmacVersion;
                    }
                    String str6 = str5;
                    String str7 = str3;
                    return paymentSessionData.copy(str, str2, str7, str4, str6);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAuthenticationToken() {
                    return this.authenticationToken;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getClientId() {
                    return this.clientId;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSessionToken() {
                    return this.sessionToken;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getHmacToken() {
                    return this.hmacToken;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getHmacVersion() {
                    return this.hmacVersion;
                }

                @NotNull
                public final PaymentSessionData copy(@NotNull String authenticationToken, @NotNull String clientId, @NotNull String sessionToken, @NotNull String hmacToken, @NotNull String hmacVersion) {
                    Intrinsics.checkNotNullParameter(authenticationToken, "authenticationToken");
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                    Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
                    Intrinsics.checkNotNullParameter(hmacToken, "hmacToken");
                    Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
                    return new PaymentSessionData(authenticationToken, clientId, sessionToken, hmacToken, hmacVersion);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PaymentSessionData)) {
                        return false;
                    }
                    PaymentSessionData paymentSessionData = (PaymentSessionData) other;
                    return Intrinsics.areEqual(this.authenticationToken, paymentSessionData.authenticationToken) && Intrinsics.areEqual(this.clientId, paymentSessionData.clientId) && Intrinsics.areEqual(this.sessionToken, paymentSessionData.sessionToken) && Intrinsics.areEqual(this.hmacToken, paymentSessionData.hmacToken) && Intrinsics.areEqual(this.hmacVersion, paymentSessionData.hmacVersion);
                }

                @NotNull
                public final String getAuthenticationToken() {
                    return this.authenticationToken;
                }

                @NotNull
                public final String getClientId() {
                    return this.clientId;
                }

                @NotNull
                public final String getHmacToken() {
                    return this.hmacToken;
                }

                @NotNull
                public final String getHmacVersion() {
                    return this.hmacVersion;
                }

                @NotNull
                public final String getSessionToken() {
                    return this.sessionToken;
                }

                public int hashCode() {
                    return (((((((this.authenticationToken.hashCode() * 31) + this.clientId.hashCode()) * 31) + this.sessionToken.hashCode()) * 31) + this.hmacToken.hashCode()) * 31) + this.hmacVersion.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PaymentSessionData(authenticationToken=" + this.authenticationToken + ", clientId=" + this.clientId + ", sessionToken=" + this.sessionToken + ", hmacToken=" + this.hmacToken + ", hmacVersion=" + this.hmacVersion + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadingPaymentInformation(@NotNull TextWithAccessibility textWithAccessibility, @NotNull PaymentSessionData paymentSessionData) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
                Intrinsics.checkNotNullParameter(paymentSessionData, "paymentSession");
                this.loaderText = textWithAccessibility;
                this.paymentSession = paymentSessionData;
            }

            public static /* synthetic */ LoadingPaymentInformation copy$default(LoadingPaymentInformation loadingPaymentInformation, TextWithAccessibility textWithAccessibility, PaymentSessionData paymentSessionData, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loadingPaymentInformation.loaderText;
                }
                if ((i & 2) != 0) {
                    paymentSessionData = loadingPaymentInformation.paymentSession;
                }
                return loadingPaymentInformation.copy(textWithAccessibility, paymentSessionData);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PaymentSessionData getPaymentSession() {
                return this.paymentSession;
            }

            @NotNull
            public final LoadingPaymentInformation copy(@NotNull TextWithAccessibility loaderText, @NotNull PaymentSessionData paymentSession) {
                Intrinsics.checkNotNullParameter(loaderText, "loaderText");
                Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
                return new LoadingPaymentInformation(loaderText, paymentSession);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadingPaymentInformation)) {
                    return false;
                }
                LoadingPaymentInformation loadingPaymentInformation = (LoadingPaymentInformation) other;
                return Intrinsics.areEqual(this.loaderText, loadingPaymentInformation.loaderText) && Intrinsics.areEqual(this.paymentSession, loadingPaymentInformation.paymentSession);
            }

            @NotNull
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            public final PaymentSessionData getPaymentSession() {
                return this.paymentSession;
            }

            public int hashCode() {
                return (this.loaderText.hashCode() * 31) + this.paymentSession.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoadingPaymentInformation(loaderText=" + this.loaderText + ", paymentSession=" + this.paymentSession + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$RetryPaymentScreen;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RetryPaymentScreen extends ScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final RetryPaymentScreen INSTANCE = new RetryPaymentScreen();

            private RetryPaymentScreen() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$SessionLoadingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "bannerState", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBannerState", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SessionLoadingFailure extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final BannerState bannerState;

            @NotNull
            private final TextWithAccessibility header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionLoadingFailure(@NotNull BannerState bannerState, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(bannerState, "bannerState");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
                this.bannerState = bannerState;
                this.header = textWithAccessibility;
            }

            public static /* synthetic */ SessionLoadingFailure copy$default(SessionLoadingFailure sessionLoadingFailure, BannerState bannerState, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    bannerState = sessionLoadingFailure.bannerState;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = sessionLoadingFailure.header;
                }
                return sessionLoadingFailure.copy(bannerState, textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BannerState getBannerState() {
                return this.bannerState;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getHeader() {
                return this.header;
            }

            @NotNull
            public final SessionLoadingFailure copy(@NotNull BannerState bannerState, @NotNull TextWithAccessibility header) {
                Intrinsics.checkNotNullParameter(bannerState, "bannerState");
                Intrinsics.checkNotNullParameter(header, "header");
                return new SessionLoadingFailure(bannerState, header);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SessionLoadingFailure)) {
                    return false;
                }
                SessionLoadingFailure sessionLoadingFailure = (SessionLoadingFailure) other;
                return Intrinsics.areEqual(this.bannerState, sessionLoadingFailure.bannerState) && Intrinsics.areEqual(this.header, sessionLoadingFailure.header);
            }

            @NotNull
            public final BannerState getBannerState() {
                return this.bannerState;
            }

            @NotNull
            public final TextWithAccessibility getHeader() {
                return this.header;
            }

            public int hashCode() {
                return (this.bannerState.hashCode() * 31) + this.header.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionLoadingFailure(bannerState=" + this.bannerState + ", header=" + this.header + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$TermsAndConditions;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", OrionPamPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "agreementCtaAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;Lkotlin/jvm/functions/Function0;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "getAgreementCtaAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TermsAndConditions extends ScreenState {
            public static final int $stable = 0;

            @Nullable
            private final Function0<Unit> agreementCtaAction;

            @NotNull
            private final Location location;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TermsAndConditions(@NotNull Location location, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                this.location = location;
                this.agreementCtaAction = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, Location location, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    location = termsAndConditions.location;
                }
                if ((i & 2) != 0) {
                    function0 = termsAndConditions.agreementCtaAction;
                }
                return termsAndConditions.copy(location, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Location getLocation() {
                return this.location;
            }

            @Nullable
            public final Function0<Unit> component2() {
                return this.agreementCtaAction;
            }

            @NotNull
            public final TermsAndConditions copy(@NotNull Location location, @Nullable Function0<Unit> agreementCtaAction) {
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                return new TermsAndConditions(location, agreementCtaAction);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TermsAndConditions)) {
                    return false;
                }
                TermsAndConditions termsAndConditions = (TermsAndConditions) other;
                return this.location == termsAndConditions.location && Intrinsics.areEqual(this.agreementCtaAction, termsAndConditions.agreementCtaAction);
            }

            @Nullable
            public final Function0<Unit> getAgreementCtaAction() {
                return this.agreementCtaAction;
            }

            @NotNull
            public final Location getLocation() {
                return this.location;
            }

            public int hashCode() {
                int iHashCode = this.location.hashCode() * 31;
                Function0<Unit> function0 = this.agreementCtaAction;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            @NotNull
            public String toString() {
                return "TermsAndConditions(location=" + this.location + ", agreementCtaAction=" + this.agreementCtaAction + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$UpdatePaymentHeader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdatePaymentHeader extends ScreenState {
            public static final int $stable = 0;

            @NotNull
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdatePaymentHeader(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "text");
                this.text = str;
            }

            public static /* synthetic */ UpdatePaymentHeader copy$default(UpdatePaymentHeader updatePaymentHeader, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updatePaymentHeader.text;
                }
                return updatePaymentHeader.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final UpdatePaymentHeader copy(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new UpdatePaymentHeader(text);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdatePaymentHeader) && Intrinsics.areEqual(this.text, ((UpdatePaymentHeader) other).text);
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdatePaymentHeader(text=" + this.text + ")";
            }
        }

        public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScreenState() {
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState$BookingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "dialogContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "startOverAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;Lkotlin/jvm/functions/Function0;)V", "getDialogContent", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "getStartOverAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BookingFailure extends ScreenState {
            public static final int $stable = 8;

            @Nullable
            private final OrionPamOneClickPaymentScreenContent.OrderReviewDialog dialogContent;

            @Nullable
            private final Function0<Unit> startOverAction;

            public BookingFailure(@Nullable OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog, @Nullable Function0<Unit> function0) {
                super(null);
                this.dialogContent = orderReviewDialog;
                this.startOverAction = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BookingFailure copy$default(BookingFailure bookingFailure, OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orderReviewDialog = bookingFailure.dialogContent;
                }
                if ((i & 2) != 0) {
                    function0 = bookingFailure.startOverAction;
                }
                return bookingFailure.copy(orderReviewDialog, function0);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPamOneClickPaymentScreenContent.OrderReviewDialog getDialogContent() {
                return this.dialogContent;
            }

            @Nullable
            public final Function0<Unit> component2() {
                return this.startOverAction;
            }

            @NotNull
            public final BookingFailure copy(@Nullable OrionPamOneClickPaymentScreenContent.OrderReviewDialog dialogContent, @Nullable Function0<Unit> startOverAction) {
                return new BookingFailure(dialogContent, startOverAction);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BookingFailure)) {
                    return false;
                }
                BookingFailure bookingFailure = (BookingFailure) other;
                return Intrinsics.areEqual(this.dialogContent, bookingFailure.dialogContent) && Intrinsics.areEqual(this.startOverAction, bookingFailure.startOverAction);
            }

            @Nullable
            public final OrionPamOneClickPaymentScreenContent.OrderReviewDialog getDialogContent() {
                return this.dialogContent;
            }

            @Nullable
            public final Function0<Unit> getStartOverAction() {
                return this.startOverAction;
            }

            public int hashCode() {
                OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog = this.dialogContent;
                int iHashCode = (orderReviewDialog == null ? 0 : orderReviewDialog.hashCode()) * 31;
                Function0<Unit> function0 = this.startOverAction;
                return iHashCode + (function0 != null ? function0.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "BookingFailure(dialogContent=" + this.dialogContent + ", startOverAction=" + this.startOverAction + ")";
            }

            public /* synthetic */ BookingFailure(OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orderReviewDialog, (i & 2) != 0 ? null : function0);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;", "", "<init>", "()V", "Warning", "Expired", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState$Warning;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class VMTimerState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003R\u00020\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003R\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;", "dialogFactoryBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;)V", "getDialogFactoryBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Expired extends VMTimerState {
            public static final int $stable = 8;

            @NotNull
            private final OrionPamOneClickTimerDialogFactory.Builder dialogFactoryBuilder;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Expired(@NotNull OrionPamOneClickTimerDialogFactory.Builder builder) {
                super(null);
                Intrinsics.checkNotNullParameter(builder, "dialogFactoryBuilder");
                this.dialogFactoryBuilder = builder;
            }

            public static /* synthetic */ Expired copy$default(Expired expired, OrionPamOneClickTimerDialogFactory.Builder builder, int i, Object obj) {
                if ((i & 1) != 0) {
                    builder = expired.dialogFactoryBuilder;
                }
                return expired.copy(builder);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPamOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            @NotNull
            public final Expired copy(@NotNull OrionPamOneClickTimerDialogFactory.Builder dialogFactoryBuilder) {
                Intrinsics.checkNotNullParameter(dialogFactoryBuilder, "dialogFactoryBuilder");
                return new Expired(dialogFactoryBuilder);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Expired) && Intrinsics.areEqual(this.dialogFactoryBuilder, ((Expired) other).dialogFactoryBuilder);
            }

            @NotNull
            public final OrionPamOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            public int hashCode() {
                return this.dialogFactoryBuilder.hashCode();
            }

            @NotNull
            public String toString() {
                return "Expired(dialogFactoryBuilder=" + this.dialogFactoryBuilder + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003R\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003R\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState$Warning;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$VMTimerState;", "dialogFactoryBuilder", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory;", "secondsUntilExpiry", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;I)V", "getDialogFactoryBuilder", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "getSecondsUntilExpiry", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Warning extends VMTimerState {
            public static final int $stable = 8;

            @NotNull
            private final OrionPamOneClickTimerDialogFactory.Builder dialogFactoryBuilder;
            private final int secondsUntilExpiry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Warning(@NotNull OrionPamOneClickTimerDialogFactory.Builder builder, int i) {
                super(null);
                Intrinsics.checkNotNullParameter(builder, "dialogFactoryBuilder");
                this.dialogFactoryBuilder = builder;
                this.secondsUntilExpiry = i;
            }

            public static /* synthetic */ Warning copy$default(Warning warning, OrionPamOneClickTimerDialogFactory.Builder builder, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    builder = warning.dialogFactoryBuilder;
                }
                if ((i2 & 2) != 0) {
                    i = warning.secondsUntilExpiry;
                }
                return warning.copy(builder, i);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPamOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getSecondsUntilExpiry() {
                return this.secondsUntilExpiry;
            }

            @NotNull
            public final Warning copy(@NotNull OrionPamOneClickTimerDialogFactory.Builder dialogFactoryBuilder, int secondsUntilExpiry) {
                Intrinsics.checkNotNullParameter(dialogFactoryBuilder, "dialogFactoryBuilder");
                return new Warning(dialogFactoryBuilder, secondsUntilExpiry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Warning)) {
                    return false;
                }
                Warning warning = (Warning) other;
                return Intrinsics.areEqual(this.dialogFactoryBuilder, warning.dialogFactoryBuilder) && this.secondsUntilExpiry == warning.secondsUntilExpiry;
            }

            @NotNull
            public final OrionPamOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            public final int getSecondsUntilExpiry() {
                return this.secondsUntilExpiry;
            }

            public int hashCode() {
                return (this.dialogFactoryBuilder.hashCode() * 31) + Integer.hashCode(this.secondsUntilExpiry);
            }

            @NotNull
            public String toString() {
                return "Warning(dialogFactoryBuilder=" + this.dialogFactoryBuilder + ", secondsUntilExpiry=" + this.secondsUntilExpiry + ")";
            }
        }

        public /* synthetic */ VMTimerState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private VMTimerState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.values().length];
            try {
                iArr[OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.PAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.ULTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.values().length];
            try {
                iArr2[OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.DECLINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.HIGH_TRUST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PamTransactionFlowType.Flow.values().length];
            try {
                iArr3[PamTransactionFlowType.Flow.PREMIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitInViewModelScope$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitInViewModelScope$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {936}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ d0<T> $this_emitInViewModelScope;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitInViewModelScope$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitInViewModelScope$1$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {937}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00161 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ d0<T> $this_emitInViewModelScope;
            final /* synthetic */ T $value;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00161(d0<T> d0Var, T t, Continuation<? super C00161> continuation) {
                super(2, continuation);
                this.$this_emitInViewModelScope = d0Var;
                this.$value = t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00161(this.$this_emitInViewModelScope, this.$value, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    d0<T> d0Var = this.$this_emitInViewModelScope;
                    T t = this.$value;
                    this.label = 1;
                    if (d0Var.emit(t, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(d0<T> d0Var, T t, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_emitInViewModelScope = d0Var;
            this.$value = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_emitInViewModelScope, this.$value, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p2 p2VarC = g1.c();
                C00161 c00161 = new C00161(this.$this_emitInViewModelScope, this.$value, null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(p2VarC, c00161, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitSessionLoadingError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitSessionLoadingError$1", f = "OrionPamOneClickViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {720, 723}, m = "invokeSuspend", n = {"this_$iv", "$this$letOrContentError$iv", "content", "$i$f$letOrContentError", "$i$a$-letOrContentError-OrionPamOneClickViewModel$emitSessionLoadingError$1$1", "this_$iv", "$this$letOrContentError$iv", "content", "commonContent", "loadingError", "$i$f$letOrContentError", "$i$a$-letOrContentError-OrionPamOneClickViewModel$emitSessionLoadingError$1$1"}, s = {"L$0", "L$1", "L$3", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$emitSessionLoadingError$1\n+ 2 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel\n*L\n1#1,967:1\n410#2,7:968\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$emitSessionLoadingError$1\n*L\n718#1:968,7\n*E\n"})
    static final class C01011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C01011(Continuation<? super C01011> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(OrionPamOneClickViewModel orionPamOneClickViewModel) {
            orionPamOneClickViewModel.retryPaymentSession();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickViewModel.this.new C01011(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009d A[Catch: Exception -> 0x00a2, TryCatch #2 {Exception -> 0x00a2, blocks: (B:24:0x0093, B:26:0x009d, B:30:0x00a7, B:33:0x0105, B:20:0x0068), top: B:52:0x0068 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00a7 A[Catch: Exception -> 0x00a2, TryCatch #2 {Exception -> 0x00a2, blocks: (B:24:0x0093, B:26:0x009d, B:30:0x00a7, B:33:0x0105, B:20:0x0068), top: B:52:0x0068 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0105 A[Catch: Exception -> 0x00a2, TRY_LEAVE, TryCatch #2 {Exception -> 0x00a2, blocks: (B:24:0x0093, B:26:0x009d, B:30:0x00a7, B:33:0x0105, B:20:0x0068), top: B:52:0x0068 }] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0102, code lost:
        
            if (r11.emit(r12, r20) == r1) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            OrionPamOneClickViewModel orionPamOneClickViewModel;
            final OrionPamOneClickViewModel orionPamOneClickViewModel2;
            OrionPamOneClickViewModel orionPamOneClickViewModel3;
            int i;
            Object objG;
            OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent;
            OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent2;
            int i2;
            String loadingScreenErrorTitle;
            CommonContent common;
            CommonContent.CommonErrorBanners errorBanners;
            OrionCommonScreenContent orionCommonScreenContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                orionPamOneClickViewModel = OrionPamOneClickViewModel.this;
                OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent3 = orionPamOneClickViewModel.screenContent;
                orionPamOneClickViewModel2 = OrionPamOneClickViewModel.this;
                if (orionPamOneClickPaymentScreenContent3 != null) {
                    try {
                        l0 l0VarB = g1.b();
                        OrionPamOneClickViewModel$emitSessionLoadingError$1$1$commonContent$1 orionPamOneClickViewModel$emitSessionLoadingError$1$1$commonContent$1 = new OrionPamOneClickViewModel$emitSessionLoadingError$1$1$commonContent$1(orionPamOneClickViewModel2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(orionPamOneClickViewModel);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orionPamOneClickPaymentScreenContent3);
                        this.L$2 = orionPamOneClickViewModel2;
                        this.L$3 = orionPamOneClickPaymentScreenContent3;
                        i = 0;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        objG = kotlinx.coroutines.i.g(l0VarB, orionPamOneClickViewModel$emitSessionLoadingError$1$1$commonContent$1, this);
                        if (objG != coroutine_suspended) {
                            orionPamOneClickPaymentScreenContent = orionPamOneClickPaymentScreenContent3;
                            orionPamOneClickPaymentScreenContent2 = orionPamOneClickPaymentScreenContent;
                            i2 = 0;
                            orionCommonScreenContent = (OrionCommonScreenContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                            if ((orionCommonScreenContent != null ? orionCommonScreenContent.getLoadingFailedError() : null) != null) {
                                OrionCommonScreenContent.OrionLoadingFailedError loadingFailedError = orionCommonScreenContent.getLoadingFailedError();
                                d0 d0Var = orionPamOneClickViewModel2._screenState;
                                ScreenState.SessionLoadingFailure sessionLoadingFailure = new ScreenState.SessionLoadingFailure(new BannerState.RetryBanner(new OrionRetryBannerModel(loadingFailedError.getTitle(), loadingFailedError.getDescription(), loadingFailedError.getRetryLinkText(), true, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.w
                                    public final Object invoke() {
                                        return OrionPamOneClickViewModel.C01011.invokeSuspend$lambda$0$0(orionPamOneClickViewModel2);
                                    }
                                })), orionPamOneClickPaymentScreenContent.getPageTitle());
                                this.L$0 = SpillingKt.nullOutSpilledVariable(orionPamOneClickViewModel);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(orionPamOneClickPaymentScreenContent2);
                                this.L$2 = orionPamOneClickViewModel2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(orionPamOneClickPaymentScreenContent);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(loadingFailedError);
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.label = 2;
                            } else {
                                orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception("commonContent.loadingFailedError is null"));
                                orionPamOneClickViewModel2.emitGeneralError();
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e) {
                        e = e;
                        orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                        e.toString();
                        orionPamOneClickViewModel3.crashHelper.recordHandledException(e);
                        orionPamOneClickViewModel3.emitGeneralError();
                    }
                } else {
                    OrionCMSDocument orionCMSDocument = (OrionCMSDocument) orionPamOneClickViewModel.cmsDynamicData.getDocument();
                    if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                        loadingScreenErrorTitle = "Something went wrong.";
                    }
                    orionPamOneClickViewModel.emitInViewModelScope(orionPamOneClickViewModel._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
                }
                return Unit.INSTANCE;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                orionPamOneClickViewModel3 = (OrionPamOneClickViewModel) this.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    e.toString();
                    orionPamOneClickViewModel3.crashHelper.recordHandledException(e);
                    orionPamOneClickViewModel3.emitGeneralError();
                }
                return Unit.INSTANCE;
            }
            int i4 = this.I$1;
            int i5 = this.I$0;
            OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent4 = (OrionPamOneClickPaymentScreenContent) this.L$3;
            OrionPamOneClickViewModel orionPamOneClickViewModel4 = (OrionPamOneClickViewModel) this.L$2;
            orionPamOneClickPaymentScreenContent2 = (OrionPamOneClickPaymentScreenContent) this.L$1;
            orionPamOneClickViewModel = (OrionPamOneClickViewModel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i = i4;
                orionPamOneClickViewModel2 = orionPamOneClickViewModel4;
                orionPamOneClickPaymentScreenContent = orionPamOneClickPaymentScreenContent4;
                i2 = i5;
                objG = obj;
                orionCommonScreenContent = (OrionCommonScreenContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                if ((orionCommonScreenContent != null ? orionCommonScreenContent.getLoadingFailedError() : null) != null) {
                    OrionCommonScreenContent.OrionLoadingFailedError loadingFailedError2 = orionCommonScreenContent.getLoadingFailedError();
                    d0 d0Var2 = orionPamOneClickViewModel2._screenState;
                    ScreenState.SessionLoadingFailure sessionLoadingFailure2 = new ScreenState.SessionLoadingFailure(new BannerState.RetryBanner(new OrionRetryBannerModel(loadingFailedError2.getTitle(), loadingFailedError2.getDescription(), loadingFailedError2.getRetryLinkText(), true, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.w
                        public final Object invoke() {
                            return OrionPamOneClickViewModel.C01011.invokeSuspend$lambda$0$0(orionPamOneClickViewModel2);
                        }
                    })), orionPamOneClickPaymentScreenContent.getPageTitle());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(orionPamOneClickViewModel);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orionPamOneClickPaymentScreenContent2);
                    this.L$2 = orionPamOneClickViewModel2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(orionPamOneClickPaymentScreenContent);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(loadingFailedError2);
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.label = 2;
                } else {
                    orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception("commonContent.loadingFailedError is null"));
                    orionPamOneClickViewModel2.emitGeneralError();
                }
            } catch (Exception e3) {
                e = e3;
                orionPamOneClickViewModel3 = orionPamOneClickViewModel4;
                e.toString();
                orionPamOneClickViewModel3.crashHelper.recordHandledException(e);
                orionPamOneClickViewModel3.emitGeneralError();
            }
            return Unit.INSTANCE;
            e.toString();
            orionPamOneClickViewModel3.crashHelper.recordHandledException(e);
            orionPamOneClickViewModel3.emitGeneralError();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$fulfillOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel", f = "OrionPamOneClickViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {895, 923}, m = "fulfillOrder", n = {"confirmationCode", "authorizationCode", "confirmationCode", "authorizationCode", "$this$onSuccess$iv", "it", "output", "$i$f$onSuccess", "$i$a$-onSuccess-OrionPamOneClickViewModel$fulfillOrder$2"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    static final class C01021 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01021(Continuation<? super C01021> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamOneClickViewModel.this.fulfillOrder(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$loginSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$loginSuccess$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {539, 539}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$loginSuccess$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,967:1\n105#2,6:968\n62#2,2:974\n71#2,2:976\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$loginSuccess$1\n*L\n539#1:968,6\n541#1:974,2\n544#1:976,2\n*E\n"})
    static final class C01031 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01031(Continuation<? super C01031> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickViewModel.this.new C01031(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:19:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:0x005b  */
        /* JADX WARN: Code duplicated, block: B:22:0x005f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        /* JADX WARN: Code duplicated, block: B:27:0x0074  */
        /* JADX WARN: Code duplicated, block: B:30:0x0094  */
        /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:38:0x00db  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            Result.Failure failure;
            Result.Failure success;
            OrionPamOneClickViewModel orionPamOneClickViewModel;
            OrionPamOneClickViewModel orionPamOneClickViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase = OrionPamOneClickViewModel.this.getGuestAuthToken;
                this.label = 1;
                obj = orionPaymentGetGuestAuthTokenUseCase.invoke(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            failure = (Result) obj;
            if (result instanceof Result.Failure) {
                success = new Result.Failure(((Result.Failure) result).getException());
            } else {
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                if (failure instanceof Result.Failure) {
                    success = new Result.Failure(failure.getException());
                } else {
                    if (failure instanceof Result.Success) {
                        throw new NoWhenBranchMatchedException();
                    }
                    success = new Result.Success(new Pair((String) ((Result.Success) result).getData(), (String) ((Result.Success) failure).getData()));
                }
            }
            orionPamOneClickViewModel = OrionPamOneClickViewModel.this;
            if (success instanceof Result.Success) {
                Pair pair = (Pair) ((Result.Success) success).getData();
                Objects.toString(pair);
                orionPamOneClickViewModel._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.UpdateAuthToken((String) pair.getFirst())));
            }
            orionPamOneClickViewModel2 = OrionPamOneClickViewModel.this;
            if (success instanceof Result.Failure) {
                Exception exception = success.getException();
                Objects.toString(exception);
                orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception(exception));
            }
            return Unit.INSTANCE;
            Result result2 = (Result) obj;
            OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase = OrionPamOneClickViewModel.this.getJwtToken;
            this.L$0 = result2;
            this.label = 2;
            Object objInvoke = orionRefreshJwtTokenUseCase.invoke(this);
            if (objInvoke != coroutine_suspended) {
                result = result2;
                obj = objInvoke;
                failure = (Result) obj;
                if (result instanceof Result.Failure) {
                    success = new Result.Failure(((Result.Failure) result).getException());
                } else {
                    if (result instanceof Result.Success) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (failure instanceof Result.Failure) {
                        success = new Result.Failure(failure.getException());
                    } else {
                        if (failure instanceof Result.Success) {
                            throw new NoWhenBranchMatchedException();
                        }
                        success = new Result.Success(new Pair((String) ((Result.Success) result).getData(), (String) ((Result.Success) failure).getData()));
                    }
                }
                orionPamOneClickViewModel = OrionPamOneClickViewModel.this;
                if (success instanceof Result.Success) {
                    Pair pair2 = (Pair) ((Result.Success) success).getData();
                    Objects.toString(pair2);
                    orionPamOneClickViewModel._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.UpdateAuthToken((String) pair2.getFirst())));
                }
                orionPamOneClickViewModel2 = OrionPamOneClickViewModel.this;
                if (success instanceof Result.Failure) {
                    Exception exception2 = success.getException();
                    Objects.toString(exception2);
                    orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception(exception2));
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$onPaymentBtnEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$onPaymentBtnEvent$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01041 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent $paymentEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01041(OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent paymentBtnEvent, Continuation<? super C01041> continuation) {
            super(2, continuation);
            this.$paymentEvent = paymentBtnEvent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickViewModel.this.new C01041(this.$paymentEvent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionPamOneClickViewModel.this.processFailureType(((OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure) this.$paymentEvent).getFailureType());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$onPaymentBtnEvent$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$onPaymentBtnEvent$3", f = "OrionPamOneClickViewModel.kt", i = {0, 1}, l = {466, 468}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = OrionPamOneClickViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r7.emit(r2, r6) == r1) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = p0Var;
                this.label = 1;
                if (z0.b(2000L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (q0.i(p0Var)) {
                d0 d0Var = OrionPamOneClickViewModel.this._screenState;
                ScreenState.AddPaymentScreen addPaymentScreen = ScreenState.AddPaymentScreen.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$paymentSuccessful$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$paymentSuccessful$1", f = "OrionPamOneClickViewModel.kt", i = {0, 0, 0}, l = {808}, m = "invokeSuspend", n = {"approvedCards", "confirmationCode", "issuerAuthCode"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$paymentSuccessful$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,967:1\n1563#2:968\n1634#2,3:969\n1563#2:972\n1634#2,3:973\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$paymentSuccessful$1\n*L\n791#1:968\n791#1:969,3\n799#1:972\n799#1:973,3\n*E\n"})
    static final class C01051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProcessedCards $cards;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OrionPamOneClickViewModel this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$paymentSuccessful$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$paymentSuccessful$1$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {809}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<String> $confirmationCode;
            final /* synthetic */ List<String> $issuerAuthCode;
            int label;
            final /* synthetic */ OrionPamOneClickViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00171(OrionPamOneClickViewModel orionPamOneClickViewModel, List<String> list, List<String> list2, Continuation<? super C00171> continuation) {
                super(2, continuation);
                this.this$0 = orionPamOneClickViewModel;
                this.$confirmationCode = list;
                this.$issuerAuthCode = list2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00171(this.this$0, this.$confirmationCode, this.$issuerAuthCode, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OrionPamOneClickViewModel orionPamOneClickViewModel = this.this$0;
                    List<String> list = this.$confirmationCode;
                    List<String> list2 = this.$issuerAuthCode;
                    this.label = 1;
                    if (orionPamOneClickViewModel.fulfillOrder(list, list2, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01051(ProcessedCards processedCards, OrionPamOneClickViewModel orionPamOneClickViewModel, Continuation<? super C01051> continuation) {
            super(2, continuation);
            this.$cards = processedCards;
            this.this$0 = orionPamOneClickViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01051(this.$cards, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Map confirmation;
            Map confirmation2;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set setEntrySet = this.$cards.getApproved().entrySet();
                if (setEntrySet.isEmpty()) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                Set set = setEntrySet;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                Iterator it = set.iterator();
                while (true) {
                    String str3 = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseCardDetails baseCardDetails = (BaseCardDetails) ((Map.Entry) it.next()).getValue();
                    if (baseCardDetails != null && (confirmation2 = baseCardDetails.getConfirmation()) != null && (str2 = (String) confirmation2.get("confirmationCode")) != null) {
                        str3 = str2;
                    }
                    arrayList.add(str3);
                }
                List list = CollectionsKt.toList(arrayList);
                if (list.isEmpty()) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    BaseCardDetails baseCardDetails2 = (BaseCardDetails) ((Map.Entry) it2.next()).getValue();
                    if (baseCardDetails2 == null || (confirmation = baseCardDetails2.getConfirmation()) == null || (str = (String) confirmation.get("issuerAuthCode")) == null) {
                        str = "";
                    }
                    arrayList2.add(str);
                }
                List list2 = CollectionsKt.toList(arrayList2);
                if (list2.isEmpty()) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                l0 l0VarB = g1.b();
                C00171 c00171 = new C00171(this.this$0, list, list2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(setEntrySet);
                this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, c00171, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$processFailureType$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, OrionPamOneClickViewModel.class, "loginSuccess", "loginSuccess()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m140invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m140invoke() {
            ((OrionPamOneClickViewModel) ((CallableReference) this).receiver).loginSuccess();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$processFailureType$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01063 extends FunctionReferenceImpl implements Function0<Unit> {
        C01063(Object obj) {
            super(0, obj, OrionPamOneClickViewModel.class, "generateGeneralPaymentError", "generateGeneralPaymentError()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m141invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m141invoke() {
            ((OrionPamOneClickViewModel) ((CallableReference) this).receiver).generateGeneralPaymentError();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$resetScreenState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$resetScreenState$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {953}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01071(Continuation<? super C01071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickViewModel.this.new C01071(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = OrionPamOneClickViewModel.this._screenState;
                ScreenState.InitialState initialState = ScreenState.InitialState.INSTANCE;
                this.label = 1;
                if (d0Var.emit(initialState, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$startTimerWithRemainingSeconds$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$startTimerWithRemainingSeconds$1", f = "OrionPamOneClickViewModel.kt", i = {}, l = {944}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $offerRemainingSeconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01081(int i, Continuation<? super C01081> continuation) {
            super(2, continuation);
            this.$offerRemainingSeconds = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamOneClickViewModel.this.new C01081(this.$offerRemainingSeconds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPamOneClickTimer orionPamOneClickTimer = OrionPamOneClickViewModel.this.timerHelper;
                LocalDateTime localDateTimePlusSeconds = TimeExtensionsKt.toLocalDateTime(OrionPamOneClickViewModel.this.time).plusSeconds(this.$offerRemainingSeconds);
                Intrinsics.checkNotNullExpressionValue(localDateTimePlusSeconds, "plusSeconds(...)");
                int i2 = this.$offerRemainingSeconds;
                this.label = 1;
                if (orionPamOneClickTimer.createTimer(localDateTimePlusSeconds, i2, this) == coroutine_suspended) {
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

    @Inject
    public OrionPamOneClickViewModel(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull OrionPamOneClickScreenStateFactoryProvider orionPamOneClickScreenStateFactoryProvider, @NotNull OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, @NotNull OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase, @NotNull OrionPamPaymentsLoginNavigator orionPamPaymentsLoginNavigator, @NotNull OrionGetGuestEmailUseCase orionGetGuestEmailUseCase, @NotNull OrionGetGuestPhoneNumberUseCase orionGetGuestPhoneNumberUseCase, @NotNull OrionPamPaymentIsOntarioAddressUseCase orionPamPaymentIsOntarioAddressUseCase, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionPamOneClickTimer orionPamOneClickTimer, @Nullable OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, @NotNull x xVar, @NotNull OrionPamPaymentConfirmationNavigator orionPamPaymentConfirmationNavigator, @NotNull OrionTermsAndConditionsNavigator orionTermsAndConditionsNavigator, @NotNull UltimateAndPamPurchaseOrdersCheckoutUseCase ultimateAndPamPurchaseOrdersCheckoutUseCase, @NotNull PamFlowTypeRepository pamFlowTypeRepository, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull OrionGeniePlusV2GetContentUseCase orionGeniePlusV2GetContentUseCase, @NotNull OrionPamNewRelicReporter orionPamNewRelicReporter, @NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionPamOneClickScreenStateFactoryProvider, "screenStateFactoryProvider");
        Intrinsics.checkNotNullParameter(orionPaymentGetGuestAuthTokenUseCase, "getGuestAuthToken");
        Intrinsics.checkNotNullParameter(orionRefreshJwtTokenUseCase, "getJwtToken");
        Intrinsics.checkNotNullParameter(orionPamPaymentsLoginNavigator, "loginNavigator");
        Intrinsics.checkNotNullParameter(orionGetGuestEmailUseCase, "getGuestEmail");
        Intrinsics.checkNotNullParameter(orionGetGuestPhoneNumberUseCase, "getGuestPhone");
        Intrinsics.checkNotNullParameter(orionPamPaymentIsOntarioAddressUseCase, "isOntarioAddress");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "assetRenderer");
        Intrinsics.checkNotNullParameter(orionPamOneClickTimer, "timerHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(orionPamPaymentCheckoutAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPamPaymentConfirmationNavigator, "confirmationNavigator");
        Intrinsics.checkNotNullParameter(orionTermsAndConditionsNavigator, "termsAndConditionsNavigator");
        Intrinsics.checkNotNullParameter(ultimateAndPamPurchaseOrdersCheckoutUseCase, "purchaseOrdersCheckoutUseCase");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2GetContentUseCase, "commonScreenContent");
        Intrinsics.checkNotNullParameter(orionPamNewRelicReporter, "orionPamNewRelicReporter");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.crashHelper = oVar;
        this.screenStateFactoryProvider = orionPamOneClickScreenStateFactoryProvider;
        this.getGuestAuthToken = orionPaymentGetGuestAuthTokenUseCase;
        this.getJwtToken = orionRefreshJwtTokenUseCase;
        this.loginNavigator = orionPamPaymentsLoginNavigator;
        this.getGuestEmail = orionGetGuestEmailUseCase;
        this.getGuestPhone = orionGetGuestPhoneNumberUseCase;
        this.isOntarioAddress = orionPamPaymentIsOntarioAddressUseCase;
        this.assetRenderer = mAAssetTypeRendererFactory;
        this.timerHelper = orionPamOneClickTimer;
        this.screenContent = orionPamOneClickPaymentScreenContent;
        this.cmsDynamicData = magicAccessDynamicData;
        this.analyticsHelper = orionPamPaymentCheckoutAnalyticsHelper;
        this.time = xVar;
        this.confirmationNavigator = orionPamPaymentConfirmationNavigator;
        this.termsAndConditionsNavigator = orionTermsAndConditionsNavigator;
        this.purchaseOrdersCheckoutUseCase = ultimateAndPamPurchaseOrdersCheckoutUseCase;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.commonScreenContent = orionGeniePlusV2GetContentUseCase;
        this.orionPamNewRelicReporter = orionPamNewRelicReporter;
        this.authenticationManager = fVar;
        d0<ScreenState> d0VarA = s0.a(ScreenState.InitialState.INSTANCE);
        this._screenState = d0VarA;
        this.screenState = d0VarA;
        this.searchTime = TimeExtensionsKt.toLocalDateTime(xVar);
        r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var = new r0<>();
        this._paymentProcessEvents = r0Var;
        this.paymentProcessEvents = r0Var;
        r0<VMTimerState> r0Var2 = new r0<>();
        this._vmTimerState = r0Var2;
        this.vmTimerState = r0Var2;
        this.cards = CollectionsKt.emptyList();
    }

    private final void cardsReadyToProcess(List<BasicCardDetails> cards) {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        Objects.toString(cards);
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent == null) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return;
        }
        PlanningOrderDomainModel planningOrderDomainModel = this.orderInformation;
        if (planningOrderDomainModel == null) {
            emitGeneralError();
            return;
        }
        if (planningOrderDomainModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
            planningOrderDomainModel = null;
        }
        List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = getAnalyticsPassThrough(planningOrderDomainModel);
        boolean zIsModifyFlow = this.pamFlowTypeRepository.getFlowType().isModifyFlow();
        OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
        List<OrionOneClickAnalyticsPassThrough> list = analyticsPassThrough;
        String strJoinToString$default = CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.s
            public final Object invoke(Object obj) {
                return OrionPamOneClickViewModel.cardsReadyToProcess$lambda$0$0(this.a, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionOneClickAnalyticsPassThrough) it.next()).getEventsInformation().toString());
        }
        orionPamPaymentCheckoutAnalyticsHelper.trackState(strJoinToString$default, CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), cards.size(), !cards.isEmpty(), zIsModifyFlow);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionPamOneClickViewModel$cardsReadyToProcess$1$3(cards, this, orionPamOneClickPaymentScreenContent, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cardsReadyToProcess$lambda$0$0(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        Intrinsics.checkNotNullParameter(orionOneClickAnalyticsPassThrough, "passThrough");
        PlanningOrderDomainModel planningOrderDomainModel = orionPamOneClickViewModel.orderInformation;
        if (planningOrderDomainModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
            planningOrderDomainModel = null;
        }
        return orionOneClickAnalyticsPassThrough.getScreenLoadProductString(String.valueOf(planningOrderDomainModel.getTotal()), orionPamOneClickViewModel.time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitGeneralError() {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent != null) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionPamOneClickViewModel$emitGeneralError$1$1(this, orionPamOneClickPaymentScreenContent, null), 3, (Object) null);
            return;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void emitInViewModelScope(d0<T> d0Var, T t) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(d0Var, t, null), 3, (Object) null);
    }

    private final void emitSessionLoadingError() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01011(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object fulfillOrder(List<String> list, List<String> list2, Continuation<? super Unit> continuation) {
        C01021 c01021;
        List<String> list3;
        List<String> list4;
        Result result;
        List<PlanningOrderItemDomainModel> listEmptyList;
        List<PaymentCardInformation> list5;
        GuestContactInformation guestContactInformation;
        Result result2;
        if (continuation instanceof C01021) {
            c01021 = (C01021) continuation;
            int i = c01021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01021.label = i - Integer.MIN_VALUE;
            } else {
                c01021 = new C01021(continuation);
            }
        } else {
            c01021 = new C01021(continuation);
        }
        C01021 c01022 = c01021;
        Object objFulfill = c01022.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01022.label;
        if (i2 != 0) {
            if (i2 == 1) {
                List<String> list6 = (List) c01022.L$1;
                List<String> list7 = (List) c01022.L$0;
                ResultKt.throwOnFailure(objFulfill);
                list3 = list6;
                list4 = list7;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result2 = (Result) c01022.L$2;
                ResultKt.throwOnFailure(objFulfill);
            }
            result = result2;
            if (result instanceof Result.Failure) {
                ((Result.Failure) result).getException();
                generateGeneralPaymentError();
                showBookingFailurePopup();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objFulfill);
        UltimateAndPamPurchaseOrdersCheckoutUseCase ultimateAndPamPurchaseOrdersCheckoutUseCase = this.purchaseOrdersCheckoutUseCase;
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        String orderId = paymentSheetConfiguration.getOrderId();
        ScreenState.LoadingPaymentInformation.PaymentSessionData paymentSessionData = this.paymentSessionData;
        if (paymentSessionData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentSessionData");
            paymentSessionData = null;
        }
        String clientId = paymentSessionData.getClientId();
        ScreenState.LoadingPaymentInformation.PaymentSessionData paymentSessionData2 = this.paymentSessionData;
        if (paymentSessionData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentSessionData");
            paymentSessionData2 = null;
        }
        String sessionToken = paymentSessionData2.getSessionToken();
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
        if (paymentSheetConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration2 = null;
        }
        String orderId2 = paymentSheetConfiguration2.getOrderId();
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = BuildConfig.VERSION_NAME;
        }
        OrionPamNewRelicReporter.ReportData reportData = new OrionPamNewRelicReporter.ReportData(orderId2, userSwid);
        p0 p0VarA = s1.a(this);
        c01022.L$0 = list;
        c01022.L$1 = list2;
        c01022.label = 1;
        objFulfill = ultimateAndPamPurchaseOrdersCheckoutUseCase.fulfill(orderId, clientId, sessionToken, reportData, p0VarA, c01022);
        if (objFulfill != coroutine_suspended) {
            list3 = list2;
            list4 = list;
        }
        return coroutine_suspended;
        result = (Result) objFulfill;
        if (result instanceof Result.Success) {
            PlanningOrderFulfillmentResponseDomainModel planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) ((Result.Success) result).getData();
            this._paymentProcessEvents.postValue(new MAConsumeOnceEvent(OneClickPaymentEvent.PaymentProcessedSuccessfully.INSTANCE));
            PlanningOrderDomainModel planningOrderDomainModel = this.orderInformation;
            if (planningOrderDomainModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel = null;
            }
            String id = planningOrderDomainModel.getId();
            PlanningOrderDomainModel order = planningOrderFulfillmentResponseDomainModel.getOrder();
            if (order == null || (listEmptyList = order.getItems()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<PlanningOrderItemDomainModel> list8 = listEmptyList;
            PlanningOrderDomainModel planningOrderDomainModel2 = this.orderInformation;
            if (planningOrderDomainModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel2 = null;
            }
            float subtotal = planningOrderDomainModel2.getSubtotal();
            PlanningOrderDomainModel planningOrderDomainModel3 = this.orderInformation;
            if (planningOrderDomainModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel3 = null;
            }
            float tax = planningOrderDomainModel3.getTax();
            PlanningOrderDomainModel planningOrderDomainModel4 = this.orderInformation;
            if (planningOrderDomainModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel4 = null;
            }
            PlanningOrderDomainModel planningOrderDomainModel5 = new PlanningOrderDomainModel(id, list8, subtotal, tax, planningOrderDomainModel4.getTotal());
            Booking.PamBooking pamBooking = Booking.PamBooking.INSTANCE;
            List<PaymentCardInformation> list9 = this.cardInformation;
            if (list9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardInformation");
                list5 = null;
            } else {
                list5 = list9;
            }
            GuestContactInformation guestContactInformation2 = this.guestInformation;
            if (guestContactInformation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestInformation");
                guestContactInformation = null;
            } else {
                guestContactInformation = guestContactInformation2;
            }
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = this.paymentConfiguration;
            if (paymentSheetConfiguration3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration3 = null;
            }
            Map<String, String> flutterAnalyticsData = paymentSheetConfiguration3.getFlutterAnalyticsData();
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration4 = this.paymentConfiguration;
            if (paymentSheetConfiguration4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration4 = null;
            }
            Map<String, Object> flutterAnalyticsValues = paymentSheetConfiguration4.getFlutterAnalyticsValues();
            List<PaymentResponseDomainModel> paymentsUsed = planningOrderFulfillmentResponseDomainModel.getPaymentsUsed();
            PaymentSheetOutput paymentSheetOutput = new PaymentSheetOutput(list4, list3, planningOrderDomainModel5, pamBooking, list5, guestContactInformation, !(paymentsUsed == null || paymentsUsed.isEmpty()), flutterAnalyticsData, flutterAnalyticsValues);
            p2 p2VarC = g1.c();
            OrionPamOneClickViewModel$fulfillOrder$2$1 orionPamOneClickViewModel$fulfillOrder$2$1 = new OrionPamOneClickViewModel$fulfillOrder$2$1(this, paymentSheetOutput, null);
            c01022.L$0 = SpillingKt.nullOutSpilledVariable(list4);
            c01022.L$1 = SpillingKt.nullOutSpilledVariable(list3);
            c01022.L$2 = result;
            c01022.L$3 = SpillingKt.nullOutSpilledVariable(planningOrderFulfillmentResponseDomainModel);
            c01022.L$4 = SpillingKt.nullOutSpilledVariable(paymentSheetOutput);
            c01022.I$0 = 0;
            c01022.I$1 = 0;
            c01022.label = 2;
            if (kotlinx.coroutines.i.g(p2VarC, orionPamOneClickViewModel$fulfillOrder$2$1, c01022) != coroutine_suspended) {
                result2 = result;
                result = result2;
            }
            return coroutine_suspended;
        }
        if (result instanceof Result.Failure) {
            ((Result.Failure) result).getException();
            generateGeneralPaymentError();
            showBookingFailurePopup();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateGeneralPaymentError() {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent == null) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return;
        }
        TextWithAccessibility textWithAccessibility = orionPamOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getTextWithAccessibility();
        try {
            r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var = this._paymentProcessEvents;
            Location location = this.location;
            if (location == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                location = null;
            }
            r0Var.postValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.PaymentError(location, orionPamOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getIcon(), textWithAccessibility, null, 8, null)));
        } catch (Exception e) {
            e.toString();
            this.crashHelper.recordHandledException(e);
            emitGeneralError();
        }
    }

    private final List<OrionOneClickAnalyticsPassThrough> getAnalyticsPassThrough(PlanningOrderDomainModel orderInformation) {
        try {
            Objects.toString(orderInformation);
            List<PlanningOrderItemDomainModel> items = orderInformation.getItems();
            if (items == null) {
                items = CollectionsKt.emptyList();
            }
            items.size();
            if (items.isEmpty()) {
                orderInformation.toString();
            }
            List<PlanningOrderItemDomainModel> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PlanningOrderItemDomainModel planningOrderItemDomainModel : list) {
                Objects.toString(planningOrderItemDomainModel);
                arrayList.add(new OrionOneClickAnalyticsPassThrough(false, planningOrderItemDomainModel.getPlanningProduct().getProductId(), OrionPamPaymentAnalyticsConstants.INSTANCE.mapToCategory(planningOrderItemDomainModel.getPlanningProduct().getProductType()), planningOrderItemDomainModel.getGuestIds().size(), String.valueOf(planningOrderItemDomainModel.getPlanningProduct().getPricePer()), (String) null, LocalTime.now(), new OrionPaymentFacilityInfo(planningOrderItemDomainModel.getPlanningProduct().getFacilityId(), planningOrderItemDomainModel.getPlanningProduct().getProductType().name(), OrionPaymentFacilityInfo.PreferenceStatus.UNKNOWN), planningOrderItemDomainModel.getDate(), 32, (DefaultConstructorMarker) null));
            }
            return arrayList;
        } catch (Exception e) {
            e.getMessage();
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0$0(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, OrionPamOneClickTimer.TimerState timerState) {
        if (timerState instanceof OrionPamOneClickTimer.TimerState.Warning) {
            orionPamOneClickViewModel._vmTimerState.setValue(new VMTimerState.Warning(new OrionPamOneClickTimerDialogFactory(orionPamOneClickPaymentScreenContent, OrionPamOneClickTimerDialogFactory.TimerDialogType.Warning.INSTANCE).new Builder().addButtonAction(new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.q
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }), ((OrionPamOneClickTimer.TimerState.Warning) timerState).getSeconds()));
        } else if (Intrinsics.areEqual(timerState, OrionPamOneClickTimer.TimerState.Expired.INSTANCE)) {
            OrionPamNewRelicReporter orionPamNewRelicReporter = orionPamOneClickViewModel.orionPamNewRelicReporter;
            OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.TIMEOUT;
            String orderId = paymentSheetConfiguration.getOrderId();
            String userSwid = orionPamOneClickViewModel.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = BuildConfig.VERSION_NAME;
            }
            orionPamNewRelicReporter.reportEvent(attributeType, "Time out", new OrionPamNewRelicReporter.ReportData(orderId, userSwid), s1.a(orionPamOneClickViewModel));
            orionPamOneClickViewModel._vmTimerState.setValue(new VMTimerState.Expired(new OrionPamOneClickTimerDialogFactory(orionPamOneClickPaymentScreenContent, OrionPamOneClickTimerDialogFactory.TimerDialogType.Expired.INSTANCE).new Builder()));
        }
        return Unit.INSTANCE;
    }

    private final <T> T letOrContentError(OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Function1<? super OrionPamOneClickPaymentScreenContent, ? extends T> function1) {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        if (orionPamOneClickPaymentScreenContent != null) {
            return (T) function1.invoke(orionPamOneClickPaymentScreenContent);
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginSuccess() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01031(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPaymentBtnEvent$lambda$0(OrionPamOneClickViewModel orionPamOneClickViewModel) {
        orionPamOneClickViewModel.processPayment();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStartOverClick() {
        trackBookingOrderFailureStartOverAnalytics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTermsAndConditionsClicked() {
        String productContentId;
        PlanningOrderProductDomainModel planningProduct;
        try {
            PlanningOrderDomainModel planningOrderDomainModel = this.orderInformation;
            Location location = null;
            if (planningOrderDomainModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel = null;
            }
            List<PlanningOrderItemDomainModel> items = planningOrderDomainModel.getItems();
            if (items == null) {
                items = CollectionsKt.emptyList();
            }
            PlanningOrderItemDomainModel planningOrderItemDomainModel = (PlanningOrderItemDomainModel) CollectionsKt.firstOrNull(items);
            if (planningOrderItemDomainModel == null || (planningProduct = planningOrderItemDomainModel.getPlanningProduct()) == null || (productContentId = planningProduct.getProductContentId()) == null) {
                productContentId = "";
            }
            OrionTermsAndConditionsNavigator orionTermsAndConditionsNavigator = this.termsAndConditionsNavigator;
            Location location2 = this.location;
            if (location2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
            } else {
                location = location2;
            }
            orionTermsAndConditionsNavigator.navigate(new OrionTermsAndConditionsOutput(location.name()), productContentId);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    private final void paymentSuccessful(ProcessedCards cards) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01051(cards, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void processFailureType(OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType failureType) throws NoWhenBranchMatchedException {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        Objects.toString(failureType);
        int i = WhenMappings.$EnumSwitchMapping$1[failureType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.loginNavigator.requestReAuthentication(new AnonymousClass2(this), new C01063(this));
                return;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                generateGeneralPaymentError();
                return;
            }
        }
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        Location location = null;
        if (orionPamOneClickPaymentScreenContent != null) {
            TextWithAccessibility textWithAccessibility = orionPamOneClickPaymentScreenContent.getErrors().getCardPaymentError().getTextWithAccessibility();
            r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var = this._paymentProcessEvents;
            Location location2 = this.location;
            if (location2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
            } else {
                location = location2;
            }
            r0Var.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.PaymentError(location, orionPamOneClickPaymentScreenContent.getErrors().getCardPaymentError().getIcon(), textWithAccessibility, OneClickPaymentEvent.PaymentError.ErrorType.DECLINED)));
            return;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
    }

    private final void processPayment() {
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent != null) {
            MAAssetType.MALottieAsset mALottieAsset = (MAAssetType.MALottieAsset) CollectionsKt.random(orionPamOneClickPaymentScreenContent.getFullScreenLoaders().getAssets(), Random.Default);
            Objects.toString(mALottieAsset);
            this._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.ProcessingPayment(new MALoaderLayout.LoaderType.MALoaderAsset(mALottieAsset, this.assetRenderer, new MASize(new MADimensionSpec.MADimensionInPx(-1), new MADimensionSpec.MADimensionInDp(0.0f)), MALoaderLayout.LoaderGravity.TOP, new MAPadding(new MADimensionSpec.MADimensionInDp(40.0f), (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(20.0f), new MADimensionSpec.MADimensionInDp(20.0f), 2, (DefaultConstructorMarker) null), LOADER_ICON_ASPECT_RATIO), orionPamOneClickPaymentScreenContent.getFullScreenLoaders().getText())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPaymentSession() {
        emitInViewModelScope(this._screenState, ScreenState.RetryPaymentScreen.INSTANCE);
    }

    private final void showBookingFailurePopup() {
        OrionPamOneClickPaymentScreenContent.OrderReviewDialogs orderReviewDialogs;
        OrionPamOneClickPaymentScreenContent.OrderReviewDialog bookingFailure;
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent == null || (orderReviewDialogs = orionPamOneClickPaymentScreenContent.getOrderReviewDialogs()) == null || (bookingFailure = orderReviewDialogs.getBookingFailure()) == null) {
            return;
        }
        trackBookingOrderFailureAnalytics(bookingFailure.getTitle().getText(), bookingFailure.getDescription().getText());
        emitInViewModelScope(this._screenState, new ScreenState.BookingFailure(bookingFailure, new OrionPamOneClickViewModel$showBookingFailurePopup$1$1(this)));
    }

    private final void startTimerWithRemainingSeconds(int offerRemainingSeconds) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01081(offerRemainingSeconds, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPamPaymentAnalyticsConstants.FlowType toFlow(OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[orderType.ordinal()];
        if (i == 1) {
            return OrionPamPaymentAnalyticsConstants.FlowType.PAM;
        }
        if (i == 2) {
            return OrionPamPaymentAnalyticsConstants.FlowType.ULTIMATE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void trackBookingOrderFailureAnalytics(String title, String message) {
        PamTransactionFlowType.Flow flow = this.pamFlowTypeRepository.getFlowType().getFlow();
        if ((flow == null ? -1 : WhenMappings.$EnumSwitchMapping$2[flow.ordinal()]) == 1) {
            this.analyticsHelper.trackActionReviewBookingOrderFailure(StringsKt.replace$default("{scheme}_premierpass_purchase_orderfailure_load", ANALYTICS_SCHEME_KEY_TEMPLATE, this.parkAppConfiguration.isWDW() ? "wdw" : "dlr", false, 4, (Object) null), title, message, OrionPamPaymentAnalyticsConstants.VALUE_PREMIER_PURCHASE_LINK_CATEGORY);
        }
    }

    private final void trackBookingOrderFailureStartOverAnalytics() {
        PamTransactionFlowType.Flow flow = this.pamFlowTypeRepository.getFlowType().getFlow();
        if ((flow == null ? -1 : WhenMappings.$EnumSwitchMapping$2[flow.ordinal()]) == 1) {
            this.analyticsHelper.trackActionReviewBookingOrderFailureStartOver(StringsKt.replace$default("{scheme}_premierpass_purchase_orderfailure_startover", ANALYTICS_SCHEME_KEY_TEMPLATE, this.parkAppConfiguration.isWDW() ? "wdw" : "dlr", false, 4, (Object) null), OrionPamPaymentAnalyticsConstants.VALUE_PREMIER_PURCHASE_LINK_CATEGORY);
        }
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<OneClickPaymentEvent>> getPaymentProcessEvents() {
        return this.paymentProcessEvents;
    }

    @NotNull
    public final zm0.i<ScreenState> getScreenState() {
        return this.screenState;
    }

    @NotNull
    public final m0<VMTimerState> getVmTimerState() {
        return this.vmTimerState;
    }

    public final void init(@NotNull final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentConfig) {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        Intrinsics.checkNotNullParameter(paymentConfig, "paymentConfig");
        Objects.toString(paymentConfig);
        this.paymentConfiguration = paymentConfig;
        final OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = this.screenContent;
        if (orionPamOneClickPaymentScreenContent != null) {
            Integer offerRemainingSeconds = paymentConfig.getOfferRemainingSeconds();
            if (offerRemainingSeconds != null) {
                startTimerWithRemainingSeconds(offerRemainingSeconds.intValue());
            }
            this.timerHelper.getTimerLiveData().observeForever(new OrionPamOneClickViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.t
                public final Object invoke(Object obj) {
                    return OrionPamOneClickViewModel.init$lambda$0$0(this.a, orionPamOneClickPaymentScreenContent, paymentConfig, (OrionPamOneClickTimer.TimerState) obj);
                }
            }));
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionPamOneClickViewModel$init$1$3(this, paymentConfig, orionPamOneClickPaymentScreenContent, null), 3, (Object) null);
            return;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        emitInViewModelScope(this._screenState, new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
    }

    public final void onClose() {
        this.analyticsHelper.trackCloseAction();
    }

    public final void onPaymentBtnEvent(@NotNull OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent paymentEvent) {
        Intrinsics.checkNotNullParameter(paymentEvent, "paymentEvent");
        Objects.toString(paymentEvent);
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.InitialState) {
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessed) {
            paymentSuccessful(((OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessed) paymentEvent).getCards());
            return;
        }
        PlanningOrderDomainModel planningOrderDomainModel = null;
        Location location = null;
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01041(paymentEvent, null), 3, (Object) null);
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.GuestReadyToPay) {
            f2 f2Var = this.timerJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            try {
                Location location2 = this.location;
                if (location2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                    location2 = null;
                }
                if (location2 != Location.ONTARIO) {
                    processPayment();
                    return;
                }
                d0<ScreenState> d0Var = this._screenState;
                Location location3 = this.location;
                if (location3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                } else {
                    location = location3;
                }
                emitInViewModelScope(d0Var, new ScreenState.TermsAndConditions(location, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.r
                    public final Object invoke() {
                        return OrionPamOneClickViewModel.onPaymentBtnEvent$lambda$0(this.a);
                    }
                }));
                return;
            } catch (Exception e) {
                this.crashHelper.recordHandledException(e);
                return;
            }
        }
        if (Intrinsics.areEqual(paymentEvent, OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.InvalidCards.INSTANCE)) {
            emitGeneralError();
            return;
        }
        if (Intrinsics.areEqual(paymentEvent, OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.NoCardsOnFile.INSTANCE)) {
            this.noCardsJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.ReadyToProcessCards) {
            f2 f2Var2 = this.noCardsJob;
            if (f2Var2 != null) {
                f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
            }
            OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.ReadyToProcessCards readyToProcessCards = (OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.ReadyToProcessCards) paymentEvent;
            this.cards = readyToProcessCards.getCards();
            cardsReadyToProcess(readyToProcessCards.getCards());
            return;
        }
        if (Intrinsics.areEqual(paymentEvent, OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoaded.INSTANCE)) {
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoadingError) {
            Objects.toString(((OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoadingError) paymentEvent).getThrowable());
            f2 f2Var3 = this.noCardsJob;
            if (f2Var3 != null) {
                f2.a.b(f2Var3, (CancellationException) null, 1, (Object) null);
            }
            emitSessionLoadingError();
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.IsViewCompact) {
            OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.IsViewCompact isViewCompact = (OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.IsViewCompact) paymentEvent;
            isViewCompact.getCompact();
            emitInViewModelScope(this._screenState, new ScreenState.IsViewCompact(isViewCompact.getCompact()));
            return;
        }
        if (paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.UpdatePaymentHeader) {
            OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.UpdatePaymentHeader updatePaymentHeader = (OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.UpdatePaymentHeader) paymentEvent;
            updatePaymentHeader.getHeader();
            emitInViewModelScope(this._screenState, new ScreenState.UpdatePaymentHeader(updatePaymentHeader.getHeader()));
        } else {
            if (!(paymentEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentBtnEvent.SavedBillingAddress)) {
                throw new NoWhenBranchMatchedException();
            }
            PlanningOrderDomainModel planningOrderDomainModel2 = this.orderInformation;
            if (planningOrderDomainModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
                planningOrderDomainModel2 = null;
            }
            List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = getAnalyticsPassThrough(planningOrderDomainModel2);
            OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
            PlanningOrderDomainModel planningOrderDomainModel3 = this.orderInformation;
            if (planningOrderDomainModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
            } else {
                planningOrderDomainModel = planningOrderDomainModel3;
            }
            orionPamPaymentCheckoutAnalyticsHelper.trackSavedBillingAddressState(analyticsPassThrough, planningOrderDomainModel.getId());
        }
    }

    public final void resetScreenState() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01071(null), 3, (Object) null);
    }
}
