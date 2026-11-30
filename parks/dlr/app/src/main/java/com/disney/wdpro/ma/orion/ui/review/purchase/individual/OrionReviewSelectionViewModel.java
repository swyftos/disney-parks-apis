package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.BasketNotFoundException;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OfferNotFoundException;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionGuestsExtensions;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.change.OrionChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionUiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionOfferAnalyticsExtensions;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.navigation.OrionTimerExpiredNavOutputs;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.collections.SetsKt;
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
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002Ô\u0001BÏ\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J \u00109\u001a\u0012\u0012\u0004\u0012\u00020\u001307j\b\u0012\u0004\u0012\u00020\u0013`8H\u0082@¢\u0006\u0004\b9\u0010:J\u0018\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b=\u0010>J%\u0010B\u001a\u00020<2\u0006\u0010;\u001a\u00020\u00132\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bM\u0010NJ\u001d\u0010R\u001a\u00020<2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0002¢\u0006\u0004\bR\u0010SJ=\u0010W\u001a\u00020<*\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0O0Tj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0O`V2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0002¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020<2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0002¢\u0006\u0004\bY\u0010SJ\u000f\u0010Z\u001a\u00020GH\u0002¢\u0006\u0004\bZ\u0010IJ+\u0010`\u001a\u00020<2\n\u0010]\u001a\u00060[j\u0002`\\2\u0006\u0010;\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020LH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020<H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020G2\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ\u0018\u0010l\u001a\u00020G2\u0006\u0010k\u001a\u00020jH\u0082@¢\u0006\u0004\bl\u0010mJ\u0018\u0010n\u001a\u00020G2\u0006\u0010k\u001a\u00020jH\u0082@¢\u0006\u0004\bn\u0010mJ\u001b\u0010p\u001a\u00020G2\n\u0010o\u001a\u00060[j\u0002`\\H\u0002¢\u0006\u0004\bp\u0010qJ)\u0010v\u001a\u00020G2\u0006\u0010r\u001a\u00020j2\b\u0010s\u001a\u0004\u0018\u00010j2\u0006\u0010u\u001a\u00020tH\u0002¢\u0006\u0004\bv\u0010wJ*\u0010z\u001a\u00020G2\u0006\u0010r\u001a\u00020j2\b\u0010s\u001a\u0004\u0018\u00010j2\u0006\u0010y\u001a\u00020xH\u0082@¢\u0006\u0004\bz\u0010{J\u0013\u0010~\u001a\u00020}*\u00020|H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020GH\u0002¢\u0006\u0005\b\u0080\u0001\u0010IJ\u001b\u0010\u0082\u0001\u001a\u00020G2\u0007\u0010\u0081\u0001\u001a\u00020^H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020GH\u0002¢\u0006\u0005\b\u0084\u0001\u0010IJ\u0011\u0010\u0085\u0001\u001a\u00020GH\u0002¢\u0006\u0005\b\u0085\u0001\u0010IJ\u0097\u0001\u0010\u0093\u0001\u001a\u00020G2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020@0?2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020@0?2\u0007\u0010\u0088\u0001\u001a\u00020j2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0007\u0010\u008b\u0001\u001a\u00020j2\u0007\u0010\u008c\u0001\u001a\u00020|2\b\u0010s\u001a\u0004\u0018\u00010j2\u0007\u0010\u008d\u0001\u001a\u00020j2\u0007\u0010\u008e\u0001\u001a\u00020j2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010j2\u0007\u0010\u0090\u0001\u001a\u00020^2\u0007\u0010\u0091\u0001\u001a\u00020^2\u0007\u0010\u0092\u0001\u001a\u00020^¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020L¢\u0006\u0005\b\u0095\u0001\u0010cJ\u000f\u0010\u0096\u0001\u001a\u00020G¢\u0006\u0005\b\u0096\u0001\u0010IJ\u001f\u0010\u0098\u0001\u001a\u00020G2\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020@0?¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020G¢\u0006\u0005\b\u009a\u0001\u0010IJ \u0010\u009d\u0001\u001a\u00020G2\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020G0\u009b\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u009f\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010 \u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010¡\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¢\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010£\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010¤\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¥\u0001R\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010¦\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010§\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010¨\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010©\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010ª\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010«\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010¬\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u00ad\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010®\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010¯\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010°\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010±\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010²\u0001R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010³\u0001R\u0015\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010´\u0001R\u0015\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010µ\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010¶\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020<0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0017\u0010;\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b;\u0010º\u0001R\u0019\u0010\u0088\u0001\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010»\u0001R\u001f\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bA\u0010½\u0001R\u001a\u0010¾\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010\u008b\u0001\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010»\u0001R\u0019\u0010\u008c\u0001\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010À\u0001R\u0019\u0010\u008d\u0001\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010»\u0001R\u0019\u0010\u008e\u0001\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010»\u0001R\u0019\u0010\u008f\u0001\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010»\u0001R\u0019\u0010s\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bs\u0010»\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R!\u0010Ã\u0001\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Å\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ç\u0001\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010É\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Æ\u0001R\u0019\u0010\u0090\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010Æ\u0001R\u0019\u0010\u0091\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010Æ\u0001R\u0019\u0010\u0092\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010Æ\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Î\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001b\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020<0Ð\u00018F¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ò\u0001¨\u0006Õ\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionOfferAnalyticsExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", ServicesConstants.URL_PARAM_DESTINATION, "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "offerRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepository;", "orderInformationRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "planRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "orionBasketCommerceMapper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionReviewAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "legalDetailsScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "changePartyScreenNavigator", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "searchDataFactory", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "getOneClickEligibility", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "getGuestAuthToken", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "isOneClickEnabledForConfig", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "loginNavigator", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "orionGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/navigation/OrionTimerExpiredNavOutputs;", "orionTimerExpiredNavOutputs", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionReviewAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/navigation/OrionTimerExpiredNavOutputs;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "createOfferForSelectedGuests", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "getAllGuestsIneligibleUiState", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/Set;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "getPlanContainerState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "", "onContainerStateChange", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "singleOffer", "Lkotlinx/coroutines/f2;", "getPlans", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;)Lkotlinx/coroutines/f2;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "offerViewTypes", "showPlansLoader", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "handlePlanSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result$Success;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "handlePlanFailure", "retryPlansCall", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "offerResult", "", "isPrimaryIncluded", "showOfferNotFound", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Z)Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "retryOfferCreation", "()Lkotlinx/coroutines/f2;", "showUnableToDisplay", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "action", "retryProceedingToPayment", "(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", "", ServicesConstants.OFFER_ID, "continueWithUCFlow", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "continueWithOneClickFlow", "failure", "handleCreateBasketOrOrderFailure", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;)V", "originUrl", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "data", "emitOneClickState", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "basket", "emitCommerceState", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/LocalTime;", "Ljava/time/LocalDateTime;", "toLocalDateTimeToday", "(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;", "onSeeImportantDetailsClicked", "isExpanded", "onPartyContainerChange", "(Z)V", "onChangePartyCtaClicked", "onStartOverClicked", "eligibleParty", "ineligibleParty", "activeGuestId", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "productId", "availTimeSelected", "attractionName", "parkName", "parkId", "canChangeParty", "oneClickPurchaseEnabled", "useAdmissionTypeIcons", "initFlow", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "deleteOffer", "proceedToPayment", "changedParty", "onPartyChanged", "(Ljava/util/Set;)V", "refreshOffer", "Lkotlin/Function0;", "customActionHandler", "onPaymentCancelled", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionReviewAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/navigation/OrionTimerExpiredNavOutputs;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "Ljava/lang/String;", "eligibleGuests", "Ljava/util/Set;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "Ljava/time/LocalTime;", "offer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "createdOfferViewTypes", "Ljava/util/List;", "hasExpandedPlansBefore", "Z", "planContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "isOnboarded", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "oneClickAnalyticsPassThrough", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "Ljava/time/LocalDate;", "validOnDate", "Ljava/time/LocalDate;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n1#2:848\n1563#3:849\n1634#3,3:850\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel\n*L\n790#1:849\n790#1:850,3\n*E\n"})
public final class OrionReviewSelectionViewModel extends r1 implements OrionOfferAnalyticsExtensions, OrionGuestsExtensions {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;
    private String activeGuestId;

    @NotNull
    private final OrionReviewAnalyticsHelper analyticsHelper;
    private String attractionName;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private LocalTime availTimeSelected;
    private boolean canChangeParty;

    @NotNull
    private final OrionChangePartyScreenNavigator changePartyScreenNavigator;

    @Nullable
    private String completionDeepLink;

    @NotNull
    private final OrionScreenContentRepository<OrionReviewOrderScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;

    @Nullable
    private List<? extends MADiffUtilAdapterItem> createdOfferViewTypes;

    @NotNull
    private final OrionDestination destination;
    private Set<OrionGuestModel> eligibleGuests;
    private OrionFacilityInfo facilityInfo;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionPaymentGetGuestAuthTokenUseCase getGuestAuthToken;

    @NotNull
    private final OrionPaymentGetOneClickEligibilityUseCase getOneClickEligibility;
    private boolean hasExpandedPlansBefore;
    private Set<OrionGuestModel> ineligibleGuests;
    private boolean isOnboarded;

    @NotNull
    private final OrionIsOneClickEnabledForConfigUseCase isOneClickEnabledForConfig;

    @NotNull
    private final OrionLegalDetailsScreenNavigator legalDetailsScreenNavigator;

    @NotNull
    private final MALoginNavigator loginNavigator;

    @Nullable
    private OrionOffer.OrionSinglePurchaseOffer offer;

    @NotNull
    private final OrionOfferRepository offerRepository;

    @Nullable
    private OrionOneClickAnalyticsPassThrough oneClickAnalyticsPassThrough;
    private boolean oneClickPurchaseEnabled;

    @NotNull
    private final OrionOrderInformationRepository orderInformationRepository;

    @NotNull
    private final OrionBasketCommerceMapper orionBasketCommerceMapper;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final OrionDomainGuestModelToUiGuestModelMapper orionGuestModelMapper;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final OrionTimerExpiredNavOutputs orionTimerExpiredNavOutputs;
    private String parkId;
    private String parkName;

    @NotNull
    private MAReviewSelectionExpandedPlansListView.ContainerState planContainerState;

    @NotNull
    private final OrionPlanRepository planRepository;
    private String productId;
    private OrionReviewOrderScreenContent screenContent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final MAAnalyticsSearchDataFactory searchDataFactory;

    @NotNull
    private final x time;
    private boolean useAdmissionTypeIcons;

    @NotNull
    private final LocalDate validOnDate;

    @NotNull
    private final OrionReviewSelectionViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "", "<init>", "()V", "Loading", "BannerDismissal", "Error", "ScreenContentRetrieved", "UnableToDisplay", "OfferFound", "PlanStateUpdated", "AllGuestsIneligible", "OfferNotAvailable", "OrderCreated", "ShowErrorDialog", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsIneligible extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsIneligible(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsIneligible copy$default(AllGuestsIneligible allGuestsIneligible, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsIneligible.items;
                }
                return allGuestsIneligible.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final AllGuestsIneligible copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new AllGuestsIneligible(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AllGuestsIneligible) && Intrinsics.areEqual(this.items, ((AllGuestsIneligible) other).items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllGuestsIneligible(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BannerDismissal extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final BannerDismissal INSTANCE = new BannerDismissal();

            private BannerDismissal() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferFound extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFound(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFound copy$default(OfferFound offerFound, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = offerFound.items;
                }
                return offerFound.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final OfferFound copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new OfferFound(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OfferFound) && Intrinsics.areEqual(this.items, ((OfferFound) other).items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferFound(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferNotAvailable extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferNotAvailable(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.title = textWithAccessibility;
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferNotAvailable copy$default(OfferNotAvailable offerNotAvailable, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = offerNotAvailable.title;
                }
                if ((i & 2) != 0) {
                    list = offerNotAvailable.items;
                }
                return offerNotAvailable.copy(textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            public final OfferNotAvailable copy(@NotNull TextWithAccessibility title, @NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new OfferNotAvailable(title, items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferNotAvailable)) {
                    return false;
                }
                OfferNotAvailable offerNotAvailable = (OfferNotAvailable) other;
                return Intrinsics.areEqual(this.title, offerNotAvailable.title) && Intrinsics.areEqual(this.items, offerNotAvailable.items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferNotAvailable(title=" + this.title + ", items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "<init>", "()V", "CommerceOrderCreated", "OneClickOrderCreated", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated$CommerceOrderCreated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated$OneClickOrderCreated;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class OrderCreated extends UiState {
            public static final int $stable = 0;

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated$CommerceOrderCreated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated;", "basketJson", "", "<init>", "(Ljava/lang/String;)V", "getBasketJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class CommerceOrderCreated extends OrderCreated {
                public static final int $stable = 0;

                @NotNull
                private final String basketJson;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public CommerceOrderCreated(@NotNull String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "basketJson");
                    this.basketJson = str;
                }

                public static /* synthetic */ CommerceOrderCreated copy$default(CommerceOrderCreated commerceOrderCreated, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = commerceOrderCreated.basketJson;
                    }
                    return commerceOrderCreated.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getBasketJson() {
                    return this.basketJson;
                }

                @NotNull
                public final CommerceOrderCreated copy(@NotNull String basketJson) {
                    Intrinsics.checkNotNullParameter(basketJson, "basketJson");
                    return new CommerceOrderCreated(basketJson);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof CommerceOrderCreated) && Intrinsics.areEqual(this.basketJson, ((CommerceOrderCreated) other).basketJson);
                }

                @NotNull
                public final String getBasketJson() {
                    return this.basketJson;
                }

                public int hashCode() {
                    return this.basketJson.hashCode();
                }

                @NotNull
                public String toString() {
                    return "CommerceOrderCreated(basketJson=" + this.basketJson + ")";
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JK\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated$OneClickOrderCreated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$OrderCreated;", "originDeeplink", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "analyticsPassThrough", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;)V", "getOriginDeeplink", "()Ljava/lang/String;", "getCompletionDeepLink", "getOrderInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "getAnalyticsPassThrough", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "getReviewPassThrough", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class OneClickOrderCreated extends OrderCreated {
                public static final int $stable = 8;

                @Nullable
                private final OrionOneClickAnalyticsPassThrough analyticsPassThrough;

                @Nullable
                private final String completionDeepLink;

                @Nullable
                private final OrionPaymentFacilityInfo facilityInfo;

                @NotNull
                private final OrionOrderInformation orderInformation;

                @NotNull
                private final String originDeeplink;

                @NotNull
                private final OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewPassThrough;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public OneClickOrderCreated(@NotNull String str, @Nullable String str2, @NotNull OrionOrderInformation orionOrderInformation, @Nullable OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, @NotNull OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData, @Nullable OrionPaymentFacilityInfo orionPaymentFacilityInfo) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "originDeeplink");
                    Intrinsics.checkNotNullParameter(orionOrderInformation, "orderInformation");
                    Intrinsics.checkNotNullParameter(reviewSelectionPassThroughData, "reviewPassThrough");
                    this.originDeeplink = str;
                    this.completionDeepLink = str2;
                    this.orderInformation = orionOrderInformation;
                    this.analyticsPassThrough = orionOneClickAnalyticsPassThrough;
                    this.reviewPassThrough = reviewSelectionPassThroughData;
                    this.facilityInfo = orionPaymentFacilityInfo;
                }

                public static /* synthetic */ OneClickOrderCreated copy$default(OneClickOrderCreated oneClickOrderCreated, String str, String str2, OrionOrderInformation orionOrderInformation, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData, OrionPaymentFacilityInfo orionPaymentFacilityInfo, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = oneClickOrderCreated.originDeeplink;
                    }
                    if ((i & 2) != 0) {
                        str2 = oneClickOrderCreated.completionDeepLink;
                    }
                    if ((i & 4) != 0) {
                        orionOrderInformation = oneClickOrderCreated.orderInformation;
                    }
                    if ((i & 8) != 0) {
                        orionOneClickAnalyticsPassThrough = oneClickOrderCreated.analyticsPassThrough;
                    }
                    if ((i & 16) != 0) {
                        reviewSelectionPassThroughData = oneClickOrderCreated.reviewPassThrough;
                    }
                    if ((i & 32) != 0) {
                        orionPaymentFacilityInfo = oneClickOrderCreated.facilityInfo;
                    }
                    OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData2 = reviewSelectionPassThroughData;
                    OrionPaymentFacilityInfo orionPaymentFacilityInfo2 = orionPaymentFacilityInfo;
                    return oneClickOrderCreated.copy(str, str2, orionOrderInformation, orionOneClickAnalyticsPassThrough, reviewSelectionPassThroughData2, orionPaymentFacilityInfo2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getOriginDeeplink() {
                    return this.originDeeplink;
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

                @Nullable
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
                    return this.analyticsPassThrough;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData getReviewPassThrough() {
                    return this.reviewPassThrough;
                }

                @Nullable
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final OrionPaymentFacilityInfo getFacilityInfo() {
                    return this.facilityInfo;
                }

                @NotNull
                public final OneClickOrderCreated copy(@NotNull String originDeeplink, @Nullable String completionDeepLink, @NotNull OrionOrderInformation orderInformation, @Nullable OrionOneClickAnalyticsPassThrough analyticsPassThrough, @NotNull OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewPassThrough, @Nullable OrionPaymentFacilityInfo facilityInfo) {
                    Intrinsics.checkNotNullParameter(originDeeplink, "originDeeplink");
                    Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
                    Intrinsics.checkNotNullParameter(reviewPassThrough, "reviewPassThrough");
                    return new OneClickOrderCreated(originDeeplink, completionDeepLink, orderInformation, analyticsPassThrough, reviewPassThrough, facilityInfo);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof OneClickOrderCreated)) {
                        return false;
                    }
                    OneClickOrderCreated oneClickOrderCreated = (OneClickOrderCreated) other;
                    return Intrinsics.areEqual(this.originDeeplink, oneClickOrderCreated.originDeeplink) && Intrinsics.areEqual(this.completionDeepLink, oneClickOrderCreated.completionDeepLink) && Intrinsics.areEqual(this.orderInformation, oneClickOrderCreated.orderInformation) && Intrinsics.areEqual(this.analyticsPassThrough, oneClickOrderCreated.analyticsPassThrough) && Intrinsics.areEqual(this.reviewPassThrough, oneClickOrderCreated.reviewPassThrough) && Intrinsics.areEqual(this.facilityInfo, oneClickOrderCreated.facilityInfo);
                }

                @Nullable
                public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
                    return this.analyticsPassThrough;
                }

                @Nullable
                public final String getCompletionDeepLink() {
                    return this.completionDeepLink;
                }

                @Nullable
                public final OrionPaymentFacilityInfo getFacilityInfo() {
                    return this.facilityInfo;
                }

                @NotNull
                public final OrionOrderInformation getOrderInformation() {
                    return this.orderInformation;
                }

                @NotNull
                public final String getOriginDeeplink() {
                    return this.originDeeplink;
                }

                @NotNull
                public final OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData getReviewPassThrough() {
                    return this.reviewPassThrough;
                }

                public int hashCode() {
                    int iHashCode = this.originDeeplink.hashCode() * 31;
                    String str = this.completionDeepLink;
                    int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.orderInformation.hashCode()) * 31;
                    OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = this.analyticsPassThrough;
                    int iHashCode3 = (((iHashCode2 + (orionOneClickAnalyticsPassThrough == null ? 0 : orionOneClickAnalyticsPassThrough.hashCode())) * 31) + this.reviewPassThrough.hashCode()) * 31;
                    OrionPaymentFacilityInfo orionPaymentFacilityInfo = this.facilityInfo;
                    return iHashCode3 + (orionPaymentFacilityInfo != null ? orionPaymentFacilityInfo.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "OneClickOrderCreated(originDeeplink=" + this.originDeeplink + ", completionDeepLink=" + this.completionDeepLink + ", orderInformation=" + this.orderInformation + ", analyticsPassThrough=" + this.analyticsPassThrough + ", reviewPassThrough=" + this.reviewPassThrough + ", facilityInfo=" + this.facilityInfo + ")";
                }
            }

            public /* synthetic */ OrderCreated(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private OrderCreated() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlanStateUpdated extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlanStateUpdated(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PlanStateUpdated copy$default(PlanStateUpdated planStateUpdated, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = planStateUpdated.items;
                }
                return planStateUpdated.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final PlanStateUpdated copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new PlanStateUpdated(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PlanStateUpdated) && Intrinsics.areEqual(this.items, ((PlanStateUpdated) other).items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlanStateUpdated(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility cta;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
                this.title = textWithAccessibility;
                this.cta = textWithAccessibility2;
            }

            public static /* synthetic */ ScreenContentRetrieved copy$default(ScreenContentRetrieved screenContentRetrieved, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentRetrieved.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentRetrieved.cta;
                }
                return screenContentRetrieved.copy(textWithAccessibility, textWithAccessibility2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final ScreenContentRetrieved copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility cta) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(cta, "cta");
                return new ScreenContentRetrieved(title, cta);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentRetrieved)) {
                    return false;
                }
                ScreenContentRetrieved screenContentRetrieved = (ScreenContentRetrieved) other;
                return Intrinsics.areEqual(this.title, screenContentRetrieved.title) && Intrinsics.areEqual(this.cta, screenContentRetrieved.cta);
            }

            @NotNull
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.cta.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentRetrieved(title=" + this.title + ", cta=" + this.cta + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "dialogContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "buttonAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lkotlin/jvm/functions/Function0;)V", "getDialogContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getButtonAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ShowErrorDialog extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> buttonAction;

            @NotNull
            private final OrionReviewOrderContent.OrionOfferNotAvailableDialog dialogContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowErrorDialog(@NotNull OrionReviewOrderContent.OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionOfferNotAvailableDialog, "dialogContent");
                Intrinsics.checkNotNullParameter(function0, "buttonAction");
                this.dialogContent = orionOfferNotAvailableDialog;
                this.buttonAction = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowErrorDialog copy$default(ShowErrorDialog showErrorDialog, OrionReviewOrderContent.OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionOfferNotAvailableDialog = showErrorDialog.dialogContent;
                }
                if ((i & 2) != 0) {
                    function0 = showErrorDialog.buttonAction;
                }
                return showErrorDialog.copy(orionOfferNotAvailableDialog, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderContent.OrionOfferNotAvailableDialog getDialogContent() {
                return this.dialogContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.buttonAction;
            }

            @NotNull
            public final ShowErrorDialog copy(@NotNull OrionReviewOrderContent.OrionOfferNotAvailableDialog dialogContent, @NotNull Function0<Unit> buttonAction) {
                Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
                Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
                return new ShowErrorDialog(dialogContent, buttonAction);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowErrorDialog)) {
                    return false;
                }
                ShowErrorDialog showErrorDialog = (ShowErrorDialog) other;
                return Intrinsics.areEqual(this.dialogContent, showErrorDialog.dialogContent) && Intrinsics.areEqual(this.buttonAction, showErrorDialog.buttonAction);
            }

            @NotNull
            public final Function0<Unit> getButtonAction() {
                return this.buttonAction;
            }

            @NotNull
            public final OrionReviewOrderContent.OrionOfferNotAvailableDialog getDialogContent() {
                return this.dialogContent;
            }

            public int hashCode() {
                return (this.dialogContent.hashCode() * 31) + this.buttonAction.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowErrorDialog(dialogContent=" + this.dialogContent + ", buttonAction=" + this.buttonAction + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final OrionErrors errorType;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, @NotNull Throwable th, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "errorType");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.errorType = orionErrors;
                this.throwable = th;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, Throwable th, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    th = error.throwable;
                }
                if ((i & 4) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(orionErrors, th, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @Nullable
            public final Function1<BannerAction, Unit> component3() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors errorType, @NotNull Throwable throwable, @Nullable Function1<? super BannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Error(errorType, throwable, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((this.errorType.hashCode() * 31) + this.throwable.hashCode()) * 31;
                Function1<BannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", throwable=" + this.throwable + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, Throwable th, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, th, (i & 4) != 0 ? null : function1);
            }
        }

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getItems", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplay extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final OrionErrors errorType;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplay(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull OrionErrors orionErrors, @NotNull Throwable th, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(orionErrors, "errorType");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.items = list;
                this.errorType = orionErrors;
                this.throwable = th;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UnableToDisplay copy$default(UnableToDisplay unableToDisplay, List list, OrionErrors orionErrors, Throwable th, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = unableToDisplay.items;
                }
                if ((i & 2) != 0) {
                    orionErrors = unableToDisplay.errorType;
                }
                if ((i & 4) != 0) {
                    th = unableToDisplay.throwable;
                }
                if ((i & 8) != 0) {
                    function1 = unableToDisplay.bannerActionListener;
                }
                return unableToDisplay.copy(list, orionErrors, th, function1);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @Nullable
            public final Function1<BannerAction, Unit> component4() {
                return this.bannerActionListener;
            }

            @NotNull
            public final UnableToDisplay copy(@NotNull List<? extends MADiffUtilAdapterItem> items, @NotNull OrionErrors errorType, @NotNull Throwable throwable, @Nullable Function1<? super BannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new UnableToDisplay(items, errorType, throwable, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnableToDisplay)) {
                    return false;
                }
                UnableToDisplay unableToDisplay = (UnableToDisplay) other;
                return Intrinsics.areEqual(this.items, unableToDisplay.items) && Intrinsics.areEqual(this.errorType, unableToDisplay.errorType) && Intrinsics.areEqual(this.throwable, unableToDisplay.throwable) && Intrinsics.areEqual(this.bannerActionListener, unableToDisplay.bannerActionListener);
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((((this.items.hashCode() * 31) + this.errorType.hashCode()) * 31) + this.throwable.hashCode()) * 31;
                Function1<BannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "UnableToDisplay(items=" + this.items + ", errorType=" + this.errorType + ", throwable=" + this.throwable + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ UnableToDisplay(List list, OrionErrors orionErrors, Throwable th, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, orionErrors, th, (i & 8) != 0 ? null : function1);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MAReviewSelectionExpandedPlansListView.ContainerState.values().length];
            try {
                iArr[MAReviewSelectionExpandedPlansListView.ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAReviewSelectionExpandedPlansListView.ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrionDestination.values().length];
            try {
                iArr2[OrionDestination.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$continueWithOneClickFlow$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel", f = "OrionReviewSelectionViewModel.kt", i = {0, 1, 1, 1}, l = {628, 640}, m = "continueWithOneClickFlow", n = {ServicesConstants.OFFER_ID, ServicesConstants.OFFER_ID, "result", "originUrl"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionReviewSelectionViewModel.this.continueWithOneClickFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$continueWithUCFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel", f = "OrionReviewSelectionViewModel.kt", i = {0, 1, 1, 1}, l = {609, 620}, m = "continueWithUCFlow", n = {ServicesConstants.OFFER_ID, ServicesConstants.OFFER_ID, "result", "originUrl"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
    static final class C01811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01811(Continuation<? super C01811> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionReviewSelectionViewModel.this.continueWithUCFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$createOfferForSelectedGuests$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$createOfferForSelectedGuests$2", f = "OrionReviewSelectionViewModel.kt", i = {1}, l = {252, 260}, m = "invokeSuspend", n = {"parkId"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionReviewSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$createOfferForSelectedGuests$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n1563#2:848\n1634#2,3:849\n1563#2:852\n1634#2,3:853\n1563#2:856\n1634#2,3:857\n1761#2,3:860\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$createOfferForSelectedGuests$2\n*L\n262#1:848\n262#1:849,3\n279#1:852\n279#1:853,3\n282#1:856\n282#1:857,3\n348#1:860,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ OrionReviewOrderScreenContent $screenContent;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OrionReviewOrderScreenContent orionReviewOrderScreenContent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$screenContent = orionReviewOrderScreenContent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new AnonymousClass2(this.$screenContent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
        
            if (r0 == r11) goto L55;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object mAThemeParkFromFacilityId;
            String oneSourceId;
            Object objCreateOffer;
            Set set;
            Set set2;
            OrionFacilityInfo orionFacilityInfo;
            String str;
            String str2;
            String str3;
            Set<OrionGuestModel> set3;
            OrionFacilityInfo orionFacilityInfo2;
            String str4;
            Set<OrionGuestModel> set4;
            OrionFacilityInfo orionFacilityInfo3;
            OrionReviewSelectionViewModel orionReviewSelectionViewModel;
            String searchWindow;
            TextWithAccessibility text;
            OrionReviewSelectionViewModel orionReviewSelectionViewModel2;
            String searchWindow2;
            LocalTime startTime;
            String str5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAFacilityRepository mAFacilityRepository = OrionReviewSelectionViewModel.this.facilityRepository;
                OrionFacilityInfo orionFacilityInfo4 = OrionReviewSelectionViewModel.this.facilityInfo;
                if (orionFacilityInfo4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo4 = null;
                }
                String dbId = orionFacilityInfo4.getDbId();
                this.label = 1;
                mAThemeParkFromFacilityId = mAFacilityRepository.getMAThemeParkFromFacilityId(dbId, this);
                if (mAThemeParkFromFacilityId != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                mAThemeParkFromFacilityId = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str6 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                oneSourceId = str6;
                objCreateOffer = obj;
            }
            Result.Success success = (Result) objCreateOffer;
            boolean z = false;
            if (!(success instanceof Result.Success)) {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionReviewSelectionViewModel orionReviewSelectionViewModel3 = OrionReviewSelectionViewModel.this;
                Result.Failure failure = (Result.Failure) success;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.$screenContent;
                Object obj3 = orionReviewSelectionViewModel3.eligibleGuests;
                if (obj3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                } else {
                    obj2 = obj3;
                }
                Iterable iterable = (Iterable) obj2;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((OrionGuestModel) it.next()).isAccountHolder()) {
                            z = true;
                            break;
                        }
                    }
                }
                return orionReviewSelectionViewModel3.showOfferNotFound(failure, orionReviewOrderScreenContent, z);
            }
            Object data = success.getData();
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = data instanceof OrionOffer.OrionSinglePurchaseOffer ? (OrionOffer.OrionSinglePurchaseOffer) data : null;
            if (orionSinglePurchaseOffer == null) {
                return new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
            }
            OrionReviewSelectionViewModel.this.offer = orionSinglePurchaseOffer;
            OrionReviewSelectionViewModel orionReviewSelectionViewModel4 = OrionReviewSelectionViewModel.this;
            Set eligibleParty = orionSinglePurchaseOffer.getEligibleParty();
            OrionReviewSelectionViewModel orionReviewSelectionViewModel5 = OrionReviewSelectionViewModel.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleParty, 10));
            Iterator it2 = eligibleParty.iterator();
            while (it2.hasNext()) {
                arrayList.add(orionReviewSelectionViewModel5.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
            }
            orionReviewSelectionViewModel4.eligibleGuests = CollectionsKt.toSet(arrayList);
            OrionReviewSelectionViewModel orionReviewSelectionViewModel6 = OrionReviewSelectionViewModel.this;
            Set ineligibleParty = orionSinglePurchaseOffer.getIneligibleParty();
            OrionReviewSelectionViewModel orionReviewSelectionViewModel7 = OrionReviewSelectionViewModel.this;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleParty, 10));
            Iterator it3 = ineligibleParty.iterator();
            while (it3.hasNext()) {
                arrayList2.add(orionReviewSelectionViewModel7.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it3.next()));
            }
            orionReviewSelectionViewModel6.ineligibleGuests = CollectionsKt.toSet(arrayList2);
            if (orionSinglePurchaseOffer.getEligibleParty().isEmpty()) {
                OrionReviewSelectionViewModel orionReviewSelectionViewModel8 = OrionReviewSelectionViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = this.$screenContent;
                Set set5 = orionReviewSelectionViewModel8.ineligibleGuests;
                if (set5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
                    set5 = null;
                }
                return orionReviewSelectionViewModel8.getAllGuestsIneligibleUiState(orionReviewOrderScreenContent2, set5);
            }
            OrionReviewOrderScreenContent orionReviewOrderScreenContent3 = this.$screenContent;
            LocalDate localDate = OrionReviewSelectionViewModel.this.validOnDate;
            Set set6 = OrionReviewSelectionViewModel.this.eligibleGuests;
            if (set6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                set = null;
            } else {
                set = set6;
            }
            Set set7 = OrionReviewSelectionViewModel.this.ineligibleGuests;
            if (set7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
                set2 = null;
            } else {
                set2 = set7;
            }
            boolean z2 = OrionReviewSelectionViewModel.this.canChangeParty;
            OrionFacilityInfo orionFacilityInfo5 = OrionReviewSelectionViewModel.this.facilityInfo;
            if (orionFacilityInfo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo = null;
            } else {
                orionFacilityInfo = orionFacilityInfo5;
            }
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer2 = orionSinglePurchaseOffer;
            OrionReviewSelectionViewTypeFactory.ScreenState.CreatedOffer createdOffer = new OrionReviewSelectionViewTypeFactory.ScreenState.CreatedOffer(orionReviewOrderScreenContent3, orionSinglePurchaseOffer2, localDate, set, set2, z2, orionFacilityInfo, new OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$1(OrionReviewSelectionViewModel.this), new OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$2(OrionReviewSelectionViewModel.this), new OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$3(OrionReviewSelectionViewModel.this), new OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$4(OrionReviewSelectionViewModel.this), new OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$5(OrionReviewSelectionViewModel.this), OrionReviewSelectionViewModel.this.useAdmissionTypeIcons);
            OrionReviewSelectionViewModel orionReviewSelectionViewModel9 = OrionReviewSelectionViewModel.this;
            orionReviewSelectionViewModel9.oneClickPurchaseEnabled = orionReviewSelectionViewModel9.oneClickPurchaseEnabled && OrionReviewSelectionViewModel.this.isOneClickEnabledForConfig.invoke(orionSinglePurchaseOffer2.getOneClickConfiguration());
            OrionReviewSelectionViewModel orionReviewSelectionViewModel10 = OrionReviewSelectionViewModel.this;
            OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = orionReviewSelectionViewModel10.analyticsHelper;
            String str7 = OrionReviewSelectionViewModel.this.attractionName;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionName");
                str = null;
            } else {
                str = str7;
            }
            String str8 = OrionReviewSelectionViewModel.this.parkName;
            if (str8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkName");
                str2 = null;
            } else {
                str2 = str8;
            }
            OrionGenieOnboarding orionGenieOnboarding = OrionReviewSelectionViewModel.this.orionGenieOnboarding;
            if (oneSourceId == null) {
                oneSourceId = "";
            }
            boolean zIsParkOnboarded = orionGenieOnboarding.isParkOnboarded(oneSourceId);
            String str9 = OrionReviewSelectionViewModel.this.productId;
            if (str9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str3 = null;
            } else {
                str3 = str9;
            }
            Set<OrionGuestModel> set8 = OrionReviewSelectionViewModel.this.eligibleGuests;
            if (set8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                set3 = null;
            } else {
                set3 = set8;
            }
            OrionFacilityInfo orionFacilityInfo6 = OrionReviewSelectionViewModel.this.facilityInfo;
            if (orionFacilityInfo6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo2 = null;
            } else {
                orionFacilityInfo2 = orionFacilityInfo6;
            }
            LocalDate localDate2 = TimeExtensionsKt.toLocalDate(OrionReviewSelectionViewModel.this.time);
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer3 = OrionReviewSelectionViewModel.this.offer;
            String str10 = (orionSinglePurchaseOffer3 == null || (startTime = orionSinglePurchaseOffer3.getStartTime()) == null || (str5 = startTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern())) == null) ? "" : str5;
            OrionOffer orionOffer = OrionReviewSelectionViewModel.this.offer;
            String str11 = (orionOffer == null || (searchWindow2 = (orionReviewSelectionViewModel2 = OrionReviewSelectionViewModel.this).getSearchWindow(orionOffer, TimeExtensionsKt.toLocalDateTime(orionReviewSelectionViewModel2.time))) == null) ? "0" : searchWindow2;
            String str12 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxFloat(orionSinglePurchaseOffer2.getPricePer())}, 1));
            Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer4 = OrionReviewSelectionViewModel.this.offer;
            orionReviewSelectionViewModel10.oneClickAnalyticsPassThrough = orionReviewAnalyticsHelper.trackStateReviewScreenLoad(str, str2, zIsParkOnboarded, str3, localDate2, str10, str11, set3, orionFacilityInfo2, str12, orionSinglePurchaseOffer4 != null ? orionSinglePurchaseOffer4.getStartTime() : null);
            OfferChangeStatusDTO changeStatus = orionSinglePurchaseOffer2.getChangeStatus();
            if (changeStatus == OfferChangeStatusDTO.CHANGED || changeStatus == OfferChangeStatusDTO.PARK_HOPPING) {
                OrionReviewAnalyticsHelper orionReviewAnalyticsHelper2 = OrionReviewSelectionViewModel.this.analyticsHelper;
                String str13 = OrionReviewSelectionViewModel.this.productId;
                if (str13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productId");
                    str4 = null;
                } else {
                    str4 = str13;
                }
                Set<OrionGuestModel> set9 = OrionReviewSelectionViewModel.this.eligibleGuests;
                if (set9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                    set4 = null;
                } else {
                    set4 = set9;
                }
                OrionFacilityInfo orionFacilityInfo7 = OrionReviewSelectionViewModel.this.facilityInfo;
                if (orionFacilityInfo7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo3 = null;
                } else {
                    orionFacilityInfo3 = orionFacilityInfo7;
                }
                OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) this.$screenContent.getOfferTime().getState().get(changeStatus.getValue());
                String strValueOf = String.valueOf((orionTextWithIcon == null || (text = orionTextWithIcon.getText()) == null) ? null : text.getText());
                String str14 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxFloat(orionSinglePurchaseOffer2.getPricePer())}, 1));
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                OrionOffer orionOffer2 = OrionReviewSelectionViewModel.this.offer;
                String str15 = (orionOffer2 == null || (searchWindow = (orionReviewSelectionViewModel = OrionReviewSelectionViewModel.this).getSearchWindow(orionOffer2, TimeExtensionsKt.toLocalDateTime(orionReviewSelectionViewModel.time))) == null) ? "0" : searchWindow;
                LocalDate localDate3 = TimeExtensionsKt.toLocalDate(OrionReviewSelectionViewModel.this.time);
                OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer5 = OrionReviewSelectionViewModel.this.offer;
                LocalTime startTime2 = orionSinglePurchaseOffer5 != null ? orionSinglePurchaseOffer5.getStartTime() : null;
                OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer6 = OrionReviewSelectionViewModel.this.offer;
                orionReviewAnalyticsHelper2.trackStateReviewArrivalTimeChangeMessage(changeStatus, str4, set4, orionFacilityInfo3, strValueOf, str14, str15, localDate3, startTime2, orionSinglePurchaseOffer6 != null ? orionSinglePurchaseOffer6.getStartTime() : null);
            }
            Result.Success successInvoke = OrionReviewSelectionViewModel.this.viewTypeFactory.invoke(createdOffer);
            if (successInvoke instanceof Result.Success) {
                List list = (List) successInvoke.getData();
                OrionReviewSelectionViewModel.this.createdOfferViewTypes = list;
                return new UiState.OfferFound(list);
            }
            if (successInvoke instanceof Result.Failure) {
                return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
            }
            throw new NoWhenBranchMatchedException();
            MAFacility.MAThemePark mAThemePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, OrionReviewSelectionViewModel.this.crashHelper);
            oneSourceId = mAThemePark != null ? mAThemePark.getOneSourceId() : null;
            if (oneSourceId == null) {
                return OrionReviewSelectionViewModel.this.showUnableToDisplay();
            }
            Set set10 = OrionReviewSelectionViewModel.this.eligibleGuests;
            if (set10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                set10 = null;
            }
            if (set10.isEmpty()) {
                OrionReviewSelectionViewModel orionReviewSelectionViewModel11 = OrionReviewSelectionViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent4 = this.$screenContent;
                Set set11 = orionReviewSelectionViewModel11.ineligibleGuests;
                if (set11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
                    set11 = null;
                }
                return orionReviewSelectionViewModel11.getAllGuestsIneligibleUiState(orionReviewOrderScreenContent4, set11);
            }
            OrionOfferRepository orionOfferRepository = OrionReviewSelectionViewModel.this.offerRepository;
            String str16 = OrionReviewSelectionViewModel.this.activeGuestId;
            if (str16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeGuestId");
                str16 = null;
            }
            Set set12 = OrionReviewSelectionViewModel.this.eligibleGuests;
            if (set12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                set12 = null;
            }
            Set set13 = set12;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set13, 10));
            Iterator it4 = set13.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((OrionGuestModel) it4.next()).getGuestId());
            }
            OrionReviewSelectionViewModel orionReviewSelectionViewModel12 = OrionReviewSelectionViewModel.this;
            Set set14 = orionReviewSelectionViewModel12.ineligibleGuests;
            if (set14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
                set14 = null;
            }
            List<IneligibleGuest> listOfIneligibleGuest = orionReviewSelectionViewModel12.toListOfIneligibleGuest(set14);
            OrionFacilityInfo orionFacilityInfo8 = OrionReviewSelectionViewModel.this.facilityInfo;
            if (orionFacilityInfo8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo8 = null;
            }
            String id = orionFacilityInfo8.getId();
            LocalTime localTime = OrionReviewSelectionViewModel.this.availTimeSelected;
            if (localTime == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
                localTime = null;
            }
            String str17 = str16;
            OrionProductType orionProductType = OrionProductType.INDIVIDUAL;
            String str18 = OrionReviewSelectionViewModel.this.productId;
            if (str18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str18 = null;
            }
            this.L$0 = oneSourceId;
            this.label = 2;
            objCreateOffer = orionOfferRepository.createOffer(str17, arrayList3, listOfIneligibleGuest, oneSourceId, id, localTime, orionProductType, false, str18, this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$deleteOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$deleteOffer$1", f = "OrionReviewSelectionViewModel.kt", i = {0, 0}, l = {568}, m = "invokeSuspend", n = {"it", "$i$a$-let-OrionReviewSelectionViewModel$deleteOffer$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C01821 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C01821(Continuation<? super C01821> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01821(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = OrionReviewSelectionViewModel.this.offer;
                if (orionSinglePurchaseOffer != null) {
                    OrionReviewSelectionViewModel orionReviewSelectionViewModel = OrionReviewSelectionViewModel.this;
                    if (orionSinglePurchaseOffer.getStatus() == OfferStatusDTO.ACTIVE) {
                        OrionOfferRepository orionOfferRepository = orionReviewSelectionViewModel.offerRepository;
                        OrionProductType orionProductType = OrionProductType.INDIVIDUAL;
                        String id = orionSinglePurchaseOffer.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(orionSinglePurchaseOffer);
                        this.I$0 = 0;
                        this.label = 1;
                        if (orionOfferRepository.deleteOffer(orionProductType, id, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitCommerceState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel", f = "OrionReviewSelectionViewModel.kt", i = {0, 0, 0}, l = {763}, m = "emitCommerceState", n = {"originUrl", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "basket"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C01831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01831(Continuation<? super C01831> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionReviewSelectionViewModel.this.emitCommerceState(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitOneClickState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitOneClickState$1", f = "OrionReviewSelectionViewModel.kt", i = {1}, l = {693, 695}, m = "invokeSuspend", n = {"authTokenResult"}, s = {"L$0"}, v = 1)
    static final class C01841 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $completionDeepLink;
        final /* synthetic */ OrionOrderInformation $data;
        final /* synthetic */ String $originUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01841(OrionOrderInformation orionOrderInformation, String str, String str2, Continuation<? super C01841> continuation) {
            super(2, continuation);
            this.$data = orionOrderInformation;
            this.$completionDeepLink = str;
            this.$originUrl = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01841(this.$data, this.$completionDeepLink, this.$originUrl, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
        
            if (r1.collect(r4, r9) == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase = OrionReviewSelectionViewModel.this.getGuestAuthToken;
                    this.label = 1;
                    obj = orionPaymentGetGuestAuthTokenUseCase.invoke(this);
                    if (obj == coroutine_suspended) {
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
                Result.Success success = (Result) obj;
                if (success instanceof Result.Success) {
                    zm0.i iVarInvoke = OrionReviewSelectionViewModel.this.getOneClickEligibility.invoke((String) success.getData(), this.$data.getPaymentSession().getClientID());
                    C00081 c00081 = new C00081(OrionReviewSelectionViewModel.this, this.$completionDeepLink, this.$originUrl, this.$data);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 2;
                } else {
                    if (!(success instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OrionReviewSelectionViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
                }
            } catch (Exception e) {
                OrionReviewSelectionViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), e, null, 4, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitOneClickState$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class C00081<T> implements zm0.j {
            final /* synthetic */ String $completionDeepLink;
            final /* synthetic */ OrionOrderInformation $data;
            final /* synthetic */ String $originUrl;
            final /* synthetic */ OrionReviewSelectionViewModel this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitOneClickState$1$1$WhenMappings */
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

            C00081(OrionReviewSelectionViewModel orionReviewSelectionViewModel, String str, String str2, OrionOrderInformation orionOrderInformation) {
                this.this$0 = orionReviewSelectionViewModel;
                this.$completionDeepLink = str;
                this.$originUrl = str2;
                this.$data = orionOrderInformation;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
            
                if (r1.emitCommerceState(r4, r6, r0, r2) == r3) goto L30;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
            
                if (r1 == r3) goto L30;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(OrionPaymentOneClickEligibility orionPaymentOneClickEligibility, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1 orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1;
                String displayPricePer;
                String str;
                String str2;
                String str3;
                OrionFacilityInfo orionFacilityInfo;
                if (continuation instanceof OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1) {
                    orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1 = (OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1) continuation;
                    int i = orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1 = new OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1(this, continuation);
                    }
                } else {
                    orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1 = new OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1(this, continuation);
                }
                Object objB = orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objB);
                    int i3 = WhenMappings.$EnumSwitchMapping$1[orionPaymentOneClickEligibility.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            zm0.i iVarRequestReAuthentication = this.this$0.loginNavigator.requestReAuthentication();
                            orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(orionPaymentOneClickEligibility);
                            orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.label = 1;
                            objB = zm0.k.B(iVarRequestReAuthentication, orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1);
                        } else {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            OrionReviewSelectionViewModel orionReviewSelectionViewModel = this.this$0;
                            String str4 = this.$originUrl;
                            String str5 = this.$completionDeepLink;
                            OrionBasket basket = this.$data.getBasket();
                            orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(orionPaymentOneClickEligibility);
                            orionReviewSelectionViewModel$emitOneClickState$1$1$emit$1.label = 2;
                        }
                        return coroutine_suspended;
                    }
                    LocalDate localDate = this.this$0.validOnDate;
                    OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = this.this$0.offer;
                    if (orionSinglePurchaseOffer == null || (displayPricePer = orionSinglePurchaseOffer.getDisplayPricePer()) == null) {
                        displayPricePer = "";
                    }
                    String str6 = displayPricePer;
                    String str7 = this.this$0.productId;
                    OrionFacilityInfo orionFacilityInfo2 = null;
                    if (str7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productId");
                        str = null;
                    } else {
                        str = str7;
                    }
                    String str8 = this.this$0.attractionName;
                    if (str8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attractionName");
                        str2 = null;
                    } else {
                        str2 = str8;
                    }
                    String str9 = this.this$0.parkName;
                    if (str9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkName");
                        str3 = null;
                    } else {
                        str3 = str9;
                    }
                    OrionFacilityInfo orionFacilityInfo3 = this.this$0.facilityInfo;
                    if (orionFacilityInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                        orionFacilityInfo = null;
                    } else {
                        orionFacilityInfo = orionFacilityInfo3;
                    }
                    OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer2 = this.this$0.offer;
                    LocalTime startTime = orionSinglePurchaseOffer2 != null ? orionSinglePurchaseOffer2.getStartTime() : null;
                    OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer3 = this.this$0.offer;
                    OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct = new OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct(localDate, str6, str, str2, str3, orionFacilityInfo, startTime, orionSinglePurchaseOffer3 != null ? orionSinglePurchaseOffer3.getEndTime() : null);
                    Set set = this.this$0.eligibleGuests;
                    if (set == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                        set = null;
                    }
                    OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData = new OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData(lightningLaneProduct, set, this.$completionDeepLink, this.this$0.oneClickAnalyticsPassThrough);
                    r0 r0Var = this.this$0._state;
                    String str10 = this.$originUrl;
                    String str11 = this.$completionDeepLink;
                    OrionOrderInformation orionOrderInformation = this.$data;
                    OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = this.this$0.oneClickAnalyticsPassThrough;
                    OrionFacilityInfo orionFacilityInfo4 = this.this$0.facilityInfo;
                    if (orionFacilityInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                        orionFacilityInfo4 = null;
                    }
                    String id = orionFacilityInfo4.getId();
                    OrionFacilityInfo orionFacilityInfo5 = this.this$0.facilityInfo;
                    if (orionFacilityInfo5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    } else {
                        orionFacilityInfo2 = orionFacilityInfo5;
                    }
                    r0Var.postValue(new UiState.OrderCreated.OneClickOrderCreated(str10, str11, orionOrderInformation, orionOneClickAnalyticsPassThrough, reviewSelectionPassThroughData, new OrionPaymentFacilityInfo(id, orionFacilityInfo2.getType(), (OrionPaymentFacilityInfo.PreferenceStatus) null, 4, (DefaultConstructorMarker) null)));
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objB);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(objB);
                    if (WhenMappings.$EnumSwitchMapping$0[((MALoginNavigator.LoginResult) objB).ordinal()] == 1) {
                        this.this$0.emitOneClickState(this.$originUrl, this.$completionDeepLink, this.$data);
                    } else {
                        this.this$0._state.setValue(new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null));
                    }
                }
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((OrionPaymentOneClickEligibility) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$fetchScreenContentResult$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$fetchScreenContentResult$2", f = "OrionReviewSelectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01852 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionReviewOrderScreenContent>>, Object> {
        int label;

        C01852(Continuation<? super C01852> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01852(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionReviewSelectionViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionReviewOrderScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$getPlans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$getPlans$1", f = "OrionReviewSelectionViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {424}, m = "invokeSuspend", n = {"$this$launch", "startDateTime", "endDateTime", "offerViewTypes", "plansLoaderState", ServicesConstants.URL_PARAM_SWID, "$i$a$-let-OrionReviewSelectionViewModel$getPlans$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionReviewSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$getPlans$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n1563#2:848\n1634#2,3:849\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$getPlans$1\n*L\n426#1:848\n426#1:849,3\n*E\n"})
    static final class C01861 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionOffer.OrionSinglePurchaseOffer $singleOffer;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        final /* synthetic */ OrionReviewSelectionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01861(OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer, OrionReviewSelectionViewModel orionReviewSelectionViewModel, Continuation<? super C01861> continuation) {
            super(2, continuation);
            this.$singleOffer = orionSinglePurchaseOffer;
            this.this$0 = orionReviewSelectionViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01861 c01861 = new C01861(this.$singleOffer, this.this$0, continuation);
            c01861.L$0 = obj;
            return c01861;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List list;
            r0 r0Var;
            UiState error;
            OrionReviewSelectionViewModel orionReviewSelectionViewModel;
            r0 r0Var2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocalDateTime localDateTimeAtDate = this.$singleOffer.getStartTime().atDate(TimeExtensionsKt.toLocalDate(this.this$0.time));
                LocalDateTime localDateTimeAtDate2 = this.$singleOffer.getEndTime().atDate(TimeExtensionsKt.toLocalDate(this.this$0.time));
                list = this.this$0.createdOfferViewTypes;
                if (list == null) {
                    this.this$0._state.setValue(new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null));
                    return Unit.INSTANCE;
                }
                UiState uiStateShowPlansLoader = this.this$0.showPlansLoader(list);
                if (uiStateShowPlansLoader instanceof UiState.Error) {
                    this.this$0._state.setValue(uiStateShowPlansLoader);
                    return Unit.INSTANCE;
                }
                this.this$0._state.setValue(uiStateShowPlansLoader);
                String userSwid = this.this$0.authenticationManager.getUserSwid();
                if (userSwid != null) {
                    OrionReviewSelectionViewModel orionReviewSelectionViewModel2 = this.this$0;
                    r0Var = orionReviewSelectionViewModel2._state;
                    if (localDateTimeAtDate == null || localDateTimeAtDate2 == null) {
                        error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                    } else {
                        OrionPlanRepository orionPlanRepository = orionReviewSelectionViewModel2.planRepository;
                        Set set = orionReviewSelectionViewModel2.eligibleGuests;
                        if (set == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                            set = null;
                        }
                        Set set2 = set;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
                        }
                        this.L$0 = p0Var;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(localDateTimeAtDate);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(localDateTimeAtDate2);
                        this.L$3 = list;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(uiStateShowPlansLoader);
                        this.L$5 = orionReviewSelectionViewModel2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(userSwid);
                        this.L$7 = r0Var;
                        this.I$0 = 0;
                        this.label = 1;
                        obj = orionPlanRepository.getPlans(userSwid, arrayList, localDateTimeAtDate, localDateTimeAtDate2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        orionReviewSelectionViewModel = orionReviewSelectionViewModel2;
                        r0Var2 = r0Var;
                    }
                    r0Var.setValue(error);
                } else {
                    new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var2 = (r0) this.L$7;
            orionReviewSelectionViewModel = (OrionReviewSelectionViewModel) this.L$5;
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                error = orionReviewSelectionViewModel.handlePlanSuccess(success, list);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = orionReviewSelectionViewModel.handlePlanFailure(list);
            }
            r0Var = r0Var2;
            r0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$handleCreateBasketOrOrderFailure$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<BannerAction, Unit> {
        AnonymousClass4(Object obj) {
            super(1, obj, OrionReviewSelectionViewModel.class, "retryProceedingToPayment", "retryProceedingToPayment(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((BannerAction) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(BannerAction bannerAction) {
            Intrinsics.checkNotNullParameter(bannerAction, "p0");
            ((OrionReviewSelectionViewModel) ((CallableReference) this).receiver).retryProceedingToPayment(bannerAction);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$initFlow$1", f = "OrionReviewSelectionViewModel.kt", i = {1, 1, 1}, l = {223, 228}, m = "invokeSuspend", n = {"result", "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-OrionReviewSelectionViewModel$initFlow$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01871 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C01871(Continuation<? super C01871> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01871(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionReviewSelectionViewModel orionReviewSelectionViewModel = OrionReviewSelectionViewModel.this;
                this.label = 1;
                obj = orionReviewSelectionViewModel.fetchScreenContentResult(this);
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
                r0Var = (r0) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                OrionReviewSelectionViewModel.this.screenContent = (OrionReviewOrderScreenContent) success2.getData();
                Object data = success2.getData();
                OrionReviewSelectionViewModel orionReviewSelectionViewModel2 = OrionReviewSelectionViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent = (OrionReviewOrderScreenContent) data;
                orionReviewSelectionViewModel2._state.setValue(new UiState.ScreenContentRetrieved(orionReviewOrderScreenContent.getScreenTitle(), orionReviewOrderScreenContent.getContinueButton()));
                r0 r0Var2 = orionReviewSelectionViewModel2._state;
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.L$1 = SpillingKt.nullOutSpilledVariable(orionReviewOrderScreenContent);
                this.L$2 = r0Var2;
                this.I$0 = 0;
                this.label = 2;
                obj = orionReviewSelectionViewModel2.createOfferForSelectedGuests(orionReviewOrderScreenContent, this);
                if (obj != coroutine_suspended) {
                    r0Var = r0Var2;
                    r0Var.setValue(obj);
                }
                return coroutine_suspended;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionReviewSelectionViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$proceedToPayment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$proceedToPayment$1", f = "OrionReviewSelectionViewModel.kt", i = {0, 1}, l = {583, 585}, m = "invokeSuspend", n = {ServicesConstants.OFFER_ID, ServicesConstants.OFFER_ID}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionReviewSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$proceedToPayment$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,847:1\n1#2:848\n*E\n"})
    static final class C01881 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01881(Continuation<? super C01881> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01881(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        
            if (r3.continueWithOneClickFlow(r2, r17) == r1) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            if (r6.continueWithUCFlow(r2, r17) == r1) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            Set<OrionGuestModel> set;
            OrionFacilityInfo orionFacilityInfo;
            String searchWindow;
            LocalTime startTime;
            String str2;
            OrionReviewSelectionViewModel orionReviewSelectionViewModel;
            String analyticsTimeString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionReviewSelectionViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = OrionReviewSelectionViewModel.this.offer;
                String id = orionSinglePurchaseOffer != null ? orionSinglePurchaseOffer.getId() : null;
                if (id == null) {
                    OrionReviewSelectionViewModel.this._state.setValue(new UiState.Error(new OrionErrors.BasketCreationFailure(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null));
                } else if (OrionReviewSelectionViewModel.this.oneClickPurchaseEnabled) {
                    OrionReviewSelectionViewModel orionReviewSelectionViewModel2 = OrionReviewSelectionViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(id);
                    this.label = 1;
                } else {
                    OrionReviewSelectionViewModel orionReviewSelectionViewModel3 = OrionReviewSelectionViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(id);
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = OrionReviewSelectionViewModel.this.analyticsHelper;
            String str3 = OrionReviewSelectionViewModel.this.productId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str = null;
            } else {
                str = str3;
            }
            Set<OrionGuestModel> set2 = OrionReviewSelectionViewModel.this.eligibleGuests;
            if (set2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
                set = null;
            } else {
                set = set2;
            }
            OrionFacilityInfo orionFacilityInfo2 = OrionReviewSelectionViewModel.this.facilityInfo;
            if (orionFacilityInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo = null;
            } else {
                orionFacilityInfo = orionFacilityInfo2;
            }
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer2 = OrionReviewSelectionViewModel.this.offer;
            LocalDate date = orionSinglePurchaseOffer2 != null ? orionSinglePurchaseOffer2.getDate() : null;
            OrionOffer orionOffer = OrionReviewSelectionViewModel.this.offer;
            String str4 = "";
            String str5 = (orionOffer == null || (analyticsTimeString = OrionReviewSelectionViewModel.this.getAnalyticsTimeString(orionOffer)) == null) ? "" : analyticsTimeString;
            LocalDate localDate = TimeExtensionsKt.toLocalDate(OrionReviewSelectionViewModel.this.time);
            OrionOffer orionOffer2 = OrionReviewSelectionViewModel.this.offer;
            if (orionOffer2 == null || (searchWindow = (orionReviewSelectionViewModel = OrionReviewSelectionViewModel.this).getSearchWindow(orionOffer2, TimeExtensionsKt.toLocalDateTime(orionReviewSelectionViewModel.time))) == null) {
                searchWindow = "0";
            }
            String str6 = searchWindow;
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer3 = OrionReviewSelectionViewModel.this.offer;
            String str7 = (orionSinglePurchaseOffer3 == null || (startTime = orionSinglePurchaseOffer3.getStartTime()) == null || (str2 = startTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern())) == null) ? "" : str2;
            OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer4 = OrionReviewSelectionViewModel.this.offer;
            if (orionSinglePurchaseOffer4 != null) {
                str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxFloat(orionSinglePurchaseOffer4.getPricePer())}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            }
            orionReviewAnalyticsHelper.trackStateReviewContinue(str, set, orionFacilityInfo, "0", date, str5, localDate, str6, str7, str4);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$retryOfferCreation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$retryOfferCreation$1", f = "OrionReviewSelectionViewModel.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01891 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01891(Continuation<? super C01891> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionReviewSelectionViewModel.this.new C01891(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionReviewSelectionViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                r0 r0Var2 = OrionReviewSelectionViewModel.this._state;
                OrionReviewSelectionViewModel orionReviewSelectionViewModel = OrionReviewSelectionViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent = orionReviewSelectionViewModel.screenContent;
                if (orionReviewOrderScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionReviewOrderScreenContent = null;
                }
                this.L$0 = r0Var2;
                this.label = 1;
                Object objCreateOfferForSelectedGuests = orionReviewSelectionViewModel.createOfferForSelectedGuests(orionReviewOrderScreenContent, this);
                if (objCreateOfferForSelectedGuests == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCreateOfferForSelectedGuests;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionReviewSelectionViewModel(@NotNull x xVar, @NotNull OrionDestination orionDestination, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull o oVar, @NotNull OrionOfferRepository orionOfferRepository, @NotNull OrionOrderInformationRepository orionOrderInformationRepository, @NotNull OrionPlanRepository orionPlanRepository, @NotNull OrionScreenContentRepository<OrionReviewOrderScreenContent> orionScreenContentRepository, @NotNull OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory, @NotNull OrionBasketCommerceMapper orionBasketCommerceMapper, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull OrionReviewAnalyticsHelper orionReviewAnalyticsHelper, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, @NotNull OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionPaymentGetOneClickEligibilityUseCase orionPaymentGetOneClickEligibilityUseCase, @NotNull OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, @NotNull OrionIsOneClickEnabledForConfigUseCase orionIsOneClickEnabledForConfigUseCase, @NotNull MALoginNavigator mALoginNavigator, @NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, @NotNull OrionTimerExpiredNavOutputs orionTimerExpiredNavOutputs) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionDestination, ServicesConstants.URL_PARAM_DESTINATION);
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionOfferRepository, "offerRepository");
        Intrinsics.checkNotNullParameter(orionOrderInformationRepository, "orderInformationRepository");
        Intrinsics.checkNotNullParameter(orionPlanRepository, "planRepository");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionReviewSelectionViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionBasketCommerceMapper, "orionBasketCommerceMapper");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(orionReviewAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        Intrinsics.checkNotNullParameter(orionChangePartyScreenNavigator, "changePartyScreenNavigator");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "searchDataFactory");
        Intrinsics.checkNotNullParameter(orionPaymentGetOneClickEligibilityUseCase, "getOneClickEligibility");
        Intrinsics.checkNotNullParameter(orionPaymentGetGuestAuthTokenUseCase, "getGuestAuthToken");
        Intrinsics.checkNotNullParameter(orionIsOneClickEnabledForConfigUseCase, "isOneClickEnabledForConfig");
        Intrinsics.checkNotNullParameter(mALoginNavigator, "loginNavigator");
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "orionGuestModelMapper");
        Intrinsics.checkNotNullParameter(orionTimerExpiredNavOutputs, "orionTimerExpiredNavOutputs");
        this.time = xVar;
        this.destination = orionDestination;
        this.facilityRepository = mAFacilityRepository;
        this.crashHelper = oVar;
        this.offerRepository = orionOfferRepository;
        this.orderInformationRepository = orionOrderInformationRepository;
        this.planRepository = orionPlanRepository;
        this.contentRepository = orionScreenContentRepository;
        this.viewTypeFactory = orionReviewSelectionViewTypeFactory;
        this.orionBasketCommerceMapper = orionBasketCommerceMapper;
        this.orionInternalDeepLinks = orionInternalDeepLinks;
        this.analyticsHelper = orionReviewAnalyticsHelper;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.legalDetailsScreenNavigator = orionLegalDetailsScreenNavigator;
        this.changePartyScreenNavigator = orionChangePartyScreenNavigator;
        this.authenticationManager = fVar;
        this.screenNavigationHelper = screenNavigationHelper;
        this.searchDataFactory = mAAnalyticsSearchDataFactory;
        this.getOneClickEligibility = orionPaymentGetOneClickEligibilityUseCase;
        this.getGuestAuthToken = orionPaymentGetGuestAuthTokenUseCase;
        this.isOneClickEnabledForConfig = orionIsOneClickEnabledForConfigUseCase;
        this.loginNavigator = mALoginNavigator;
        this.orionGuestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
        this.orionTimerExpiredNavOutputs = orionTimerExpiredNavOutputs;
        this._state = new r0<>();
        this.createdOfferViewTypes = CollectionsKt.emptyList();
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        this.validOnDate = TimeExtensionsKt.toLocalDate(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        if (emitCommerceState(r2, r4, r5, r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object continueWithOneClickFlow(String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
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
        Object objCreateIndividualOrder = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateIndividualOrder);
            OrionOrderInformationRepository orionOrderInformationRepository = this.orderInformationRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objCreateIndividualOrder = orionOrderInformationRepository.createIndividualOrder(str, anonymousClass1);
            if (objCreateIndividualOrder != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objCreateIndividualOrder);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateIndividualOrder);
        }
        return Unit.INSTANCE;
        Result.Success success = (Result) objCreateIndividualOrder;
        if (success instanceof Result.Success) {
            OrionInternalDeepLinks orionInternalDeepLinks = this.orionInternalDeepLinks;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            LocalTime localTime = null;
            if (orionFacilityInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo = null;
            }
            String str2 = this.productId;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str2 = null;
            }
            LocalTime localTime2 = this.availTimeSelected;
            if (localTime2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
            } else {
                localTime = localTime2;
            }
            String string = orionInternalDeepLinks.getString(new OrionInternalDeepLinks.Links.Selection(orionFacilityInfo, str2, localTime, this.completionDeepLink, true));
            if (this.oneClickPurchaseEnabled) {
                emitOneClickState(string, this.completionDeepLink, (OrionOrderInformation) success.getData());
            } else {
                String str3 = this.completionDeepLink;
                OrionBasket basket = ((OrionOrderInformation) success.getData()).getBasket();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(success);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(string);
                anonymousClass1.label = 2;
            }
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            handleCreateBasketOrOrderFailure((Result.Failure) success);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b7, code lost:
    
        if (emitCommerceState(r2, r4, r5, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object continueWithUCFlow(String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C01811 c01811;
        if (continuation instanceof C01811) {
            c01811 = (C01811) continuation;
            int i = c01811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01811.label = i - Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(continuation);
            }
        } else {
            c01811 = new C01811(continuation);
        }
        Object objCreateBasket = c01811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateBasket);
            OrionOfferRepository orionOfferRepository = this.offerRepository;
            c01811.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01811.label = 1;
            objCreateBasket = orionOfferRepository.createBasket(str, c01811);
            if (objCreateBasket != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) c01811.L$0;
            ResultKt.throwOnFailure(objCreateBasket);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateBasket);
        }
        return Unit.INSTANCE;
        Result.Success success = (Result) objCreateBasket;
        if (!(success instanceof Result.Success)) {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            handleCreateBasketOrOrderFailure((Result.Failure) success);
            return Unit.INSTANCE;
        }
        OrionInternalDeepLinks orionInternalDeepLinks = this.orionInternalDeepLinks;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        LocalTime localTime = null;
        if (orionFacilityInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        }
        String str2 = this.productId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str2 = null;
        }
        LocalTime localTime2 = this.availTimeSelected;
        if (localTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
        } else {
            localTime = localTime2;
        }
        String string = orionInternalDeepLinks.getString(new OrionInternalDeepLinks.Links.Selection(orionFacilityInfo, str2, localTime, this.completionDeepLink, true));
        String str3 = this.completionDeepLink;
        OrionBasket orionBasket = (OrionBasket) success.getData();
        c01811.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c01811.L$1 = SpillingKt.nullOutSpilledVariable(success);
        c01811.L$2 = SpillingKt.nullOutSpilledVariable(string);
        c01811.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createOfferForSelectedGuests(OrionReviewOrderScreenContent orionReviewOrderScreenContent, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(orionReviewOrderScreenContent, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emitCommerceState(String str, String str2, OrionBasket orionBasket, Continuation<? super Unit> continuation) {
        C01831 c01831;
        if (continuation instanceof C01831) {
            c01831 = (C01831) continuation;
            int i = c01831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01831.label = i - Integer.MIN_VALUE;
            } else {
                c01831 = new C01831(continuation);
            }
        } else {
            c01831 = new C01831(continuation);
        }
        Object objInvoke = c01831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01831.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            OrionBasketCommerceMapper orionBasketCommerceMapper = this.orionBasketCommerceMapper;
            c01831.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01831.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c01831.L$2 = SpillingKt.nullOutSpilledVariable(orionBasket);
            c01831.label = 1;
            objInvoke = orionBasketCommerceMapper.invoke(str, str2, orionBasket, c01831);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        this._state.setValue(new UiState.OrderCreated.CommerceOrderCreated((String) objInvoke));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitOneClickState(String originUrl, String completionDeepLink, OrionOrderInformation data) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01841(data, completionDeepLink, originUrl, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionReviewOrderScreenContent>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C01852(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState getAllGuestsIneligibleUiState(OrionReviewOrderScreenContent screenContent, Set<OrionGuestModel> ineligibleGuests) throws NoWhenBranchMatchedException {
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        if (orionFacilityInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        }
        Result.Success successInvoke = this.viewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.AllGuestsIneligible(screenContent, true, orionFacilityInfo, ineligibleGuests, new OrionReviewSelectionViewModel$getAllGuestsIneligibleUiState$screenState$1(this), this.useAdmissionTypeIcons));
        if (successInvoke instanceof Result.Success) {
            List<? extends MADiffUtilAdapterItem> list = (List) successInvoke.getData();
            this.createdOfferViewTypes = list;
            return new UiState.AllGuestsIneligible(list);
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAReviewSelectionExpandedPlansListView.ContainerState getPlanContainerState() {
        return this.planContainerState;
    }

    private final f2 getPlans(OrionOffer.OrionSinglePurchaseOffer singleOffer) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01861(singleOffer, this, null), 3, (Object) null);
    }

    private final void handleCreateBasketOrOrderFailure(Result.Failure failure) {
        String str;
        Set<OrionGuestModel> set;
        OrionFacilityInfo orionFacilityInfo;
        String str2;
        LocalTime startTime;
        if (!(failure.getException() instanceof BasketNotFoundException)) {
            this._state.setValue(new UiState.Error(new OrionErrors.BasketCreationFailure(true), failure.getException(), new AnonymousClass4(this)));
            return;
        }
        OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = this.analyticsHelper;
        String str3 = this.productId;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = null;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str3;
        }
        Set<OrionGuestModel> set2 = this.eligibleGuests;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
            set = null;
        } else {
            set = set2;
        }
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo2;
        }
        OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = this.screenContent;
        if (orionReviewOrderScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent2 = null;
        }
        String description = orionReviewOrderScreenContent2.getOfferNotAvailableError().getDescription();
        OrionReviewOrderScreenContent orionReviewOrderScreenContent3 = this.screenContent;
        if (orionReviewOrderScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent3 = null;
        }
        String title = orionReviewOrderScreenContent3.getOfferNotAvailableError().getTitle();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = this.offer;
        LocalTime startTime2 = orionSinglePurchaseOffer != null ? orionSinglePurchaseOffer.getStartTime() : null;
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer2 = this.offer;
        String searchWindow = (orionSinglePurchaseOffer2 == null || (startTime = orionSinglePurchaseOffer2.getStartTime()) == null) ? null : this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(startTime));
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer3 = this.offer;
        if (orionSinglePurchaseOffer3 != null) {
            str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(orionSinglePurchaseOffer3.getPricePer())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } else {
            str2 = "";
        }
        orionReviewAnalyticsHelper.trackStateReviewBasketOfferNotAvailableDialogLoad(str, set, orionFacilityInfo, description, title, localDate, startTime2, searchWindow, str2);
        r0<UiState> r0Var = this._state;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent4 = this.screenContent;
        if (orionReviewOrderScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionReviewOrderScreenContent = orionReviewOrderScreenContent4;
        }
        r0Var.setValue(new UiState.ShowErrorDialog(orionReviewOrderScreenContent.getOfferNotAvailableError(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.l
            public final Object invoke() {
                return OrionReviewSelectionViewModel.handleCreateBasketOrOrderFailure$lambda$2(this.a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCreateBasketOrOrderFailure$lambda$2(OrionReviewSelectionViewModel orionReviewSelectionViewModel) {
        orionReviewSelectionViewModel.screenNavigationHelper.finishContainingActivity();
        orionReviewSelectionViewModel.analyticsHelper.trackStateReviewBasketOfferNotAvailableDialogStartOver();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanFailure(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.OfferFoundWithPlanServiceFailure(orionReviewOrderScreenContent, offerViewTypes, new OrionReviewSelectionViewModel$handlePlanFailure$viewTypeResult$2(this), new OrionReviewSelectionViewModel$handlePlanFailure$viewTypeResult$1(this), new OrionReviewSelectionViewModel$handlePlanFailure$viewTypeResult$3(this)));
        if (successInvoke instanceof Result.Success) {
            return new UiState.PlanStateUpdated((List) successInvoke.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanSuccess(Result.Success<? extends List<OrionPlan>> success, List<? extends MADiffUtilAdapterItem> list) throws NoWhenBranchMatchedException {
        OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory = this.viewTypeFactory;
        List list2 = (List) success.getData();
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.OfferFoundWithPlansRetrieved(orionReviewOrderScreenContent, list, list2, new OrionReviewSelectionViewModel$handlePlanSuccess$viewTypeResult$2(this), new OrionReviewSelectionViewModel$handlePlanSuccess$viewTypeResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            return new UiState.PlanStateUpdated((List) successInvoke.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangePartyCtaClicked() {
        OrionFacilityInfo orionFacilityInfo;
        String str;
        LocalTime localTime;
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        OrionChangePartyScreenNavigator orionChangePartyScreenNavigator = this.changePartyScreenNavigator;
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        Set<OrionGuestModel> set = null;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo2;
        }
        OrionProductType orionProductType = OrionProductType.INDIVIDUAL;
        String str2 = this.productId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str2;
        }
        LocalTime localTime2 = this.availTimeSelected;
        if (localTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
            localTime = null;
        } else {
            localTime = localTime2;
        }
        String str3 = this.completionDeepLink;
        Set<OrionGuestModel> set2 = this.eligibleGuests;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
        } else {
            set = set2;
        }
        Set<OrionGuestModel> set3 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
        Iterator<T> it = set3.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
        }
        orionChangePartyScreenNavigator.navigateToChangeParty(new OrionChangePartyActivity.OrionChangePartyConfig(orionFacilityInfo, orionProductType, str, localTime, str3, CollectionsKt.toSet(arrayList), this.isOnboarded, false, null, 256, null), OrionAnalyticsProductType.INDIVIDUAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContainerStateChange() throws NoWhenBranchMatchedException {
        MAReviewSelectionExpandedPlansListView.ContainerState containerState;
        String searchWindow;
        String str;
        LocalTime startTime;
        int i = WhenMappings.$EnumSwitchMapping$0[this.planContainerState.ordinal()];
        if (i == 1) {
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        }
        this.planContainerState = containerState;
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = this.offer;
        MAReviewSelectionExpandedPlansListView.ContainerState containerState2 = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        if (containerState == containerState2 && orionSinglePurchaseOffer != null && !this.hasExpandedPlansBefore) {
            this.hasExpandedPlansBefore = true;
            getPlans(orionSinglePurchaseOffer);
        }
        OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = this.analyticsHelper;
        boolean z = this.planContainerState == containerState2;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer2 = this.offer;
        if (orionSinglePurchaseOffer2 == null || (searchWindow = getSearchWindow(orionSinglePurchaseOffer2, TimeExtensionsKt.toLocalDateTime(this.time))) == null) {
            searchWindow = "0";
        }
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer3 = this.offer;
        if (orionSinglePurchaseOffer3 == null || (startTime = orionSinglePurchaseOffer3.getStartTime()) == null || (str = startTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern())) == null) {
            str = "";
        }
        orionReviewAnalyticsHelper.trackStateReviewPlansDuringThisTime(z, localDate, searchWindow, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPartyContainerChange(boolean isExpanded) {
        this.analyticsHelper.trackStateReviewViewParty(isExpanded);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked() {
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        this.analyticsHelper.trackStateReviewSeeImportantDetails();
        this.legalDetailsScreenNavigator.navigateToLegalDetails("INDIVIDUAL", OrionAnalyticsProductType.INDIVIDUAL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.ma.orion.ui.review.purchase.individual.navigation.OrionTimerExpiredNavOutputs] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void onStartOverClicked() {
        OrionFacilityInfo orionFacilityInfo;
        ?? r0 = this.orionTimerExpiredNavOutputs;
        String str = this.activeGuestId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activeGuestId");
            str = null;
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = null;
        }
        OrionProductType orionProductType = OrionProductType.INDIVIDUAL;
        Object obj = this.productId;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            obj = orionFacilityInfo;
        }
        Object obj2 = this.attractionName;
        if (obj2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            obj2 = orionFacilityInfo;
        }
        Object obj3 = this.eligibleGuests;
        if (obj3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
            obj3 = orionFacilityInfo;
        }
        Object obj4 = this.ineligibleGuests;
        if (obj4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
            obj4 = orionFacilityInfo;
        }
        LocalTime localTime = TimeExtensionsKt.toLocalDateTime(this.time).toLocalTime();
        Object obj5 = this.parkName;
        if (obj5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            obj5 = orionFacilityInfo;
        }
        Object obj6 = this.parkId;
        if (obj6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkId");
            obj6 = orionFacilityInfo;
        }
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
        } else {
            orionFacilityInfo = orionFacilityInfo2;
        }
        r0.expiredTimerDialog(str, orionProductType, obj, obj2, obj3, obj4, localTime, obj5, obj6, orionFacilityInfo, null, this.completionDeepLink, this.isOnboarded);
    }

    private final f2 retryOfferCreation() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01891(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPlansCall() {
        OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer = this.offer;
        if (orionSinglePurchaseOffer != null) {
            getPlans(orionSinglePurchaseOffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryProceedingToPayment(BannerAction action) {
        if (action instanceof BannerAction.Retry) {
            proceedToPayment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showOfferNotFound(Result.Failure offerResult, OrionReviewOrderScreenContent screenContent, boolean isPrimaryIncluded) throws NoWhenBranchMatchedException {
        String str;
        OrionFacilityInfo orionFacilityInfo;
        String str2;
        String str3;
        LocalTime localTime;
        if (!(offerResult.getException() instanceof OfferNotFoundException)) {
            return showUnableToDisplay();
        }
        OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory = this.viewTypeFactory;
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo2 = null;
        }
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.OfferNotFound(screenContent, orionFacilityInfo2));
        if (!(successInvoke instanceof Result.Success)) {
            if (successInvoke instanceof Result.Failure) {
                return showUnableToDisplay();
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = this.analyticsHelper;
        String str4 = this.productId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str4;
        }
        Set<OrionGuestModel> set = this.eligibleGuests;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
            set = null;
        }
        int size = set.size();
        Set<OrionGuestModel> set2 = this.ineligibleGuests;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
            set2 = null;
        }
        int size2 = set2.size();
        OrionFacilityInfo orionFacilityInfo3 = this.facilityInfo;
        if (orionFacilityInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo3;
        }
        String text = screenContent.getSoldOutError().getExperienceUnavailableRow().getText().getText();
        String text2 = screenContent.getSoldOutError().getScreenTitle().getText();
        String str5 = this.parkName;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            str2 = null;
        } else {
            str2 = str5;
        }
        String str6 = this.attractionName;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            str3 = null;
        } else {
            str3 = str6;
        }
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        LocalTime localTime2 = this.availTimeSelected;
        if (localTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
            localTime = null;
        } else {
            localTime = localTime2;
        }
        orionReviewAnalyticsHelper.trackStateReviewOfferNotAvailableScreenLoad(str, size, size2, orionFacilityInfo, text, text2, str2, str3, localDate, localTime, isPrimaryIncluded);
        return new UiState.OfferNotAvailable(screenContent.getSoldOutError().getScreenTitle(), (List) successInvoke.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showPlansLoader(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.OfferFoundWithPlansLoading(orionReviewOrderScreenContent, offerViewTypes, new OrionReviewSelectionViewModel$showPlansLoader$viewTypeResult$2(this), new OrionReviewSelectionViewModel$showPlansLoader$viewTypeResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            return new UiState.PlanStateUpdated((List) successInvoke.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showUnableToDisplay() throws NoWhenBranchMatchedException {
        String str;
        String str2;
        String str3;
        OrionFacilityInfo orionFacilityInfo;
        OrionReviewAnalyticsHelper orionReviewAnalyticsHelper = this.analyticsHelper;
        Set<OrionGuestModel> set = this.eligibleGuests;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = null;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
            set = null;
        }
        String str4 = this.attractionName;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            str4 = null;
        }
        String str5 = this.productId;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str5 = null;
        }
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo2 = null;
        }
        String str6 = this.parkName;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            str = null;
        } else {
            str = str6;
        }
        Set<OrionGuestModel> set2 = this.eligibleGuests;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleGuests");
            set2 = null;
        }
        int size = set2.size();
        Set<OrionGuestModel> set3 = this.ineligibleGuests;
        if (set3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ineligibleGuests");
            set3 = null;
        }
        orionReviewAnalyticsHelper.trackStateServiceErrorScreenLoad(set, str4, str5, orionFacilityInfo2, size, set3.size(), str, this.searchDataFactory);
        OrionReviewAnalyticsHelper orionReviewAnalyticsHelper2 = this.analyticsHelper;
        String str7 = this.attractionName;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            str2 = null;
        } else {
            str2 = str7;
        }
        boolean z = this.isOnboarded;
        String str8 = this.productId;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str3 = null;
        } else {
            str3 = str8;
        }
        OrionFacilityInfo orionFacilityInfo3 = this.facilityInfo;
        if (orionFacilityInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo3;
        }
        OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = this.screenContent;
        if (orionReviewOrderScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent2 = null;
        }
        String title = orionReviewOrderScreenContent2.getErrorBanners().getUnableToLoadSomeInformation().getTitle();
        OrionReviewOrderScreenContent orionReviewOrderScreenContent3 = this.screenContent;
        if (orionReviewOrderScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent3 = null;
        }
        orionReviewAnalyticsHelper2.trackStateServiceErrorBanner(str2, z, str3, orionFacilityInfo, title, orionReviewOrderScreenContent3.getErrorBanners().getUnableToLoadSomeInformation().getMessage());
        OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent4 = this.screenContent;
        if (orionReviewOrderScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionReviewOrderScreenContent = orionReviewOrderScreenContent4;
        }
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.invoke(new OrionReviewSelectionViewTypeFactory.ScreenState.UnableToDisplay(orionReviewOrderScreenContent));
        if (successInvoke instanceof Result.Success) {
            return new UiState.UnableToDisplay((List) successInvoke.getData(), OrionErrors.OfferCreationFailure.INSTANCE, MAStackTraceAtCurrentLocation.Companion.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.k
                public final Object invoke(Object obj) {
                    return OrionReviewSelectionViewModel.showUnableToDisplay$lambda$0(this.a, (BannerAction) obj);
                }
            });
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showUnableToDisplay$lambda$0(OrionReviewSelectionViewModel orionReviewSelectionViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "action");
        if (bannerAction instanceof BannerAction.Retry) {
            orionReviewSelectionViewModel.retryOfferCreation();
        }
        return Unit.INSTANCE;
    }

    private final LocalDateTime toLocalDateTimeToday(LocalTime localTime) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), localTime);
        Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
        return localDateTimeOf;
    }

    @NotNull
    public final f2 deleteOffer() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01821(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionOfferAnalyticsExtensions
    @NotNull
    public /* bridge */ String getAnalyticsTimeString(@NotNull OrionOffer orionOffer) {
        return super.getAnalyticsTimeString(orionOffer);
    }

    @NotNull
    public /* bridge */ String getDurationInMinutesFrom(@Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        return super.getDurationInMinutesFrom(localDateTime, localDateTime2);
    }

    @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionOfferAnalyticsExtensions
    @NotNull
    public /* bridge */ String getSearchWindow(@NotNull OrionOffer orionOffer, @NotNull LocalDateTime localDateTime) {
        return super.getSearchWindow(orionOffer, localDateTime);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty, @NotNull String activeGuestId, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull String productId, @NotNull LocalTime availTimeSelected, @Nullable String completionDeepLink, @NotNull String attractionName, @NotNull String parkName, @Nullable String parkId, boolean canChangeParty, boolean oneClickPurchaseEnabled, boolean useAdmissionTypeIcons) {
        Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
        Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
        Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(availTimeSelected, "availTimeSelected");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this._state.setValue(UiState.Loading.INSTANCE);
        this.activeGuestId = activeGuestId;
        this.eligibleGuests = eligibleParty;
        this.ineligibleGuests = ineligibleParty;
        this.facilityInfo = orionFacilityInfo == null ? new OrionFacilityInfo("", "", null, 4, null) : orionFacilityInfo;
        this.productId = productId;
        this.parkId = parkId == null ? "" : parkId;
        this.availTimeSelected = availTimeSelected;
        this.completionDeepLink = completionDeepLink;
        this.attractionName = attractionName;
        this.parkName = parkName;
        this.isOnboarded = this.orionGenieOnboarding.isParkOnboarded(parkId != null ? parkId : "");
        this.canChangeParty = canChangeParty;
        this.oneClickPurchaseEnabled = oneClickPurchaseEnabled;
        this.useAdmissionTypeIcons = useAdmissionTypeIcons;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01871(null), 3, (Object) null);
    }

    public final void onPartyChanged(@NotNull Set<OrionGuestModel> changedParty) {
        Intrinsics.checkNotNullParameter(changedParty, "changedParty");
        this.eligibleGuests = changedParty;
        this.ineligibleGuests = SetsKt.emptySet();
        this.hasExpandedPlansBefore = false;
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        deleteOffer();
        retryOfferCreation();
    }

    public final void onPaymentCancelled(@NotNull Function0<Unit> customActionHandler) {
        Intrinsics.checkNotNullParameter(customActionHandler, "customActionHandler");
        if (WhenMappings.$EnumSwitchMapping$1[this.destination.ordinal()] == 1) {
            retryOfferCreation();
        } else {
            customActionHandler.invoke();
        }
    }

    public final void proceedToPayment() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01881(null), 3, (Object) null);
    }

    public final void refreshOffer() {
        if (WhenMappings.$EnumSwitchMapping$1[this.destination.ordinal()] != 1) {
            onStartOverClicked();
        } else {
            this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
            retryOfferCreation();
        }
    }

    public /* bridge */ long toAtLeastOneMinute(@NotNull Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.extensions.OrionGuestsExtensions
    @NotNull
    public /* bridge */ List<IneligibleGuest> toListOfIneligibleGuest(@NotNull OrionGuests orionGuests) {
        return super.toListOfIneligibleGuest(orionGuests);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.extensions.OrionGuestsExtensions
    @NotNull
    public /* bridge */ List<IneligibleGuest> toListOfIneligibleGuest(@NotNull Iterable<OrionGuestModel> iterable) {
        return super.toListOfIneligibleGuest(iterable);
    }
}
