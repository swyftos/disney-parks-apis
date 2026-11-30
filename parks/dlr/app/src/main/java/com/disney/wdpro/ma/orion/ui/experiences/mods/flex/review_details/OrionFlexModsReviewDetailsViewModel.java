package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.encryption.OrionEncryptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order.OrionFlexModsReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OfferNotFoundException;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionModificationBooking;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.InternalServerErrorException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OfferConflictException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OfferExpiredException;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionDeleteFlexModsOfferUseCase;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.CreateModificationFlexBookingRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.EntitlementBody;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionGuestsExtensions;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionEntitlementGuestDetailsToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.navigation.OrionFlexModsReviewAndConfirmNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers.MAFacilityToOrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002Í\u0001BÅ\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J1\u0010=\u001a\b\u0012\u0004\u0012\u00020<062\f\u00108\u001a\b\u0012\u0004\u0012\u000207062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0002¢\u0006\u0004\b=\u0010>J#\u0010A\u001a\b\u0012\u0004\u0012\u00020@062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020<06H\u0002¢\u0006\u0004\bA\u0010BJ \u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u000e0Cj\b\u0012\u0004\u0012\u00020\u000e`DH\u0082@¢\u0006\u0004\bE\u0010FJ\u0010\u0010H\u001a\u00020GH\u0082@¢\u0006\u0004\bH\u0010FJ6\u0010K\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020<06H\u0082@¢\u0006\u0004\bK\u0010LJ\u0012\u0010N\u001a\u0004\u0018\u00010MH\u0082@¢\u0006\u0004\bN\u0010FJ\u000f\u0010O\u001a\u00020:H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020:H\u0002¢\u0006\u0004\bQ\u0010PJ\u000f\u0010R\u001a\u00020:H\u0002¢\u0006\u0004\bR\u0010PJ#\u0010W\u001a\u00020G2\n\u0010U\u001a\u00060Sj\u0002`T2\u0006\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u0019\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b\\\u0010]J&\u0010_\u001a\u00020G2\u0006\u0010V\u001a\u00020\u000e2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020@06H\u0082@¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u000203H\u0002¢\u0006\u0004\bd\u00105J\u0017\u0010h\u001a\u00020g2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bh\u0010iJ\u001d\u0010l\u001a\u00020G2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j06H\u0002¢\u0006\u0004\bl\u0010mJ=\u0010q\u001a\u00020G*\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020o060nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020o06`p2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j06H\u0002¢\u0006\u0004\bq\u0010rJ\u001d\u0010s\u001a\u00020G2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j06H\u0002¢\u0006\u0004\bs\u0010mJ\u000f\u0010t\u001a\u000203H\u0002¢\u0006\u0004\bt\u00105J\u000f\u0010u\u001a\u00020gH\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020GH\u0002¢\u0006\u0004\bw\u0010xJ\u001b\u0010z\u001a\u00020G2\n\u0010y\u001a\u00060Sj\u0002`TH\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u0002032\u0006\u0010}\u001a\u00020|H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u000203H\u0002¢\u0006\u0005\b\u0080\u0001\u00105J\u0011\u0010\u0081\u0001\u001a\u000203H\u0002¢\u0006\u0005\b\u0081\u0001\u00105J$\u0010\u0086\u0001\u001a\u0002032\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u0002032\n\b\u0002\u0010\u0088\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u000f\u0010\u008b\u0001\u001a\u00020g¢\u0006\u0005\b\u008b\u0001\u0010vJ\u000f\u0010\u008c\u0001\u001a\u000203¢\u0006\u0005\b\u008c\u0001\u00105J\u001f\u0010\u008e\u0001\u001a\u0002032\r\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020@09¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u000f\u0010\u0090\u0001\u001a\u00020g¢\u0006\u0005\b\u0090\u0001\u0010vR\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0091\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0092\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0093\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0094\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0095\u0001R\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0096\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0097\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0098\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0099\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u009a\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u009b\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u009c\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u009d\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u009e\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u009f\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010 \u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010¡\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010¢\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010£\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010¤\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010¥\u0001R\u001b\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010¦\u0001R\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020G0§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0017\u0010V\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bV\u0010ª\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u00ad\u0001R\u001a\u0010¯\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001a\u0010±\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001a\u0010³\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001f\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020@068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020@068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010¸\u0001R\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R \u0010¼\u0001\u001a\t\u0012\u0005\u0012\u00030»\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¸\u0001R\u001f\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020@068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¸\u0001R\u001f\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020@068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¸\u0001R\u001b\u0010¿\u0001\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¶\u0001R!\u0010À\u0001\u001a\n\u0012\u0004\u0012\u00020j\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¸\u0001R\u001a\u0010Á\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001f\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020:068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010¸\u0001R\u001f\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020<068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010¸\u0001R\u0019\u0010Ç\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010º\u0001R\u0019\u0010È\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010º\u0001R\u001b\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020G0É\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Î\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepository;", "flexModsBookingRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferRepository;", "modificationOfferRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "planRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "legalDetailsScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyScreenNavigator;", "changePartyScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "guestsMapper", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "orionGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "itineraryCachePlanInformationUseCase", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;", "flexModsFacilityInfoMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionDeleteFlexModsOfferUseCase;", "orionDeleteFlexModsOfferUseCase", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/navigation/OrionFlexModsReviewAndConfirmNavOutputs;", "navOutputs", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionEntitlementGuestDetailsToUiGuestModelMapper;", "detailsToGuestModelMapper", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContent;", "encryptionContentRepo", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionDeleteFlexModsOfferUseCase;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/navigation/OrionFlexModsReviewAndConfirmNavOutputs;Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionEntitlementGuestDetailsToUiGuestModelMapper;Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;)V", "", "fetchContentAndContinueInit", "()V", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "itineraryCacheGuests", "", "", OrionDeepLinkConstants.GUEST_IDS_KEY, "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "getIneligibleGuestIdsWithConflictList", "(Ljava/util/List;Ljava/util/Set;)Ljava/util/List;", "ineligibleGuestIdWithConflictList", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "getIneligibleGuests", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "displayOffer", "primaryGuestId", "currentIneligibleGuests", "createModificationOffer", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "getOriginalFooterType", "getPartySize", "()Ljava/lang/String;", "getOriginalRedeemBetween", "getChangeDetail", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "offerResult", "screenContent", "showOfferNotFound", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getWarningTextWithIcon", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "ineligibleGuests", "getAllGuestsIneligibleUiState", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "getPlanContainerState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer$OrionFlexModificationOffer;", "bookingOffer", "Lkotlinx/coroutines/f2;", "getPlans", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer$OrionFlexModificationOffer;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "offerViewTypes", "showPlansLoader", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "handlePlanSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result$Success;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "handlePlanFailure", "retryPlansCall", "retryOfferCreation", "()Lkotlinx/coroutines/f2;", "showUnableToDisplay", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "result", "onCreateBookingFailed", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "action", "handleBannerRetry", "(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", "onSeeImportantDetailsClicked", "onChangePartyCtaClicked", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "navData", "", "usesAdmissionTypeIcons", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;Z)V", "forceRefresh", "loadReviewDetails", "(Z)V", "deleteOffer", "onContinueCtaClicked", "changedParty", "onPartyUpdated", "(Ljava/util/Set;)V", "refreshDisplayOffer", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionDeleteFlexModsOfferUseCase;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/navigation/OrionFlexModsReviewAndConfirmNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionEntitlementGuestDetailsToUiGuestModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "encryptionContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContent;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "facility", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "originalFacilityInfo", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "originalPlanData", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "modificationOffer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer$OrionFlexModificationOffer;", "eligibleGuests", "Ljava/util/List;", "activeGuestId", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/services/ea/models/EntitlementBody;", "existingEntitlements", "includedGuests", "excludedGuests", "offer", "createdOfferViewTypes", "hasExpandedPlansBefore", "Z", "planContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "createOfferEligibleGuestIds", "createOfferIneligibleGuests", "originalExperienceName", "originalExperienceID", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n1563#2:909\n1634#2,3:910\n827#2:913\n855#2,2:914\n1563#2:916\n1634#2,3:917\n1563#2:920\n1634#2,3:921\n1617#2,9:924\n1869#2:933\n295#2,2:934\n1870#2:937\n1626#2:938\n1563#2:940\n1634#2,3:941\n827#2:944\n855#2:945\n1761#2,3:946\n856#2:949\n1#3:936\n1#3:939\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel\n*L\n292#1:909\n292#1:910,3\n295#1:913\n295#1:914,2\n295#1:916\n295#1:917,3\n297#1:920\n297#1:921,3\n307#1:924,9\n307#1:933\n309#1:934,2\n307#1:937\n307#1:938\n876#1:940\n876#1:941,3\n891#1:944\n891#1:945\n892#1:946,3\n891#1:949\n307#1:936\n*E\n"})
public final class OrionFlexModsReviewDetailsViewModel extends r1 implements OrionGuestsExtensions {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @Nullable
    private String activeGuestId;

    @NotNull
    private final OrionFlexModsReviewDetailsAnalyticsHelper analyticsHelper;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final OrionFlexModsChangePartyScreenNavigator changePartyScreenNavigator;

    @NotNull
    private final OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent> contentRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private List<String> createOfferEligibleGuestIds;

    @NotNull
    private List<IneligibleGuest> createOfferIneligibleGuests;

    @Nullable
    private List<? extends MADiffUtilAdapterItem> createdOfferViewTypes;

    @NotNull
    private final OrionEntitlementGuestDetailsToUiGuestModelMapper detailsToGuestModelMapper;

    @NotNull
    private List<OrionGuestModel> eligibleGuests;

    @Nullable
    private OrionEncryptionContent encryptionContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionEncryptionContent> encryptionContentRepo;

    @NotNull
    private List<OrionGuestModel> excludedGuests;

    @NotNull
    private List<EntitlementBody> existingEntitlements;
    private OrionFlexModsFacilityInfo facility;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionFlexModsBookingRepository flexModsBookingRepository;

    @NotNull
    private final MAFacilityToOrionFlexModsFacilityInfo flexModsFacilityInfoMapper;

    @NotNull
    private final OrionGuestModelToMAPartyGuestModelMapper guestsMapper;
    private boolean hasExpandedPlansBefore;

    @NotNull
    private List<OrionGuestModel> includedGuests;

    @NotNull
    private List<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final OrionFetchFlexPlanInformationUseCase itineraryCachePlanInformationUseCase;

    @NotNull
    private final OrionLegalDetailsScreenNavigator legalDetailsScreenNavigator;
    private OrionModificationOffer.OrionFlexModificationOffer modificationOffer;

    @NotNull
    private final OrionFlexModsOfferRepository modificationOfferRepository;
    private OrionFlexModsReviewDetailsNavData navData;

    @NotNull
    private final OrionFlexModsReviewAndConfirmNavOutputs navOutputs;

    @Nullable
    private OrionModificationOffer.OrionFlexModificationOffer offer;

    @NotNull
    private String originalExperienceID;

    @NotNull
    private String originalExperienceName;
    private OrionFlexModsFacilityInfo originalFacilityInfo;
    private MAItinerary.MAEntitlementPlan originalPlanData;

    @NotNull
    private final OrionDeleteFlexModsOfferUseCase orionDeleteFlexModsOfferUseCase;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final OrionDomainGuestModelToUiGuestModelMapper orionGuestModelMapper;

    @NotNull
    private MAReviewSelectionExpandedPlansListView.ContainerState planContainerState;

    @NotNull
    private final OrionPlanRepository planRepository;
    private OrionFlexModsReviewOrderScreenContent screenContent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final x time;
    private boolean usesAdmissionTypeIcons;

    @NotNull
    private final OrionFlexModsReviewDetailsViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "", "<init>", "()V", "Loading", "BannerDismissal", "Error", "ScreenContentRetrieved", "UnableToDisplay", "OfferFound", "AllGuestsIneligible", "PlanStateUpdated", "OfferNotAvailable", "ShowErrorDialog", "NavigateToConfirmation", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$NavigateToConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BannerDismissal extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final BannerDismissal INSTANCE = new BannerDismissal();

            private BannerDismissal() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$NavigateToConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToConfirmation extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToConfirmation INSTANCE = new NavigateToConfirmation();

            private NavigateToConfirmation() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "dialogContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "buttonAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lkotlin/jvm/functions/Function0;)V", "getDialogContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getButtonAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getItems", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[OrionFlexModificationType.values().length];
            try {
                iArr[OrionFlexModificationType.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionFlexModificationType.EXPERIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OfferChangeStatusDTO.values().length];
            try {
                iArr2[OfferChangeStatusDTO.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[OfferChangeStatusDTO.PARK_HOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OfferChangeStatusDTO.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MAReviewSelectionExpandedPlansListView.ContainerState.values().length];
            try {
                iArr3[MAReviewSelectionExpandedPlansListView.ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[MAReviewSelectionExpandedPlansListView.ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$createModificationOffer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$createModificationOffer$2", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {2, 3, 3, 4, 4}, l = {395, 399, 402, 425, 430}, m = "invokeSuspend", n = {"parkId", "parkId", "result", "parkId", "result"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$createModificationOffer$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,908:1\n1563#2:909\n1634#2,3:910\n1563#2:913\n1634#2,3:914\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$createModificationOffer$2\n*L\n420#1:909\n420#1:910,3\n422#1:913\n422#1:914,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ List<IneligibleGuest> $currentIneligibleGuests;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $primaryGuestId;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OrionFlexModsReviewDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, String str, List<IneligibleGuest> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$guestIds = list;
            this.this$0 = orionFlexModsReviewDetailsViewModel;
            this.$primaryGuestId = str;
            this.$currentIneligibleGuests = list2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$guestIds, this.this$0, this.$primaryGuestId, this.$currentIneligibleGuests, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:101:0x024f  */
        /* JADX WARN: Code duplicated, block: B:54:0x0127  */
        /* JADX WARN: Code duplicated, block: B:56:0x0134  */
        /* JADX WARN: Code duplicated, block: B:57:0x0137  */
        /* JADX WARN: Code duplicated, block: B:59:0x013a  */
        /* JADX WARN: Code duplicated, block: B:61:0x014f  */
        /* JADX WARN: Code duplicated, block: B:63:0x015c  */
        /* JADX WARN: Code duplicated, block: B:66:0x016b  */
        /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:0: B:68:0x0186->B:70:0x018c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:73:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:77:0x01c8 A[LOOP:1: B:75:0x01c2->B:77:0x01c8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:82:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:83:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:87:0x0212 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x0213  */
        /* JADX WARN: Code duplicated, block: B:93:0x0236  */
        /* JADX WARN: Code duplicated, block: B:95:0x023a  */
        /* JADX WARN: Code duplicated, block: B:97:0x0244  */
        /* JADX WARN: Code duplicated, block: B:98:0x0249  */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0230, code lost:
        
            if (r0 == r10) goto L90;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object mAThemeParkFromFacilityId;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent;
            String oneSourceId;
            String str;
            Object objCreateModificationOffer;
            Result.Success success;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent3;
            OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel;
            Object data;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer2;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer3;
            OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel2;
            ArrayList arrayList;
            Iterator it;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer4;
            OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel3;
            ArrayList arrayList2;
            Iterator it2;
            Object objDisplayOffer;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent4;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent5;
            Object allGuestsIneligibleUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$guestIds.isEmpty()) {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel4 = this.this$0;
                    OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent6 = orionFlexModsReviewDetailsViewModel4.screenContent;
                    if (orionFlexModsReviewOrderScreenContent6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionFlexModsReviewOrderScreenContent = null;
                    } else {
                        orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent6;
                    }
                    List list = this.this$0.ineligibleGuests;
                    this.label = 1;
                    Object allGuestsIneligibleUiState2 = orionFlexModsReviewDetailsViewModel4.getAllGuestsIneligibleUiState(orionFlexModsReviewOrderScreenContent, list, this);
                    if (allGuestsIneligibleUiState2 != coroutine_suspended) {
                        return allGuestsIneligibleUiState2;
                    }
                } else {
                    MAFacilityRepository mAFacilityRepository = this.this$0.facilityRepository;
                    OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.this$0.navData;
                    if (orionFlexModsReviewDetailsNavData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData = null;
                    }
                    String dbId = orionFlexModsReviewDetailsNavData.getFacilityInfo().getDbId();
                    this.label = 2;
                    mAThemeParkFromFacilityId = mAFacilityRepository.getMAThemeParkFromFacilityId(dbId, this);
                    if (mAThemeParkFromFacilityId != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                mAThemeParkFromFacilityId = obj;
            } else {
                if (i == 3) {
                    String str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str2;
                    objCreateModificationOffer = obj;
                    success = (Result) objCreateModificationOffer;
                    if (success instanceof Result.Success) {
                        if (success instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel5 = this.this$0;
                        Result.Failure failure = (Result.Failure) success;
                        orionFlexModsReviewOrderScreenContent2 = orionFlexModsReviewDetailsViewModel5.screenContent;
                        if (orionFlexModsReviewOrderScreenContent2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionFlexModsReviewOrderScreenContent3 = null;
                        } else {
                            orionFlexModsReviewOrderScreenContent3 = orionFlexModsReviewOrderScreenContent2;
                        }
                        return orionFlexModsReviewDetailsViewModel5.showOfferNotFound(failure, orionFlexModsReviewOrderScreenContent3);
                    }
                    orionFlexModsReviewDetailsViewModel = this.this$0;
                    data = success.getData();
                    if (data instanceof OrionModificationOffer.OrionFlexModificationOffer) {
                        orionFlexModificationOffer = (OrionModificationOffer.OrionFlexModificationOffer) data;
                    } else {
                        orionFlexModificationOffer = null;
                    }
                    if (orionFlexModificationOffer == null) {
                        return new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                    }
                    orionFlexModsReviewDetailsViewModel.modificationOffer = orionFlexModificationOffer;
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel6 = this.this$0;
                    orionFlexModificationOffer2 = orionFlexModsReviewDetailsViewModel6.modificationOffer;
                    if (orionFlexModificationOffer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                        orionFlexModificationOffer2 = null;
                    }
                    orionFlexModsReviewDetailsViewModel6.offer = orionFlexModificationOffer2;
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel7 = this.this$0;
                    orionFlexModificationOffer3 = orionFlexModsReviewDetailsViewModel7.modificationOffer;
                    if (orionFlexModificationOffer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                        orionFlexModificationOffer3 = null;
                    }
                    Set eligibleParty = orionFlexModificationOffer3.getEligibleParty();
                    orionFlexModsReviewDetailsViewModel2 = this.this$0;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleParty, 10));
                    it = eligibleParty.iterator();
                    while (it.hasNext()) {
                        arrayList.add(orionFlexModsReviewDetailsViewModel2.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
                    }
                    orionFlexModsReviewDetailsViewModel7.eligibleGuests = arrayList;
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel8 = this.this$0;
                    orionFlexModificationOffer4 = orionFlexModsReviewDetailsViewModel8.modificationOffer;
                    if (orionFlexModificationOffer4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                        orionFlexModificationOffer4 = null;
                    }
                    Set ineligibleParty = orionFlexModificationOffer4.getIneligibleParty();
                    orionFlexModsReviewDetailsViewModel3 = this.this$0;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleParty, 10));
                    it2 = ineligibleParty.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(orionFlexModsReviewDetailsViewModel3.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
                    }
                    orionFlexModsReviewDetailsViewModel8.ineligibleGuests = arrayList2;
                    if (this.this$0.eligibleGuests.isEmpty()) {
                        OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel9 = this.this$0;
                        orionFlexModsReviewOrderScreenContent4 = orionFlexModsReviewDetailsViewModel9.screenContent;
                        if (orionFlexModsReviewOrderScreenContent4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionFlexModsReviewOrderScreenContent5 = null;
                        } else {
                            orionFlexModsReviewOrderScreenContent5 = orionFlexModsReviewOrderScreenContent4;
                        }
                        List list2 = this.this$0.ineligibleGuests;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                        this.label = 4;
                        allGuestsIneligibleUiState = orionFlexModsReviewDetailsViewModel9.getAllGuestsIneligibleUiState(orionFlexModsReviewOrderScreenContent5, list2, this);
                        if (allGuestsIneligibleUiState == coroutine_suspended) {
                            return allGuestsIneligibleUiState;
                        }
                    } else {
                        OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel10 = this.this$0;
                        orionFlexModsReviewDetailsViewModel10.includedGuests = orionFlexModsReviewDetailsViewModel10.eligibleGuests;
                        OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel11 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                        this.label = 5;
                        objDisplayOffer = orionFlexModsReviewDetailsViewModel11.displayOffer(this);
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objDisplayOffer = obj;
            }
            return (UiState) objDisplayOffer;
            MAFacility.MAThemePark mAThemePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, this.this$0.crashHelper);
            if (mAThemePark == null || (oneSourceId = mAThemePark.getOneSourceId()) == null) {
                oneSourceId = "";
            }
            str = oneSourceId;
            OrionFlexModsOfferRepository orionFlexModsOfferRepository = this.this$0.modificationOfferRepository;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = this.this$0.navData;
            if (orionFlexModsReviewDetailsNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData2 = null;
            }
            String experienceId = orionFlexModsReviewDetailsNavData2.getExperienceId();
            String str3 = this.$primaryGuestId;
            List<String> list3 = this.$guestIds;
            List<IneligibleGuest> list4 = this.$currentIneligibleGuests;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData3 = this.this$0.navData;
            if (orionFlexModsReviewDetailsNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData3 = null;
            }
            LocalTime availTime = orionFlexModsReviewDetailsNavData3.getAvailTime();
            LocalDate localDate = TimeExtensionsKt.toLocalDate(this.this$0.time);
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData4 = this.this$0.navData;
            if (orionFlexModsReviewDetailsNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData4 = null;
            }
            CreateFlexModificationOfferRequestBody.ModificationType modificationType = orionFlexModsReviewDetailsNavData4.getModificationType().toModificationType();
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 3;
            objCreateModificationOffer = orionFlexModsOfferRepository.createModificationOffer(experienceId, str, str3, list3, list4, availTime, localDate, modificationType, this);
            if (objCreateModificationOffer != coroutine_suspended) {
                success = (Result) objCreateModificationOffer;
                if (success instanceof Result.Success) {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel12 = this.this$0;
                    Result.Failure failure2 = (Result.Failure) success;
                    orionFlexModsReviewOrderScreenContent2 = orionFlexModsReviewDetailsViewModel12.screenContent;
                    if (orionFlexModsReviewOrderScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionFlexModsReviewOrderScreenContent3 = null;
                    } else {
                        orionFlexModsReviewOrderScreenContent3 = orionFlexModsReviewOrderScreenContent2;
                    }
                    return orionFlexModsReviewDetailsViewModel12.showOfferNotFound(failure2, orionFlexModsReviewOrderScreenContent3);
                }
                orionFlexModsReviewDetailsViewModel = this.this$0;
                data = success.getData();
                if (data instanceof OrionModificationOffer.OrionFlexModificationOffer) {
                    orionFlexModificationOffer = (OrionModificationOffer.OrionFlexModificationOffer) data;
                } else {
                    orionFlexModificationOffer = null;
                }
                if (orionFlexModificationOffer == null) {
                    return new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                }
                orionFlexModsReviewDetailsViewModel.modificationOffer = orionFlexModificationOffer;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel13 = this.this$0;
                orionFlexModificationOffer2 = orionFlexModsReviewDetailsViewModel13.modificationOffer;
                if (orionFlexModificationOffer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                    orionFlexModificationOffer2 = null;
                }
                orionFlexModsReviewDetailsViewModel13.offer = orionFlexModificationOffer2;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel14 = this.this$0;
                orionFlexModificationOffer3 = orionFlexModsReviewDetailsViewModel14.modificationOffer;
                if (orionFlexModificationOffer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                    orionFlexModificationOffer3 = null;
                }
                Set eligibleParty2 = orionFlexModificationOffer3.getEligibleParty();
                orionFlexModsReviewDetailsViewModel2 = this.this$0;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleParty2, 10));
                it = eligibleParty2.iterator();
                while (it.hasNext()) {
                    arrayList.add(orionFlexModsReviewDetailsViewModel2.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
                }
                orionFlexModsReviewDetailsViewModel14.eligibleGuests = arrayList;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel15 = this.this$0;
                orionFlexModificationOffer4 = orionFlexModsReviewDetailsViewModel15.modificationOffer;
                if (orionFlexModificationOffer4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                    orionFlexModificationOffer4 = null;
                }
                Set ineligibleParty2 = orionFlexModificationOffer4.getIneligibleParty();
                orionFlexModsReviewDetailsViewModel3 = this.this$0;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleParty2, 10));
                it2 = ineligibleParty2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(orionFlexModsReviewDetailsViewModel3.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
                }
                orionFlexModsReviewDetailsViewModel15.ineligibleGuests = arrayList2;
                if (this.this$0.eligibleGuests.isEmpty()) {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel16 = this.this$0;
                    orionFlexModsReviewOrderScreenContent4 = orionFlexModsReviewDetailsViewModel16.screenContent;
                    if (orionFlexModsReviewOrderScreenContent4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionFlexModsReviewOrderScreenContent5 = null;
                    } else {
                        orionFlexModsReviewOrderScreenContent5 = orionFlexModsReviewOrderScreenContent4;
                    }
                    List list5 = this.this$0.ineligibleGuests;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                    allGuestsIneligibleUiState = orionFlexModsReviewDetailsViewModel16.getAllGuestsIneligibleUiState(orionFlexModsReviewOrderScreenContent5, list5, this);
                    if (allGuestsIneligibleUiState == coroutine_suspended) {
                        return allGuestsIneligibleUiState;
                    }
                } else {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel17 = this.this$0;
                    orionFlexModsReviewDetailsViewModel17.includedGuests = orionFlexModsReviewDetailsViewModel17.eligibleGuests;
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel18 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 5;
                    objDisplayOffer = orionFlexModsReviewDetailsViewModel18.displayOffer(this);
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$deleteOffer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$deleteOffer$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {0, 0}, l = {718}, m = "invokeSuspend", n = {"it", "$i$a$-let-OrionFlexModsReviewDetailsViewModel$deleteOffer$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer = OrionFlexModsReviewDetailsViewModel.this.offer;
                if (orionFlexModificationOffer != null) {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                    if (orionFlexModificationOffer.getStatus() == OfferStatusDTO.ACTIVE) {
                        OrionDeleteFlexModsOfferUseCase orionDeleteFlexModsOfferUseCase = orionFlexModsReviewDetailsViewModel.orionDeleteFlexModsOfferUseCase;
                        OrionProductType orionProductType = OrionProductType.FLEX;
                        String id = orionFlexModificationOffer.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(orionFlexModificationOffer);
                        this.I$0 = 0;
                        this.label = 1;
                        if (orionDeleteFlexModsOfferUseCase.invoke(orionProductType, id, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$displayOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {323}, m = "displayOffer", n = {}, s = {}, v = 1)
    static final class C00961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00961(Continuation<? super C00961> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsReviewDetailsViewModel.this.displayOffer(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$fetchContentAndContinueInit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$fetchContentAndContinueInit$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {261, 269}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00971 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00971(Continuation<? super C00971> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C00971(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r7 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionFlexModsReviewDetailsViewModel.this.encryptionContentRepo;
                this.label = 1;
                obj = mAScreenContentSuspendRepository.getScreenContent(this);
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
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                OrionFlexModsReviewDetailsViewModel.this.screenContent = (OrionFlexModsReviewOrderScreenContent) success2.getData();
                OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = (OrionFlexModsReviewOrderScreenContent) success2.getData();
                OrionFlexModsReviewDetailsViewModel.this._state.setValue(new UiState.ScreenContentRetrieved(orionFlexModsReviewOrderScreenContent.getScreenTitle(), orionFlexModsReviewOrderScreenContent.getContinueButton()));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionFlexModsReviewDetailsViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
            }
            return Unit.INSTANCE;
            Result.Success success3 = (Result) obj;
            if (success3 instanceof Result.Success) {
                OrionFlexModsReviewDetailsViewModel.this.encryptionContent = (OrionEncryptionContent) success3.getData();
            } else if (!(success3 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
            this.label = 2;
            obj = orionFlexModsReviewDetailsViewModel.fetchScreenContentResult(this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$fetchScreenContentResult$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$fetchScreenContentResult$2", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00982 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionFlexModsReviewOrderScreenContent>>, Object> {
        int label;

        C00982(Continuation<? super C00982> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C00982(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionFlexModsReviewDetailsViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionFlexModsReviewOrderScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {0, 0}, l = {552}, m = "getAllGuestsIneligibleUiState", n = {"screenContent", "ineligibleGuests"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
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
            return OrionFlexModsReviewDetailsViewModel.this.getAllGuestsIneligibleUiState(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$getOriginalFooterType$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {442}, m = "getOriginalFooterType", n = {}, s = {}, v = 1)
    static final class C01001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsReviewDetailsViewModel.this.getOriginalFooterType(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$getPlans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$getPlans$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {617}, m = "invokeSuspend", n = {"$this$launch", "startDateTime", "endDateTime", "offerViewTypes", "plansLoaderState", ServicesConstants.URL_PARAM_SWID, "$i$a$-let-OrionFlexModsReviewDetailsViewModel$getPlans$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$getPlans$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,908:1\n1563#2:909\n1634#2,3:910\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$getPlans$1\n*L\n619#1:909\n619#1:910,3\n*E\n"})
    static final class C01011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionModificationOffer.OrionFlexModificationOffer $bookingOffer;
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
        final /* synthetic */ OrionFlexModsReviewDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01011(OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer, OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, Continuation<? super C01011> continuation) {
            super(2, continuation);
            this.$bookingOffer = orionFlexModificationOffer;
            this.this$0 = orionFlexModsReviewDetailsViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01011 c01011 = new C01011(this.$bookingOffer, this.this$0, continuation);
            c01011.L$0 = obj;
            return c01011;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List list;
            r0 r0Var;
            UiState error;
            OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel;
            r0 r0Var2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocalDateTime localDateTimeAtDate = this.$bookingOffer.getStartTime().atDate(TimeExtensionsKt.toLocalDate(this.this$0.time));
                LocalDateTime localDateTimeAtDate2 = this.$bookingOffer.getEndTime().atDate(TimeExtensionsKt.toLocalDate(this.this$0.time));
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
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel2 = this.this$0;
                    r0Var = orionFlexModsReviewDetailsViewModel2._state;
                    if (localDateTimeAtDate == null || localDateTimeAtDate2 == null) {
                        error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                    } else {
                        OrionPlanRepository orionPlanRepository = orionFlexModsReviewDetailsViewModel2.planRepository;
                        MAItinerary.MAEntitlementPlan mAEntitlementPlan = orionFlexModsReviewDetailsViewModel2.originalPlanData;
                        if (mAEntitlementPlan == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                            mAEntitlementPlan = null;
                        }
                        List guests = mAEntitlementPlan.getGuests();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
                        Iterator it = guests.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((MAEntitlementGuestDetails) it.next()).getGuestId());
                        }
                        this.L$0 = p0Var;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(localDateTimeAtDate);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(localDateTimeAtDate2);
                        this.L$3 = list;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(uiStateShowPlansLoader);
                        this.L$5 = orionFlexModsReviewDetailsViewModel2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(userSwid);
                        this.L$7 = r0Var;
                        this.I$0 = 0;
                        this.label = 1;
                        obj = orionPlanRepository.getPlans(userSwid, arrayList, localDateTimeAtDate, localDateTimeAtDate2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        orionFlexModsReviewDetailsViewModel = orionFlexModsReviewDetailsViewModel2;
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
            orionFlexModsReviewDetailsViewModel = (OrionFlexModsReviewDetailsViewModel) this.L$5;
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                error = orionFlexModsReviewDetailsViewModel.handlePlanSuccess(success, list);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = orionFlexModsReviewDetailsViewModel.handlePlanFailure(list);
            }
            r0Var = r0Var2;
            r0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$initFlow$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {0}, l = {OrionFlexModsFlowActivity.MOD_EXPERIENCE_ACTIVITY_RESULT_CODE}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$initFlow$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,908:1\n62#2,2:909\n71#2,2:911\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$initFlow$1\n*L\n201#1:909,2\n214#1:911,2\n*E\n"})
    static final class C01021 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFlexModsReviewDetailsNavData $navData;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01021(OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData, Continuation<? super C01021> continuation) {
            super(2, continuation);
            this.$navData = orionFlexModsReviewDetailsNavData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1$0(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, BannerAction bannerAction) {
            orionFlexModsReviewDetailsViewModel.screenNavigationHelper.navigateOneStepBack();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, BannerAction bannerAction) {
            orionFlexModsReviewDetailsViewModel.screenNavigationHelper.navigateOneStepBack();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01021 c01021 = OrionFlexModsReviewDetailsViewModel.this.new C01021(this.$navData, continuation);
            c01021.L$0 = obj;
            return c01021;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAFacilityRepository mAFacilityRepository = OrionFlexModsReviewDetailsViewModel.this.facilityRepository;
                String dbId = this.$navData.getFacilityInfo().getDbId();
                this.L$0 = p0Var;
                this.label = 1;
                obj = mAFacilityRepository.findWithIdSuspend(dbId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            final OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
            if (success instanceof Result.Success) {
                OrionFlexModsFacilityInfo map = orionFlexModsReviewDetailsViewModel.flexModsFacilityInfoMapper.map((MAFacility) success.getData());
                if (map != null) {
                    orionFlexModsReviewDetailsViewModel.facility = map;
                    orionFlexModsReviewDetailsViewModel.fetchContentAndContinueInit();
                } else {
                    orionFlexModsReviewDetailsViewModel._state.setValue(new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.n
                        public final Object invoke(Object obj2) {
                            return OrionFlexModsReviewDetailsViewModel.C01021.invokeSuspend$lambda$0$1$0(orionFlexModsReviewDetailsViewModel, (BannerAction) obj2);
                        }
                    }));
                }
            }
            final OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel2 = OrionFlexModsReviewDetailsViewModel.this;
            if (success instanceof Result.Failure) {
                orionFlexModsReviewDetailsViewModel2._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.o
                    public final Object invoke(Object obj2) {
                        return OrionFlexModsReviewDetailsViewModel.C01021.invokeSuspend$lambda$1$0(orionFlexModsReviewDetailsViewModel2, (BannerAction) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$loadReviewDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$loadReviewDetails$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {1, 1, 1}, l = {225, 244}, m = "invokeSuspend", n = {"planResult", "eligibleGuests", "ineligibleGuestIdWithConflictList"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$loadReviewDetails$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,908:1\n774#2:909\n865#2,2:910\n1563#2:912\n1634#2,3:913\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$loadReviewDetails$1\n*L\n234#1:909\n234#1:910,2\n241#1:912\n241#1:913,3\n*E\n"})
    static final class C01031 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceRefresh;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01031(boolean z, Continuation<? super C01031> continuation) {
            super(2, continuation);
            this.$forceRefresh = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C01031(this.$forceRefresh, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0Var = (r0) this.L$3;
                    ResultKt.throwOnFailure(obj);
                }
                r0Var.setValue(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            OrionFlexModsReviewDetailsViewModel.this._state.setValue(UiState.Loading.INSTANCE);
            OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase = OrionFlexModsReviewDetailsViewModel.this.itineraryCachePlanInformationUseCase;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = OrionFlexModsReviewDetailsViewModel.this.navData;
            if (orionFlexModsReviewDetailsNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData2 = null;
            }
            String facilityDbId = orionFlexModsReviewDetailsNavData2.getOriginalPlan().getFacilityDbId();
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData3 = OrionFlexModsReviewDetailsViewModel.this.navData;
            if (orionFlexModsReviewDetailsNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData3 = null;
            }
            String planId = orionFlexModsReviewDetailsNavData3.getOriginalPlan().getPlanId();
            boolean z = this.$forceRefresh;
            this.label = 1;
            obj = orionFetchFlexPlanInformationUseCase.invoke(facilityDbId, planId, z, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                OrionFlexModsReviewDetailsViewModel.this.originalPlanData = (MAItinerary.MAEntitlementPlan) success.getData();
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                MAItinerary.MAEntitlementPlan mAEntitlementPlan = orionFlexModsReviewDetailsViewModel.originalPlanData;
                if (mAEntitlementPlan == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                    mAEntitlementPlan = null;
                }
                orionFlexModsReviewDetailsViewModel.activeGuestId = mAEntitlementPlan.getOwnerId();
                MAItinerary.MAEntitlementPlan mAEntitlementPlan2 = OrionFlexModsReviewDetailsViewModel.this.originalPlanData;
                if (mAEntitlementPlan2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                    mAEntitlementPlan2 = null;
                }
                List guests = mAEntitlementPlan2.getGuests();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : guests) {
                    if (((MAEntitlementGuestDetails) obj2).getCanModify()) {
                        arrayList.add(obj2);
                    }
                }
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel2 = OrionFlexModsReviewDetailsViewModel.this;
                MAItinerary.MAEntitlementPlan mAEntitlementPlan3 = orionFlexModsReviewDetailsViewModel2.originalPlanData;
                if (mAEntitlementPlan3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                    mAEntitlementPlan3 = null;
                }
                List guests2 = mAEntitlementPlan3.getGuests();
                OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData4 = OrionFlexModsReviewDetailsViewModel.this.navData;
                if (orionFlexModsReviewDetailsNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                } else {
                    orionFlexModsReviewDetailsNavData = orionFlexModsReviewDetailsNavData4;
                }
                List ineligibleGuestIdsWithConflictList = orionFlexModsReviewDetailsViewModel2.getIneligibleGuestIdsWithConflictList(guests2, CollectionsKt.toSet(orionFlexModsReviewDetailsNavData.getGuestIds()));
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel3 = OrionFlexModsReviewDetailsViewModel.this;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((MAEntitlementGuestDetails) it.next()).getGuestId());
                }
                orionFlexModsReviewDetailsViewModel3.createOfferEligibleGuestIds = arrayList2;
                OrionFlexModsReviewDetailsViewModel.this.createOfferIneligibleGuests = ineligibleGuestIdsWithConflictList;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel4 = OrionFlexModsReviewDetailsViewModel.this;
                orionFlexModsReviewDetailsViewModel4.ineligibleGuests = orionFlexModsReviewDetailsViewModel4.getIneligibleGuests(ineligibleGuestIdsWithConflictList);
                r0 r0Var2 = OrionFlexModsReviewDetailsViewModel.this._state;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel5 = OrionFlexModsReviewDetailsViewModel.this;
                String str = orionFlexModsReviewDetailsViewModel5.activeGuestId;
                List list = OrionFlexModsReviewDetailsViewModel.this.createOfferEligibleGuestIds;
                List list2 = OrionFlexModsReviewDetailsViewModel.this.createOfferIneligibleGuests;
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = SpillingKt.nullOutSpilledVariable(ineligibleGuestIdsWithConflictList);
                this.L$3 = r0Var2;
                this.label = 2;
                obj = orionFlexModsReviewDetailsViewModel5.createModificationOffer(str, list, list2, this);
                if (obj != coroutine_suspended) {
                    r0Var = r0Var2;
                    r0Var.setValue(obj);
                }
                return coroutine_suspended;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionFlexModsReviewDetailsViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$onContinueCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$onContinueCtaClicked$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {761, 773}, m = "invokeSuspend", n = {ServicesConstants.OFFER_ID, "rsaKeyMap", "rsaKeyVersion", "rsaPublicKey", ServicesConstants.OFFER_ID, "rsaKeyMap", "rsaKeyVersion", "rsaPublicKey", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$onContinueCtaClicked$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,908:1\n774#2:909\n865#2:910\n1761#2,3:911\n866#2:914\n1617#2,9:915\n1869#2:924\n1870#2:926\n1626#2:927\n1563#2:928\n1634#2,3:929\n1#3:925\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel$onContinueCtaClicked$1\n*L\n745#1:909\n745#1:910\n746#1:911,3\n745#1:914\n750#1:915,9\n750#1:924\n750#1:926\n750#1:927\n764#1:928\n764#1:929,3\n750#1:925\n*E\n"})
    static final class C01041 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C01041(Continuation<? super C01041> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C01041(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:114:0x02c0  */
        /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:119:0x02ea  */
        /* JADX WARN: Code duplicated, block: B:122:0x0302  */
        /* JADX WARN: Code duplicated, block: B:125:0x0310  */
        /* JADX WARN: Code duplicated, block: B:128:0x032a  */
        /* JADX WARN: Code duplicated, block: B:131:0x0338  */
        /* JADX WARN: Code duplicated, block: B:134:0x0346  */
        /* JADX WARN: Code duplicated, block: B:137:0x0354  */
        /* JADX WARN: Code duplicated, block: B:140:0x036a  */
        /* JADX WARN: Code duplicated, block: B:143:0x0378  */
        /* JADX WARN: Code duplicated, block: B:146:0x038e  */
        /* JADX WARN: Code duplicated, block: B:149:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:150:0x03a5  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo;
            MAItinerary.MAEntitlementPlan mAEntitlementPlan;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData;
            r0 r0Var;
            Object error;
            Object objCreateModificationBooking;
            String str;
            String str2;
            String str3;
            Map map;
            String str4;
            String version;
            String bookingId;
            r0 r0Var2;
            Object mAThemeParkFromFacilityId;
            Result result;
            r0 r0Var3;
            MAFacility.MAThemePark mAThemePark;
            String str5;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo2;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo3;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData3;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData4;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData5;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData6;
            MAItinerary.MAEntitlementPlan mAEntitlementPlan2;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData7;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData8;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo4;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo5;
            String oneSourceId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    r0 r0Var4 = (r0) this.L$4;
                    str2 = (String) this.L$3;
                    str3 = (String) this.L$2;
                    map = (Map) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r0Var = r0Var4;
                    objCreateModificationBooking = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0Var3 = (r0) this.L$5;
                    Result result2 = (Result) this.L$4;
                    ResultKt.throwOnFailure(obj);
                    result = result2;
                    mAThemeParkFromFacilityId = obj;
                }
                mAThemePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, OrionFlexModsReviewDetailsViewModel.this.crashHelper);
                if (mAThemePark != null || (oneSourceId = mAThemePark.getOneSourceId()) == null) {
                    str5 = "";
                } else {
                    str5 = oneSourceId;
                }
                orionFlexModificationOffer = OrionFlexModsReviewDetailsViewModel.this.offer;
                if (orionFlexModificationOffer != null) {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                    OrionFlexModsReviewAndConfirmNavOutputs orionFlexModsReviewAndConfirmNavOutputs = orionFlexModsReviewDetailsViewModel.navOutputs;
                    String str6 = orionFlexModsReviewDetailsViewModel.activeGuestId;
                    LocalDate date = orionFlexModificationOffer.getDate();
                    LocalTime startTime = orionFlexModificationOffer.getStartTime();
                    LocalTime endTime = orionFlexModificationOffer.getEndTime();
                    OrionProductType orionProductType = OrionProductType.FLEX;
                    orionFlexModsFacilityInfo2 = orionFlexModsReviewDetailsViewModel.facility;
                    if (orionFlexModsFacilityInfo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo2 = null;
                    }
                    String experienceName = orionFlexModsFacilityInfo2.getExperienceName();
                    Set set = CollectionsKt.toSet(orionFlexModsReviewDetailsViewModel.includedGuests);
                    orionFlexModsFacilityInfo3 = orionFlexModsReviewDetailsViewModel.facility;
                    if (orionFlexModsFacilityInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo3 = null;
                    }
                    String parkName = orionFlexModsFacilityInfo3.getParkName();
                    orionFlexModsReviewDetailsNavData2 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData2 = null;
                    }
                    OrionFacilityInfo facilityInfo = orionFlexModsReviewDetailsNavData2.getFacilityInfo();
                    String id = ((OrionModificationBooking) ((Result.Success) result).getData()).getId();
                    orionFlexModsReviewDetailsNavData3 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData3 = null;
                    }
                    boolean zIsOnboarded = orionFlexModsReviewDetailsNavData3.isOnboarded();
                    orionFlexModsReviewDetailsNavData4 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData4 = null;
                    }
                    LocalTime availTime = orionFlexModsReviewDetailsNavData4.getAvailTime();
                    orionFlexModsReviewDetailsNavData5 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData5 = null;
                    }
                    String completionDeeplink = orionFlexModsReviewDetailsNavData5.getCompletionDeeplink();
                    orionFlexModsReviewDetailsNavData6 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData6 = null;
                    }
                    CreateFlexModificationOfferRequestBody.ModificationType modificationType = orionFlexModsReviewDetailsNavData6.getModificationType().toModificationType();
                    OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper = orionFlexModsReviewDetailsViewModel.analyticsHelper;
                    mAEntitlementPlan2 = orionFlexModsReviewDetailsViewModel.originalPlanData;
                    if (mAEntitlementPlan2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                        mAEntitlementPlan2 = null;
                    }
                    LocalDateTime startDateTime = mAEntitlementPlan2.getStartDateTime();
                    orionFlexModsReviewDetailsNavData7 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData7 = null;
                    }
                    LocalTime availTime2 = orionFlexModsReviewDetailsNavData7.getAvailTime();
                    String str7 = orionFlexModsReviewDetailsViewModel.originalExperienceID;
                    String str8 = orionFlexModsReviewDetailsViewModel.originalExperienceName;
                    orionFlexModsReviewDetailsNavData8 = orionFlexModsReviewDetailsViewModel.navData;
                    if (orionFlexModsReviewDetailsNavData8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData8 = null;
                    }
                    String id2 = orionFlexModsReviewDetailsNavData8.getFacilityInfo().getId();
                    orionFlexModsFacilityInfo4 = orionFlexModsReviewDetailsViewModel.facility;
                    if (orionFlexModsFacilityInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo5 = null;
                    } else {
                        orionFlexModsFacilityInfo5 = orionFlexModsFacilityInfo4;
                    }
                    orionFlexModsReviewAndConfirmNavOutputs.navigateToConfirmation(new OrionFlexModsReviewAndConfirmNavigationScreenAction.SelectionIsConfirmed(str6, date, startTime, endTime, orionProductType, experienceName, set, parkName, str5, facilityInfo, id, zIsOnboarded, availTime, completionDeeplink, modificationType, orionFlexModsReviewDetailsAnalyticsHelper.getAnalyticsChangeDetailString(startDateTime, availTime2, str7, str8, id2, orionFlexModsFacilityInfo5.getExperienceName())));
                }
                error = UiState.NavigateToConfirmation.INSTANCE;
                r0Var2 = r0Var3;
                r0Var2.setValue(error);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            OrionFlexModsReviewDetailsViewModel.this._state.setValue(UiState.Loading.INSTANCE);
            OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper2 = OrionFlexModsReviewDetailsViewModel.this.analyticsHelper;
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer2 = OrionFlexModsReviewDetailsViewModel.this.modificationOffer;
            if (orionFlexModificationOffer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                orionFlexModificationOffer2 = null;
            }
            String id3 = orionFlexModificationOffer2.getId();
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo6 = OrionFlexModsReviewDetailsViewModel.this.facility;
            if (orionFlexModsFacilityInfo6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facility");
                orionFlexModsFacilityInfo6 = null;
            }
            String experienceName2 = orionFlexModsFacilityInfo6.getExperienceName();
            List<OrionGuestModel> list = OrionFlexModsReviewDetailsViewModel.this.eligibleGuests;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo7 = OrionFlexModsReviewDetailsViewModel.this.originalFacilityInfo;
            if (orionFlexModsFacilityInfo7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalFacilityInfo");
                orionFlexModsFacilityInfo = null;
            } else {
                orionFlexModsFacilityInfo = orionFlexModsFacilityInfo7;
            }
            MAItinerary.MAEntitlementPlan mAEntitlementPlan3 = OrionFlexModsReviewDetailsViewModel.this.originalPlanData;
            if (mAEntitlementPlan3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                mAEntitlementPlan = null;
            } else {
                mAEntitlementPlan = mAEntitlementPlan3;
            }
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer3 = OrionFlexModsReviewDetailsViewModel.this.offer;
            LocalTime startTime2 = orionFlexModificationOffer3 != null ? orionFlexModificationOffer3.getStartTime() : null;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData9 = OrionFlexModsReviewDetailsViewModel.this.navData;
            if (orionFlexModsReviewDetailsNavData9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData = null;
            } else {
                orionFlexModsReviewDetailsNavData = orionFlexModsReviewDetailsNavData9;
            }
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo8 = OrionFlexModsReviewDetailsViewModel.this.facility;
            if (orionFlexModsFacilityInfo8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facility");
                orionFlexModsFacilityInfo8 = null;
            }
            orionFlexModsReviewDetailsAnalyticsHelper2.trackStateReviewContinue(id3, experienceName2, list, OrionFlexModsReviewDetailsViewModel.this.ineligibleGuests, orionFlexModsFacilityInfo, mAEntitlementPlan, startTime2, orionFlexModsReviewDetailsNavData, orionFlexModsFacilityInfo8.getParkName(), OrionFlexModsReviewDetailsViewModel.this.getChangeDetail());
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer4 = OrionFlexModsReviewDetailsViewModel.this.offer;
            String id4 = orionFlexModificationOffer4 != null ? orionFlexModificationOffer4.getId() : null;
            r0 r0Var5 = OrionFlexModsReviewDetailsViewModel.this._state;
            if (id4 != null) {
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel2 = OrionFlexModsReviewDetailsViewModel.this;
                MAItinerary.MAEntitlementPlan mAEntitlementPlan4 = orionFlexModsReviewDetailsViewModel2.originalPlanData;
                if (mAEntitlementPlan4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                    mAEntitlementPlan4 = null;
                }
                List guests = mAEntitlementPlan4.getGuests();
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel3 = OrionFlexModsReviewDetailsViewModel.this;
                ArrayList<MAEntitlementGuestDetails> arrayList = new ArrayList();
                for (Object obj2 : guests) {
                    MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) obj2;
                    List list2 = orionFlexModsReviewDetailsViewModel3.includedGuests;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((OrionGuestModel) it.next()).getGuestId(), mAEntitlementGuestDetails.getGuestId())) {
                                arrayList.add(obj2);
                                break;
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (MAEntitlementGuestDetails mAEntitlementGuestDetails2 : arrayList) {
                    String planId = mAEntitlementGuestDetails2.getPlanId();
                    EntitlementBody entitlementBody = (planId == null || (bookingId = mAEntitlementGuestDetails2.getBookingId()) == null) ? null : new EntitlementBody(planId, bookingId);
                    if (entitlementBody != null) {
                        arrayList2.add(entitlementBody);
                    }
                }
                orionFlexModsReviewDetailsViewModel2.existingEntitlements = arrayList2;
                OrionEncryptionContent orionEncryptionContent = OrionFlexModsReviewDetailsViewModel.this.encryptionContent;
                Map publicKeys = orionEncryptionContent != null ? orionEncryptionContent.getPublicKeys() : null;
                OrionEncryptionContent orionEncryptionContent2 = OrionFlexModsReviewDetailsViewModel.this.encryptionContent;
                String str9 = (orionEncryptionContent2 == null || (version = orionEncryptionContent2.getVersion()) == null) ? "" : version;
                String str10 = (publicKeys == null || (str4 = (String) publicKeys.get(str9)) == null) ? "" : str4;
                OrionFlexModsBookingRepository orionFlexModsBookingRepository = OrionFlexModsReviewDetailsViewModel.this.flexModsBookingRepository;
                List list3 = OrionFlexModsReviewDetailsViewModel.this.existingEntitlements;
                List list4 = OrionFlexModsReviewDetailsViewModel.this.excludedGuests;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((OrionGuestModel) it2.next()).getGuestId());
                }
                OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData10 = OrionFlexModsReviewDetailsViewModel.this.navData;
                if (orionFlexModsReviewDetailsNavData10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionFlexModsReviewDetailsNavData10 = null;
                }
                CreateModificationFlexBookingRequestBodyV2.ModificationType bookingModificationType = orionFlexModsReviewDetailsNavData10.getModificationType().toBookingModificationType();
                LocalDate localDate = TimeExtensionsKt.toLocalDate(OrionFlexModsReviewDetailsViewModel.this.time);
                String str11 = id4;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str11);
                this.L$1 = SpillingKt.nullOutSpilledVariable(publicKeys);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str9);
                this.L$3 = SpillingKt.nullOutSpilledVariable(str10);
                this.L$4 = r0Var5;
                this.label = 1;
                r0Var = r0Var5;
                objCreateModificationBooking = orionFlexModsBookingRepository.createModificationBooking(str11, list3, arrayList3, bookingModificationType, localDate, str10, str9, this);
                if (objCreateModificationBooking != coroutine_suspended) {
                    str = str11;
                    str2 = str10;
                    str3 = str9;
                    map = publicKeys;
                }
                return coroutine_suspended;
            }
            r0Var = r0Var5;
            error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
            r0Var2 = r0Var;
            r0Var2.setValue(error);
            return Unit.INSTANCE;
            Result result3 = (Result) objCreateModificationBooking;
            if (!(result3 instanceof Result.Success)) {
                if (!(result3 instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = OrionFlexModsReviewDetailsViewModel.this.onCreateBookingFailed((Result.Failure) result3);
                r0Var2 = r0Var;
                r0Var2.setValue(error);
                return Unit.INSTANCE;
            }
            MAFacilityRepository mAFacilityRepository = OrionFlexModsReviewDetailsViewModel.this.facilityRepository;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData11 = OrionFlexModsReviewDetailsViewModel.this.navData;
            if (orionFlexModsReviewDetailsNavData11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData11 = null;
            }
            String dbId = orionFlexModsReviewDetailsNavData11.getFacilityInfo().getDbId();
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(map);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$4 = result3;
            this.L$5 = r0Var;
            this.label = 2;
            mAThemeParkFromFacilityId = mAFacilityRepository.getMAThemeParkFromFacilityId(dbId, this);
            if (mAThemeParkFromFacilityId != coroutine_suspended) {
                result = result3;
                r0Var3 = r0Var;
                mAThemePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, OrionFlexModsReviewDetailsViewModel.this.crashHelper);
                if (mAThemePark != null) {
                    str5 = "";
                } else {
                    str5 = "";
                }
                orionFlexModificationOffer = OrionFlexModsReviewDetailsViewModel.this.offer;
                if (orionFlexModificationOffer != null) {
                    OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel4 = OrionFlexModsReviewDetailsViewModel.this;
                    OrionFlexModsReviewAndConfirmNavOutputs orionFlexModsReviewAndConfirmNavOutputs2 = orionFlexModsReviewDetailsViewModel4.navOutputs;
                    String str12 = orionFlexModsReviewDetailsViewModel4.activeGuestId;
                    LocalDate date2 = orionFlexModificationOffer.getDate();
                    LocalTime startTime3 = orionFlexModificationOffer.getStartTime();
                    LocalTime endTime2 = orionFlexModificationOffer.getEndTime();
                    OrionProductType orionProductType2 = OrionProductType.FLEX;
                    orionFlexModsFacilityInfo2 = orionFlexModsReviewDetailsViewModel4.facility;
                    if (orionFlexModsFacilityInfo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo2 = null;
                    }
                    String experienceName3 = orionFlexModsFacilityInfo2.getExperienceName();
                    Set set2 = CollectionsKt.toSet(orionFlexModsReviewDetailsViewModel4.includedGuests);
                    orionFlexModsFacilityInfo3 = orionFlexModsReviewDetailsViewModel4.facility;
                    if (orionFlexModsFacilityInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo3 = null;
                    }
                    String parkName2 = orionFlexModsFacilityInfo3.getParkName();
                    orionFlexModsReviewDetailsNavData2 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData2 = null;
                    }
                    OrionFacilityInfo facilityInfo2 = orionFlexModsReviewDetailsNavData2.getFacilityInfo();
                    String id5 = ((OrionModificationBooking) ((Result.Success) result).getData()).getId();
                    orionFlexModsReviewDetailsNavData3 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData3 = null;
                    }
                    boolean zIsOnboarded2 = orionFlexModsReviewDetailsNavData3.isOnboarded();
                    orionFlexModsReviewDetailsNavData4 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData4 = null;
                    }
                    LocalTime availTime3 = orionFlexModsReviewDetailsNavData4.getAvailTime();
                    orionFlexModsReviewDetailsNavData5 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData5 = null;
                    }
                    String completionDeeplink2 = orionFlexModsReviewDetailsNavData5.getCompletionDeeplink();
                    orionFlexModsReviewDetailsNavData6 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData6 = null;
                    }
                    CreateFlexModificationOfferRequestBody.ModificationType modificationType2 = orionFlexModsReviewDetailsNavData6.getModificationType().toModificationType();
                    OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper3 = orionFlexModsReviewDetailsViewModel4.analyticsHelper;
                    mAEntitlementPlan2 = orionFlexModsReviewDetailsViewModel4.originalPlanData;
                    if (mAEntitlementPlan2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                        mAEntitlementPlan2 = null;
                    }
                    LocalDateTime startDateTime2 = mAEntitlementPlan2.getStartDateTime();
                    orionFlexModsReviewDetailsNavData7 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData7 = null;
                    }
                    LocalTime availTime4 = orionFlexModsReviewDetailsNavData7.getAvailTime();
                    String str13 = orionFlexModsReviewDetailsViewModel4.originalExperienceID;
                    String str14 = orionFlexModsReviewDetailsViewModel4.originalExperienceName;
                    orionFlexModsReviewDetailsNavData8 = orionFlexModsReviewDetailsViewModel4.navData;
                    if (orionFlexModsReviewDetailsNavData8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionFlexModsReviewDetailsNavData8 = null;
                    }
                    String id6 = orionFlexModsReviewDetailsNavData8.getFacilityInfo().getId();
                    orionFlexModsFacilityInfo4 = orionFlexModsReviewDetailsViewModel4.facility;
                    if (orionFlexModsFacilityInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facility");
                        orionFlexModsFacilityInfo5 = null;
                    } else {
                        orionFlexModsFacilityInfo5 = orionFlexModsFacilityInfo4;
                    }
                    orionFlexModsReviewAndConfirmNavOutputs2.navigateToConfirmation(new OrionFlexModsReviewAndConfirmNavigationScreenAction.SelectionIsConfirmed(str12, date2, startTime3, endTime2, orionProductType2, experienceName3, set2, parkName2, str5, facilityInfo2, id5, zIsOnboarded2, availTime3, completionDeeplink2, modificationType2, orionFlexModsReviewDetailsAnalyticsHelper3.getAnalyticsChangeDetailString(startDateTime2, availTime4, str13, str14, id6, orionFlexModsFacilityInfo5.getExperienceName())));
                }
                error = UiState.NavigateToConfirmation.INSTANCE;
                r0Var2 = r0Var3;
                r0Var2.setValue(error);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$onCreateBookingFailed$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01052 extends FunctionReferenceImpl implements Function1<BannerAction, Unit> {
        C01052(Object obj) {
            super(1, obj, OrionFlexModsReviewDetailsViewModel.class, "handleBannerRetry", "handleBannerRetry(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((BannerAction) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(BannerAction bannerAction) {
            Intrinsics.checkNotNullParameter(bannerAction, "p0");
            ((OrionFlexModsReviewDetailsViewModel) ((CallableReference) this).receiver).handleBannerRetry(bannerAction);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$onPartyUpdated$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$onPartyUpdated$2", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {899}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01062 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01062(Continuation<? super C01062> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C01062(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = OrionFlexModsReviewDetailsViewModel.this._state;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objDisplayOffer = orionFlexModsReviewDetailsViewModel.displayOffer(this);
                if (objDisplayOffer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objDisplayOffer;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$refreshDisplayOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$refreshDisplayOffer$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {904}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01071(Continuation<? super C01071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C01071(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = OrionFlexModsReviewDetailsViewModel.this._state;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objDisplayOffer = orionFlexModsReviewDetailsViewModel.displayOffer(this);
                if (objDisplayOffer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objDisplayOffer;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$retryOfferCreation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewModel$retryOfferCreation$1", f = "OrionFlexModsReviewDetailsViewModel.kt", i = {}, l = {694}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01081(Continuation<? super C01081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsReviewDetailsViewModel.this.new C01081(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionFlexModsReviewDetailsViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                r0 r0Var2 = OrionFlexModsReviewDetailsViewModel.this._state;
                OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel = OrionFlexModsReviewDetailsViewModel.this;
                String str = orionFlexModsReviewDetailsViewModel.activeGuestId;
                List list = OrionFlexModsReviewDetailsViewModel.this.createOfferEligibleGuestIds;
                List list2 = OrionFlexModsReviewDetailsViewModel.this.createOfferIneligibleGuests;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objCreateModificationOffer = orionFlexModsReviewDetailsViewModel.createModificationOffer(str, list, list2, this);
                if (objCreateModificationOffer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCreateModificationOffer;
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
    public OrionFlexModsReviewDetailsViewModel(@NotNull x xVar, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionFlexModsBookingRepository orionFlexModsBookingRepository, @NotNull OrionFlexModsOfferRepository orionFlexModsOfferRepository, @NotNull OrionPlanRepository orionPlanRepository, @NotNull OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent> orionScreenContentRepository, @NotNull OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, @NotNull OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, @NotNull OrionFlexModsChangePartyScreenNavigator orionFlexModsChangePartyScreenNavigator, @NotNull OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper, @NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, @NotNull OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase, @NotNull MAFacilityToOrionFlexModsFacilityInfo mAFacilityToOrionFlexModsFacilityInfo, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull OrionDeleteFlexModsOfferUseCase orionDeleteFlexModsOfferUseCase, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionFlexModsReviewAndConfirmNavOutputs orionFlexModsReviewAndConfirmNavOutputs, @NotNull OrionEntitlementGuestDetailsToUiGuestModelMapper orionEntitlementGuestDetailsToUiGuestModelMapper, @NotNull MAScreenContentSuspendRepository<OrionEncryptionContent> mAScreenContentSuspendRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionFlexModsBookingRepository, "flexModsBookingRepository");
        Intrinsics.checkNotNullParameter(orionFlexModsOfferRepository, "modificationOfferRepository");
        Intrinsics.checkNotNullParameter(orionPlanRepository, "planRepository");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        Intrinsics.checkNotNullParameter(orionFlexModsChangePartyScreenNavigator, "changePartyScreenNavigator");
        Intrinsics.checkNotNullParameter(orionGuestModelToMAPartyGuestModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "orionGuestModelMapper");
        Intrinsics.checkNotNullParameter(orionFetchFlexPlanInformationUseCase, "itineraryCachePlanInformationUseCase");
        Intrinsics.checkNotNullParameter(mAFacilityToOrionFlexModsFacilityInfo, "flexModsFacilityInfoMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionDeleteFlexModsOfferUseCase, "orionDeleteFlexModsOfferUseCase");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(orionFlexModsReviewAndConfirmNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(orionEntitlementGuestDetailsToUiGuestModelMapper, "detailsToGuestModelMapper");
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "encryptionContentRepo");
        this.time = xVar;
        this.facilityRepository = mAFacilityRepository;
        this.flexModsBookingRepository = orionFlexModsBookingRepository;
        this.modificationOfferRepository = orionFlexModsOfferRepository;
        this.planRepository = orionPlanRepository;
        this.contentRepository = orionScreenContentRepository;
        this.viewTypeFactory = orionFlexModsReviewDetailsViewTypeFactory;
        this.legalDetailsScreenNavigator = orionLegalDetailsScreenNavigator;
        this.changePartyScreenNavigator = orionFlexModsChangePartyScreenNavigator;
        this.guestsMapper = orionGuestModelToMAPartyGuestModelMapper;
        this.authenticationManager = fVar;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.analyticsHelper = orionFlexModsReviewDetailsAnalyticsHelper;
        this.orionGuestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
        this.itineraryCachePlanInformationUseCase = orionFetchFlexPlanInformationUseCase;
        this.flexModsFacilityInfoMapper = mAFacilityToOrionFlexModsFacilityInfo;
        this.crashHelper = oVar;
        this.orionDeleteFlexModsOfferUseCase = orionDeleteFlexModsOfferUseCase;
        this.screenNavigationHelper = screenNavigationHelper;
        this.navOutputs = orionFlexModsReviewAndConfirmNavOutputs;
        this.detailsToGuestModelMapper = orionEntitlementGuestDetailsToUiGuestModelMapper;
        this.encryptionContentRepo = mAScreenContentSuspendRepository;
        this._state = new r0<>();
        this.eligibleGuests = CollectionsKt.emptyList();
        this.ineligibleGuests = CollectionsKt.emptyList();
        this.existingEntitlements = CollectionsKt.emptyList();
        this.includedGuests = CollectionsKt.emptyList();
        this.excludedGuests = CollectionsKt.emptyList();
        this.createdOfferViewTypes = CollectionsKt.emptyList();
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        this.createOfferEligibleGuestIds = CollectionsKt.emptyList();
        this.createOfferIneligibleGuests = CollectionsKt.emptyList();
        this.originalExperienceName = "";
        this.originalExperienceID = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createModificationOffer(String str, List<String> list, List<IneligibleGuest> list2, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(list, this, str, list2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object displayOffer(Continuation<? super UiState> continuation) throws NoWhenBranchMatchedException {
        C00961 c00961;
        OrionFlexModsReviewDetailsViewTypeFactory.ScreenState createdOffer;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo2;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo3;
        if (continuation instanceof C00961) {
            c00961 = (C00961) continuation;
            int i = c00961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00961.label = i - Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuation);
            }
        } else {
            c00961 = new C00961(continuation);
        }
        Object originalFooterType = c00961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00961.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(originalFooterType);
            c00961.label = 1;
            originalFooterType = getOriginalFooterType(c00961);
            if (originalFooterType == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(originalFooterType);
        }
        OrionReviewOriginalFooterType orionReviewOriginalFooterType = (OrionReviewOriginalFooterType) originalFooterType;
        if (this.includedGuests.isEmpty()) {
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
            if (orionFlexModsReviewOrderScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionFlexModsReviewOrderScreenContent = null;
            }
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo4 = this.facility;
            if (orionFlexModsFacilityInfo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facility");
                orionFlexModsFacilityInfo3 = null;
            } else {
                orionFlexModsFacilityInfo3 = orionFlexModsFacilityInfo4;
            }
            createdOffer = new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.AllGuestsIneligible(orionFlexModsReviewOrderScreenContent, orionFlexModsFacilityInfo3, this.ineligibleGuests, new OrionFlexModsReviewDetailsViewModel$displayOffer$state$1(this), this.usesAdmissionTypeIcons, orionReviewOriginalFooterType);
        } else {
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = this.screenContent;
            if (orionFlexModsReviewOrderScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionFlexModsReviewOrderScreenContent2 = null;
            }
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer = this.modificationOffer;
            if (orionFlexModificationOffer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                orionFlexModificationOffer = null;
            }
            LocalDate date = orionFlexModificationOffer.getDate();
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer2 = this.modificationOffer;
            if (orionFlexModificationOffer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                orionFlexModificationOffer2 = null;
            }
            LocalTime startTime = orionFlexModificationOffer2.getStartTime();
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer3 = this.modificationOffer;
            if (orionFlexModificationOffer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                orionFlexModificationOffer3 = null;
            }
            LocalTime endTime = orionFlexModificationOffer3.getEndTime();
            OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer4 = this.modificationOffer;
            if (orionFlexModificationOffer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationOffer");
                orionFlexModificationOffer4 = null;
            }
            OrionTextWithIcon warningTextWithIcon = getWarningTextWithIcon(orionFlexModificationOffer4.getChangeStatus());
            List list = CollectionsKt.toList(this.guestsMapper.invoke(CollectionsKt.toSet(this.includedGuests)));
            List<OrionGuestModel> list2 = this.ineligibleGuests;
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo5 = this.facility;
            if (orionFlexModsFacilityInfo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facility");
                orionFlexModsFacilityInfo = null;
            } else {
                orionFlexModsFacilityInfo = orionFlexModsFacilityInfo5;
            }
            createdOffer = new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.CreatedOffer(orionFlexModsReviewOrderScreenContent2, date, startTime, endTime, warningTextWithIcon, list, list2, orionFlexModsFacilityInfo, new OrionFlexModsReviewDetailsViewModel$displayOffer$state$2(this), new OrionFlexModsReviewDetailsViewModel$displayOffer$state$3(this), new OrionFlexModsReviewDetailsViewModel$displayOffer$state$4(this), new OrionFlexModsReviewDetailsViewModel$displayOffer$state$5(this), this.usesAdmissionTypeIcons, orionReviewOriginalFooterType);
        }
        OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper = this.analyticsHelper;
        String changeDetail = getChangeDetail();
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.navData;
        if (orionFlexModsReviewDetailsNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData = null;
        }
        String experienceId = orionFlexModsReviewDetailsNavData.getExperienceId();
        int size = this.eligibleGuests.size();
        int size2 = this.eligibleGuests.size();
        int size3 = this.ineligibleGuests.size();
        String ineligibleReasonGroup = this.analyticsHelper.getIneligibleReasonGroup(this.ineligibleGuests);
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = this.navData;
        if (orionFlexModsReviewDetailsNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData2 = null;
        }
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo6 = this.facility;
        if (orionFlexModsFacilityInfo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facility");
            orionFlexModsFacilityInfo2 = null;
        } else {
            orionFlexModsFacilityInfo2 = orionFlexModsFacilityInfo6;
        }
        orionFlexModsReviewDetailsAnalyticsHelper.trackStateReviewScreenLoad(experienceId, changeDetail, size2, size3, ineligibleReasonGroup, size, orionFlexModsReviewDetailsNavData2, orionFlexModsFacilityInfo2);
        Result.Success successInvoke = this.viewTypeFactory.invoke(createdOffer);
        if (successInvoke instanceof Result.Success) {
            List<? extends MADiffUtilAdapterItem> list3 = (List) successInvoke.getData();
            this.createdOfferViewTypes = list3;
            return createdOffer instanceof OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.CreatedOffer ? new UiState.OfferFound(list3) : new UiState.AllGuestsIneligible(list3);
        }
        if (successInvoke instanceof Result.Failure) {
            return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchContentAndContinueInit() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00971(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionFlexModsReviewOrderScreenContent>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C00982(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAllGuestsIneligibleUiState(OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, List<OrionGuestModel> list, Continuation<? super UiState> continuation) throws NoWhenBranchMatchedException {
        C00991 c00991;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2;
        List<OrionGuestModel> list2;
        Function0 function0;
        boolean z;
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
        Object obj = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00991.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            OrionFlexModsFacilityInfo orionFlexModsFacilityInfo2 = this.facility;
            if (orionFlexModsFacilityInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facility");
                orionFlexModsFacilityInfo2 = null;
            }
            orionFlexModsFacilityInfo = orionFlexModsFacilityInfo2;
            OrionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$screenState$1 orionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$screenState$1 = new OrionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$screenState$1(this);
            boolean z2 = this.usesAdmissionTypeIcons;
            c00991.L$0 = SpillingKt.nullOutSpilledVariable(orionFlexModsReviewOrderScreenContent);
            c00991.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c00991.L$2 = orionFlexModsReviewOrderScreenContent;
            c00991.L$3 = orionFlexModsFacilityInfo;
            c00991.L$4 = list;
            c00991.L$5 = orionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$screenState$1;
            c00991.Z$0 = z2;
            c00991.label = 1;
            Object originalFooterType = getOriginalFooterType(c00991);
            if (originalFooterType == coroutine_suspended) {
                return coroutine_suspended;
            }
            orionFlexModsReviewOrderScreenContent2 = orionFlexModsReviewOrderScreenContent;
            list2 = list;
            function0 = orionFlexModsReviewDetailsViewModel$getAllGuestsIneligibleUiState$screenState$1;
            obj = originalFooterType;
            z = z2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c00991.Z$0;
            Function0 function1 = (Function0) c00991.L$5;
            List<OrionGuestModel> list3 = (List) c00991.L$4;
            orionFlexModsFacilityInfo = (OrionFlexModsFacilityInfo) c00991.L$3;
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent3 = (OrionFlexModsReviewOrderScreenContent) c00991.L$2;
            ResultKt.throwOnFailure(obj);
            z = z3;
            function0 = function1;
            list2 = list3;
            orionFlexModsReviewOrderScreenContent2 = orionFlexModsReviewOrderScreenContent3;
        }
        Result.Success successInvoke = this.viewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.AllGuestsIneligible(orionFlexModsReviewOrderScreenContent2, orionFlexModsFacilityInfo, list2, function0, z, (OrionReviewOriginalFooterType) obj));
        if (successInvoke instanceof Result.Success) {
            List<? extends MADiffUtilAdapterItem> list4 = (List) successInvoke.getData();
            this.createdOfferViewTypes = list4;
            return new UiState.AllGuestsIneligible(list4);
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getChangeDetail() {
        MAItinerary.MAEntitlementPlan mAEntitlementPlan = this.originalPlanData;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo = null;
        if (mAEntitlementPlan == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
            mAEntitlementPlan = null;
        }
        LocalDateTime startDateTime = mAEntitlementPlan.getStartDateTime();
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = startDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.navData;
        if (orionFlexModsReviewDetailsNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData = null;
        }
        String str2 = orionFlexModsReviewDetailsNavData.getAvailTime().format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        String str3 = this.originalExperienceID;
        String str4 = this.originalExperienceName;
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = this.navData;
        if (orionFlexModsReviewDetailsNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData2 = null;
        }
        String id = orionFlexModsReviewDetailsNavData2.getFacilityInfo().getId();
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo2 = this.facility;
        if (orionFlexModsFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facility");
        } else {
            orionFlexModsFacilityInfo = orionFlexModsFacilityInfo2;
        }
        return "Existing_" + str3 + "_" + str4 + "_" + str + ":Select_" + id + "_" + orionFlexModsFacilityInfo.getExperienceName() + "_" + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<IneligibleGuest> getIneligibleGuestIdsWithConflictList(List<MAEntitlementGuestDetails> itineraryCacheGuests, Set<String> guestIds) {
        List<MAEntitlementGuestDetails> list = itineraryCacheGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MAEntitlementGuestDetails) it.next()).getGuestId());
        }
        Set setMinus = SetsKt.minus(guestIds, CollectionsKt.toSet(arrayList));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((MAEntitlementGuestDetails) obj).getCanModify()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((MAEntitlementGuestDetails) it2.next()).getGuestId());
        }
        Set setPlus = SetsKt.plus(setMinus, CollectionsKt.toSet(arrayList3));
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setPlus, 10));
        Iterator it3 = setPlus.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new IneligibleGuest((String) it3.next(), "INELIGIBLE_TO_MODIFY"));
        }
        return arrayList4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<OrionGuestModel> getIneligibleGuests(List<IneligibleGuest> ineligibleGuestIdWithConflictList) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (IneligibleGuest ineligibleGuest : ineligibleGuestIdWithConflictList) {
            MAItinerary.MAEntitlementPlan mAEntitlementPlan = this.originalPlanData;
            if (mAEntitlementPlan == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                mAEntitlementPlan = null;
            }
            Iterator it = mAEntitlementPlan.getGuests().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(ineligibleGuest.getGuestId(), ((MAEntitlementGuestDetails) next).getGuestId()));
            MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) next;
            OrionGuestModel map = mAEntitlementGuestDetails != null ? this.detailsToGuestModelMapper.map(mAEntitlementGuestDetails, new com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible(ineligibleGuest.getConflictType(), (String) null, 2, (DefaultConstructorMarker) null)) : null;
            if (map != null) {
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getOriginalFooterType(Continuation<? super OrionReviewOriginalFooterType> continuation) throws NoWhenBranchMatchedException {
        C01001 c01001;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object objFindWithIdSuspend = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01001.label;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.navData;
            if (orionFlexModsReviewDetailsNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionFlexModsReviewDetailsNavData = null;
            }
            String facilityDbId = orionFlexModsReviewDetailsNavData.getOriginalPlan().getFacilityDbId();
            c01001.label = 1;
            objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(facilityDbId, c01001);
            if (objFindWithIdSuspend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFindWithIdSuspend);
        }
        MAFacility mAFacility = (MAFacility) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objFindWithIdSuspend);
        if (mAFacility != null) {
            this.originalExperienceName = mAFacility.getName();
            this.originalExperienceID = mAFacility.getOneSourceId();
            OrionFlexModsFacilityInfo map = this.flexModsFacilityInfoMapper.map(mAFacility);
            if (map != null) {
                this.originalFacilityInfo = map;
                OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = this.navData;
                if (orionFlexModsReviewDetailsNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionFlexModsReviewDetailsNavData2 = null;
                }
                int i3 = WhenMappings.$EnumSwitchMapping$0[orionFlexModsReviewDetailsNavData2.getModificationType().ordinal()];
                if (i3 == 1) {
                    OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = this.screenContent;
                    if (orionFlexModsReviewOrderScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionFlexModsReviewOrderScreenContent2 = null;
                    }
                    String text = orionFlexModsReviewOrderScreenContent2.getOriginalExperienceSection().getHeaderTime().getText();
                    String experienceName = map.getExperienceName();
                    String originalRedeemBetween = getOriginalRedeemBetween();
                    String partySize = getPartySize();
                    OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent3 = this.screenContent;
                    if (orionFlexModsReviewOrderScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent3;
                    }
                    return new OrionReviewOriginalFooterType.OrionReviewOriginalTimeFooter(text, experienceName, originalRedeemBetween, partySize, orionFlexModsReviewOrderScreenContent.getOriginalExperienceSection().getDescription().getText());
                }
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent4 = this.screenContent;
                if (orionFlexModsReviewOrderScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionFlexModsReviewOrderScreenContent4 = null;
                }
                String text2 = orionFlexModsReviewOrderScreenContent4.getOriginalExperienceSection().getHeaderExperience().getText();
                String experienceName2 = map.getExperienceName();
                String originalRedeemBetween2 = getOriginalRedeemBetween();
                String partySize2 = getPartySize();
                OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent5 = this.screenContent;
                if (orionFlexModsReviewOrderScreenContent5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionFlexModsReviewOrderScreenContent5 = null;
                }
                String text3 = orionFlexModsReviewOrderScreenContent5.getOriginalExperienceSection().getDescription().getText();
                OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData3 = this.navData;
                if (orionFlexModsReviewDetailsNavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionFlexModsReviewDetailsNavData3 = null;
                }
                String imageUrl = orionFlexModsReviewDetailsNavData3.getOriginalPlan().getImageUrl();
                if (imageUrl == null) {
                    imageUrl = "";
                }
                return new OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter(text2, experienceName2, originalRedeemBetween2, partySize2, text3, new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageUrl, Boxing.boxInt(R.drawable.mdx_default_avatar), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
            }
        }
        return null;
    }

    private final String getOriginalRedeemBetween() {
        MAItinerary.MAEntitlementPlan mAEntitlementPlan = this.originalPlanData;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = null;
        if (mAEntitlementPlan == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
            mAEntitlementPlan = null;
        }
        LocalDateTime startDateTime = mAEntitlementPlan.getStartDateTime();
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = startDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        MAItinerary.MAEntitlementPlan mAEntitlementPlan2 = this.originalPlanData;
        if (mAEntitlementPlan2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
            mAEntitlementPlan2 = null;
        }
        LocalDateTime endDateTime = mAEntitlementPlan2.getEndDateTime();
        String str2 = endDateTime != null ? endDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern()) : null;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent2;
        }
        return StringsKt.replace$default(orionFlexModsReviewOrderScreenContent.getOriginalExperienceSection().getRedeemWindow().getText(), "{timeRange}", str + " – " + str2, false, 4, (Object) null);
    }

    private final String getPartySize() {
        int size;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = null;
        if (this.includedGuests.isEmpty()) {
            size = 0;
        } else {
            MAItinerary.MAEntitlementPlan mAEntitlementPlan = this.originalPlanData;
            if (mAEntitlementPlan == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
                mAEntitlementPlan = null;
            }
            size = mAEntitlementPlan.getGuests().size();
        }
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent2;
        }
        return StringsKt.replace$default(orionFlexModsReviewOrderScreenContent.getOriginalExperienceSection().getPartyCount().getText(), "{partyCount}", String.valueOf(size), false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAReviewSelectionExpandedPlansListView.ContainerState getPlanContainerState() {
        return this.planContainerState;
    }

    private final f2 getPlans(OrionModificationOffer.OrionFlexModificationOffer bookingOffer) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01011(bookingOffer, this, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionTextWithIcon getWarningTextWithIcon(OfferChangeStatusDTO status) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = null;
        if (i == 1) {
            OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = this.screenContent;
            if (orionFlexModsReviewOrderScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent2;
            }
            return (OrionTextWithIcon) orionFlexModsReviewOrderScreenContent.getOfferTime().getState().get(OfferChangeStatusDTO.CHANGED.getValue());
        }
        if (i != 2) {
            if (i == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent3 = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsReviewOrderScreenContent = orionFlexModsReviewOrderScreenContent3;
        }
        return (OrionTextWithIcon) orionFlexModsReviewOrderScreenContent.getOfferTime().getState().get(OfferChangeStatusDTO.PARK_HOPPING.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBannerRetry(BannerAction action) {
        if (action instanceof BannerAction.Retry) {
            loadReviewDetails(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanFailure(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.OfferFoundWithPlanServiceFailure(orionFlexModsReviewOrderScreenContent, offerViewTypes, new OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$2(this), new OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$1(this), new OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$3(this)));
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
        OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory = this.viewTypeFactory;
        List list2 = (List) success.getData();
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.OfferFoundWithPlansRetrieved(orionFlexModsReviewOrderScreenContent, list, list2, new OrionFlexModsReviewDetailsViewModel$handlePlanSuccess$viewTypeResult$2(this), new OrionFlexModsReviewDetailsViewModel$handlePlanSuccess$viewTypeResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            return new UiState.PlanStateUpdated((List) successInvoke.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    public static /* synthetic */ void loadReviewDetails$default(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        orionFlexModsReviewDetailsViewModel.loadReviewDetails(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangePartyCtaClicked() {
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        this.analyticsHelper.trackActionChangeParty();
        OrionFlexModsChangePartyScreenNavigator orionFlexModsChangePartyScreenNavigator = this.changePartyScreenNavigator;
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.navData;
        MAItinerary.MAEntitlementPlan mAEntitlementPlan = null;
        if (orionFlexModsReviewDetailsNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData = null;
        }
        OrionFacilityInfo facilityInfo = orionFlexModsReviewDetailsNavData.getFacilityInfo();
        OrionProductType orionProductType = OrionProductType.FLEX;
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData2 = this.navData;
        if (orionFlexModsReviewDetailsNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData2 = null;
        }
        OrionFlexModificationType modificationType = orionFlexModsReviewDetailsNavData2.getModificationType();
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData3 = this.navData;
        if (orionFlexModsReviewDetailsNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData3 = null;
        }
        LocalTime availTime = orionFlexModsReviewDetailsNavData3.getAvailTime();
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData4 = this.navData;
        if (orionFlexModsReviewDetailsNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionFlexModsReviewDetailsNavData4 = null;
        }
        String completionDeeplink = orionFlexModsReviewDetailsNavData4.getCompletionDeeplink();
        List<OrionGuestModel> list = this.includedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<OrionGuestModel> list2 = this.eligibleGuests;
        List<OrionGuestModel> list3 = this.ineligibleGuests;
        boolean zIsOnboardedToday = this.orionGenieOnboarding.isOnboardedToday();
        String str = this.originalExperienceID;
        String str2 = this.originalExperienceName;
        MAItinerary.MAEntitlementPlan mAEntitlementPlan2 = this.originalPlanData;
        if (mAEntitlementPlan2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalPlanData");
        } else {
            mAEntitlementPlan = mAEntitlementPlan2;
        }
        orionFlexModsChangePartyScreenNavigator.navigateToChangeParty(new OrionFlexModsChangePartyActivity.OrionFlexModsChangePartyConfig(facilityInfo, orionProductType, modificationType, null, availTime, completionDeeplink, set, list2, list3, zIsOnboardedToday, true, str, str2, mAEntitlementPlan.getStartDateTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContainerStateChange() throws NoWhenBranchMatchedException {
        MAReviewSelectionExpandedPlansListView.ContainerState containerState;
        int i = WhenMappings.$EnumSwitchMapping$2[this.planContainerState.ordinal()];
        if (i == 1) {
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        }
        this.planContainerState = containerState;
        OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer = this.offer;
        OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper = this.analyticsHelper;
        MAReviewSelectionExpandedPlansListView.ContainerState containerState2 = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        orionFlexModsReviewDetailsAnalyticsHelper.trackStateReviewPlansDuringThisTime(containerState == containerState2);
        if (this.planContainerState != containerState2 || orionFlexModificationOffer == null || this.hasExpandedPlansBefore) {
            return;
        }
        this.hasExpandedPlansBefore = true;
        getPlans(orionFlexModificationOffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UiState onCreateBookingFailed(Result.Failure result) {
        Exception exception = result.getException();
        if (!(exception instanceof OfferExpiredException)) {
            if (exception instanceof InternalServerErrorException) {
                return new UiState.Error(new OrionErrors.General(true), result.getException(), new C01052(this));
            }
            return exception instanceof OfferConflictException ? new UiState.Error(new OrionErrors.General(false), result.getException(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.l
                public final Object invoke(Object obj) {
                    return OrionFlexModsReviewDetailsViewModel.onCreateBookingFailed$lambda$1(this.a, (BannerAction) obj);
                }
            }) : new UiState.Error(new OrionErrors.General(false), result.getException(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.m
                public final Object invoke(Object obj) {
                    return OrionFlexModsReviewDetailsViewModel.onCreateBookingFailed$lambda$2(this.a, (BannerAction) obj);
                }
            });
        }
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent2 = null;
        if (orionFlexModsReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent = null;
        }
        String title = orionFlexModsReviewOrderScreenContent.getOfferNotAvailableError().getTitle();
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent3 = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent3 = null;
        }
        String description = orionFlexModsReviewOrderScreenContent3.getOfferNotAvailableError().getDescription();
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent4 = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionFlexModsReviewOrderScreenContent2 = orionFlexModsReviewOrderScreenContent4;
        }
        return new UiState.ShowErrorDialog(new OrionReviewOrderContent.OrionOfferNotAvailableDialog(title, description, orionFlexModsReviewOrderScreenContent2.getOfferNotAvailableError().getConfirmationButton()), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.k
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateBookingFailed$lambda$1(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        orionFlexModsReviewDetailsViewModel.screenNavigationHelper.setResultCodeAndFinishContainingActivity(OrionFlexModsReviewAndConfirmActivity.MODS_FLOW_MODIFICATION_CONFLICT_RESULT_CODE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateBookingFailed$lambda$2(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        orionFlexModsReviewDetailsViewModel.screenNavigationHelper.finishContainingActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked() {
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        this.analyticsHelper.trackStateReviewSeeImportantDetails();
        this.legalDetailsScreenNavigator.navigateToLegalDetails("FLEX", OrionAnalyticsProductType.FLEX_MODS);
    }

    private final f2 retryOfferCreation() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01081(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPlansCall() {
        OrionModificationOffer.OrionFlexModificationOffer orionFlexModificationOffer = this.offer;
        if (orionFlexModificationOffer != null) {
            getPlans(orionFlexModificationOffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showOfferNotFound(Result.Failure offerResult, OrionFlexModsReviewOrderScreenContent screenContent) throws NoWhenBranchMatchedException {
        if (!(offerResult.getException() instanceof OfferNotFoundException)) {
            return showUnableToDisplay();
        }
        OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo = this.facility;
        if (orionFlexModsFacilityInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facility");
            orionFlexModsFacilityInfo = null;
        }
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.OfferNotFound(screenContent, orionFlexModsFacilityInfo));
        if (successInvoke instanceof Result.Success) {
            return new UiState.OfferNotAvailable(screenContent.getSoldOutError().getScreenTitle(), (List) successInvoke.getData());
        }
        if (successInvoke instanceof Result.Failure) {
            return showUnableToDisplay();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showPlansLoader(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.OfferFoundWithPlansLoading(orionFlexModsReviewOrderScreenContent, offerViewTypes, new OrionFlexModsReviewDetailsViewModel$showPlansLoader$viewTypeResult$2(this), new OrionFlexModsReviewDetailsViewModel$showPlansLoader$viewTypeResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            return new UiState.PlanStateUpdated((List) successInvoke.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final UiState showUnableToDisplay() throws NoWhenBranchMatchedException {
        OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory = this.viewTypeFactory;
        OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent = this.screenContent;
        if (orionFlexModsReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionFlexModsReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.invoke(new OrionFlexModsReviewDetailsViewTypeFactory.ScreenState.UnableToDisplay(orionFlexModsReviewOrderScreenContent));
        if (successInvoke instanceof Result.Success) {
            return new UiState.UnableToDisplay((List) successInvoke.getData(), OrionErrors.OfferCreationFailure.INSTANCE, MAStackTraceAtCurrentLocation.Companion.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.j
                public final Object invoke(Object obj) {
                    return OrionFlexModsReviewDetailsViewModel.showUnableToDisplay$lambda$0(this.a, (BannerAction) obj);
                }
            });
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showUnableToDisplay$lambda$0(OrionFlexModsReviewDetailsViewModel orionFlexModsReviewDetailsViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "action");
        if (bannerAction instanceof BannerAction.Retry) {
            orionFlexModsReviewDetailsViewModel.retryOfferCreation();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final f2 deleteOffer() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull OrionFlexModsReviewDetailsNavData navData, boolean usesAdmissionTypeIcons) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this._state.setValue(UiState.Loading.INSTANCE);
        this.navData = navData;
        this.usesAdmissionTypeIcons = usesAdmissionTypeIcons;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01021(navData, null), 3, (Object) null);
    }

    public final void loadReviewDetails(boolean forceRefresh) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01031(forceRefresh, null), 3, (Object) null);
    }

    public final void onContinueCtaClicked() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01041(null), 3, (Object) null);
    }

    public final void onPartyUpdated(@NotNull Set<OrionGuestModel> changedParty) {
        Intrinsics.checkNotNullParameter(changedParty, "changedParty");
        this.includedGuests = CollectionsKt.toList(changedParty);
        List<OrionGuestModel> list = this.eligibleGuests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
            List<OrionGuestModel> list2 = this.includedGuests;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!orionGuestModel.hasTheSameIdAs((OrionGuestModel) it.next()));
            }
            arrayList.add(obj);
        }
        this.excludedGuests = arrayList;
        this.hasExpandedPlansBefore = false;
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01062(null), 3, (Object) null);
    }

    @NotNull
    public final f2 refreshDisplayOffer() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01071(null), 3, (Object) null);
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
