package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.encryption.OrionEncryptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OfferExpiredException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OfferNotFoundException;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionGuestsExtensions;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.OrionChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.OrionFlexReviewBookingAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionOfferAnalyticsExtensions;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002°\u0001BÃ\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012,\u0010!\u001a(\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f0\u0019j\u0002` \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,¢\u0006\u0004\b/\u00100J \u00103\u001a\u0012\u0012\u0004\u0012\u00020\u000f01j\b\u0012\u0004\u0012\u00020\u000f`2H\u0082@¢\u0006\u0004\b3\u00104J\u0018\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b7\u00108J-\u0010>\u001a\u0002062\u0006\u00105\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002092\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bN\u0010OJ\u001d\u0010S\u001a\u0002062\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0PH\u0002¢\u0006\u0004\bS\u0010TJ=\u0010X\u001a\u000206*\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0P0Uj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0P`W2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0PH\u0002¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u0002062\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0PH\u0002¢\u0006\u0004\bZ\u0010TJ\u000f\u0010[\u001a\u00020HH\u0002¢\u0006\u0004\b[\u0010JJ#\u0010_\u001a\u0002062\n\u0010^\u001a\u00060\\j\u0002`]2\u0006\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020MH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u000206H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020H2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u0002062\n\u0010i\u001a\u00060\\j\u0002`]H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020HH\u0002¢\u0006\u0004\bl\u0010JJ\u000f\u0010m\u001a\u00020HH\u0002¢\u0006\u0004\bm\u0010JJ\u0085\u0001\u0010}\u001a\u00020H2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020<0;2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010o\u001a\u0002092\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020r2\u0006\u0010u\u001a\u00020t2\u0006\u0010:\u001a\u0002092\u0006\u0010v\u001a\u0002092\u0006\u0010w\u001a\u0002092\b\u0010x\u001a\u0004\u0018\u0001092\b\u0010y\u001a\u0004\u0018\u0001092\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020z¢\u0006\u0004\b}\u0010~J\r\u0010\u007f\u001a\u00020M¢\u0006\u0004\b\u007f\u0010bJ\u000f\u0010\u0080\u0001\u001a\u00020H¢\u0006\u0005\b\u0080\u0001\u0010JJ\u001f\u0010\u0082\u0001\u001a\u00020H2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0084\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0085\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0086\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0087\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0088\u0001R\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0089\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u008a\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008b\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u008c\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u008d\u0001R;\u0010!\u001a(\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f0\u0019j\u0002` 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u008e\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u008f\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0090\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u0091\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u0092\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0093\u0001R\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0094\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b5\u0010\u0098\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010o\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bo\u0010\u009b\u0001R\u0019\u0010\u009c\u0001\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bs\u0010\u009e\u0001R\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bn\u0010\u009f\u0001R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b=\u0010\u009f\u0001R\u0017\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bu\u0010 \u0001R\u0017\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b:\u0010\u009b\u0001R\u0017\u0010v\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bv\u0010\u009b\u0001R\u0017\u0010w\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bw\u0010\u009b\u0001R\u0017\u0010|\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R!\u0010¤\u0001\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¦\u0001\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¡\u0001R\u0017\u0010{\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010¡\u0001R\u0019\u0010§\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0019\u0010x\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010\u009b\u0001R\u0019\u0010y\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010\u009b\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010«\u0001\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¡\u0001R\u001b\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u0002060¬\u00018F¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001¨\u0006±\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionOfferAnalyticsExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepository;", "entitlementRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "offerRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "planRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionReviewBookingViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "legalDetailsScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "changePartyScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;", "orionPartySelectionNavOutputs", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingGraphActionController;", "graphActionController", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "guestsMapper", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "orionGuestModelMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContent;", "encryptionContentRepo", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionReviewBookingViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "createOfferForSelectedGuests", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "parkId", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleParty", "getAllGuestsIneligibleUiState", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/lang/String;Ljava/util/Set;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getWarningTextWithIcon", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "getPlanContainerState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "", "onContainerStateChange", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionFlexBookingOffer;", "bookingOffer", "Lkotlinx/coroutines/f2;", "getPlans", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionFlexBookingOffer;)Lkotlinx/coroutines/f2;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "offerViewTypes", "showPlansLoader", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "handlePlanSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result$Success;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "handlePlanFailure", "retryPlansCall", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "offerResult", "showOfferNotFound", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "retryOfferCreation", "()Lkotlinx/coroutines/f2;", "showUnableToDisplay", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "action", "retryCreateBooking", "(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", "result", "onCreateBookingFailed", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "onSeeImportantDetailsClicked", "onChangePartyCtaClicked", "eligibleParty", "activeGuestId", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "Ljava/time/LocalTime;", "availTimeSelected", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", ServicesConstants.PRODUCT_TYPE, "parkName", "attractionName", "completionDeeplink", "geniePlusCompletionDeepLink", "", "usesAdmissionTypeIcons", "isOnboarded", "initFlow", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "deleteOffer", "onContinueCtaClicked", "changedParty", "onPartyUpdated", "(Ljava/util/Set;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionReviewBookingViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "encryptionContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContent;", "Ljava/lang/String;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "Ljava/time/LocalTime;", "Ljava/util/Set;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "Z", "offer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionFlexBookingOffer;", "createdOfferViewTypes", "Ljava/util/List;", "hasExpandedPlansBefore", "planContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "initJob", "Lkotlinx/coroutines/f2;", "isScreenContentFailed", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,695:1\n1#2:696\n1563#3:697\n1634#3,3:698\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel\n*L\n678#1:697\n678#1:698,3\n*E\n"})
public final class OrionFlexReviewBookingViewModel extends r1 implements OrionOfferAnalyticsExtensions, OrionGuestsExtensions {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;
    private String activeGuestId;

    @NotNull
    private final OrionFlexReviewBookingAnalyticsHelper analyticsHelper;
    private String attractionName;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private LocalTime availTimeSelected;

    @NotNull
    private final OrionChangePartyScreenNavigator changePartyScreenNavigator;

    @Nullable
    private String completionDeeplink;

    @NotNull
    private final OrionScreenContentRepository<OrionReviewOrderScreenContent> contentRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private List<? extends MADiffUtilAdapterItem> createdOfferViewTypes;
    private Set<OrionGuestModel> eligibleParty;

    @Nullable
    private OrionEncryptionContent encryptionContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionEncryptionContent> encryptionContentRepo;

    @NotNull
    private final OrionEntitlementRepository entitlementRepository;
    private OrionFacilityInfo facilityInfo;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @Nullable
    private String geniePlusCompletionDeepLink;

    @NotNull
    private final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> graphActionController;

    @NotNull
    private final OrionGuestModelToMAPartyGuestModelMapper guestsMapper;
    private boolean hasExpandedPlansBefore;
    private Set<OrionGuestModel> ineligibleParty;

    @Nullable
    private f2 initJob;
    private boolean isOnboarded;
    private boolean isScreenContentFailed;

    @NotNull
    private final OrionLegalDetailsScreenNavigator legalDetailsScreenNavigator;

    @Nullable
    private OrionOffer.OrionFlexBookingOffer offer;

    @NotNull
    private final OrionOfferRepository offerRepository;

    @NotNull
    private final OrionDomainGuestModelToUiGuestModelMapper orionGuestModelMapper;

    @NotNull
    private final OrionPartySelectionNavOutputs orionPartySelectionNavOutputs;
    private String parkId;
    private String parkName;

    @NotNull
    private MAReviewSelectionExpandedPlansListView.ContainerState planContainerState;

    @NotNull
    private final OrionPlanRepository planRepository;
    private OrionProductType productType;
    private OrionReviewOrderScreenContent screenContent;

    @NotNull
    private final x time;
    private boolean usesAdmissionTypeIcons;

    @NotNull
    private final OrionReviewBookingViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "", "<init>", "()V", "Loading", "BannerDismissal", "Error", "ScreenContentRetrieved", "UnableToDisplay", "OfferFound", "AllGuestsIneligible", "PlanStateUpdated", "OfferNotAvailable", "ShowErrorDialog", "NavigateToConfirmation", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$NavigateToConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$BannerDismissal;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BannerDismissal extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final BannerDismissal INSTANCE = new BannerDismissal();

            private BannerDismissal() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$NavigateToConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToConfirmation extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToConfirmation INSTANCE = new NavigateToConfirmation();

            private NavigateToConfirmation() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$OfferFound;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$OfferNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$ShowErrorDialog;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "dialogContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "buttonAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lkotlin/jvm/functions/Function0;)V", "getDialogContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getButtonAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getItems", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            int[] iArr = new int[OfferChangeStatusDTO.values().length];
            try {
                iArr[OfferChangeStatusDTO.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferChangeStatusDTO.PARK_HOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferChangeStatusDTO.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MAReviewSelectionExpandedPlansListView.ContainerState.values().length];
            try {
                iArr2[MAReviewSelectionExpandedPlansListView.ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MAReviewSelectionExpandedPlansListView.ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2", f = "OrionFlexReviewBookingViewModel.kt", i = {1}, l = {229, 237}, m = "invokeSuspend", n = {"parkId"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexReviewBookingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,695:1\n1563#2:696\n1634#2,3:697\n1563#2:700\n1634#2,3:701\n1563#2:704\n1634#2,3:705\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2\n*L\n239#1:696\n239#1:697,3\n255#1:700\n255#1:701,3\n261#1:704\n261#1:705,3\n*E\n"})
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
            return OrionFlexReviewBookingViewModel.this.new AnonymousClass2(this.$screenContent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0133, code lost:
        
            if (r0 == r13) goto L55;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object mAThemeParkFromFacilityId;
            String oneSourceId;
            Object objCreateOffer$default;
            Set<OrionGuestModel> set;
            OrionReviewBookingViewTypeFactory.ScreenState createdOffer;
            OrionFacilityInfo orionFacilityInfo;
            String str;
            OrionFacilityInfo orionFacilityInfo2;
            String str2;
            String searchWindow;
            Set<OrionGuestModel> set2;
            Set<OrionGuestModel> set3;
            OrionFacilityInfo orionFacilityInfo3;
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel;
            OrionFacilityInfo orionFacilityInfo4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAFacilityRepository mAFacilityRepository = OrionFlexReviewBookingViewModel.this.facilityRepository;
                OrionFacilityInfo orionFacilityInfo5 = OrionFlexReviewBookingViewModel.this.facilityInfo;
                if (orionFacilityInfo5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo5 = null;
                }
                String dbId = orionFacilityInfo5.getDbId();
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
                String str3 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                oneSourceId = str3;
                objCreateOffer$default = obj;
            }
            Result.Success success = (Result) objCreateOffer$default;
            if (!(success instanceof Result.Success)) {
                if (success instanceof Result.Failure) {
                    return OrionFlexReviewBookingViewModel.this.showOfferNotFound((Result.Failure) success, this.$screenContent);
                }
                throw new NoWhenBranchMatchedException();
            }
            Object data = success.getData();
            OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = data instanceof OrionOffer.OrionFlexBookingOffer ? (OrionOffer.OrionFlexBookingOffer) data : null;
            if (orionFlexBookingOffer == null) {
                return new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
            }
            OrionFlexReviewBookingViewModel.this.offer = orionFlexBookingOffer;
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel2 = OrionFlexReviewBookingViewModel.this;
            Set eligibleParty = orionFlexBookingOffer.getEligibleParty();
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel3 = OrionFlexReviewBookingViewModel.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleParty, 10));
            Iterator it = eligibleParty.iterator();
            while (it.hasNext()) {
                arrayList.add(orionFlexReviewBookingViewModel3.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
            }
            orionFlexReviewBookingViewModel2.eligibleParty = CollectionsKt.toSet(arrayList);
            OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper = OrionFlexReviewBookingViewModel.this.guestsMapper;
            Set<OrionGuestModel> set4 = OrionFlexReviewBookingViewModel.this.eligibleParty;
            if (set4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                set4 = null;
            }
            Set<MAPartyMemberAdapter.MAPartyGuestModel> setInvoke = orionGuestModelToMAPartyGuestModelMapper.invoke(set4);
            Set ineligibleParty = orionFlexBookingOffer.getIneligibleParty();
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel4 = OrionFlexReviewBookingViewModel.this;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleParty, 10));
            Iterator it2 = ineligibleParty.iterator();
            while (it2.hasNext()) {
                arrayList2.add(orionFlexReviewBookingViewModel4.orionGuestModelMapper.map((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
            }
            Set<OrionGuestModel> set5 = CollectionsKt.toSet(arrayList2);
            String ineligibleReasonGroupDomain = OrionCommonAnalyticsKt.getIneligibleReasonGroupDomain(orionFlexBookingOffer.getIneligibleParty());
            if (setInvoke.isEmpty()) {
                return OrionFlexReviewBookingViewModel.this.getAllGuestsIneligibleUiState(this.$screenContent, oneSourceId, set5);
            }
            if (orionFlexBookingOffer.getEligibleParty().isEmpty()) {
                OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.$screenContent;
                OrionFacilityInfo orionFacilityInfo6 = OrionFlexReviewBookingViewModel.this.facilityInfo;
                if (orionFacilityInfo6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo4 = null;
                } else {
                    orionFacilityInfo4 = orionFacilityInfo6;
                }
                createdOffer = new OrionReviewBookingViewTypeFactory.ScreenState.AllGuestsIneligible(orionReviewOrderScreenContent, orionFacilityInfo4, set5, new OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$1(OrionFlexReviewBookingViewModel.this), OrionFlexReviewBookingViewModel.this.usesAdmissionTypeIcons);
                set = set5;
            } else {
                set = set5;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = this.$screenContent;
                LocalDate date = orionFlexBookingOffer.getDate();
                LocalTime startTime = orionFlexBookingOffer.getStartTime();
                LocalTime endTime = orionFlexBookingOffer.getEndTime();
                OrionTextWithIcon warningTextWithIcon = OrionFlexReviewBookingViewModel.this.getWarningTextWithIcon(orionFlexBookingOffer.getChangeStatus());
                OrionFacilityInfo orionFacilityInfo7 = OrionFlexReviewBookingViewModel.this.facilityInfo;
                if (orionFacilityInfo7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo = null;
                } else {
                    orionFacilityInfo = orionFacilityInfo7;
                }
                createdOffer = new OrionReviewBookingViewTypeFactory.ScreenState.CreatedOffer(orionReviewOrderScreenContent2, date, startTime, endTime, warningTextWithIcon, setInvoke, set, orionFacilityInfo, new OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$2(OrionFlexReviewBookingViewModel.this), new OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$3(OrionFlexReviewBookingViewModel.this), new OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$4(OrionFlexReviewBookingViewModel.this), new OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$5(OrionFlexReviewBookingViewModel.this), OrionFlexReviewBookingViewModel.this.usesAdmissionTypeIcons);
            }
            OrionReviewBookingViewTypeFactory.ScreenState screenState = createdOffer;
            OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper = OrionFlexReviewBookingViewModel.this.analyticsHelper;
            boolean z = OrionFlexReviewBookingViewModel.this.isOnboarded;
            String str4 = OrionFlexReviewBookingViewModel.this.attractionName;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionName");
                str = null;
            } else {
                str = str4;
            }
            OrionFacilityInfo orionFacilityInfo8 = OrionFlexReviewBookingViewModel.this.facilityInfo;
            if (orionFacilityInfo8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo2 = null;
            } else {
                orionFacilityInfo2 = orionFacilityInfo8;
            }
            String str5 = OrionFlexReviewBookingViewModel.this.parkName;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkName");
                str2 = null;
            } else {
                str2 = str5;
            }
            OrionOffer orionOffer = OrionFlexReviewBookingViewModel.this.offer;
            if (orionOffer == null || (searchWindow = (orionFlexReviewBookingViewModel = OrionFlexReviewBookingViewModel.this).getSearchWindow(orionOffer, TimeExtensionsKt.toLocalDateTime(orionFlexReviewBookingViewModel.time))) == null) {
                searchWindow = "0";
            }
            String str6 = searchWindow;
            LocalDate localDate = TimeExtensionsKt.toLocalDate(OrionFlexReviewBookingViewModel.this.time);
            OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer2 = OrionFlexReviewBookingViewModel.this.offer;
            LocalTime startTime2 = orionFlexBookingOffer2 != null ? orionFlexBookingOffer2.getStartTime() : null;
            Set<OrionGuestModel> set6 = OrionFlexReviewBookingViewModel.this.eligibleParty;
            if (set6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                set2 = null;
            } else {
                set2 = set6;
            }
            orionFlexReviewBookingAnalyticsHelper.trackStateReviewScreenLoad(z, str, orionFacilityInfo2, str6, localDate, startTime2, str2, set2, set, ineligibleReasonGroupDomain);
            Result.Success successInvoke = OrionFlexReviewBookingViewModel.this.viewTypeFactory.invoke(screenState);
            if (!(successInvoke instanceof Result.Success)) {
                if (successInvoke instanceof Result.Failure) {
                    return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            List list = (List) successInvoke.getData();
            OrionFlexReviewBookingViewModel.this.createdOfferViewTypes = list;
            if (!(screenState instanceof OrionReviewBookingViewTypeFactory.ScreenState.CreatedOffer)) {
                return new UiState.AllGuestsIneligible(list);
            }
            OrionReviewBookingViewTypeFactory.ScreenState.CreatedOffer createdOffer2 = (OrionReviewBookingViewTypeFactory.ScreenState.CreatedOffer) screenState;
            if (createdOffer2.getTimeChangedWarning() != null) {
                OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper2 = OrionFlexReviewBookingViewModel.this.analyticsHelper;
                OfferChangeStatusDTO changeStatus = orionFlexBookingOffer.getChangeStatus();
                Set<OrionGuestModel> set7 = OrionFlexReviewBookingViewModel.this.eligibleParty;
                if (set7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                    set3 = null;
                } else {
                    set3 = set7;
                }
                OrionFacilityInfo orionFacilityInfo9 = OrionFlexReviewBookingViewModel.this.facilityInfo;
                if (orionFacilityInfo9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo3 = null;
                } else {
                    orionFacilityInfo3 = orionFacilityInfo9;
                }
                String text = createdOffer2.getTimeChangedWarning().getText().getText();
                OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer3 = OrionFlexReviewBookingViewModel.this.offer;
                orionFlexReviewBookingAnalyticsHelper2.trackActionReviewArrivalTimeChangeMessage(changeStatus, set3, orionFacilityInfo3, text, orionFlexBookingOffer3 != null ? orionFlexBookingOffer3.getStartTime() : null);
            }
            return new UiState.OfferFound(list);
            MAFacility.MAThemePark mAThemePark = (MAFacility.MAThemePark) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) mAThemeParkFromFacilityId, OrionFlexReviewBookingViewModel.this.crashHelper);
            oneSourceId = mAThemePark != null ? mAThemePark.getOneSourceId() : null;
            if (oneSourceId == null) {
                return OrionFlexReviewBookingViewModel.this.showUnableToDisplay();
            }
            Set set8 = OrionFlexReviewBookingViewModel.this.eligibleParty;
            if (set8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                set8 = null;
            }
            if (set8.isEmpty()) {
                OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel5 = OrionFlexReviewBookingViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent3 = this.$screenContent;
                Set set9 = orionFlexReviewBookingViewModel5.ineligibleParty;
                if (set9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ineligibleParty");
                    set9 = null;
                }
                return orionFlexReviewBookingViewModel5.getAllGuestsIneligibleUiState(orionReviewOrderScreenContent3, oneSourceId, set9);
            }
            OrionOfferRepository orionOfferRepository = OrionFlexReviewBookingViewModel.this.offerRepository;
            String str7 = OrionFlexReviewBookingViewModel.this.activeGuestId;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeGuestId");
                str7 = null;
            }
            Set set10 = OrionFlexReviewBookingViewModel.this.eligibleParty;
            if (set10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                set10 = null;
            }
            Set set11 = set10;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set11, 10));
            Iterator it3 = set11.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((OrionGuestModel) it3.next()).getGuestId());
            }
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel6 = OrionFlexReviewBookingViewModel.this;
            Set set12 = orionFlexReviewBookingViewModel6.ineligibleParty;
            if (set12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ineligibleParty");
                set12 = null;
            }
            List<IneligibleGuest> listOfIneligibleGuest = orionFlexReviewBookingViewModel6.toListOfIneligibleGuest(set12);
            OrionFacilityInfo orionFacilityInfo10 = OrionFlexReviewBookingViewModel.this.facilityInfo;
            if (orionFacilityInfo10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                orionFacilityInfo10 = null;
            }
            String id = orionFacilityInfo10.getId();
            LocalTime localTime = OrionFlexReviewBookingViewModel.this.availTimeSelected;
            if (localTime == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
                localTime = null;
            }
            OrionProductType orionProductType = OrionFlexReviewBookingViewModel.this.productType;
            if (orionProductType == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
                orionProductType = null;
            }
            this.L$0 = oneSourceId;
            this.label = 2;
            objCreateOffer$default = OrionOfferRepository.createOffer$default(orionOfferRepository, str7, arrayList3, listOfIneligibleGuest, oneSourceId, id, localTime, orionProductType, true, (String) null, this, 256, (Object) null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$deleteOffer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$deleteOffer$1", f = "OrionFlexReviewBookingViewModel.kt", i = {0, 0}, l = {571}, m = "invokeSuspend", n = {"it", "$i$a$-let-OrionFlexReviewBookingViewModel$deleteOffer$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexReviewBookingViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = OrionFlexReviewBookingViewModel.this.offer;
                if (orionFlexBookingOffer != null) {
                    OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel = OrionFlexReviewBookingViewModel.this;
                    if (orionFlexBookingOffer.getStatus() == OfferStatusDTO.ACTIVE) {
                        OrionOfferRepository orionOfferRepository = orionFlexReviewBookingViewModel.offerRepository;
                        OrionProductType orionProductType = OrionProductType.FLEX;
                        String id = orionFlexBookingOffer.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(orionFlexBookingOffer);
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$fetchScreenContentResult$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$fetchScreenContentResult$2", f = "OrionFlexReviewBookingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01562 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionReviewOrderScreenContent>>, Object> {
        int label;

        C01562(Continuation<? super C01562> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexReviewBookingViewModel.this.new C01562(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionFlexReviewBookingViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionReviewOrderScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$getPlans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$getPlans$1", f = "OrionFlexReviewBookingViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {431}, m = "invokeSuspend", n = {"$this$launch", "startDateTime", "endDateTime", "offerViewTypes", "plansLoaderState", ServicesConstants.URL_PARAM_SWID, "$i$a$-let-OrionFlexReviewBookingViewModel$getPlans$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexReviewBookingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$getPlans$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,695:1\n1563#2:696\n1634#2,3:697\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel$getPlans$1\n*L\n433#1:696\n433#1:697,3\n*E\n"})
    static final class C01571 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionOffer.OrionFlexBookingOffer $bookingOffer;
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
        final /* synthetic */ OrionFlexReviewBookingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01571(OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer, OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel, Continuation<? super C01571> continuation) {
            super(2, continuation);
            this.$bookingOffer = orionFlexBookingOffer;
            this.this$0 = orionFlexReviewBookingViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01571 c01571 = new C01571(this.$bookingOffer, this.this$0, continuation);
            c01571.L$0 = obj;
            return c01571;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List list;
            r0 r0Var;
            UiState error;
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel;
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
                    OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel2 = this.this$0;
                    r0Var = orionFlexReviewBookingViewModel2._state;
                    if (localDateTimeAtDate == null || localDateTimeAtDate2 == null) {
                        error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                    } else {
                        OrionPlanRepository orionPlanRepository = orionFlexReviewBookingViewModel2.planRepository;
                        Set set = orionFlexReviewBookingViewModel2.eligibleParty;
                        if (set == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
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
                        this.L$5 = orionFlexReviewBookingViewModel2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(userSwid);
                        this.L$7 = r0Var;
                        this.I$0 = 0;
                        this.label = 1;
                        obj = orionPlanRepository.getPlans(userSwid, arrayList, localDateTimeAtDate, localDateTimeAtDate2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        orionFlexReviewBookingViewModel = orionFlexReviewBookingViewModel2;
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
            orionFlexReviewBookingViewModel = (OrionFlexReviewBookingViewModel) this.L$5;
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                error = orionFlexReviewBookingViewModel.handlePlanSuccess(success, list);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = orionFlexReviewBookingViewModel.handlePlanFailure(list);
            }
            r0Var = r0Var2;
            r0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$initFlow$1", f = "OrionFlexReviewBookingViewModel.kt", i = {2, 2, 2}, l = {193, OppErrorCodes.CART_VAL_ERR_ORDERS_DISABLED, OppErrorCodes.CART_VAL_ERR_ALCOHOL_WARNING}, m = "invokeSuspend", n = {"result", "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-OrionFlexReviewBookingViewModel$initFlow$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C01581(Continuation<? super C01581> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexReviewBookingViewModel.this.new C01581(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x006f  */
        /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success success;
            r0 r0Var;
            r0 r0Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionFlexReviewBookingViewModel.this.encryptionContentRepo;
                this.label = 1;
                obj = mAScreenContentSuspendRepository.getScreenContent(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    success = (Result) obj;
                    if (success instanceof Result.Success) {
                        OrionFlexReviewBookingViewModel.this.isScreenContentFailed = false;
                        Result.Success success2 = success;
                        OrionFlexReviewBookingViewModel.this.screenContent = (OrionReviewOrderScreenContent) success2.getData();
                        Object data = success2.getData();
                        OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel = OrionFlexReviewBookingViewModel.this;
                        OrionReviewOrderScreenContent orionReviewOrderScreenContent = (OrionReviewOrderScreenContent) data;
                        orionFlexReviewBookingViewModel._state.setValue(new UiState.ScreenContentRetrieved(orionReviewOrderScreenContent.getScreenTitle(), orionReviewOrderScreenContent.getContinueButton()));
                        r0Var = orionFlexReviewBookingViewModel._state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orionReviewOrderScreenContent);
                        this.L$2 = r0Var;
                        this.I$0 = 0;
                        this.label = 3;
                        obj = orionFlexReviewBookingViewModel.createOfferForSelectedGuests(orionReviewOrderScreenContent, this);
                        if (obj != coroutine_suspended) {
                            r0Var2 = r0Var;
                        }
                        return coroutine_suspended;
                    }
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OrionFlexReviewBookingViewModel.this.isScreenContentFailed = false;
                    OrionFlexReviewBookingViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var2 = (r0) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            r0Var2.setValue(obj);
            return Unit.INSTANCE;
            Result.Success success3 = (Result) obj;
            if (success3 instanceof Result.Success) {
                OrionFlexReviewBookingViewModel.this.encryptionContent = (OrionEncryptionContent) success3.getData();
            } else if (!(success3 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel2 = OrionFlexReviewBookingViewModel.this;
            this.label = 2;
            obj = orionFlexReviewBookingViewModel2.fetchScreenContentResult(this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    OrionFlexReviewBookingViewModel.this.isScreenContentFailed = false;
                    Result.Success success4 = success;
                    OrionFlexReviewBookingViewModel.this.screenContent = (OrionReviewOrderScreenContent) success4.getData();
                    Object data2 = success4.getData();
                    OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel3 = OrionFlexReviewBookingViewModel.this;
                    OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = (OrionReviewOrderScreenContent) data2;
                    orionFlexReviewBookingViewModel3._state.setValue(new UiState.ScreenContentRetrieved(orionReviewOrderScreenContent2.getScreenTitle(), orionReviewOrderScreenContent2.getContinueButton()));
                    r0Var = orionFlexReviewBookingViewModel3._state;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orionReviewOrderScreenContent2);
                    this.L$2 = r0Var;
                    this.I$0 = 0;
                    this.label = 3;
                    obj = orionFlexReviewBookingViewModel3.createOfferForSelectedGuests(orionReviewOrderScreenContent2, this);
                    if (obj != coroutine_suspended) {
                        r0Var2 = r0Var;
                        r0Var2.setValue(obj);
                    }
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OrionFlexReviewBookingViewModel.this.isScreenContentFailed = false;
                    OrionFlexReviewBookingViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$onContinueCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$onContinueCtaClicked$1", f = "OrionFlexReviewBookingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {598}, m = "invokeSuspend", n = {"$this$launch", ServicesConstants.OFFER_ID, "rsaKeyMap", "rsaKeyVersion", "rsaPublicKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C01591 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C01591(Continuation<? super C01591> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01591 c01591 = OrionFlexReviewBookingViewModel.this.new C01591(continuation);
            c01591.L$0 = obj;
            return c01591;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Set<OrionGuestModel> set;
            String searchWindow;
            String str;
            OrionFacilityInfo orionFacilityInfo;
            r0 r0Var;
            Object error;
            String version;
            Object objCreateBooking;
            String str2;
            String str3;
            OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel;
            String str4;
            OrionProductType orionProductType;
            String str5;
            Set set2;
            String str6;
            String str7;
            OrionFacilityInfo orionFacilityInfo2;
            LocalTime localTime;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionFlexReviewBookingViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper = OrionFlexReviewBookingViewModel.this.analyticsHelper;
                Set<OrionGuestModel> set3 = OrionFlexReviewBookingViewModel.this.eligibleParty;
                if (set3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                    set = null;
                } else {
                    set = set3;
                }
                LocalDate localDate = TimeExtensionsKt.toLocalDate(OrionFlexReviewBookingViewModel.this.time);
                OrionOffer orionOffer = OrionFlexReviewBookingViewModel.this.offer;
                if (orionOffer == null || (searchWindow = (orionFlexReviewBookingViewModel = OrionFlexReviewBookingViewModel.this).getSearchWindow(orionOffer, TimeExtensionsKt.toLocalDateTime(orionFlexReviewBookingViewModel.time))) == null) {
                    searchWindow = "0";
                }
                String str8 = searchWindow;
                OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = OrionFlexReviewBookingViewModel.this.offer;
                LocalTime startTime = orionFlexBookingOffer != null ? orionFlexBookingOffer.getStartTime() : null;
                String str9 = OrionFlexReviewBookingViewModel.this.parkName;
                if (str9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkName");
                    str = null;
                } else {
                    str = str9;
                }
                OrionFacilityInfo orionFacilityInfo3 = OrionFlexReviewBookingViewModel.this.facilityInfo;
                if (orionFacilityInfo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    orionFacilityInfo = null;
                } else {
                    orionFacilityInfo = orionFacilityInfo3;
                }
                orionFlexReviewBookingAnalyticsHelper.trackStateReviewContinue(set, localDate, str8, startTime, str, orionFacilityInfo);
                OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer2 = OrionFlexReviewBookingViewModel.this.offer;
                String id = orionFlexBookingOffer2 != null ? orionFlexBookingOffer2.getId() : null;
                r0Var = OrionFlexReviewBookingViewModel.this._state;
                if (id != null) {
                    OrionEncryptionContent orionEncryptionContent = OrionFlexReviewBookingViewModel.this.encryptionContent;
                    Map publicKeys = orionEncryptionContent != null ? orionEncryptionContent.getPublicKeys() : null;
                    OrionEncryptionContent orionEncryptionContent2 = OrionFlexReviewBookingViewModel.this.encryptionContent;
                    String str10 = "";
                    if (orionEncryptionContent2 == null || (version = orionEncryptionContent2.getVersion()) == null) {
                        version = "";
                    }
                    if (publicKeys != null && (str3 = (String) publicKeys.get(version)) != null) {
                        str10 = str3;
                    }
                    OrionEntitlementRepository orionEntitlementRepository = OrionFlexReviewBookingViewModel.this.entitlementRepository;
                    OrionProductType orionProductType2 = OrionProductType.FLEX;
                    this.L$0 = p0Var;
                    this.L$1 = id;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(publicKeys);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(version);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(str10);
                    this.L$5 = r0Var;
                    this.label = 1;
                    objCreateBooking = orionEntitlementRepository.createBooking(orionProductType2, id, str10, version, this);
                    if (objCreateBooking == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = id;
                } else {
                    error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                }
                r0Var.setValue(error);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 r0Var2 = (r0) this.L$5;
            String str11 = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            r0Var = r0Var2;
            str2 = str11;
            objCreateBooking = obj;
            Result.Failure failure = (Result) objCreateBooking;
            if (failure instanceof Result.Success) {
                OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer3 = OrionFlexReviewBookingViewModel.this.offer;
                if (orionFlexBookingOffer3 != null) {
                    OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel2 = OrionFlexReviewBookingViewModel.this;
                    MAGraphActionController mAGraphActionController = orionFlexReviewBookingViewModel2.graphActionController;
                    Class<?> cls = p0Var.getClass();
                    String str12 = orionFlexReviewBookingViewModel2.activeGuestId;
                    if (str12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activeGuestId");
                        str4 = null;
                    } else {
                        str4 = str12;
                    }
                    LocalDate date = orionFlexBookingOffer3.getDate();
                    LocalTime startTime2 = orionFlexBookingOffer3.getStartTime();
                    LocalTime endTime = orionFlexBookingOffer3.getEndTime();
                    OrionProductType orionProductType3 = orionFlexReviewBookingViewModel2.productType;
                    if (orionProductType3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
                        orionProductType = null;
                    } else {
                        orionProductType = orionProductType3;
                    }
                    String str13 = orionFlexReviewBookingViewModel2.attractionName;
                    if (str13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attractionName");
                        str5 = null;
                    } else {
                        str5 = str13;
                    }
                    Set set4 = orionFlexReviewBookingViewModel2.eligibleParty;
                    if (set4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
                        set2 = null;
                    } else {
                        set2 = set4;
                    }
                    String str14 = orionFlexReviewBookingViewModel2.parkName;
                    if (str14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkName");
                        str6 = null;
                    } else {
                        str6 = str14;
                    }
                    String str15 = orionFlexReviewBookingViewModel2.parkId;
                    if (str15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkId");
                        str7 = null;
                    } else {
                        str7 = str15;
                    }
                    OrionFacilityInfo orionFacilityInfo4 = orionFlexReviewBookingViewModel2.facilityInfo;
                    if (orionFacilityInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                        orionFacilityInfo2 = null;
                    } else {
                        orionFacilityInfo2 = orionFacilityInfo4;
                    }
                    boolean z = orionFlexReviewBookingViewModel2.isOnboarded;
                    LocalTime localTime2 = orionFlexReviewBookingViewModel2.availTimeSelected;
                    if (localTime2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
                        localTime = null;
                    } else {
                        localTime = localTime2;
                    }
                    MAGraphActionController.handleAction$default(mAGraphActionController, cls, new OrionFlexBookingNavigationScreenAction.OfferBookedAction(str4, date, startTime2, endTime, orionProductType, str5, set2, str6, str7, orionFacilityInfo2, str2, z, localTime, orionFlexReviewBookingViewModel2.completionDeeplink), (List) null, 4, (Object) null);
                }
                error = UiState.NavigateToConfirmation.INSTANCE;
            } else {
                if (!(failure instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = OrionFlexReviewBookingViewModel.this.onCreateBookingFailed(failure);
            }
            r0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$onCreateBookingFailed$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01602 extends FunctionReferenceImpl implements Function1<BannerAction, Unit> {
        C01602(Object obj) {
            super(1, obj, OrionFlexReviewBookingViewModel.class, "retryCreateBooking", "retryCreateBooking(Lcom/disney/wdpro/ma/support/banner/BannerAction;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((BannerAction) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(BannerAction bannerAction) {
            Intrinsics.checkNotNullParameter(bannerAction, "p0");
            ((OrionFlexReviewBookingViewModel) ((CallableReference) this).receiver).retryCreateBooking(bannerAction);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$retryOfferCreation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingViewModel$retryOfferCreation$1", f = "OrionFlexReviewBookingViewModel.kt", i = {}, l = {544, 547}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01611 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01611(Continuation<? super C01611> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexReviewBookingViewModel.this.new C01611(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2Var = OrionFlexReviewBookingViewModel.this.initJob;
                if (f2Var != null) {
                    this.label = 1;
                    if (f2Var.join(this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
            if (!OrionFlexReviewBookingViewModel.this.isScreenContentFailed) {
                OrionFlexReviewBookingViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                r0 r0Var2 = OrionFlexReviewBookingViewModel.this._state;
                OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel = OrionFlexReviewBookingViewModel.this;
                OrionReviewOrderScreenContent orionReviewOrderScreenContent = orionFlexReviewBookingViewModel.screenContent;
                if (orionReviewOrderScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionReviewOrderScreenContent = null;
                }
                this.L$0 = r0Var2;
                this.label = 2;
                Object objCreateOfferForSelectedGuests = orionFlexReviewBookingViewModel.createOfferForSelectedGuests(orionReviewOrderScreenContent, this);
                if (objCreateOfferForSelectedGuests != coroutine_suspended) {
                    obj = objCreateOfferForSelectedGuests;
                    r0Var = r0Var2;
                    r0Var.setValue(obj);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexReviewBookingViewModel(@NotNull x xVar, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionEntitlementRepository orionEntitlementRepository, @NotNull OrionOfferRepository orionOfferRepository, @NotNull OrionPlanRepository orionPlanRepository, @NotNull OrionScreenContentRepository<OrionReviewOrderScreenContent> orionScreenContentRepository, @NotNull OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory, @NotNull OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, @NotNull OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, @NotNull OrionPartySelectionNavOutputs orionPartySelectionNavOutputs, @NotNull MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController, @NotNull OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper, @NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull MAScreenContentSuspendRepository<OrionEncryptionContent> mAScreenContentSuspendRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionEntitlementRepository, "entitlementRepository");
        Intrinsics.checkNotNullParameter(orionOfferRepository, "offerRepository");
        Intrinsics.checkNotNullParameter(orionPlanRepository, "planRepository");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionReviewBookingViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        Intrinsics.checkNotNullParameter(orionChangePartyScreenNavigator, "changePartyScreenNavigator");
        Intrinsics.checkNotNullParameter(orionPartySelectionNavOutputs, "orionPartySelectionNavOutputs");
        Intrinsics.checkNotNullParameter(mAGraphActionController, "graphActionController");
        Intrinsics.checkNotNullParameter(orionGuestModelToMAPartyGuestModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(orionFlexReviewBookingAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "orionGuestModelMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "encryptionContentRepo");
        this.time = xVar;
        this.facilityRepository = mAFacilityRepository;
        this.entitlementRepository = orionEntitlementRepository;
        this.offerRepository = orionOfferRepository;
        this.planRepository = orionPlanRepository;
        this.contentRepository = orionScreenContentRepository;
        this.viewTypeFactory = orionReviewBookingViewTypeFactory;
        this.legalDetailsScreenNavigator = orionLegalDetailsScreenNavigator;
        this.changePartyScreenNavigator = orionChangePartyScreenNavigator;
        this.orionPartySelectionNavOutputs = orionPartySelectionNavOutputs;
        this.graphActionController = mAGraphActionController;
        this.guestsMapper = orionGuestModelToMAPartyGuestModelMapper;
        this.authenticationManager = fVar;
        this.analyticsHelper = orionFlexReviewBookingAnalyticsHelper;
        this.orionGuestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
        this.crashHelper = oVar;
        this.encryptionContentRepo = mAScreenContentSuspendRepository;
        this._state = new r0<>();
        this.createdOfferViewTypes = CollectionsKt.emptyList();
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        this.isScreenContentFailed = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createOfferForSelectedGuests(OrionReviewOrderScreenContent orionReviewOrderScreenContent, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(orionReviewOrderScreenContent, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionReviewOrderScreenContent>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C01562(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState getAllGuestsIneligibleUiState(OrionReviewOrderScreenContent screenContent, String parkId, Set<OrionGuestModel> ineligibleParty) throws NoWhenBranchMatchedException {
        OrionFacilityInfo orionFacilityInfo;
        String str;
        OrionFacilityInfo orionFacilityInfo2;
        String str2;
        String searchWindow;
        Set<OrionGuestModel> set;
        OrionFacilityInfo orionFacilityInfo3 = this.facilityInfo;
        if (orionFacilityInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo3;
        }
        OrionReviewBookingViewTypeFactory.ScreenState.AllGuestsIneligible allGuestsIneligible = new OrionReviewBookingViewTypeFactory.ScreenState.AllGuestsIneligible(screenContent, orionFacilityInfo, ineligibleParty, new OrionFlexReviewBookingViewModel$getAllGuestsIneligibleUiState$screenState$1(this), this.usesAdmissionTypeIcons);
        String ineligibleReasonGroup = OrionCommonAnalyticsKt.getIneligibleReasonGroup(ineligibleParty);
        OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper = this.analyticsHelper;
        boolean z = this.isOnboarded;
        String str3 = this.attractionName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            str = null;
        } else {
            str = str3;
        }
        OrionFacilityInfo orionFacilityInfo4 = this.facilityInfo;
        if (orionFacilityInfo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo2 = null;
        } else {
            orionFacilityInfo2 = orionFacilityInfo4;
        }
        String str4 = this.parkName;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            str2 = null;
        } else {
            str2 = str4;
        }
        OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = this.offer;
        if (orionFlexBookingOffer == null || (searchWindow = getSearchWindow(orionFlexBookingOffer, TimeExtensionsKt.toLocalDateTime(this.time))) == null) {
            searchWindow = "0";
        }
        String str5 = searchWindow;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer2 = this.offer;
        LocalTime startTime = orionFlexBookingOffer2 != null ? orionFlexBookingOffer2.getStartTime() : null;
        Set<OrionGuestModel> set2 = this.eligibleParty;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
            set = null;
        } else {
            set = set2;
        }
        orionFlexReviewBookingAnalyticsHelper.trackStateReviewScreenLoad(z, str, orionFacilityInfo2, str5, localDate, startTime, str2, set, ineligibleParty, ineligibleReasonGroup);
        Result.Success successInvoke = this.viewTypeFactory.invoke(allGuestsIneligible);
        if (successInvoke instanceof Result.Success) {
            List<? extends MADiffUtilAdapterItem> list = (List) successInvoke.getData();
            this.createdOfferViewTypes = list;
            return new UiState.AllGuestsIneligible(list);
        }
        if (successInvoke instanceof Result.Failure) {
            return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAReviewSelectionExpandedPlansListView.ContainerState getPlanContainerState() {
        return this.planContainerState;
    }

    private final f2 getPlans(OrionOffer.OrionFlexBookingOffer bookingOffer) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01571(bookingOffer, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final OrionTextWithIcon getWarningTextWithIcon(OfferChangeStatusDTO status) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = null;
        if (i == 1) {
            OrionReviewOrderScreenContent orionReviewOrderScreenContent2 = this.screenContent;
            if (orionReviewOrderScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionReviewOrderScreenContent = orionReviewOrderScreenContent2;
            }
            return (OrionTextWithIcon) orionReviewOrderScreenContent.getOfferTime().getState().get(OfferChangeStatusDTO.CHANGED.getValue());
        }
        if (i != 2) {
            if (i == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionReviewOrderScreenContent orionReviewOrderScreenContent3 = this.screenContent;
        if (orionReviewOrderScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionReviewOrderScreenContent = orionReviewOrderScreenContent3;
        }
        return (OrionTextWithIcon) orionReviewOrderScreenContent.getOfferTime().getState().get(OfferChangeStatusDTO.PARK_HOPPING.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanFailure(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewBookingViewTypeFactory.invoke(new OrionReviewBookingViewTypeFactory.ScreenState.OfferFoundWithPlanServiceFailure(orionReviewOrderScreenContent, offerViewTypes, new OrionFlexReviewBookingViewModel$handlePlanFailure$viewTypeResult$2(this), new OrionFlexReviewBookingViewModel$handlePlanFailure$viewTypeResult$1(this), new OrionFlexReviewBookingViewModel$handlePlanFailure$viewTypeResult$3(this)));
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
        OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory = this.viewTypeFactory;
        List list2 = (List) success.getData();
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewBookingViewTypeFactory.invoke(new OrionReviewBookingViewTypeFactory.ScreenState.OfferFoundWithPlansRetrieved(orionReviewOrderScreenContent, list, list2, new OrionFlexReviewBookingViewModel$handlePlanSuccess$viewTypeResult$2(this), new OrionFlexReviewBookingViewModel$handlePlanSuccess$viewTypeResult$1(this)));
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
        LocalTime localTime;
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        this.analyticsHelper.trackActionChangeParty();
        OrionChangePartyScreenNavigator orionChangePartyScreenNavigator = this.changePartyScreenNavigator;
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        Set<OrionGuestModel> set = null;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo2;
        }
        OrionProductType orionProductType = OrionProductType.FLEX;
        LocalTime localTime2 = this.availTimeSelected;
        if (localTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
            localTime = null;
        } else {
            localTime = localTime2;
        }
        String str = this.completionDeeplink;
        Set<OrionGuestModel> set2 = this.eligibleParty;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
        } else {
            set = set2;
        }
        Set<OrionGuestModel> set3 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
        Iterator<T> it = set3.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
        }
        orionChangePartyScreenNavigator.navigateToChangeParty(new OrionChangePartyActivity.OrionChangePartyConfig(orionFacilityInfo, orionProductType, null, localTime, str, CollectionsKt.toSet(arrayList), this.isOnboarded, false, null, 256, null), OrionAnalyticsProductType.FLEX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContainerStateChange() throws NoWhenBranchMatchedException {
        MAReviewSelectionExpandedPlansListView.ContainerState containerState;
        int i = WhenMappings.$EnumSwitchMapping$1[this.planContainerState.ordinal()];
        if (i == 1) {
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            containerState = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        }
        this.planContainerState = containerState;
        OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = this.offer;
        OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper = this.analyticsHelper;
        MAReviewSelectionExpandedPlansListView.ContainerState containerState2 = MAReviewSelectionExpandedPlansListView.ContainerState.Opened;
        orionFlexReviewBookingAnalyticsHelper.trackStateReviewPlansDuringThisTime(containerState == containerState2);
        if (this.planContainerState != containerState2 || orionFlexBookingOffer == null || this.hasExpandedPlansBefore) {
            return;
        }
        this.hasExpandedPlansBefore = true;
        getPlans(orionFlexBookingOffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UiState onCreateBookingFailed(Result.Failure result) {
        if (!(result.getException() instanceof OfferExpiredException)) {
            return new UiState.Error(new OrionErrors.General(true), result.getException(), new C01602(this));
        }
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        return new UiState.ShowErrorDialog(orionReviewOrderScreenContent.getOfferNotAvailableError(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.j
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked() {
        this._state.setValue(UiState.BannerDismissal.INSTANCE);
        this.analyticsHelper.trackStateReviewSeeImportantDetails();
        this.legalDetailsScreenNavigator.navigateToLegalDetails("FLEX", OrionAnalyticsProductType.FLEX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryCreateBooking(BannerAction action) {
        if (action instanceof BannerAction.Retry) {
            onContinueCtaClicked();
        }
    }

    private final f2 retryOfferCreation() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01611(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPlansCall() {
        OrionOffer.OrionFlexBookingOffer orionFlexBookingOffer = this.offer;
        if (orionFlexBookingOffer != null) {
            getPlans(orionFlexBookingOffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showOfferNotFound(Result.Failure offerResult, OrionReviewOrderScreenContent screenContent) throws NoWhenBranchMatchedException {
        String str;
        LocalTime localTime;
        OrionFacilityInfo orionFacilityInfo;
        Set<OrionGuestModel> set;
        if (!(offerResult.getException() instanceof OfferNotFoundException)) {
            return showUnableToDisplay();
        }
        OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory = this.viewTypeFactory;
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo2 = null;
        }
        Result.Success successInvoke = orionReviewBookingViewTypeFactory.invoke(new OrionReviewBookingViewTypeFactory.ScreenState.OfferNotFound(screenContent, orionFacilityInfo2));
        if (!(successInvoke instanceof Result.Success)) {
            if (successInvoke instanceof Result.Failure) {
                return showUnableToDisplay();
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper = this.analyticsHelper;
        String str2 = this.parkName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            str = null;
        } else {
            str = str2;
        }
        String text = screenContent.getSoldOutError().getExperienceUnavailableRow().getText().getText();
        LocalTime localTime2 = this.availTimeSelected;
        if (localTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availTimeSelected");
            localTime = null;
        } else {
            localTime = localTime2;
        }
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionFacilityInfo orionFacilityInfo3 = this.facilityInfo;
        if (orionFacilityInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            orionFacilityInfo = null;
        } else {
            orionFacilityInfo = orionFacilityInfo3;
        }
        Set<OrionGuestModel> set2 = this.eligibleParty;
        if (set2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligibleParty");
            set = null;
        } else {
            set = set2;
        }
        orionFlexReviewBookingAnalyticsHelper.trackStateSoldOut(str, text, localTime, localDate, orionFacilityInfo, set);
        return new UiState.OfferNotAvailable(screenContent.getSoldOutError().getScreenTitle(), (List) successInvoke.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showPlansLoader(List<? extends MADiffUtilAdapterItem> offerViewTypes) throws NoWhenBranchMatchedException {
        OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewBookingViewTypeFactory.invoke(new OrionReviewBookingViewTypeFactory.ScreenState.OfferFoundWithPlansLoading(orionReviewOrderScreenContent, offerViewTypes, new OrionFlexReviewBookingViewModel$showPlansLoader$viewTypeResult$2(this), new OrionFlexReviewBookingViewModel$showPlansLoader$viewTypeResult$1(this)));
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
        OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory = this.viewTypeFactory;
        OrionReviewOrderScreenContent orionReviewOrderScreenContent = this.screenContent;
        if (orionReviewOrderScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionReviewOrderScreenContent = null;
        }
        Result.Success successInvoke = orionReviewBookingViewTypeFactory.invoke(new OrionReviewBookingViewTypeFactory.ScreenState.UnableToDisplay(orionReviewOrderScreenContent));
        if (successInvoke instanceof Result.Success) {
            return new UiState.UnableToDisplay((List) successInvoke.getData(), OrionErrors.OfferCreationFailure.INSTANCE, MAStackTraceAtCurrentLocation.Companion.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.k
                public final Object invoke(Object obj) {
                    return OrionFlexReviewBookingViewModel.showUnableToDisplay$lambda$0(this.a, (BannerAction) obj);
                }
            });
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showUnableToDisplay$lambda$0(OrionFlexReviewBookingViewModel orionFlexReviewBookingViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "action");
        if (bannerAction instanceof BannerAction.Retry) {
            orionFlexReviewBookingViewModel.retryOfferCreation();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final f2 deleteOffer() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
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

    public final void initFlow(@NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty, @NotNull String activeGuestId, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime availTimeSelected, @NotNull OrionProductType productType, @NotNull String parkId, @NotNull String parkName, @NotNull String attractionName, @Nullable String completionDeeplink, @Nullable String geniePlusCompletionDeepLink, boolean usesAdmissionTypeIcons, boolean isOnboarded) {
        Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
        Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
        Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(availTimeSelected, "availTimeSelected");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        this._state.setValue(UiState.Loading.INSTANCE);
        this.activeGuestId = activeGuestId;
        this.eligibleParty = eligibleParty;
        this.ineligibleParty = ineligibleParty;
        this.facilityInfo = orionFacilityInfo;
        this.availTimeSelected = availTimeSelected;
        this.productType = productType;
        this.parkId = parkId;
        this.parkName = parkName;
        this.attractionName = attractionName;
        this.completionDeeplink = completionDeeplink;
        this.geniePlusCompletionDeepLink = geniePlusCompletionDeepLink;
        this.usesAdmissionTypeIcons = usesAdmissionTypeIcons;
        this.isOnboarded = isOnboarded;
        this.initJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01581(null), 3, (Object) null);
    }

    public final void onContinueCtaClicked() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01591(null), 3, (Object) null);
    }

    public final void onPartyUpdated(@NotNull Set<OrionGuestModel> changedParty) {
        Intrinsics.checkNotNullParameter(changedParty, "changedParty");
        this.eligibleParty = changedParty;
        this.ineligibleParty = SetsKt.emptySet();
        this.hasExpandedPlansBefore = false;
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        retryOfferCreation();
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
