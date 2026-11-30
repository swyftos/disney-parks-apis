package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.OrionGeniePlusEligibilityMapperHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainBannerNotPurchasedDisplayState;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLanePremierBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLanePurchasedBannerModifiableProduct;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.EntitlementType;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.JamModifiableGuests;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQRepository;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DynamicValue;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.EligibilityV2;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.Experience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceStandby;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceVirtualQueue;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusBannerDisplayV2;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusEligibility;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusNotPurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusPurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneNotPurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLanePremierBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLanePurchasedBannerModifiableProduct;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.OrderDetails;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.PricingInfo;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.RedeemableExperience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.VirtualQueueGroupingIdentifier;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000þ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 ¥\u00012\u00020\u0001:\n¦\u0001§\u0001¨\u0001©\u0001¥\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J´\u0001\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00122\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 2\b\u0010%\u001a\u0004\u0018\u00010$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0012H\u0082@¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\n\u0018\u00010-j\u0004\u0018\u0001`.*\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u0004\u0018\u000102*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020-01H\u0002¢\u0006\u0004\b3\u00104J#\u00108\u001a\u0002072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u00020:2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0004\b;\u0010<J'\u0010>\u001a\u00020=2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0012H\u0002¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\u0004\u0018\u00010!2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020@\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010E\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020D\u0018\u00010 *\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u0004\u0018\u00010G*\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\bH\u0010IJ\u0018\u0010K\u001a\u0004\u0018\u00010J*\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0004\bK\u0010<J\u0017\u0010M\u001a\u0004\u0018\u00010J*\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bM\u0010NJ%\u0010Q\u001a\u0004\u0018\u00010P*\u0004\u0018\u00010\u001e2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020!0\u0012H\u0002¢\u0006\u0004\bQ\u0010RJ\u001b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010T\u001a\u0004\u0018\u00010SH\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010Z\u001a\u00020Y2\b\u0010T\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0004\bZ\u0010[J\u0019\u0010^\u001a\u00020]2\b\u0010T\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b^\u0010_J\u001b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010T\u001a\u0004\u0018\u00010`H\u0002¢\u0006\u0004\bb\u0010cJ\u001b\u0010e\u001a\u0004\u0018\u00010d2\b\u0010T\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\be\u0010fJf\u0010j\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0\u00120(j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0\u0012`*2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00122&\u0010h\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00120g\"\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H\u0082@¢\u0006\u0004\bj\u0010kJ\u0019\u0010n\u001a\u00020!2\b\u0010m\u001a\u0004\u0018\u00010lH\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010q\u001a\u00020!2\b\u0010m\u001a\u0004\u0018\u00010pH\u0002¢\u0006\u0004\bq\u0010rJL\u0010u\u001a\b\u0012\u0004\u0012\u00020t0\u00122\u0010\u0010h\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\f\u0010s\u001a\b\u0012\u0004\u0012\u00020i0\u00122\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0082@¢\u0006\u0004\bu\u0010vJ\u001b\u0010z\u001a\u00020!*\u00020w2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0019\u0010}\u001a\u00020!2\b\u0010|\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u007f\u001a\u00020!2\b\u0010|\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b\u007f\u0010~J9\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00122\u0010\u0010h\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00122\f\u0010s\u001a\b\u0012\u0004\u0012\u00020i0\u0012H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J$\u0010\u0084\u0001\u001a\u0004\u0018\u00010!2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u0012H\u0082@¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\"\u0010\u0087\u0001\u001a\u00020!2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u0012H\u0082@¢\u0006\u0006\b\u0087\u0001\u0010\u0085\u0001J#\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u00122\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001e\u0010\u008b\u0001\u001a\u0004\u0018\u00010!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0005\b\u008b\u0001\u0010<J\u001e\u0010\u008d\u0001\u001a\u0004\u0018\u00010!2\u0007\u0010\u001b\u001a\u00030\u008c\u0001H\u0082@¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J-\u0010\u0092\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u00122\u0010\u0010\u0090\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008f\u0001\u0018\u00010\u0012H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001b\u0010\u0095\u0001\u001a\u00020!2\u0007\u0010\u0094\u0001\u001a\u00020iH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J-\u0010\u0099\u0001\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*2\b\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0086B¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009b\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u009c\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u009d\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u009e\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u009f\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010 \u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010¡\u0001R \u0010£\u0001\u001a\u000b ¢\u0001*\u0004\u0018\u00010w0w8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001¨\u0006ª\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper;", "", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "orionWaitTimeProvider", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper;", "orionGeniePlusEligibilityMapperHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepository;", "virtualQueueRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;", "orionVQCustomContentProvider", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;Landroid/content/Context;Lcom/disney/wdpro/analytics/o;)V", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience;", "preferredExperiences", "availableExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedExperience;", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "eligibility", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "bannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;", "bundleBannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;", "premierBannerDisplay", "", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;", "itineraryMap", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;", "flexSelectionNavigationState", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData;", "purchasePlanData", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "createOrionExperiences", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/GeniePlusEligibilityServiceResponse;", "toGeniePlusEligibilityServiceResponse", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$LocalDateWithEligibility;", "toLocalDateWithEligibility", "(Ljava/util/Map$Entry;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$LocalDateWithEligibility;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "pricingInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "mapBannerDisplay", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "mapBundleBannerDisplay", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "mapPremierBundleBannerDisplay", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DynamicValue;", "dynamicData", "getBannerDisplayTime", "(Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "toTipboardDynamicValue", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "toGeniePlusBannerState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "toBundleBannerState", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay;", "toNotPurchasedBundleBannerDisplay", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "domainPurchasePlanFeatures", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "toPremierBundleBannerState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$ExternalBenefits;", "state", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "mapDomainExternalBenefits", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$ExternalBenefits;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;", "mapDomainBannerPurchasedDisplayState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay$BannerNotPurchasedDisplayState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainBannerNotPurchasedDisplayState;", "mapDomainBannerNotPurchasedDisplayState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay$BannerNotPurchasedDisplayState;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainBannerNotPurchasedDisplayState;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "mapDomainBundleStackDisplayState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "mapFlexSelectionNavigationState", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "", "experiences", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getFacilities", "(Ljava/util/List;[Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;", "facilityType", "getDatabaseId", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedExperience$Type;", "getDatabaseIdForClosedExperience", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedExperience$Type;)Ljava/lang/String;", "facilityList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "mapExperienceToOrionExperience", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/format/DateTimeFormatter;", "Ljava/time/temporal/TemporalAccessor;", "temporal", "formatUpperAmPm", "(Ljava/time/format/DateTimeFormatter;Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;", "plans", "getBookedEaDisplayNextAvailableTime", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;)Ljava/lang/String;", "getBookedFlexDisplayNextAvailableTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "mapClosedExperienceToOrionExperience", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "facilityIdList", "fetchFacilityName", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dbId", "fetchFacilityList", "facilityId", "getFacilityIdList", "(Ljava/lang/String;)Ljava/util/List;", "getBannerFacilityName", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay;", "getBannerHalfStackFacilityName", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainOrder;", "getOrderList", "(Ljava/util/List;)Ljava/util/List;", "facility", "fetchFacility", "(Lcom/disney/wdpro/ma/support/facility/model/MAFacility;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$AvailabilityResponseData;", "input", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$AvailabilityResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/o;", "kotlin.jvm.PlatformType", "timeFormatter", "Ljava/time/format/DateTimeFormatter;", "Companion", "AvailabilityResponseData", "LocalDateWithEligibility", "HasAStringValue", "DynamicValueDomain", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperienceAvailabilityResponseToOrionExperienceMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperienceAvailabilityResponseToOrionExperienceMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,943:1\n136#2,9:944\n216#2:953\n217#2:955\n145#2:956\n1#3:954\n1#3:971\n1#3:1019\n1#3:1044\n1#3:1057\n1#3:1076\n1#3:1079\n1#3:1094\n1#3:1103\n1#3:1114\n1#3:1130\n1#3:1143\n1#3:1170\n2423#4,14:957\n774#4:972\n865#4,2:973\n1374#4:975\n1460#4,2:976\n1374#4:978\n1460#4,2:979\n1563#4:981\n1634#4,3:982\n1462#4,3:985\n1462#4,3:988\n1252#4,4:993\n1563#4:997\n1634#4,3:998\n1563#4:1001\n1634#4,2:1002\n1563#4:1004\n1634#4,3:1005\n1636#4:1008\n1617#4,9:1009\n1869#4:1018\n1870#4:1020\n1626#4:1021\n1563#4:1022\n1634#4,2:1023\n1563#4:1025\n1634#4,3:1026\n1636#4:1029\n1563#4:1030\n1634#4,3:1031\n1617#4,9:1034\n1869#4:1043\n1870#4:1045\n1626#4:1046\n1617#4,9:1047\n1869#4:1056\n1870#4:1058\n1626#4:1059\n1563#4:1060\n1634#4,3:1061\n1617#4,9:1064\n1869#4:1073\n295#4,2:1074\n295#4,2:1077\n1870#4:1080\n1626#4:1081\n1617#4,9:1082\n1869#4:1091\n295#4,2:1092\n1870#4:1095\n1626#4:1096\n1563#4:1098\n1634#4,3:1099\n1617#4,9:1104\n1869#4:1113\n1870#4:1115\n1626#4:1116\n774#4:1117\n865#4,2:1118\n1617#4,9:1120\n1869#4:1129\n1870#4:1131\n1626#4:1132\n1617#4,9:1133\n1869#4:1142\n1870#4:1144\n1626#4:1145\n1374#4:1146\n1460#4,2:1147\n1617#4,9:1149\n1869#4:1158\n774#4:1159\n865#4,2:1160\n1563#4:1162\n1634#4,3:1163\n1563#4:1166\n1634#4,3:1167\n1870#4:1171\n1626#4:1172\n1462#4,3:1173\n463#5:991\n413#5:992\n62#6:1097\n63#6:1102\n*S KotlinDebug\n*F\n+ 1 ExperienceAvailabilityResponseToOrionExperienceMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper\n*L\n204#1:944,9\n204#1:953\n204#1:955\n204#1:956\n204#1:954\n369#1:1019\n489#1:1044\n494#1:1057\n520#1:1079\n810#1:1094\n885#1:1114\n894#1:1130\n895#1:1143\n901#1:1170\n205#1:957,14\n244#1:972\n244#1:973,2\n245#1:975\n245#1:976,2\n246#1:978\n246#1:979,2\n247#1:981\n247#1:982,3\n246#1:985,3\n245#1:988,3\n269#1:993,4\n350#1:997\n350#1:998,3\n357#1:1001\n357#1:1002,2\n359#1:1004\n359#1:1005,3\n357#1:1008\n369#1:1009,9\n369#1:1018\n369#1:1020\n369#1:1021\n372#1:1022\n372#1:1023,2\n376#1:1025\n376#1:1026,3\n372#1:1029\n414#1:1030\n414#1:1031,3\n489#1:1034,9\n489#1:1043\n489#1:1045\n489#1:1046\n494#1:1047,9\n494#1:1056\n494#1:1058\n494#1:1059\n519#1:1060\n519#1:1061,3\n520#1:1064,9\n520#1:1073\n523#1:1074,2\n743#1:1077,2\n520#1:1080\n520#1:1081\n810#1:1082,9\n810#1:1091\n814#1:1092,2\n810#1:1095\n810#1:1096\n850#1:1098\n850#1:1099,3\n885#1:1104,9\n885#1:1113\n885#1:1115\n885#1:1116\n893#1:1117\n893#1:1118,2\n894#1:1120,9\n894#1:1129\n894#1:1131\n894#1:1132\n895#1:1133,9\n895#1:1142\n895#1:1144\n895#1:1145\n900#1:1146\n900#1:1147,2\n901#1:1149,9\n901#1:1158\n902#1:1159\n902#1:1160,2\n907#1:1162\n907#1:1163,3\n908#1:1166\n908#1:1167,3\n901#1:1171\n901#1:1172\n900#1:1173,3\n269#1:991\n269#1:992\n849#1:1097\n849#1:1102\n*E\n"})
public final class ExperienceAvailabilityResponseToOrionExperienceMapper {

    @NotNull
    private static final String ATTRACTION = ";entityType=Attraction";

    @NotNull
    private static final String BANNER_DISPLAY_TIME_KEY = "BANNER_DISPLAY_TIME";

    @NotNull
    private static final String ENTERTAINMENT = ";entityType=Entertainment";

    @NotNull
    private static final String VQ_GROUP_NAME_TEMPLATE = "{groupName}";

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionGeniePlusEligibilityMapperHelper orionGeniePlusEligibilityMapperHelper;

    @NotNull
    private final OrionVQCustomContentProvider orionVQCustomContentProvider;

    @NotNull
    private final OrionWaitTimeProvider orionWaitTimeProvider;
    private final DateTimeFormatter timeFormatter;

    @NotNull
    private final OrionVQRepository virtualQueueRepository;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$AvailabilityResponseData;", "", "experienceResponse", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "plansMap", "", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;", "purchasePlanData", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;Ljava/util/Map;Ljava/util/List;)V", "getExperienceResponse", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "getPlansMap", "()Ljava/util/Map;", "getPurchasePlanData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AvailabilityResponseData {

        @NotNull
        private final TipboardExperiencesResponse experienceResponse;

        @NotNull
        private final Map<String, MAItinerary.MAPlans> plansMap;

        @NotNull
        private final List<MAPlanDataContent.MAEntitlementsData> purchasePlanData;

        public AvailabilityResponseData(@NotNull TipboardExperiencesResponse tipboardExperiencesResponse, @NotNull Map<String, MAItinerary.MAPlans> map, @NotNull List<MAPlanDataContent.MAEntitlementsData> list) {
            Intrinsics.checkNotNullParameter(tipboardExperiencesResponse, "experienceResponse");
            Intrinsics.checkNotNullParameter(map, "plansMap");
            Intrinsics.checkNotNullParameter(list, "purchasePlanData");
            this.experienceResponse = tipboardExperiencesResponse;
            this.plansMap = map;
            this.purchasePlanData = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AvailabilityResponseData copy$default(AvailabilityResponseData availabilityResponseData, TipboardExperiencesResponse tipboardExperiencesResponse, Map map, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                tipboardExperiencesResponse = availabilityResponseData.experienceResponse;
            }
            if ((i & 2) != 0) {
                map = availabilityResponseData.plansMap;
            }
            if ((i & 4) != 0) {
                list = availabilityResponseData.purchasePlanData;
            }
            return availabilityResponseData.copy(tipboardExperiencesResponse, map, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipboardExperiencesResponse getExperienceResponse() {
            return this.experienceResponse;
        }

        @NotNull
        public final Map<String, MAItinerary.MAPlans> component2() {
            return this.plansMap;
        }

        @NotNull
        public final List<MAPlanDataContent.MAEntitlementsData> component3() {
            return this.purchasePlanData;
        }

        @NotNull
        public final AvailabilityResponseData copy(@NotNull TipboardExperiencesResponse experienceResponse, @NotNull Map<String, MAItinerary.MAPlans> plansMap, @NotNull List<MAPlanDataContent.MAEntitlementsData> purchasePlanData) {
            Intrinsics.checkNotNullParameter(experienceResponse, "experienceResponse");
            Intrinsics.checkNotNullParameter(plansMap, "plansMap");
            Intrinsics.checkNotNullParameter(purchasePlanData, "purchasePlanData");
            return new AvailabilityResponseData(experienceResponse, plansMap, purchasePlanData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailabilityResponseData)) {
                return false;
            }
            AvailabilityResponseData availabilityResponseData = (AvailabilityResponseData) other;
            return Intrinsics.areEqual(this.experienceResponse, availabilityResponseData.experienceResponse) && Intrinsics.areEqual(this.plansMap, availabilityResponseData.plansMap) && Intrinsics.areEqual(this.purchasePlanData, availabilityResponseData.purchasePlanData);
        }

        @NotNull
        public final TipboardExperiencesResponse getExperienceResponse() {
            return this.experienceResponse;
        }

        @NotNull
        public final Map<String, MAItinerary.MAPlans> getPlansMap() {
            return this.plansMap;
        }

        @NotNull
        public final List<MAPlanDataContent.MAEntitlementsData> getPurchasePlanData() {
            return this.purchasePlanData;
        }

        public int hashCode() {
            return (((this.experienceResponse.hashCode() * 31) + this.plansMap.hashCode()) * 31) + this.purchasePlanData.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailabilityResponseData(experienceResponse=" + this.experienceResponse + ", plansMap=" + this.plansMap + ", purchasePlanData=" + this.purchasePlanData + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "", "Client", "Data", "DateTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$Client;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$Data;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$DateTime;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DynamicValueDomain {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\u0004H\u0016J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$Client;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$HasAStringValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getValueString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Client implements DynamicValueDomain, HasAStringValue {

            @NotNull
            private final String value;

            public Client(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this.value = str;
            }

            public static /* synthetic */ Client copy$default(Client client, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = client.value;
                }
                return client.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Client copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new Client(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Client) && Intrinsics.areEqual(this.value, ((Client) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.HasAStringValue
            @NotNull
            public String getValueString() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "Client(value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\u0004H\u0016J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$Data;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$HasAStringValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getValueString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Data implements DynamicValueDomain, HasAStringValue {

            @NotNull
            private final String value;

            public Data(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this.value = str;
            }

            public static /* synthetic */ Data copy$default(Data data, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = data.value;
                }
                return data.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Data copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new Data(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Data) && Intrinsics.areEqual(this.value, ((Data) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.HasAStringValue
            @NotNull
            public String getValueString() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "Data(value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain$DateTime;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$HasAStringValue;", "value", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/time/LocalDateTime;)V", "getValue", "()Ljava/time/LocalDateTime;", "getValueString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DateTime implements DynamicValueDomain, HasAStringValue {

            @NotNull
            private final LocalDateTime value;

            public DateTime(@NotNull LocalDateTime localDateTime) {
                Intrinsics.checkNotNullParameter(localDateTime, "value");
                this.value = localDateTime;
            }

            public static /* synthetic */ DateTime copy$default(DateTime dateTime, LocalDateTime localDateTime, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDateTime = dateTime.value;
                }
                return dateTime.copy(localDateTime);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDateTime getValue() {
                return this.value;
            }

            @NotNull
            public final DateTime copy(@NotNull LocalDateTime value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new DateTime(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DateTime) && Intrinsics.areEqual(this.value, ((DateTime) other).value);
            }

            @NotNull
            public final LocalDateTime getValue() {
                return this.value;
            }

            @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.HasAStringValue
            @NotNull
            public String getValueString() {
                String str = this.value.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "DateTime(value=" + this.value + ")";
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$HasAStringValue;", "", "getValueString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface HasAStringValue {
        @NotNull
        String getValueString();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$LocalDateWithEligibility;", "", "date", "Ljava/time/LocalDate;", "eligibilityServiceResponse", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/GeniePlusEligibilityServiceResponse;", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;)V", "getDate", "()Ljava/time/LocalDate;", "getEligibilityServiceResponse", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class LocalDateWithEligibility {

        @NotNull
        private final LocalDate date;

        @Nullable
        private final GeniePlusEligibility eligibilityServiceResponse;

        public LocalDateWithEligibility(@NotNull LocalDate localDate, @Nullable GeniePlusEligibility geniePlusEligibility) {
            Intrinsics.checkNotNullParameter(localDate, "date");
            this.date = localDate;
            this.eligibilityServiceResponse = geniePlusEligibility;
        }

        public static /* synthetic */ LocalDateWithEligibility copy$default(LocalDateWithEligibility localDateWithEligibility, LocalDate localDate, GeniePlusEligibility geniePlusEligibility, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = localDateWithEligibility.date;
            }
            if ((i & 2) != 0) {
                geniePlusEligibility = localDateWithEligibility.eligibilityServiceResponse;
            }
            return localDateWithEligibility.copy(localDate, geniePlusEligibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GeniePlusEligibility getEligibilityServiceResponse() {
            return this.eligibilityServiceResponse;
        }

        @NotNull
        public final LocalDateWithEligibility copy(@NotNull LocalDate date, @Nullable GeniePlusEligibility eligibilityServiceResponse) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new LocalDateWithEligibility(date, eligibilityServiceResponse);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalDateWithEligibility)) {
                return false;
            }
            LocalDateWithEligibility localDateWithEligibility = (LocalDateWithEligibility) other;
            return Intrinsics.areEqual(this.date, localDateWithEligibility.date) && Intrinsics.areEqual(this.eligibilityServiceResponse, localDateWithEligibility.eligibilityServiceResponse);
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final GeniePlusEligibility getEligibilityServiceResponse() {
            return this.eligibilityServiceResponse;
        }

        public int hashCode() {
            int iHashCode = this.date.hashCode() * 31;
            GeniePlusEligibility geniePlusEligibility = this.eligibilityServiceResponse;
            return iHashCode + (geniePlusEligibility == null ? 0 : geniePlusEligibility.hashCode());
        }

        @NotNull
        public String toString() {
            return "LocalDateWithEligibility(date=" + this.date + ", eligibilityServiceResponse=" + this.eligibilityServiceResponse + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[LightningLanePurchasedBannerDisplay.ExternalBenefits.values().length];
            try {
                iArr[LightningLanePurchasedBannerDisplay.ExternalBenefits.PHOTO_PASS_LENSES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.ExternalBenefits.AUDIO_TALES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LightningLanePurchasedBannerDisplay.BannerPurchasedDisplayState.values().length];
            try {
                iArr2[LightningLanePurchasedBannerDisplay.BannerPurchasedDisplayState.BOOK_LL_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LightningLanePurchasedBannerDisplay.BannerPurchasedDisplayState.BOOK_LL_AFTER_REDEEMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LightningLanePurchasedBannerDisplay.BannerPurchasedDisplayState.NOT_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[LightningLaneNotPurchasedBannerDisplay.BannerNotPurchasedDisplayState.values().length];
            try {
                iArr3[LightningLaneNotPurchasedBannerDisplay.BannerNotPurchasedDisplayState.PURCHASE_LL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[LightningLaneNotPurchasedBannerDisplay.BannerNotPurchasedDisplayState.NOT_AVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[LightningLaneBundleDisplay.BundleStackDisplayState.values().length];
            try {
                iArr4[LightningLaneBundleDisplay.BundleStackDisplayState.BOOK_LL_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[LightningLaneBundleDisplay.BundleStackDisplayState.BOOK_LL_AFTER_REDEEMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[LightningLaneBundleDisplay.BundleStackDisplayState.NOT_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[TipboardExperiencesResponse.FlexSelectionNavigation.values().length];
            try {
                iArr5[TipboardExperiencesResponse.FlexSelectionNavigation.LEGACY_FLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr5[TipboardExperiencesResponse.FlexSelectionNavigation.PAM_PURCHASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[TipboardExperiencesResponse.FlexSelectionNavigation.PAM_BOOKING.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[Experience.Type.values().length];
            try {
                iArr6[Experience.Type.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr6[Experience.Type.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[ClosedExperience.Type.values().length];
            try {
                iArr7[ClosedExperience.Type.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr7[ClosedExperience.Type.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[ExperienceStandby.UnavailableReason.values().length];
            try {
                iArr8[ExperienceStandby.UnavailableReason.NOT_STANDBY_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr8[ExperienceStandby.UnavailableReason.TEMPORARILY_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr8[ExperienceStandby.UnavailableReason.NO_MORE_SHOWS.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr8[ExperienceStandby.UnavailableReason.INVALID_FACILITY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr8[ExperienceStandby.UnavailableReason.NO_OPERATING_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[ExperienceVirtualQueue.UnavailableReason.values().length];
            try {
                iArr9[ExperienceVirtualQueue.UnavailableReason.NOT_VQ_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr9[ExperienceVirtualQueue.UnavailableReason.DISTRIBUTION_ENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[VirtualQueueGroupingIdentifier.Type.values().length];
            try {
                iArr10[VirtualQueueGroupingIdentifier.Type.MULTIPLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$9 = iArr10;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$createOrionExperiences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {155, 157, 162, 173}, m = "createOrionExperiences", n = {"preferredExperiences", "availableExperiences", "closedExperiences", "eligibility", "bannerDisplay", "bundleBannerDisplay", "premierBannerDisplay", "itineraryMap", "flexSelectionNavigationState", "purchasePlanData", "preferredExperiences", "availableExperiences", "closedExperiences", "eligibility", "bannerDisplay", "bundleBannerDisplay", "premierBannerDisplay", "itineraryMap", "flexSelectionNavigationState", "purchasePlanData", "facilitiesResult", "preferredExperiences", "availableExperiences", "closedExperiences", "eligibility", "bannerDisplay", "bundleBannerDisplay", "premierBannerDisplay", "itineraryMap", "flexSelectionNavigationState", "purchasePlanData", "facilitiesResult", "preferred", "preferredExperiences", "availableExperiences", "closedExperiences", "eligibility", "bannerDisplay", "bundleBannerDisplay", "premierBannerDisplay", "itineraryMap", "flexSelectionNavigationState", "purchasePlanData", "facilitiesResult", "preferred", "available", "closed", "eligibilityServiceResponse", "geniePlusPurchaseEligibility", "orionGeniePlusBannerDisplay"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.createOrionExperiences(null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$fetchFacilityList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0}, l = {849}, m = "fetchFacilityList", n = {"dbId"}, s = {"L$0"}, v = 1)
    static final class C01371 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01371(Continuation<? super C01371> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.fetchFacilityList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$fetchFacilityName$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0}, l = {839}, m = "fetchFacilityName", n = {"facilityIdList"}, s = {"L$0"}, v = 1)
    static final class C01381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01381(Continuation<? super C01381> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.fetchFacilityName(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$fetchFacilityName$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$fetchFacilityName$2", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {}, l = {840}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ List<String> $facilityIdList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$facilityIdList = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.new AnonymousClass2(this.$facilityIdList, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper = ExperienceAvailabilityResponseToOrionExperienceMapper.this;
            List<String> list = this.$facilityIdList;
            this.label = 1;
            Object objFetchFacilityList = experienceAvailabilityResponseToOrionExperienceMapper.fetchFacilityList(list, this);
            return objFetchFacilityList == coroutine_suspended ? coroutine_suspended : objFetchFacilityList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$mapBundleBannerDisplay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0}, l = {235}, m = "mapBundleBannerDisplay", n = {"bannerDisplay"}, s = {"L$0"}, v = 1)
    static final class C01391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01391(Continuation<? super C01391> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.mapBundleBannerDisplay(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {581, 604}, m = "mapExperienceToOrionExperience", n = {"experiences", "facilityList", "itineraryMap", "waitTimeMap", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "experience", "facility", "id", "height", "imageUrl", "standBy", "vq", "itineraryItem", "unavailableReason", "vqItem", "completionDeepLink", "oneSourceParkId", "groupingIdentifier", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$2", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$2$virtualQueue$1", "experiences", "facilityList", "itineraryMap", "waitTimeMap", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "experience", "facility", "id", "height", "imageUrl", "standBy", "vq", "itineraryItem", "unavailableReason", "vqItem", "completionDeepLink", "oneSourceParkId", "deeplink", "it", "groupingIdentifier", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$2", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$2$virtualQueue$1", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$mapExperienceToOrionExperience$2$virtualQueue$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"}, v = 1)
    static final class C01401 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$27;
        Object L$28;
        Object L$29;
        Object L$3;
        Object L$30;
        Object L$31;
        Object L$32;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C01401(Continuation<? super C01401> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.mapExperienceToOrionExperience(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper", f = "ExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {356, 362, 365}, m = "toBundleBannerState", n = {"$this$toBundleBannerState", "purchaseBanner", "purchasedBanner", "bannerNextRedeemableExperiences", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$2", "$this$toBundleBannerState", "purchaseBanner", "purchasedBanner", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "lightningLaneBundleDisplay", "bannerNextRedeemableExperiences", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$2$1", "$this$toBundleBannerState", "purchaseBanner", "purchasedBanner", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "lightningLaneBundleDisplay", "bannerNextRedeemableExperiences", "$i$a$-let-ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-ExperienceAvailabilityResponseToOrionExperienceMapper$toBundleBannerState$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class C01411 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C01411(Continuation<? super C01411> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExperienceAvailabilityResponseToOrionExperienceMapper.this.toBundleBannerState(null, this);
        }
    }

    @Inject
    public ExperienceAvailabilityResponseToOrionExperienceMapper(@NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionWaitTimeProvider orionWaitTimeProvider, @NotNull OrionGeniePlusEligibilityMapperHelper orionGeniePlusEligibilityMapperHelper, @NotNull OrionVQRepository orionVQRepository, @NotNull OrionVQCustomContentProvider orionVQCustomContentProvider, @NotNull Context context, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionWaitTimeProvider, "orionWaitTimeProvider");
        Intrinsics.checkNotNullParameter(orionGeniePlusEligibilityMapperHelper, "orionGeniePlusEligibilityMapperHelper");
        Intrinsics.checkNotNullParameter(orionVQRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(orionVQCustomContentProvider, "orionVQCustomContentProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.facilityRepository = mAFacilityRepository;
        this.orionWaitTimeProvider = orionWaitTimeProvider;
        this.orionGeniePlusEligibilityMapperHelper = orionGeniePlusEligibilityMapperHelper;
        this.virtualQueueRepository = orionVQRepository;
        this.orionVQCustomContentProvider = orionVQCustomContentProvider;
        this.context = context;
        this.crashHelper = oVar;
        this.timeFormatter = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0207  */
    /* JADX WARN: Code duplicated, block: B:38:0x0212  */
    /* JADX WARN: Code duplicated, block: B:41:0x021f  */
    /* JADX WARN: Code duplicated, block: B:45:0x027d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object createOrionExperiences(List<Experience> list, List<Experience> list2, List<ClosedExperience> list3, EligibilityV2 eligibilityV2, GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, LightningLaneBannerDisplay lightningLaneBannerDisplay, LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay, Map<String, MAItinerary.MAPlans> map, TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation, List<MAPlanDataContent.MAEntitlementsData> list4, Continuation<? super Result<OrionExperiences>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        EligibilityV2 eligibilityV3;
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV3;
        LightningLaneBannerDisplay lightningLaneBannerDisplay2;
        List<MAPlanDataContent.MAEntitlementsData> list5;
        List<Experience> list6;
        LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay2;
        List<ClosedExperience> list7;
        Map<String, MAItinerary.MAPlans> map2;
        List<Experience> list8;
        TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation2;
        LightningLaneBannerDisplay lightningLaneBannerDisplay3;
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV4;
        List<Experience> list9;
        List<Experience> list10;
        List<ClosedExperience> list11;
        EligibilityV2 eligibilityV4;
        Map<String, MAItinerary.MAPlans> map3;
        TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation3;
        Result result;
        List list12;
        List<Experience> list13;
        Object objMapExperienceToOrionExperience;
        LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay3;
        Map<String, MAItinerary.MAPlans> map4;
        List list14;
        List<Experience> list15;
        List list16;
        List<OrionClosedFacility> listMapClosedExperienceToOrionExperience;
        GeniePlusEligibility geniePlusEligibilityServiceResponse;
        com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility geniePlusEligibilityMapGeniePlusPurchaseEligibility;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2MapBannerDisplay;
        Object objMapBundleBannerDisplay;
        List<OrionClosedFacility> list17;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2;
        com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility geniePlusEligibility;
        List<MAPlanDataContent.MAEntitlementsData> list18;
        TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation4;
        List list19;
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
        Object facilities = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(facilities);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = list2;
            anonymousClass1.L$2 = list3;
            eligibilityV3 = eligibilityV2;
            anonymousClass1.L$3 = eligibilityV3;
            geniePlusBannerDisplayV3 = geniePlusBannerDisplayV2;
            anonymousClass1.L$4 = geniePlusBannerDisplayV3;
            lightningLaneBannerDisplay2 = lightningLaneBannerDisplay;
            anonymousClass1.L$5 = lightningLaneBannerDisplay2;
            anonymousClass1.L$6 = lightningLanePremierBannerDisplay;
            anonymousClass1.L$7 = map;
            anonymousClass1.L$8 = flexSelectionNavigation;
            list5 = list4;
            anonymousClass1.L$9 = list5;
            anonymousClass1.label = 1;
            facilities = getFacilities(list3, new List[]{list, list2}, anonymousClass1);
            if (facilities != coroutine_suspended) {
                list6 = list;
                lightningLanePremierBannerDisplay2 = lightningLanePremierBannerDisplay;
                list7 = list3;
                map2 = map;
                list8 = list2;
                flexSelectionNavigation2 = flexSelectionNavigation;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            List<MAPlanDataContent.MAEntitlementsData> list20 = (List) anonymousClass1.L$9;
            flexSelectionNavigation2 = (TipboardExperiencesResponse.FlexSelectionNavigation) anonymousClass1.L$8;
            map2 = (Map) anonymousClass1.L$7;
            LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay4 = (LightningLanePremierBannerDisplay) anonymousClass1.L$6;
            LightningLaneBannerDisplay lightningLaneBannerDisplay4 = (LightningLaneBannerDisplay) anonymousClass1.L$5;
            GeniePlusBannerDisplayV2 geniePlusBannerDisplayV5 = (GeniePlusBannerDisplayV2) anonymousClass1.L$4;
            EligibilityV2 eligibilityV5 = (EligibilityV2) anonymousClass1.L$3;
            list7 = (List) anonymousClass1.L$2;
            list8 = (List) anonymousClass1.L$1;
            list6 = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(facilities);
            list5 = list20;
            lightningLanePremierBannerDisplay2 = lightningLanePremierBannerDisplay4;
            eligibilityV3 = eligibilityV5;
            lightningLaneBannerDisplay2 = lightningLaneBannerDisplay4;
            geniePlusBannerDisplayV3 = geniePlusBannerDisplayV5;
        } else {
            if (i2 == 2) {
                Result result2 = (Result) anonymousClass1.L$10;
                List<MAPlanDataContent.MAEntitlementsData> list21 = (List) anonymousClass1.L$9;
                flexSelectionNavigation3 = (TipboardExperiencesResponse.FlexSelectionNavigation) anonymousClass1.L$8;
                map3 = (Map) anonymousClass1.L$7;
                LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay5 = (LightningLanePremierBannerDisplay) anonymousClass1.L$6;
                LightningLaneBannerDisplay lightningLaneBannerDisplay5 = (LightningLaneBannerDisplay) anonymousClass1.L$5;
                GeniePlusBannerDisplayV2 geniePlusBannerDisplayV6 = (GeniePlusBannerDisplayV2) anonymousClass1.L$4;
                EligibilityV2 eligibilityV6 = (EligibilityV2) anonymousClass1.L$3;
                List<ClosedExperience> list22 = (List) anonymousClass1.L$2;
                List<Experience> list23 = (List) anonymousClass1.L$1;
                List<Experience> list24 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(facilities);
                list5 = list21;
                result = result2;
                lightningLanePremierBannerDisplay2 = lightningLanePremierBannerDisplay5;
                list9 = list24;
                list10 = list23;
                list11 = list22;
                eligibilityV4 = eligibilityV6;
                geniePlusBannerDisplayV4 = geniePlusBannerDisplayV6;
                lightningLaneBannerDisplay3 = lightningLaneBannerDisplay5;
                list12 = (List) facilities;
                List<? extends MAFacility> list25 = (List) ((Result.Success) result).getData();
                list13 = list9;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list13);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list10);
                anonymousClass1.L$2 = list11;
                anonymousClass1.L$3 = eligibilityV4;
                anonymousClass1.L$4 = geniePlusBannerDisplayV4;
                anonymousClass1.L$5 = lightningLaneBannerDisplay3;
                anonymousClass1.L$6 = lightningLanePremierBannerDisplay2;
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(map3);
                anonymousClass1.L$8 = flexSelectionNavigation3;
                anonymousClass1.L$9 = list5;
                anonymousClass1.L$10 = result;
                anonymousClass1.L$11 = list12;
                anonymousClass1.label = 3;
                objMapExperienceToOrionExperience = mapExperienceToOrionExperience(list10, list25, map3, anonymousClass1);
                if (objMapExperienceToOrionExperience != coroutine_suspended) {
                    lightningLanePremierBannerDisplay3 = lightningLanePremierBannerDisplay2;
                    map4 = map3;
                    list14 = list12;
                    facilities = objMapExperienceToOrionExperience;
                    list15 = list13;
                    list16 = (List) facilities;
                    Map<String, MAItinerary.MAPlans> map5 = map4;
                    listMapClosedExperienceToOrionExperience = mapClosedExperienceToOrionExperience(list11, (List) ((Result.Success) result).getData());
                    if (eligibilityV4 != null) {
                        geniePlusEligibilityServiceResponse = toGeniePlusEligibilityServiceResponse(eligibilityV4);
                    } else {
                        geniePlusEligibilityServiceResponse = null;
                    }
                    List<Experience> list26 = list15;
                    geniePlusEligibilityMapGeniePlusPurchaseEligibility = this.orionGeniePlusEligibilityMapperHelper.mapGeniePlusPurchaseEligibility(geniePlusEligibilityServiceResponse);
                    GeniePlusEligibility geniePlusEligibility2 = geniePlusEligibilityServiceResponse;
                    geniePlusBannerDisplayDomainV2MapBannerDisplay = mapBannerDisplay(geniePlusBannerDisplayV4, geniePlusEligibilityServiceResponse != null ? geniePlusEligibilityServiceResponse.getGeniePlusPricingInfo() : null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list26);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list10);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(eligibilityV4);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(geniePlusBannerDisplayV4);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(lightningLaneBannerDisplay3);
                    anonymousClass1.L$6 = lightningLanePremierBannerDisplay3;
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(map5);
                    anonymousClass1.L$8 = flexSelectionNavigation3;
                    anonymousClass1.L$9 = list5;
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(result);
                    anonymousClass1.L$11 = list14;
                    anonymousClass1.L$12 = list16;
                    anonymousClass1.L$13 = listMapClosedExperienceToOrionExperience;
                    anonymousClass1.L$14 = SpillingKt.nullOutSpilledVariable(geniePlusEligibility2);
                    anonymousClass1.L$15 = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                    anonymousClass1.L$16 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                    anonymousClass1.label = 4;
                    objMapBundleBannerDisplay = mapBundleBannerDisplay(lightningLaneBannerDisplay3, anonymousClass1);
                    if (objMapBundleBannerDisplay != coroutine_suspended) {
                        TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation5 = flexSelectionNavigation3;
                        list17 = listMapClosedExperienceToOrionExperience;
                        geniePlusBannerDisplayDomainV2 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                        geniePlusEligibility = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                        list18 = list5;
                        flexSelectionNavigation4 = flexSelectionNavigation5;
                        list19 = list16;
                        facilities = objMapBundleBannerDisplay;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                List list27 = (List) anonymousClass1.L$11;
                result = (Result) anonymousClass1.L$10;
                List<MAPlanDataContent.MAEntitlementsData> list28 = (List) anonymousClass1.L$9;
                TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation6 = (TipboardExperiencesResponse.FlexSelectionNavigation) anonymousClass1.L$8;
                Map<String, MAItinerary.MAPlans> map6 = (Map) anonymousClass1.L$7;
                lightningLanePremierBannerDisplay3 = (LightningLanePremierBannerDisplay) anonymousClass1.L$6;
                lightningLaneBannerDisplay3 = (LightningLaneBannerDisplay) anonymousClass1.L$5;
                geniePlusBannerDisplayV4 = (GeniePlusBannerDisplayV2) anonymousClass1.L$4;
                eligibilityV4 = (EligibilityV2) anonymousClass1.L$3;
                list11 = (List) anonymousClass1.L$2;
                list10 = (List) anonymousClass1.L$1;
                list15 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(facilities);
                list14 = list27;
                map4 = map6;
                list5 = list28;
                flexSelectionNavigation3 = flexSelectionNavigation6;
                list16 = (List) facilities;
                Map<String, MAItinerary.MAPlans> map7 = map4;
                listMapClosedExperienceToOrionExperience = mapClosedExperienceToOrionExperience(list11, (List) ((Result.Success) result).getData());
                if (eligibilityV4 != null) {
                    geniePlusEligibilityServiceResponse = toGeniePlusEligibilityServiceResponse(eligibilityV4);
                } else {
                    geniePlusEligibilityServiceResponse = null;
                }
                List<Experience> list29 = list15;
                geniePlusEligibilityMapGeniePlusPurchaseEligibility = this.orionGeniePlusEligibilityMapperHelper.mapGeniePlusPurchaseEligibility(geniePlusEligibilityServiceResponse);
                GeniePlusEligibility geniePlusEligibility3 = geniePlusEligibilityServiceResponse;
                geniePlusBannerDisplayDomainV2MapBannerDisplay = mapBannerDisplay(geniePlusBannerDisplayV4, geniePlusEligibilityServiceResponse != null ? geniePlusEligibilityServiceResponse.getGeniePlusPricingInfo() : null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list29);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list10);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(eligibilityV4);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(geniePlusBannerDisplayV4);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(lightningLaneBannerDisplay3);
                anonymousClass1.L$6 = lightningLanePremierBannerDisplay3;
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(map7);
                anonymousClass1.L$8 = flexSelectionNavigation3;
                anonymousClass1.L$9 = list5;
                anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(result);
                anonymousClass1.L$11 = list14;
                anonymousClass1.L$12 = list16;
                anonymousClass1.L$13 = listMapClosedExperienceToOrionExperience;
                anonymousClass1.L$14 = SpillingKt.nullOutSpilledVariable(geniePlusEligibility3);
                anonymousClass1.L$15 = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                anonymousClass1.L$16 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                anonymousClass1.label = 4;
                objMapBundleBannerDisplay = mapBundleBannerDisplay(lightningLaneBannerDisplay3, anonymousClass1);
                if (objMapBundleBannerDisplay != coroutine_suspended) {
                    TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation7 = flexSelectionNavigation3;
                    list17 = listMapClosedExperienceToOrionExperience;
                    geniePlusBannerDisplayDomainV2 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                    geniePlusEligibility = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                    list18 = list5;
                    flexSelectionNavigation4 = flexSelectionNavigation7;
                    list19 = list16;
                    facilities = objMapBundleBannerDisplay;
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            geniePlusBannerDisplayDomainV2 = (GeniePlusBannerDisplayDomainV2) anonymousClass1.L$16;
            geniePlusEligibility = (com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility) anonymousClass1.L$15;
            list17 = (List) anonymousClass1.L$13;
            list19 = (List) anonymousClass1.L$12;
            list14 = (List) anonymousClass1.L$11;
            list18 = (List) anonymousClass1.L$9;
            flexSelectionNavigation4 = (TipboardExperiencesResponse.FlexSelectionNavigation) anonymousClass1.L$8;
            lightningLanePremierBannerDisplay3 = (LightningLanePremierBannerDisplay) anonymousClass1.L$6;
            ResultKt.throwOnFailure(facilities);
        }
        return new Result.Success(new OrionExperiences(list14, list19, list17, geniePlusEligibility, geniePlusBannerDisplayDomainV2, (LightningLaneBundleBannerDisplay) facilities, mapPremierBundleBannerDisplay(lightningLanePremierBannerDisplay3, list18), mapFlexSelectionNavigationState(flexSelectionNavigation4)));
        Result result3 = (Result) facilities;
        if (!(result3 instanceof Result.Success)) {
            if (result3 instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) result3).getException());
            }
            throw new NoWhenBranchMatchedException();
        }
        List<? extends MAFacility> list30 = (List) ((Result.Success) result3).getData();
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list6);
        anonymousClass1.L$1 = list8;
        anonymousClass1.L$2 = list7;
        anonymousClass1.L$3 = eligibilityV3;
        anonymousClass1.L$4 = geniePlusBannerDisplayV3;
        anonymousClass1.L$5 = lightningLaneBannerDisplay2;
        anonymousClass1.L$6 = lightningLanePremierBannerDisplay2;
        anonymousClass1.L$7 = map2;
        anonymousClass1.L$8 = flexSelectionNavigation2;
        anonymousClass1.L$9 = list5;
        anonymousClass1.L$10 = result3;
        anonymousClass1.label = 2;
        Object objMapExperienceToOrionExperience2 = mapExperienceToOrionExperience(list6, list30, map2, anonymousClass1);
        if (objMapExperienceToOrionExperience2 != coroutine_suspended) {
            lightningLaneBannerDisplay3 = lightningLaneBannerDisplay2;
            geniePlusBannerDisplayV4 = geniePlusBannerDisplayV3;
            list9 = list6;
            list10 = list8;
            list11 = list7;
            eligibilityV4 = eligibilityV3;
            map3 = map2;
            flexSelectionNavigation3 = flexSelectionNavigation2;
            result = result3;
            facilities = objMapExperienceToOrionExperience2;
            list12 = (List) facilities;
            List<? extends MAFacility> list210 = (List) ((Result.Success) result).getData();
            list13 = list9;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list13);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list10);
            anonymousClass1.L$2 = list11;
            anonymousClass1.L$3 = eligibilityV4;
            anonymousClass1.L$4 = geniePlusBannerDisplayV4;
            anonymousClass1.L$5 = lightningLaneBannerDisplay3;
            anonymousClass1.L$6 = lightningLanePremierBannerDisplay2;
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(map3);
            anonymousClass1.L$8 = flexSelectionNavigation3;
            anonymousClass1.L$9 = list5;
            anonymousClass1.L$10 = result;
            anonymousClass1.L$11 = list12;
            anonymousClass1.label = 3;
            objMapExperienceToOrionExperience = mapExperienceToOrionExperience(list10, list210, map3, anonymousClass1);
            if (objMapExperienceToOrionExperience != coroutine_suspended) {
                lightningLanePremierBannerDisplay3 = lightningLanePremierBannerDisplay2;
                map4 = map3;
                list14 = list12;
                facilities = objMapExperienceToOrionExperience;
                list15 = list13;
                list16 = (List) facilities;
                Map<String, MAItinerary.MAPlans> map8 = map4;
                listMapClosedExperienceToOrionExperience = mapClosedExperienceToOrionExperience(list11, (List) ((Result.Success) result).getData());
                if (eligibilityV4 != null) {
                    geniePlusEligibilityServiceResponse = toGeniePlusEligibilityServiceResponse(eligibilityV4);
                } else {
                    geniePlusEligibilityServiceResponse = null;
                }
                List<Experience> list211 = list15;
                geniePlusEligibilityMapGeniePlusPurchaseEligibility = this.orionGeniePlusEligibilityMapperHelper.mapGeniePlusPurchaseEligibility(geniePlusEligibilityServiceResponse);
                GeniePlusEligibility geniePlusEligibility4 = geniePlusEligibilityServiceResponse;
                geniePlusBannerDisplayDomainV2MapBannerDisplay = mapBannerDisplay(geniePlusBannerDisplayV4, geniePlusEligibilityServiceResponse != null ? geniePlusEligibilityServiceResponse.getGeniePlusPricingInfo() : null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list211);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list10);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(eligibilityV4);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(geniePlusBannerDisplayV4);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(lightningLaneBannerDisplay3);
                anonymousClass1.L$6 = lightningLanePremierBannerDisplay3;
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(map8);
                anonymousClass1.L$8 = flexSelectionNavigation3;
                anonymousClass1.L$9 = list5;
                anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(result);
                anonymousClass1.L$11 = list14;
                anonymousClass1.L$12 = list16;
                anonymousClass1.L$13 = listMapClosedExperienceToOrionExperience;
                anonymousClass1.L$14 = SpillingKt.nullOutSpilledVariable(geniePlusEligibility4);
                anonymousClass1.L$15 = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                anonymousClass1.L$16 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                anonymousClass1.label = 4;
                objMapBundleBannerDisplay = mapBundleBannerDisplay(lightningLaneBannerDisplay3, anonymousClass1);
                if (objMapBundleBannerDisplay != coroutine_suspended) {
                    TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation8 = flexSelectionNavigation3;
                    list17 = listMapClosedExperienceToOrionExperience;
                    geniePlusBannerDisplayDomainV2 = geniePlusBannerDisplayDomainV2MapBannerDisplay;
                    geniePlusEligibility = geniePlusEligibilityMapGeniePlusPurchaseEligibility;
                    list18 = list5;
                    flexSelectionNavigation4 = flexSelectionNavigation8;
                    list19 = list16;
                    facilities = objMapBundleBannerDisplay;
                    return new Result.Success(new OrionExperiences(list14, list19, list17, geniePlusEligibility, geniePlusBannerDisplayDomainV2, (LightningLaneBundleBannerDisplay) facilities, mapPremierBundleBannerDisplay(lightningLanePremierBannerDisplay3, list18), mapFlexSelectionNavigationState(flexSelectionNavigation4)));
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object createOrionExperiences$default(ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper, List list, List list2, List list3, EligibilityV2 eligibilityV2, GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, LightningLaneBannerDisplay lightningLaneBannerDisplay, LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay, Map map, TipboardExperiencesResponse.FlexSelectionNavigation flexSelectionNavigation, List list4, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            eligibilityV2 = null;
        }
        if ((i & 16) != 0) {
            geniePlusBannerDisplayV2 = null;
        }
        if ((i & 32) != 0) {
            lightningLaneBannerDisplay = null;
        }
        if ((i & 64) != 0) {
            lightningLanePremierBannerDisplay = null;
        }
        if ((i & 128) != 0) {
            map = MapsKt.emptyMap();
        }
        return experienceAvailabilityResponseToOrionExperienceMapper.createOrionExperiences(list, list2, list3, eligibilityV2, geniePlusBannerDisplayV2, lightningLaneBannerDisplay, lightningLanePremierBannerDisplay, map, flexSelectionNavigation, list4, continuation);
    }

    private final String fetchFacility(MAFacility facility) {
        if (facility instanceof MAFacility.MAAttraction) {
            return ((MAFacility.MAAttraction) facility).getParkId();
        }
        return facility instanceof MAFacility.MAEntertainment ? ((MAFacility.MAEntertainment) facility).getParkId() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFacilityList(List<String> list, Continuation<? super String> continuation) {
        C01371 c01371;
        if (continuation instanceof C01371) {
            c01371 = (C01371) continuation;
            int i = c01371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01371.label = i - Integer.MIN_VALUE;
            } else {
                c01371 = new C01371(continuation);
            }
        } else {
            c01371 = new C01371(continuation);
        }
        Object objFindWithIdListSuspend = c01371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdListSuspend);
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            c01371.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c01371.label = 1;
            objFindWithIdListSuspend = mAFacilityRepository.findWithIdListSuspend(list, c01371);
            if (objFindWithIdListSuspend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFindWithIdListSuspend);
        }
        Result.Success success = (Result) objFindWithIdListSuspend;
        if (success instanceof Result.Success) {
            List list2 = (List) success.getData();
            new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            if (it.hasNext()) {
                MAFacility.MAAttraction mAAttraction = (MAFacility) it.next();
                if (mAAttraction instanceof MAFacility.MAAttraction) {
                    return mAAttraction.getName();
                }
                if (mAAttraction instanceof MAFacility.MAEntertainment) {
                    return ((MAFacility.MAEntertainment) mAAttraction).getName();
                }
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFacilityName(List<String> list, Continuation<? super String> continuation) {
        C01381 c01381;
        if (continuation instanceof C01381) {
            c01381 = (C01381) continuation;
            int i = c01381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01381.label = i - Integer.MIN_VALUE;
            } else {
                c01381 = new C01381(continuation);
            }
        } else {
            c01381 = new C01381(continuation);
        }
        Object objG = c01381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01381.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, null);
                c01381.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c01381.label = 1;
                objG = i.g(l0VarB, anonymousClass2, c01381);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return (String) objG;
        } catch (Exception e) {
            this.crashHelper.recordHandledException(new Exception(e.getMessage()));
            return null;
        }
    }

    private final String formatUpperAmPm(DateTimeFormatter dateTimeFormatter, TemporalAccessor temporalAccessor) {
        String str = dateTimeFormatter.format(temporalAccessor);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.replace(StringsKt.replace(str, "am", "AM", true), "pm", "PM", true);
    }

    private final String getBannerDisplayTime(Map<String, DynamicValue> dynamicData) {
        DynamicValue dynamicValue;
        String value;
        LocalTime localTime;
        if (dynamicData == null || (dynamicValue = dynamicData.get(BANNER_DISPLAY_TIME_KEY)) == null || (value = dynamicValue.getValue()) == null) {
            return null;
        }
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        DateTimeFormatter serviceLongDateTimePattern = dateTimeFormatterPatterns.getServiceLongDateTimePattern();
        Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern, "<get-serviceLongDateTimePattern>(...)");
        LocalDateTime localDateTimeOrNull = StringExtensionsKt.toLocalDateTimeOrNull(value, serviceLongDateTimePattern);
        if (localDateTimeOrNull == null || (localTime = localDateTimeOrNull.toLocalTime()) == null) {
            return null;
        }
        return localTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBannerFacilityName(LightningLaneBannerDisplay lightningLaneBannerDisplay, Continuation<? super String> continuation) {
        LightningLanePurchasedBannerDisplay purchasedBanner;
        List bannerNextRedeemableExperiences;
        String str = null;
        if (lightningLaneBannerDisplay != null && (purchasedBanner = lightningLaneBannerDisplay.getPurchasedBanner()) != null && (bannerNextRedeemableExperiences = purchasedBanner.getBannerNextRedeemableExperiences()) != null) {
            Iterator it = bannerNextRedeemableExperiences.iterator();
            while (it.hasNext()) {
                String facilityId = ((RedeemableExperience) it.next()).getFacilityId();
                if (facilityId != null) {
                    str = facilityId;
                    break;
                }
            }
        }
        return fetchFacilityName(getFacilityIdList(str), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBannerHalfStackFacilityName(LightningLaneBundleDisplay lightningLaneBundleDisplay, Continuation<? super String> continuation) {
        List listEmptyList;
        List nextRedeemableExperiences = lightningLaneBundleDisplay.getNextRedeemableExperiences();
        if (nextRedeemableExperiences != null) {
            listEmptyList = new ArrayList();
            Iterator it = nextRedeemableExperiences.iterator();
            while (it.hasNext()) {
                String facilityId = ((RedeemableExperience) it.next()).getFacilityId();
                if (facilityId != null) {
                    listEmptyList.add(facilityId);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return fetchFacilityName(getFacilityIdList((String) CollectionsKt.firstOrNull(listEmptyList)), continuation);
    }

    private final String getBookedEaDisplayNextAvailableTime(MAItinerary.MAPlans plans) {
        List individualPlans;
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan;
        String str = "";
        if (plans != null && (individualPlans = plans.getIndividualPlans()) != null && (mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) CollectionsKt.firstOrNull(individualPlans)) != null) {
            DateTimeFormatter dateTimeFormatter = this.timeFormatter;
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatter, "timeFormatter");
            str = ((Object) "") + formatUpperAmPm(dateTimeFormatter, mALineEntitlementPlan.getStartDateTime());
            LocalDateTime endDateTime = mALineEntitlementPlan.getEndDateTime();
            if (endDateTime != null) {
                String str2 = ((Object) str) + EADetailsManagerImpl.TIME_APPENDER;
                DateTimeFormatter dateTimeFormatter2 = this.timeFormatter;
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatter2, "timeFormatter");
                return ((Object) str2) + formatUpperAmPm(dateTimeFormatter2, endDateTime);
            }
        }
        return str;
    }

    private final String getBookedFlexDisplayNextAvailableTime(MAItinerary.MAPlans plans) {
        List flexPlans;
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan;
        String str = "";
        if (plans != null && (flexPlans = plans.getFlexPlans()) != null && (mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) CollectionsKt.firstOrNull(flexPlans)) != null) {
            DateTimeFormatter dateTimeFormatter = this.timeFormatter;
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatter, "timeFormatter");
            str = ((Object) "") + formatUpperAmPm(dateTimeFormatter, mALineEntitlementPlan.getStartDateTime());
            LocalDateTime endDateTime = mALineEntitlementPlan.getEndDateTime();
            if (endDateTime != null) {
                String str2 = ((Object) str) + EADetailsManagerImpl.TIME_APPENDER;
                DateTimeFormatter dateTimeFormatter2 = this.timeFormatter;
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatter2, "timeFormatter");
                return ((Object) str2) + formatUpperAmPm(dateTimeFormatter2, endDateTime);
            }
        }
        return str;
    }

    private final String getDatabaseId(Experience.Type facilityType) {
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$5[facilityType.ordinal()];
        if (i != 1) {
            return i != 2 ? "" : ENTERTAINMENT;
        }
        return ATTRACTION;
    }

    private final String getDatabaseIdForClosedExperience(ClosedExperience.Type facilityType) {
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$6[facilityType.ordinal()];
        if (i != 1) {
            return i != 2 ? "" : ENTERTAINMENT;
        }
        return ATTRACTION;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    public final Object getFacilities(List<ClosedExperience> list, List<Experience>[] listArr, Continuation<? super Result<? extends List<? extends MAFacility>>> continuation) {
        Collection collectionEmptyList;
        String id;
        String str;
        String id2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (List<Experience> list2 : listArr) {
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Experience experience : list2) {
                    if (experience == null || (id2 = experience.getId()) == null) {
                        str = null;
                    } else {
                        str = id2 + getDatabaseId(experience.getType());
                        if (str == null) {
                            str = null;
                        }
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                linkedHashSet.addAll(arrayList);
            }
        }
        if (list != null) {
            collectionEmptyList = new ArrayList();
            for (ClosedExperience closedExperience : list) {
                String str2 = (closedExperience == null || (id = closedExperience.getId()) == null) ? null : id + getDatabaseIdForClosedExperience(closedExperience.getType());
                if (str2 != null) {
                    collectionEmptyList.add(str2);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        linkedHashSet.addAll(collectionEmptyList);
        return this.facilityRepository.findWithIdListSuspend(CollectionsKt.toList(linkedHashSet), continuation);
    }

    private final List<String> getFacilityIdList(String facilityId) {
        if (facilityId != null) {
            List<String> listListOf = CollectionsKt.listOf(new String[]{facilityId + ATTRACTION, facilityId + ENTERTAINMENT});
            if (listListOf != null) {
                return listListOf;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final List<DomainOrder> getOrderList(List<MAEntitlementGuestDetails> guests) {
        List listEmptyList;
        Iterator it;
        List list;
        List list2;
        DomainOrder domainOrder;
        DomainOrder domainOrder2 = null;
        if (guests != null) {
            listEmptyList = new ArrayList();
            for (Object obj : guests) {
                if (((MAEntitlementGuestDetails) obj).getCanModify()) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list3 = listEmptyList;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String orderId = ((MAEntitlementGuestDetails) it2.next()).getOrderId();
            if (orderId != null) {
                arrayList.add(orderId);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            String itemId = ((MAEntitlementGuestDetails) it3.next()).getItemId();
            if (itemId != null) {
                arrayList2.add(itemId);
            }
        }
        List<String> listDistinct2 = CollectionsKt.distinct(arrayList2);
        if (listDistinct.isEmpty() && listDistinct2.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = listDistinct.iterator();
        while (it4.hasNext()) {
            String str = (String) it4.next();
            ArrayList arrayList4 = new ArrayList();
            for (String str2 : listDistinct2) {
                ArrayList<MAEntitlementGuestDetails> arrayList5 = new ArrayList();
                for (Object obj2 : list3) {
                    MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) obj2;
                    if (Intrinsics.areEqual(mAEntitlementGuestDetails.getOrderId(), str) && Intrinsics.areEqual(mAEntitlementGuestDetails.getItemId(), str2)) {
                        arrayList5.add(obj2);
                    }
                }
                if (arrayList5.isEmpty()) {
                    it = it4;
                    list = list3;
                    list2 = listDistinct2;
                    domainOrder = domainOrder2;
                } else {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    Iterator it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((MAEntitlementGuestDetails) it5.next()).getGuestId());
                    }
                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    for (MAEntitlementGuestDetails mAEntitlementGuestDetails2 : arrayList5) {
                        String firstName = mAEntitlementGuestDetails2.getFirstName();
                        String lastName = mAEntitlementGuestDetails2.getLastName();
                        String firstName2 = mAEntitlementGuestDetails2.getFirstName();
                        String str3 = firstName2 == null ? "" : firstName2;
                        String lastName2 = mAEntitlementGuestDetails2.getLastName();
                        Iterator it6 = it4;
                        String str4 = lastName2 == null ? "" : lastName2;
                        List list4 = list3;
                        arrayList7.add(new JamModifiableGuests(firstName, lastName, str3 + EADetailsManagerImpl.NAME_SPACER + str4, new MAAssetType.MAImageAsset(mAEntitlementGuestDetails2.getAvatarImage(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null)));
                        it4 = it6;
                        domainOrder2 = null;
                        list3 = list4;
                        listDistinct2 = listDistinct2;
                    }
                    it = it4;
                    list = list3;
                    list2 = listDistinct2;
                    domainOrder = domainOrder2;
                    domainOrder2 = new DomainOrder(str, str2, arrayList6, arrayList7);
                }
                if (domainOrder2 != null) {
                    arrayList4.add(domainOrder2);
                }
                it4 = it;
                domainOrder2 = domainOrder;
                list3 = list;
                listDistinct2 = list2;
            }
            CollectionsKt.addAll(arrayList3, arrayList4);
            listDistinct2 = listDistinct2;
        }
        return arrayList3;
    }

    private final GeniePlusBannerDisplayDomainV2 mapBannerDisplay(GeniePlusBannerDisplayV2 bannerDisplay, PricingInfo pricingInfo) {
        return new GeniePlusBannerDisplayDomainV2((bannerDisplay != null ? bannerDisplay.getPurchasedBanner() : null) != null, toGeniePlusBannerState(bannerDisplay), getBannerDisplayTime(bannerDisplay != null ? bannerDisplay.getDynamicData() : null), pricingInfo != null ? pricingInfo.getDisplayPricePer() : null, pricingInfo != null ? pricingInfo.getPricePer() : null, bannerDisplay != null ? toTipboardDynamicValue(bannerDisplay) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mapBundleBannerDisplay(LightningLaneBannerDisplay lightningLaneBannerDisplay, Continuation<? super LightningLaneBundleBannerDisplay> continuation) {
        C01391 c01391;
        if (continuation instanceof C01391) {
            c01391 = (C01391) continuation;
            int i = c01391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01391.label = i - Integer.MIN_VALUE;
            } else {
                c01391 = new C01391(continuation);
            }
        } else {
            c01391 = new C01391(continuation);
        }
        Object bundleBannerState = c01391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(bundleBannerState);
            c01391.L$0 = SpillingKt.nullOutSpilledVariable(lightningLaneBannerDisplay);
            c01391.label = 1;
            bundleBannerState = toBundleBannerState(lightningLaneBannerDisplay, c01391);
            if (bundleBannerState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(bundleBannerState);
        }
        return new LightningLaneBundleBannerDisplay((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState) bundleBannerState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r8 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility> mapClosedExperienceToOrionExperience(java.util.List<com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience> r11, java.util.List<? extends com.disney.wdpro.ma.support.facility.model.MAFacility> r12) {
        /*
            r10 = this;
            if (r11 == 0) goto L9f
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r11 = r11.iterator()
        Ld:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r11.next()
            com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience r1 = (com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience) r1
            r2 = 0
            if (r1 == 0) goto L97
            java.lang.String r4 = r1.getId()
            if (r4 != 0) goto L24
            goto L97
        L24:
            com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience$Reason r3 = r1.getReason()
            java.lang.String r6 = java.lang.String.valueOf(r3)
            r3 = r12
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L62
            java.lang.Object r5 = r3.next()
            r7 = r5
            com.disney.wdpro.ma.support.facility.model.MAFacility r7 = (com.disney.wdpro.ma.support.facility.model.MAFacility) r7
            java.lang.String r7 = r7.getDbId()
            com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedExperience$Type r8 = r1.getType()
            java.lang.String r8 = r10.getDatabaseIdForClosedExperience(r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r4)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L33
            goto L63
        L62:
            r5 = r2
        L63:
            com.disney.wdpro.ma.support.facility.model.MAFacility r5 = (com.disney.wdpro.ma.support.facility.model.MAFacility) r5
            if (r5 != 0) goto L68
            goto L97
        L68:
            boolean r1 = r5 instanceof com.disney.wdpro.ma.support.facility.model.MAFacility.MAAttraction
            java.lang.String r2 = ""
            if (r1 == 0) goto L7b
            r1 = r5
            com.disney.wdpro.ma.support.facility.model.MAFacility$MAAttraction r1 = (com.disney.wdpro.ma.support.facility.model.MAFacility.MAAttraction) r1
            java.lang.String r1 = r1.getImageUrl()
            if (r1 != 0) goto L79
        L77:
            r8 = r2
            goto L89
        L79:
            r8 = r1
            goto L89
        L7b:
            boolean r1 = r5 instanceof com.disney.wdpro.ma.support.facility.model.MAFacility.MAEntertainment
            if (r1 == 0) goto L77
            r1 = r5
            com.disney.wdpro.ma.support.facility.model.MAFacility$MAEntertainment r1 = (com.disney.wdpro.ma.support.facility.model.MAFacility.MAEntertainment) r1
            java.lang.String r1 = r1.getImageUrl()
            if (r1 != 0) goto L79
            goto L77
        L89:
            java.lang.String r7 = r5.getName()
            com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility r3 = new com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility
            java.lang.String r5 = r5.getType()
            r3.<init>(r4, r5, r6, r7, r8)
            r2 = r3
        L97:
            if (r2 == 0) goto Ld
            r0.add(r2)
            goto Ld
        L9e:
            return r0
        L9f:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.mapClosedExperienceToOrionExperience(java.util.List, java.util.List):java.util.List");
    }

    private final DomainBannerNotPurchasedDisplayState mapDomainBannerNotPurchasedDisplayState(LightningLaneNotPurchasedBannerDisplay.BannerNotPurchasedDisplayState state) {
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$2[state.ordinal()];
        if (i != 1) {
            return i != 2 ? DomainBannerNotPurchasedDisplayState.NOT_AVAILABLE : DomainBannerNotPurchasedDisplayState.NOT_AVAILABLE;
        }
        return DomainBannerNotPurchasedDisplayState.PURCHASE_LL;
    }

    private final com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState mapDomainBannerPurchasedDisplayState(LightningLanePurchasedBannerDisplay.BannerPurchasedDisplayState state) {
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i == 1) {
            return com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState.BOOK_LL_NOW;
        }
        if (i != 2) {
            return i != 3 ? com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState.NOT_AVAILABLE : com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState.NOT_AVAILABLE;
        }
        return com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState.BOOK_LL_AFTER_REDEEMING;
    }

    private final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState mapDomainBundleStackDisplayState(LightningLaneBundleDisplay.BundleStackDisplayState state) {
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$3[state.ordinal()];
        if (i == 1) {
            return DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.BOOK_LL_NOW;
        }
        if (i == 2) {
            return DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.BOOK_LL_AFTER_REDEEMING;
        }
        if (i != 3) {
            return null;
        }
        return DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.NOT_AVAILABLE;
    }

    private final com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainExternalBenefits mapDomainExternalBenefits(LightningLanePurchasedBannerDisplay.ExternalBenefits state) {
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            return com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PHOTO_PASS_LENSES;
        }
        if (i != 2) {
            return null;
        }
        return com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay.DomainExternalBenefits.AUDIO_TALES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:277:0x0941  */
    /* JADX WARN: Code duplicated, block: B:278:0x0946  */
    /* JADX WARN: Code duplicated, block: B:281:0x094d  */
    /* JADX WARN: Code duplicated, block: B:283:0x095b  */
    /* JADX WARN: Code duplicated, block: B:285:0x095f  */
    /* JADX WARN: Code duplicated, block: B:288:0x0967  */
    /* JADX WARN: Code duplicated, block: B:291:0x096f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0972 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x0976  */
    /* JADX WARN: Code duplicated, block: B:298:0x0981  */
    /* JADX WARN: Code duplicated, block: B:299:0x0986  */
    /* JADX WARN: Code duplicated, block: B:301:0x0989 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:303:0x098e  */
    /* JADX WARN: Code duplicated, block: B:306:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:307:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:309:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:310:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x0282  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:366:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:370:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:373:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:374:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:376:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:377:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:379:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:37:0x02b2 A[LOOP:1: B:32:0x027c->B:37:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:383:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:429:0x02c1 A[EDGE_INSN: B:429:0x02c1->B:39:0x02c1 BREAK  A[LOOP:1: B:32:0x027c->B:37:0x02b2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:204:0x072b -> B:13:0x0114). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x07e5 -> B:215:0x07d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:232:0x0861 -> B:233:0x088f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x02c7 -> B:415:0x0b8a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object mapExperienceToOrionExperience(java.util.List<com.disney.wdpro.ma.orion.services.tipboard.models.response.Experience> r54, java.util.List<? extends com.disney.wdpro.ma.support.facility.model.MAFacility> r55, java.util.Map<java.lang.String, com.disney.wdpro.ma.support.itinerary.cache.MAItinerary.MAPlans> r56, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience>> r57) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 2984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.mapExperienceToOrionExperience(java.util.List, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object mapExperienceToOrionExperience$default(ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper, List list, List list2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return experienceAvailabilityResponseToOrionExperienceMapper.mapExperienceToOrionExperience(list, list2, map, continuation);
    }

    private final OrionExperiences.FlexSelectionNavigationState mapFlexSelectionNavigationState(TipboardExperiencesResponse.FlexSelectionNavigation state) {
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$4[state.ordinal()];
        if (i == 1) {
            return OrionExperiences.FlexSelectionNavigationState.LEGACY_FLEX;
        }
        if (i == 2) {
            return OrionExperiences.FlexSelectionNavigationState.PAM_PURCHASE;
        }
        if (i != 3) {
            return null;
        }
        return OrionExperiences.FlexSelectionNavigationState.PAM_BOOKING;
    }

    private final DomainLightningLanePremierBannerDisplay mapPremierBundleBannerDisplay(LightningLanePremierBannerDisplay bannerDisplay, List<MAPlanDataContent.MAEntitlementsData> purchasePlanData) {
        Collection collectionEmptyList;
        Collection collectionEmptyList2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasePlanData) {
            if (Intrinsics.areEqual(((MAPlanDataContent.MAEntitlementsData) obj).getEntitlementType(), EntitlementType.PREMIER.getKey())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List levelNProducts = ((MAPlanDataContent.MAEntitlementsData) it.next()).getLevelNProducts();
            if (levelNProducts != null) {
                collectionEmptyList = new ArrayList();
                Iterator it2 = levelNProducts.iterator();
                while (it2.hasNext()) {
                    List features = ((MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct) it2.next()).getFeatures();
                    if (features != null) {
                        List list = features;
                        collectionEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            String type = ((MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct.Feature) it3.next()).getType();
                            if (type == null) {
                                type = "";
                            }
                            collectionEmptyList2.add(type);
                        }
                    } else {
                        collectionEmptyList2 = CollectionsKt.emptyList();
                    }
                    CollectionsKt.addAll(collectionEmptyList, collectionEmptyList2);
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList2, collectionEmptyList);
        }
        return new DomainLightningLanePremierBannerDisplay(toPremierBundleBannerState(bannerDisplay, arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0209  */
    /* JADX WARN: Code duplicated, block: B:51:0x022a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0238  */
    /* JADX WARN: Code duplicated, block: B:55:0x0241  */
    /* JADX WARN: Code duplicated, block: B:58:0x0299  */
    /* JADX WARN: Code duplicated, block: B:59:0x029c  */
    /* JADX WARN: Code duplicated, block: B:62:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0326  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0326 -> B:67:0x033f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object toBundleBannerState(com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneBannerDisplay r30, kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState> r31) {
        /*
            Method dump skipped, instruction units count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.toBundleBannerState(com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneBannerDisplay, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final GeniePlusBannerDisplayDomainV2.GeniePlusBannerState toGeniePlusBannerState(GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2) {
        String bannerNotPurchasedDisplayState;
        GeniePlusNotPurchasedBannerDisplay notPurchasedBanner;
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay = null;
        GeniePlusPurchasedBannerDisplay purchasedBanner = geniePlusBannerDisplayV2 != null ? geniePlusBannerDisplayV2.getPurchasedBanner() : null;
        String str = "";
        if (purchasedBanner == null) {
            if (((geniePlusBannerDisplayV2 == null || (notPurchasedBanner = geniePlusBannerDisplayV2.getNotPurchasedBanner()) == null) ? null : notPurchasedBanner.getBannerNotPurchasedDisplayState()) != null) {
                GeniePlusNotPurchasedBannerDisplay notPurchasedBanner2 = geniePlusBannerDisplayV2.getNotPurchasedBanner();
                if (notPurchasedBanner2 != null && (bannerNotPurchasedDisplayState = notPurchasedBanner2.getBannerNotPurchasedDisplayState()) != null) {
                    str = bannerNotPurchasedDisplayState;
                }
                geniePlusNotPurchasedBannerDisplay = new GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay(str);
            }
            return geniePlusNotPurchasedBannerDisplay;
        }
        String bannerBookingSelectionDisplayState = purchasedBanner.getBannerBookingSelectionDisplayState();
        if (bannerBookingSelectionDisplayState == null) {
            bannerBookingSelectionDisplayState = "";
        }
        String bannerCTADisplayState = purchasedBanner.getBannerCTADisplayState();
        if (bannerCTADisplayState == null) {
            bannerCTADisplayState = "";
        }
        String purchasedFooterDisplayState = purchasedBanner.getPurchasedFooterDisplayState();
        return new GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState != null ? purchasedFooterDisplayState : "");
    }

    private final GeniePlusEligibility toGeniePlusEligibilityServiceResponse(EligibilityV2 eligibilityV2) {
        Map geniePlusEligibility;
        Object next;
        if (eligibilityV2 != null && (geniePlusEligibility = eligibilityV2.getGeniePlusEligibility()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = geniePlusEligibility.entrySet().iterator();
            while (it.hasNext()) {
                LocalDateWithEligibility localDateWithEligibility = toLocalDateWithEligibility((Map.Entry) it.next());
                if (localDateWithEligibility != null) {
                    arrayList.add(localDateWithEligibility);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    LocalDate date = ((LocalDateWithEligibility) next).getDate();
                    do {
                        Object next2 = it2.next();
                        LocalDate date2 = ((LocalDateWithEligibility) next2).getDate();
                        if (date.compareTo(date2) > 0) {
                            next = next2;
                            date = date2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            LocalDateWithEligibility localDateWithEligibility2 = (LocalDateWithEligibility) next;
            if (localDateWithEligibility2 != null) {
                return localDateWithEligibility2.getEligibilityServiceResponse();
            }
        }
        return null;
    }

    private final LocalDateWithEligibility toLocalDateWithEligibility(Map.Entry<String, GeniePlusEligibility> entry) {
        String key = entry.getKey();
        DateTimeFormatter serviceYearDayMonthPattern = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
        Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern, "<get-serviceYearDayMonthPattern>(...)");
        LocalDate localDateOrNull = StringExtensionsKt.toLocalDateOrNull(key, serviceYearDayMonthPattern);
        if (localDateOrNull != null) {
            return new LocalDateWithEligibility(localDateOrNull, entry.getValue());
        }
        return null;
    }

    private final LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState toNotPurchasedBundleBannerDisplay(LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay) {
        if ((lightningLaneNotPurchasedBannerDisplay != null ? lightningLaneNotPurchasedBannerDisplay.getBannerNotPurchasedDisplayState() : null) != null) {
            return new LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay(mapDomainBannerNotPurchasedDisplayState(lightningLaneNotPurchasedBannerDisplay.getBannerNotPurchasedDisplayState()));
        }
        return null;
    }

    private final PremierPassBanner toPremierBundleBannerState(LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay, List<String> list) {
        com.disney.wdpro.ma.orion.services.tipboard.models.response.PremierPassBanner purchasedBanner;
        DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct;
        ArrayList arrayList = null;
        if (lightningLanePremierBannerDisplay == null || (purchasedBanner = lightningLanePremierBannerDisplay.getPurchasedBanner()) == null) {
            return null;
        }
        LightningLanePurchasedBannerModifiableProduct modifiableProduct = purchasedBanner.getModifiableProduct();
        if (modifiableProduct != null) {
            String productId = modifiableProduct.getProductId();
            String productContentId = modifiableProduct.getProductContentId();
            List orders = modifiableProduct.getOrders();
            if (orders != null) {
                List<OrderDetails> list2 = orders;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (OrderDetails orderDetails : list2) {
                    String orderId = orderDetails.getOrderId();
                    String orderItemId = orderDetails.getOrderItemId();
                    List modifiableGuestIds = orderDetails.getModifiableGuestIds();
                    if (modifiableGuestIds == null) {
                        modifiableGuestIds = CollectionsKt.emptyList();
                    }
                    arrayList2.add(new DomainOrder(orderId, orderItemId, modifiableGuestIds, null));
                }
                arrayList = arrayList2;
            }
            domainLightningLanePurchasedBannerModifiableProduct = new DomainLightningLanePurchasedBannerModifiableProduct(productId, productContentId, arrayList, modifiableProduct.getParkIds());
        } else {
            domainLightningLanePurchasedBannerModifiableProduct = null;
        }
        List guestIds = purchasedBanner.getGuestIds();
        String productContentId2 = purchasedBanner.getProductContentId();
        List parkIds = purchasedBanner.getParkIds();
        String productId2 = purchasedBanner.getProductId();
        if (productId2 == null) {
            productId2 = "";
        }
        return new PremierPassBanner(guestIds, productContentId2, parkIds, domainLightningLanePurchasedBannerModifiableProduct, list, productId2);
    }

    private final Map<String, DynamicValueDomain> toTipboardDynamicValue(GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2) throws IllegalStateException {
        Map dynamicData;
        DynamicValueDomain dateTime;
        DynamicValueDomain client;
        if (geniePlusBannerDisplayV2 == null || (dynamicData = geniePlusBannerDisplayV2.getDynamicData()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(dynamicData.size()));
        for (Map.Entry entry : dynamicData.entrySet()) {
            Object key = entry.getKey();
            String strValueOf = String.valueOf(((DynamicValue) entry.getValue()).getType());
            int iHashCode = strValueOf.hashCode();
            if (iHashCode != -1727678274) {
                if (iHashCode != 2090922) {
                    if (iHashCode == 1990584267 && strValueOf.equals("CLIENT")) {
                        client = new DynamicValueDomain.Client("");
                    }
                } else if (strValueOf.equals("DATA")) {
                    String value = ((DynamicValue) entry.getValue()).getValue();
                    dateTime = new DynamicValueDomain.Data(value != null ? value : "");
                    client = dateTime;
                }
                client = new DynamicValueDomain.Client("");
            } else if (strValueOf.equals("DATE_TIME")) {
                LocalDateTime localDateTime = LocalDateTime.parse(((DynamicValue) entry.getValue()).getValue(), DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern());
                Intrinsics.checkNotNullExpressionValue(localDateTime, "parse(...)");
                dateTime = new DynamicValueDomain.DateTime(localDateTime);
                client = dateTime;
            } else {
                client = new DynamicValueDomain.Client("");
            }
            linkedHashMap.put(key, client);
        }
        return linkedHashMap;
    }

    @Nullable
    public final Object invoke(@NotNull AvailabilityResponseData availabilityResponseData, @NotNull Continuation<? super Result<OrionExperiences>> continuation) {
        TipboardExperiencesResponse experienceResponse = availabilityResponseData.getExperienceResponse();
        return createOrionExperiences(experienceResponse.getPreferredExperiences(), experienceResponse.getAvailableExperiences(), experienceResponse.getClosedExperiences(), experienceResponse.getEligibility(), experienceResponse.getBannerDisplay(), experienceResponse.getBundleBannerDisplay(), experienceResponse.getPremierBannerDisplay(), availabilityResponseData.getPlansMap(), experienceResponse.getFlexSelectionNavigation(), availabilityResponseData.getPurchasePlanData(), continuation);
    }
}
