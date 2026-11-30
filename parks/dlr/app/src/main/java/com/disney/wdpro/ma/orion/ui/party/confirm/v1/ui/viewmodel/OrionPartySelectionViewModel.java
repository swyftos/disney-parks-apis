package com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionGuestTransformers;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.party.common.MaxPartyState;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionGuestUi;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0004¢\u0001£\u0001B\u0097\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020-2\f\u00101\u001a\b\u0012\u0004\u0012\u00020-00H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020-2\b\b\u0002\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020-H\u0002¢\u0006\u0004\b8\u0010/J\u000f\u00109\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010/J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\b<\u0010=J%\u0010A\u001a\u00020@2\u0006\u0010>\u001a\u00020*2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\bA\u0010BJ\u001d\u0010C\u001a\u0002042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\bC\u0010DJ\u0013\u0010E\u001a\u00020-*\u00020@H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u001b\u0010M\u001a\u00020-2\n\u0010L\u001a\u00060Jj\u0002`KH\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010Q\u001a\u0002042\b\b\u0002\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u0019\u0010S\u001a\u0002042\b\b\u0002\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bS\u0010RJI\u0010[\u001a\u00020-2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0T2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020U0T2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020U0T2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010TH\u0002¢\u0006\u0004\b[\u0010\\J=\u0010f\u001a\u00020-2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020c2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020-00H\u0002¢\u0006\u0004\bf\u0010gJ\u0013\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h¢\u0006\u0004\bj\u0010kJ\u0015\u0010n\u001a\u00020-2\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020-¢\u0006\u0004\bp\u0010/J\u001d\u0010s\u001a\u00020-2\u0006\u0010q\u001a\u00020*2\u0006\u0010r\u001a\u000204¢\u0006\u0004\bs\u0010tJ\u0015\u0010u\u001a\u00020-2\u0006\u0010r\u001a\u000204¢\u0006\u0004\bu\u00107J\r\u0010v\u001a\u00020-¢\u0006\u0004\bv\u0010/J\u0015\u0010x\u001a\u00020-2\u0006\u0010w\u001a\u000204¢\u0006\u0004\bx\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010yR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010zR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010{R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010|R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010}R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010~R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u007fR\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0080\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0081\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0082\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0083\u0001R\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0084\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0085\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0086\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u0087\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u0088\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0089\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bm\u0010\u0092\u0001R\u0017\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b)\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010\u0096\u0001\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0095\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009b\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001f\u0010Z\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u009d\u0001R!\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009d\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020i0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "screenFactoryProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "unableToDisplayScreenFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "partyManager", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "orionGuestsRepository", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi;", "gustMapper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "maxPartyLimiter", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "productFlowFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;", "orionPartySelectionNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "accessibilityEligibleGuestHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;Lyn/l;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "", "getProductCode", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;)Ljava/lang/String;", "", "onAddAGuestClicked", "()V", "Lkotlin/Function0;", "task", "onUnderMaxPartySizeVerified", "(Lkotlin/jvm/functions/Function0;)V", "", "forceCacheUpdate", "retrieveAllGuests", "(Z)V", "retrieveGuestsEligibility", "onGuestEligibilityReceived", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "getConflictedGuests", "()Ljava/util/Set;", "activeGuestId", "orionGuests", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;", "getEligibilityState", "(Ljava/lang/String;Ljava/util/Set;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;", "isAllEligible", "(Ljava/util/Set;)Z", "navigateToNextScreen", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "getDefaultPartyGuestListProvider", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "handleException", "(Ljava/lang/Exception;)V", "", "selectedCount", "isAllGuestsSelected", "(I)Z", "hasSelectedGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "eligibleGuests", "needsGenieGuests", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "segments", "onAllGuestsReceived", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;", "content", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "loaderConfig", "", "throwable", "retryTask", "onUnableToRetrieveGuests", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;)V", "resumeFlow", "guestId", "isSelected", "selectGuest", "(Ljava/lang/String;Z)V", "selectAll", "onContinuePressed", "isLinkingSuccess", "onLinkAGuestResult", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "Lyn/l;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "screenFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "parkName", "Ljava/lang/String;", "parkId", "primaryGuestId", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "isInitialized", "Z", "Ljava/util/List;", "allIneligible", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "GuestEligibilityState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartySelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,631:1\n1761#2,3:632\n1563#2:635\n1634#2,3:636\n1740#2,3:639\n*S KotlinDebug\n*F\n+ 1 OrionPartySelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel\n*L\n362#1:632,3\n494#1:635\n494#1:636,3\n528#1:639,3\n*E\n"})
public final class OrionPartySelectionViewModel extends r1 implements d0 {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper accessibilityEligibleGuestHelper;

    @Nullable
    private List<OrionGuestModel> allIneligible;

    @NotNull
    private final OrionPartyAnalyticsManager analyticsManager;

    @NotNull
    private final MAScreenContentRepository<OrionPartySelectionScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @Nullable
    private Facility facility;

    @NotNull
    private final l facilityRepository;
    private OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final OrionGuestToOrionGuestUi gustMapper;
    private boolean isInitialized;

    @NotNull
    private final OrionGuestToOrionPartySelectUIMapper mapper;

    @NotNull
    private final OrionMaxPartyLimiter maxPartyLimiter;
    private OrionPartySelectionNavData navData;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final OrionGuestsRepository orionGuestsRepository;

    @NotNull
    private final OrionPartySelectionNavOutputs orionPartySelectionNavOutputs;
    private String parkId;
    private String parkName;

    @NotNull
    private final OrionPartyManager partyManager;

    @Nullable
    private String primaryGuestId;
    private OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow;

    @NotNull
    private final OrionPartyProductFlowFactory productFlowFactory;
    private OrionPartySelectionScreenContent screenContent;
    private OrionPartyViewTypeFactory screenFactory;

    @NotNull
    private final OrionPartyViewTypeFactoryProvider screenFactoryProvider;

    @Nullable
    private List<OrionSegment> segments;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final x time;

    @NotNull
    private final OrionUnableToDisplayScreenFactory unableToDisplayScreenFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;", "", "<init>", "()V", "AllEligible", "InEligibleFound", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState$AllEligible;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState$InEligibleFound;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GuestEligibilityState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState$AllEligible;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;", "activeGuestId", "", "orionGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "attractionName", "parkName", "parkId", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActiveGuestId", "()Ljava/lang/String;", "getOrionGuests", "()Ljava/util/Set;", "getAttractionName", "getParkName", "getParkId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllEligible extends GuestEligibilityState {
            public static final int $stable = 8;

            @NotNull
            private final String activeGuestId;

            @NotNull
            private final String attractionName;

            @NotNull
            private final Set<OrionGuestModel> orionGuests;

            @NotNull
            private final String parkId;

            @NotNull
            private final String parkName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllEligible(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "activeGuestId");
                Intrinsics.checkNotNullParameter(set, "orionGuests");
                Intrinsics.checkNotNullParameter(str2, "attractionName");
                Intrinsics.checkNotNullParameter(str3, "parkName");
                Intrinsics.checkNotNullParameter(str4, "parkId");
                this.activeGuestId = str;
                this.orionGuests = set;
                this.attractionName = str2;
                this.parkName = str3;
                this.parkId = str4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllEligible copy$default(AllEligible allEligible, String str, Set set, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = allEligible.activeGuestId;
                }
                if ((i & 2) != 0) {
                    set = allEligible.orionGuests;
                }
                if ((i & 4) != 0) {
                    str2 = allEligible.attractionName;
                }
                if ((i & 8) != 0) {
                    str3 = allEligible.parkName;
                }
                if ((i & 16) != 0) {
                    str4 = allEligible.parkId;
                }
                String str5 = str4;
                String str6 = str2;
                return allEligible.copy(str, set, str6, str3, str5);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getActiveGuestId() {
                return this.activeGuestId;
            }

            @NotNull
            public final Set<OrionGuestModel> component2() {
                return this.orionGuests;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final AllEligible copy(@NotNull String activeGuestId, @NotNull Set<OrionGuestModel> orionGuests, @NotNull String attractionName, @NotNull String parkName, @NotNull String parkId) {
                Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
                Intrinsics.checkNotNullParameter(orionGuests, "orionGuests");
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                return new AllEligible(activeGuestId, orionGuests, attractionName, parkName, parkId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllEligible)) {
                    return false;
                }
                AllEligible allEligible = (AllEligible) other;
                return Intrinsics.areEqual(this.activeGuestId, allEligible.activeGuestId) && Intrinsics.areEqual(this.orionGuests, allEligible.orionGuests) && Intrinsics.areEqual(this.attractionName, allEligible.attractionName) && Intrinsics.areEqual(this.parkName, allEligible.parkName) && Intrinsics.areEqual(this.parkId, allEligible.parkId);
            }

            @NotNull
            public final String getActiveGuestId() {
                return this.activeGuestId;
            }

            @NotNull
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final Set<OrionGuestModel> getOrionGuests() {
                return this.orionGuests;
            }

            @NotNull
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final String getParkName() {
                return this.parkName;
            }

            public int hashCode() {
                return (((((((this.activeGuestId.hashCode() * 31) + this.orionGuests.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllEligible(activeGuestId=" + this.activeGuestId + ", orionGuests=" + this.orionGuests + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ")";
            }
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState$InEligibleFound;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$GuestEligibilityState;", "activeGuestId", "", "orionGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "attractionName", "parkName", "parkId", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getActiveGuestId", "()Ljava/lang/String;", "getOrionGuests", "()Ljava/util/Set;", "getAttractionName", "getParkName", "getParkId", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InEligibleFound extends GuestEligibilityState {
            public static final int $stable = 8;

            @NotNull
            private final String activeGuestId;

            @NotNull
            private final String attractionName;

            @NotNull
            private final Set<OrionGuestModel> orionGuests;

            @NotNull
            private final String parkId;

            @NotNull
            private final String parkName;

            @Nullable
            private final List<OrionSegment> segments;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InEligibleFound(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable List<OrionSegment> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "activeGuestId");
                Intrinsics.checkNotNullParameter(set, "orionGuests");
                Intrinsics.checkNotNullParameter(str2, "attractionName");
                Intrinsics.checkNotNullParameter(str3, "parkName");
                Intrinsics.checkNotNullParameter(str4, "parkId");
                this.activeGuestId = str;
                this.orionGuests = set;
                this.attractionName = str2;
                this.parkName = str3;
                this.parkId = str4;
                this.segments = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InEligibleFound copy$default(InEligibleFound inEligibleFound, String str, Set set, String str2, String str3, String str4, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = inEligibleFound.activeGuestId;
                }
                if ((i & 2) != 0) {
                    set = inEligibleFound.orionGuests;
                }
                if ((i & 4) != 0) {
                    str2 = inEligibleFound.attractionName;
                }
                if ((i & 8) != 0) {
                    str3 = inEligibleFound.parkName;
                }
                if ((i & 16) != 0) {
                    str4 = inEligibleFound.parkId;
                }
                if ((i & 32) != 0) {
                    list = inEligibleFound.segments;
                }
                String str5 = str4;
                List list2 = list;
                return inEligibleFound.copy(str, set, str2, str3, str5, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getActiveGuestId() {
                return this.activeGuestId;
            }

            @NotNull
            public final Set<OrionGuestModel> component2() {
                return this.orionGuests;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @Nullable
            public final List<OrionSegment> component6() {
                return this.segments;
            }

            @NotNull
            public final InEligibleFound copy(@NotNull String activeGuestId, @NotNull Set<OrionGuestModel> orionGuests, @NotNull String attractionName, @NotNull String parkName, @NotNull String parkId, @Nullable List<OrionSegment> segments) {
                Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
                Intrinsics.checkNotNullParameter(orionGuests, "orionGuests");
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                return new InEligibleFound(activeGuestId, orionGuests, attractionName, parkName, parkId, segments);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InEligibleFound)) {
                    return false;
                }
                InEligibleFound inEligibleFound = (InEligibleFound) other;
                return Intrinsics.areEqual(this.activeGuestId, inEligibleFound.activeGuestId) && Intrinsics.areEqual(this.orionGuests, inEligibleFound.orionGuests) && Intrinsics.areEqual(this.attractionName, inEligibleFound.attractionName) && Intrinsics.areEqual(this.parkName, inEligibleFound.parkName) && Intrinsics.areEqual(this.parkId, inEligibleFound.parkId) && Intrinsics.areEqual(this.segments, inEligibleFound.segments);
            }

            @NotNull
            public final String getActiveGuestId() {
                return this.activeGuestId;
            }

            @NotNull
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final Set<OrionGuestModel> getOrionGuests() {
                return this.orionGuests;
            }

            @NotNull
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            public final List<OrionSegment> getSegments() {
                return this.segments;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.activeGuestId.hashCode() * 31) + this.orionGuests.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
                List<OrionSegment> list = this.segments;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            @NotNull
            public String toString() {
                return "InEligibleFound(activeGuestId=" + this.activeGuestId + ", orionGuests=" + this.orionGuests + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", segments=" + this.segments + ")";
            }
        }

        public /* synthetic */ GuestEligibilityState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GuestEligibilityState() {
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "", "isContinueEnabled", "", "<init>", "(Z)V", "()Z", "Loading", "ScreenContentObtained", "AllGuestsRetrieved", "GuestSelected", "SelectAllSelected", "AddAGuestResult", "ResumeScreenState", "GuestEligibilityReceived", "GuestRetrievalError", "Error", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$AddAGuestResult;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestEligibilityReceived;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$SelectAllSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;
        private final boolean isContinueEnabled;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$AddAGuestResult;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AddAGuestResult extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddAGuestResult(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ AddAGuestResult copy$default(AddAGuestResult addAGuestResult, TextWithAccessibility textWithAccessibility, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = addAGuestResult.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionFullScreenLoaderConfig = addAGuestResult.loaderConfig;
                }
                return addAGuestResult.copy(textWithAccessibility, orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final AddAGuestResult copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new AddAGuestResult(screenTitle, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddAGuestResult)) {
                    return false;
                }
                AddAGuestResult addAGuestResult = (AddAGuestResult) other;
                return Intrinsics.areEqual(this.screenTitle, addAGuestResult.screenTitle) && Intrinsics.areEqual(this.loaderConfig, addAGuestResult.loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (this.screenTitle.hashCode() * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "AddAGuestResult(screenTitle=" + this.screenTitle + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isAllGuestsSelected", "", "isContinueEnabled", "segments", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/util/List;ZZLjava/util/List;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getSegments", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsRetrieved extends UIState {
            public static final int $stable = 8;
            private final boolean isAllGuestsSelected;
            private final boolean isContinueEnabled;

            @Nullable
            private final List<OrionSegment> segments;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, boolean z2, @Nullable List<OrionSegment> list2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
                this.isAllGuestsSelected = z;
                this.isContinueEnabled = z2;
                this.segments = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsRetrieved copy$default(AllGuestsRetrieved allGuestsRetrieved, List list, boolean z, boolean z2, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsRetrieved.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = allGuestsRetrieved.isAllGuestsSelected;
                }
                if ((i & 4) != 0) {
                    z2 = allGuestsRetrieved.isContinueEnabled;
                }
                if ((i & 8) != 0) {
                    list2 = allGuestsRetrieved.segments;
                }
                return allGuestsRetrieved.copy(list, z, z2, list2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @Nullable
            public final List<OrionSegment> component4() {
                return this.segments;
            }

            @NotNull
            public final AllGuestsRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isAllGuestsSelected, boolean isContinueEnabled, @Nullable List<OrionSegment> segments) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new AllGuestsRetrieved(viewTypes, isAllGuestsSelected, isContinueEnabled, segments);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsRetrieved)) {
                    return false;
                }
                AllGuestsRetrieved allGuestsRetrieved = (AllGuestsRetrieved) other;
                return Intrinsics.areEqual(this.viewTypes, allGuestsRetrieved.viewTypes) && this.isAllGuestsSelected == allGuestsRetrieved.isAllGuestsSelected && this.isContinueEnabled == allGuestsRetrieved.isContinueEnabled && Intrinsics.areEqual(this.segments, allGuestsRetrieved.segments);
            }

            @Nullable
            public final List<OrionSegment> getSegments() {
                return this.segments;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                int iHashCode = ((((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isAllGuestsSelected)) * 31) + Boolean.hashCode(this.isContinueEnabled)) * 31;
                List<OrionSegment> list = this.segments;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            public final boolean isAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "AllGuestsRetrieved(viewTypes=" + this.viewTypes + ", isAllGuestsSelected=" + this.isAllGuestsSelected + ", isContinueEnabled=" + this.isContinueEnabled + ", segments=" + this.segments + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestEligibilityReceived;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GuestEligibilityReceived extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final GuestEligibilityReceived INSTANCE = new GuestEligibilityReceived();

            private GuestEligibilityReceived() {
                super(false, 1, null);
            }
        }

        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J[\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestRetrievalError;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "snowballHeaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "goBackOnDismiss", "", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;ZLjava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getSnowballHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewTypes", "()Ljava/util/List;", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getGoBackOnDismiss", "()Z", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestRetrievalError extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final TextWithAccessibility snowballHeaderText;

            @NotNull
            private final Throwable throwable;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestRetrievalError(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull OrionErrors orionErrors, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, boolean z, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "snowballHeaderText");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.snowballHeaderText = textWithAccessibility;
                this.viewTypes = list;
                this.error = orionErrors;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.goBackOnDismiss = z;
                this.throwable = th;
                this.retryTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestRetrievalError copy$default(GuestRetrievalError guestRetrievalError, TextWithAccessibility textWithAccessibility, List list, OrionErrors orionErrors, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, boolean z, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = guestRetrievalError.snowballHeaderText;
                }
                if ((i & 2) != 0) {
                    list = guestRetrievalError.viewTypes;
                }
                if ((i & 4) != 0) {
                    orionErrors = guestRetrievalError.error;
                }
                if ((i & 8) != 0) {
                    orionFullScreenLoaderConfig = guestRetrievalError.loaderConfig;
                }
                if ((i & 16) != 0) {
                    z = guestRetrievalError.goBackOnDismiss;
                }
                if ((i & 32) != 0) {
                    th = guestRetrievalError.throwable;
                }
                if ((i & 64) != 0) {
                    function0 = guestRetrievalError.retryTask;
                }
                Throwable th2 = th;
                Function0 function1 = function0;
                boolean z2 = z;
                OrionErrors orionErrors2 = orionErrors;
                return guestRetrievalError.copy(textWithAccessibility, list, orionErrors2, orionFullScreenLoaderConfig, z2, th2, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getSnowballHeaderText() {
                return this.snowballHeaderText;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component7() {
                return this.retryTask;
            }

            @NotNull
            public final GuestRetrievalError copy(@NotNull TextWithAccessibility snowballHeaderText, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull OrionErrors error, @NotNull OrionFullScreenLoaderConfig loaderConfig, boolean goBackOnDismiss, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask) {
                Intrinsics.checkNotNullParameter(snowballHeaderText, "snowballHeaderText");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new GuestRetrievalError(snowballHeaderText, viewTypes, error, loaderConfig, goBackOnDismiss, throwable, retryTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestRetrievalError)) {
                    return false;
                }
                GuestRetrievalError guestRetrievalError = (GuestRetrievalError) other;
                return Intrinsics.areEqual(this.snowballHeaderText, guestRetrievalError.snowballHeaderText) && Intrinsics.areEqual(this.viewTypes, guestRetrievalError.viewTypes) && Intrinsics.areEqual(this.error, guestRetrievalError.error) && Intrinsics.areEqual(this.loaderConfig, guestRetrievalError.loaderConfig) && this.goBackOnDismiss == guestRetrievalError.goBackOnDismiss && Intrinsics.areEqual(this.throwable, guestRetrievalError.throwable) && Intrinsics.areEqual(this.retryTask, guestRetrievalError.retryTask);
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @NotNull
            public final TextWithAccessibility getSnowballHeaderText() {
                return this.snowballHeaderText;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((((((((this.snowballHeaderText.hashCode() * 31) + this.viewTypes.hashCode()) * 31) + this.error.hashCode()) * 31) + this.loaderConfig.hashCode()) * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestRetrievalError(snowballHeaderText=" + this.snowballHeaderText + ", viewTypes=" + this.viewTypes + ", error=" + this.error + ", loaderConfig=" + this.loaderConfig + ", goBackOnDismiss=" + this.goBackOnDismiss + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "isUnderMaxPartySize", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "", "accessibilityMessage", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;ILjava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityFocusId", "()I", "getAccessibilityMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            public static final int $stable = 8;
            private final int accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;
            private final boolean isContinueEnabled;
            private final boolean isUnderMaxPartySize;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(boolean z, @NotNull List<? extends MADiffUtilAdapterItem> list, int i, @NotNull String str, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityMessage");
                this.isUnderMaxPartySize = z;
                this.viewTypes = list;
                this.accessibilityFocusId = i;
                this.accessibilityMessage = str;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, boolean z, List list, int i, String str, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    z = guestSelected.isUnderMaxPartySize;
                }
                if ((i2 & 2) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i2 & 4) != 0) {
                    i = guestSelected.accessibilityFocusId;
                }
                if ((i2 & 8) != 0) {
                    str = guestSelected.accessibilityMessage;
                }
                if ((i2 & 16) != 0) {
                    z2 = guestSelected.isContinueEnabled;
                }
                boolean z3 = z2;
                int i3 = i;
                return guestSelected.copy(z, list, i3, str, z3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsUnderMaxPartySize() {
                return this.isUnderMaxPartySize;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final GuestSelected copy(boolean isUnderMaxPartySize, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, int accessibilityFocusId, @NotNull String accessibilityMessage, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new GuestSelected(isUnderMaxPartySize, viewTypes, accessibilityFocusId, accessibilityMessage, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return this.isUnderMaxPartySize == guestSelected.isUnderMaxPartySize && Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && this.accessibilityFocusId == guestSelected.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityMessage, guestSelected.accessibilityMessage) && this.isContinueEnabled == guestSelected.isContinueEnabled;
            }

            public final int getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((((Boolean.hashCode(this.isUnderMaxPartySize) * 31) + this.viewTypes.hashCode()) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityMessage.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            public final boolean isUnderMaxPartySize() {
                return this.isUnderMaxPartySize;
            }

            @NotNull
            public String toString() {
                return "GuestSelected(isUnderMaxPartySize=" + this.isUnderMaxPartySize + ", viewTypes=" + this.viewTypes + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isContinueEnabled", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;
            private final boolean isContinueEnabled;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull TextWithAccessibility textWithAccessibility) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                this.viewTypes = list;
                this.isContinueEnabled = z;
                this.screenTitle = textWithAccessibility;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, boolean z, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = resumeScreenState.isContinueEnabled;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = resumeScreenState.screenTitle;
                }
                return resumeScreenState.copy(list, z, textWithAccessibility);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isContinueEnabled, @NotNull TextWithAccessibility screenTitle) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                return new ResumeScreenState(viewTypes, isContinueEnabled, screenTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && this.isContinueEnabled == resumeScreenState.isContinueEnabled && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle);
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isContinueEnabled)) * 31) + this.screenTitle.hashCode();
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", isContinueEnabled=" + this.isContinueEnabled + ", screenTitle=" + this.screenTitle + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionFullScreenLoaderConfig = screenContentObtained.loaderConfig;
                }
                return screenContentObtained.copy(textWithAccessibility, orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new ScreenContentObtained(screenTitle, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.loaderConfig, screenContentObtained.loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (this.screenTitle.hashCode() * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "isAllSelected", "", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityText", "", "isContinueEnabled", "<init>", "(ZLjava/util/List;Ljava/lang/String;Z)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;
            private final boolean isAllSelected;
            private final boolean isContinueEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(boolean z, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.isAllSelected = z;
                this.viewTypes = list;
                this.accessibilityText = str;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, boolean z, List list, String str, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = selectAllSelected.isAllSelected;
                }
                if ((i & 2) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 4) != 0) {
                    str = selectAllSelected.accessibilityText;
                }
                if ((i & 8) != 0) {
                    z2 = selectAllSelected.isContinueEnabled;
                }
                return selectAllSelected.copy(z, list, str, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final SelectAllSelected copy(boolean isAllSelected, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull String accessibilityText, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                return new SelectAllSelected(isAllSelected, viewTypes, accessibilityText, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return this.isAllSelected == selectAllSelected.isAllSelected && Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && Intrinsics.areEqual(this.accessibilityText, selectAllSelected.accessibilityText) && this.isContinueEnabled == selectAllSelected.isContinueEnabled;
            }

            @NotNull
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((Boolean.hashCode(this.isAllSelected) * 31) + this.viewTypes.hashCode()) * 31) + this.accessibilityText.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            public final boolean isAllSelected() {
                return this.isAllSelected;
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(isAllSelected=" + this.isAllSelected + ", viewTypes=" + this.viewTypes + ", accessibilityText=" + this.accessibilityText + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        public /* synthetic */ UIState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(z);
        }

        /* JADX INFO: renamed from: isContinueEnabled, reason: from getter */
        public boolean getIsContinueEnabled() {
            return this.isContinueEnabled;
        }

        private UIState(boolean z) {
            this.isContinueEnabled = z;
        }

        public /* synthetic */ UIState(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, null);
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "goBackOnDismiss", "", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "isContinueEnabled", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Z)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getGoBackOnDismiss", "()Z", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;
            private final boolean isContinueEnabled;

            @Nullable
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, boolean z, @Nullable OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, @NotNull Throwable th, @NotNull Function0<Unit> function0, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.error = orionErrors;
                this.goBackOnDismiss = z;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.throwable = th;
                this.retryTask = function0;
                this.isContinueEnabled = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.error;
                }
                if ((i & 2) != 0) {
                    z = error.goBackOnDismiss;
                }
                if ((i & 4) != 0) {
                    orionFullScreenLoaderConfig = error.loaderConfig;
                }
                if ((i & 8) != 0) {
                    th = error.throwable;
                }
                if ((i & 16) != 0) {
                    function0 = error.retryTask;
                }
                if ((i & 32) != 0) {
                    z2 = error.isContinueEnabled;
                }
                Function0 function1 = function0;
                boolean z3 = z2;
                return error.copy(orionErrors, z, orionFullScreenLoaderConfig, th, function1, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.retryTask;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors error, boolean goBackOnDismiss, @Nullable OrionFullScreenLoaderConfig loaderConfig, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new Error(error, goBackOnDismiss, loaderConfig, throwable, retryTask, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.error, error.error) && this.goBackOnDismiss == error.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, error.loaderConfig) && Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.retryTask, error.retryTask) && this.isContinueEnabled == error.isContinueEnabled;
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((this.error.hashCode() * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = this.loaderConfig;
                return ((((((iHashCode + (orionFullScreenLoaderConfig == null ? 0 : orionFullScreenLoaderConfig.hashCode())) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel.UIState
            /* JADX INFO: renamed from: isContinueEnabled */
            public boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : orionFullScreenLoaderConfig, th, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0, (i & 32) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$initFlow$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, OrionPartySelectionViewModel.class, "onAddAGuestClicked", "onAddAGuestClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m688invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m688invoke() {
            ((OrionPartySelectionViewModel) ((CallableReference) this).receiver).onAddAGuestClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$onGuestEligibilityReceived$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, OrionPartySelectionViewModel.class, "retrieveGuestsEligibility", "retrieveGuestsEligibility()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m689invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m689invoke() {
            ((OrionPartySelectionViewModel) ((CallableReference) this).receiver).retrieveGuestsEligibility();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$retrieveAllGuests$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$retrieveAllGuests$1", f = "OrionPartySelectionViewModel.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPartySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartySelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$retrieveAllGuests$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,631:1\n1761#2,3:632\n*S KotlinDebug\n*F\n+ 1 OrionPartySelectionViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$retrieveAllGuests$1\n*L\n413#1:632,3\n*E\n"})
    static final class C01361 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceCacheUpdate;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$retrieveAllGuests$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00031 extends AdaptedFunctionReference implements Function0<Unit> {
            C00031(Object obj) {
                super(0, obj, OrionPartySelectionViewModel.class, "retrieveAllGuests", "retrieveAllGuests(Z)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m690invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m690invoke() {
                OrionPartySelectionViewModel.retrieveAllGuests$default((OrionPartySelectionViewModel) ((AdaptedFunctionReference) this).receiver, false, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01361(boolean z, Continuation<? super C01361> continuation) {
            super(2, continuation);
            this.$forceCacheUpdate = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPartySelectionViewModel.this.new C01361(this.$forceCacheUpdate, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object guests$default;
            int i;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGuestsRepository orionGuestsRepository = OrionPartySelectionViewModel.this.orionGuestsRepository;
                String str2 = OrionPartySelectionViewModel.this.parkId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkId");
                    str2 = null;
                }
                OrionPartySelectionNavData orionPartySelectionNavData = OrionPartySelectionViewModel.this.navData;
                if (orionPartySelectionNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPartySelectionNavData = null;
                }
                String productId = orionPartySelectionNavData.getProductId();
                OrionPartySelectionNavData orionPartySelectionNavData2 = OrionPartySelectionViewModel.this.navData;
                if (orionPartySelectionNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPartySelectionNavData2 = null;
                }
                OrionProductType productType = orionPartySelectionNavData2.getProductType();
                OrionPartySelectionNavData orionPartySelectionNavData3 = OrionPartySelectionViewModel.this.navData;
                if (orionPartySelectionNavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPartySelectionNavData3 = null;
                }
                OrionFacilityInfo facilityInfo = orionPartySelectionNavData3.getFacilityInfo();
                String id = facilityInfo != null ? facilityInfo.getId() : null;
                boolean z = this.$forceCacheUpdate;
                this.label = 1;
                guests$default = OrionGuestsRepository.getGuests$default(orionGuestsRepository, str2, productId, productType, id, z, false, (String) null, this, 96, (Object) null);
                if (guests$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                guests$default = obj;
            }
            Result.Success success = (Result) guests$default;
            if (success instanceof Result.Success) {
                OrionGuests orionGuests = (OrionGuests) success.getData();
                OrionPartySelectionViewModel.this.segments = orionGuests.getSegments();
                OrionPartySelectionViewModel.this.primaryGuestId = orionGuests.getPrimaryGuestId();
                OrionPartySelectionViewModel.this.maxPartyLimiter.setSelectionLimit(orionGuests.getSelectionLimit());
                OrionPartySelectionViewModel orionPartySelectionViewModel = OrionPartySelectionViewModel.this;
                orionPartySelectionViewModel.allIneligible = orionPartySelectionViewModel.gustMapper.map(orionGuests.getIneligibleGuests());
                OrionGenieOnboarding orionGenieOnboarding = OrionPartySelectionViewModel.this.orionGenieOnboarding;
                String str3 = OrionPartySelectionViewModel.this.parkId;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkId");
                    Unit unit = Unit.INSTANCE;
                    str3 = unit != null ? (String) unit : "";
                }
                boolean zIsParkOnboarded = orionGenieOnboarding.isParkOnboarded(str3);
                List listPlus = CollectionsKt.plus(CollectionsKt.plus(orionGuests.getEligibleGuests(), orionGuests.getIneligibleGuests()), orionGuests.getNeedsGenieGuests());
                List ineligibleGuests = orionGuests.getIneligibleGuests();
                List eligibleGuests = orionGuests.getEligibleGuests();
                if (!(eligibleGuests instanceof Collection) || !eligibleGuests.isEmpty()) {
                    Iterator it = eligibleGuests.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = 0;
                            break;
                        }
                        if (((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()).isAccountHolder()) {
                            i = 1;
                            break;
                        }
                    }
                } else {
                    i = 0;
                    break;
                }
                String ineligibleReasonGroup = OrionPartySelectionViewModel.this.accessibilityEligibleGuestHelper.getIneligibleReasonGroup(orionGuests.getIneligibleGuests());
                OrionPartyAnalyticsManager orionPartyAnalyticsManager = OrionPartySelectionViewModel.this.analyticsManager;
                int size = orionGuests.getEligibleGuests().size();
                int size2 = ineligibleGuests.size();
                int size3 = listPlus.size();
                LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(OrionPartySelectionViewModel.this.time);
                String str4 = OrionPartySelectionViewModel.this.parkName;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkName");
                    str = null;
                } else {
                    str = str4;
                }
                OrionPartySelectionNavData orionPartySelectionNavData4 = OrionPartySelectionViewModel.this.navData;
                if (orionPartySelectionNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPartySelectionNavData4 = null;
                }
                OrionFacilityInfo facilityInfo2 = orionPartySelectionNavData4.getFacilityInfo();
                orionPartyAnalyticsManager.trackStateChoosePartyScreenLoad(size, size2, i, size3, zIsParkOnboarded, i, "0.00", localDateTime, str, facilityInfo2 == null ? new OrionFacilityInfo("", "", null, 4, null) : facilityInfo2, ineligibleReasonGroup);
                OrionPartySelectionViewModel orionPartySelectionViewModel2 = OrionPartySelectionViewModel.this;
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper = orionPartySelectionViewModel2.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = OrionPartySelectionViewModel.this.screenContent;
                if (orionPartySelectionScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent2 = null;
                }
                List<OrionPartySelectUIModel> map = orionGuestToOrionPartySelectUIMapper.map(orionPartySelectionScreenContent2, orionGuests.getEligibleGuests(), OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.OnlyAccountHolderSelected.INSTANCE);
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper2 = OrionPartySelectionViewModel.this.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = OrionPartySelectionViewModel.this.screenContent;
                if (orionPartySelectionScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent3 = null;
                }
                List<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel> needsGenieGuests = orionGuests.getNeedsGenieGuests();
                OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.NoGuestsSelected noGuestsSelected = OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.NoGuestsSelected.INSTANCE;
                List<OrionPartySelectUIModel> map2 = orionGuestToOrionPartySelectUIMapper2.map(orionPartySelectionScreenContent3, needsGenieGuests, noGuestsSelected);
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper3 = OrionPartySelectionViewModel.this.mapper;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent4 = OrionPartySelectionViewModel.this.screenContent;
                if (orionPartySelectionScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionPartySelectionScreenContent = orionPartySelectionScreenContent4;
                }
                orionPartySelectionViewModel2.onAllGuestsReceived(map, map2, orionGuestToOrionPartySelectUIMapper3.map(orionPartySelectionScreenContent, orionGuests.getIneligibleGuests(), noGuestsSelected), orionGuests.getSegments());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionErrors.General general = new OrionErrors.General(true);
                OrionPartySelectionViewModel.this.handleException(new IllegalStateException("Guests Retrieval Error: Result Failure"));
                OrionPartySelectionViewModel.this.analyticsManager.trackActionUserAlert(general, 0);
                OrionPartySelectionViewModel orionPartySelectionViewModel3 = OrionPartySelectionViewModel.this;
                OrionPartySelectionScreenContent orionPartySelectionScreenContent5 = orionPartySelectionViewModel3.screenContent;
                if (orionPartySelectionScreenContent5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionPartySelectionScreenContent5 = null;
                }
                OrionPartySelectionScreenContent.PartySelectionGate unableToRetrieveGuestsMessage = orionPartySelectionScreenContent5.getUnableToRetrieveGuestsMessage();
                OrionPartySelectionScreenContent orionPartySelectionScreenContent6 = OrionPartySelectionViewModel.this.screenContent;
                if (orionPartySelectionScreenContent6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionPartySelectionScreenContent = orionPartySelectionScreenContent6;
                }
                orionPartySelectionViewModel3.onUnableToRetrieveGuests(unableToRetrieveGuestsMessage, general, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null), ((Result.Failure) success).getException(), new C00031(OrionPartySelectionViewModel.this));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$retrieveGuestsEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel$retrieveGuestsEligibility$1", f = "OrionPartySelectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01371(Continuation<? super C01371> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPartySelectionViewModel.this.new C01371(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionPartySelectionViewModel.this.onGuestEligibilityReceived();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPartySelectionViewModel(@NotNull x xVar, @NotNull OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, @NotNull OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, @NotNull OrionPartyManager orionPartyManager, @NotNull l lVar, @NotNull o oVar, @NotNull OrionGuestsRepository orionGuestsRepository, @NotNull OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, @NotNull OrionGuestToOrionGuestUi orionGuestToOrionGuestUi, @NotNull OrionPartyAnalyticsManager orionPartyAnalyticsManager, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull MAScreenContentRepository<OrionPartySelectionScreenContent> mAScreenContentRepository, @NotNull OrionMaxPartyLimiter orionMaxPartyLimiter, @NotNull OrionPartyProductFlowFactory orionPartyProductFlowFactory, @NotNull OrionPartySelectionNavOutputs orionPartySelectionNavOutputs, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPartyViewTypeFactoryProvider, "screenFactoryProvider");
        Intrinsics.checkNotNullParameter(orionUnableToDisplayScreenFactory, "unableToDisplayScreenFactory");
        Intrinsics.checkNotNullParameter(orionPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGuestsRepository, "orionGuestsRepository");
        Intrinsics.checkNotNullParameter(orionGuestToOrionPartySelectUIMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionGuestToOrionGuestUi, "gustMapper");
        Intrinsics.checkNotNullParameter(orionPartyAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        Intrinsics.checkNotNullParameter(mAScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionMaxPartyLimiter, "maxPartyLimiter");
        Intrinsics.checkNotNullParameter(orionPartyProductFlowFactory, "productFlowFactory");
        Intrinsics.checkNotNullParameter(orionPartySelectionNavOutputs, "orionPartySelectionNavOutputs");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "accessibilityEligibleGuestHelper");
        this.time = xVar;
        this.screenFactoryProvider = orionPartyViewTypeFactoryProvider;
        this.unableToDisplayScreenFactory = orionUnableToDisplayScreenFactory;
        this.partyManager = orionPartyManager;
        this.facilityRepository = lVar;
        this.crashHelper = oVar;
        this.orionGuestsRepository = orionGuestsRepository;
        this.mapper = orionGuestToOrionPartySelectUIMapper;
        this.gustMapper = orionGuestToOrionGuestUi;
        this.analyticsManager = orionPartyAnalyticsManager;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.contentRepository = mAScreenContentRepository;
        this.maxPartyLimiter = orionMaxPartyLimiter;
        this.productFlowFactory = orionPartyProductFlowFactory;
        this.orionPartySelectionNavOutputs = orionPartySelectionNavOutputs;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.accessibilityEligibleGuestHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Set<OrionGuestModel> getConflictedGuests() throws NoWhenBranchMatchedException {
        OrionGuestModel orionGuestModelTransformOrionChoosePartyGuestModelIntoOrionGuestModel;
        Set<OrionPartyUIModel> selectedParty = this.partyManager.getSelectedParty();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
        for (OrionPartyUIModel orionPartyUIModel : selectedParty) {
            OrionPartyUIModel.OrionEligibilityState eligibilityState = orionPartyUIModel.getEligibilityState();
            if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.Eligible) {
                orionGuestModelTransformOrionChoosePartyGuestModelIntoOrionGuestModel = OrionGuestTransformers.INSTANCE.transformOrionChoosePartyGuestModelIntoOrionGuestModel(orionPartyUIModel, OrionConflictType.INSTANCE.getELIGIBLE());
            } else {
                if (!(eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible)) {
                    throw new NoWhenBranchMatchedException();
                }
                orionGuestModelTransformOrionChoosePartyGuestModelIntoOrionGuestModel = OrionGuestTransformers.INSTANCE.transformOrionChoosePartyGuestModelIntoOrionGuestModel(orionPartyUIModel, new OrionConflictType(((OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState).getNotEligibleReason()));
            }
            arrayList.add(orionGuestModelTransformOrionChoosePartyGuestModelIntoOrionGuestModel);
        }
        return CollectionsKt.toSet(arrayList);
    }

    private final OrionPartyGuestListProvider.DefaultPartyGuestListProvider getDefaultPartyGuestListProvider() {
        return new OrionPartyGuestListProvider.DefaultPartyGuestListProvider(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), SetsKt.plus(this.partyManager.getNeedsGeniePlusGuests(), this.partyManager.getNotEligibleGuests()));
    }

    private final GuestEligibilityState getEligibilityState(String activeGuestId, Set<OrionGuestModel> orionGuests) {
        String str;
        String str2;
        String str3;
        String str4;
        if (isAllEligible(orionGuests)) {
            OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
            if (orionPartyProductFlow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productFlow");
                orionPartyProductFlow = null;
            }
            String text = orionPartyProductFlow.toProductName().getText();
            String str5 = this.parkName;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkName");
                str3 = null;
            } else {
                str3 = str5;
            }
            String str6 = this.parkId;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkId");
                str4 = null;
            } else {
                str4 = str6;
            }
            return new GuestEligibilityState.AllEligible(activeGuestId, orionGuests, text, str3, str4);
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow2 = null;
        }
        String text2 = orionPartyProductFlow2.toProductName().getText();
        String str7 = this.parkName;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkName");
            str = null;
        } else {
            str = str7;
        }
        String str8 = this.parkId;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkId");
            str2 = null;
        } else {
            str2 = str8;
        }
        return new GuestEligibilityState.InEligibleFound(activeGuestId, orionGuests, text2, str, str2, this.segments);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getProductCode(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) throws NoWhenBranchMatchedException {
        String id;
        OrionPartySelectionNavData orionPartySelectionNavData = null;
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            OrionPartySelectionNavData orionPartySelectionNavData2 = this.navData;
            if (orionPartySelectionNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionPartySelectionNavData = orionPartySelectionNavData2;
            }
            OrionFacilityInfo facilityInfo = orionPartySelectionNavData.getFacilityInfo();
            return (facilityInfo == null || (id = facilityInfo.getId()) == null) ? "" : id;
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            return OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE;
        }
        if (!(productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionPartySelectionNavData orionPartySelectionNavData3 = this.navData;
        if (orionPartySelectionNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionPartySelectionNavData = orionPartySelectionNavData3;
        }
        String productId = orionPartySelectionNavData.getProductId();
        return productId == null ? "" : productId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleException(Exception exception) {
        this.crashHelper.recordHandledException(exception);
    }

    private final boolean hasSelectedGuests(int selectedCount) {
        return selectedCount > 0;
    }

    static /* synthetic */ boolean hasSelectedGuests$default(OrionPartySelectionViewModel orionPartySelectionViewModel, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionPartySelectionViewModel.partyManager.getSelectedPartyCount();
        }
        return orionPartySelectionViewModel.hasSelectedGuests(i);
    }

    private final boolean isAllEligible(Set<OrionGuestModel> orionGuests) {
        Set<OrionGuestModel> set = orionGuests;
        if ((set instanceof Collection) && set.isEmpty()) {
            return true;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(((OrionGuestModel) it.next()).getConflictType(), OrionConflictType.INSTANCE.getELIGIBLE())) {
                return false;
            }
        }
        return true;
    }

    private final boolean isAllGuestsSelected(int selectedCount) {
        int allSelectableGuestsCount = this.partyManager.getAllSelectableGuestsCount();
        return selectedCount == allSelectableGuestsCount && allSelectableGuestsCount > 0;
    }

    static /* synthetic */ boolean isAllGuestsSelected$default(OrionPartySelectionViewModel orionPartySelectionViewModel, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionPartySelectionViewModel.partyManager.getSelectedPartyCount();
        }
        return orionPartySelectionViewModel.isAllGuestsSelected(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(GuestEligibilityState guestEligibilityState) throws NoWhenBranchMatchedException {
        Set<OrionGuestModel> setEmptySet;
        OrionPartySelectionNavData orionPartySelectionNavData = null;
        if (guestEligibilityState instanceof GuestEligibilityState.AllEligible) {
            OrionPartySelectionNavOutputs orionPartySelectionNavOutputs = this.orionPartySelectionNavOutputs;
            GuestEligibilityState.AllEligible allEligible = (GuestEligibilityState.AllEligible) guestEligibilityState;
            String activeGuestId = allEligible.getActiveGuestId();
            OrionPartySelectionNavData orionPartySelectionNavData2 = this.navData;
            if (orionPartySelectionNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData2 = null;
            }
            OrionProductType productType = orionPartySelectionNavData2.getProductType();
            OrionPartySelectionNavData orionPartySelectionNavData3 = this.navData;
            if (orionPartySelectionNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData3 = null;
            }
            String productId = orionPartySelectionNavData3.getProductId();
            Set<OrionGuestModel> orionGuests = allEligible.getOrionGuests();
            String attractionName = allEligible.getAttractionName();
            String parkName = allEligible.getParkName();
            String parkId = allEligible.getParkId();
            OrionPartySelectionNavData orionPartySelectionNavData4 = this.navData;
            if (orionPartySelectionNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData4 = null;
            }
            OrionFacilityInfo facilityInfo = orionPartySelectionNavData4.getFacilityInfo();
            OrionPartySelectionNavData orionPartySelectionNavData5 = this.navData;
            if (orionPartySelectionNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData5 = null;
            }
            LocalTime availTime = orionPartySelectionNavData5.getAvailTime();
            OrionPartySelectionNavData orionPartySelectionNavData6 = this.navData;
            if (orionPartySelectionNavData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData6 = null;
            }
            String completionDeepLink = orionPartySelectionNavData6.getCompletionDeepLink();
            OrionPartySelectionNavData orionPartySelectionNavData7 = this.navData;
            if (orionPartySelectionNavData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData7 = null;
            }
            String geniePlusCompletionDeepLink = orionPartySelectionNavData7.getGeniePlusCompletionDeepLink();
            OrionPartySelectionNavData orionPartySelectionNavData8 = this.navData;
            if (orionPartySelectionNavData8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionPartySelectionNavData8 = null;
            }
            boolean zIsOnboarded = orionPartySelectionNavData8.isOnboarded();
            OrionPartySelectionNavData orionPartySelectionNavData9 = this.navData;
            if (orionPartySelectionNavData9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionPartySelectionNavData = orionPartySelectionNavData9;
            }
            orionPartySelectionNavOutputs.partySelectedAllEligible(activeGuestId, productType, productId, orionGuests, attractionName, parkName, parkId, facilityInfo, availTime, completionDeepLink, geniePlusCompletionDeepLink, zIsOnboarded, orionPartySelectionNavData.getSegments(), SetsKt.emptySet());
            return;
        }
        if (!(guestEligibilityState instanceof GuestEligibilityState.InEligibleFound)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionPartySelectionNavOutputs orionPartySelectionNavOutputs2 = this.orionPartySelectionNavOutputs;
        GuestEligibilityState.InEligibleFound inEligibleFound = (GuestEligibilityState.InEligibleFound) guestEligibilityState;
        String activeGuestId2 = inEligibleFound.getActiveGuestId();
        OrionPartySelectionNavData orionPartySelectionNavData10 = this.navData;
        if (orionPartySelectionNavData10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData10 = null;
        }
        OrionProductType productType2 = orionPartySelectionNavData10.getProductType();
        OrionPartySelectionNavData orionPartySelectionNavData11 = this.navData;
        if (orionPartySelectionNavData11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData11 = null;
        }
        String productId2 = orionPartySelectionNavData11.getProductId();
        Set<OrionGuestModel> orionGuests2 = inEligibleFound.getOrionGuests();
        String attractionName2 = inEligibleFound.getAttractionName();
        String parkName2 = inEligibleFound.getParkName();
        String parkId2 = inEligibleFound.getParkId();
        OrionPartySelectionNavData orionPartySelectionNavData12 = this.navData;
        if (orionPartySelectionNavData12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData12 = null;
        }
        OrionFacilityInfo facilityInfo2 = orionPartySelectionNavData12.getFacilityInfo();
        OrionPartySelectionNavData orionPartySelectionNavData13 = this.navData;
        if (orionPartySelectionNavData13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData13 = null;
        }
        LocalTime availTime2 = orionPartySelectionNavData13.getAvailTime();
        OrionPartySelectionNavData orionPartySelectionNavData14 = this.navData;
        if (orionPartySelectionNavData14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData14 = null;
        }
        String completionDeepLink2 = orionPartySelectionNavData14.getCompletionDeepLink();
        OrionPartySelectionNavData orionPartySelectionNavData15 = this.navData;
        if (orionPartySelectionNavData15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData15 = null;
        }
        String geniePlusCompletionDeepLink2 = orionPartySelectionNavData15.getGeniePlusCompletionDeepLink();
        OrionPartySelectionNavData orionPartySelectionNavData16 = this.navData;
        if (orionPartySelectionNavData16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionPartySelectionNavData = orionPartySelectionNavData16;
        }
        boolean zIsOnboarded2 = orionPartySelectionNavData.isOnboarded();
        List<OrionSegment> segments = inEligibleFound.getSegments();
        List<OrionGuestModel> list = this.allIneligible;
        if (list == null || (setEmptySet = CollectionsKt.toSet(list)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        orionPartySelectionNavOutputs2.partySelectedIneligibleFound(activeGuestId2, productType2, productId2, orionGuests2, attractionName2, parkName2, parkId2, facilityInfo2, availTime2, completionDeepLink2, geniePlusCompletionDeepLink2, zIsOnboarded2, segments, setEmptySet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddAGuestClicked() {
        this.orionPartySelectionNavOutputs.launchAddAGuest(this.deepLinkFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAllGuestsReceived(List<OrionPartySelectUIModel> eligibleGuests, List<OrionPartySelectUIModel> needsGenieGuests, List<OrionPartySelectUIModel> ineligibleGuests, List<OrionSegment> segments) {
        this.partyManager.initPartyManager(eligibleGuests, needsGenieGuests, ineligibleGuests);
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.screenFactory;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        this.stateLiveData.setValue(new UIState.AllGuestsRetrieved(orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider()), isAllGuestsSelected$default(this, 0, 1, null), hasSelectedGuests$default(this, 0, 1, null), segments));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onContinuePressed$lambda$0(OrionPartySelectionViewModel orionPartySelectionViewModel) {
        orionPartySelectionViewModel.retrieveGuestsEligibility();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onGuestEligibilityReceived() throws NoWhenBranchMatchedException {
        this.stateLiveData.setValue(UIState.GuestEligibilityReceived.INSTANCE);
        try {
            Set<OrionGuestModel> conflictedGuests = getConflictedGuests();
            String str = this.primaryGuestId;
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            navigateToNextScreen(getEligibilityState(str, conflictedGuests));
        } catch (Exception e) {
            OrionErrors.EligibilityRetrievalFailure eligibilityRetrievalFailure = new OrionErrors.EligibilityRetrievalFailure(true);
            handleException(e);
            this.analyticsManager.trackActionUserAlert(eligibilityRetrievalFailure, this.partyManager.getSelectedPartyCount());
            r0<UIState> r0Var = this.stateLiveData;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent = this.screenContent;
            if (orionPartySelectionScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionPartySelectionScreenContent = null;
            }
            r0Var.setValue(new UIState.Error(eligibilityRetrievalFailure, false, new OrionFullScreenLoaderConfig(true, orionPartySelectionScreenContent.getLoader().getText(), R.style.DefaultFadeinAndOutAnimation, null, null, null, 56, null), e, new AnonymousClass1(this), true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUnableToRetrieveGuests(OrionPartySelectionScreenContent.PartySelectionGate content, OrionErrors error, OrionFullScreenLoaderConfig loaderConfig, Throwable throwable, Function0<Unit> retryTask) {
        this.stateLiveData.setValue(new UIState.GuestRetrievalError(content.getPageTitle(), this.unableToDisplayScreenFactory.getScreen(new OrionUnableToDisplayScreenFactory.ScreenConfig(content.getInformationMessage().getAssetType(), content.getInformationMessage().getText())), error, loaderConfig, true, throwable, retryTask));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUnderMaxPartySizeVerified(Function0<Unit> task) throws NoWhenBranchMatchedException {
        Set<OrionPartyUIModel> selectedParty = this.partyManager.getSelectedParty();
        boolean z = false;
        if (!(selectedParty instanceof Collection) || !selectedParty.isEmpty()) {
            Iterator<T> it = selectedParty.iterator();
            while (it.hasNext()) {
                if (((OrionPartyUIModel) it.next()).isAccountHolder()) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = z;
        OrionPartyAnalyticsManager orionPartyAnalyticsManager = this.analyticsManager;
        int size = this.partyManager.getEntireParty().size();
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
        OrionPartySelectionNavData orionPartySelectionNavData = this.navData;
        if (orionPartySelectionNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPartySelectionNavData = null;
        }
        OrionFacilityInfo facilityInfo = orionPartySelectionNavData.getFacilityInfo();
        orionPartyAnalyticsManager.trackActionContinueCTA(size, selectedPartyCount, z2, "0.00", localDateTime, facilityInfo == null ? new OrionFacilityInfo("", "", null, 4, null) : facilityInfo);
        MaxPartyState maxPartyStateCalculateMaxPartyState = this.maxPartyLimiter.calculateMaxPartyState(this.partyManager.getSelectedPartyCount());
        if (Intrinsics.areEqual(maxPartyStateCalculateMaxPartyState, MaxPartyState.BelowLimit.INSTANCE)) {
            task.invoke();
        } else {
            if (!(maxPartyStateCalculateMaxPartyState instanceof MaxPartyState.AboveLimit)) {
                throw new NoWhenBranchMatchedException();
            }
            MaxPartyState.AboveLimit aboveLimit = (MaxPartyState.AboveLimit) maxPartyStateCalculateMaxPartyState;
            OrionErrors.PartyLimitReached partyLimitReached = new OrionErrors.PartyLimitReached(aboveLimit.getSizeLimit());
            this.analyticsManager.trackActionMaxPartySizeExceeded(partyLimitReached, this.partyManager.getSelectedPartyCount(), aboveLimit.getSizeLimit());
            this.stateLiveData.setValue(new UIState.Error(partyLimitReached, false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, true, 20, null));
        }
    }

    private final void retrieveAllGuests(boolean forceCacheUpdate) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01361(forceCacheUpdate, null), 3, (Object) null);
    }

    static /* synthetic */ void retrieveAllGuests$default(OrionPartySelectionViewModel orionPartySelectionViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        orionPartySelectionViewModel.retrieveAllGuests(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveGuestsEligibility() {
        r0<UIState> r0Var = this.stateLiveData;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = this.screenContent;
        if (orionPartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent = null;
        }
        r0Var.setValue(new UIState.Loading(new OrionFullScreenLoaderConfig(true, orionPartySelectionScreenContent.getLoader().getText(), R.style.DefaultFadeinAndOutAnimation, null, null, null, 56, null)));
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01371(null), 3, (Object) null);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull OrionPartySelectionNavData navData) {
        String ancestorThemePark;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow;
        String oneSourceParkId;
        Intrinsics.checkNotNullParameter(navData, "navData");
        Result.Failure screenContent = this.contentRepository.getScreenContent();
        if (screenContent instanceof Result.Failure) {
            this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, screenContent.getException(), null, hasSelectedGuests$default(this, 0, 1, null), 22, null));
            return;
        }
        if (!(screenContent instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        this.screenContent = (OrionPartySelectionScreenContent) ((Result.Success) screenContent).getData();
        r0<UIState> r0Var = this.stateLiveData;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = this.screenContent;
        if (orionPartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent = null;
        }
        TextWithAccessibility pageTitle = orionPartySelectionScreenContent.getPageTitle();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent2 = null;
        }
        r0Var.setValue(new UIState.ScreenContentObtained(pageTitle, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent2.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null)));
        this.navData = navData;
        OrionFacilityInfo facilityInfo = navData.getFacilityInfo();
        this.facility = facilityInfo != null ? this.facilityRepository.findWithId(facilityInfo.getDbId()) : null;
        OrionPartyProductFlowFactory orionPartyProductFlowFactory = this.productFlowFactory;
        OrionProductType productType = navData.getProductType();
        OrionFacilityInfo facilityInfo2 = navData.getFacilityInfo();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = this.screenContent;
        if (orionPartySelectionScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent3 = null;
        }
        TextWithAccessibility genieProductText = orionPartySelectionScreenContent3.getGenieProductText();
        OrionPartySelectionScreenContent orionPartySelectionScreenContent4 = this.screenContent;
        if (orionPartySelectionScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent4 = null;
        }
        this.productFlow = orionPartyProductFlowFactory.createProductFlow(productType, facilityInfo2, genieProductText, orionPartySelectionScreenContent4.getHeightRequirementAccessibility());
        Facility facility = this.facility;
        String str = "";
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        this.parkName = ancestorThemePark;
        Facility facility2 = this.facility;
        if (facility2 != null && (oneSourceParkId = FacilityExtensionsKt.getOneSourceParkId(facility2)) != null) {
            str = oneSourceParkId;
        }
        this.parkId = str;
        OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider = this.screenFactoryProvider;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent5 = this.screenContent;
        if (orionPartySelectionScreenContent5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionPartySelectionScreenContent5 = null;
        }
        this.screenFactory = orionPartyViewTypeFactoryProvider.getPartyScreenFactory(new OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CreateParty(orionPartySelectionScreenContent5, new AnonymousClass2(this)));
        OrionPartyAnalyticsManager orionPartyAnalyticsManager = this.analyticsManager;
        OrionFacilityInfo facilityInfo3 = navData.getFacilityInfo();
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow2 = null;
        }
        String productCode = getProductCode(orionPartyProductFlow2);
        LocalTime availTime = navData.getAvailTime();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        } else {
            orionPartyProductFlow = orionPartyProductFlow3;
        }
        orionPartyAnalyticsManager.init(facilityInfo3, productCode, availTime, localDate, orionPartyProductFlow);
        retrieveAllGuests$default(this, false, 1, null);
        this.isInitialized = true;
    }

    public final void onContinuePressed() {
        onUnderMaxPartySizeVerified(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.a
            public final Object invoke() {
                return OrionPartySelectionViewModel.onContinuePressed$lambda$0(this.a);
            }
        });
    }

    public final void onLinkAGuestResult(boolean isLinkingSuccess) {
        if (this.isInitialized) {
            OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
            if (!isLinkingSuccess) {
                this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, hasSelectedGuests$default(this, 0, 1, null), 22, null));
                return;
            }
            r0<UIState> r0Var = this.stateLiveData;
            OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
            if (orionPartySelectionScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionPartySelectionScreenContent2 = null;
            }
            TextWithAccessibility pageTitle = orionPartySelectionScreenContent2.getPageTitle();
            OrionPartySelectionScreenContent orionPartySelectionScreenContent3 = this.screenContent;
            if (orionPartySelectionScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionPartySelectionScreenContent = orionPartySelectionScreenContent3;
            }
            r0Var.setValue(new UIState.AddAGuestResult(pageTitle, new OrionFullScreenLoaderConfig(false, orionPartySelectionScreenContent.getLoader().getText(), R.style.OnlyFadeOutAnimation, null, null, null, 56, null)));
            retrieveAllGuests(true);
        }
    }

    public final void resumeFlow() {
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.screenFactory;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        r0<UIState> r0Var = this.stateLiveData;
        boolean zHasSelectedGuests$default = hasSelectedGuests$default(this, 0, 1, null);
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartySelectionScreenContent = orionPartySelectionScreenContent2;
        }
        r0Var.setValue(new UIState.ResumeScreenState(listCreate, zHasSelectedGuests$default, orionPartySelectionScreenContent.getPageTitle()));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.screenFactory;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent2 = this.screenContent;
        if (orionPartySelectionScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartySelectionScreenContent = orionPartySelectionScreenContent2;
        }
        String selectAllMessage = orionPartyAccessibilityEligibleGuestHelper.getSelectAllMessage(orionPartySelectionScreenContent.getSelectAllCta(), isSelected);
        boolean zHasSelectedGuests = hasSelectedGuests(this.partyManager.getSelectedPartyCount());
        this.stateLiveData.setValue(new UIState.SelectAllSelected(zHasSelectedGuests, listCreate, selectAllMessage, zHasSelectedGuests));
        this.analyticsManager.trackActionSelectAll(isSelected);
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String displayedText;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.partyManager.selectGuest(guestId, isSelected);
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        boolean zHasSelectedGuests = hasSelectedGuests(selectedPartyCount);
        OrionPartyViewTypeFactory orionPartyViewTypeFactory = this.screenFactory;
        OrionPartyAccessibilityScreenContent orionPartyAccessibilityScreenContent = null;
        if (orionPartyViewTypeFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenFactory");
            orionPartyViewTypeFactory = null;
        }
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        List<MADiffUtilAdapterItem> listCreate = orionPartyViewTypeFactory.create(orionPartyProductFlow, getDefaultPartyGuestListProvider());
        OrionPartySelectUIModel guest = this.partyManager.getGuest(guestId);
        if (guest == null || (displayedText = guest.getDisplayedText()) == null) {
            displayedText = "";
        }
        OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper = this.accessibilityEligibleGuestHelper;
        OrionPartyAccessibilityScreenContent orionPartyAccessibilityScreenContent2 = this.screenContent;
        if (orionPartyAccessibilityScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionPartyAccessibilityScreenContent = orionPartyAccessibilityScreenContent2;
        }
        this.stateLiveData.setValue(new UIState.GuestSelected(this.maxPartyLimiter.isBelowLimit(this.partyManager.getSelectedPartyCount()), listCreate, this.accessibilityEligibleGuestHelper.getFocusId(isSelected, selectedPartyCount), orionPartyAccessibilityEligibleGuestHelper.getGuestOnClickMessage(isSelected, displayedText, selectedPartyCount, orionPartyAccessibilityScreenContent), zHasSelectedGuests));
        this.analyticsManager.trackActionAddGuest(isSelected);
    }
}
