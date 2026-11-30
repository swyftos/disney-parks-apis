package com.disney.wdpro.ma.orion.ui.experiences;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleTextConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionEligibilityGuestsCacheHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionLightningTogglePreferenceHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardEligibilityGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLanePremierBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GenieFlexEligibilityTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GenieFlexEligibilityWindow;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkEligibilityGuest;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.ShouldEnableLLTogglePreset;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityCTAAction;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityResult;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityResultCallback;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceSomethingWentWrongDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTypeSelectorDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceViewType;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionLightningLaneToggleDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardParkPickerComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerUnavailableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.banner.OrionTipBoardBannerTypeFactory;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.OrionTipBoardMultiPassBundleBannerTypeFactory;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.OrionTipBoardPrimerBundleBannerTypeFactory;
import com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPremierBundleDomainModelMapper;
import com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper;
import com.disney.wdpro.ma.orion.ui.experiences.dining.OrionDiningExperiencesToDiffUtilAdapterItemsMapper;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.OrionDiningExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToGeniePurchaseData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionRealTimeWaitTimesUseCase;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList;
import com.disney.wdpro.ma.orion.ui.pam.half_stack.config.PamHalfStackData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ò\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0090\u0002B×\u0002\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\b\b\u0001\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\f\u00102\u001a\b\u0012\u0004\u0012\u00020100\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0017\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bN\u0010OJ\u001c\u0010R\u001a\u0004\u0018\u00010\"2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0082@¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020MH\u0002¢\u0006\u0004\bT\u0010UJ#\u0010Y\u001a\u00020X2\u0006\u0010V\u001a\u00020\"2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010V\u001a\u00020\"H\u0002¢\u0006\u0004\b\\\u0010]J8\u0010c\u001a\u00020b2\u0006\u0010V\u001a\u00020\"2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010P2\b\b\u0002\u0010_\u001a\u00020^2\b\b\u0002\u0010a\u001a\u00020`H\u0082@¢\u0006\u0004\bc\u0010dJ\\\u0010l\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0j0ij\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0j`k2\u0006\u0010e\u001a\u00020[2\b\b\u0002\u0010_\u001a\u00020^2\b\b\u0002\u0010a\u001a\u00020`2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020M0fH\u0082@¢\u0006\u0004\bl\u0010mJ\u000f\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020`H\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020`H\u0002¢\u0006\u0004\bs\u0010rJ\u0017\u0010u\u001a\u00020M2\u0006\u0010t\u001a\u00020`H\u0002¢\u0006\u0004\bu\u0010vJ3\u0010|\u001a\u0004\u0018\u00010g2\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010z\u001a\u0004\u0018\u00010y2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020[0jH\u0002¢\u0006\u0004\b|\u0010}J\u001c\u0010\u007f\u001a\u0004\u0018\u00010g2\b\u0010z\u001a\u0004\u0018\u00010~H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J \u0010\u0083\u0001\u001a\u0004\u0018\u00010g2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020MH\u0002¢\u0006\u0005\b\u0088\u0001\u0010UJ>\u0010\u008c\u0001\u001a&\u0012\u0016\u0012\u00140K¢\u0006\u000f\b\u0089\u0001\u0012\n\b\u008a\u0001\u0012\u0005\b\b(\u008b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0j0f2\u0006\u0010e\u001a\u00020[H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0016\u0010\u008e\u0001\u001a\u00020`*\u00020KH\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0013\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J?\u0010\u0094\u0001\u001a'\u0012\u0017\u0012\u00150\u0093\u0001¢\u0006\u000f\b\u0089\u0001\u0012\n\b\u008a\u0001\u0012\u0005\b\b(\u008b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0j0f2\u0006\u0010e\u001a\u00020[H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u008d\u0001J\"\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020g0j2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020MH\u0002¢\u0006\u0005\b\u0099\u0001\u0010UJ\u0011\u0010\u009a\u0001\u001a\u00020MH\u0002¢\u0006\u0005\b\u009a\u0001\u0010UJ\u0010\u0010\u009b\u0001\u001a\u00020X¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009f\u0001\u001a\u00020M2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0010\u0010¡\u0001\u001a\u00020X¢\u0006\u0006\b¡\u0001\u0010\u009c\u0001J\u001d\u0010£\u0001\u001a\u00020X2\u000b\b\u0002\u0010¢\u0001\u001a\u0004\u0018\u00010[¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0010\u0010¥\u0001\u001a\u00020[¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0010\u0010§\u0001\u001a\u00020X¢\u0006\u0006\b§\u0001\u0010\u009c\u0001J\u0010\u0010¨\u0001\u001a\u00020X¢\u0006\u0006\b¨\u0001\u0010\u009c\u0001J\u001a\u0010©\u0001\u001a\u00020X2\b\b\u0002\u0010a\u001a\u00020`¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u000f\u0010«\u0001\u001a\u00020M¢\u0006\u0005\b«\u0001\u0010UJ\u000f\u0010¬\u0001\u001a\u00020M¢\u0006\u0005\b¬\u0001\u0010UJ\u0019\u0010®\u0001\u001a\u00020M2\u0007\u0010\u00ad\u0001\u001a\u00020[¢\u0006\u0006\b®\u0001\u0010¯\u0001R!\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010°\u0001R\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010°\u0001R\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010°\u0001R\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010°\u0001R\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010°\u0001R\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010°\u0001R\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010°\u0001R\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010°\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010±\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010²\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010³\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010´\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010µ\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010¶\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010·\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¸\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010¹\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010º\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010»\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010¼\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010½\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010¾\u0001R\u001b\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010¿\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010À\u0001R\u0015\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010Á\u0001R\u0015\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010Â\u0001R\u0015\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010Ã\u0001R\u0015\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010Ä\u0001R\u0015\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010Å\u0001R\u0015\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b@\u0010Æ\u0001R\u0015\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010Ç\u0001R\u0015\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010È\u0001R\u0015\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010É\u0001R\u0015\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bH\u0010Ê\u0001R\u001e\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020b0Ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R#\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020`0Î\u00018\u0006¢\u0006\u0010\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0019\u0010Ó\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0019\u0010Ú\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001f\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020[0j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001b\u0010Þ\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010à\u0001\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010â\u0001R\u0019\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010ã\u0001R\u001b\u0010ä\u0001\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001b\u0010æ\u0001\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010å\u0001R\u0019\u0010ç\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010¸\u0001R\u001a\u0010è\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u0018\u0010ê\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010é\u0001R-\u0010í\u0001\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\"0ë\u0001j\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"`ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R1\u0010ò\u0001\u001a\u00020`2\u0007\u0010ï\u0001\u001a\u00020`8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0005\bò\u0001\u0010r\"\u0005\bó\u0001\u0010vR\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ø\u0001R\u0019\u0010ú\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010¸\u0001R\u0019\u0010û\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010¸\u0001R\u0019\u0010ü\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010¸\u0001R\u001e\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001e\u0010\u0080\u0002\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010ÿ\u0001R$\u0010\u0082\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u0081\u0002\u0012\u0004\u0012\u00020M0f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R#\u0010\u0084\u0002\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010ÿ\u0001\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001e\u0010\u0087\u0002\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010ÿ\u0001R\u001e\u0010\u0088\u0002\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010ÿ\u0001R\u001e\u0010\u0089\u0002\u001a\t\u0012\u0004\u0012\u00020M0ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010ÿ\u0001R#\u0010\u008c\u0002\u001a\f\u0012\u0005\u0012\u00030\u008b\u0002\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u001b\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u00020b0Î\u00018F¢\u0006\b\u001a\u0006\b\u008e\u0002\u0010Ò\u0001¨\u0006\u0091\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel;", "Landroidx/lifecycle/r1;", "Lsk0/a;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "tipBoardContentRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepository;", "parksAvailabilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepository;", "experiencesAvailabilityRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperiencesToDiffUtilAdapterItemsMapper;", "experiencesToDiffUtilAdapterItemsMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperiencesToDiffUtilAdapterItemsMapper;", "diningExperiencesMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkToUiModelMapper;", "orionParkToUiModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkUiModelToParkPickerAdapterModelMapper;", "parkUiModelToAdapterModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceTypeSelectorAdapterModelMapper;", "experienceTypeModelMapper", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "genieOnboarding", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "orionOnboardingParkList", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumable", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "orionExperienceAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;", "orionDiningExperienceAnalyticsHelper", "", "callingClass", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "refreshValidator", "Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "waitTimeUseCase", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "internalDeepLinks", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;", "orionEligibilityGuestsCacheHelper", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "orionHubActions", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResultCallback;", "orionBookedExperienceModalActivityResultCallback", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "parkPreselectionChannel", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "somethingWentWrongDebugHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "annotatedStringHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper;", "orionLightningTogglePreferenceHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper;", "mapPurchasedBundleDomainModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper;", "mapPremierBundleDomainModelMapper", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "privatePlanData", "<init>", "(Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResultCallback;Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper;Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper;Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", OrionDeepLinkConstants.PAM_EXPERIENCES, "", "trackStateTipBoardExperiencesScreenLoad", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityParam", "fetchParkIdFromFacility", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLoading", "()V", "parkId", "facilityInfoToSelect", "Lkotlinx/coroutines/f2;", "loadAvailability", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getParkWithUpdatedOnboardingStatus", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "experienceType", "", "useCache", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "getExperiencesForParkWithFacility", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "park", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "addToModels", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getExperiencesForPark", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$Model;", "getLightningLaneToggleModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$Model;", "isBundleBannerDisplayed", "()Z", "isPremierBannerDisplayed", "isEnabled", "lightningLaneToggled", "(Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "eligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "bannerDisplay", "allParks", "addTipBoardBanner", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;Ljava/util/List;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "addTipBoardMultiPassBundleBanner", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "premierBundleBannerDisplay", "addTipBoardPremierBundleBanner", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "getPlanContainerState", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "onContainerStateChange", "Lkotlin/ParameterName;", "name", ServicesConstants.VALUE, "transformExperiencesToViewTypes", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;)Lkotlin/jvm/functions/Function1;", "getExperienceExist", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;)Z", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardGeniePlusBanner;", "getCurrentBannerState", "()Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardGeniePlusBanner;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "transformDiningExperiencesToViewTypes", "", "throwable", "getSomethingWentWrongModels", "(Ljava/lang/Throwable;)Ljava/util/List;", "sendReloadTipboardAnalytics", "sendReloadTipBoardBannerAnalytics", "initFlow", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResult;", "result", "saveBookedModalNavigation", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResult;)V", "onResume", "preferredPark", "loadParks", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;)Lkotlinx/coroutines/f2;", "getCurrentPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "reloadAllDataForCurrentPark", "onAccessibleRefreshAvailability", "refreshAvailability", "(Z)Lkotlinx/coroutines/f2;", "trackActionPullToRefresh", "closeSmartBanner", "parkUiModel", "onParkSelected", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;)V", "Lsk0/a;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResultCallback;", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "waitTimeReceiver", "Landroidx/lifecycle/m0;", "getWaitTimeReceiver", "()Landroidx/lifecycle/m0;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "Ljava/time/LocalTime;", "flexEligibilityWindowsTime", "Ljava/time/LocalTime;", "currentPark", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "currentExperienceTabTypeSelection", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "parks", "Ljava/util/List;", "orionExperiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "initialized", "Z", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "orionTipBoardBannerAdapterItem", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "orionTipBoardBundleBannerAdapterItem", "bannerDisplayPrice", "bannerContainerState", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "defaultContainerState", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "flexEligibilityWindowsTimeStatus", "Ljava/util/ArrayList;", "<set-?>", "isLightningLaneEnabled$delegate", "Ln1/b2;", "isLightningLaneEnabled", "setLightningLaneEnabled", "lightningRefreshJob", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "halfStackBundleData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "premierHalfStackBundleData", "preferredSectionAnalytics", "moreSectionAnalytics", "closedSectionAnalytics", "Lkotlin/Function0;", "parkPickerTask", "Lkotlin/jvm/functions/Function0;", "accessibleRefreshTask", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;", "geniePlusUnavailableBannerTask", "Lkotlin/jvm/functions/Function1;", "simplifiedPlanningTask", "getSimplifiedPlanningTask", "()Lkotlin/jvm/functions/Function0;", "showHalfStackPamTask", "showPremiumHalfStackPamTask", "geniePlusBannerTask", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "navigationEventForOnResume", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "getState", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1061:1\n85#2:1062\n117#2,2:1063\n463#3:1065\n413#3:1066\n1252#4,4:1067\n295#4,2:1071\n1617#4,9:1074\n1869#4:1083\n1870#4:1085\n1626#4:1086\n1563#4:1096\n1634#4,3:1097\n62#5:1073\n63#5:1087\n62#5,2:1088\n92#5,3:1090\n92#5,3:1093\n1#6:1084\n*S KotlinDebug\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel\n*L\n223#1:1062\n223#1:1063,2\n392#1:1065\n392#1:1066\n392#1:1067,4\n582#1:1071,2\n747#1:1074,9\n747#1:1083\n747#1:1085\n747#1:1086\n833#1:1096\n833#1:1097,3\n744#1:1073\n744#1:1087\n769#1:1088,2\n780#1:1090,3\n789#1:1093,3\n747#1:1084\n*E\n"})
public final class OrionExperienceViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final Function0<Unit> accessibleRefreshTask;

    @NotNull
    private final OrionAnnotatedStringHelper annotatedStringHelper;

    @NotNull
    private OrionTipBoardSmartBannerView.ContainerState bannerContainerState;

    @Nullable
    private GeniePlusBannerDisplayDomainV2 bannerDisplay;

    @NotNull
    private String bannerDisplayPrice;

    @NotNull
    private final String callingClass;

    @NotNull
    private String closedSectionAnalytics;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType currentExperienceTabTypeSelection;

    @Nullable
    private OrionParkUiModel currentPark;

    @NotNull
    private final OrionTipBoardSmartBannerView.ContainerState defaultContainerState;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @NotNull
    private final sk0.a<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> diningExperiencesMapper;

    @Nullable
    private GeniePlusEligibility eligibility;

    @NotNull
    private final sk0.a<OrionExperienceTypeSelectorAdapterModelMapper> experienceTypeModelMapper;

    @NotNull
    private final sk0.a<OrionTipBoardExperiencesAvailabilityRepository> experiencesAvailabilityRepository;

    @NotNull
    private final sk0.a<OrionExperiencesToDiffUtilAdapterItemsMapper> experiencesToDiffUtilAdapterItemsMapper;

    @NotNull
    private final OrionFacilityConsumableDataSource facilityConsumable;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @Nullable
    private LocalTime flexEligibilityWindowsTime;

    @NotNull
    private final ArrayList<String> flexEligibilityWindowsTimeStatus;

    @NotNull
    private final OrionGenieOnboarding genieOnboarding;

    @NotNull
    private final Function0<Unit> geniePlusBannerTask;

    @NotNull
    private final Function1<OrionPurchaseBannerUnavailableDelegateAdapter.Model, Unit> geniePlusUnavailableBannerTask;

    @Nullable
    private LightningLaneBundleData halfStackBundleData;
    private boolean initialized;

    @NotNull
    private final OrionInternalDeepLinks internalDeepLinks;

    /* JADX INFO: renamed from: isLightningLaneEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final b2 isLightningLaneEnabled;

    @Nullable
    private f2 lightningRefreshJob;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final MAPAMPremierBundleDomainModelMapper mapPremierBundleDomainModelMapper;

    @NotNull
    private final MAPAMPurchasedBundleDomainMapper mapPurchasedBundleDomainModelMapper;

    @NotNull
    private String moreSectionAnalytics;

    @Nullable
    private MAConsumeOnceEvent<OrionBookedExperienceModalActivityCTAAction> navigationEventForOnResume;

    @NotNull
    private final OrionBookedExperienceModalActivityResultCallback orionBookedExperienceModalActivityResultCallback;

    @NotNull
    private final OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper;

    @NotNull
    private final OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper;

    @NotNull
    private final OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper;

    @Nullable
    private OrionExperiences orionExperiences;

    @NotNull
    private final OrionExperiencesNavOutputs orionExperiencesNavOutputs;

    @NotNull
    private final OrionHubActions orionHubActions;

    @NotNull
    private final OrionLightningTogglePreferenceHelper orionLightningTogglePreferenceHelper;

    @NotNull
    private final OrionOnboardingParkList orionOnboardingParkList;

    @NotNull
    private final sk0.a<OrionParkToUiModelMapper> orionParkToUiModelMapper;

    @Nullable
    private MADiffUtilAdapterItem orionTipBoardBannerAdapterItem;

    @Nullable
    private MADiffUtilAdapterItem orionTipBoardBundleBannerAdapterItem;

    @NotNull
    private final Function0<Unit> parkPickerTask;

    @NotNull
    private final OrionParkPreselectionChannel parkPreselectionChannel;

    @NotNull
    private final sk0.a<OrionParkUiModelToParkPickerAdapterModelMapper> parkUiModelToAdapterModelMapper;

    @NotNull
    private List<OrionParkUiModel> parks;

    @NotNull
    private final sk0.a<OrionTipBoardParksAvailabilityRepository> parksAvailabilityRepository;

    @NotNull
    private String preferredSectionAnalytics;

    @Nullable
    private LightningLaneBundleData premierHalfStackBundleData;

    @NotNull
    private final MAPlanDataRepository privatePlanData;

    @NotNull
    private final OrionTipBoardRefreshValidator refreshValidator;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    private OrionTipBoardScreenContent screenContent;

    @NotNull
    private final Function0<Unit> showHalfStackPamTask;

    @NotNull
    private final Function0<Unit> showPremiumHalfStackPamTask;

    @NotNull
    private final Function0<Unit> simplifiedPlanningTask;

    @NotNull
    private final SomethingWentWrongDebugHelper somethingWentWrongDebugHelper;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @NotNull
    private final sk0.a<OrionScreenContentRepository<OrionTipBoardScreenContent>> tipBoardContentRepository;

    @NotNull
    private final m0<Boolean> waitTimeReceiver;

    @NotNull
    private final OrionRealTimeWaitTimesUseCase waitTimeUseCase;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "", "<init>", "()V", "ScreenContentRetrieved", "Loading", "ParksRetrieved", "ChangeParkSelected", "AttractionsRetrieved", "AvailabilityServiceFailure", "OnAccessibleRefresh", "Error", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$AttractionsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$AvailabilityServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ChangeParkSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$OnAccessibleRefresh;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ParksRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ScreenContentRetrieved;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$AvailabilityServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "listItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getListItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AvailabilityServiceFailure extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> listItems;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AvailabilityServiceFailure(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "listItems");
                this.listItems = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AvailabilityServiceFailure copy$default(AvailabilityServiceFailure availabilityServiceFailure, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = availabilityServiceFailure.listItems;
                }
                return availabilityServiceFailure.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.listItems;
            }

            @NotNull
            public final AvailabilityServiceFailure copy(@NotNull List<? extends MADiffUtilAdapterItem> listItems) {
                Intrinsics.checkNotNullParameter(listItems, "listItems");
                return new AvailabilityServiceFailure(listItems);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AvailabilityServiceFailure) && Intrinsics.areEqual(this.listItems, ((AvailabilityServiceFailure) other).listItems);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getListItems() {
                return this.listItems;
            }

            public int hashCode() {
                return this.listItems.hashCode();
            }

            @NotNull
            public String toString() {
                return "AvailabilityServiceFailure(listItems=" + this.listItems + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ChangeParkSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "modalTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "currentPark", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "parks", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Ljava/util/List;)V", "getModalTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCurrentPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getParks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ChangeParkSelected extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final OrionParkUiModel currentPark;

            @NotNull
            private final TextWithAccessibility modalTitle;

            @NotNull
            private final List<OrionParkUiModel> parks;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangeParkSelected(@NotNull TextWithAccessibility textWithAccessibility, @Nullable OrionParkUiModel orionParkUiModel, @NotNull List<OrionParkUiModel> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "modalTitle");
                Intrinsics.checkNotNullParameter(list, "parks");
                this.modalTitle = textWithAccessibility;
                this.currentPark = orionParkUiModel;
                this.parks = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ChangeParkSelected copy$default(ChangeParkSelected changeParkSelected, TextWithAccessibility textWithAccessibility, OrionParkUiModel orionParkUiModel, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = changeParkSelected.modalTitle;
                }
                if ((i & 2) != 0) {
                    orionParkUiModel = changeParkSelected.currentPark;
                }
                if ((i & 4) != 0) {
                    list = changeParkSelected.parks;
                }
                return changeParkSelected.copy(textWithAccessibility, orionParkUiModel, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getModalTitle() {
                return this.modalTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionParkUiModel getCurrentPark() {
                return this.currentPark;
            }

            @NotNull
            public final List<OrionParkUiModel> component3() {
                return this.parks;
            }

            @NotNull
            public final ChangeParkSelected copy(@NotNull TextWithAccessibility modalTitle, @Nullable OrionParkUiModel currentPark, @NotNull List<OrionParkUiModel> parks) {
                Intrinsics.checkNotNullParameter(modalTitle, "modalTitle");
                Intrinsics.checkNotNullParameter(parks, "parks");
                return new ChangeParkSelected(modalTitle, currentPark, parks);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ChangeParkSelected)) {
                    return false;
                }
                ChangeParkSelected changeParkSelected = (ChangeParkSelected) other;
                return Intrinsics.areEqual(this.modalTitle, changeParkSelected.modalTitle) && Intrinsics.areEqual(this.currentPark, changeParkSelected.currentPark) && Intrinsics.areEqual(this.parks, changeParkSelected.parks);
            }

            @Nullable
            public final OrionParkUiModel getCurrentPark() {
                return this.currentPark;
            }

            @NotNull
            public final TextWithAccessibility getModalTitle() {
                return this.modalTitle;
            }

            @NotNull
            public final List<OrionParkUiModel> getParks() {
                return this.parks;
            }

            public int hashCode() {
                int iHashCode = this.modalTitle.hashCode() * 31;
                OrionParkUiModel orionParkUiModel = this.currentPark;
                return ((iHashCode + (orionParkUiModel == null ? 0 : orionParkUiModel.hashCode())) * 31) + this.parks.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangeParkSelected(modalTitle=" + this.modalTitle + ", currentPark=" + this.currentPark + ", parks=" + this.parks + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "loadingText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLoadingText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingText");
                this.loadingText = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.loadingText;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getLoadingText() {
                return this.loadingText;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility loadingText) {
                Intrinsics.checkNotNullParameter(loadingText, "loadingText");
                return new Loading(loadingText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loadingText, ((Loading) other).loadingText);
            }

            @NotNull
            public final TextWithAccessibility getLoadingText() {
                return this.loadingText;
            }

            public int hashCode() {
                return this.loadingText.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loadingText=" + this.loadingText + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$OnAccessibleRefresh;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnAccessibleRefresh extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final OnAccessibleRefresh INSTANCE = new OnAccessibleRefresh();

            private OnAccessibleRefresh() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ParksRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "initialSelectedParkId", "", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getInitialSelectedParkId", "()Ljava/lang/String;", "getParks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ParksRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final String initialSelectedParkId;

            @NotNull
            private final List<OrionParkUiModel> parks;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ParksRetrieved(@NotNull String str, @NotNull List<OrionParkUiModel> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "initialSelectedParkId");
                Intrinsics.checkNotNullParameter(list, "parks");
                this.initialSelectedParkId = str;
                this.parks = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ParksRetrieved copy$default(ParksRetrieved parksRetrieved, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = parksRetrieved.initialSelectedParkId;
                }
                if ((i & 2) != 0) {
                    list = parksRetrieved.parks;
                }
                return parksRetrieved.copy(str, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getInitialSelectedParkId() {
                return this.initialSelectedParkId;
            }

            @NotNull
            public final List<OrionParkUiModel> component2() {
                return this.parks;
            }

            @NotNull
            public final ParksRetrieved copy(@NotNull String initialSelectedParkId, @NotNull List<OrionParkUiModel> parks) {
                Intrinsics.checkNotNullParameter(initialSelectedParkId, "initialSelectedParkId");
                Intrinsics.checkNotNullParameter(parks, "parks");
                return new ParksRetrieved(initialSelectedParkId, parks);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ParksRetrieved)) {
                    return false;
                }
                ParksRetrieved parksRetrieved = (ParksRetrieved) other;
                return Intrinsics.areEqual(this.initialSelectedParkId, parksRetrieved.initialSelectedParkId) && Intrinsics.areEqual(this.parks, parksRetrieved.parks);
            }

            @NotNull
            public final String getInitialSelectedParkId() {
                return this.initialSelectedParkId;
            }

            @NotNull
            public final List<OrionParkUiModel> getParks() {
                return this.parks;
            }

            public int hashCode() {
                return (this.initialSelectedParkId.hashCode() * 31) + this.parks.hashCode();
            }

            @NotNull
            public String toString() {
                return "ParksRetrieved(initialSelectedParkId=" + this.initialSelectedParkId + ", parks=" + this.parks + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final OrionTipBoardScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull OrionTipBoardScreenContent orionTipBoardScreenContent) {
                super(null);
                Intrinsics.checkNotNullParameter(orionTipBoardScreenContent, "screenContent");
                this.screenContent = orionTipBoardScreenContent;
            }

            public static /* synthetic */ ScreenContentRetrieved copy$default(ScreenContentRetrieved screenContentRetrieved, OrionTipBoardScreenContent orionTipBoardScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionTipBoardScreenContent = screenContentRetrieved.screenContent;
                }
                return screenContentRetrieved.copy(orionTipBoardScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionTipBoardScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final ScreenContentRetrieved copy(@NotNull OrionTipBoardScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new ScreenContentRetrieved(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScreenContentRetrieved) && Intrinsics.areEqual(this.screenContent, ((ScreenContentRetrieved) other).screenContent);
            }

            @NotNull
            public final OrionTipBoardScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentRetrieved(screenContent=" + this.screenContent + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0014\u001a\u00020\bHÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$AttractionsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "listItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "scrollToIndex", "", "refreshedUsingCache", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Z)V", "getListItems", "()Ljava/util/List;", "getScrollToIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRefreshedUsingCache", "()Z", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Integer;Z)Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$AttractionsRetrieved;", "equals", "other", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AttractionsRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> listItems;
            private final boolean refreshedUsingCache;

            @Nullable
            private final Integer scrollToIndex;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AttractionsRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, @Nullable Integer num, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "listItems");
                this.listItems = list;
                this.scrollToIndex = num;
                this.refreshedUsingCache = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AttractionsRetrieved copy$default(AttractionsRetrieved attractionsRetrieved, List list, Integer num, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = attractionsRetrieved.listItems;
                }
                if ((i & 2) != 0) {
                    num = attractionsRetrieved.scrollToIndex;
                }
                if ((i & 4) != 0) {
                    z = attractionsRetrieved.refreshedUsingCache;
                }
                return attractionsRetrieved.copy(list, num, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.listItems;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getScrollToIndex() {
                return this.scrollToIndex;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getRefreshedUsingCache() {
                return this.refreshedUsingCache;
            }

            @NotNull
            public final AttractionsRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> listItems, @Nullable Integer scrollToIndex, boolean refreshedUsingCache) {
                Intrinsics.checkNotNullParameter(listItems, "listItems");
                return new AttractionsRetrieved(listItems, scrollToIndex, refreshedUsingCache);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AttractionsRetrieved)) {
                    return false;
                }
                AttractionsRetrieved attractionsRetrieved = (AttractionsRetrieved) other;
                return Intrinsics.areEqual(this.listItems, attractionsRetrieved.listItems) && Intrinsics.areEqual(this.scrollToIndex, attractionsRetrieved.scrollToIndex) && this.refreshedUsingCache == attractionsRetrieved.refreshedUsingCache;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getListItems() {
                return this.listItems;
            }

            public final boolean getRefreshedUsingCache() {
                return this.refreshedUsingCache;
            }

            @Nullable
            public final Integer getScrollToIndex() {
                return this.scrollToIndex;
            }

            public int hashCode() {
                int iHashCode = this.listItems.hashCode() * 31;
                Integer num = this.scrollToIndex;
                return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.refreshedUsingCache);
            }

            @NotNull
            public String toString() {
                return "AttractionsRetrieved(listItems=" + this.listItems + ", scrollToIndex=" + this.scrollToIndex + ", refreshedUsingCache=" + this.refreshedUsingCache + ")";
            }

            public /* synthetic */ AttractionsRetrieved(List list, Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.values().length];
            try {
                iArr[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.DINING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrionTipBoardSmartBannerView.ContainerState.values().length];
            try {
                iArr2[OrionTipBoardSmartBannerView.ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[OrionTipBoardSmartBannerView.ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$addTipBoardBanner$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<OrionTipBoardSmartBannerView.ContainerState> {
        AnonymousClass2(Object obj) {
            super(0, obj, OrionExperienceViewModel.class, "getPlanContainerState", "getPlanContainerState()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final OrionTipBoardSmartBannerView.ContainerState m227invoke() {
            return ((OrionExperienceViewModel) ((CallableReference) this).receiver).getBannerContainerState();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$addTipBoardBanner$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, OrionExperienceViewModel.class, "onContainerStateChange", "onContainerStateChange()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m228invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m228invoke() throws NoWhenBranchMatchedException {
            ((OrionExperienceViewModel) ((CallableReference) this).receiver).onContainerStateChange();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$fetchParkIdFromFacility$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel", f = "OrionExperienceViewModel.kt", i = {0}, l = {522}, m = "fetchParkIdFromFacility", n = {"facilityParam"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionExperienceViewModel.this.fetchParkIdFromFacility(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getExperiencesForPark$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel", f = "OrionExperienceViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {758, 784}, m = "getExperiencesForPark", n = {"park", "experienceType", "addToModels", "eligibilityGuestIds", "useCache", "park", "experienceType", "addToModels", "eligibilityGuestIds", "useCache"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
    static final class C00801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00801(Continuation<? super C00801> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionExperienceViewModel.this.getExperiencesForPark(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getExperiencesForParkWithFacility$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getExperiencesForParkWithFacility$2", f = "OrionExperienceViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {642, 650, 658, 666}, m = "invokeSuspend", n = {"park", "parkPickerModel", "models", "experienceTypeModel", "park", "parkPickerModel", "models", "experienceTypeModel", "experiencesResponse", "park", "parkPickerModel", "models", "experienceTypeModel", "experiencesResponse", "planData", "it", "$i$a$-let-OrionExperienceViewModel$getExperiencesForParkWithFacility$2$uiState$1", "park", "parkPickerModel", "models", "experienceTypeModel", "experiencesResponse", "planData", "it", "$i$a$-let-OrionExperienceViewModel$getExperiencesForParkWithFacility$2$uiState$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionExperienceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$getExperiencesForParkWithFacility$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1061:1\n360#2,7:1062\n1#3:1069\n*S KotlinDebug\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$getExperiencesForParkWithFacility$2\n*L\n693#1:1062,7\n*E\n"})
    static final class C00812 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType $experienceType;
        final /* synthetic */ OrionFacilityInfo $facilityInfoToSelect;
        final /* synthetic */ String $parkId;
        final /* synthetic */ boolean $useCache;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getExperiencesForParkWithFacility$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.values().length];
                try {
                    iArr[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.DINING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00812(String str, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType, boolean z, OrionFacilityInfo orionFacilityInfo, Continuation<? super C00812> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$experienceType = experienceTypeSelectorTabType;
            this.$useCache = z;
            this.$facilityInfoToSelect = orionFacilityInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit invokeSuspend$lambda$0(OrionExperienceViewModel orionExperienceViewModel, String str, OrionFacilityInfo orionFacilityInfo, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType) throws NoWhenBranchMatchedException {
            if (experienceTypeSelectorTabType == orionExperienceViewModel.currentExperienceTabTypeSelection || experienceTypeSelectorTabType == null) {
                return Unit.INSTANCE;
            }
            orionExperienceViewModel.currentExperienceTabTypeSelection = experienceTypeSelectorTabType;
            int i = WhenMappings.$EnumSwitchMapping$0[experienceTypeSelectorTabType.ordinal()];
            if (i == 1) {
                orionExperienceViewModel.orionExperienceAnalyticsHelper.trackActionExperiencesTabClick();
                kotlinx.coroutines.i.d(s1.a(orionExperienceViewModel), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1(orionExperienceViewModel, str, orionFacilityInfo, null), 3, (Object) null);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                orionExperienceViewModel.orionExperienceAnalyticsHelper.trackActionDiningTabClick();
                kotlinx.coroutines.i.d(s1.a(orionExperienceViewModel), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$2(orionExperienceViewModel, str, orionFacilityInfo, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(List list, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
            list.add(mADiffUtilAdapterItem);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00812(this.$parkId, this.$experienceType, this.$useCache, this.$facilityInfoToSelect, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:101:0x0301  */
        /* JADX WARN: Code duplicated, block: B:106:0x0323  */
        /* JADX WARN: Code duplicated, block: B:109:0x0330  */
        /* JADX WARN: Code duplicated, block: B:111:0x033a  */
        /* JADX WARN: Code duplicated, block: B:118:0x035d  */
        /* JADX WARN: Code duplicated, block: B:119:0x035f  */
        /* JADX WARN: Code duplicated, block: B:122:0x0384  */
        /* JADX WARN: Code duplicated, block: B:124:0x038b  */
        /* JADX WARN: Code duplicated, block: B:126:0x039b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:127:0x039d  */
        /* JADX WARN: Code duplicated, block: B:129:0x03b1  */
        /* JADX WARN: Code duplicated, block: B:132:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:134:0x03e5  */
        /* JADX WARN: Code duplicated, block: B:136:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:138:0x03ff  */
        /* JADX WARN: Code duplicated, block: B:141:0x0417  */
        /* JADX WARN: Code duplicated, block: B:145:0x0440  */
        /* JADX WARN: Code duplicated, block: B:146:0x0445  */
        /* JADX WARN: Code duplicated, block: B:149:0x0469  */
        /* JADX WARN: Code duplicated, block: B:152:0x0352 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:153:0x034f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:37:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:39:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:41:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:42:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:45:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:48:0x01de  */
        /* JADX WARN: Code duplicated, block: B:49:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:53:0x021a  */
        /* JADX WARN: Code duplicated, block: B:56:0x0231  */
        /* JADX WARN: Code duplicated, block: B:59:0x023c  */
        /* JADX WARN: Code duplicated, block: B:62:0x024f  */
        /* JADX WARN: Code duplicated, block: B:64:0x0256  */
        /* JADX WARN: Code duplicated, block: B:68:0x028e  */
        /* JADX WARN: Code duplicated, block: B:71:0x029d  */
        /* JADX WARN: Code duplicated, block: B:72:0x02a2  */
        /* JADX WARN: Code duplicated, block: B:74:0x02a5  */
        /* JADX WARN: Code duplicated, block: B:79:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:81:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:83:0x02bf  */
        /* JADX WARN: Code duplicated, block: B:86:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:89:0x02d1  */
        /* JADX WARN: Code duplicated, block: B:92:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:93:0x02e2  */
        /* JADX WARN: Code duplicated, block: B:96:0x02e9  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionExperienceTypeSelectorDelegateAdapter.Model experienceTypeSelectorAdapterModel;
            C00812 c00812;
            Object experiencesForPark;
            OrionParkUiModel orionParkUiModel;
            List list;
            OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel;
            Object planData;
            Result result;
            List list2;
            OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel2;
            OrionParkUiModel orionParkUiModel2;
            OrionExperienceTypeSelectorDelegateAdapter.Model model;
            MAPlanDataContent mAPlanDataContent;
            List list3;
            OrionParkUiModel orionParkUiModel3;
            C00812 c00813;
            int i;
            OrionTipBoardScreenContent orionTipBoardScreenContent;
            OrionTipBoardScreenContent orionTipBoardScreenContent2;
            OrionTipBoardScreenContent orionTipBoardScreenContent3;
            OrionTipBoardScreenContent orionTipBoardScreenContent4;
            OrionTipBoardScreenContent orionTipBoardScreenContent5;
            OrionTipBoardScreenContent orionTipBoardScreenContent6;
            OrionExperiences orionExperiences;
            int i2;
            OrionExperienceViewModel orionExperienceViewModel;
            OrionExperiences orionExperiences2;
            LightningLaneBundleBannerDisplay bundleBannerDisplay;
            OrionTipBoardScreenContent orionTipBoardScreenContent7;
            OrionParkUiModel orionParkUiModel4;
            List<String> onboardedGuests;
            OrionParkUiModel orionParkUiModel5;
            Object objInvoke;
            OrionExperienceViewModel orionExperienceViewModel2;
            OrionExperienceTypeSelectorDelegateAdapter.Model model2;
            OrionParkUiModel orionParkUiModel6;
            int i3;
            OrionExperiences orionExperiences3;
            PremierPassBanner purchasedBanner;
            OrionExperiences orionExperiences4;
            List<OrionExperience> experiences;
            Object objInvoke2;
            Result result2;
            List list4;
            OrionExperiences orionExperiences5;
            OrionExperienceViewModel orionExperienceViewModel3;
            DomainLightningLanePremierBannerDisplay premierBannerDisplay;
            OrionFacilityInfo orionFacilityInfo;
            Integer num;
            Iterator it;
            int i4;
            Integer numBoxInt;
            OrionExperienceViewType orionExperienceViewType;
            OrionExperiences orionExperiences6;
            LightningLaneBundleBannerDisplay bundleBannerDisplay2;
            OrionExperiences orionExperiences7;
            PremierPassBanner purchasedBanner2;
            MADiffUtilAdapterItem mADiffUtilAdapterItemAddTipBoardPremierBundleBanner;
            OrionExperiences orionExperiences8;
            LightningLaneBundleBannerDisplay bundleBannerDisplay3;
            MADiffUtilAdapterItem mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner;
            DomainLightningLanePremierBannerDisplay premierBannerDisplay2;
            OrionExperiences orionExperiences9;
            PremierPassBanner purchasedBanner3;
            DomainLightningLanePremierBannerDisplay premierBannerDisplay3;
            C00812 c00814 = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = c00814.label;
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                OrionParkUiModel parkWithUpdatedOnboardingStatus = OrionExperienceViewModel.this.getParkWithUpdatedOnboardingStatus(c00814.$parkId);
                if (parkWithUpdatedOnboardingStatus == null) {
                    return new UiState.AvailabilityServiceFailure(OrionExperienceViewModel.this.getSomethingWentWrongModels(MAStackTraceAtCurrentLocation.Companion.getThrowable()));
                }
                OrionParkUiModelToParkPickerAdapterModelMapper orionParkUiModelToParkPickerAdapterModelMapper = (OrionParkUiModelToParkPickerAdapterModelMapper) OrionExperienceViewModel.this.parkUiModelToAdapterModelMapper.get();
                OrionTipBoardScreenContent orionTipBoardScreenContent8 = OrionExperienceViewModel.this.screenContent;
                if (orionTipBoardScreenContent8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent8 = null;
                }
                OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel pickerDelegateAdapterModel = orionParkUiModelToParkPickerAdapterModelMapper.getPickerDelegateAdapterModel(parkWithUpdatedOnboardingStatus, orionTipBoardScreenContent8, OrionExperienceViewModel.this.accessibleRefreshTask, OrionExperienceViewModel.this.parkPickerTask);
                final ArrayList arrayList = new ArrayList();
                arrayList.add(pickerDelegateAdapterModel);
                OrionExperienceTypeSelectorAdapterModelMapper orionExperienceTypeSelectorAdapterModelMapper = (OrionExperienceTypeSelectorAdapterModelMapper) OrionExperienceViewModel.this.experienceTypeModelMapper.get();
                OrionTipBoardScreenContent orionTipBoardScreenContent9 = OrionExperienceViewModel.this.screenContent;
                if (orionTipBoardScreenContent9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent9 = null;
                }
                String parkId = parkWithUpdatedOnboardingStatus.getParkId();
                OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType = OrionExperienceViewModel.this.currentExperienceTabTypeSelection;
                final OrionExperienceViewModel orionExperienceViewModel4 = OrionExperienceViewModel.this;
                final String str = c00814.$parkId;
                final OrionFacilityInfo orionFacilityInfo2 = c00814.$facilityInfoToSelect;
                experienceTypeSelectorAdapterModel = orionExperienceTypeSelectorAdapterModelMapper.getExperienceTypeSelectorAdapterModel(orionTipBoardScreenContent9, parkId, experienceTypeSelectorTabType, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.a0
                    public final Object invoke(Object obj2) {
                        return OrionExperienceViewModel.C00812.invokeSuspend$lambda$0(orionExperienceViewModel4, str, orionFacilityInfo2, (OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType) obj2);
                    }
                });
                OrionExperienceViewModel orionExperienceViewModel5 = OrionExperienceViewModel.this;
                OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType2 = c00814.$experienceType;
                boolean z = c00814.$useCache;
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.b0
                    public final Object invoke(Object obj2) {
                        return OrionExperienceViewModel.C00812.invokeSuspend$lambda$1(arrayList, (MADiffUtilAdapterItem) obj2);
                    }
                };
                c00814.L$0 = parkWithUpdatedOnboardingStatus;
                c00814.L$1 = SpillingKt.nullOutSpilledVariable(pickerDelegateAdapterModel);
                c00814.L$2 = arrayList;
                c00814.L$3 = experienceTypeSelectorAdapterModel;
                c00814.label = 1;
                c00812 = c00814;
                experiencesForPark = orionExperienceViewModel5.getExperiencesForPark(parkWithUpdatedOnboardingStatus, experienceTypeSelectorTabType2, z, function1, c00812);
                if (experiencesForPark != coroutine_suspended) {
                    orionParkUiModel = parkWithUpdatedOnboardingStatus;
                    list = arrayList;
                    orionTipBoardParkPickerComposeDelegateAdapterModel = pickerDelegateAdapterModel;
                }
                return coroutine_suspended;
            }
            if (i5 == 1) {
                OrionExperienceTypeSelectorDelegateAdapter.Model model3 = (OrionExperienceTypeSelectorDelegateAdapter.Model) c00814.L$3;
                list = (List) c00814.L$2;
                orionTipBoardParkPickerComposeDelegateAdapterModel = (OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel) c00814.L$1;
                orionParkUiModel = (OrionParkUiModel) c00814.L$0;
                ResultKt.throwOnFailure(obj);
                experienceTypeSelectorAdapterModel = model3;
                c00812 = c00814;
                experiencesForPark = obj;
            } else {
                if (i5 == 2) {
                    Result result3 = (Result) c00814.L$4;
                    OrionExperienceTypeSelectorDelegateAdapter.Model model4 = (OrionExperienceTypeSelectorDelegateAdapter.Model) c00814.L$3;
                    List list5 = (List) c00814.L$2;
                    OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel3 = (OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel) c00814.L$1;
                    OrionParkUiModel orionParkUiModel7 = (OrionParkUiModel) c00814.L$0;
                    ResultKt.throwOnFailure(obj);
                    result = result3;
                    model = model4;
                    list2 = list5;
                    orionTipBoardParkPickerComposeDelegateAdapterModel2 = orionTipBoardParkPickerComposeDelegateAdapterModel3;
                    orionParkUiModel2 = orionParkUiModel7;
                    c00812 = c00814;
                    planData = obj;
                    mAPlanDataContent = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) planData);
                    list3 = list2;
                    list3.add(model);
                    if (result instanceof Result.Success) {
                        orionParkUiModel3 = orionParkUiModel2;
                        c00813 = c00812;
                        if (result instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = WhenMappings.$EnumSwitchMapping$0[OrionExperienceViewModel.this.currentExperienceTabTypeSelection.ordinal()];
                        if (i != 1) {
                            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                            String str2 = OrionExperienceViewModel.this.callingClass;
                            orionTipBoardScreenContent = OrionExperienceViewModel.this.screenContent;
                            if (orionTipBoardScreenContent == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                                orionTipBoardScreenContent = null;
                            }
                            String text = orionTipBoardScreenContent.getExperienceLoadError().getDescription().getText();
                            orionTipBoardScreenContent2 = OrionExperienceViewModel.this.screenContent;
                            if (orionTipBoardScreenContent2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                                orionTipBoardScreenContent2 = null;
                            }
                            orionExperienceAnalyticsHelper.trackStateAvailabilityServiceError(str2, text, orionTipBoardScreenContent2.getExperienceLoadError().getTitle().getText(), "Experiences", OrionExperienceAnalyticsConstants.VALUE_STATE_AVAILABILITY_EXPERIENCES_ERROR, orionParkUiModel3.getParkName());
                        } else {
                            if (i == 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper2 = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                            String str3 = OrionExperienceViewModel.this.callingClass;
                            orionTipBoardScreenContent5 = OrionExperienceViewModel.this.screenContent;
                            if (orionTipBoardScreenContent5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                                orionTipBoardScreenContent5 = null;
                            }
                            String text2 = orionTipBoardScreenContent5.getExperienceLoadError().getDescription().getText();
                            orionTipBoardScreenContent6 = OrionExperienceViewModel.this.screenContent;
                            if (orionTipBoardScreenContent6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                                orionTipBoardScreenContent6 = null;
                            }
                            orionExperienceAnalyticsHelper2.trackStateAvailabilityServiceError(str3, text2, orionTipBoardScreenContent6.getExperienceLoadError().getTitle().getText(), "Dining", OrionExperienceAnalyticsConstants.VALUE_STATE_AVAILABILITY_DINING_ERROR, orionParkUiModel3.getParkName());
                        }
                        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper3 = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                        orionTipBoardScreenContent3 = OrionExperienceViewModel.this.screenContent;
                        if (orionTipBoardScreenContent3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent4 = null;
                        } else {
                            orionTipBoardScreenContent4 = orionTipBoardScreenContent3;
                        }
                        orionExperienceAnalyticsHelper3.trackActionBannerUnavailable(orionTipBoardScreenContent4.getNoPreferredExperiences().getText());
                        return new UiState.AvailabilityServiceFailure(CollectionsKt.plus(list3, OrionExperienceViewModel.this.getSomethingWentWrongModels(((Result.Failure) result).getException())));
                    }
                    orionExperiences = OrionExperienceViewModel.this.orionExperiences;
                    if (orionExperiences != null) {
                        orionExperienceViewModel = OrionExperienceViewModel.this;
                        if (orionExperienceViewModel.currentExperienceTabTypeSelection == OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES) {
                            MAPAMPurchasedBundleDomainMapper mAPAMPurchasedBundleDomainMapper = orionExperienceViewModel.mapPurchasedBundleDomainModelMapper;
                            orionExperiences2 = orionExperienceViewModel.orionExperiences;
                            if (orionExperiences2 != null) {
                                bundleBannerDisplay = orionExperiences2.getBundleBannerDisplay();
                            } else {
                                bundleBannerDisplay = null;
                            }
                            orionTipBoardScreenContent7 = orionExperienceViewModel.screenContent;
                            if (orionTipBoardScreenContent7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                                orionTipBoardScreenContent7 = null;
                            }
                            List<OrionParkUiModel> list6 = orionExperienceViewModel.parks;
                            String parkName = orionParkUiModel2.getParkName();
                            orionParkUiModel4 = orionExperienceViewModel.currentPark;
                            if (orionParkUiModel4 != null) {
                                onboardedGuests = orionParkUiModel4.getOnboardedGuests();
                            } else {
                                onboardedGuests = null;
                            }
                            c00812.L$0 = orionParkUiModel2;
                            orionParkUiModel5 = orionParkUiModel2;
                            c00812.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel2);
                            c00812.L$2 = list2;
                            c00812.L$3 = SpillingKt.nullOutSpilledVariable(model);
                            c00812.L$4 = result;
                            c00812.L$5 = mAPlanDataContent;
                            c00812.L$6 = orionExperienceViewModel;
                            c00812.L$7 = orionExperiences;
                            c00812.L$8 = orionExperienceViewModel;
                            c00812.I$0 = 0;
                            c00812.label = 3;
                            c00814 = c00812;
                            i2 = 0;
                            objInvoke = mAPAMPurchasedBundleDomainMapper.invoke(bundleBannerDisplay, orionTipBoardScreenContent7, list6, mAPlanDataContent, parkName, onboardedGuests, c00814);
                            if (objInvoke != coroutine_suspended) {
                                orionExperienceViewModel2 = orionExperienceViewModel;
                                model2 = model;
                                orionParkUiModel6 = orionParkUiModel5;
                                i3 = 0;
                                MAPlanDataContent mAPlanDataContent2 = mAPlanDataContent;
                                orionExperienceViewModel2.halfStackBundleData = (LightningLaneBundleData) objInvoke;
                                MAPAMPremierBundleDomainModelMapper mAPAMPremierBundleDomainModelMapper = orionExperienceViewModel.mapPremierBundleDomainModelMapper;
                                orionExperiences3 = orionExperienceViewModel.orionExperiences;
                                if (orionExperiences3 != null) {
                                    purchasedBanner = null;
                                } else {
                                    purchasedBanner = null;
                                }
                                List<OrionParkUiModel> list7 = orionExperienceViewModel.parks;
                                boolean zIsDLR = orionExperienceViewModel.maParkAppConfiguration.isDLR();
                                orionExperiences4 = orionExperienceViewModel.orionExperiences;
                                if (orionExperiences4 != null) {
                                    experiences = orionExperiences4.getExperiences();
                                } else {
                                    experiences = null;
                                }
                                OrionExperienceTypeSelectorDelegateAdapter.Model model5 = model2;
                                String parkName2 = orionParkUiModel6.getParkName();
                                c00814.L$0 = SpillingKt.nullOutSpilledVariable(orionParkUiModel6);
                                c00814.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel2);
                                c00814.L$2 = list2;
                                c00814.L$3 = SpillingKt.nullOutSpilledVariable(model5);
                                c00814.L$4 = result;
                                c00814.L$5 = SpillingKt.nullOutSpilledVariable(mAPlanDataContent2);
                                c00814.L$6 = orionExperienceViewModel;
                                c00814.L$7 = orionExperiences;
                                c00814.L$8 = orionExperienceViewModel;
                                c00814.I$0 = i3;
                                c00814.label = 4;
                                objInvoke2 = mAPAMPremierBundleDomainModelMapper.invoke(purchasedBanner, list7, zIsDLR, experiences, mAPlanDataContent2, parkName2, c00814);
                                if (objInvoke2 != coroutine_suspended) {
                                    result2 = result;
                                    list4 = list2;
                                    orionExperiences5 = orionExperiences;
                                    orionExperienceViewModel3 = orionExperienceViewModel;
                                }
                            }
                            return coroutine_suspended;
                        }
                        CollectionsKt.addAll(list2, (Iterable) ((Result.Success) result).getData());
                        orionFacilityInfo = c00814.$facilityInfoToSelect;
                        if (orionFacilityInfo != null) {
                            it = list2.iterator();
                            i4 = i2;
                            while (true) {
                                if (!it.hasNext()) {
                                    i4 = -1;
                                    break;
                                }
                                orionExperienceViewType = (MADiffUtilAdapterItem) it.next();
                                if (!(orionExperienceViewType instanceof OrionExperienceViewType) && Intrinsics.areEqual(orionExperienceViewType.getFacility().getId(), orionFacilityInfo.getId())) {
                                    break;
                                }
                                i4++;
                            }
                            numBoxInt = Boxing.boxInt(i4);
                            if (numBoxInt.intValue() != -1) {
                                num = numBoxInt;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        OrionExperienceViewModel.this.refreshValidator.resetTimeElapsedSinceRefresh();
                        OrionExperienceViewModel.this.orionExperienceAnalyticsHelper.setPageLoadTime(TimeExtensionsKt.toLocalDateTime(OrionExperienceViewModel.this.time));
                        return new UiState.AttractionsRetrieved(list2, num, c00814.$useCache);
                    }
                    c00814 = c00812;
                    i2 = 0;
                    CollectionsKt.addAll(list2, (Iterable) ((Result.Success) result).getData());
                    orionFacilityInfo = c00814.$facilityInfoToSelect;
                    if (orionFacilityInfo != null) {
                        it = list2.iterator();
                        i4 = i2;
                        while (true) {
                            if (!it.hasNext()) {
                                i4 = -1;
                                break;
                            }
                            orionExperienceViewType = (MADiffUtilAdapterItem) it.next();
                            if (!(orionExperienceViewType instanceof OrionExperienceViewType)) {
                            }
                            i4++;
                        }
                        numBoxInt = Boxing.boxInt(i4);
                        if (numBoxInt.intValue() != -1) {
                            num = numBoxInt;
                        } else {
                            num = null;
                        }
                    } else {
                        num = null;
                    }
                    OrionExperienceViewModel.this.refreshValidator.resetTimeElapsedSinceRefresh();
                    OrionExperienceViewModel.this.orionExperienceAnalyticsHelper.setPageLoadTime(TimeExtensionsKt.toLocalDateTime(OrionExperienceViewModel.this.time));
                    return new UiState.AttractionsRetrieved(list2, num, c00814.$useCache);
                }
                if (i5 == 3) {
                    int i6 = c00814.I$0;
                    OrionExperienceViewModel orionExperienceViewModel6 = (OrionExperienceViewModel) c00814.L$8;
                    OrionExperiences orionExperiences10 = (OrionExperiences) c00814.L$7;
                    OrionExperienceViewModel orionExperienceViewModel7 = (OrionExperienceViewModel) c00814.L$6;
                    mAPlanDataContent = (MAPlanDataContent) c00814.L$5;
                    Result result4 = (Result) c00814.L$4;
                    model2 = (OrionExperienceTypeSelectorDelegateAdapter.Model) c00814.L$3;
                    List list8 = (List) c00814.L$2;
                    OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel4 = (OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel) c00814.L$1;
                    orionParkUiModel6 = (OrionParkUiModel) c00814.L$0;
                    ResultKt.throwOnFailure(obj);
                    result = result4;
                    list2 = list8;
                    orionTipBoardParkPickerComposeDelegateAdapterModel2 = orionTipBoardParkPickerComposeDelegateAdapterModel4;
                    i2 = 0;
                    orionExperiences = orionExperiences10;
                    orionExperienceViewModel = orionExperienceViewModel7;
                    orionExperienceViewModel2 = orionExperienceViewModel6;
                    i3 = i6;
                    objInvoke = obj;
                    MAPlanDataContent mAPlanDataContent3 = mAPlanDataContent;
                    orionExperienceViewModel2.halfStackBundleData = (LightningLaneBundleData) objInvoke;
                    MAPAMPremierBundleDomainModelMapper mAPAMPremierBundleDomainModelMapper2 = orionExperienceViewModel.mapPremierBundleDomainModelMapper;
                    orionExperiences3 = orionExperienceViewModel.orionExperiences;
                    if (orionExperiences3 != null || (premierBannerDisplay = orionExperiences3.getPremierBannerDisplay()) == null) {
                        purchasedBanner = null;
                    } else {
                        purchasedBanner = premierBannerDisplay.getPurchasedBanner();
                    }
                    List<OrionParkUiModel> list9 = orionExperienceViewModel.parks;
                    boolean zIsDLR2 = orionExperienceViewModel.maParkAppConfiguration.isDLR();
                    orionExperiences4 = orionExperienceViewModel.orionExperiences;
                    if (orionExperiences4 != null) {
                        experiences = orionExperiences4.getExperiences();
                    } else {
                        experiences = null;
                    }
                    OrionExperienceTypeSelectorDelegateAdapter.Model model6 = model2;
                    String parkName3 = orionParkUiModel6.getParkName();
                    c00814.L$0 = SpillingKt.nullOutSpilledVariable(orionParkUiModel6);
                    c00814.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel2);
                    c00814.L$2 = list2;
                    c00814.L$3 = SpillingKt.nullOutSpilledVariable(model6);
                    c00814.L$4 = result;
                    c00814.L$5 = SpillingKt.nullOutSpilledVariable(mAPlanDataContent3);
                    c00814.L$6 = orionExperienceViewModel;
                    c00814.L$7 = orionExperiences;
                    c00814.L$8 = orionExperienceViewModel;
                    c00814.I$0 = i3;
                    c00814.label = 4;
                    objInvoke2 = mAPAMPremierBundleDomainModelMapper2.invoke(purchasedBanner, list9, zIsDLR2, experiences, mAPlanDataContent3, parkName3, c00814);
                    if (objInvoke2 != coroutine_suspended) {
                        result2 = result;
                        list4 = list2;
                        orionExperiences5 = orionExperiences;
                        orionExperienceViewModel3 = orionExperienceViewModel;
                    }
                    return coroutine_suspended;
                }
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                OrionExperienceViewModel orionExperienceViewModel8 = (OrionExperienceViewModel) c00814.L$8;
                orionExperiences5 = (OrionExperiences) c00814.L$7;
                orionExperienceViewModel3 = (OrionExperienceViewModel) c00814.L$6;
                result2 = (Result) c00814.L$4;
                list4 = (List) c00814.L$2;
                ResultKt.throwOnFailure(obj);
                orionExperienceViewModel = orionExperienceViewModel8;
                i2 = 0;
                objInvoke2 = obj;
            }
            orionExperienceViewModel.premierHalfStackBundleData = (LightningLaneBundleData) objInvoke2;
            orionExperiences6 = orionExperienceViewModel3.orionExperiences;
            if (orionExperiences6 != null) {
                bundleBannerDisplay2 = orionExperiences6.getBundleBannerDisplay();
            } else {
                bundleBannerDisplay2 = null;
            }
            if (bundleBannerDisplay2 != null) {
                orionExperiences7 = orionExperienceViewModel3.orionExperiences;
                if (orionExperiences7 != null || (premierBannerDisplay2 = orionExperiences7.getPremierBannerDisplay()) == null) {
                    purchasedBanner2 = null;
                } else {
                    purchasedBanner2 = premierBannerDisplay2.getPurchasedBanner();
                }
                mADiffUtilAdapterItemAddTipBoardPremierBundleBanner = orionExperienceViewModel3.addTipBoardPremierBundleBanner(purchasedBanner2);
                if (mADiffUtilAdapterItemAddTipBoardPremierBundleBanner != null) {
                    list4.add(mADiffUtilAdapterItemAddTipBoardPremierBundleBanner);
                }
                orionExperiences8 = orionExperienceViewModel3.orionExperiences;
                if (orionExperiences8 != null) {
                    bundleBannerDisplay3 = orionExperiences8.getBundleBannerDisplay();
                } else {
                    bundleBannerDisplay3 = null;
                }
                mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner = orionExperienceViewModel3.addTipBoardMultiPassBundleBanner(bundleBannerDisplay3);
                if (mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner != null) {
                    list4.add(mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner);
                }
            } else {
                orionExperiences9 = orionExperienceViewModel3.orionExperiences;
                if (orionExperiences9 != null || (premierBannerDisplay3 = orionExperiences9.getPremierBannerDisplay()) == null) {
                    purchasedBanner3 = null;
                } else {
                    purchasedBanner3 = premierBannerDisplay3.getPurchasedBanner();
                }
                if (purchasedBanner3 != null) {
                    orionExperiences7 = orionExperienceViewModel3.orionExperiences;
                    if (orionExperiences7 != null) {
                        purchasedBanner2 = null;
                    } else {
                        purchasedBanner2 = null;
                    }
                    mADiffUtilAdapterItemAddTipBoardPremierBundleBanner = orionExperienceViewModel3.addTipBoardPremierBundleBanner(purchasedBanner2);
                    if (mADiffUtilAdapterItemAddTipBoardPremierBundleBanner != null) {
                        list4.add(mADiffUtilAdapterItemAddTipBoardPremierBundleBanner);
                    }
                    orionExperiences8 = orionExperienceViewModel3.orionExperiences;
                    if (orionExperiences8 != null) {
                        bundleBannerDisplay3 = orionExperiences8.getBundleBannerDisplay();
                    } else {
                        bundleBannerDisplay3 = null;
                    }
                    mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner = orionExperienceViewModel3.addTipBoardMultiPassBundleBanner(bundleBannerDisplay3);
                    if (mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner != null) {
                        list4.add(mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner);
                    }
                }
            }
            if (orionExperienceViewModel3.getExperienceExist(orionExperiences5) || !orionExperiences5.getClosedExperiences().isEmpty()) {
                list4.add(orionExperienceViewModel3.getLightningLaneToggleModel());
            }
            result = result2;
            list2 = list4;
            CollectionsKt.addAll(list2, (Iterable) ((Result.Success) result).getData());
            orionFacilityInfo = c00814.$facilityInfoToSelect;
            if (orionFacilityInfo != null) {
                it = list2.iterator();
                i4 = i2;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    orionExperienceViewType = (MADiffUtilAdapterItem) it.next();
                    if (!(orionExperienceViewType instanceof OrionExperienceViewType)) {
                    }
                    i4++;
                }
                numBoxInt = Boxing.boxInt(i4);
                if (numBoxInt.intValue() != -1) {
                    num = numBoxInt;
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
            OrionExperienceViewModel.this.refreshValidator.resetTimeElapsedSinceRefresh();
            OrionExperienceViewModel.this.orionExperienceAnalyticsHelper.setPageLoadTime(TimeExtensionsKt.toLocalDateTime(OrionExperienceViewModel.this.time));
            return new UiState.AttractionsRetrieved(list2, num, c00814.$useCache);
            Result result5 = (Result) experiencesForPark;
            MAPlanDataRepository mAPlanDataRepository = OrionExperienceViewModel.this.privatePlanData;
            c00812.L$0 = orionParkUiModel;
            c00812.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel);
            c00812.L$2 = list;
            c00812.L$3 = experienceTypeSelectorAdapterModel;
            c00812.L$4 = result5;
            c00812.label = 2;
            planData = mAPlanDataRepository.getPlanData(c00812);
            if (planData != coroutine_suspended) {
                result = result5;
                list2 = list;
                orionTipBoardParkPickerComposeDelegateAdapterModel2 = orionTipBoardParkPickerComposeDelegateAdapterModel;
                orionParkUiModel2 = orionParkUiModel;
                model = experienceTypeSelectorAdapterModel;
                mAPlanDataContent = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) planData);
                list3 = list2;
                list3.add(model);
                if (result instanceof Result.Success) {
                    orionParkUiModel3 = orionParkUiModel2;
                    c00813 = c00812;
                    if (result instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = WhenMappings.$EnumSwitchMapping$0[OrionExperienceViewModel.this.currentExperienceTabTypeSelection.ordinal()];
                    if (i != 1) {
                        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper4 = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                        String str4 = OrionExperienceViewModel.this.callingClass;
                        orionTipBoardScreenContent = OrionExperienceViewModel.this.screenContent;
                        if (orionTipBoardScreenContent == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent = null;
                        }
                        String text3 = orionTipBoardScreenContent.getExperienceLoadError().getDescription().getText();
                        orionTipBoardScreenContent2 = OrionExperienceViewModel.this.screenContent;
                        if (orionTipBoardScreenContent2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent2 = null;
                        }
                        orionExperienceAnalyticsHelper4.trackStateAvailabilityServiceError(str4, text3, orionTipBoardScreenContent2.getExperienceLoadError().getTitle().getText(), "Experiences", OrionExperienceAnalyticsConstants.VALUE_STATE_AVAILABILITY_EXPERIENCES_ERROR, orionParkUiModel3.getParkName());
                    } else {
                        if (i == 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper5 = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                        String str5 = OrionExperienceViewModel.this.callingClass;
                        orionTipBoardScreenContent5 = OrionExperienceViewModel.this.screenContent;
                        if (orionTipBoardScreenContent5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent5 = null;
                        }
                        String text4 = orionTipBoardScreenContent5.getExperienceLoadError().getDescription().getText();
                        orionTipBoardScreenContent6 = OrionExperienceViewModel.this.screenContent;
                        if (orionTipBoardScreenContent6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent6 = null;
                        }
                        orionExperienceAnalyticsHelper5.trackStateAvailabilityServiceError(str5, text4, orionTipBoardScreenContent6.getExperienceLoadError().getTitle().getText(), "Dining", OrionExperienceAnalyticsConstants.VALUE_STATE_AVAILABILITY_DINING_ERROR, orionParkUiModel3.getParkName());
                    }
                    OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper6 = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                    orionTipBoardScreenContent3 = OrionExperienceViewModel.this.screenContent;
                    if (orionTipBoardScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionTipBoardScreenContent4 = null;
                    } else {
                        orionTipBoardScreenContent4 = orionTipBoardScreenContent3;
                    }
                    orionExperienceAnalyticsHelper6.trackActionBannerUnavailable(orionTipBoardScreenContent4.getNoPreferredExperiences().getText());
                    return new UiState.AvailabilityServiceFailure(CollectionsKt.plus(list3, OrionExperienceViewModel.this.getSomethingWentWrongModels(((Result.Failure) result).getException())));
                }
                orionExperiences = OrionExperienceViewModel.this.orionExperiences;
                if (orionExperiences != null) {
                    orionExperienceViewModel = OrionExperienceViewModel.this;
                    if (orionExperienceViewModel.currentExperienceTabTypeSelection == OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES) {
                        MAPAMPurchasedBundleDomainMapper mAPAMPurchasedBundleDomainMapper2 = orionExperienceViewModel.mapPurchasedBundleDomainModelMapper;
                        orionExperiences2 = orionExperienceViewModel.orionExperiences;
                        if (orionExperiences2 != null) {
                            bundleBannerDisplay = orionExperiences2.getBundleBannerDisplay();
                        } else {
                            bundleBannerDisplay = null;
                        }
                        orionTipBoardScreenContent7 = orionExperienceViewModel.screenContent;
                        if (orionTipBoardScreenContent7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionTipBoardScreenContent7 = null;
                        }
                        List<OrionParkUiModel> list10 = orionExperienceViewModel.parks;
                        String parkName4 = orionParkUiModel2.getParkName();
                        orionParkUiModel4 = orionExperienceViewModel.currentPark;
                        if (orionParkUiModel4 != null) {
                            onboardedGuests = orionParkUiModel4.getOnboardedGuests();
                        } else {
                            onboardedGuests = null;
                        }
                        c00812.L$0 = orionParkUiModel2;
                        orionParkUiModel5 = orionParkUiModel2;
                        c00812.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel2);
                        c00812.L$2 = list2;
                        c00812.L$3 = SpillingKt.nullOutSpilledVariable(model);
                        c00812.L$4 = result;
                        c00812.L$5 = mAPlanDataContent;
                        c00812.L$6 = orionExperienceViewModel;
                        c00812.L$7 = orionExperiences;
                        c00812.L$8 = orionExperienceViewModel;
                        c00812.I$0 = 0;
                        c00812.label = 3;
                        c00814 = c00812;
                        i2 = 0;
                        objInvoke = mAPAMPurchasedBundleDomainMapper2.invoke(bundleBannerDisplay, orionTipBoardScreenContent7, list10, mAPlanDataContent, parkName4, onboardedGuests, c00814);
                        if (objInvoke != coroutine_suspended) {
                            orionExperienceViewModel2 = orionExperienceViewModel;
                            model2 = model;
                            orionParkUiModel6 = orionParkUiModel5;
                            i3 = 0;
                            MAPlanDataContent mAPlanDataContent4 = mAPlanDataContent;
                            orionExperienceViewModel2.halfStackBundleData = (LightningLaneBundleData) objInvoke;
                            MAPAMPremierBundleDomainModelMapper mAPAMPremierBundleDomainModelMapper3 = orionExperienceViewModel.mapPremierBundleDomainModelMapper;
                            orionExperiences3 = orionExperienceViewModel.orionExperiences;
                            if (orionExperiences3 != null) {
                                purchasedBanner = null;
                            } else {
                                purchasedBanner = null;
                            }
                            List<OrionParkUiModel> list11 = orionExperienceViewModel.parks;
                            boolean zIsDLR3 = orionExperienceViewModel.maParkAppConfiguration.isDLR();
                            orionExperiences4 = orionExperienceViewModel.orionExperiences;
                            if (orionExperiences4 != null) {
                                experiences = orionExperiences4.getExperiences();
                            } else {
                                experiences = null;
                            }
                            OrionExperienceTypeSelectorDelegateAdapter.Model model7 = model2;
                            String parkName5 = orionParkUiModel6.getParkName();
                            c00814.L$0 = SpillingKt.nullOutSpilledVariable(orionParkUiModel6);
                            c00814.L$1 = SpillingKt.nullOutSpilledVariable(orionTipBoardParkPickerComposeDelegateAdapterModel2);
                            c00814.L$2 = list2;
                            c00814.L$3 = SpillingKt.nullOutSpilledVariable(model7);
                            c00814.L$4 = result;
                            c00814.L$5 = SpillingKt.nullOutSpilledVariable(mAPlanDataContent4);
                            c00814.L$6 = orionExperienceViewModel;
                            c00814.L$7 = orionExperiences;
                            c00814.L$8 = orionExperienceViewModel;
                            c00814.I$0 = i3;
                            c00814.label = 4;
                            objInvoke2 = mAPAMPremierBundleDomainModelMapper3.invoke(purchasedBanner, list11, zIsDLR3, experiences, mAPlanDataContent4, parkName5, c00814);
                            if (objInvoke2 != coroutine_suspended) {
                                result2 = result;
                                list4 = list2;
                                orionExperiences5 = orionExperiences;
                                orionExperienceViewModel3 = orionExperienceViewModel;
                                orionExperienceViewModel.premierHalfStackBundleData = (LightningLaneBundleData) objInvoke2;
                                orionExperiences6 = orionExperienceViewModel3.orionExperiences;
                                if (orionExperiences6 != null) {
                                    bundleBannerDisplay2 = orionExperiences6.getBundleBannerDisplay();
                                } else {
                                    bundleBannerDisplay2 = null;
                                }
                                if (bundleBannerDisplay2 != null) {
                                    orionExperiences7 = orionExperienceViewModel3.orionExperiences;
                                    if (orionExperiences7 != null) {
                                        purchasedBanner2 = null;
                                    } else {
                                        purchasedBanner2 = null;
                                    }
                                    mADiffUtilAdapterItemAddTipBoardPremierBundleBanner = orionExperienceViewModel3.addTipBoardPremierBundleBanner(purchasedBanner2);
                                    if (mADiffUtilAdapterItemAddTipBoardPremierBundleBanner != null) {
                                        list4.add(mADiffUtilAdapterItemAddTipBoardPremierBundleBanner);
                                    }
                                    orionExperiences8 = orionExperienceViewModel3.orionExperiences;
                                    if (orionExperiences8 != null) {
                                        bundleBannerDisplay3 = orionExperiences8.getBundleBannerDisplay();
                                    } else {
                                        bundleBannerDisplay3 = null;
                                    }
                                    mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner = orionExperienceViewModel3.addTipBoardMultiPassBundleBanner(bundleBannerDisplay3);
                                    if (mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner != null) {
                                        list4.add(mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner);
                                    }
                                } else {
                                    orionExperiences9 = orionExperienceViewModel3.orionExperiences;
                                    if (orionExperiences9 != null) {
                                        purchasedBanner3 = null;
                                    } else {
                                        purchasedBanner3 = null;
                                    }
                                    if (purchasedBanner3 != null) {
                                        orionExperiences7 = orionExperienceViewModel3.orionExperiences;
                                        if (orionExperiences7 != null) {
                                            purchasedBanner2 = null;
                                        } else {
                                            purchasedBanner2 = null;
                                        }
                                        mADiffUtilAdapterItemAddTipBoardPremierBundleBanner = orionExperienceViewModel3.addTipBoardPremierBundleBanner(purchasedBanner2);
                                        if (mADiffUtilAdapterItemAddTipBoardPremierBundleBanner != null) {
                                            list4.add(mADiffUtilAdapterItemAddTipBoardPremierBundleBanner);
                                        }
                                        orionExperiences8 = orionExperienceViewModel3.orionExperiences;
                                        if (orionExperiences8 != null) {
                                            bundleBannerDisplay3 = orionExperiences8.getBundleBannerDisplay();
                                        } else {
                                            bundleBannerDisplay3 = null;
                                        }
                                        mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner = orionExperienceViewModel3.addTipBoardMultiPassBundleBanner(bundleBannerDisplay3);
                                        if (mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner != null) {
                                            list4.add(mADiffUtilAdapterItemAddTipBoardMultiPassBundleBanner);
                                        }
                                    }
                                }
                                if (orionExperienceViewModel3.getExperienceExist(orionExperiences5)) {
                                    list4.add(orionExperienceViewModel3.getLightningLaneToggleModel());
                                } else {
                                    list4.add(orionExperienceViewModel3.getLightningLaneToggleModel());
                                }
                                result = result2;
                                list2 = list4;
                            }
                        }
                    }
                    CollectionsKt.addAll(list2, (Iterable) ((Result.Success) result).getData());
                    orionFacilityInfo = c00814.$facilityInfoToSelect;
                    if (orionFacilityInfo != null) {
                        it = list2.iterator();
                        i4 = i2;
                        while (true) {
                            if (!it.hasNext()) {
                                i4 = -1;
                                break;
                            }
                            orionExperienceViewType = (MADiffUtilAdapterItem) it.next();
                            if (!(orionExperienceViewType instanceof OrionExperienceViewType)) {
                            }
                            i4++;
                        }
                        numBoxInt = Boxing.boxInt(i4);
                        if (numBoxInt.intValue() != -1) {
                            num = numBoxInt;
                        } else {
                            num = null;
                        }
                    } else {
                        num = null;
                    }
                    OrionExperienceViewModel.this.refreshValidator.resetTimeElapsedSinceRefresh();
                    OrionExperienceViewModel.this.orionExperienceAnalyticsHelper.setPageLoadTime(TimeExtensionsKt.toLocalDateTime(OrionExperienceViewModel.this.time));
                    return new UiState.AttractionsRetrieved(list2, num, c00814.$useCache);
                }
                c00814 = c00812;
                i2 = 0;
                CollectionsKt.addAll(list2, (Iterable) ((Result.Success) result).getData());
                orionFacilityInfo = c00814.$facilityInfoToSelect;
                if (orionFacilityInfo != null) {
                    it = list2.iterator();
                    i4 = i2;
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        orionExperienceViewType = (MADiffUtilAdapterItem) it.next();
                        if (!(orionExperienceViewType instanceof OrionExperienceViewType)) {
                        }
                        i4++;
                    }
                    numBoxInt = Boxing.boxInt(i4);
                    if (numBoxInt.intValue() != -1) {
                        num = numBoxInt;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                OrionExperienceViewModel.this.refreshValidator.resetTimeElapsedSinceRefresh();
                OrionExperienceViewModel.this.orionExperienceAnalyticsHelper.setPageLoadTime(TimeExtensionsKt.toLocalDateTime(OrionExperienceViewModel.this.time));
                return new UiState.AttractionsRetrieved(list2, num, c00814.$useCache);
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getLightningLaneToggleModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00821 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        C00821(Object obj) {
            super(1, obj, OrionExperienceViewModel.class, "lightningLaneToggled", "lightningLaneToggled(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((OrionExperienceViewModel) ((CallableReference) this).receiver).lightningLaneToggled(z);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$initFlow$1", f = "OrionExperienceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00831 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$initFlow$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ShouldEnableLLTogglePreset.values().length];
                try {
                    iArr[ShouldEnableLLTogglePreset.Enabled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ShouldEnableLLTogglePreset.Disabled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ShouldEnableLLTogglePreset.NotSet.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C00831(Continuation<? super C00831> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00831(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (OrionExperienceViewModel.this.initialized) {
                OrionExperiences orionExperiences = OrionExperienceViewModel.this.orionExperiences;
                if (orionExperiences != null) {
                    OrionExperienceViewModel.this.trackStateTipBoardExperiencesScreenLoad(orionExperiences);
                }
                return Unit.INSTANCE;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[OrionExperienceViewModel.this.orionHubActions.shouldEnableLLToggle().ordinal()];
            if (i == 1) {
                OrionExperienceViewModel.this.setLightningLaneEnabled(true);
            } else if (i == 2) {
                OrionExperienceViewModel.this.setLightningLaneEnabled(false);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Boolean bool = (Boolean) com.disney.wdpro.ma.support.core.result.ResultKt.getData(OrionExperienceViewModel.this.orionLightningTogglePreferenceHelper.getPreference());
                if (bool != null) {
                    OrionExperienceViewModel.this.setLightningLaneEnabled(bool.booleanValue());
                }
            }
            Result.Success screenContent = ((OrionScreenContentRepository) OrionExperienceViewModel.this.tipBoardContentRepository.get()).getScreenContent();
            if (screenContent instanceof Result.Success) {
                OrionExperienceViewModel.this.screenContent = (OrionTipBoardScreenContent) screenContent.getData();
                r0 r0Var = OrionExperienceViewModel.this._state;
                OrionTipBoardScreenContent orionTipBoardScreenContent = OrionExperienceViewModel.this.screenContent;
                if (orionTipBoardScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent = null;
                }
                r0Var.setValue(new UiState.ScreenContentRetrieved(orionTipBoardScreenContent));
            } else {
                if (!(screenContent instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionExperienceViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) screenContent).getException(), null, 4, null));
            }
            OrionExperienceViewModel.this.initialized = true;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$loadAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$loadAvailability$1", f = "OrionExperienceViewModel.kt", i = {}, l = {554}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionExperienceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$loadAvailability$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1061:1\n230#2,2:1062\n*S KotlinDebug\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$loadAvailability$1\n*L\n553#1:1062,2\n*E\n"})
    static final class C00841 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFacilityInfo $facilityInfoToSelect;
        final /* synthetic */ String $parkId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00841(String str, OrionFacilityInfo orionFacilityInfo, Continuation<? super C00841> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$facilityInfoToSelect = orionFacilityInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00841(this.$parkId, this.$facilityInfoToSelect, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionExperienceViewModel.this.setLoading();
                OrionExperienceViewModel orionExperienceViewModel = OrionExperienceViewModel.this;
                List<OrionParkUiModel> list = orionExperienceViewModel.parks;
                String str = this.$parkId;
                for (OrionParkUiModel orionParkUiModel : list) {
                    if (Intrinsics.areEqual(orionParkUiModel.getParkId(), str)) {
                        orionExperienceViewModel.currentPark = orionParkUiModel;
                        r0 r0Var2 = OrionExperienceViewModel.this._state;
                        OrionExperienceViewModel orionExperienceViewModel2 = OrionExperienceViewModel.this;
                        String str2 = this.$parkId;
                        OrionFacilityInfo orionFacilityInfo = this.$facilityInfoToSelect;
                        OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType = orionExperienceViewModel2.currentExperienceTabTypeSelection;
                        this.L$0 = r0Var2;
                        this.label = 1;
                        Object experiencesForParkWithFacility$default = OrionExperienceViewModel.getExperiencesForParkWithFacility$default(orionExperienceViewModel2, str2, orionFacilityInfo, experienceTypeSelectorTabType, false, this, 8, null);
                        if (experiencesForParkWithFacility$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = experiencesForParkWithFacility$default;
                        r0Var = r0Var2;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (r0) this.L$0;
            ResultKt.throwOnFailure(obj);
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$loadParks$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$loadParks$1", f = "OrionExperienceViewModel.kt", i = {1, 2, 2, 2}, l = {472, 478, 480}, m = "invokeSuspend", n = {"parksResult", "parksResult", "preselectedPark", "facilityParam"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionExperienceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$loadParks$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1061:1\n92#2,3:1062\n295#3,2:1065\n295#3,2:1067\n*S KotlinDebug\n*F\n+ 1 OrionExperienceViewModel.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceViewModel$loadParks$1\n*L\n473#1:1062,3\n484#1:1065,2\n486#1:1067,2\n*E\n"})
    static final class C00851 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionParkUiModel $preferredPark;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00851(OrionParkUiModel orionParkUiModel, Continuation<? super C00851> continuation) {
            super(2, continuation);
            this.$preferredPark = orionParkUiModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00851(this.$preferredPark, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:32:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:43:0x010a  */
        /* JADX WARN: Code duplicated, block: B:54:0x0137  */
        /* JADX WARN: Code duplicated, block: B:59:0x014a  */
        /* JADX WARN: Code duplicated, block: B:78:0x011c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0144 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:1: B:52:0x0131->B:83:?, LOOP_END, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object parks;
            Result failure;
            Result result;
            Object objConsume;
            String str;
            OrionFacilityInfo orionFacilityInfoConsume;
            Object objFetchParkIdFromFacility;
            OrionFacilityInfo orionFacilityInfo;
            String str2;
            Iterator it;
            Object next;
            OrionParkUiModel orionParkUiModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionTipBoardScreenContent orionTipBoardScreenContent = null;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionExperienceViewModel.this.setLoading();
                OrionTipBoardParksAvailabilityRepository orionTipBoardParksAvailabilityRepository = (OrionTipBoardParksAvailabilityRepository) OrionExperienceViewModel.this.parksAvailabilityRepository.get();
                this.label = 1;
                parks = orionTipBoardParksAvailabilityRepository.getParks(this);
                if (parks != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                parks = obj;
            } else {
                if (i == 2) {
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objConsume = obj;
                    str = (String) objConsume;
                    orionFacilityInfoConsume = OrionExperienceViewModel.this.facilityConsumable.consume();
                    OrionExperienceViewModel orionExperienceViewModel = OrionExperienceViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = str;
                    this.L$2 = orionFacilityInfoConsume;
                    this.label = 3;
                    objFetchParkIdFromFacility = orionExperienceViewModel.fetchParkIdFromFacility(orionFacilityInfoConsume, this);
                    if (objFetchParkIdFromFacility != coroutine_suspended) {
                        orionFacilityInfo = orionFacilityInfoConsume;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                orionFacilityInfo = (OrionFacilityInfo) this.L$2;
                String str3 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                str = str3;
                objFetchParkIdFromFacility = obj;
            }
            str2 = (String) objFetchParkIdFromFacility;
            if (str == null) {
                str = str2;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                orionFacilityInfo = null;
            }
            it = OrionExperienceViewModel.this.parks.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OrionParkUiModel) next).getParkId(), str));
            orionParkUiModel = (OrionParkUiModel) next;
            if (orionParkUiModel == null && (orionParkUiModel = this.$preferredPark) == null) {
                for (Object obj3 : OrionExperienceViewModel.this.parks) {
                    if (((OrionParkUiModel) obj3).isSelected()) {
                        obj2 = obj3;
                        break;
                    }
                }
                orionParkUiModel = (OrionParkUiModel) obj2;
                if (orionParkUiModel == null) {
                    orionParkUiModel = (OrionParkUiModel) CollectionsKt.first(OrionExperienceViewModel.this.parks);
                }
            }
            OrionExperienceViewModel orionExperienceViewModel2 = OrionExperienceViewModel.this;
            orionExperienceViewModel2.currentPark = orionParkUiModel;
            orionExperienceViewModel2._state.setValue(new UiState.ParksRetrieved(orionParkUiModel.getParkId(), orionExperienceViewModel2.parks));
            orionExperienceViewModel2.loadAvailability(orionParkUiModel.getParkId(), orionFacilityInfo);
            OrionExperienceViewModel.this.orionOnboardingParkList.setOrionParks(OrionExperienceViewModel.this.parks);
            return Unit.INSTANCE;
            Result.Success success = (Result) parks;
            OrionExperienceViewModel orionExperienceViewModel3 = OrionExperienceViewModel.this;
            if (success instanceof Result.Success) {
                failure = new Result.Success(((OrionParkToUiModelMapper) orionExperienceViewModel3.orionParkToUiModelMapper.get()).invoke((List) success.getData()));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                failure = new Result.Failure(((Result.Failure) success).getException());
            }
            result = failure;
            if (result instanceof Result.Success) {
                OrionExperienceViewModel.this.parks = (List) ((Result.Success) result).getData();
                if (!OrionExperienceViewModel.this.parks.isEmpty()) {
                    OrionParkPreselectionChannel orionParkPreselectionChannel = OrionExperienceViewModel.this.parkPreselectionChannel;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.label = 2;
                    objConsume = orionParkPreselectionChannel.consume(this);
                    if (objConsume != coroutine_suspended) {
                        str = (String) objConsume;
                        orionFacilityInfoConsume = OrionExperienceViewModel.this.facilityConsumable.consume();
                        OrionExperienceViewModel orionExperienceViewModel4 = OrionExperienceViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$1 = str;
                        this.L$2 = orionFacilityInfoConsume;
                        this.label = 3;
                        objFetchParkIdFromFacility = orionExperienceViewModel4.fetchParkIdFromFacility(orionFacilityInfoConsume, this);
                        if (objFetchParkIdFromFacility != coroutine_suspended) {
                            orionFacilityInfo = orionFacilityInfoConsume;
                            str2 = (String) objFetchParkIdFromFacility;
                            if (str == null) {
                                str = str2;
                            }
                            if (!Intrinsics.areEqual(str, str2)) {
                                orionFacilityInfo = null;
                            }
                            it = OrionExperienceViewModel.this.parks.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((OrionParkUiModel) next).getParkId(), str));
                            orionParkUiModel = (OrionParkUiModel) next;
                            if (orionParkUiModel == null) {
                                while (r2.hasNext()) {
                                    if (((OrionParkUiModel) obj3).isSelected()) {
                                        obj2 = obj3;
                                        break;
                                    }
                                }
                                orionParkUiModel = (OrionParkUiModel) obj2;
                                if (orionParkUiModel == null) {
                                    orionParkUiModel = (OrionParkUiModel) CollectionsKt.first(OrionExperienceViewModel.this.parks);
                                }
                            }
                            OrionExperienceViewModel orionExperienceViewModel5 = OrionExperienceViewModel.this;
                            orionExperienceViewModel5.currentPark = orionParkUiModel;
                            orionExperienceViewModel5._state.setValue(new UiState.ParksRetrieved(orionParkUiModel.getParkId(), orionExperienceViewModel5.parks));
                            orionExperienceViewModel5.loadAvailability(orionParkUiModel.getParkId(), orionFacilityInfo);
                            OrionExperienceViewModel.this.orionOnboardingParkList.setOrionParks(OrionExperienceViewModel.this.parks);
                        }
                    }
                    return coroutine_suspended;
                }
                OrionExperienceViewModel.this._state.setValue(new UiState.AvailabilityServiceFailure(OrionExperienceViewModel.this.getSomethingWentWrongModels(MAStackTraceAtCurrentLocation.Companion.getThrowable())));
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = OrionExperienceViewModel.this.orionExperienceAnalyticsHelper;
                String str4 = OrionExperienceViewModel.this.callingClass;
                OrionTipBoardScreenContent orionTipBoardScreenContent2 = OrionExperienceViewModel.this.screenContent;
                if (orionTipBoardScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent2 = null;
                }
                String text = orionTipBoardScreenContent2.getExperienceLoadError().getDescription().getText();
                OrionTipBoardScreenContent orionTipBoardScreenContent3 = OrionExperienceViewModel.this.screenContent;
                if (orionTipBoardScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionTipBoardScreenContent = orionTipBoardScreenContent3;
                }
                OrionExperienceAnalyticsHelper.trackStateAvailabilityServiceError$default(orionExperienceAnalyticsHelper, str4, text, orionTipBoardScreenContent.getExperienceLoadError().getTitle().getText(), OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN, OrionExperienceAnalyticsConstants.VALUE_STATE_AVAILABILITY_EXPERIENCES_ERROR, null, 32, null);
                OrionExperienceViewModel.this._state.setValue(new UiState.AvailabilityServiceFailure(OrionExperienceViewModel.this.getSomethingWentWrongModels(((Result.Failure) result).getException())));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$onAccessibleRefreshAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$onAccessibleRefreshAvailability$1", f = "OrionExperienceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00861 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00861(Continuation<? super C00861> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00861(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionExperienceViewModel.this._state.setValue(UiState.OnAccessibleRefresh.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$onResume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$onResume$1", f = "OrionExperienceViewModel.kt", i = {0, 0, 0}, l = {462}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-run-OrionExperienceViewModel$onResume$1$2"}, s = {"L$0", "L$2", "I$0"}, v = 1)
    static final class C00871 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C00871(Continuation<? super C00871> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00871 c00871 = OrionExperienceViewModel.this.new C00871(continuation);
            c00871.L$0 = obj;
            return c00871;
        }

        public final Object invokeSuspend(Object obj) {
            OrionExperienceViewModel orionExperienceViewModel;
            OrionBookedExperienceModalActivityCTAAction orionBookedExperienceModalActivityCTAAction;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAConsumeOnceEvent mAConsumeOnceEvent = OrionExperienceViewModel.this.navigationEventForOnResume;
                if (mAConsumeOnceEvent == null || (orionBookedExperienceModalActivityCTAAction = (OrionBookedExperienceModalActivityCTAAction) mAConsumeOnceEvent.getPayloadIfNotHandled()) == null) {
                    OrionExperienceViewModel orionExperienceViewModel2 = OrionExperienceViewModel.this;
                    OrionTipBoardRefreshValidator orionTipBoardRefreshValidator = orionExperienceViewModel2.refreshValidator;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = orionExperienceViewModel2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    Object objShouldRefresh = orionTipBoardRefreshValidator.shouldRefresh(this);
                    if (objShouldRefresh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objShouldRefresh;
                    orionExperienceViewModel = orionExperienceViewModel2;
                } else {
                    OrionExperienceViewModel.this.orionBookedExperienceModalActivityResultCallback.invoke(orionBookedExperienceModalActivityCTAAction);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            orionExperienceViewModel = (OrionExperienceViewModel) this.L$1;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                orionExperienceViewModel.reloadAllDataForCurrentPark();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$refreshAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$refreshAvailability$1", f = "OrionExperienceViewModel.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00881 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $useCache;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00881(boolean z, Continuation<? super C00881> continuation) {
            super(2, continuation);
            this.$useCache = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00881(this.$useCache, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C00881 c00881;
            r0 r0Var;
            IllegalArgumentException illegalArgumentException;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    r0 r0Var2 = OrionExperienceViewModel.this._state;
                    OrionExperienceViewModel orionExperienceViewModel = OrionExperienceViewModel.this;
                    String parkId = orionExperienceViewModel.getCurrentPark().getParkId();
                    OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType = OrionExperienceViewModel.this.currentExperienceTabTypeSelection;
                    boolean z = this.$useCache;
                    this.L$0 = r0Var2;
                    this.label = 1;
                    c00881 = this;
                    try {
                        Object experiencesForParkWithFacility$default = OrionExperienceViewModel.getExperiencesForParkWithFacility$default(orionExperienceViewModel, parkId, null, experienceTypeSelectorTabType, z, c00881, 2, null);
                        if (experiencesForParkWithFacility$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0Var = r0Var2;
                        obj = experiencesForParkWithFacility$default;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        illegalArgumentException = e;
                        OrionExperienceViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), illegalArgumentException, null, 4, null));
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    c00881 = this;
                    illegalArgumentException = e;
                    OrionExperienceViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), illegalArgumentException, null, 4, null));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    c00881 = this;
                } catch (IllegalArgumentException e3) {
                    illegalArgumentException = e3;
                    c00881 = this;
                    OrionExperienceViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), illegalArgumentException, null, 4, null));
                }
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$reloadAllDataForCurrentPark$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$reloadAllDataForCurrentPark$1", f = "OrionExperienceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00891 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00891(Continuation<? super C00891> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionExperienceViewModel.this.new C00891(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                OrionExperienceViewModel orionExperienceViewModel = OrionExperienceViewModel.this;
                orionExperienceViewModel.loadParks(orionExperienceViewModel.getCurrentPark());
            } catch (IllegalArgumentException e) {
                OrionExperienceViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), e, null, 4, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionExperienceViewModel(@NotNull sk0.a<OrionScreenContentRepository<OrionTipBoardScreenContent>> aVar, @NotNull sk0.a<OrionTipBoardParksAvailabilityRepository> aVar2, @NotNull sk0.a<OrionTipBoardExperiencesAvailabilityRepository> aVar3, @NotNull sk0.a<OrionExperiencesToDiffUtilAdapterItemsMapper> aVar4, @NotNull sk0.a<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> aVar5, @NotNull sk0.a<OrionParkToUiModelMapper> aVar6, @NotNull sk0.a<OrionParkUiModelToParkPickerAdapterModelMapper> aVar7, @NotNull sk0.a<OrionExperienceTypeSelectorAdapterModelMapper> aVar8, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull OrionOnboardingParkList orionOnboardingParkList, @NotNull com.disney.wdpro.commons.x xVar, @NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper, @MACallingClass @NotNull String str, @NotNull OrionTipBoardRefreshValidator orionTipBoardRefreshValidator, @NotNull OrionRealTimeWaitTimesUseCase orionRealTimeWaitTimesUseCase, @NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper, @NotNull OrionHubActions orionHubActions, @NotNull OrionBookedExperienceModalActivityResultCallback orionBookedExperienceModalActivityResultCallback, @NotNull OrionParkPreselectionChannel orionParkPreselectionChannel, @NotNull SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, @NotNull OrionAnnotatedStringHelper orionAnnotatedStringHelper, @NotNull OrionLightningTogglePreferenceHelper orionLightningTogglePreferenceHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull MAPAMPurchasedBundleDomainMapper mAPAMPurchasedBundleDomainMapper, @NotNull MAPAMPremierBundleDomainModelMapper mAPAMPremierBundleDomainModelMapper, @NotNull MAPlanDataRepository mAPlanDataRepository) {
        Intrinsics.checkNotNullParameter(aVar, "tipBoardContentRepository");
        Intrinsics.checkNotNullParameter(aVar2, "parksAvailabilityRepository");
        Intrinsics.checkNotNullParameter(aVar3, "experiencesAvailabilityRepository");
        Intrinsics.checkNotNullParameter(aVar4, "experiencesToDiffUtilAdapterItemsMapper");
        Intrinsics.checkNotNullParameter(aVar5, "diningExperiencesMapper");
        Intrinsics.checkNotNullParameter(aVar6, "orionParkToUiModelMapper");
        Intrinsics.checkNotNullParameter(aVar7, "parkUiModelToAdapterModelMapper");
        Intrinsics.checkNotNullParameter(aVar8, "experienceTypeModelMapper");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "genieOnboarding");
        Intrinsics.checkNotNullParameter(orionOnboardingParkList, "orionOnboardingParkList");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "facilityConsumable");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "orionExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(orionDiningExperienceAnalyticsHelper, "orionDiningExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(orionTipBoardRefreshValidator, "refreshValidator");
        Intrinsics.checkNotNullParameter(orionRealTimeWaitTimesUseCase, "waitTimeUseCase");
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "internalDeepLinks");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(orionEligibilityGuestsCacheHelper, "orionEligibilityGuestsCacheHelper");
        Intrinsics.checkNotNullParameter(orionHubActions, "orionHubActions");
        Intrinsics.checkNotNullParameter(orionBookedExperienceModalActivityResultCallback, "orionBookedExperienceModalActivityResultCallback");
        Intrinsics.checkNotNullParameter(orionParkPreselectionChannel, "parkPreselectionChannel");
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "somethingWentWrongDebugHelper");
        Intrinsics.checkNotNullParameter(orionAnnotatedStringHelper, "annotatedStringHelper");
        Intrinsics.checkNotNullParameter(orionLightningTogglePreferenceHelper, "orionLightningTogglePreferenceHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(mAPAMPurchasedBundleDomainMapper, "mapPurchasedBundleDomainModelMapper");
        Intrinsics.checkNotNullParameter(mAPAMPremierBundleDomainModelMapper, "mapPremierBundleDomainModelMapper");
        Intrinsics.checkNotNullParameter(mAPlanDataRepository, "privatePlanData");
        this.tipBoardContentRepository = aVar;
        this.parksAvailabilityRepository = aVar2;
        this.experiencesAvailabilityRepository = aVar3;
        this.experiencesToDiffUtilAdapterItemsMapper = aVar4;
        this.diningExperiencesMapper = aVar5;
        this.orionParkToUiModelMapper = aVar6;
        this.parkUiModelToAdapterModelMapper = aVar7;
        this.experienceTypeModelMapper = aVar8;
        this.genieOnboarding = orionGenieOnboarding;
        this.orionOnboardingParkList = orionOnboardingParkList;
        this.time = xVar;
        this.facilityConsumable = orionFacilityConsumableDataSource;
        this.facilityRepository = mAFacilityRepository;
        this.orionExperienceAnalyticsHelper = orionExperienceAnalyticsHelper;
        this.orionDiningExperienceAnalyticsHelper = orionDiningExperienceAnalyticsHelper;
        this.callingClass = str;
        this.refreshValidator = orionTipBoardRefreshValidator;
        this.waitTimeUseCase = orionRealTimeWaitTimesUseCase;
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
        this.internalDeepLinks = orionInternalDeepLinks;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.crashHelper = oVar;
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.orionEligibilityGuestsCacheHelper = orionEligibilityGuestsCacheHelper;
        this.orionHubActions = orionHubActions;
        this.orionBookedExperienceModalActivityResultCallback = orionBookedExperienceModalActivityResultCallback;
        this.parkPreselectionChannel = orionParkPreselectionChannel;
        this.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
        this.annotatedStringHelper = orionAnnotatedStringHelper;
        this.orionLightningTogglePreferenceHelper = orionLightningTogglePreferenceHelper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.mapPurchasedBundleDomainModelMapper = mAPAMPurchasedBundleDomainMapper;
        this.mapPremierBundleDomainModelMapper = mAPAMPremierBundleDomainModelMapper;
        this.privatePlanData = mAPlanDataRepository;
        this._state = new r0<>();
        this.waitTimeReceiver = com.disney.wdpro.commons.livedata.k.b(orionRealTimeWaitTimesUseCase.receiveWaitTimes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.r
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionExperienceViewModel.waitTimeReceiver$lambda$0(this.a, (Map) obj));
            }
        });
        this.currentExperienceTabTypeSelection = OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES;
        this.parks = CollectionsKt.emptyList();
        this.bannerDisplayPrice = "";
        OrionTipBoardSmartBannerView.ContainerState containerState = OrionTipBoardSmartBannerView.ContainerState.Closed;
        this.bannerContainerState = containerState;
        this.defaultContainerState = containerState;
        this.flexEligibilityWindowsTimeStatus = new ArrayList<>();
        this.isLightningLaneEnabled = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
        this.preferredSectionAnalytics = "";
        this.moreSectionAnalytics = "";
        this.closedSectionAnalytics = "";
        this.parkPickerTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.s
            public final Object invoke() {
                return OrionExperienceViewModel.parkPickerTask$lambda$0(this.a);
            }
        };
        this.accessibleRefreshTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.t
            public final Object invoke() {
                return OrionExperienceViewModel.accessibleRefreshTask$lambda$0(this.a);
            }
        };
        this.geniePlusUnavailableBannerTask = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.u
            public final Object invoke(Object obj) {
                return OrionExperienceViewModel.geniePlusUnavailableBannerTask$lambda$0((OrionPurchaseBannerUnavailableDelegateAdapter.Model) obj);
            }
        };
        this.simplifiedPlanningTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.v
            public final Object invoke() {
                return OrionExperienceViewModel.simplifiedPlanningTask$lambda$0(this.a);
            }
        };
        this.showHalfStackPamTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.w
            public final Object invoke() {
                return OrionExperienceViewModel.showHalfStackPamTask$lambda$0(this.a);
            }
        };
        this.showPremiumHalfStackPamTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.x
            public final Object invoke() {
                return OrionExperienceViewModel.showPremiumHalfStackPamTask$lambda$0(this.a);
            }
        };
        this.geniePlusBannerTask = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.y
            public final Object invoke() {
                return OrionExperienceViewModel.geniePlusBannerTask$lambda$0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit accessibleRefreshTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        orionExperienceViewModel.onAccessibleRefreshAvailability();
        return Unit.INSTANCE;
    }

    private final MADiffUtilAdapterItem addTipBoardBanner(GeniePlusEligibility eligibility, GeniePlusBannerDisplayDomainV2 bannerDisplay, List<OrionParkUiModel> allParks) {
        List flexEligibilityWindows;
        GenieFlexEligibilityTime.TimeStatus timeStatus;
        this.eligibility = eligibility;
        this.bannerDisplay = bannerDisplay;
        this.flexEligibilityWindowsTimeStatus.clear();
        this.bannerDisplayPrice = this.orionExperienceAnalyticsHelper.getStaticBannerPrice(bannerDisplay);
        if (eligibility != null && (flexEligibilityWindows = eligibility.getFlexEligibilityWindows()) != null) {
            List<GenieFlexEligibilityWindow> list = flexEligibilityWindows;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (GenieFlexEligibilityWindow genieFlexEligibilityWindow : list) {
                ArrayList<String> arrayList2 = this.flexEligibilityWindowsTimeStatus;
                GenieFlexEligibilityTime time = genieFlexEligibilityWindow.getTime();
                arrayList2.add((time == null || (timeStatus = time.getTimeStatus()) == null) ? null : timeStatus.name());
                GenieFlexEligibilityTime time2 = genieFlexEligibilityWindow.getTime();
                this.flexEligibilityWindowsTime = time2 != null ? time2.getTime() : null;
                arrayList.add(Unit.INSTANCE);
            }
        }
        OrionTipBoardScreenContent orionTipBoardScreenContent = null;
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = this.screenContent;
        if (orionTipBoardScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionTipBoardScreenContent = orionTipBoardScreenContent2;
        }
        MADiffUtilAdapterItem bannerModel = new OrionTipBoardBannerTypeFactory(oVar, orionTipBoardScreenContent, this.geniePlusBannerTask, this.rendererFactory, eligibility, bannerDisplay, allParks, new AnonymousClass2(this), new AnonymousClass3(this), this.annotatedStringHelper).getBannerModel();
        this.orionTipBoardBannerAdapterItem = bannerModel;
        return bannerModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MADiffUtilAdapterItem addTipBoardMultiPassBundleBanner(LightningLaneBundleBannerDisplay bannerDisplay) {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        MADiffUtilAdapterItem bannerModel = new OrionTipBoardMultiPassBundleBannerTypeFactory(oVar, bannerDisplay, this.showHalfStackPamTask, this.simplifiedPlanningTask, orionTipBoardScreenContent).getBannerModel();
        this.orionTipBoardBundleBannerAdapterItem = bannerModel;
        return bannerModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MADiffUtilAdapterItem addTipBoardPremierBundleBanner(PremierPassBanner premierBundleBannerDisplay) {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        MADiffUtilAdapterItem bannerModel = new OrionTipBoardPrimerBundleBannerTypeFactory(oVar, premierBundleBannerDisplay, this.showPremiumHalfStackPamTask, orionTipBoardScreenContent, isBundleBannerDisplayed() && isPremierBannerDisplayed()).getBannerModel();
        this.orionTipBoardBundleBannerAdapterItem = bannerModel;
        return bannerModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchParkIdFromFacility(OrionFacilityInfo orionFacilityInfo, Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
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
        Object mAThemeParkFromFacilityId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mAThemeParkFromFacilityId);
            if (orionFacilityInfo == null) {
                return null;
            }
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            String dbId = orionFacilityInfo.getDbId();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(orionFacilityInfo);
            anonymousClass1.label = 1;
            mAThemeParkFromFacilityId = mAFacilityRepository.getMAThemeParkFromFacilityId(dbId, anonymousClass1);
            if (mAThemeParkFromFacilityId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(mAThemeParkFromFacilityId);
        }
        Result.Success success = (Result) mAThemeParkFromFacilityId;
        if (success instanceof Result.Success) {
            return FacilityExtensionsKt.getOneSourceParkId((MAFacility) success.getData());
        }
        if (success instanceof Result.Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit geniePlusBannerTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        List listEmptyList;
        String str;
        String parkName;
        OrionTipBoardScreenContent orionTipBoardScreenContent = null;
        String string = orionExperienceViewModel.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_TIP, false, 2, orionTipBoardScreenContent));
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = orionExperienceViewModel.orionExperienceAnalyticsHelper;
        OrionParkUiModel orionParkUiModel = orionExperienceViewModel.currentPark;
        String str2 = (orionParkUiModel == null || (parkName = orionParkUiModel.getParkName()) == null) ? "" : parkName;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionExperienceViewModel.time);
        OrionTipBoardGeniePlusBanner currentBannerState = orionExperienceViewModel.getCurrentBannerState();
        String str3 = orionExperienceViewModel.bannerDisplayPrice;
        String purchasedBannerDisplayState = orionExperienceViewModel.orionExperienceAnalyticsHelper.getPurchasedBannerDisplayState(orionExperienceViewModel.bannerDisplay);
        String purchasedCTADisplayState = orionExperienceViewModel.orionExperienceAnalyticsHelper.getPurchasedCTADisplayState(orionExperienceViewModel.bannerDisplay);
        String purchasedFooterDisplayState = orionExperienceViewModel.orionExperienceAnalyticsHelper.getPurchasedFooterDisplayState(orionExperienceViewModel.bannerDisplay);
        String bannerNotPurchasedDisplayState = orionExperienceViewModel.orionExperienceAnalyticsHelper.getBannerNotPurchasedDisplayState(orionExperienceViewModel.bannerDisplay);
        LocalTime localTime = orionExperienceViewModel.flexEligibilityWindowsTime;
        String str4 = (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getTwoDigitHourMinsSecondsPattern())) == null) ? "" : str;
        String strJoinToString$default = CollectionsKt.joinToString$default(orionExperienceViewModel.flexEligibilityWindowsTimeStatus, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper2 = orionExperienceViewModel.orionExperienceAnalyticsHelper;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = orionExperienceViewModel.bannerDisplay;
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionTipBoardScreenContent = orionTipBoardScreenContent2;
        }
        orionExperienceAnalyticsHelper.trackActionGeniePlusPurchaseBannerClick(str2, localDate, currentBannerState, str3, purchasedBannerDisplayState, purchasedCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, str4, strJoinToString$default, orionExperienceAnalyticsHelper2.getModuleTile(geniePlusBannerDisplayDomainV2, orionTipBoardScreenContent), orionExperienceViewModel.getBannerContainerState());
        OrionExperiencesNavOutputs orionExperiencesNavOutputs = orionExperienceViewModel.orionExperiencesNavOutputs;
        OrionParkUiModel orionParkUiModel2 = orionExperienceViewModel.currentPark;
        if (orionParkUiModel2 == null || (listEmptyList = orionParkUiModel2.getOnboardedGuests()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        orionExperiencesNavOutputs.navigateToGeniePurchase(new NavigateToGeniePurchaseData(listEmptyList, string, false, true, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit geniePlusUnavailableBannerTask$lambda$0(OrionPurchaseBannerUnavailableDelegateAdapter.Model model) {
        Intrinsics.checkNotNullParameter(model, "it");
        return Unit.INSTANCE;
    }

    private final OrionTipBoardGeniePlusBanner getCurrentBannerState() {
        MADiffUtilAdapterItem mADiffUtilAdapterItem = this.orionTipBoardBannerAdapterItem;
        if (mADiffUtilAdapterItem == null) {
            return OrionTipBoardGeniePlusBanner.ND;
        }
        int viewType = mADiffUtilAdapterItem.getViewType();
        if (viewType != 814) {
            return viewType != 815 ? OrionTipBoardGeniePlusBanner.ND : OrionTipBoardGeniePlusBanner.SMARTER_BANNER;
        }
        return OrionTipBoardGeniePlusBanner.STATIC_BANNER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getExperienceExist(OrionExperiences orionExperiences) {
        if (orionExperiences.getPreferredExperiences().isEmpty() && orionExperiences.getExperiences().isEmpty()) {
            return (isLightningLaneEnabled() || orionExperiences.getClosedExperiences().isEmpty()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:14:0x003a, B:38:0x00f5, B:40:0x00ff, B:42:0x010f, B:44:0x0113, B:46:0x011f, B:47:0x0124, B:19:0x0058, B:57:0x0173, B:59:0x017a, B:61:0x018d, B:63:0x019d, B:64:0x01a0, B:66:0x01aa, B:68:0x01ba, B:70:0x01be, B:72:0x01ca, B:73:0x01cf, B:32:0x00af, B:35:0x00bb, B:48:0x0125, B:49:0x012a, B:50:0x012b, B:54:0x014d), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010f A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:14:0x003a, B:38:0x00f5, B:40:0x00ff, B:42:0x010f, B:44:0x0113, B:46:0x011f, B:47:0x0124, B:19:0x0058, B:57:0x0173, B:59:0x017a, B:61:0x018d, B:63:0x019d, B:64:0x01a0, B:66:0x01aa, B:68:0x01ba, B:70:0x01be, B:72:0x01ca, B:73:0x01cf, B:32:0x00af, B:35:0x00bb, B:48:0x0125, B:49:0x012a, B:50:0x012b, B:54:0x014d), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0113 A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:14:0x003a, B:38:0x00f5, B:40:0x00ff, B:42:0x010f, B:44:0x0113, B:46:0x011f, B:47:0x0124, B:19:0x0058, B:57:0x0173, B:59:0x017a, B:61:0x018d, B:63:0x019d, B:64:0x01a0, B:66:0x01aa, B:68:0x01ba, B:70:0x01be, B:72:0x01ca, B:73:0x01cf, B:32:0x00af, B:35:0x00bb, B:48:0x0125, B:49:0x012a, B:50:0x012b, B:54:0x014d), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011f A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:14:0x003a, B:38:0x00f5, B:40:0x00ff, B:42:0x010f, B:44:0x0113, B:46:0x011f, B:47:0x0124, B:19:0x0058, B:57:0x0173, B:59:0x017a, B:61:0x018d, B:63:0x019d, B:64:0x01a0, B:66:0x01aa, B:68:0x01ba, B:70:0x01be, B:72:0x01ca, B:73:0x01cf, B:32:0x00af, B:35:0x00bb, B:48:0x0125, B:49:0x012a, B:50:0x012b, B:54:0x014d), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0170, code lost:
    
        if (r15 == r0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getExperiencesForPark(OrionParkUiModel orionParkUiModel, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType, boolean z, Function1<? super MADiffUtilAdapterItem, Unit> function1, Continuation<? super Result<? extends List<? extends MADiffUtilAdapterItem>>> continuation) throws NoWhenBranchMatchedException {
        C00801 c00801;
        List list;
        MADiffUtilAdapterItem mADiffUtilAdapterItemAddTipBoardBanner;
        Result.Success success;
        Function1<OrionDiningExperiences, List<MADiffUtilAdapterItem>> function1TransformDiningExperiencesToViewTypes;
        if (continuation instanceof C00801) {
            c00801 = (C00801) continuation;
            int i = c00801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00801.label = i - Integer.MIN_VALUE;
            } else {
                c00801 = new C00801(continuation);
            }
        } else {
            c00801 = new C00801(continuation);
        }
        C00801 c00802 = c00801;
        Object experiences = c00802.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00802.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    orionParkUiModel = (OrionParkUiModel) c00802.L$0;
                    ResultKt.throwOnFailure(experiences);
                    success = (Result) experiences;
                    function1TransformDiningExperiencesToViewTypes = transformDiningExperiencesToViewTypes(orionParkUiModel);
                    if (success instanceof Result.Success) {
                        return new Result.Success(function1TransformDiningExperiencesToViewTypes.invoke(success.getData()));
                    }
                    if (success instanceof Result.Failure) {
                        return new Result.Failure(((Result.Failure) success).getException());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                function1 = (Function1) c00802.L$2;
                orionParkUiModel = (OrionParkUiModel) c00802.L$0;
                ResultKt.throwOnFailure(experiences);
                Result.Success success2 = (Result) experiences;
                if (success2 instanceof Result.Success) {
                    OrionExperiences orionExperiences = (OrionExperiences) success2.getData();
                    this.orionExperiences = orionExperiences;
                    trackStateTipBoardExperiencesScreenLoad(orionExperiences);
                    if (orionExperiences.getBannerDisplay() != null && (mADiffUtilAdapterItemAddTipBoardBanner = addTipBoardBanner(orionExperiences.getEligibility(), orionExperiences.getBannerDisplay(), this.parks)) != null) {
                        function1.invoke(mADiffUtilAdapterItemAddTipBoardBanner);
                    }
                }
                Result.Success success3 = (Result) experiences;
                Function1<OrionExperiences, List<MADiffUtilAdapterItem>> function1TransformExperiencesToViewTypes = transformExperiencesToViewTypes(orionParkUiModel);
                if (success3 instanceof Result.Success) {
                    return new Result.Success(function1TransformExperiencesToViewTypes.invoke(success3.getData()));
                }
                if (success3 instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) success3).getException());
                }
                throw new NoWhenBranchMatchedException();
            }
            ResultKt.throwOnFailure(experiences);
            ArrayList arrayList = new ArrayList();
            Result.Success eligibilityGuestsCache = this.orionEligibilityGuestsCacheHelper.getEligibilityGuestsCache();
            if ((eligibilityGuestsCache instanceof Result.Success) && (list = (List) ((OrionTipBoardEligibilityGuestsCache) eligibilityGuestsCache.getData()).getGuests().getParkIdToGuests().get(orionParkUiModel.getParkId())) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String id = ((OrionParkEligibilityGuest) it.next()).getId();
                    if (id != null) {
                        arrayList2.add(id);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[experienceTypeSelectorTabType.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository = (OrionTipBoardExperiencesAvailabilityRepository) this.experiencesAvailabilityRepository.get();
                LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
                String parkId = orionParkUiModel.getParkId();
                List onboardedGuests = orionParkUiModel.getOnboardedGuests();
                c00802.L$0 = orionParkUiModel;
                c00802.L$1 = SpillingKt.nullOutSpilledVariable(experienceTypeSelectorTabType);
                c00802.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                c00802.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                c00802.Z$0 = z;
                c00802.label = 2;
                experiences = orionTipBoardExperiencesAvailabilityRepository.getDiningExperiences(localDate, parkId, onboardedGuests, z, c00802);
                if (experiences == coroutine_suspended) {
                }
                success = (Result) experiences;
                function1TransformDiningExperiencesToViewTypes = transformDiningExperiencesToViewTypes(orionParkUiModel);
                if (success instanceof Result.Success) {
                    return new Result.Success(function1TransformDiningExperiencesToViewTypes.invoke(success.getData()));
                }
                if (success instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) success).getException());
                }
                throw new NoWhenBranchMatchedException();
            }
            OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository2 = (OrionTipBoardExperiencesAvailabilityRepository) this.experiencesAvailabilityRepository.get();
            LocalDate localDate2 = TimeExtensionsKt.toLocalDate(this.time);
            String parkId2 = orionParkUiModel.getParkId();
            List onboardedGuests2 = orionParkUiModel.getOnboardedGuests();
            ArrayList arrayList3 = arrayList.isEmpty() ? null : arrayList;
            boolean zIsLightningLaneEnabled = isLightningLaneEnabled();
            List additionalEligibilityGuestIds = orionParkUiModel.getAdditionalEligibilityGuestIds();
            c00802.L$0 = orionParkUiModel;
            c00802.L$1 = SpillingKt.nullOutSpilledVariable(experienceTypeSelectorTabType);
            c00802.L$2 = function1;
            c00802.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
            c00802.Z$0 = z;
            c00802.label = 1;
            experiences = orionTipBoardExperiencesAvailabilityRepository2.getExperiences(localDate2, parkId2, onboardedGuests2, z, arrayList3, zIsLightningLaneEnabled, additionalEligibilityGuestIds, c00802);
            return coroutine_suspended;
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    static /* synthetic */ Object getExperiencesForPark$default(OrionExperienceViewModel orionExperienceViewModel, OrionParkUiModel orionParkUiModel, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            experienceTypeSelectorTabType = OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES;
        }
        OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType2 = experienceTypeSelectorTabType;
        if ((i & 4) != 0) {
            z = false;
        }
        return orionExperienceViewModel.getExperiencesForPark(orionParkUiModel, experienceTypeSelectorTabType2, z, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getExperiencesForParkWithFacility(String str, OrionFacilityInfo orionFacilityInfo, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType, boolean z, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C00812(str, experienceTypeSelectorTabType, z, orionFacilityInfo, null), continuation);
    }

    static /* synthetic */ Object getExperiencesForParkWithFacility$default(OrionExperienceViewModel orionExperienceViewModel, String str, OrionFacilityInfo orionFacilityInfo, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            orionFacilityInfo = null;
        }
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        if ((i & 4) != 0) {
            experienceTypeSelectorTabType = OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES;
        }
        OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType2 = experienceTypeSelectorTabType;
        if ((i & 8) != 0) {
            z = false;
        }
        return orionExperienceViewModel.getExperiencesForParkWithFacility(str, orionFacilityInfo2, experienceTypeSelectorTabType2, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionLightningLaneToggleDelegateAdapter.Model getLightningLaneToggleModel() {
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        OrionTipBoardScreenContent.LLEntranceBanner llEntranceBanner = orionTipBoardScreenContent.getTipBoardBundleBannerContent().getLlEntranceBanner();
        return new OrionLightningLaneToggleDelegateAdapter.Model(isLightningLaneEnabled(), new OrionLightningLaneToggleTextConfiguration(llEntranceBanner.getTitle().getText(), 0, (MAHyperionTypography.HyperionFontWeight) null, 0, 0L, 30, (DefaultConstructorMarker) null), llEntranceBanner.getTitle().getAccessibilityText(), null, new C00821(this), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionParkUiModel getParkWithUpdatedOnboardingStatus(String parkId) {
        Object next;
        Iterator<T> it = this.parks.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((OrionParkUiModel) next).getParkId(), parkId));
        OrionParkUiModel orionParkUiModel = (OrionParkUiModel) next;
        if (orionParkUiModel == null) {
            return null;
        }
        return OrionParkUiModel.copy$default(orionParkUiModel, (String) null, (String) null, (MAImageAssetType) null, false, this.genieOnboarding.isParkOnboarded(orionParkUiModel.getParkId()) || orionParkUiModel.isOnboarded(), false, (List) null, (List) null, (List) null, 495, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getPlanContainerState, reason: from getter */
    public final OrionTipBoardSmartBannerView.ContainerState getBannerContainerState() {
        return this.bannerContainerState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MADiffUtilAdapterItem> getSomethingWentWrongModels(Throwable throwable) {
        this.somethingWentWrongDebugHelper.log(new SomethingWentWrongDebugHelper.DebugInfo(throwable));
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = null;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        TextWithAccessibility title = orionTipBoardScreenContent.getExperienceLoadError().getTitle();
        OrionTipBoardScreenContent orionTipBoardScreenContent3 = this.screenContent;
        if (orionTipBoardScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent3 = null;
        }
        TextWithAccessibility description = orionTipBoardScreenContent3.getExperienceLoadError().getDescription();
        OrionTipBoardScreenContent orionTipBoardScreenContent4 = this.screenContent;
        if (orionTipBoardScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionTipBoardScreenContent2 = orionTipBoardScreenContent4;
        }
        return CollectionsKt.listOf(new OrionExperienceSomethingWentWrongDelegateAdapter.Model(title, description, orionTipBoardScreenContent2.getExperienceLoadError().getRetryLink(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.q
            public final Object invoke() {
                return OrionExperienceViewModel.getSomethingWentWrongModels$lambda$0(this.a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getSomethingWentWrongModels$lambda$0(OrionExperienceViewModel orionExperienceViewModel) throws NoWhenBranchMatchedException {
        orionExperienceViewModel.sendReloadTipBoardBannerAnalytics();
        orionExperienceViewModel.sendReloadTipboardAnalytics();
        orionExperienceViewModel.loadParks(orionExperienceViewModel.currentPark);
        return Unit.INSTANCE;
    }

    private final boolean isBundleBannerDisplayed() {
        LightningLaneBundleBannerDisplay bundleBannerDisplay;
        OrionExperiences orionExperiences = this.orionExperiences;
        return ((orionExperiences == null || (bundleBannerDisplay = orionExperiences.getBundleBannerDisplay()) == null) ? null : bundleBannerDisplay.getBannerDisplayState()) instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay;
    }

    private final boolean isLightningLaneEnabled() {
        return ((Boolean) this.isLightningLaneEnabled.getValue()).booleanValue();
    }

    private final boolean isPremierBannerDisplayed() {
        DomainLightningLanePremierBannerDisplay premierBannerDisplay;
        OrionExperiences orionExperiences = this.orionExperiences;
        return ((orionExperiences == null || (premierBannerDisplay = orionExperiences.getPremierBannerDisplay()) == null) ? null : premierBannerDisplay.getPurchasedBanner()) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lightningLaneToggled(boolean isEnabled) {
        setLightningLaneEnabled(isEnabled);
        this.orionLightningTogglePreferenceHelper.saveLightningToggle(isEnabled);
        f2 f2Var = this.lightningRefreshJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.lightningRefreshJob = refreshAvailability(true);
        this.orionExperienceAnalyticsHelper.trackLightningLaneToggleAction(isLightningLaneEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 loadAvailability(String parkId, OrionFacilityInfo facilityInfoToSelect) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00841(parkId, facilityInfoToSelect, null), 3, (Object) null);
    }

    static /* synthetic */ f2 loadAvailability$default(OrionExperienceViewModel orionExperienceViewModel, String str, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            orionFacilityInfo = null;
        }
        return orionExperienceViewModel.loadAvailability(str, orionFacilityInfo);
    }

    public static /* synthetic */ f2 loadParks$default(OrionExperienceViewModel orionExperienceViewModel, OrionParkUiModel orionParkUiModel, int i, Object obj) {
        if ((i & 1) != 0) {
            orionParkUiModel = null;
        }
        return orionExperienceViewModel.loadParks(orionParkUiModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContainerStateChange() throws NoWhenBranchMatchedException {
        OrionTipBoardSmartBannerView.ContainerState containerState;
        String parkName;
        String str;
        int i = WhenMappings.$EnumSwitchMapping$1[this.bannerContainerState.ordinal()];
        if (i == 1) {
            containerState = OrionTipBoardSmartBannerView.ContainerState.Closed;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            containerState = OrionTipBoardSmartBannerView.ContainerState.Opened;
        }
        this.bannerContainerState = containerState;
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.orionExperienceAnalyticsHelper;
        OrionParkUiModel orionParkUiModel = this.currentPark;
        if (orionParkUiModel == null || (parkName = orionParkUiModel.getParkName()) == null) {
            parkName = "";
        }
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        String purchasedBannerDisplayState = this.orionExperienceAnalyticsHelper.getPurchasedBannerDisplayState(this.bannerDisplay);
        String purchasedCTADisplayState = this.orionExperienceAnalyticsHelper.getPurchasedCTADisplayState(this.bannerDisplay);
        String purchasedFooterDisplayState = this.orionExperienceAnalyticsHelper.getPurchasedFooterDisplayState(this.bannerDisplay);
        String bannerNotPurchasedDisplayState = this.orionExperienceAnalyticsHelper.getBannerNotPurchasedDisplayState(this.bannerDisplay);
        LocalTime localTime = this.flexEligibilityWindowsTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getTwoDigitHourMinsSecondsPattern())) == null) {
            str = "";
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(this.flexEligibilityWindowsTimeStatus, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper2 = this.orionExperienceAnalyticsHelper;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        orionExperienceAnalyticsHelper.trackActionGeniePlusBannerClick(parkName, localDate, purchasedBannerDisplayState, purchasedCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, str, strJoinToString$default, orionExperienceAnalyticsHelper2.getModuleTile(geniePlusBannerDisplayDomainV2, orionTipBoardScreenContent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parkPickerTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        orionExperienceViewModel.orionExperienceAnalyticsHelper.trackStateChangeParkPressed();
        r0<UiState> r0Var = orionExperienceViewModel._state;
        OrionTipBoardScreenContent orionTipBoardScreenContent = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        r0Var.setValue(new UiState.ChangeParkSelected(orionTipBoardScreenContent.getChangeLocationModalTitle(), orionExperienceViewModel.currentPark, orionExperienceViewModel.parks));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ f2 refreshAvailability$default(OrionExperienceViewModel orionExperienceViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return orionExperienceViewModel.refreshAvailability(z);
    }

    private final void sendReloadTipBoardBannerAnalytics() {
        this.orionExperienceAnalyticsHelper.trackActionBannerServiceErrorReload(OrionCommonAnalyticsConstants.VALUE_BANNER);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void sendReloadTipboardAnalytics() throws NoWhenBranchMatchedException {
        String str;
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.orionExperienceAnalyticsHelper;
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentExperienceTabTypeSelection.ordinal()];
        if (i == 1) {
            str = "Experiences";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Dining";
        }
        orionExperienceAnalyticsHelper.trackActionAvailabilityServiceErrorReload(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLightningLaneEnabled(boolean z) {
        this.isLightningLaneEnabled.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading() {
        r0<UiState> r0Var = this._state;
        OrionTipBoardScreenContent orionTipBoardScreenContent = this.screenContent;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        r0Var.setValue(new UiState.Loading(orionTipBoardScreenContent.getExperienceLoader().getDescription()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showHalfStackPamTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = orionExperienceViewModel.orionExperienceAnalyticsHelper;
        OrionTipBoardScreenContent orionTipBoardScreenContent = orionExperienceViewModel.screenContent;
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = null;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        orionExperienceAnalyticsHelper.trackActionBundleBannerClick(orionTipBoardScreenContent.getTipBoardBundleBannerContent().getMultiPass().getHeading().getText());
        OrionExperiencesNavOutputs orionExperiencesNavOutputs = orionExperienceViewModel.orionExperiencesNavOutputs;
        LightningLaneBundleData lightningLaneBundleData = orionExperienceViewModel.halfStackBundleData;
        OrionTipBoardScreenContent orionTipBoardScreenContent3 = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionTipBoardScreenContent2 = orionTipBoardScreenContent3;
        }
        orionExperiencesNavOutputs.showHalfStackPam(new PamHalfStackData(lightningLaneBundleData, orionTipBoardScreenContent2.getTipBoardBundleBannerContent().getMultiPass().getHeading(), orionExperienceViewModel.currentPark));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPremiumHalfStackPamTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        String parkName;
        TextWithAccessibility title;
        String text;
        OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = orionExperienceViewModel.orionExperienceAnalyticsHelper;
        OrionParkUiModel orionParkUiModel = orionExperienceViewModel.currentPark;
        String str = "";
        if (orionParkUiModel == null || (parkName = orionParkUiModel.getParkName()) == null) {
            parkName = "";
        }
        OrionTipBoardScreenContent orionTipBoardScreenContent = orionExperienceViewModel.screenContent;
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = null;
        if (orionTipBoardScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData banner = orionTipBoardScreenContent.getTipBoardBundleBannerContent().getPremier().getBanner();
        if (banner != null && (title = banner.getTitle()) != null && (text = title.getText()) != null) {
            str = text;
        }
        orionExperienceAnalyticsHelper.trackActionPremierBundleBannerClick(parkName, str);
        OrionExperiencesNavOutputs orionExperiencesNavOutputs = orionExperienceViewModel.orionExperiencesNavOutputs;
        LightningLaneBundleData lightningLaneBundleData = orionExperienceViewModel.premierHalfStackBundleData;
        OrionTipBoardScreenContent orionTipBoardScreenContent3 = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionTipBoardScreenContent2 = orionTipBoardScreenContent3;
        }
        orionExperiencesNavOutputs.showHalfStackPam(new PamHalfStackData(lightningLaneBundleData, orionTipBoardScreenContent2.getTipBoardBundleBannerContent().getPremier().getHeading(), orionExperienceViewModel.currentPark));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit simplifiedPlanningTask$lambda$0(OrionExperienceViewModel orionExperienceViewModel) {
        List onboardedGuests;
        OrionExperiences orionExperiences = orionExperienceViewModel.orionExperiences;
        if (orionExperiences != null) {
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = orionExperienceViewModel.orionExperienceAnalyticsHelper;
            String str = orionExperienceViewModel.preferredSectionAnalytics;
            String str2 = orionExperienceViewModel.moreSectionAnalytics;
            String str3 = orionExperienceViewModel.closedSectionAnalytics;
            OrionParkUiModel orionParkUiModel = orionExperienceViewModel.currentPark;
            orionExperienceAnalyticsHelper.trackActionUnPurchasedBundleBannerClick(orionExperiences, str, str2, str3, (orionParkUiModel == null || (onboardedGuests = orionParkUiModel.getOnboardedGuests()) == null) ? 0 : onboardedGuests.size());
        }
        OrionExperiencesNavOutputs orionExperiencesNavOutputs = orionExperienceViewModel.orionExperiencesNavOutputs;
        OrionParkUiModel orionParkUiModel2 = orionExperienceViewModel.currentPark;
        OrionExperiencesNavOutputs.navigateToPamPurchaseAll$default(orionExperiencesNavOutputs, orionParkUiModel2 != null ? orionParkUiModel2.getOnboardedGuests() : null, null, null, null, 14, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void trackStateTipBoardExperiencesScreenLoad(OrionExperiences experiences) {
        String text;
        String text2;
        String text3;
        Map mapEmptyMap;
        String str;
        TextWithAccessibility title;
        String text4;
        OrionParkUiModel orionParkUiModel = this.currentPark;
        if (orionParkUiModel != null) {
            boolean experienceExist = getExperienceExist(experiences);
            boolean z = experiences.getPreferredExperiences().isEmpty() && experiences.getExperiences().isEmpty() && !experiences.getClosedExperiences().isEmpty();
            OrionTipBoardScreenContent orionTipBoardScreenContent = null;
            if (!orionParkUiModel.isOnboarded() || experiences.getPreferredExperiences().isEmpty()) {
                OrionTipBoardScreenContent orionTipBoardScreenContent2 = this.screenContent;
                if (orionTipBoardScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent2 = null;
                }
                text = orionTipBoardScreenContent2.getEntitlementOfferGroupsContent().getExperiences().getTabTitle().getText();
            } else {
                OrionTipBoardScreenContent orionTipBoardScreenContent3 = this.screenContent;
                if (orionTipBoardScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent3 = null;
                }
                text = orionTipBoardScreenContent3.getEntitlementOfferGroupsContent().getExperiences().getPreferredSectionHeader().getText();
            }
            this.preferredSectionAnalytics = text;
            if (orionParkUiModel.isOnboarded()) {
                OrionTipBoardScreenContent orionTipBoardScreenContent4 = this.screenContent;
                if (orionTipBoardScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent4 = null;
                }
                text2 = orionTipBoardScreenContent4.getEntitlementOfferGroupsContent().getExperiences().getMoreSectionHeader().getText();
            } else {
                OrionTipBoardScreenContent orionTipBoardScreenContent5 = this.screenContent;
                if (orionTipBoardScreenContent5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent5 = null;
                }
                text2 = orionTipBoardScreenContent5.getEntitlementOfferGroupsContent().getExperiences().getTabTitle().getText();
            }
            this.moreSectionAnalytics = text2;
            if (orionParkUiModel.isOnboarded()) {
                OrionTipBoardScreenContent orionTipBoardScreenContent6 = this.screenContent;
                if (orionTipBoardScreenContent6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent6 = null;
                }
                text3 = orionTipBoardScreenContent6.getEntitlementOfferGroupsContent().getExperiences().getUnavailableSectionHeader().getText();
            } else {
                OrionTipBoardScreenContent orionTipBoardScreenContent7 = this.screenContent;
                if (orionTipBoardScreenContent7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent7 = null;
                }
                text3 = orionTipBoardScreenContent7.getEntitlementOfferGroupsContent().getExperiences().getTabTitle().getText();
            }
            this.closedSectionAnalytics = text3;
            if (!experienceExist || z) {
                this.orionExperienceAnalyticsHelper.trackStateNoExperienceScreenLoad(TimeExtensionsKt.toLocalDate(this.time), String.valueOf(experiences.getExperiences().size() + experiences.getPreferredExperiences().size() + experiences.getClosedExperiences().size()), orionParkUiModel.getParkName(), orionParkUiModel.isOnboarded(), this.callingClass, "Experiences", OrionExperienceAnalyticsConstants.VALUE_STATE_NO_EXPERIENCES);
                return;
            }
            OrionTipBoardScreenContent orionTipBoardScreenContent8 = this.screenContent;
            if (orionTipBoardScreenContent8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent8 = null;
            }
            if (orionTipBoardScreenContent8.isBRCBrandingDisplayed()) {
                OrionTipBoardScreenContent orionTipBoardScreenContent9 = this.screenContent;
                if (orionTipBoardScreenContent9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionTipBoardScreenContent9 = null;
                }
                Map tipBoardBrcContent = orionTipBoardScreenContent9.getTipBoardBrcContent();
                mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(tipBoardBrcContent.size()));
                for (Map.Entry entry : tipBoardBrcContent.entrySet()) {
                    mapEmptyMap.put(entry.getKey(), ((OrionTipBoardScreenContent.TipBoardBrcCommonContent) entry.getValue()).getTitle().getText());
                }
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map = mapEmptyMap;
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.orionExperienceAnalyticsHelper;
            String parkName = orionParkUiModel.getParkName();
            boolean zIsOnboarded = orionParkUiModel.isOnboarded();
            LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
            String str2 = this.callingClass;
            String str3 = this.preferredSectionAnalytics;
            String str4 = this.moreSectionAnalytics;
            String str5 = this.closedSectionAnalytics;
            int size = orionParkUiModel.getOnboardedGuests().size();
            OrionTipBoardGeniePlusBanner currentBannerState = getCurrentBannerState();
            String str6 = this.bannerDisplayPrice;
            String purchasedBannerDisplayState = this.orionExperienceAnalyticsHelper.getPurchasedBannerDisplayState(this.bannerDisplay);
            String purchasedCTADisplayState = this.orionExperienceAnalyticsHelper.getPurchasedCTADisplayState(this.bannerDisplay);
            String purchasedFooterDisplayState = this.orionExperienceAnalyticsHelper.getPurchasedFooterDisplayState(this.bannerDisplay);
            String bannerNotPurchasedDisplayState = this.orionExperienceAnalyticsHelper.getBannerNotPurchasedDisplayState(this.bannerDisplay);
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper2 = this.orionExperienceAnalyticsHelper;
            OrionExperiences orionExperiences = this.orionExperiences;
            String lightningLaneBannerDisplayState = orionExperienceAnalyticsHelper2.getLightningLaneBannerDisplayState(orionExperiences != null ? orionExperiences.getBundleBannerDisplay() : null);
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper3 = this.orionExperienceAnalyticsHelper;
            OrionExperiences orionExperiences2 = this.orionExperiences;
            String lightningLanePremierBannerDisplay = orionExperienceAnalyticsHelper3.getLightningLanePremierBannerDisplay(orionExperiences2 != null ? orionExperiences2.getPremierBannerDisplay() : null);
            OrionTipBoardScreenContent orionTipBoardScreenContent10 = this.screenContent;
            if (orionTipBoardScreenContent10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent10 = null;
            }
            OrionTipBoardScreenContent.TipBoardBundleBannerData banner = orionTipBoardScreenContent10.getTipBoardBundleBannerContent().getPremier().getBanner();
            String str7 = (banner == null || (title = banner.getTitle()) == null || (text4 = title.getText()) == null) ? "" : text4;
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper4 = this.orionExperienceAnalyticsHelper;
            OrionExperiences orionExperiences3 = this.orionExperiences;
            OrionTipBoardScreenContent orionTipBoardScreenContent11 = this.screenContent;
            if (orionTipBoardScreenContent11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent11 = null;
            }
            String strGeMultiPassPurchasedBannerTitle = orionExperienceAnalyticsHelper4.geMultiPassPurchasedBannerTitle(orionExperiences3, orionTipBoardScreenContent11);
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper5 = this.orionExperienceAnalyticsHelper;
            OrionExperiences orionExperiences4 = this.orionExperiences;
            OrionTipBoardScreenContent orionTipBoardScreenContent12 = this.screenContent;
            if (orionTipBoardScreenContent12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent12 = null;
            }
            String strGeMultiPassNotPurchasedBannerTitle = orionExperienceAnalyticsHelper5.geMultiPassNotPurchasedBannerTitle(orionExperiences4, orionTipBoardScreenContent12);
            LocalTime localTime = this.flexEligibilityWindowsTime;
            String str8 = (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getTwoDigitHourMinsSecondsPattern())) == null) ? "" : str;
            String strJoinToString$default = CollectionsKt.joinToString$default(this.flexEligibilityWindowsTimeStatus, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper6 = this.orionExperienceAnalyticsHelper;
            GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
            OrionTipBoardScreenContent orionTipBoardScreenContent13 = this.screenContent;
            if (orionTipBoardScreenContent13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionTipBoardScreenContent = orionTipBoardScreenContent13;
            }
            orionExperienceAnalyticsHelper.trackStateTipBoardExperiencesScreenLoad(parkName, zIsOnboarded, experiences, localDate, str2, str3, str4, str5, size, currentBannerState, str6, purchasedBannerDisplayState, purchasedCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, str8, strJoinToString$default, orionExperienceAnalyticsHelper6.getModuleTile(geniePlusBannerDisplayDomainV2, orionTipBoardScreenContent), isLightningLaneEnabled(), lightningLaneBannerDisplayState, lightningLanePremierBannerDisplay, str7, strGeMultiPassPurchasedBannerTitle, strGeMultiPassNotPurchasedBannerTitle, this.orionExperienceAnalyticsHelper.isPremierBannerDisplayed(this.orionExperiences), this.orionExperienceAnalyticsHelper.isPurchasedBundleBannerDisplayed(this.orionExperiences), this.orionExperienceAnalyticsHelper.isNotPurchasedBundleBannerDisplayed(this.orionExperiences), map);
        }
    }

    private final Function1<OrionDiningExperiences, List<MADiffUtilAdapterItem>> transformDiningExperiencesToViewTypes(final OrionParkUiModel park) {
        return new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.p
            public final Object invoke(Object obj) {
                return OrionExperienceViewModel.transformDiningExperiencesToViewTypes$lambda$0(park, this, (OrionDiningExperiences) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List transformDiningExperiencesToViewTypes$lambda$0(OrionParkUiModel orionParkUiModel, OrionExperienceViewModel orionExperienceViewModel, OrionDiningExperiences orionDiningExperiences) {
        String text;
        String text2;
        String text3;
        OrionTipBoardScreenContent orionTipBoardScreenContent;
        List onboardedGuests;
        List onboardedGuests2;
        Intrinsics.checkNotNullParameter(orionDiningExperiences, "it");
        boolean z = (orionDiningExperiences.getPreferredDining().isEmpty() && orionDiningExperiences.getAvailableDining().isEmpty() && orionDiningExperiences.getClosedDining().isEmpty()) ? false : true;
        boolean z2 = orionDiningExperiences.getPreferredDining().isEmpty() && orionDiningExperiences.getAvailableDining().isEmpty() && !orionDiningExperiences.getClosedDining().isEmpty();
        Integer numValueOf = null;
        if (!orionParkUiModel.isOnboarded() || orionDiningExperiences.getPreferredDining().isEmpty()) {
            OrionTipBoardScreenContent orionTipBoardScreenContent2 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent2 = null;
            }
            text = orionTipBoardScreenContent2.getEntitlementOfferGroupsContent().getDining().getTabTitle().getText();
        } else {
            OrionTipBoardScreenContent orionTipBoardScreenContent3 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent3 = null;
            }
            text = orionTipBoardScreenContent3.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        }
        String str = text;
        if (orionParkUiModel.isOnboarded()) {
            OrionTipBoardScreenContent orionTipBoardScreenContent4 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent4 = null;
            }
            text2 = orionTipBoardScreenContent4.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        } else {
            OrionTipBoardScreenContent orionTipBoardScreenContent5 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent5 = null;
            }
            text2 = orionTipBoardScreenContent5.getEntitlementOfferGroupsContent().getDining().getTabTitle().getText();
        }
        String str2 = text2;
        if (orionParkUiModel.isOnboarded()) {
            OrionTipBoardScreenContent orionTipBoardScreenContent6 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent6 = null;
            }
            text3 = orionTipBoardScreenContent6.getEntitlementOfferGroupsContent().getDining().getUnavailableSectionHeader().getText();
        } else {
            OrionTipBoardScreenContent orionTipBoardScreenContent7 = orionExperienceViewModel.screenContent;
            if (orionTipBoardScreenContent7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionTipBoardScreenContent7 = null;
            }
            text3 = orionTipBoardScreenContent7.getEntitlementOfferGroupsContent().getDining().getTabTitle().getText();
        }
        String str3 = text3;
        if (!z || z2) {
            orionExperienceViewModel.orionExperienceAnalyticsHelper.trackStateNoExperienceScreenLoad(TimeExtensionsKt.toLocalDate(orionExperienceViewModel.time), String.valueOf(orionDiningExperiences.getAvailableDining().size() + orionDiningExperiences.getPreferredDining().size() + orionDiningExperiences.getClosedDining().size()), orionParkUiModel.getParkName(), orionParkUiModel.isOnboarded(), orionExperienceViewModel.callingClass, "Dining", OrionExperienceAnalyticsConstants.VALUE_STATE_NO_DINING);
        } else {
            OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionExperienceViewModel.orionDiningExperienceAnalyticsHelper;
            String parkName = orionParkUiModel.getParkName();
            OrionParkUiModel orionParkUiModel2 = orionExperienceViewModel.currentPark;
            orionDiningExperienceAnalyticsHelper.trackStateTipBoardDiningScreenLoad(parkName, (orionParkUiModel2 == null || (onboardedGuests2 = orionParkUiModel2.getOnboardedGuests()) == null) ? null : Integer.valueOf(onboardedGuests2.size()), orionParkUiModel.isOnboarded(), orionDiningExperiences, TimeExtensionsKt.toLocalDate(orionExperienceViewModel.time), orionExperienceViewModel.callingClass, str, str2, str3, orionExperienceViewModel.isLightningLaneEnabled());
        }
        OrionDiningExperiencesToDiffUtilAdapterItemsMapper orionDiningExperiencesToDiffUtilAdapterItemsMapper = (OrionDiningExperiencesToDiffUtilAdapterItemsMapper) orionExperienceViewModel.diningExperiencesMapper.get();
        OrionTipBoardScreenContent orionTipBoardScreenContent8 = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        } else {
            orionTipBoardScreenContent = orionTipBoardScreenContent8;
        }
        OrionParkUiModel orionParkUiModel3 = orionExperienceViewModel.currentPark;
        if (orionParkUiModel3 != null && (onboardedGuests = orionParkUiModel3.getOnboardedGuests()) != null) {
            numValueOf = Integer.valueOf(onboardedGuests.size());
        }
        return orionDiningExperiencesToDiffUtilAdapterItemsMapper.invoke(orionParkUiModel, orionDiningExperiences, orionTipBoardScreenContent, z, numValueOf);
    }

    private final Function1<OrionExperiences, List<MADiffUtilAdapterItem>> transformExperiencesToViewTypes(final OrionParkUiModel park) {
        return new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.z
            public final Object invoke(Object obj) {
                return OrionExperienceViewModel.transformExperiencesToViewTypes$lambda$0(this.a, park, (OrionExperiences) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final List transformExperiencesToViewTypes$lambda$0(OrionExperienceViewModel orionExperienceViewModel, OrionParkUiModel orionParkUiModel, OrionExperiences orionExperiences) throws NoWhenBranchMatchedException {
        OrionTipBoardScreenContent orionTipBoardScreenContent;
        Intrinsics.checkNotNullParameter(orionExperiences, "it");
        boolean experienceExist = orionExperienceViewModel.getExperienceExist(orionExperiences);
        OrionExperiencesToDiffUtilAdapterItemsMapper orionExperiencesToDiffUtilAdapterItemsMapper = (OrionExperiencesToDiffUtilAdapterItemsMapper) orionExperienceViewModel.experiencesToDiffUtilAdapterItemsMapper.get();
        boolean zIsOnboarded = orionParkUiModel.isOnboarded();
        OrionTipBoardScreenContent orionTipBoardScreenContent2 = orionExperienceViewModel.screenContent;
        if (orionTipBoardScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionTipBoardScreenContent = null;
        } else {
            orionTipBoardScreenContent = orionTipBoardScreenContent2;
        }
        Result.Success successInvoke = orionExperiencesToDiffUtilAdapterItemsMapper.invoke(orionParkUiModel, zIsOnboarded, orionExperiences, orionTipBoardScreenContent, experienceExist, !orionExperienceViewModel.isLightningLaneEnabled());
        if (successInvoke instanceof Result.Success) {
            return (List) successInvoke.getData();
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        orionExperienceViewModel._state.setValue(new UiState.Error(new OrionErrors.General(false, 1, null), ((Result.Failure) successInvoke).getException(), null, 4, null));
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean waitTimeReceiver$lambda$0(OrionExperienceViewModel orionExperienceViewModel, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        return orionExperienceViewModel._state.getValue() instanceof UiState.AttractionsRetrieved;
    }

    public final void closeSmartBanner() {
        this.bannerContainerState = this.defaultContainerState;
    }

    @NotNull
    public final OrionParkUiModel getCurrentPark() throws IllegalArgumentException {
        OrionParkUiModel orionParkUiModel = this.currentPark;
        if (orionParkUiModel != null) {
            return orionParkUiModel;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @NotNull
    public final Function0<Unit> getSimplifiedPlanningTask() {
        return this.simplifiedPlanningTask;
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    @NotNull
    public final m0<Boolean> getWaitTimeReceiver() {
        return this.waitTimeReceiver;
    }

    @NotNull
    public final f2 initFlow() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00831(null), 3, (Object) null);
    }

    @NotNull
    public final f2 loadParks(@Nullable OrionParkUiModel preferredPark) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00851(preferredPark, null), 3, (Object) null);
    }

    @NotNull
    public final f2 onAccessibleRefreshAvailability() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00861(null), 3, (Object) null);
    }

    public final void onParkSelected(@NotNull OrionParkUiModel parkUiModel) {
        Intrinsics.checkNotNullParameter(parkUiModel, "parkUiModel");
        this.orionExperienceAnalyticsHelper.trackStateParkSelected(parkUiModel.getParkId());
        loadAvailability$default(this, parkUiModel.getParkId(), null, 2, null);
    }

    @NotNull
    public final f2 onResume() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00871(null), 3, (Object) null);
    }

    @NotNull
    public final f2 refreshAvailability(boolean useCache) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00881(useCache, null), 3, (Object) null);
    }

    @NotNull
    public final f2 reloadAllDataForCurrentPark() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00891(null), 3, (Object) null);
    }

    public final void saveBookedModalNavigation(@NotNull OrionBookedExperienceModalActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.navigationEventForOnResume = new MAConsumeOnceEvent<>(result.getAction$orion_ui_release());
    }

    public final void trackActionPullToRefresh() {
        this.orionExperienceAnalyticsHelper.trackActionPullToRefresh();
    }
}
