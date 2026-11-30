package com.disney.wdpro.ma.orion.ui.select_time;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.availability.InventorySoldOutException;
import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableHour;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesWithGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.model.OrionGuestsAndTimesModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibility;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.extensions.AdmissionTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.orion.ui.party.change.OrionChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.OrionSelectTimeAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectATimeNavData;
import com.disney.wdpro.ma.orion.ui.select_time.navigation.OrionSelectATimeNavOutputs;
import com.disney.wdpro.ma.orion.ui.select_time.views.hour.OrionHourFilterAdapter;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0004\u009c\u0001\u009d\u0001Bo\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010$J\u0018\u0010-\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b-\u0010(J\u000f\u0010.\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010+J\u001d\u00101\u001a\u00020 2\f\u00100\u001a\b\u0012\u0004\u0012\u00020)0/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020)H\u0002¢\u0006\u0004\b6\u0010+J\u0017\u00108\u001a\u00020)2\u0006\u00107\u001a\u000203H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J=\u0010C\u001a\u00020 *\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>`@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0>H\u0002¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\u00020 2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0>H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020)H\u0002¢\u0006\u0004\bG\u0010+J\u001d\u0010H\u001a\u00020 2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0>H\u0002¢\u0006\u0004\bH\u0010FJ\u000f\u0010I\u001a\u00020)H\u0002¢\u0006\u0004\bI\u0010+J\u0013\u0010L\u001a\u00020K*\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020)2\u0006\u0010N\u001a\u00020JH\u0002¢\u0006\u0004\bO\u0010PJ)\u0010U\u001a\u00020T*\n\u0012\u0004\u0012\u00020Q\u0018\u00010>2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u001dH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020)2\u0006\u0010W\u001a\u00020%H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020)2\u0006\u0010W\u001a\u00020JH\u0002¢\u0006\u0004\bZ\u0010PJ \u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u00050[j\b\u0012\u0004\u0012\u00020\u0005`\\H\u0082@¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020)H\u0002¢\u0006\u0004\b_\u0010+J'\u0010d\u001a\u00020)2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020%H\u0002¢\u0006\u0004\bd\u0010eJ\u0015\u0010h\u001a\u00020)2\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020)¢\u0006\u0004\bj\u0010+J\r\u0010k\u001a\u00020)¢\u0006\u0004\bk\u0010+J-\u0010n\u001a\u00020)2\u0006\u0010N\u001a\u00020J2\u0016\u0010m\u001a\u0012\u0012\u0004\u0012\u00020l0[j\b\u0012\u0004\u0012\u00020l`\\¢\u0006\u0004\bn\u0010oJ\u001b\u0010q\u001a\u00020)2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\bq\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010tR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010uR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010vR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010wR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010xR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010yR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010zR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010{R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010|R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010}R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010~R\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R'\u0010\u0084\u0001\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bg\u0010\u0086\u0001R\u0017\u0010`\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b`\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008b\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001f\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020A0>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001f\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010\u0090\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0092\u0001R\u0019\u0010N\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bN\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0094\u0001R\u0019\u0010\u0098\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0094\u0001R\u001a\u00107\u001a\t\u0012\u0004\u0012\u00020 0\u0099\u00018F¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;", "productAvailabilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCase;", "guestsAndTimesUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "planRepository", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "changePartyScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/select_time/navigation/OrionSelectATimeNavOutputs;", "selectATimeNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "guestsMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "guestsRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/OrionSelectTimeAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCase;Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/select_time/navigation/OrionSelectATimeNavOutputs;Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/OrionSelectTimeAnalyticsHelper;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "displayAllGuestsIneligibleState", "(Ljava/util/Set;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "displaySoldOutState", "()Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "", "productId", "fetchEligibleGuestsAndTimes", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "retryFetchAvailableGuestsAndTimes", "()V", "displayGuestsAndTimes", "fetchAvailability", "retryFetchAvailability", "Lkotlin/Function0;", "retryAction", "showUnableToDisplay", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "getPlanContainerState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "state", "sendPlansAnalytics", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;)V", "Lkotlinx/coroutines/f2;", "getPlans", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "currentViewTypes", "handlePlanSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result$Success;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "handlePlanFailure", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "retryPlansCall", "showPlansLoader", "onChangePartyCtaClicked", "Ljava/time/LocalTime;", "Ljava/time/LocalDateTime;", "toLocalDateTimeToday", "(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;", "timeSelected", "getTimeSelectionEligibilityForAProduct", "(Ljava/time/LocalTime;)V", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibility;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$ConflictTypes;", "conflicts", "", "containsOneOfTheseConflicts", "(Ljava/util/List;Ljava/util/Set;)Z", "hour", "onHourSelectionChanged", "(Ljava/lang/String;)V", "onTimeSelectionChanged", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetData", "screenContent", "", "ineligibleGuestsSize", "alertTitle", "sendUserAlertAnalytics", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;ILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;)V", "resumeFlow", "onContinueSelected", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "timeEligibilityResult", "continueWithEligibilityResult", "(Ljava/time/LocalTime;Lcom/disney/wdpro/ma/support/core/result/Result;)V", "updatedParty", "onPartyUpdated", "(Ljava/util/Set;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCase;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/select_time/navigation/OrionSelectATimeNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/OrionSelectTimeAnalyticsHelper;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableHour;", "availableTimes", "Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "planContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "existingViewTypes", "Ljava/util/List;", "eligibleGuests", "Ljava/util/Set;", "initialSelectedDisplayHour", "Ljava/lang/String;", "isContinueEnabled", "Z", "selectedHour", "Ljava/time/LocalTime;", "plansFetchedForSameHour", "isParkHopping", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "UiState", "ConflictTypes", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1761#2,3:811\n1761#2,3:814\n1573#2:817\n1604#2,4:818\n1761#2,3:822\n1563#2:825\n1634#2,3:826\n1563#2:829\n1634#2,3:830\n1563#2:833\n1634#2,3:834\n1563#2:837\n1634#2,2:838\n1761#2,3:840\n1761#2,3:843\n1636#2:846\n774#2:847\n865#2,2:848\n774#2:850\n865#2,2:851\n1563#2:853\n1634#2,3:854\n1563#2:857\n1634#2,3:858\n1563#2:861\n1634#2,3:862\n1563#2:865\n1634#2,3:866\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel\n*L\n322#1:811,3\n323#1:814,3\n324#1:817\n324#1:818,4\n339#1:822,3\n340#1:825\n340#1:826,3\n367#1:829\n367#1:830,3\n581#1:833\n581#1:834,3\n637#1:837\n637#1:838,2\n639#1:840,3\n643#1:843,3\n637#1:846\n683#1:847\n683#1:848,2\n684#1:850\n684#1:851,2\n716#1:853\n716#1:854,3\n717#1:857\n717#1:858,3\n725#1:861\n725#1:862,3\n741#1:865\n741#1:866,3\n*E\n"})
public final class OrionSelectATimeViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionSelectTimeAnalyticsHelper analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;
    private Map<String, OrionAvailableHour> availableTimes;

    @NotNull
    private final OrionChangePartyScreenNavigator changePartyScreenNavigator;

    @NotNull
    private final OrionScreenContentRepository<OrionSelectTimeScreenContent> contentRepository;

    @NotNull
    private Set<OrionGuestModel> eligibleGuests;

    @NotNull
    private List<? extends MADiffUtilAdapterItem> existingViewTypes;

    @NotNull
    private final OrionGetGuestsEligibilityAndTimesUseCase guestsAndTimesUseCase;

    @NotNull
    private final OrionGuestModelToMAPartyGuestModelMapper guestsMapper;

    @NotNull
    private final OrionEligibilityRepository guestsRepository;

    @NotNull
    private Set<OrionGuestModel> ineligibleGuests;

    @Nullable
    private String initialSelectedDisplayHour;
    private boolean isContinueEnabled;
    private boolean isParkHopping;
    private OrionSelectATimeNavData navData;

    @NotNull
    private MAReviewSelectionExpandedPlansListView.ContainerState planContainerState;

    @NotNull
    private final OrionPlanRepository planRepository;
    private boolean plansFetchedForSameHour;

    @NotNull
    private final OrionAvailabilityRepository productAvailabilityRepository;
    private OrionProductType productType;
    private OrionSelectTimeScreenContent screenContent;

    @NotNull
    private final OrionSelectATimeNavOutputs selectATimeNavOutputs;

    @Nullable
    private String selectedHour;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Nullable
    private LocalTime timeSelected;

    @NotNull
    private final OrionSelectATimeViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$ConflictTypes;", "", "<init>", "(Ljava/lang/String;I)V", "TOO_EARLY_FOR_PARK_HOPPING", "TOO_EARLY_FOR_FIRST_PARK", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum ConflictTypes {
        TOO_EARLY_FOR_PARK_HOPPING,
        TOO_EARLY_FOR_FIRST_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ConflictTypes> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "", "<init>", "()V", "Loading", "EnableContinue", "Error", "ScreenContentRetrieved", "TimesAndGuestsInfoAvailable", "ResumeScreenState", "AvailableTimesUpdated", "PlanStateUpdated", "AllGuestsIneligible", OrionCommonAnalyticsConstants.VALUE_SOLD_OUT, "UnableToDisplay", "TimeSelected", "GuestEligibilityResultReceived", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$AvailableTimesUpdated;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$EnableContinue;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$GuestEligibilityResultReceived;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$SoldOut;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$TimeSelected;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$TimesAndGuestsInfoAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$AvailableTimesUpdated;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AvailableTimesUpdated extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AvailableTimesUpdated(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AvailableTimesUpdated copy$default(AvailableTimesUpdated availableTimesUpdated, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = availableTimesUpdated.items;
                }
                return availableTimesUpdated.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final AvailableTimesUpdated copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new AvailableTimesUpdated(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AvailableTimesUpdated) && Intrinsics.areEqual(this.items, ((AvailableTimesUpdated) other).items);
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
                return "AvailableTimesUpdated(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$EnableContinue;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class EnableContinue extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final EnableContinue INSTANCE = new EnableContinue();

            private EnableContinue() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$GuestEligibilityResultReceived;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "timeSelected", "Ljava/time/LocalTime;", "result", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<init>", "(Ljava/time/LocalTime;Lcom/disney/wdpro/ma/support/core/result/Result;)V", "getTimeSelected", "()Ljava/time/LocalTime;", "getResult", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestEligibilityResultReceived extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final Result<GuestEligibilityResponse> result;

            @NotNull
            private final LocalTime timeSelected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestEligibilityResultReceived(@NotNull LocalTime localTime, @NotNull Result<GuestEligibilityResponse> result) {
                super(null);
                Intrinsics.checkNotNullParameter(localTime, "timeSelected");
                Intrinsics.checkNotNullParameter(result, "result");
                this.timeSelected = localTime;
                this.result = result;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestEligibilityResultReceived copy$default(GuestEligibilityResultReceived guestEligibilityResultReceived, LocalTime localTime, Result result, int i, Object obj) {
                if ((i & 1) != 0) {
                    localTime = guestEligibilityResultReceived.timeSelected;
                }
                if ((i & 2) != 0) {
                    result = guestEligibilityResultReceived.result;
                }
                return guestEligibilityResultReceived.copy(localTime, result);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalTime getTimeSelected() {
                return this.timeSelected;
            }

            @NotNull
            public final Result<GuestEligibilityResponse> component2() {
                return this.result;
            }

            @NotNull
            public final GuestEligibilityResultReceived copy(@NotNull LocalTime timeSelected, @NotNull Result<GuestEligibilityResponse> result) {
                Intrinsics.checkNotNullParameter(timeSelected, "timeSelected");
                Intrinsics.checkNotNullParameter(result, "result");
                return new GuestEligibilityResultReceived(timeSelected, result);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestEligibilityResultReceived)) {
                    return false;
                }
                GuestEligibilityResultReceived guestEligibilityResultReceived = (GuestEligibilityResultReceived) other;
                return Intrinsics.areEqual(this.timeSelected, guestEligibilityResultReceived.timeSelected) && Intrinsics.areEqual(this.result, guestEligibilityResultReceived.result);
            }

            @NotNull
            public final Result<GuestEligibilityResponse> getResult() {
                return this.result;
            }

            @NotNull
            public final LocalTime getTimeSelected() {
                return this.timeSelected;
            }

            public int hashCode() {
                return (this.timeSelected.hashCode() * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestEligibilityResultReceived(timeSelected=" + this.timeSelected + ", result=" + this.result + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$PlanStateUpdated;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$ResumeScreenState;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "continueButtonEnabled", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getItems", "()Ljava/util/List;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "getContinueButtonEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UiState {
            public static final int $stable = 8;
            private final boolean continueButtonEnabled;

            @NotNull
            private final TextWithAccessibility cta;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
                this.items = list;
                this.title = textWithAccessibility;
                this.cta = textWithAccessibility2;
                this.continueButtonEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.items;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = resumeScreenState.title;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = resumeScreenState.cta;
                }
                if ((i & 8) != 0) {
                    z = resumeScreenState.continueButtonEnabled;
                }
                return resumeScreenState.copy(list, textWithAccessibility, textWithAccessibility2, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getContinueButtonEnabled() {
                return this.continueButtonEnabled;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> items, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility cta, boolean continueButtonEnabled) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(cta, "cta");
                return new ResumeScreenState(items, title, cta, continueButtonEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.items, resumeScreenState.items) && Intrinsics.areEqual(this.title, resumeScreenState.title) && Intrinsics.areEqual(this.cta, resumeScreenState.cta) && this.continueButtonEnabled == resumeScreenState.continueButtonEnabled;
            }

            public final boolean getContinueButtonEnabled() {
                return this.continueButtonEnabled;
            }

            @NotNull
            public final TextWithAccessibility getCta() {
                return this.cta;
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
                return (((((this.items.hashCode() * 31) + this.title.hashCode()) * 31) + this.cta.hashCode()) * 31) + Boolean.hashCode(this.continueButtonEnabled);
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(items=" + this.items + ", title=" + this.title + ", cta=" + this.cta + ", continueButtonEnabled=" + this.continueButtonEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$SoldOut;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SoldOut extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SoldOut(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SoldOut copy$default(SoldOut soldOut, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = soldOut.items;
                }
                return soldOut.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final SoldOut copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new SoldOut(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SoldOut) && Intrinsics.areEqual(this.items, ((SoldOut) other).items);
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
                return "SoldOut(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$TimeSelected;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TimeSelected extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TimeSelected(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ TimeSelected copy$default(TimeSelected timeSelected, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = timeSelected.items;
                }
                return timeSelected.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final TimeSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new TimeSelected(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TimeSelected) && Intrinsics.areEqual(this.items, ((TimeSelected) other).items);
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
                return "TimeSelected(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$TimesAndGuestsInfoAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "continueButtonEnabled", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "getContinueButtonEnabled", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TimesAndGuestsInfoAvailable extends UiState {
            public static final int $stable = 8;
            private final boolean continueButtonEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TimesAndGuestsInfoAvailable(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.items = list;
                this.continueButtonEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ TimesAndGuestsInfoAvailable copy$default(TimesAndGuestsInfoAvailable timesAndGuestsInfoAvailable, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = timesAndGuestsInfoAvailable.items;
                }
                if ((i & 2) != 0) {
                    z = timesAndGuestsInfoAvailable.continueButtonEnabled;
                }
                return timesAndGuestsInfoAvailable.copy(list, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getContinueButtonEnabled() {
                return this.continueButtonEnabled;
            }

            @NotNull
            public final TimesAndGuestsInfoAvailable copy(@NotNull List<? extends MADiffUtilAdapterItem> items, boolean continueButtonEnabled) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new TimesAndGuestsInfoAvailable(items, continueButtonEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TimesAndGuestsInfoAvailable)) {
                    return false;
                }
                TimesAndGuestsInfoAvailable timesAndGuestsInfoAvailable = (TimesAndGuestsInfoAvailable) other;
                return Intrinsics.areEqual(this.items, timesAndGuestsInfoAvailable.items) && this.continueButtonEnabled == timesAndGuestsInfoAvailable.continueButtonEnabled;
            }

            public final boolean getContinueButtonEnabled() {
                return this.continueButtonEnabled;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return (this.items.hashCode() * 31) + Boolean.hashCode(this.continueButtonEnabled);
            }

            @NotNull
            public String toString() {
                return "TimesAndGuestsInfoAvailable(items=" + this.items + ", continueButtonEnabled=" + this.continueButtonEnabled + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "getItems", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchAvailability$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchAvailability$2", f = "OrionSelectATimeViewModel.kt", i = {}, l = {387}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$fetchAvailability$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1563#2:811\n1634#2,3:812\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$fetchAvailability$2\n*L\n390#1:811\n390#1:812,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ String $productId;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchAvailability$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
            AnonymousClass1(Object obj) {
                super(0, obj, OrionSelectATimeViewModel.class, "retryFetchAvailability", "retryFetchAvailability()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m933invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m933invoke() {
                ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).retryFetchAvailability();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$productId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new AnonymousClass2(this.$productId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionProductType orionProductType;
            AnonymousClass2 anonymousClass2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Map map = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionAvailabilityRepository orionAvailabilityRepository = OrionSelectATimeViewModel.this.productAvailabilityRepository;
                OrionProductType orionProductType2 = OrionSelectATimeViewModel.this.productType;
                if (orionProductType2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
                    orionProductType = null;
                } else {
                    orionProductType = orionProductType2;
                }
                String str = this.$productId;
                Set set = OrionSelectATimeViewModel.this.eligibleGuests;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OrionGuestModel) it.next()).getGuestId());
                }
                OrionSelectATimeNavData orionSelectATimeNavData = OrionSelectATimeViewModel.this.navData;
                if (orionSelectATimeNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData = null;
                }
                String parkId = orionSelectATimeNavData.getParkId();
                this.label = 1;
                anonymousClass2 = this;
                obj = orionAvailabilityRepository.getAvailableTimes(orionProductType, str, arrayList, parkId, anonymousClass2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                anonymousClass2 = this;
            }
            Result.Success success = (Result) obj;
            if (!(success instanceof Result.Success)) {
                if (success instanceof Result.Failure) {
                    return ((Result.Failure) success).getException() instanceof InventorySoldOutException ? OrionSelectATimeViewModel.this.displaySoldOutState() : OrionSelectATimeViewModel.this.showUnableToDisplay(new AnonymousClass1(OrionSelectATimeViewModel.this));
                }
                throw new NoWhenBranchMatchedException();
            }
            OrionAvailableTimesWithGuestStatus orionAvailableTimesWithGuestStatus = (OrionAvailableTimesWithGuestStatus) success.getData();
            OrionSelectATimeViewModel.this.isParkHopping = orionAvailableTimesWithGuestStatus.getStatus() == OrionAvailableTimesGuestStatus.PARK_HOPPING;
            OrionSelectATimeViewModel.this.availableTimes = orionAvailableTimesWithGuestStatus.getAvailableHours();
            Map map2 = OrionSelectATimeViewModel.this.availableTimes;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            } else {
                map = map2;
            }
            return map.isEmpty() ? OrionSelectATimeViewModel.this.displaySoldOutState() : OrionSelectATimeViewModel.this.displayGuestsAndTimes();
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchEligibleGuestsAndTimes$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchEligibleGuestsAndTimes$2", f = "OrionSelectATimeViewModel.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$fetchEligibleGuestsAndTimes$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1563#2:811\n1634#2,3:812\n1563#2:815\n1634#2,3:816\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$fetchEligibleGuestsAndTimes$2\n*L\n275#1:811\n275#1:812,3\n286#1:815\n286#1:816,3\n*E\n"})
    static final class C01232 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ String $productId;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchEligibleGuestsAndTimes$2$3, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
            AnonymousClass3(Object obj) {
                super(0, obj, OrionSelectATimeViewModel.class, "retryFetchAvailableGuestsAndTimes", "retryFetchAvailableGuestsAndTimes()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m934invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m934invoke() {
                ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).retryFetchAvailableGuestsAndTimes();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01232(String str, Continuation<? super C01232> continuation) {
            super(2, continuation);
            this.$productId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01232(this.$productId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object guestEligibilityAndAvailableTimes;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGetGuestsEligibilityAndTimesUseCase orionGetGuestsEligibilityAndTimesUseCase = OrionSelectATimeViewModel.this.guestsAndTimesUseCase;
                OrionProductType orionProductType = OrionSelectATimeViewModel.this.productType;
                if (orionProductType == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
                    orionProductType = null;
                }
                String str = this.$productId;
                List listEmptyList = CollectionsKt.emptyList();
                OrionSelectATimeNavData orionSelectATimeNavData = OrionSelectATimeViewModel.this.navData;
                if (orionSelectATimeNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData = null;
                }
                String parkId = orionSelectATimeNavData.getParkId();
                this.label = 1;
                guestEligibilityAndAvailableTimes = orionGetGuestsEligibilityAndTimesUseCase.getGuestEligibilityAndAvailableTimes(orionProductType, str, listEmptyList, parkId, this);
                if (guestEligibilityAndAvailableTimes == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                guestEligibilityAndAvailableTimes = obj;
            }
            Result.Success success = (Result) guestEligibilityAndAvailableTimes;
            if (!(success instanceof Result.Success)) {
                if (success instanceof Result.Failure) {
                    return OrionSelectATimeViewModel.this.showUnableToDisplay(new AnonymousClass3(OrionSelectATimeViewModel.this));
                }
                throw new NoWhenBranchMatchedException();
            }
            OrionGuestsAndTimesModel orionGuestsAndTimesModel = (OrionGuestsAndTimesModel) success.getData();
            OrionSelectATimeViewModel.this.availableTimes = orionGuestsAndTimesModel.getTimes();
            OrionSelectATimeViewModel.this.isParkHopping = orionGuestsAndTimesModel.getStatus() == OrionAvailableTimesGuestStatus.PARK_HOPPING;
            Map map = OrionSelectATimeViewModel.this.availableTimes;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
                map = null;
            }
            if (map.isEmpty()) {
                return OrionSelectATimeViewModel.this.displaySoldOutState();
            }
            OrionSelectATimeViewModel orionSelectATimeViewModel = OrionSelectATimeViewModel.this;
            List<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel> eligibleGuests = orionGuestsAndTimesModel.getEligibleGuests();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleGuests, 10));
            for (com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel orionGuestModel : eligibleGuests) {
                boolean zIsAccountHolder = orionGuestModel.isAccountHolder();
                String guestId = orionGuestModel.getGuestId();
                MAAssetType guestAssetType = orionGuestModel.getGuestAssetType();
                String displayedText = orionGuestModel.getDisplayedText();
                boolean zIsCastIssuedPass = orionGuestModel.isCastIssuedPass();
                com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.AdmissionType admissionType = orionGuestModel.getAdmissionType();
                arrayList.add(new OrionGuestModel(zIsAccountHolder, guestId, guestAssetType, displayedText, zIsCastIssuedPass, null, admissionType != null ? AdmissionTypeExtensionsKt.toOrionAdmissionType(admissionType) : null, null, 128, null));
            }
            orionSelectATimeViewModel.eligibleGuests = CollectionsKt.toSet(arrayList);
            OrionSelectATimeViewModel orionSelectATimeViewModel2 = OrionSelectATimeViewModel.this;
            List<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel> ineligibleGuests = orionGuestsAndTimesModel.getIneligibleGuests();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleGuests, 10));
            for (com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel orionGuestModel2 : ineligibleGuests) {
                boolean zIsAccountHolder2 = orionGuestModel2.isAccountHolder();
                String guestId2 = orionGuestModel2.getGuestId();
                MAAssetType guestAssetType2 = orionGuestModel2.getGuestAssetType();
                String displayedText2 = orionGuestModel2.getDisplayedText();
                boolean zIsCastIssuedPass2 = orionGuestModel2.isCastIssuedPass();
                com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.AdmissionType admissionType2 = orionGuestModel2.getAdmissionType();
                OrionAdmissionType orionAdmissionType = admissionType2 != null ? AdmissionTypeExtensionsKt.toOrionAdmissionType(admissionType2) : null;
                com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = orionGuestModel2.getEligibilityState();
                com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible notEligible = eligibilityState instanceof com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible ? eligibilityState : null;
                arrayList2.add(new OrionGuestModel(zIsAccountHolder2, guestId2, guestAssetType2, displayedText2, zIsCastIssuedPass2, null, orionAdmissionType, notEligible != null ? new OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getReason(), notEligible.getAdditionalReasonInfo()) : null));
            }
            orionSelectATimeViewModel2.ineligibleGuests = CollectionsKt.toSet(arrayList2);
            if (!OrionSelectATimeViewModel.this.eligibleGuests.isEmpty() || OrionSelectATimeViewModel.this.ineligibleGuests.isEmpty()) {
                return OrionSelectATimeViewModel.this.displayGuestsAndTimes();
            }
            OrionSelectATimeViewModel orionSelectATimeViewModel3 = OrionSelectATimeViewModel.this;
            return orionSelectATimeViewModel3.displayAllGuestsIneligibleState(orionSelectATimeViewModel3.ineligibleGuests);
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchScreenContentResult$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$fetchScreenContentResult$2", f = "OrionSelectATimeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01242 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionSelectTimeScreenContent>>, Object> {
        int label;

        C01242(Continuation<? super C01242> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01242(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionSelectATimeViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionSelectTimeScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$getPlans$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$getPlans$1", f = "OrionSelectATimeViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {483}, m = "invokeSuspend", n = {"$this$launch", "startDateTime", "endDateTime", "currentViewTypes", "plansLoaderState", ServicesConstants.URL_PARAM_SWID, "$i$a$-let-OrionSelectATimeViewModel$getPlans$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$getPlans$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1563#2:811\n1634#2,3:812\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$getPlans$1\n*L\n485#1:811\n485#1:812,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OrionSelectATimeViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:46:0x0136 A[PHI: r9
  0x0136: PHI (r9v5 androidx.lifecycle.r0) = (r9v4 androidx.lifecycle.r0), (r9v7 androidx.lifecycle.r0) binds: [B:27:0x00b6, B:42:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            UiState error;
            Object plans;
            List list;
            OrionSelectATimeViewModel orionSelectATimeViewModel;
            LocalTime hour;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Map map = OrionSelectATimeViewModel.this.availableTimes;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
                    map = null;
                }
                OrionAvailableHour orionAvailableHour = (OrionAvailableHour) map.get(OrionSelectATimeViewModel.this.selectedHour);
                LocalDateTime localDateTimeAtDate = (orionAvailableHour == null || (hour = orionAvailableHour.getHour()) == null) ? null : hour.atDate(TimeExtensionsKt.toLocalDate(OrionSelectATimeViewModel.this.time));
                LocalDateTime localDateTimePlusHours = localDateTimeAtDate != null ? localDateTimeAtDate.plusHours(1L) : null;
                List list2 = OrionSelectATimeViewModel.this.existingViewTypes;
                UiState uiStateShowPlansLoader = OrionSelectATimeViewModel.this.showPlansLoader(list2);
                if (uiStateShowPlansLoader instanceof UiState.Error) {
                    OrionSelectATimeViewModel.this._state.setValue(uiStateShowPlansLoader);
                    return Unit.INSTANCE;
                }
                OrionSelectATimeViewModel.this._state.setValue(uiStateShowPlansLoader);
                r0Var = OrionSelectATimeViewModel.this._state;
                if (localDateTimeAtDate == null || localDateTimePlusHours == null) {
                    error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                } else {
                    String userSwid = OrionSelectATimeViewModel.this.authenticationManager.getUserSwid();
                    if (userSwid != null) {
                        OrionSelectATimeViewModel orionSelectATimeViewModel2 = OrionSelectATimeViewModel.this;
                        OrionPlanRepository orionPlanRepository = orionSelectATimeViewModel2.planRepository;
                        Set set = orionSelectATimeViewModel2.eligibleGuests;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
                        }
                        this.L$0 = p0Var;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(localDateTimeAtDate);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(localDateTimePlusHours);
                        this.L$3 = list2;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(uiStateShowPlansLoader);
                        this.L$5 = orionSelectATimeViewModel2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(userSwid);
                        this.L$7 = r0Var;
                        this.I$0 = 0;
                        this.label = 1;
                        plans = orionPlanRepository.getPlans(userSwid, arrayList, localDateTimeAtDate, localDateTimePlusHours, this);
                        if (plans == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list = list2;
                        orionSelectATimeViewModel = orionSelectATimeViewModel2;
                    } else {
                        error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
                    }
                }
                r0Var.setValue(error);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 r0Var2 = (r0) this.L$7;
            orionSelectATimeViewModel = (OrionSelectATimeViewModel) this.L$5;
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            r0Var = r0Var2;
            plans = obj;
            Result.Success success = (Result) plans;
            if (success instanceof Result.Success) {
                error = orionSelectATimeViewModel.handlePlanSuccess(success, list);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = orionSelectATimeViewModel.handlePlanFailure(list);
            }
            if (error == null) {
                error = new UiState.Error(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable(), null, 4, null);
            }
            r0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$getTimeSelectionEligibilityForAProduct$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$getTimeSelectionEligibilityForAProduct$1", f = "OrionSelectATimeViewModel.kt", i = {}, l = {615}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$getTimeSelectionEligibilityForAProduct$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1563#2:811\n1634#2,3:812\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$getTimeSelectionEligibilityForAProduct$1\n*L\n616#1:811\n616#1:812,3\n*E\n"})
    static final class C01251 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalTime $timeSelected;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01251(LocalTime localTime, Continuation<? super C01251> continuation) {
            super(2, continuation);
            this.$timeSelected = localTime;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01251(this.$timeSelected, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C01251 c01251;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionEligibilityRepository orionEligibilityRepository = OrionSelectATimeViewModel.this.guestsRepository;
                Set set = OrionSelectATimeViewModel.this.eligibleGuests;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OrionGuestModel) it.next()).getGuestId());
                }
                OrionSelectATimeNavData orionSelectATimeNavData = OrionSelectATimeViewModel.this.navData;
                if (orionSelectATimeNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData = null;
                }
                String productId = orionSelectATimeNavData.getProductId();
                OrionSelectATimeNavData orionSelectATimeNavData2 = OrionSelectATimeViewModel.this.navData;
                if (orionSelectATimeNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData2 = null;
                }
                String strSubstringBefore$default = StringsKt.substringBefore$default(orionSelectATimeNavData2.getParkId(), ";", (String) null, 2, (Object) null);
                LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(OrionSelectATimeViewModel.this.time), LocalTime.parse(this.$timeSelected.toString()));
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
                this.label = 1;
                c01251 = this;
                obj = orionEligibilityRepository.getTimeSelectionEligibilityForAProduct(arrayList, productId, strSubstringBefore$default, localDateTimeOf, c01251);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c01251 = this;
            }
            OrionSelectATimeViewModel.this._state.setValue(new UiState.GuestEligibilityResultReceived(c01251.$timeSelected, (Result) obj));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$initFlow$1", f = "OrionSelectATimeViewModel.kt", i = {1, 1, 2, 2}, l = {163, 185, 187}, m = "invokeSuspend", n = {"result", "productId", "result", "productId"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectATimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$initFlow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,810:1\n1491#2:811\n1516#2,3:812\n1519#2,3:822\n382#3,7:815\n126#4:825\n153#4,3:826\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewModel.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel$initFlow$1\n*L\n172#1:811\n172#1:812,3\n172#1:822,3\n172#1:815,7\n173#1:825\n173#1:826,3\n*E\n"})
    static final class C01261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionSelectATimeNavData $navData;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01261(OrionSelectATimeNavData orionSelectATimeNavData, Continuation<? super C01261> continuation) {
            super(2, continuation);
            this.$navData = orionSelectATimeNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01261(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            r0 r0Var2;
            UiState uiStateDisplayAllGuestsIneligibleState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionSelectATimeViewModel orionSelectATimeViewModel = OrionSelectATimeViewModel.this;
                this.label = 1;
                obj = orionSelectATimeViewModel.fetchScreenContentResult(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    r0Var2 = (r0) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    uiStateDisplayAllGuestsIneligibleState = (UiState) obj;
                    r0Var = r0Var2;
                    r0Var.setValue(uiStateDisplayAllGuestsIneligibleState);
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var2 = (r0) this.L$2;
                ResultKt.throwOnFailure(obj);
                uiStateDisplayAllGuestsIneligibleState = (UiState) obj;
                r0Var = r0Var2;
                r0Var.setValue(uiStateDisplayAllGuestsIneligibleState);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                OrionSelectATimeViewModel.this.screenContent = (OrionSelectTimeScreenContent) success.getData();
                OrionSelectTimeScreenContent orionSelectTimeScreenContent = null;
                if (!OrionSelectATimeViewModel.this.ineligibleGuests.isEmpty()) {
                    OrionSelectATimeViewModel orionSelectATimeViewModel2 = OrionSelectATimeViewModel.this;
                    OrionSelectTimeScreenContent orionSelectTimeScreenContent2 = orionSelectATimeViewModel2.screenContent;
                    if (orionSelectTimeScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionSelectTimeScreenContent2 = null;
                    }
                    int size = OrionSelectATimeViewModel.this.ineligibleGuests.size();
                    Set set = OrionSelectATimeViewModel.this.ineligibleGuests;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : set) {
                        OrionConflictType conflictType = ((OrionGuestModel) obj2).getConflictType();
                        Object arrayList = linkedHashMap.get(conflictType);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(conflictType, arrayList);
                        }
                        ((List) arrayList).add(obj2);
                    }
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        arrayList2.add(((OrionConflictType) entry.getKey()) + ":" + ((List) entry.getValue()).size());
                    }
                    orionSelectATimeViewModel2.sendUserAlertAnalytics(orionSelectTimeScreenContent2, size, ListExtensionsKt.joinWithCommas(arrayList2));
                }
                r0 r0Var3 = OrionSelectATimeViewModel.this._state;
                OrionSelectTimeScreenContent orionSelectTimeScreenContent3 = OrionSelectATimeViewModel.this.screenContent;
                if (orionSelectTimeScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionSelectTimeScreenContent3 = null;
                }
                TextWithAccessibility screenTitle = orionSelectTimeScreenContent3.getScreenTitle();
                OrionSelectTimeScreenContent orionSelectTimeScreenContent4 = OrionSelectATimeViewModel.this.screenContent;
                if (orionSelectTimeScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionSelectTimeScreenContent = orionSelectTimeScreenContent4;
                }
                r0Var3.setValue(new UiState.ScreenContentRetrieved(screenTitle, orionSelectTimeScreenContent.getContinueButton()));
                String productId = this.$navData.getProductId();
                r0Var = OrionSelectATimeViewModel.this._state;
                if (!OrionSelectATimeViewModel.this.eligibleGuests.isEmpty() || OrionSelectATimeViewModel.this.ineligibleGuests.isEmpty()) {
                    if (OrionSelectATimeViewModel.this.eligibleGuests.isEmpty()) {
                        OrionSelectATimeViewModel orionSelectATimeViewModel3 = OrionSelectATimeViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(productId);
                        this.L$2 = r0Var;
                        this.label = 3;
                        obj = orionSelectATimeViewModel3.fetchEligibleGuestsAndTimes(productId, this);
                        if (obj != coroutine_suspended) {
                            r0Var2 = r0Var;
                            uiStateDisplayAllGuestsIneligibleState = (UiState) obj;
                            r0Var = r0Var2;
                        }
                    } else {
                        OrionSelectATimeViewModel orionSelectATimeViewModel4 = OrionSelectATimeViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(productId);
                        this.L$2 = r0Var;
                        this.label = 2;
                        obj = orionSelectATimeViewModel4.fetchAvailability(productId, this);
                        if (obj != coroutine_suspended) {
                            r0Var2 = r0Var;
                            uiStateDisplayAllGuestsIneligibleState = (UiState) obj;
                            r0Var = r0Var2;
                        }
                    }
                    return coroutine_suspended;
                }
                OrionSelectATimeViewModel.this.availableTimes = MapsKt.emptyMap();
                OrionSelectATimeViewModel orionSelectATimeViewModel5 = OrionSelectATimeViewModel.this;
                uiStateDisplayAllGuestsIneligibleState = orionSelectATimeViewModel5.displayAllGuestsIneligibleState(orionSelectATimeViewModel5.ineligibleGuests);
                r0Var.setValue(uiStateDisplayAllGuestsIneligibleState);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionSelectATimeViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), ((Result.Failure) success).getException(), null, 4, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$retryFetchAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$retryFetchAvailability$1", f = "OrionSelectATimeViewModel.kt", i = {}, l = {417}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01271 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01271(Continuation<? super C01271> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01271(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionSelectATimeViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                r0 r0Var2 = OrionSelectATimeViewModel.this._state;
                OrionSelectATimeViewModel orionSelectATimeViewModel = OrionSelectATimeViewModel.this;
                OrionSelectATimeNavData orionSelectATimeNavData = orionSelectATimeViewModel.navData;
                if (orionSelectATimeNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData = null;
                }
                String productId = orionSelectATimeNavData.getProductId();
                this.L$0 = r0Var2;
                this.label = 1;
                Object objFetchAvailability = orionSelectATimeViewModel.fetchAvailability(productId, this);
                if (objFetchAvailability == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objFetchAvailability;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$retryFetchAvailableGuestsAndTimes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewModel$retryFetchAvailableGuestsAndTimes$1", f = "OrionSelectATimeViewModel.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01281 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01281(Continuation<? super C01281> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectATimeViewModel.this.new C01281(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionSelectATimeViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                r0 r0Var2 = OrionSelectATimeViewModel.this._state;
                OrionSelectATimeViewModel orionSelectATimeViewModel = OrionSelectATimeViewModel.this;
                OrionSelectATimeNavData orionSelectATimeNavData = orionSelectATimeViewModel.navData;
                if (orionSelectATimeNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionSelectATimeNavData = null;
                }
                String productId = orionSelectATimeNavData.getProductId();
                this.L$0 = r0Var2;
                this.label = 1;
                Object objFetchEligibleGuestsAndTimes = orionSelectATimeViewModel.fetchEligibleGuestsAndTimes(productId, this);
                if (objFetchEligibleGuestsAndTimes == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objFetchEligibleGuestsAndTimes;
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
    public OrionSelectATimeViewModel(@NotNull OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, @NotNull OrionScreenContentRepository<OrionSelectTimeScreenContent> orionScreenContentRepository, @NotNull OrionAvailabilityRepository orionAvailabilityRepository, @NotNull OrionGetGuestsEligibilityAndTimesUseCase orionGetGuestsEligibilityAndTimesUseCase, @NotNull OrionPlanRepository orionPlanRepository, @NotNull OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, @NotNull OrionSelectATimeNavOutputs orionSelectATimeNavOutputs, @NotNull OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, @NotNull OrionEligibilityRepository orionEligibilityRepository, @NotNull com.disney.wdpro.commons.x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionSelectATimeViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionAvailabilityRepository, "productAvailabilityRepository");
        Intrinsics.checkNotNullParameter(orionGetGuestsEligibilityAndTimesUseCase, "guestsAndTimesUseCase");
        Intrinsics.checkNotNullParameter(orionPlanRepository, "planRepository");
        Intrinsics.checkNotNullParameter(orionChangePartyScreenNavigator, "changePartyScreenNavigator");
        Intrinsics.checkNotNullParameter(orionSelectATimeNavOutputs, "selectATimeNavOutputs");
        Intrinsics.checkNotNullParameter(orionGuestModelToMAPartyGuestModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(orionEligibilityRepository, "guestsRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(orionSelectTimeAnalyticsHelper, "analyticsHelper");
        this.viewTypeFactory = orionSelectATimeViewTypeFactory;
        this.contentRepository = orionScreenContentRepository;
        this.productAvailabilityRepository = orionAvailabilityRepository;
        this.guestsAndTimesUseCase = orionGetGuestsEligibilityAndTimesUseCase;
        this.planRepository = orionPlanRepository;
        this.changePartyScreenNavigator = orionChangePartyScreenNavigator;
        this.selectATimeNavOutputs = orionSelectATimeNavOutputs;
        this.guestsMapper = orionGuestModelToMAPartyGuestModelMapper;
        this.guestsRepository = orionEligibilityRepository;
        this.time = xVar;
        this.authenticationManager = authenticationManager;
        this.analyticsHelper = orionSelectTimeAnalyticsHelper;
        this._state = new r0<>();
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        this.existingViewTypes = CollectionsKt.emptyList();
        this.eligibleGuests = SetsKt.emptySet();
        this.ineligibleGuests = SetsKt.emptySet();
    }

    private final boolean containsOneOfTheseConflicts(List<GuestEligibility> list, Set<? extends ConflictTypes> set) {
        if (list != null) {
            List<GuestEligibility> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((GuestEligibility) it.next()).getType());
            }
            Set<? extends ConflictTypes> set2 = set;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ConflictTypes) it2.next()).name());
            }
            Set setIntersect = CollectionsKt.intersect(arrayList, CollectionsKt.toSet(arrayList2));
            if (setIntersect != null && (!setIntersect.isEmpty())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueWithEligibilityResult$lambda$1(OrionSelectATimeViewModel orionSelectATimeViewModel, LocalTime localTime, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Retry) {
            orionSelectATimeViewModel.getTimeSelectionEligibilityForAProduct(localTime);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState displayAllGuestsIneligibleState(Set<OrionGuestModel> ineligibleGuests) throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
        if (orionSelectATimeNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionSelectATimeNavData = orionSelectATimeNavData2;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.AllGuestsIneligible(orionSelectTimeScreenContent, orionSelectATimeNavData.getAttractionName(), ineligibleGuests, new OrionSelectATimeViewModel$displayAllGuestsIneligibleState$viewTypes$1(this)));
        if (successInvoke instanceof Result.Success) {
            Result.Success success = successInvoke;
            this.existingViewTypes = (List) success.getData();
            return new UiState.AllGuestsIneligible((List) success.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:22:0x0053 BREAK  A[LOOP:0: B:16:0x003c->B:128:?]] */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[EDGE_INSN: B:38:0x008d->B:39:0x008e BREAK  A[LOOP:1: B:33:0x0077->B:131:?]] */
    /* JADX WARN: Code duplicated, block: B:81:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x016a  */
    public final UiState displayGuestsAndTimes() throws NoWhenBranchMatchedException {
        boolean z;
        boolean z2;
        List list;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent;
        OrionSelectATimeNavData orionSelectATimeNavData;
        boolean zAreEqual;
        Map<String, OrionAvailableHour> map = this.availableTimes;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map = null;
        }
        Object objFirst = CollectionsKt.first(map.keySet());
        if (this.selectedHour == null) {
            z = false;
            break;
        }
        Map<String, OrionAvailableHour> map2 = this.availableTimes;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map2 = null;
        }
        Set<String> setKeySet = map2.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual((String) it.next(), this.selectedHour)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (this.initialSelectedDisplayHour == null) {
            z2 = false;
            break;
        }
        Map<String, OrionAvailableHour> map3 = this.availableTimes;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map3 = null;
        }
        Set<String> setKeySet2 = map3.keySet();
        if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
            Iterator<T> it2 = setKeySet2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (Intrinsics.areEqual((String) it2.next(), this.initialSelectedDisplayHour)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        Map<String, OrionAvailableHour> map4 = this.availableTimes;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map4 = null;
        }
        Set<String> setKeySet3 = map4.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet3, 10));
        int i = 0;
        for (Object obj : setKeySet3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (z) {
                zAreEqual = Intrinsics.areEqual(str, this.selectedHour);
            } else if (z2) {
                zAreEqual = Intrinsics.areEqual(str, this.initialSelectedDisplayHour);
            } else {
                zAreEqual = i == 0;
            }
            if (zAreEqual) {
                objFirst = str;
            }
            arrayList.add(new OrionHourFilterAdapter.HourFilterModel(str, zAreEqual));
            i = i2;
        }
        this.selectedHour = (String) objFirst;
        Map<String, OrionAvailableHour> map5 = this.availableTimes;
        if (map5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map5 = null;
        }
        OrionAvailableHour orionAvailableHour = map5.get(objFirst);
        Set times = orionAvailableHour != null ? orionAvailableHour.getTimes() : null;
        if (times != null) {
            Set<OrionAvailableTime> set = times;
            if ((set instanceof Collection) && set.isEmpty()) {
                this.timeSelected = null;
                if (times != null) {
                    list = CollectionsKt.toList(times);
                } else {
                    list = null;
                }
            } else {
                Iterator it3 = set.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        this.timeSelected = null;
                        if (times != null) {
                            list = CollectionsKt.toList(times);
                        } else {
                            list = null;
                        }
                    } else if (Intrinsics.areEqual(((OrionAvailableTime) it3.next()).getTime(), this.timeSelected)) {
                        list = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                        for (OrionAvailableTime orionAvailableTime : set) {
                            list.add(OrionAvailableTime.copy$default(orionAvailableTime, (LocalTime) null, (String) null, Intrinsics.areEqual(orionAvailableTime.getTime(), this.timeSelected), 3, (Object) null));
                        }
                    }
                }
            }
        } else {
            this.timeSelected = null;
            if (times != null) {
                list = CollectionsKt.toList(times);
            } else {
                list = null;
            }
        }
        Set<MAPartyMemberAdapter.MAPartyGuestModel> setInvoke = this.guestsMapper.invoke(this.eligibleGuests);
        OrionSelectTimeScreenContent orionSelectTimeScreenContent2 = this.screenContent;
        if (orionSelectTimeScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        } else {
            orionSelectTimeScreenContent = orionSelectTimeScreenContent2;
        }
        OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
        if (orionSelectATimeNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData2 = null;
        }
        String attractionName = orionSelectATimeNavData2.getAttractionName();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        OrionSelectATimeViewTypeFactory.ScreenState.GuestsAndTimesInfoAvailable guestsAndTimesInfoAvailable = new OrionSelectATimeViewTypeFactory.ScreenState.GuestsAndTimesInfoAvailable(orionSelectTimeScreenContent, attractionName, arrayList, list, this.isParkHopping, setInvoke, this.ineligibleGuests, new OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$1(this), new OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$2(this), new OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$3(this), new OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$4(this), new OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$5(this));
        OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
        OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
        if (orionSelectATimeNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData3 = null;
        }
        String attractionName2 = orionSelectATimeNavData3.getAttractionName();
        OrionSelectATimeNavData orionSelectATimeNavData4 = this.navData;
        if (orionSelectATimeNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData4 = null;
        }
        String parkName = orionSelectATimeNavData4.getParkName();
        int size = this.eligibleGuests.size() + this.ineligibleGuests.size();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((OrionHourFilterAdapter.HourFilterModel) it4.next()).getHourText());
        }
        OrionSelectATimeNavData orionSelectATimeNavData5 = this.navData;
        if (orionSelectATimeNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData5 = null;
        }
        String parkId = orionSelectATimeNavData5.getParkId();
        OrionSelectATimeNavData orionSelectATimeNavData6 = this.navData;
        if (orionSelectATimeNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData = null;
        } else {
            orionSelectATimeNavData = orionSelectATimeNavData6;
        }
        orionSelectTimeAnalyticsHelper.trackStateSelectTimeScreenLoad(attractionName2, parkName, size, arrayList2, parkId, orionSelectATimeNavData.getProductId());
        Result.Success successInvoke = this.viewTypeFactory.invoke(guestsAndTimesInfoAvailable);
        if (successInvoke instanceof Result.Success) {
            List<? extends MADiffUtilAdapterItem> list2 = (List) successInvoke.getData();
            this.existingViewTypes = list2;
            return new UiState.TimesAndGuestsInfoAvailable(list2, this.timeSelected != null);
        }
        if (successInvoke instanceof Result.Failure) {
            return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState displaySoldOutState() throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
        if (orionSelectATimeNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData2 = null;
        }
        String attractionName = orionSelectATimeNavData2.getAttractionName();
        if (attractionName == null) {
            attractionName = "";
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.TimesNotAvailable(orionSelectTimeScreenContent, attractionName));
        if (!(successInvoke instanceof Result.Success)) {
            if (!(successInvoke instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
        }
        Result.Success success = successInvoke;
        this.existingViewTypes = (List) success.getData();
        OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
        OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
        if (orionSelectATimeNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData3 = null;
        }
        String parkName = orionSelectATimeNavData3.getParkName();
        OrionSelectATimeNavData orionSelectATimeNavData4 = this.navData;
        if (orionSelectATimeNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData4 = null;
        }
        String productId = orionSelectATimeNavData4.getProductId();
        OrionSelectTimeScreenContent orionSelectTimeScreenContent2 = this.screenContent;
        if (orionSelectTimeScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent2 = null;
        }
        String text = orionSelectTimeScreenContent2.getNoTimesAvailableError().getText().getText();
        OrionSelectATimeNavData orionSelectATimeNavData5 = this.navData;
        if (orionSelectATimeNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData5 = null;
        }
        LocalTime initialTimeToSelect = orionSelectATimeNavData5.getInitialTimeToSelect();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionSelectATimeNavData orionSelectATimeNavData6 = this.navData;
        if (orionSelectATimeNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionSelectATimeNavData = orionSelectATimeNavData6;
        }
        orionSelectTimeAnalyticsHelper.trackStateSelectTimeSoldOut(parkName, productId, text, initialTimeToSelect, localDate, orionSelectATimeNavData.getFacilityInfo(), this.eligibleGuests);
        return new UiState.SoldOut((List) success.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchAvailability(String str, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchEligibleGuestsAndTimes(String str, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C01232(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionSelectTimeScreenContent>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C01242(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAReviewSelectionExpandedPlansListView.ContainerState getPlanContainerState() {
        return this.planContainerState;
    }

    private final f2 getPlans() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void getTimeSelectionEligibilityForAProduct(LocalTime timeSelected) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01251(timeSelected, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanFailure(List<? extends MADiffUtilAdapterItem> currentViewTypes) throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.PlansServiceFailure(orionSelectTimeScreenContent, currentViewTypes, new OrionSelectATimeViewModel$handlePlanFailure$viewTypeResult$1(this)));
        if (successInvoke instanceof Result.Success) {
            Result.Success success = successInvoke;
            this.existingViewTypes = (List) success.getData();
            return new UiState.PlanStateUpdated((List) success.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState handlePlanSuccess(Result.Success<? extends List<OrionPlan>> success, List<? extends MADiffUtilAdapterItem> list) throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        List list2 = (List) success.getData();
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.PlansRetrieved(orionSelectTimeScreenContent, list, list2));
        if (successInvoke instanceof Result.Success) {
            Result.Success success2 = successInvoke;
            this.existingViewTypes = (List) success2.getData();
            this.plansFetchedForSameHour = true;
            return new UiState.PlanStateUpdated((List) success2.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangePartyCtaClicked() {
        OrionProductType orionProductType;
        Map<String, OrionAvailableHour> map = this.availableTimes;
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map = null;
        }
        OrionAvailableHour orionAvailableHour = map.get(this.selectedHour);
        if (orionAvailableHour != null) {
            OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
            String str = orionAvailableHour.getHour().format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            orionSelectTimeAnalyticsHelper.trackActionSelectTimeChangeParty(str, this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(orionAvailableHour.getHour())));
        }
        OrionChangePartyScreenNavigator orionChangePartyScreenNavigator = this.changePartyScreenNavigator;
        OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
        if (orionSelectATimeNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData2 = null;
        }
        OrionFacilityInfo facilityInfo = orionSelectATimeNavData2.getFacilityInfo();
        OrionProductType orionProductType2 = this.productType;
        if (orionProductType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
            orionProductType = null;
        } else {
            orionProductType = orionProductType2;
        }
        OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
        if (orionSelectATimeNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData3 = null;
        }
        String productId = orionSelectATimeNavData3.getProductId();
        OrionSelectATimeNavData orionSelectATimeNavData4 = this.navData;
        if (orionSelectATimeNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData4 = null;
        }
        LocalTime initialTimeToSelect = orionSelectATimeNavData4.getInitialTimeToSelect();
        OrionSelectATimeNavData orionSelectATimeNavData5 = this.navData;
        if (orionSelectATimeNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData5 = null;
        }
        String completionDeepLink = orionSelectATimeNavData5.getCompletionDeepLink();
        Set<OrionGuestModel> set = this.eligibleGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionGuestModel) it.next()).getGuestId());
        }
        Set set2 = CollectionsKt.toSet(arrayList);
        OrionSelectATimeNavData orionSelectATimeNavData6 = this.navData;
        if (orionSelectATimeNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionSelectATimeNavData = orionSelectATimeNavData6;
        }
        orionChangePartyScreenNavigator.navigateToChangeParty(new OrionChangePartyActivity.OrionChangePartyConfig(facilityInfo, orionProductType, productId, initialTimeToSelect, completionDeepLink, set2, orionSelectATimeNavData.getIsOnboarded(), false, null, 256, null), OrionAnalyticsProductType.INDIVIDUAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContainerStateChange() throws NoWhenBranchMatchedException {
        MAReviewSelectionExpandedPlansListView.ContainerState containerState;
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
        sendPlansAnalytics(containerState);
        if (this.planContainerState != MAReviewSelectionExpandedPlansListView.ContainerState.Opened || this.plansFetchedForSameHour) {
            return;
        }
        getPlans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onHourSelectionChanged(String hour) throws NoWhenBranchMatchedException {
        Object error;
        Map<String, OrionAvailableHour> map = this.availableTimes;
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map = null;
        }
        OrionAvailableHour orionAvailableHour = map.get(hour);
        if (orionAvailableHour != null) {
            this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
            Set times = orionAvailableHour.getTimes();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(times, 10));
            Iterator it = times.iterator();
            while (it.hasNext()) {
                arrayList.add(OrionAvailableTime.copy$default((OrionAvailableTime) it.next(), (LocalTime) null, (String) null, false, 3, (Object) null));
            }
            r0<UiState> r0Var = this._state;
            OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
            OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
            if (orionSelectTimeScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionSelectTimeScreenContent = null;
            }
            Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.NewHourFilterSelected(orionSelectTimeScreenContent, this.existingViewTypes, arrayList, new OrionSelectATimeViewModel$onHourSelectionChanged$1$result$1(this), new OrionSelectATimeViewModel$onHourSelectionChanged$1$result$2(this), new OrionSelectATimeViewModel$onHourSelectionChanged$1$result$3(this)));
            if (successInvoke instanceof Result.Success) {
                OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
                String str = orionAvailableHour.getHour().format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String searchWindow = this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(orionAvailableHour.getHour()));
                String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((OrionAvailableTime) it2.next()).getDisplayTime());
                }
                String str3 = str2 + "|" + ListExtensionsKt.joinWithCommas(arrayList2);
                OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
                if (orionSelectATimeNavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                } else {
                    orionSelectATimeNavData = orionSelectATimeNavData2;
                }
                orionSelectTimeAnalyticsHelper.trackActionSelectTimeSelectTimeFilterPressed(str, searchWindow, str3, orionSelectATimeNavData.getParkId());
                Result.Success success = successInvoke;
                this.existingViewTypes = (List) success.getData();
                this.isContinueEnabled = false;
                this.selectedHour = hour;
                this.plansFetchedForSameHour = false;
                error = new UiState.AvailableTimesUpdated((List) success.getData());
            } else {
                if (!(successInvoke instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                error = new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
            }
            r0Var.setValue(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimeSelectionChanged(LocalTime hour) {
        if (!this.isContinueEnabled) {
            this.isContinueEnabled = true;
            this._state.setValue(UiState.EnableContinue.INSTANCE);
        }
        this.timeSelected = hour;
        this._state.setValue(new UiState.TimeSelected(this.existingViewTypes));
    }

    private final void resetData() {
        this.eligibleGuests = SetsKt.emptySet();
        this.ineligibleGuests = SetsKt.emptySet();
        this.planContainerState = MAReviewSelectionExpandedPlansListView.ContainerState.Closed;
        this.plansFetchedForSameHour = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryFetchAvailability() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01271(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryFetchAvailableGuestsAndTimes() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01281(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPlansCall() {
        getPlans();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void sendPlansAnalytics(MAReviewSelectionExpandedPlansListView.ContainerState state) throws NoWhenBranchMatchedException {
        Map<String, OrionAvailableHour> map = this.availableTimes;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availableTimes");
            map = null;
        }
        OrionAvailableHour orionAvailableHour = map.get(this.selectedHour);
        if (orionAvailableHour != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i == 1) {
                OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
                String str = orionAvailableHour.getHour().format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                orionSelectTimeAnalyticsHelper.trackActionSelectTimePlansExpand(str, this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(orionAvailableHour.getHour())));
                return;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper2 = this.analyticsHelper;
            String str2 = orionAvailableHour.getHour().format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            orionSelectTimeAnalyticsHelper2.trackActionSelectTimePlansCollapse(str2, this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(orionAvailableHour.getHour())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendUserAlertAnalytics(OrionSelectTimeScreenContent screenContent, int ineligibleGuestsSize, String alertTitle) {
        String text;
        String id;
        TextWithAccessibility text2;
        String text3;
        TextWithAccessibility text4;
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) screenContent.getYourPartySection().getState().get("INELIGIBLE_TO_PURCHASE_TITLE");
        if (orionTextWithIcon == null || (text4 = orionTextWithIcon.getText()) == null || (text = text4.getText()) == null) {
            text = "";
        }
        OrionTextWithIcon orionTextWithIcon2 = (OrionTextWithIcon) screenContent.getYourPartySection().getState().get("INELIGIBLE_TO_PURCHASE_DESCRIPTION");
        String str = (orionTextWithIcon2 == null || (text2 = orionTextWithIcon2.getText()) == null || (text3 = text2.getText()) == null) ? "" : text3;
        OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
        OrionSelectATimeNavData orionSelectATimeNavData = this.navData;
        OrionSelectATimeNavData orionSelectATimeNavData2 = null;
        if (orionSelectATimeNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData = null;
        }
        String productId = orionSelectATimeNavData.getProductId();
        String str2 = text + ":" + ineligibleGuestsSize;
        OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
        if (orionSelectATimeNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionSelectATimeNavData2 = orionSelectATimeNavData3;
        }
        OrionFacilityInfo facilityInfo = orionSelectATimeNavData2.getFacilityInfo();
        orionSelectTimeAnalyticsHelper.trackActionSelectTimeUserAlert(productId, ineligibleGuestsSize, alertTitle, str2, str, (facilityInfo == null || (id = facilityInfo.getId()) == null) ? "" : id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showPlansLoader(List<? extends MADiffUtilAdapterItem> currentViewTypes) throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.PlansLoading(orionSelectTimeScreenContent, currentViewTypes));
        if (successInvoke instanceof Result.Success) {
            Result.Success success = successInvoke;
            this.existingViewTypes = (List) success.getData();
            return new UiState.PlanStateUpdated((List) success.getData());
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UiState showUnableToDisplay(final Function0<Unit> retryAction) throws NoWhenBranchMatchedException {
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.UnableToDisplay(orionSelectTimeScreenContent));
        if (successInvoke instanceof Result.Success) {
            return new UiState.UnableToDisplay((List) successInvoke.getData(), new OrionErrors.General(true), MAStackTraceAtCurrentLocation.Companion.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.n
                public final Object invoke(Object obj) {
                    return OrionSelectATimeViewModel.showUnableToDisplay$lambda$0(retryAction, (BannerAction) obj);
                }
            });
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showUnableToDisplay$lambda$0(Function0 function0, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "action");
        if (bannerAction instanceof BannerAction.Retry) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private final LocalDateTime toLocalDateTimeToday(LocalTime localTime) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), localTime);
        Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
        return localDateTimeOf;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc A[EDGE_INSN: B:45:0x00fc->B:29:0x00ad BREAK  A[LOOP:2: B:38:0x00d0->B:147:0x00d0]] */
    public final void continueWithEligibilityResult(@NotNull final LocalTime timeSelected, @NotNull Result<GuestEligibilityResponse> timeEligibilityResult) {
        List eligibility;
        OrionConflictType eligible;
        List list;
        Iterator it;
        GuestEligibility guestEligibility;
        Intrinsics.checkNotNullParameter(timeSelected, "timeSelected");
        Intrinsics.checkNotNullParameter(timeEligibilityResult, "timeEligibilityResult");
        if (!(timeEligibilityResult instanceof Result.Success)) {
            if (!(timeEligibilityResult instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this._state.setValue(new UiState.Error(new OrionErrors.General(true), ((Result.Failure) timeEligibilityResult).getException(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.m
                public final Object invoke(Object obj) {
                    return OrionSelectATimeViewModel.continueWithEligibilityResult$lambda$1(this.a, timeSelected, (BannerAction) obj);
                }
            }));
            return;
        }
        Result.Success success = (Result.Success) timeEligibilityResult;
        String type = null;
        if (!containsOneOfTheseConflicts(((GuestEligibilityResponse) success.getData()).getEligibility(), SetsKt.setOf(new ConflictTypes[]{ConflictTypes.TOO_EARLY_FOR_PARK_HOPPING, ConflictTypes.TOO_EARLY_FOR_FIRST_PARK}))) {
            OrionSelectATimeNavOutputs orionSelectATimeNavOutputs = this.selectATimeNavOutputs;
            OrionSelectATimeNavData orionSelectATimeNavData = this.navData;
            if (orionSelectATimeNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData = null;
            }
            String activeGuestId = orionSelectATimeNavData.getActiveGuestId();
            OrionSelectATimeNavData orionSelectATimeNavData2 = this.navData;
            if (orionSelectATimeNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData2 = null;
            }
            String productId = orionSelectATimeNavData2.getProductId();
            OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
            if (orionSelectATimeNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData3 = null;
            }
            OrionFacilityInfo facilityInfo = orionSelectATimeNavData3.getFacilityInfo();
            OrionSelectATimeNavData orionSelectATimeNavData4 = this.navData;
            if (orionSelectATimeNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData4 = null;
            }
            String completionDeepLink = orionSelectATimeNavData4.getCompletionDeepLink();
            OrionSelectATimeNavData orionSelectATimeNavData5 = this.navData;
            if (orionSelectATimeNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData5 = null;
            }
            String attractionName = orionSelectATimeNavData5.getAttractionName();
            OrionSelectATimeNavData orionSelectATimeNavData6 = this.navData;
            if (orionSelectATimeNavData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData6 = null;
            }
            String parkName = orionSelectATimeNavData6.getParkName();
            OrionSelectATimeNavData orionSelectATimeNavData7 = this.navData;
            if (orionSelectATimeNavData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData7 = null;
            }
            String parkId = orionSelectATimeNavData7.getParkId();
            Set<OrionGuestModel> set = this.eligibleGuests;
            OrionSelectATimeNavData orionSelectATimeNavData8 = this.navData;
            if (orionSelectATimeNavData8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData8 = null;
            }
            orionSelectATimeNavOutputs.timeSelected(activeGuestId, productId, facilityInfo, timeSelected, completionDeepLink, attractionName, parkName, parkId, set, orionSelectATimeNavData8.getIneligibleGuests());
            return;
        }
        OrionSelectATimeNavData orionSelectATimeNavData9 = this.navData;
        if (orionSelectATimeNavData9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionSelectATimeNavData9 = null;
        }
        OrionFacilityInfo facilityInfo2 = orionSelectATimeNavData9.getFacilityInfo();
        if (facilityInfo2 != null) {
            Set<OrionGuestModel> set2 = this.eligibleGuests;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            for (OrionGuestModel orionGuestModel : set2) {
                List eligibility2 = ((GuestEligibilityResponse) success.getData()).getEligibility();
                if (eligibility2 == null) {
                    eligibility = ((GuestEligibilityResponse) success.getData()).getEligibility();
                    if (eligibility == null) {
                        eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                        break;
                    }
                    list = eligibility;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                break;
                            } else {
                                guestEligibility = (GuestEligibility) it.next();
                                if (!Intrinsics.areEqual(guestEligibility.getGuestId(), orionGuestModel.getGuestId())) {
                                }
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                break;
                            } else {
                                guestEligibility = (GuestEligibility) it.next();
                                if (!Intrinsics.areEqual(guestEligibility.getGuestId(), orionGuestModel.getGuestId())) {
                                }
                            }
                        }
                    }
                } else {
                    List list2 = eligibility2;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        eligibility = ((GuestEligibilityResponse) success.getData()).getEligibility();
                        if (eligibility == null) {
                            eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                            break;
                        }
                        list = eligibility;
                        if (!(list instanceof Collection)) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                    break;
                                } else {
                                    guestEligibility = (GuestEligibility) it.next();
                                    if (!Intrinsics.areEqual(guestEligibility.getGuestId(), orionGuestModel.getGuestId())) {
                                    }
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                    break;
                                } else {
                                    guestEligibility = (GuestEligibility) it.next();
                                    if (!Intrinsics.areEqual(guestEligibility.getGuestId(), orionGuestModel.getGuestId())) {
                                    }
                                }
                            }
                        }
                    } else {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                eligibility = ((GuestEligibilityResponse) success.getData()).getEligibility();
                                if (eligibility == null) {
                                    eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                    break;
                                }
                                list = eligibility;
                                if (!(list instanceof Collection) && list.isEmpty()) {
                                    eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        eligible = OrionConflictType.INSTANCE.getELIGIBLE();
                                        break;
                                    }
                                    guestEligibility = (GuestEligibility) it.next();
                                    if (!Intrinsics.areEqual(guestEligibility.getGuestId(), orionGuestModel.getGuestId()) && Intrinsics.areEqual(guestEligibility.getType(), "TOO_EARLY_FOR_FIRST_PARK")) {
                                        eligible = new OrionConflictType("TOO_EARLY_FOR_FIRST_PARK");
                                        break;
                                    }
                                }
                            } else {
                                GuestEligibility guestEligibility2 = (GuestEligibility) it2.next();
                                if (Intrinsics.areEqual(guestEligibility2.getGuestId(), orionGuestModel.getGuestId()) && Intrinsics.areEqual(guestEligibility2.getType(), "TOO_EARLY_FOR_PARK_HOPPING")) {
                                    eligible = new OrionConflictType("TOO_EARLY_FOR_PARK_HOPPING");
                                }
                            }
                        }
                    }
                }
                OrionConflictType orionConflictType = eligible;
                arrayList.add(new OrionGuestModel(orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId(), orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), orionGuestModel.isCastIssuedPass(), orionConflictType, orionGuestModel.getAdmissionType(), new OrionGuestModel.PartyIneligibleReasonInfo(orionConflictType.getType(), null, 2, null)));
            }
            Set set3 = CollectionsKt.toSet(arrayList);
            OrionSelectATimeNavOutputs orionSelectATimeNavOutputs2 = this.selectATimeNavOutputs;
            OrionSelectATimeNavData orionSelectATimeNavData10 = this.navData;
            if (orionSelectATimeNavData10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData10 = null;
            }
            String attractionName2 = orionSelectATimeNavData10.getAttractionName();
            OrionSelectATimeNavData orionSelectATimeNavData11 = this.navData;
            if (orionSelectATimeNavData11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData11 = null;
            }
            String productId2 = orionSelectATimeNavData11.getProductId();
            OrionSelectATimeNavData orionSelectATimeNavData12 = this.navData;
            if (orionSelectATimeNavData12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData12 = null;
            }
            String parkName2 = orionSelectATimeNavData12.getParkName();
            OrionSelectATimeNavData orionSelectATimeNavData13 = this.navData;
            if (orionSelectATimeNavData13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData13 = null;
            }
            String bookingWindow = orionSelectATimeNavData13.getBookingWindow();
            OrionSelectATimeNavData orionSelectATimeNavData14 = this.navData;
            if (orionSelectATimeNavData14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData14 = null;
            }
            OrionJamNavData orionJamNavData = new OrionJamNavData(attractionName2, facilityInfo2, productId2, set3, parkName2, bookingWindow, false, orionSelectATimeNavData14.getProductType());
            OrionSelectATimeNavData orionSelectATimeNavData15 = this.navData;
            if (orionSelectATimeNavData15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData15 = null;
            }
            String completionDeepLink2 = orionSelectATimeNavData15.getCompletionDeepLink();
            OrionSelectATimeNavData orionSelectATimeNavData16 = this.navData;
            if (orionSelectATimeNavData16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData16 = null;
            }
            String activeGuestId2 = orionSelectATimeNavData16.getActiveGuestId();
            OrionSelectATimeNavData orionSelectATimeNavData17 = this.navData;
            if (orionSelectATimeNavData17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData17 = null;
            }
            String productId3 = orionSelectATimeNavData17.getProductId();
            OrionSelectATimeNavData orionSelectATimeNavData18 = this.navData;
            if (orionSelectATimeNavData18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData18 = null;
            }
            OrionFacilityInfo facilityInfo3 = orionSelectATimeNavData18.getFacilityInfo();
            OrionSelectATimeNavData orionSelectATimeNavData19 = this.navData;
            if (orionSelectATimeNavData19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData19 = null;
            }
            String attractionName3 = orionSelectATimeNavData19.getAttractionName();
            OrionSelectATimeNavData orionSelectATimeNavData20 = this.navData;
            if (orionSelectATimeNavData20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData20 = null;
            }
            String parkName3 = orionSelectATimeNavData20.getParkName();
            OrionSelectATimeNavData orionSelectATimeNavData21 = this.navData;
            if (orionSelectATimeNavData21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData21 = null;
            }
            String parkId2 = orionSelectATimeNavData21.getParkId();
            Set set4 = set3;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set4) {
                OrionConflictType conflictType = ((OrionGuestModel) obj).getConflictType();
                if (conflictType != null) {
                    type = conflictType.getType();
                }
                if (Intrinsics.areEqual(type, "ELIGIBLE")) {
                    arrayList2.add(obj);
                }
                type = null;
            }
            Set<OrionGuestModel> set5 = CollectionsKt.toSet(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : set4) {
                OrionConflictType conflictType2 = ((OrionGuestModel) obj2).getConflictType();
                if (!Intrinsics.areEqual(conflictType2 != null ? conflictType2.getType() : null, "ELIGIBLE")) {
                    arrayList3.add(obj2);
                }
            }
            orionSelectATimeNavOutputs2.guestIsIneligibleBasedOnTimeAndProduct(orionJamNavData, completionDeepLink2, activeGuestId2, productId3, facilityInfo3, timeSelected, attractionName3, parkName3, parkId2, set5, CollectionsKt.toSet(arrayList3));
        }
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull OrionSelectATimeNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        this.eligibleGuests = navData.getEligibleGuests();
        this.ineligibleGuests = navData.getIneligibleGuests();
        this.productType = navData.getProductType();
        this._state.setValue(UiState.Loading.INSTANCE);
        LocalTime initialTimeToSelect = navData.getInitialTimeToSelect();
        this.initialSelectedDisplayHour = initialTimeToSelect != null ? initialTimeToSelect.format(DateTimeFormatterPatterns.INSTANCE.getHourAMPMPattern()) : null;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01261(navData, null), 3, (Object) null);
    }

    public final void onContinueSelected() {
        String id;
        this._state.setValue(UiState.Loading.INSTANCE);
        LocalTime localTime = this.timeSelected;
        if (localTime != null) {
            OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper = this.analyticsHelper;
            OrionSelectATimeNavData orionSelectATimeNavData = this.navData;
            OrionSelectATimeNavData orionSelectATimeNavData2 = null;
            if (orionSelectATimeNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData = null;
            }
            String attractionName = orionSelectATimeNavData.getAttractionName();
            OrionSelectATimeNavData orionSelectATimeNavData3 = this.navData;
            if (orionSelectATimeNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData3 = null;
            }
            String parkName = orionSelectATimeNavData3.getParkName();
            String str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String searchWindow = this.analyticsHelper.getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), toLocalDateTimeToday(localTime));
            OrionSelectATimeNavData orionSelectATimeNavData4 = this.navData;
            if (orionSelectATimeNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData4 = null;
            }
            OrionFacilityInfo facilityInfo = orionSelectATimeNavData4.getFacilityInfo();
            if (facilityInfo == null || (id = facilityInfo.getId()) == null) {
                id = "";
            }
            int size = this.eligibleGuests.size();
            OrionSelectATimeNavData orionSelectATimeNavData5 = this.navData;
            if (orionSelectATimeNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionSelectATimeNavData5 = null;
            }
            String parkId = orionSelectATimeNavData5.getParkId();
            OrionSelectATimeNavData orionSelectATimeNavData6 = this.navData;
            if (orionSelectATimeNavData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionSelectATimeNavData2 = orionSelectATimeNavData6;
            }
            orionSelectTimeAnalyticsHelper.trackActionSelectTimeContinuePressed(attractionName, parkName, str, searchWindow, id, size, parkId, orionSelectATimeNavData2.getProductId());
            getTimeSelectionEligibilityForAProduct(localTime);
        }
    }

    public final void onPartyUpdated(@NotNull Set<OrionGuestModel> updatedParty) {
        Intrinsics.checkNotNullParameter(updatedParty, "updatedParty");
        resetData();
        this.eligibleGuests = updatedParty;
        retryFetchAvailability();
    }

    public final void resumeFlow() {
        Object error;
        r0<UiState> r0Var = this._state;
        OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory = this.viewTypeFactory;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = this.screenContent;
        OrionSelectTimeScreenContent orionSelectTimeScreenContent2 = null;
        if (orionSelectTimeScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionSelectTimeScreenContent = null;
        }
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.invoke(new OrionSelectATimeViewTypeFactory.ScreenState.ScreenStateResumed(orionSelectTimeScreenContent, this.existingViewTypes, this.timeSelected));
        if (successInvoke instanceof Result.Success) {
            this.existingViewTypes = (List) successInvoke.getData();
            List<? extends MADiffUtilAdapterItem> list = this.existingViewTypes;
            OrionSelectTimeScreenContent orionSelectTimeScreenContent3 = this.screenContent;
            if (orionSelectTimeScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionSelectTimeScreenContent3 = null;
            }
            TextWithAccessibility screenTitle = orionSelectTimeScreenContent3.getScreenTitle();
            OrionSelectTimeScreenContent orionSelectTimeScreenContent4 = this.screenContent;
            if (orionSelectTimeScreenContent4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionSelectTimeScreenContent2 = orionSelectTimeScreenContent4;
            }
            error = new UiState.ResumeScreenState(list, screenTitle, orionSelectTimeScreenContent2.getContinueButton(), this.timeSelected != null);
        } else {
            if (!(successInvoke instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            error = new UiState.Error(new OrionErrors.General(false), ((Result.Failure) successInvoke).getException(), null, 4, null);
        }
        r0Var.setValue(error);
    }
}
