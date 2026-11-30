package com.disney.wdpro.ma.orion.payments.ui.one_click;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.OrionSimplifiedPaymentSession;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.OrionGenieBookingInformation;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingInformation;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionPaymentsSession;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.orion.payments.domain.uc.OrionPaymentsUniversalCheckoutPayloadMapper;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentBtnFeedViewModel;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.navigation.Booking;
import com.disney.wdpro.ma.orion.payments.ui.navigation.GuestContactInformation;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsLoginNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentCardInformation;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.OrionOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.orion.payments.ui.one_click.timer.OrionOneClickTimer;
import com.disney.wdpro.ma.orion.payments.ui.one_click.timer.OrionOneClickTimerDialogFactory;
import com.disney.wdpro.ma.orion.payments.ui.one_click.timer.OrionOneClickTimerDialogFactory.Builder;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ¦\u00012\u00020\u0001:\n§\u0001¨\u0001©\u0001ª\u0001¦\u0001Bµ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0010\u0010%\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00107\u001a\u0002062\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108JA\u0010?\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00109*\u0004\u0018\u00010 2!\u0010>\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u00028\u00000:H\u0082\b¢\u0006\u0004\b?\u0010@J\u0017\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020CH\u0002¢\u0006\u0004\bF\u0010GJ\u001d\u0010K\u001a\u00020C2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020CH\u0002¢\u0006\u0004\bM\u0010GJ\u000f\u0010N\u001a\u00020CH\u0002¢\u0006\u0004\bN\u0010GJ\u000f\u0010O\u001a\u00020CH\u0002¢\u0006\u0004\bO\u0010GJ\u0017\u0010R\u001a\u00020C2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020C2\u0006\u0010J\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ \u0010Z\u001a\u00020C2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020WH\u0082@¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020CH\u0082@¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020CH\u0002¢\u0006\u0004\b^\u0010GJ \u0010_\u001a\u00020C2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020WH\u0082@¢\u0006\u0004\b_\u0010[J\u000f\u0010`\u001a\u00020CH\u0002¢\u0006\u0004\b`\u0010GJ\u001f\u0010d\u001a\u00020C2\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020WH\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u00020C2\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020WH\u0002¢\u0006\u0004\bf\u0010eJ\u0015\u0010i\u001a\u00020C2\u0006\u0010h\u001a\u00020g¢\u0006\u0004\bi\u0010jJ\u0015\u0010m\u001a\u00020C2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\r\u0010o\u001a\u00020C¢\u0006\u0004\bo\u0010GJ\r\u0010p\u001a\u00020C¢\u0006\u0004\bp\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010sR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010uR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010vR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010wR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010xR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010yR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010zR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010{R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010|R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010}R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010~R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u007fR\u0017\u0010!\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u0080\u0001R\u001f\u0010%\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0081\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u0082\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u0083\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0084\u0001R\u001f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R$\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R&\u0010\u0098\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0088\u0001R+\u0010\u0099\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00010\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u008b\u0001\u001a\u0006\b\u009a\u0001\u0010\u008d\u0001R\u0019\u0010\u009b\u0001\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010\u0088\u0001R$\u0010¤\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u008b\u0001\u001a\u0006\b¥\u0001\u0010\u008d\u0001¨\u0006«\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OrionOneClickScreenStateFactoryProvider;", "screenStateFactoryProvider", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "getGuestAuthToken", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "getJwtToken", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsLoginNavigator;", "loginNavigator", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "getGuestEmail", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "getGuestPhone", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "geniePlusBookingRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;", "individualBookingRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;", "basketRepository", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressUseCase;", "isOntarioAddress", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRenderer", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigator;", "universalCheckoutNavigator", "Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;", "orionBasketCommerceMapper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimer;", "timerHelper", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "confirmationNavigator", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OrionOneClickScreenStateFactoryProvider;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsLoginNavigator;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressUseCase;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigator;Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimer;Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "toFlow", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "Ljava/time/LocalDateTime;", "expiryDateTime", MAAnalyticsSList.EMPTY, "warningSeconds", "Lkotlinx/coroutines/f2;", "launchTimer", "(Ljava/time/LocalDateTime;I)Lkotlinx/coroutines/f2;", "T", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "content", "block", "letOrContentError", "(Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "failureType", MAAnalyticsSList.EMPTY, "processFailureType", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;)V", "loginSuccess", "()V", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "cardsReadyToProcess", "(Ljava/util/List;)V", "onDifferentPaymentMethod", "onTermsAndConditionsClicked", "emitGeneralError", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "processPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "paymentSuccessful", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", MAAnalyticsSList.EMPTY, "confirmationCode", "authorizationCode", "bookGenie", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showBookingFailurePopup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateGeneralPaymentError", "bookIndividual", "deleteBasket", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$TimerAnalyticsBundle;", "timerAnalyticsBundle", "message", "trackTimerWarningAnalytics", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$TimerAnalyticsBundle;Ljava/lang/String;)V", "trackTimerExpiredAnalytics", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "paymentConfig", "init", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "paymentEvent", "onPaymentBtnEvent", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;)V", "onClose", "expiredTimerDeleteBasket", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OrionOneClickScreenStateFactoryProvider;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsLoginNavigator;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentIsOntarioAddressUseCase;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigator;", "Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimer;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentCheckoutAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "_screenState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "screenState", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentCardInformation;", "cardInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentCardInformation;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;", "guestInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;", "searchTime", "Ljava/time/LocalDateTime;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", "_paymentProcessEvents", "paymentProcessEvents", "getPaymentProcessEvents", "paymentConfiguration", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", OrionPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "timerJob", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;", "_vmTimerState", "vmTimerState", "getVmTimerState", "Companion", "ScreenState", "OneClickPaymentEvent", "VMTimerState", "TimerAnalyticsBundle", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel\n*L\n1#1,808:1\n374#1,6:809\n374#1,6:815\n374#1,6:821\n374#1,6:827\n374#1,6:833\n374#1,6:839\n*S KotlinDebug\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel\n*L\n282#1:809,6\n433#1:815,6\n471#1:821,6\n570#1:827,6\n581#1:833,6\n673#1:839,6\n*E\n"})
public final class OrionOneClickViewModel extends r1 {

    @NotNull
    private static final String LOADER_ICON_ASPECT_RATIO = "w, 1:1";

    @NotNull
    private final r0<MAConsumeOnceEvent<OneClickPaymentEvent>> _paymentProcessEvents;

    @NotNull
    private final r0<ScreenState> _screenState;

    @NotNull
    private final r0<VMTimerState> _vmTimerState;

    @NotNull
    private final OrionPaymentCheckoutAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAAssetTypeRendererFactory assetRenderer;

    @NotNull
    private final OrionBasketRepository basketRepository;
    private PaymentCardInformation cardInformation;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @NotNull
    private final OrionPaymentConfirmationNavigator confirmationNavigator;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final OrionGeniePlusV2BookingRepository geniePlusBookingRepository;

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
    private final OrionIndividualBookingRepository individualBookingRepository;

    @NotNull
    private final OrionPaymentIsOntarioAddressUseCase isOntarioAddress;
    private Location location;

    @NotNull
    private final OrionPaymentsLoginNavigator loginNavigator;

    @NotNull
    private final OrionPaymentsUniversalCheckoutPayloadMapper orionBasketCommerceMapper;
    private OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentConfiguration;

    @NotNull
    private final m0<MAConsumeOnceEvent<OneClickPaymentEvent>> paymentProcessEvents;

    @Nullable
    private final OrionOneClickPaymentScreenContent screenContent;

    @NotNull
    private final m0<ScreenState> screenState;

    @NotNull
    private final OrionOneClickScreenStateFactoryProvider screenStateFactoryProvider;

    @NotNull
    private LocalDateTime searchTime;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @NotNull
    private final OrionOneClickTimer timerHelper;

    @Nullable
    private f2 timerJob;

    @NotNull
    private final OrionPaymentsUniversalCheckoutNavigator universalCheckoutNavigator;

    @NotNull
    private final m0<VMTimerState> vmTimerState;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", MAAnalyticsSList.EMPTY, "<init>", "()V", OrionPaymentAnalyticsConstants.PAYMENT_ERROR_ACTION, "UpdateAuthToken", "ProcessingPayment", "PaymentProcessedSuccessfully", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentProcessedSuccessfully;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$ProcessingPayment;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$UpdateAuthToken;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OneClickPaymentEvent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentProcessedSuccessfully;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", "<init>", "()V", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PaymentProcessedSuccessfully extends OneClickPaymentEvent {

            @NotNull
            public static final PaymentProcessedSuccessfully INSTANCE = new PaymentProcessedSuccessfully();

            private PaymentProcessedSuccessfully() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$ProcessingPayment;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", "loaderType", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "loaderDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLoaderType", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "getLoaderDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProcessingPayment extends OneClickPaymentEvent {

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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$UpdateAuthToken;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", "newToken", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;)V", "getNewToken", "()Ljava/lang/String;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateAuthToken extends OneClickPaymentEvent {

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

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent;", OrionPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "component1", "component2", "component3", "component4", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "ErrorType", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PaymentError extends OneClickPaymentEvent {

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final Location location;

            @NotNull
            private final TextWithAccessibility message;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DECLINED", "OTHER", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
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
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", MAAnalyticsSList.EMPTY, "<init>", "()V", "LoadingPaymentInformation", "LoadedState", "TermsAndConditions", "ContentError", "Error", "BookingFailure", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$BookingFailure;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$ContentError;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$Error;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$TermsAndConditions;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$BookingFailure;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "dialogContent", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$OrderReviewDialog;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$OrderReviewDialog;)V", "getDialogContent", "()Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$OrderReviewDialog;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BookingFailure extends ScreenState {

            @Nullable
            private final OrionOneClickPaymentScreenContent.OrderReviewDialog dialogContent;

            public BookingFailure(@Nullable OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog) {
                super(null);
                this.dialogContent = orderReviewDialog;
            }

            public static /* synthetic */ BookingFailure copy$default(BookingFailure bookingFailure, OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog, int i, Object obj) {
                if ((i & 1) != 0) {
                    orderReviewDialog = bookingFailure.dialogContent;
                }
                return bookingFailure.copy(orderReviewDialog);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionOneClickPaymentScreenContent.OrderReviewDialog getDialogContent() {
                return this.dialogContent;
            }

            @NotNull
            public final BookingFailure copy(@Nullable OrionOneClickPaymentScreenContent.OrderReviewDialog dialogContent) {
                return new BookingFailure(dialogContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BookingFailure) && Intrinsics.areEqual(this.dialogContent, ((BookingFailure) other).dialogContent);
            }

            @Nullable
            public final OrionOneClickPaymentScreenContent.OrderReviewDialog getDialogContent() {
                return this.dialogContent;
            }

            public int hashCode() {
                OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog = this.dialogContent;
                if (orderReviewDialog == null) {
                    return 0;
                }
                return orderReviewDialog.hashCode();
            }

            @NotNull
            public String toString() {
                return "BookingFailure(dialogContent=" + this.dialogContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$ContentError;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentError extends ScreenState {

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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$Error;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends ScreenState {

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.icon = mAAssetType;
                this.message = textWithAccessibility;
            }

            public static /* synthetic */ Error copy$default(Error error, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAAssetType = error.icon;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = error.message;
                }
                return error.copy(mAAssetType, textWithAccessibility);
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
            public final Error copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility message) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(icon, message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.icon, error.icon) && Intrinsics.areEqual(this.message, error.message);
            }

            @NotNull
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(icon=" + this.icon + ", message=" + this.message + ")";
            }
        }

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002$%BI\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#\u0082\u0001\u0002&'¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "closeCtaAccessibility", MAAnalyticsSList.EMPTY, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "cardSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "getCardSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "NotOntarioState", "OntarioState", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState$NotOntarioState;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState$OntarioState;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class LoadedState extends ScreenState {

            @NotNull
            private final CardOnFile cardSection;

            @NotNull
            private final String closeCtaAccessibility;

            @NotNull
            private final ContactInformation contactInformation;

            @NotNull
            private final DifferentPaymentMethodCta differentPaymentMethodCta;

            @NotNull
            private final PriceBreakDownSection priceBreakDownSection;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final TextWithIcon sponsoredCard;

            @NotNull
            private final SupportedCardList supportedCards;

            @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003Jc\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState$NotOntarioState;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;", "closeCtaAccessibility", MAAnalyticsSList.EMPTY, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "cardSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "disclaimer", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "getCardSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class NotOntarioState extends LoadedState {

                @NotNull
                private final CardOnFile cardSection;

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
                private final TextWithAccessibility screenTitle;

                @NotNull
                private final TextWithIcon sponsoredCard;

                @NotNull
                private final SupportedCardList supportedCards;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public NotOntarioState(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull ContactInformation contactInformation, @NotNull CardOnFile cardOnFile, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList, @NotNull Disclaimer disclaimer) {
                    super(str, textWithAccessibility, contactInformation, cardOnFile, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList, null);
                    Intrinsics.checkNotNullParameter(str, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardOnFile, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
                    Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
                    this.closeCtaAccessibility = str;
                    this.screenTitle = textWithAccessibility;
                    this.contactInformation = contactInformation;
                    this.cardSection = cardOnFile;
                    this.priceBreakDownSection = priceBreakDownSection;
                    this.sponsoredCard = textWithIcon;
                    this.differentPaymentMethodCta = differentPaymentMethodCta;
                    this.supportedCards = supportedCardList;
                    this.disclaimer = disclaimer;
                }

                public static /* synthetic */ NotOntarioState copy$default(NotOntarioState notOntarioState, String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, CardOnFile cardOnFile, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, Disclaimer disclaimer, int i, Object obj) {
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
                        cardOnFile = notOntarioState.cardSection;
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
                        disclaimer = notOntarioState.disclaimer;
                    }
                    SupportedCardList supportedCardList2 = supportedCardList;
                    Disclaimer disclaimer2 = disclaimer;
                    TextWithIcon textWithIcon2 = textWithIcon;
                    DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
                    PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
                    ContactInformation contactInformation2 = contactInformation;
                    return notOntarioState.copy(str, textWithAccessibility, contactInformation2, cardOnFile, priceBreakDownSection2, textWithIcon2, differentPaymentMethodCta2, supportedCardList2, disclaimer2);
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
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final CardOnFile getCardSection() {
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
                public final Disclaimer getDisclaimer() {
                    return this.disclaimer;
                }

                @NotNull
                public final NotOntarioState copy(@NotNull String closeCtaAccessibility, @NotNull TextWithAccessibility screenTitle, @NotNull ContactInformation contactInformation, @NotNull CardOnFile cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards, @NotNull Disclaimer disclaimer) {
                    Intrinsics.checkNotNullParameter(closeCtaAccessibility, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardSection, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
                    Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
                    return new NotOntarioState(closeCtaAccessibility, screenTitle, contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards, disclaimer);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof NotOntarioState)) {
                        return false;
                    }
                    NotOntarioState notOntarioState = (NotOntarioState) other;
                    return Intrinsics.areEqual(this.closeCtaAccessibility, notOntarioState.closeCtaAccessibility) && Intrinsics.areEqual(this.screenTitle, notOntarioState.screenTitle) && Intrinsics.areEqual(this.contactInformation, notOntarioState.contactInformation) && Intrinsics.areEqual(this.cardSection, notOntarioState.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, notOntarioState.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, notOntarioState.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, notOntarioState.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, notOntarioState.supportedCards) && Intrinsics.areEqual(this.disclaimer, notOntarioState.disclaimer);
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public CardOnFile getCardSection() {
                    return this.cardSection;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @NotNull
                public final Disclaimer getDisclaimer() {
                    return this.disclaimer;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                public int hashCode() {
                    return (((((((((((((((this.closeCtaAccessibility.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.contactInformation.hashCode()) * 31) + this.cardSection.hashCode()) * 31) + this.priceBreakDownSection.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.differentPaymentMethodCta.hashCode()) * 31) + this.supportedCards.hashCode()) * 31) + this.disclaimer.hashCode();
                }

                @NotNull
                public String toString() {
                    return "NotOntarioState(closeCtaAccessibility=" + this.closeCtaAccessibility + ", screenTitle=" + this.screenTitle + ", contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ", disclaimer=" + this.disclaimer + ")";
                }
            }

            @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\t\u0010+\u001a\u00020\u0011HÆ\u0003JY\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState$OntarioState;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadedState;", "closeCtaAccessibility", MAAnalyticsSList.EMPTY, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contactInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "cardSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;)V", "getCloseCtaAccessibility", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "getCardSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class OntarioState extends LoadedState {

                @NotNull
                private final CardOnFile cardSection;

                @NotNull
                private final String closeCtaAccessibility;

                @NotNull
                private final ContactInformation contactInformation;

                @NotNull
                private final DifferentPaymentMethodCta differentPaymentMethodCta;

                @NotNull
                private final PriceBreakDownSection priceBreakDownSection;

                @NotNull
                private final TextWithAccessibility screenTitle;

                @NotNull
                private final TextWithIcon sponsoredCard;

                @NotNull
                private final SupportedCardList supportedCards;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public OntarioState(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull ContactInformation contactInformation, @NotNull CardOnFile cardOnFile, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList) {
                    super(str, textWithAccessibility, contactInformation, cardOnFile, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList, null);
                    Intrinsics.checkNotNullParameter(str, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardOnFile, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
                    this.closeCtaAccessibility = str;
                    this.screenTitle = textWithAccessibility;
                    this.contactInformation = contactInformation;
                    this.cardSection = cardOnFile;
                    this.priceBreakDownSection = priceBreakDownSection;
                    this.sponsoredCard = textWithIcon;
                    this.differentPaymentMethodCta = differentPaymentMethodCta;
                    this.supportedCards = supportedCardList;
                }

                public static /* synthetic */ OntarioState copy$default(OntarioState ontarioState, String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, CardOnFile cardOnFile, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, int i, Object obj) {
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
                        cardOnFile = ontarioState.cardSection;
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
                    DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
                    SupportedCardList supportedCardList2 = supportedCardList;
                    PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
                    TextWithIcon textWithIcon2 = textWithIcon;
                    return ontarioState.copy(str, textWithAccessibility, contactInformation, cardOnFile, priceBreakDownSection2, textWithIcon2, differentPaymentMethodCta2, supportedCardList2);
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
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final CardOnFile getCardSection() {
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
                public final OntarioState copy(@NotNull String closeCtaAccessibility, @NotNull TextWithAccessibility screenTitle, @NotNull ContactInformation contactInformation, @NotNull CardOnFile cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards) {
                    Intrinsics.checkNotNullParameter(closeCtaAccessibility, "closeCtaAccessibility");
                    Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                    Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
                    Intrinsics.checkNotNullParameter(cardSection, "cardSection");
                    Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
                    Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
                    Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
                    Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
                    return new OntarioState(closeCtaAccessibility, screenTitle, contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof OntarioState)) {
                        return false;
                    }
                    OntarioState ontarioState = (OntarioState) other;
                    return Intrinsics.areEqual(this.closeCtaAccessibility, ontarioState.closeCtaAccessibility) && Intrinsics.areEqual(this.screenTitle, ontarioState.screenTitle) && Intrinsics.areEqual(this.contactInformation, ontarioState.contactInformation) && Intrinsics.areEqual(this.cardSection, ontarioState.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, ontarioState.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, ontarioState.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, ontarioState.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, ontarioState.supportedCards);
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public CardOnFile getCardSection() {
                    return this.cardSection;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public String getCloseCtaAccessibility() {
                    return this.closeCtaAccessibility;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public ContactInformation getContactInformation() {
                    return this.contactInformation;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
                    return this.differentPaymentMethodCta;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public PriceBreakDownSection getPriceBreakDownSection() {
                    return this.priceBreakDownSection;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithAccessibility getScreenTitle() {
                    return this.screenTitle;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public TextWithIcon getSponsoredCard() {
                    return this.sponsoredCard;
                }

                @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel.ScreenState.LoadedState
                @NotNull
                public SupportedCardList getSupportedCards() {
                    return this.supportedCards;
                }

                public int hashCode() {
                    return (((((((((((((this.closeCtaAccessibility.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.contactInformation.hashCode()) * 31) + this.cardSection.hashCode()) * 31) + this.priceBreakDownSection.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.differentPaymentMethodCta.hashCode()) * 31) + this.supportedCards.hashCode();
                }

                @NotNull
                public String toString() {
                    return "OntarioState(closeCtaAccessibility=" + this.closeCtaAccessibility + ", screenTitle=" + this.screenTitle + ", contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ")";
                }
            }

            public /* synthetic */ LoadedState(String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, CardOnFile cardOnFile, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, textWithAccessibility, contactInformation, cardOnFile, priceBreakDownSection, textWithIcon, differentPaymentMethodCta, supportedCardList);
            }

            @NotNull
            public CardOnFile getCardSection() {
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

            private LoadedState(String str, TextWithAccessibility textWithAccessibility, ContactInformation contactInformation, CardOnFile cardOnFile, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList) {
                super(null);
                this.closeCtaAccessibility = str;
                this.screenTitle = textWithAccessibility;
                this.contactInformation = contactInformation;
                this.cardSection = cardOnFile;
                this.priceBreakDownSection = priceBreakDownSection;
                this.sponsoredCard = textWithIcon;
                this.differentPaymentMethodCta = differentPaymentMethodCta;
                this.supportedCards = supportedCardList;
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paymentSession", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;)V", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "PaymentSessionData", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadingPaymentInformation extends ScreenState {

            @NotNull
            private final TextWithAccessibility loaderText;

            @NotNull
            private final PaymentSessionData paymentSession;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$LoadingPaymentInformation$PaymentSessionData;", MAAnalyticsSList.EMPTY, "authenticationToken", MAAnalyticsSList.EMPTY, "clientId", "sessionToken", "hmacToken", "hmacVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthenticationToken", "()Ljava/lang/String;", "getClientId", "getSessionToken", "getHmacToken", "getHmacVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PaymentSessionData {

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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState$TermsAndConditions;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", OrionPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "agreementCtaAction", "Lkotlin/Function0;", MAAnalyticsSList.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;Lkotlin/jvm/functions/Function0;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "getAgreementCtaAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TermsAndConditions extends ScreenState {

            @Nullable
            private final Function0<Unit> agreementCtaAction;

            @NotNull
            private final Location location;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TermsAndConditions(@NotNull Location location, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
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
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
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

        public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScreenState() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$TimerAnalyticsBundle;", MAAnalyticsSList.EMPTY, "flow", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "productString", MAAnalyticsSList.EMPTY, "eventsString", "oneSourceId", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchTime", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;)V", "getFlow", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "getProductString", "()Ljava/lang/String;", "getEventsString", "getOneSourceId", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getSearchTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class TimerAnalyticsBundle {

        @NotNull
        private final String eventsString;

        @NotNull
        private final OrionPaymentAnalyticsConstants.FlowType flow;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String productString;

        @NotNull
        private final MAAnalyticsSearchData searchData;

        @NotNull
        private final String searchTime;

        public TimerAnalyticsBundle(@NotNull OrionPaymentAnalyticsConstants.FlowType flowType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(flowType, "flow");
            Intrinsics.checkNotNullParameter(str, "productString");
            Intrinsics.checkNotNullParameter(str2, "eventsString");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
            Intrinsics.checkNotNullParameter(str4, "searchTime");
            this.flow = flowType;
            this.productString = str;
            this.eventsString = str2;
            this.oneSourceId = str3;
            this.searchData = mAAnalyticsSearchData;
            this.searchTime = str4;
        }

        public static /* synthetic */ TimerAnalyticsBundle copy$default(TimerAnalyticsBundle timerAnalyticsBundle, OrionPaymentAnalyticsConstants.FlowType flowType, String str, String str2, String str3, MAAnalyticsSearchData mAAnalyticsSearchData, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                flowType = timerAnalyticsBundle.flow;
            }
            if ((i & 2) != 0) {
                str = timerAnalyticsBundle.productString;
            }
            if ((i & 4) != 0) {
                str2 = timerAnalyticsBundle.eventsString;
            }
            if ((i & 8) != 0) {
                str3 = timerAnalyticsBundle.oneSourceId;
            }
            if ((i & 16) != 0) {
                mAAnalyticsSearchData = timerAnalyticsBundle.searchData;
            }
            if ((i & 32) != 0) {
                str4 = timerAnalyticsBundle.searchTime;
            }
            MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
            String str5 = str4;
            return timerAnalyticsBundle.copy(flowType, str, str2, str3, mAAnalyticsSearchData2, str5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPaymentAnalyticsConstants.FlowType getFlow() {
            return this.flow;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductString() {
            return this.productString;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEventsString() {
            return this.eventsString;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAnalyticsSearchData getSearchData() {
            return this.searchData;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSearchTime() {
            return this.searchTime;
        }

        @NotNull
        public final TimerAnalyticsBundle copy(@NotNull OrionPaymentAnalyticsConstants.FlowType flow, @NotNull String productString, @NotNull String eventsString, @NotNull String oneSourceId, @NotNull MAAnalyticsSearchData searchData, @NotNull String searchTime) {
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intrinsics.checkNotNullParameter(productString, "productString");
            Intrinsics.checkNotNullParameter(eventsString, "eventsString");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            Intrinsics.checkNotNullParameter(searchData, "searchData");
            Intrinsics.checkNotNullParameter(searchTime, "searchTime");
            return new TimerAnalyticsBundle(flow, productString, eventsString, oneSourceId, searchData, searchTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerAnalyticsBundle)) {
                return false;
            }
            TimerAnalyticsBundle timerAnalyticsBundle = (TimerAnalyticsBundle) other;
            return this.flow == timerAnalyticsBundle.flow && Intrinsics.areEqual(this.productString, timerAnalyticsBundle.productString) && Intrinsics.areEqual(this.eventsString, timerAnalyticsBundle.eventsString) && Intrinsics.areEqual(this.oneSourceId, timerAnalyticsBundle.oneSourceId) && Intrinsics.areEqual(this.searchData, timerAnalyticsBundle.searchData) && Intrinsics.areEqual(this.searchTime, timerAnalyticsBundle.searchTime);
        }

        @NotNull
        public final String getEventsString() {
            return this.eventsString;
        }

        @NotNull
        public final OrionPaymentAnalyticsConstants.FlowType getFlow() {
            return this.flow;
        }

        @NotNull
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        public final String getProductString() {
            return this.productString;
        }

        @NotNull
        public final MAAnalyticsSearchData getSearchData() {
            return this.searchData;
        }

        @NotNull
        public final String getSearchTime() {
            return this.searchTime;
        }

        public int hashCode() {
            return (((((((((this.flow.hashCode() * 31) + this.productString.hashCode()) * 31) + this.eventsString.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.searchTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimerAnalyticsBundle(flow=" + this.flow + ", productString=" + this.productString + ", eventsString=" + this.eventsString + ", oneSourceId=" + this.oneSourceId + ", searchData=" + this.searchData + ", searchTime=" + this.searchTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;", MAAnalyticsSList.EMPTY, "<init>", "()V", "Warning", "Expired", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState$Expired;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState$Warning;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class VMTimerState {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003R\u00020\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003R\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState$Expired;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;", "dialogFactoryBuilder", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;)V", "getDialogFactoryBuilder", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Expired extends VMTimerState {

            @NotNull
            private final OrionOneClickTimerDialogFactory.Builder dialogFactoryBuilder;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Expired(@NotNull OrionOneClickTimerDialogFactory.Builder builder) {
                super(null);
                Intrinsics.checkNotNullParameter(builder, "dialogFactoryBuilder");
                this.dialogFactoryBuilder = builder;
            }

            public static /* synthetic */ Expired copy$default(Expired expired, OrionOneClickTimerDialogFactory.Builder builder, int i, Object obj) {
                if ((i & 1) != 0) {
                    builder = expired.dialogFactoryBuilder;
                }
                return expired.copy(builder);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            @NotNull
            public final Expired copy(@NotNull OrionOneClickTimerDialogFactory.Builder dialogFactoryBuilder) {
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
            public final OrionOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003R\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003R\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState$Warning;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$VMTimerState;", "dialogFactoryBuilder", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory;", "secondsUntilExpiry", MAAnalyticsSList.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;I)V", "getDialogFactoryBuilder", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/timer/OrionOneClickTimerDialogFactory$Builder;", "getSecondsUntilExpiry", "()I", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Warning extends VMTimerState {

            @NotNull
            private final OrionOneClickTimerDialogFactory.Builder dialogFactoryBuilder;
            private final int secondsUntilExpiry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Warning(@NotNull OrionOneClickTimerDialogFactory.Builder builder, int i) {
                super(null);
                Intrinsics.checkNotNullParameter(builder, "dialogFactoryBuilder");
                this.dialogFactoryBuilder = builder;
                this.secondsUntilExpiry = i;
            }

            public static /* synthetic */ Warning copy$default(Warning warning, OrionOneClickTimerDialogFactory.Builder builder, int i, int i2, Object obj) {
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
            public final OrionOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
                return this.dialogFactoryBuilder;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getSecondsUntilExpiry() {
                return this.secondsUntilExpiry;
            }

            @NotNull
            public final Warning copy(@NotNull OrionOneClickTimerDialogFactory.Builder dialogFactoryBuilder, int secondsUntilExpiry) {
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
            public final OrionOneClickTimerDialogFactory.Builder getDialogFactoryBuilder() {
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

        static {
            int[] iArr = new int[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.values().length];
            try {
                iArr[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.GENIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.values().length];
            try {
                iArr2[OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.DECLINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.HIGH_TRUST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookGenie$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel", f = "OrionOneClickViewModel.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {630, 650, 656}, m = "bookGenie", n = {"confirmationCode", "authorizationCode", "confirmationCode", "authorizationCode", "createBookingResult", "output", "confirmationCode", "authorizationCode", "createBookingResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionOneClickViewModel.this.bookGenie(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookGenie$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookGenie$2", f = "OrionOneClickViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PaymentSheetOutput $output;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PaymentSheetOutput paymentSheetOutput, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$output = paymentSheetOutput;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new AnonymousClass2(this.$output, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionOneClickViewModel.this.confirmationNavigator.navigate(this.$output);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookIndividual$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel", f = "OrionOneClickViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {697, 718, 724, 730}, m = "bookIndividual", n = {"confirmationCode", "authorizationCode", "orderInfo", "paymentSession", "basketId", "$i$a$-let-OrionOneClickViewModel$bookIndividual$createBookingResult$1", "confirmationCode", "authorizationCode", "orderInfo", "paymentSession", "createBookingResult", "output", "confirmationCode", "authorizationCode", "orderInfo", "paymentSession", "createBookingResult", "confirmationCode", "authorizationCode", "orderInfo", "paymentSession", "createBookingResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C00031 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00031(Continuation<? super C00031> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionOneClickViewModel.this.bookIndividual(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookIndividual$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$bookIndividual$2", f = "OrionOneClickViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00042 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PaymentSheetOutput $output;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00042(PaymentSheetOutput paymentSheetOutput, Continuation<? super C00042> continuation) {
            super(2, continuation);
            this.$output = paymentSheetOutput;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00042(this.$output, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionOneClickViewModel.this.confirmationNavigator.navigate(this.$output);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$deleteBasket$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$deleteBasket$1", f = "OrionOneClickViewModel.kt", i = {0, 0}, l = {753}, m = "invokeSuspend", n = {"it", "$i$a$-let-OrionOneClickViewModel$deleteBasket$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C00051(Continuation<? super C00051> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00051(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = OrionOneClickViewModel.this.paymentConfiguration;
                if (paymentSheetConfiguration == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                    paymentSheetConfiguration = null;
                }
                String basketId = paymentSheetConfiguration.getOrderInformation().getBasketId();
                if (basketId != null) {
                    OrionBasketRepository orionBasketRepository = OrionOneClickViewModel.this.basketRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(basketId);
                    this.I$0 = 0;
                    this.label = 1;
                    if (orionBasketRepository.deleteBasket(basketId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$launchTimer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$launchTimer$1", f = "OrionOneClickViewModel.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDateTime $expiryDateTime;
        final /* synthetic */ int $warningSeconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00061(LocalDateTime localDateTime, int i, Continuation<? super C00061> continuation) {
            super(2, continuation);
            this.$expiryDateTime = localDateTime;
            this.$warningSeconds = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00061(this.$expiryDateTime, this.$warningSeconds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionOneClickTimer orionOneClickTimer = OrionOneClickViewModel.this.timerHelper;
                LocalDateTime localDateTime = this.$expiryDateTime;
                int i2 = this.$warningSeconds;
                this.label = 1;
                if (orionOneClickTimer.createTimer(localDateTime, i2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$loginSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$loginSuccess$1", f = "OrionOneClickViewModel.kt", i = {}, l = {460, 460}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$loginSuccess$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,808:1\n105#2,6:809\n62#2,2:815\n71#2,2:817\n*S KotlinDebug\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$loginSuccess$1\n*L\n460#1:809,6\n462#1:815,2\n464#1:817,2\n*E\n"})
    static final class C00071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00071(Continuation<? super C00071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00071(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:19:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:0x005b  */
        /* JADX WARN: Code duplicated, block: B:22:0x005f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        /* JADX WARN: Code duplicated, block: B:27:0x0074  */
        /* JADX WARN: Code duplicated, block: B:30:0x0094  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            Result.Failure failure;
            Result.Failure success;
            OrionOneClickViewModel orionOneClickViewModel;
            OrionOneClickViewModel orionOneClickViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase = OrionOneClickViewModel.this.getGuestAuthToken;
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
            orionOneClickViewModel = OrionOneClickViewModel.this;
            if (success instanceof Result.Success) {
                orionOneClickViewModel._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.UpdateAuthToken((String) ((Pair) ((Result.Success) success).getData()).getFirst())));
            }
            orionOneClickViewModel2 = OrionOneClickViewModel.this;
            if (success instanceof Result.Failure) {
                orionOneClickViewModel2.crashHelper.recordHandledException(new Exception(success.getException()));
            }
            return Unit.INSTANCE;
            Result result2 = (Result) obj;
            OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase = OrionOneClickViewModel.this.getJwtToken;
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
                orionOneClickViewModel = OrionOneClickViewModel.this;
                if (success instanceof Result.Success) {
                    orionOneClickViewModel._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.UpdateAuthToken((String) ((Pair) ((Result.Success) success).getData()).getFirst())));
                }
                orionOneClickViewModel2 = OrionOneClickViewModel.this;
                if (success instanceof Result.Failure) {
                    orionOneClickViewModel2.crashHelper.recordHandledException(new Exception(success.getException()));
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$onDifferentPaymentMethod$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$onDifferentPaymentMethod$1", f = "OrionOneClickViewModel.kt", i = {}, l = {542}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00081(Continuation<? super C00081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00081(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentsUniversalCheckoutPayloadMapper orionPaymentsUniversalCheckoutPayloadMapper = OrionOneClickViewModel.this.orionBasketCommerceMapper;
                OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = OrionOneClickViewModel.this.paymentConfiguration;
                if (paymentSheetConfiguration2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                    paymentSheetConfiguration2 = null;
                }
                String originDeeplink = paymentSheetConfiguration2.getExternalNavigationData().getOriginDeeplink();
                OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = OrionOneClickViewModel.this.paymentConfiguration;
                if (paymentSheetConfiguration3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                    paymentSheetConfiguration3 = null;
                }
                String completionDeeplink = paymentSheetConfiguration3.getExternalNavigationData().getCompletionDeeplink();
                OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration4 = OrionOneClickViewModel.this.paymentConfiguration;
                if (paymentSheetConfiguration4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                    paymentSheetConfiguration4 = null;
                }
                OrionBasket basket = paymentSheetConfiguration4.getOrderInformation().getBasket();
                this.label = 1;
                obj = orionPaymentsUniversalCheckoutPayloadMapper.invoke(originDeeplink, completionDeeplink, basket, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = OrionOneClickViewModel.this.analyticsHelper;
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration5 = OrionOneClickViewModel.this.paymentConfiguration;
            if (paymentSheetConfiguration5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration5 = null;
            }
            List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = paymentSheetConfiguration5.getAnalyticsPassThrough();
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration6 = OrionOneClickViewModel.this.paymentConfiguration;
            if (paymentSheetConfiguration6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            } else {
                paymentSheetConfiguration = paymentSheetConfiguration6;
            }
            orionPaymentCheckoutAnalyticsHelper.trackUseDifferentPaymentMethodAction(analyticsPassThrough, paymentSheetConfiguration.getOrderInformation().getTotal().getRawValue());
            OrionOneClickViewModel.this.universalCheckoutNavigator.navigate(str);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$paymentSuccessful$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$paymentSuccessful$1", f = "OrionOneClickViewModel.kt", i = {0, 0, 0}, l = {620}, m = "invokeSuspend", n = {"approvedCard", "confirmationCode", "issuerAuthCode"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C00091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProcessedCards $cards;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OrionOneClickViewModel this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$paymentSuccessful$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$paymentSuccessful$1$1", f = "OrionOneClickViewModel.kt", i = {}, l = {622, 623}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $confirmationCode;
            final /* synthetic */ String $issuerAuthCode;
            int label;
            final /* synthetic */ OrionOneClickViewModel this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$paymentSuccessful$1$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.values().length];
                    try {
                        iArr[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.GENIE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00011(OrionOneClickViewModel orionOneClickViewModel, String str, String str2, Continuation<? super C00011> continuation) {
                super(2, continuation);
                this.this$0 = orionOneClickViewModel;
                this.$confirmationCode = str;
                this.$issuerAuthCode = str2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00011(this.this$0, this.$confirmationCode, this.$issuerAuthCode, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
            
                if (r5.bookIndividual(r1, r3, r4) == r0) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
            
                if (r5.bookGenie(r1, r2, r4) == r0) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
            
                return r0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.this$0.paymentConfiguration;
                    if (paymentSheetConfiguration == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                        paymentSheetConfiguration = null;
                    }
                    int i2 = WhenMappings.$EnumSwitchMapping$0[paymentSheetConfiguration.getOrderType().ordinal()];
                    if (i2 == 1) {
                        OrionOneClickViewModel orionOneClickViewModel = this.this$0;
                        String str = this.$confirmationCode;
                        String str2 = this.$issuerAuthCode;
                        this.label = 1;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OrionOneClickViewModel orionOneClickViewModel2 = this.this$0;
                        String str3 = this.$confirmationCode;
                        String str4 = this.$issuerAuthCode;
                        this.label = 2;
                    }
                } else {
                    if (i != 1 && i != 2) {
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
        C00091(ProcessedCards processedCards, OrionOneClickViewModel orionOneClickViewModel, Continuation<? super C00091> continuation) {
            super(2, continuation);
            this.$cards = processedCards;
            this.this$0 = orionOneClickViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00091(this.$cards, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(this.$cards.getApproved().entrySet());
                BaseCardDetails baseCardDetails = entry != null ? (BaseCardDetails) entry.getValue() : null;
                if (baseCardDetails == null) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                String str = (String) baseCardDetails.getConfirmation().get("confirmationCode");
                if (str == null) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                String str2 = (String) baseCardDetails.getConfirmation().get("issuerAuthCode");
                if (str2 == null) {
                    this.this$0.generateGeneralPaymentError();
                    return Unit.INSTANCE;
                }
                l0 l0VarB = g1.b();
                C00011 c00011 = new C00011(this.this$0, str, str2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(baseCardDetails);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, c00011, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$processFailureType$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00102 extends FunctionReferenceImpl implements Function0<Unit> {
        C00102(Object obj) {
            super(0, obj, OrionOneClickViewModel.class, "loginSuccess", "loginSuccess()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m23invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m23invoke() {
            ((OrionOneClickViewModel) ((CallableReference) this).receiver).loginSuccess();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$processFailureType$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, OrionOneClickViewModel.class, "generateGeneralPaymentError", "generateGeneralPaymentError()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m24invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m24invoke() {
            ((OrionOneClickViewModel) ((CallableReference) this).receiver).generateGeneralPaymentError();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$showBookingFailurePopup$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$showBookingFailurePopup$2", f = "OrionOneClickViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$showBookingFailurePopup$2\n+ 2 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel\n*L\n1#1,808:1\n374#2,6:809\n*S KotlinDebug\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$showBookingFailurePopup$2\n*L\n663#1:809,6\n*E\n"})
    static final class C00112 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00112(Continuation<? super C00112> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOneClickViewModel.this.new C00112(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String loadingScreenErrorTitle;
            CommonContent common;
            CommonContent.CommonErrorBanners errorBanners;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionOneClickViewModel orionOneClickViewModel = OrionOneClickViewModel.this;
            OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = orionOneClickViewModel.screenContent;
            OrionOneClickViewModel orionOneClickViewModel2 = OrionOneClickViewModel.this;
            if (orionOneClickPaymentScreenContent != null) {
                orionOneClickViewModel2._screenState.setValue(new ScreenState.BookingFailure(orionOneClickPaymentScreenContent.getOrderReviewDialogs().getBookingFailure()));
                return Unit.INSTANCE;
            }
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) orionOneClickViewModel.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            orionOneClickViewModel._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionOneClickViewModel(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull OrionOneClickScreenStateFactoryProvider orionOneClickScreenStateFactoryProvider, @NotNull OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, @NotNull OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase, @NotNull OrionPaymentsLoginNavigator orionPaymentsLoginNavigator, @NotNull OrionGetGuestEmailUseCase orionGetGuestEmailUseCase, @NotNull OrionGetGuestPhoneNumberUseCase orionGetGuestPhoneNumberUseCase, @NotNull OrionGeniePlusV2BookingRepository orionGeniePlusV2BookingRepository, @NotNull OrionIndividualBookingRepository orionIndividualBookingRepository, @NotNull OrionBasketRepository orionBasketRepository, @NotNull OrionPaymentIsOntarioAddressUseCase orionPaymentIsOntarioAddressUseCase, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionPaymentsUniversalCheckoutNavigator orionPaymentsUniversalCheckoutNavigator, @NotNull OrionPaymentsUniversalCheckoutPayloadMapper orionPaymentsUniversalCheckoutPayloadMapper, @NotNull OrionOneClickTimer orionOneClickTimer, @Nullable OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, @NotNull com.disney.wdpro.commons.x xVar, @NotNull OrionPaymentConfirmationNavigator orionPaymentConfirmationNavigator) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionOneClickScreenStateFactoryProvider, "screenStateFactoryProvider");
        Intrinsics.checkNotNullParameter(orionPaymentGetGuestAuthTokenUseCase, "getGuestAuthToken");
        Intrinsics.checkNotNullParameter(orionRefreshJwtTokenUseCase, "getJwtToken");
        Intrinsics.checkNotNullParameter(orionPaymentsLoginNavigator, "loginNavigator");
        Intrinsics.checkNotNullParameter(orionGetGuestEmailUseCase, "getGuestEmail");
        Intrinsics.checkNotNullParameter(orionGetGuestPhoneNumberUseCase, "getGuestPhone");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2BookingRepository, "geniePlusBookingRepository");
        Intrinsics.checkNotNullParameter(orionIndividualBookingRepository, "individualBookingRepository");
        Intrinsics.checkNotNullParameter(orionBasketRepository, "basketRepository");
        Intrinsics.checkNotNullParameter(orionPaymentIsOntarioAddressUseCase, "isOntarioAddress");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "assetRenderer");
        Intrinsics.checkNotNullParameter(orionPaymentsUniversalCheckoutNavigator, "universalCheckoutNavigator");
        Intrinsics.checkNotNullParameter(orionPaymentsUniversalCheckoutPayloadMapper, "orionBasketCommerceMapper");
        Intrinsics.checkNotNullParameter(orionOneClickTimer, "timerHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(orionPaymentCheckoutAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmationNavigator, "confirmationNavigator");
        this.crashHelper = oVar;
        this.screenStateFactoryProvider = orionOneClickScreenStateFactoryProvider;
        this.getGuestAuthToken = orionPaymentGetGuestAuthTokenUseCase;
        this.getJwtToken = orionRefreshJwtTokenUseCase;
        this.loginNavigator = orionPaymentsLoginNavigator;
        this.getGuestEmail = orionGetGuestEmailUseCase;
        this.getGuestPhone = orionGetGuestPhoneNumberUseCase;
        this.geniePlusBookingRepository = orionGeniePlusV2BookingRepository;
        this.individualBookingRepository = orionIndividualBookingRepository;
        this.basketRepository = orionBasketRepository;
        this.isOntarioAddress = orionPaymentIsOntarioAddressUseCase;
        this.assetRenderer = mAAssetTypeRendererFactory;
        this.universalCheckoutNavigator = orionPaymentsUniversalCheckoutNavigator;
        this.orionBasketCommerceMapper = orionPaymentsUniversalCheckoutPayloadMapper;
        this.timerHelper = orionOneClickTimer;
        this.screenContent = orionOneClickPaymentScreenContent;
        this.cmsDynamicData = magicAccessDynamicData;
        this.analyticsHelper = orionPaymentCheckoutAnalyticsHelper;
        this.time = xVar;
        this.confirmationNavigator = orionPaymentConfirmationNavigator;
        r0<ScreenState> r0Var = new r0<>();
        this._screenState = r0Var;
        this.screenState = r0Var;
        this.searchTime = TimeExtensionsKt.toLocalDateTime(xVar);
        r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var2 = new r0<>();
        this._paymentProcessEvents = r0Var2;
        this.paymentProcessEvents = r0Var2;
        r0<VMTimerState> r0Var3 = new r0<>();
        this._vmTimerState = r0Var3;
        this.vmTimerState = r0Var3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0138, code lost:
    
        if (kotlinx.coroutines.i.g(r4, r5, r2) == r3) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015d, code lost:
    
        if (showBookingFailurePopup(r2) == r3) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bookGenie(String str, String str2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String str3;
        String str4;
        PaymentCardInformation paymentCardInformation;
        GuestContactInformation guestContactInformation;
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
        Object objCreateGeniePlusBooking = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateGeniePlusBooking);
            OrionGeniePlusV2BookingRepository orionGeniePlusV2BookingRepository = this.geniePlusBookingRepository;
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
            if (paymentSheetConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration = null;
            }
            String id = paymentSheetConfiguration.getOrderInformation().getId();
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
            if (paymentSheetConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration2 = null;
            }
            String clientID = paymentSheetConfiguration2.getOrderInformation().getPaymentSession().getClientID();
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = this.paymentConfiguration;
            if (paymentSheetConfiguration3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration3 = null;
            }
            OrionSimplifiedPaymentSession orionSimplifiedPaymentSession = new OrionSimplifiedPaymentSession(clientID, paymentSheetConfiguration3.getOrderInformation().getPaymentSession().getSessionToken());
            str3 = str;
            anonymousClass1.L$0 = str3;
            str4 = str2;
            anonymousClass1.L$1 = str4;
            anonymousClass1.label = 1;
            objCreateGeniePlusBooking = orionGeniePlusV2BookingRepository.createGeniePlusBooking(id, orionSimplifiedPaymentSession, anonymousClass1);
            if (objCreateGeniePlusBooking != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objCreateGeniePlusBooking);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateGeniePlusBooking);
            return Unit.INSTANCE;
        }
        String str5 = (String) anonymousClass1.L$1;
        String str6 = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objCreateGeniePlusBooking);
        str4 = str5;
        str3 = str6;
        Result.Success success = (Result) objCreateGeniePlusBooking;
        if (success instanceof Result.Success) {
            this._paymentProcessEvents.postValue(new MAConsumeOnceEvent(OneClickPaymentEvent.PaymentProcessedSuccessfully.INSTANCE));
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration4 = this.paymentConfiguration;
            if (paymentSheetConfiguration4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration4 = null;
            }
            OrionOrderInformation orderInformation = paymentSheetConfiguration4.getOrderInformation();
            Booking.GenieBooking genieBooking = new Booking.GenieBooking(((OrionGenieBookingInformation) success.getData()).getNavigationParkId());
            PaymentCardInformation paymentCardInformation2 = this.cardInformation;
            if (paymentCardInformation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardInformation");
                paymentCardInformation = null;
            } else {
                paymentCardInformation = paymentCardInformation2;
            }
            GuestContactInformation guestContactInformation2 = this.guestInformation;
            if (guestContactInformation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestInformation");
                guestContactInformation = null;
            } else {
                guestContactInformation = guestContactInformation2;
            }
            PaymentSheetOutput paymentSheetOutput = new PaymentSheetOutput(str3, str4, orderInformation, genieBooking, paymentCardInformation, guestContactInformation);
            p2 p2VarC = g1.c();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(paymentSheetOutput, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(success);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(paymentSheetOutput);
            anonymousClass1.label = 2;
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            generateGeneralPaymentError();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(success);
            anonymousClass1.label = 3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x010f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0121  */
    /* JADX WARN: Code duplicated, block: B:39:0x013b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:45:0x0153  */
    /* JADX WARN: Code duplicated, block: B:51:0x0194  */
    /* JADX WARN: Code duplicated, block: B:53:0x0198  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018e, code lost:
    
        if (kotlinx.coroutines.i.g(r6, r7, r2) == r3) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c0, code lost:
    
        if (showBookingFailurePopup(r2) == r3) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01f0, code lost:
    
        if (showBookingFailurePopup(r2) == r3) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bookIndividual(String str, String str2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00031 c00031;
        OrionPaymentsSession paymentSession;
        String str3;
        OrionOrderInformation orionOrderInformation;
        String str4;
        Result result;
        String str5;
        String str6;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;
        PaymentCardInformation paymentCardInformation;
        PaymentCardInformation paymentCardInformation2;
        GuestContactInformation guestContactInformation;
        GuestContactInformation guestContactInformation2;
        if (continuation instanceof C00031) {
            c00031 = (C00031) continuation;
            int i = c00031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00031.label = i - Integer.MIN_VALUE;
            } else {
                c00031 = new C00031(continuation);
            }
        } else {
            c00031 = new C00031(continuation);
        }
        Object obj = c00031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
            if (paymentSheetConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration2 = null;
            }
            OrionOrderInformation orderInformation = paymentSheetConfiguration2.getOrderInformation();
            paymentSession = orderInformation.getPaymentSession();
            String basketId = orderInformation.getBasketId();
            if (basketId != null) {
                OrionIndividualBookingRepository orionIndividualBookingRepository = this.individualBookingRepository;
                String id = orderInformation.getId();
                OrionSimplifiedPaymentSession orionSimplifiedPaymentSession = new OrionSimplifiedPaymentSession(paymentSession.getClientID(), paymentSession.getSessionToken());
                c00031.L$0 = str;
                str3 = str2;
                c00031.L$1 = str3;
                c00031.L$2 = SpillingKt.nullOutSpilledVariable(orderInformation);
                c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
                c00031.L$4 = SpillingKt.nullOutSpilledVariable(basketId);
                c00031.I$0 = 0;
                c00031.label = 1;
                Object objCreateIndividualBooking = orionIndividualBookingRepository.createIndividualBooking(basketId, id, orionSimplifiedPaymentSession, c00031);
                if (objCreateIndividualBooking != coroutine_suspended) {
                    orionOrderInformation = orderInformation;
                    str5 = str;
                    obj = objCreateIndividualBooking;
                }
            } else {
                str3 = str2;
                orionOrderInformation = orderInformation;
                str4 = str;
                result = null;
                str6 = str3;
                if (result instanceof Result.Success) {
                    this._paymentProcessEvents.postValue(new MAConsumeOnceEvent(OneClickPaymentEvent.PaymentProcessedSuccessfully.INSTANCE));
                    paymentSheetConfiguration = this.paymentConfiguration;
                    if (paymentSheetConfiguration == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                        paymentSheetConfiguration = null;
                    }
                    OrionOrderInformation orderInformation2 = paymentSheetConfiguration.getOrderInformation();
                    Booking.IndividualBooking individualBooking = new Booking.IndividualBooking((OrionIndividualBookingInformation) ((Result.Success) result).getData());
                    paymentCardInformation = this.cardInformation;
                    if (paymentCardInformation == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cardInformation");
                        paymentCardInformation2 = null;
                    } else {
                        paymentCardInformation2 = paymentCardInformation;
                    }
                    guestContactInformation = this.guestInformation;
                    if (guestContactInformation == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guestInformation");
                        guestContactInformation2 = null;
                    } else {
                        guestContactInformation2 = guestContactInformation;
                    }
                    PaymentSheetOutput paymentSheetOutput = new PaymentSheetOutput(str4, str6, orderInformation2, individualBooking, paymentCardInformation2, guestContactInformation2);
                    p2 p2VarC = g1.c();
                    C00042 c00042 = new C00042(paymentSheetOutput, null);
                    c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                    c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
                    c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
                    c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
                    c00031.L$5 = SpillingKt.nullOutSpilledVariable(paymentSheetOutput);
                    c00031.label = 2;
                } else if (result instanceof Result.Failure) {
                    generateGeneralPaymentError();
                    c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                    c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
                    c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
                    c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
                    c00031.label = 3;
                } else {
                    if (result == null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    generateGeneralPaymentError();
                    c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                    c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
                    c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
                    c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
                    c00031.label = 4;
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        paymentSession = (OrionPaymentsSession) c00031.L$3;
        orionOrderInformation = (OrionOrderInformation) c00031.L$2;
        String str7 = (String) c00031.L$1;
        str5 = (String) c00031.L$0;
        ResultKt.throwOnFailure(obj);
        str3 = str7;
        result = (Result) obj;
        str4 = str5;
        str6 = str3;
        if (result instanceof Result.Success) {
            this._paymentProcessEvents.postValue(new MAConsumeOnceEvent(OneClickPaymentEvent.PaymentProcessedSuccessfully.INSTANCE));
            paymentSheetConfiguration = this.paymentConfiguration;
            if (paymentSheetConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration = null;
            }
            OrionOrderInformation orderInformation3 = paymentSheetConfiguration.getOrderInformation();
            Booking.IndividualBooking individualBooking2 = new Booking.IndividualBooking((OrionIndividualBookingInformation) ((Result.Success) result).getData());
            paymentCardInformation = this.cardInformation;
            if (paymentCardInformation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardInformation");
                paymentCardInformation2 = null;
            } else {
                paymentCardInformation2 = paymentCardInformation;
            }
            guestContactInformation = this.guestInformation;
            if (guestContactInformation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestInformation");
                guestContactInformation2 = null;
            } else {
                guestContactInformation2 = guestContactInformation;
            }
            PaymentSheetOutput paymentSheetOutput2 = new PaymentSheetOutput(str4, str6, orderInformation3, individualBooking2, paymentCardInformation2, guestContactInformation2);
            p2 p2VarC2 = g1.c();
            C00042 c00043 = new C00042(paymentSheetOutput2, null);
            c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
            c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
            c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
            c00031.L$5 = SpillingKt.nullOutSpilledVariable(paymentSheetOutput2);
            c00031.label = 2;
        } else if (result instanceof Result.Failure) {
            generateGeneralPaymentError();
            c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
            c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
            c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
            c00031.label = 3;
        } else {
            if (result == null) {
                throw new NoWhenBranchMatchedException();
            }
            generateGeneralPaymentError();
            c00031.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            c00031.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            c00031.L$2 = SpillingKt.nullOutSpilledVariable(orionOrderInformation);
            c00031.L$3 = SpillingKt.nullOutSpilledVariable(paymentSession);
            c00031.L$4 = SpillingKt.nullOutSpilledVariable(result);
            c00031.label = 4;
        }
        return coroutine_suspended;
    }

    private final void cardsReadyToProcess(List<BasicCardDetails> cards) {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        if (orionOneClickPaymentScreenContent == null) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return;
        }
        OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType = paymentSheetConfiguration.getOrderType();
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
        if (paymentSheetConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration2 = null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(paymentSheetConfiguration2.getAnalyticsPassThrough(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.q
            public final Object invoke(Object obj) {
                return OrionOneClickViewModel.cardsReadyToProcess$lambda$0$0(this.a, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null);
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = this.paymentConfiguration;
        if (paymentSheetConfiguration3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration3 = null;
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(paymentSheetConfiguration3.getAnalyticsPassThrough(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.r
            public final Object invoke(Object obj) {
                return OrionOneClickViewModel.cardsReadyToProcess$lambda$0$1((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null);
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration4 = this.paymentConfiguration;
        if (paymentSheetConfiguration4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration4 = null;
        }
        orionPaymentCheckoutAnalyticsHelper.trackState(orderType, strJoinToString$default, strJoinToString$default2, paymentSheetConfiguration4.getFacilityInfo(), !cards.isEmpty());
        BasicCardDetails basicCardDetails = (BasicCardDetails) CollectionsKt.firstOrNull(cards);
        if (basicCardDetails == null || kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionOneClickViewModel$cardsReadyToProcess$1$3$1(this, orionOneClickPaymentScreenContent, basicCardDetails, null), 3, (Object) null) == null) {
            emitGeneralError();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cardsReadyToProcess$lambda$0$0(OrionOneClickViewModel orionOneClickViewModel, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        if (orionOneClickAnalyticsPassThrough == null) {
            return MAAnalyticsSList.EMPTY;
        }
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = orionOneClickViewModel.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        String screenLoadProductString = orionOneClickAnalyticsPassThrough.getScreenLoadProductString(String.valueOf(paymentSheetConfiguration.getOrderInformation().getTotal().getRawValue()), orionOneClickViewModel.time);
        return screenLoadProductString != null ? screenLoadProductString : MAAnalyticsSList.EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cardsReadyToProcess$lambda$0$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        return String.valueOf(orionOneClickAnalyticsPassThrough != null ? orionOneClickAnalyticsPassThrough.getEventsInformation() : null);
    }

    private final void deleteBasket() {
        kotlinx.coroutines.i.d(x1.a, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00051(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitGeneralError() {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        if (orionOneClickPaymentScreenContent != null) {
            this._screenState.setValue(new ScreenState.Error(orionOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getIcon(), orionOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getTextWithAccessibility()));
            return;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateGeneralPaymentError() {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        Location location;
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        if (orionOneClickPaymentScreenContent == null) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return;
        }
        TextWithAccessibility textWithAccessibility = orionOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getTextWithAccessibility();
        OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = paymentSheetConfiguration.getAnalyticsPassThrough();
        String text = textWithAccessibility.getText();
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
        if (paymentSheetConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration2 = null;
        }
        orionPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction(analyticsPassThrough, false, text, paymentSheetConfiguration2.getOrderInformation().getTotal().getRawValue());
        r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var = this._paymentProcessEvents;
        Location location2 = this.location;
        if (location2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
            location = null;
        } else {
            location = location2;
        }
        r0Var.postValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.PaymentError(location, orionOneClickPaymentScreenContent.getErrors().getGeneralPaymentError().getIcon(), textWithAccessibility, null, 8, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence init$lambda$1(OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, OrionOneClickViewModel orionOneClickViewModel, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        String screenLoadProductString;
        return (orionOneClickAnalyticsPassThrough == null || (screenLoadProductString = orionOneClickAnalyticsPassThrough.getScreenLoadProductString(String.valueOf(paymentSheetConfiguration.getOrderInformation().getTotal().getRawValue()), orionOneClickViewModel.time)) == null) ? MAAnalyticsSList.EMPTY : screenLoadProductString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence init$lambda$2(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
        return String.valueOf(orionOneClickAnalyticsPassThrough != null ? orionOneClickAnalyticsPassThrough.getEventsInformation() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit init$lambda$3$0(final OrionOneClickViewModel orionOneClickViewModel, TimerAnalyticsBundle timerAnalyticsBundle, OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, final OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, OrionOneClickTimer.TimerState timerState) throws NoWhenBranchMatchedException {
        if (timerState instanceof OrionOneClickTimer.TimerState.Warning) {
            OrionOneClickTimer.TimerState.Warning warning = (OrionOneClickTimer.TimerState.Warning) timerState;
            orionOneClickViewModel.trackTimerWarningAnalytics(timerAnalyticsBundle, orionOneClickViewModel.analyticsHelper.getConflictMessage(Integer.valueOf(warning.getSeconds()), orionOneClickPaymentScreenContent.getOrderReviewDialogs().getWarning().getDescription().getText()));
            orionOneClickViewModel._vmTimerState.setValue(new VMTimerState.Warning(new OrionOneClickTimerDialogFactory(orionOneClickPaymentScreenContent, OrionOneClickTimerDialogFactory.TimerDialogType.Warning.INSTANCE).new Builder().addButtonAction(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.v
                public final Object invoke() {
                    return OrionOneClickViewModel.init$lambda$3$0$0(this.a, paymentSheetConfiguration);
                }
            }), warning.getSeconds()));
        } else if (Intrinsics.areEqual(timerState, OrionOneClickTimer.TimerState.Expired.INSTANCE)) {
            orionOneClickViewModel.trackTimerExpiredAnalytics(timerAnalyticsBundle, OrionPaymentCheckoutAnalyticsHelper.getConflictMessage$default(orionOneClickViewModel.analyticsHelper, null, orionOneClickPaymentScreenContent.getOrderReviewDialogs().getExpired().getDescription().getText(), 1, null));
            orionOneClickViewModel._vmTimerState.setValue(new VMTimerState.Expired(new OrionOneClickTimerDialogFactory(orionOneClickPaymentScreenContent, OrionOneClickTimerDialogFactory.TimerDialogType.Expired.INSTANCE).new Builder().addButtonAction(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.w
                public final Object invoke() {
                    return OrionOneClickViewModel.init$lambda$3$0$1(this.a, paymentSheetConfiguration);
                }
            })));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$3$0$0(OrionOneClickViewModel orionOneClickViewModel, OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
        orionOneClickViewModel.analyticsHelper.trackActionReviewOneClickRunningOutOfTimeClose(orionOneClickViewModel.toFlow(paymentSheetConfiguration.getOrderType()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$3$0$1(OrionOneClickViewModel orionOneClickViewModel, OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
        orionOneClickViewModel.analyticsHelper.trackActionReviewOneClickTimeRunOutStartOver(orionOneClickViewModel.toFlow(paymentSheetConfiguration.getOrderType()));
        return Unit.INSTANCE;
    }

    private final f2 launchTimer(LocalDateTime expiryDateTime, int warningSeconds) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00061(expiryDateTime, warningSeconds, null), 3, (Object) null);
    }

    private final <T> T letOrContentError(OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, Function1<? super OrionOneClickPaymentScreenContent, ? extends T> function1) {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        if (orionOneClickPaymentScreenContent != null) {
            return (T) function1.invoke(orionOneClickPaymentScreenContent);
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginSuccess() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00071(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDifferentPaymentMethod() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00081(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPaymentBtnEvent$lambda$0(OrionOneClickViewModel orionOneClickViewModel, OrionPaymentBtnFeedViewModel.PaymentBtnEvent paymentBtnEvent) {
        OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = orionOneClickViewModel.analyticsHelper;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = orionOneClickViewModel.paymentConfiguration;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = null;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        float rawValue = paymentSheetConfiguration.getOrderInformation().getTotal().getRawValue();
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = orionOneClickViewModel.paymentConfiguration;
        if (paymentSheetConfiguration3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
        } else {
            paymentSheetConfiguration2 = paymentSheetConfiguration3;
        }
        orionPaymentCheckoutAnalyticsHelper.trackTermsAcceptedAction(rawValue, paymentSheetConfiguration2.getAnalyticsPassThrough());
        orionOneClickViewModel.processPayment(((OrionPaymentBtnFeedViewModel.PaymentBtnEvent.GuestReadyToPay) paymentBtnEvent).getCard());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTermsAndConditionsClicked() {
        try {
            OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
            Location location = this.location;
            if (location == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
                location = null;
            }
            boolean z = location == Location.ONTARIO;
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
            if (paymentSheetConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration = null;
            }
            List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = paymentSheetConfiguration.getAnalyticsPassThrough();
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
            if (paymentSheetConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration2 = null;
            }
            orionPaymentCheckoutAnalyticsHelper.trackTermsAndConditionsScreenLoadedState(z, analyticsPassThrough, paymentSheetConfiguration2.getOrderInformation().getTotal().getRawValue());
            r0<ScreenState> r0Var = this._screenState;
            Location location2 = this.location;
            if (location2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
                location2 = null;
            }
            r0Var.setValue(new ScreenState.TermsAndConditions(location2, null));
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    private final void paymentSuccessful(ProcessedCards cards) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00091(cards, this, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processFailureType(OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure.FailureType failureType) throws NoWhenBranchMatchedException {
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        int i = WhenMappings.$EnumSwitchMapping$1[failureType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.loginNavigator.requestReAuthentication(new C00102(this), new AnonymousClass3(this));
                return;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                generateGeneralPaymentError();
                return;
            }
        }
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        Location location = null;
        if (orionOneClickPaymentScreenContent == null) {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Something went wrong.";
            }
            this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
            return;
        }
        TextWithAccessibility textWithAccessibility = orionOneClickPaymentScreenContent.getErrors().getCardPaymentError().getTextWithAccessibility();
        OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = paymentSheetConfiguration.getAnalyticsPassThrough();
        String text = textWithAccessibility.getText();
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
        if (paymentSheetConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration2 = null;
        }
        orionPaymentCheckoutAnalyticsHelper.trackPaymentUnsuccessfulAction(analyticsPassThrough, true, text, paymentSheetConfiguration2.getOrderInformation().getTotal().getRawValue());
        r0<MAConsumeOnceEvent<OneClickPaymentEvent>> r0Var = this._paymentProcessEvents;
        Location location2 = this.location;
        if (location2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
        } else {
            location = location2;
        }
        r0Var.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.PaymentError(location, orionOneClickPaymentScreenContent.getErrors().getCardPaymentError().getIcon(), textWithAccessibility, OneClickPaymentEvent.PaymentError.ErrorType.DECLINED)));
    }

    private final void processPayment(DisplayCard card) {
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        if (orionOneClickPaymentScreenContent != null) {
            this._paymentProcessEvents.setValue(new MAConsumeOnceEvent(new OneClickPaymentEvent.ProcessingPayment(new MALoaderLayout.LoaderType.MALoaderAsset((MAAssetType.MALottieAsset) CollectionsKt.random(orionOneClickPaymentScreenContent.getFullScreenLoaders().getAssets(), Random.Default), this.assetRenderer, new MASize(new MADimensionSpec.MADimensionInPx(-1), new MADimensionSpec.MADimensionInDp(0.0f)), MALoaderLayout.LoaderGravity.TOP, new MAPadding(new MADimensionSpec.MADimensionInDp(40.0f), (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(20.0f), new MADimensionSpec.MADimensionInDp(20.0f), 2, (DefaultConstructorMarker) null), LOADER_ICON_ASPECT_RATIO), orionOneClickPaymentScreenContent.getFullScreenLoaders().getText())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showBookingFailurePopup(Continuation<? super Unit> continuation) {
        return kotlinx.coroutines.i.g(g1.c(), new C00112(null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPaymentAnalyticsConstants.FlowType toFlow(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[orderType.ordinal()];
        if (i == 1) {
            return OrionPaymentAnalyticsConstants.FlowType.INDIVIDUAL;
        }
        if (i == 2) {
            return OrionPaymentAnalyticsConstants.FlowType.GENIE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trackTimerExpiredAnalytics(TimerAnalyticsBundle timerAnalyticsBundle, String message) throws NoWhenBranchMatchedException {
        this.analyticsHelper.trackActionReviewOneClickRunningOutOfTimeCommon(OrionPaymentAnalyticsConstants.ONE_CLICK_TIME_HAS_RUN_OUT_ACTION, timerAnalyticsBundle.getProductString(), timerAnalyticsBundle.getEventsString(), message, timerAnalyticsBundle.getOneSourceId(), this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), this.searchTime), timerAnalyticsBundle.getSearchTime(), timerAnalyticsBundle.getFlow(), timerAnalyticsBundle.getSearchData());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trackTimerWarningAnalytics(TimerAnalyticsBundle timerAnalyticsBundle, String message) throws NoWhenBranchMatchedException {
        this.analyticsHelper.trackActionReviewOneClickRunningOutOfTimeCommon(OrionPaymentAnalyticsConstants.ONE_CLICK_TIME_RUNNING_OUT_ACTION, timerAnalyticsBundle.getProductString(), timerAnalyticsBundle.getEventsString(), message, timerAnalyticsBundle.getOneSourceId(), this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), this.searchTime), timerAnalyticsBundle.getSearchTime(), timerAnalyticsBundle.getFlow(), timerAnalyticsBundle.getSearchData());
    }

    public final void expiredTimerDeleteBasket() {
        deleteBasket();
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<OneClickPaymentEvent>> getPaymentProcessEvents() {
        return this.paymentProcessEvents;
    }

    @NotNull
    public final m0<ScreenState> getScreenState() {
        return this.screenState;
    }

    @NotNull
    public final m0<VMTimerState> getVmTimerState() {
        return this.vmTimerState;
    }

    public final void init(@NotNull final OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentConfig) {
        String id;
        String loadingScreenErrorTitle;
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        LocalTime startTime;
        OrionPaymentFacilityInfo facilityInfo;
        LocalTime startTime2;
        String basketId;
        Intrinsics.checkNotNullParameter(paymentConfig, "paymentConfig");
        this.paymentConfiguration = paymentConfig;
        if (paymentConfig.getOrderType() == OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL && ((basketId = paymentConfig.getOrderInformation().getBasketId()) == null || basketId.length() == 0)) {
            emitGeneralError();
            return;
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(new MAAnalyticsSearchDataFactory(this.time), TimeExtensionsKt.toLocalDateTime(this.time), null, TimeExtensionsKt.toLocalDate(this.time), 2, null);
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(paymentConfig.getAnalyticsPassThrough());
        if (orionOneClickAnalyticsPassThrough != null && (startTime2 = orionOneClickAnalyticsPassThrough.getStartTime()) != null) {
            LocalDateTime localDateTimeAtDate = startTime2.atDate(TimeExtensionsKt.toLocalDate(this.time));
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtDate, "atDate(...)");
            this.searchTime = localDateTimeAtDate;
        }
        OrionPaymentAnalyticsConstants.FlowType flow = toFlow(paymentConfig.getOrderType());
        String strJoinToString$default = CollectionsKt.joinToString$default(paymentConfig.getAnalyticsPassThrough(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.s
            public final Object invoke(Object obj) {
                return OrionOneClickViewModel.init$lambda$1(paymentConfig, this, (OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(paymentConfig.getAnalyticsPassThrough(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.t
            public final Object invoke(Object obj) {
                return OrionOneClickViewModel.init$lambda$2((OrionOneClickAnalyticsPassThrough) obj);
            }
        }, 31, (Object) null);
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough2 = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(paymentConfig.getAnalyticsPassThrough());
        if (orionOneClickAnalyticsPassThrough2 == null || (facilityInfo = orionOneClickAnalyticsPassThrough2.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) {
            id = MAAnalyticsSList.EMPTY;
        }
        String str = id;
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough3 = (OrionOneClickAnalyticsPassThrough) CollectionsKt.firstOrNull(paymentConfig.getAnalyticsPassThrough());
        final TimerAnalyticsBundle timerAnalyticsBundle = new TimerAnalyticsBundle(flow, strJoinToString$default, strJoinToString$default2, str, mAAnalyticsSearchDataCreate$default, String.valueOf((orionOneClickAnalyticsPassThrough3 == null || (startTime = orionOneClickAnalyticsPassThrough3.getStartTime()) == null) ? null : startTime.format(DateTimeFormatter.ofPattern("hh:mm a"))));
        final OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.screenContent;
        if (orionOneClickPaymentScreenContent != null) {
            this.timerHelper.getTimerLiveData().observeForever(new OrionOneClickViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.u
                public final Object invoke(Object obj) {
                    return OrionOneClickViewModel.init$lambda$3$0(this.a, timerAnalyticsBundle, orionOneClickPaymentScreenContent, paymentConfig, (OrionOneClickTimer.TimerState) obj);
                }
            }));
            LocalDateTime basketExpiryDateTime = paymentConfig.getOrderInformation().getBasketExpiryDateTime();
            if (basketExpiryDateTime == null) {
                basketExpiryDateTime = TimeExtensionsKt.toLocalDateTime(this.time).plusSeconds(orionOneClickPaymentScreenContent.getOneClickGeniePlusExpiry());
            }
            Intrinsics.checkNotNull(basketExpiryDateTime);
            this.timerJob = launchTimer(basketExpiryDateTime, orionOneClickPaymentScreenContent.getSecondsBeforeExpiryToShowWarning());
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionOneClickViewModel$init$2$2(this, orionOneClickPaymentScreenContent, paymentConfig, null), 3, (Object) null);
            return;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong.";
        }
        this._screenState.setValue(new ScreenState.ContentError(new TextWithAccessibility(loadingScreenErrorTitle, (String) null, 2, (DefaultConstructorMarker) null)));
    }

    public final void onClose() {
        this.analyticsHelper.trackCloseAction();
        deleteBasket();
    }

    public final void onPaymentBtnEvent(@NotNull final OrionPaymentBtnFeedViewModel.PaymentBtnEvent paymentEvent) {
        Intrinsics.checkNotNullParameter(paymentEvent, "paymentEvent");
        if (paymentEvent instanceof OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessed) {
            paymentSuccessful(((OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessed) paymentEvent).getCards());
            return;
        }
        if (paymentEvent instanceof OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure) {
            processFailureType(((OrionPaymentBtnFeedViewModel.PaymentBtnEvent.CardsProcessingFailure) paymentEvent).getFailureType());
            return;
        }
        if (!(paymentEvent instanceof OrionPaymentBtnFeedViewModel.PaymentBtnEvent.GuestReadyToPay)) {
            if (Intrinsics.areEqual(paymentEvent, OrionPaymentBtnFeedViewModel.PaymentBtnEvent.InvalidCards.INSTANCE) || Intrinsics.areEqual(paymentEvent, OrionPaymentBtnFeedViewModel.PaymentBtnEvent.NoCardsOnFile.INSTANCE)) {
                return;
            }
            if (paymentEvent instanceof OrionPaymentBtnFeedViewModel.PaymentBtnEvent.ReadyToProcessCards) {
                cardsReadyToProcess(((OrionPaymentBtnFeedViewModel.PaymentBtnEvent.ReadyToProcessCards) paymentEvent).getCards());
                return;
            } else {
                if (Intrinsics.areEqual(paymentEvent, OrionPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoaded.INSTANCE)) {
                    return;
                }
                if (!(paymentEvent instanceof OrionPaymentBtnFeedViewModel.PaymentBtnEvent.SessionLoadingError)) {
                    throw new NoWhenBranchMatchedException();
                }
                emitGeneralError();
                return;
            }
        }
        f2 f2Var = this.timerJob;
        Location location = null;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper = this.analyticsHelper;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentConfiguration;
        if (paymentSheetConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration = null;
        }
        List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough = paymentSheetConfiguration.getAnalyticsPassThrough();
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = this.paymentConfiguration;
        if (paymentSheetConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            paymentSheetConfiguration2 = null;
        }
        orionPaymentCheckoutAnalyticsHelper.trackPurchaseWithCardOnFileAction(analyticsPassThrough, paymentSheetConfiguration2.getOrderInformation().getTotal().getRawValue());
        try {
            Location location2 = this.location;
            if (location2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
                location2 = null;
            }
            if (location2 != Location.ONTARIO) {
                processPayment(((OrionPaymentBtnFeedViewModel.PaymentBtnEvent.GuestReadyToPay) paymentEvent).getCard());
                return;
            }
            OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper2 = this.analyticsHelper;
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = this.paymentConfiguration;
            if (paymentSheetConfiguration3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration3 = null;
            }
            List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough2 = paymentSheetConfiguration3.getAnalyticsPassThrough();
            OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration4 = this.paymentConfiguration;
            if (paymentSheetConfiguration4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                paymentSheetConfiguration4 = null;
            }
            orionPaymentCheckoutAnalyticsHelper2.trackTermsAndConditionsScreenLoadedState(true, analyticsPassThrough2, paymentSheetConfiguration4.getOrderInformation().getTotal().getRawValue());
            r0<ScreenState> r0Var = this._screenState;
            Location location3 = this.location;
            if (location3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
            } else {
                location = location3;
            }
            r0Var.setValue(new ScreenState.TermsAndConditions(location, new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.x
                public final Object invoke() {
                    return OrionOneClickViewModel.onPaymentBtnEvent$lambda$0(this.a, paymentEvent);
                }
            }));
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }
}
