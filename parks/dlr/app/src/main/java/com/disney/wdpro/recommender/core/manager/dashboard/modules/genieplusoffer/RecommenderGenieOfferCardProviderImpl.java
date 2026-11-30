package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.database.dto.model.BannerCopy;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardConfigurationData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardModuleData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.model.HomeTileInfo;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ*\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00106\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R(\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010\u0016\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "locationRegionRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "getHomeTileRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;)V", "", "provideDashboardInfoIfReady", "()V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;", "callback", "provideDashboardInfo", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchHomeTileAndProvideCallback", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "itineraryResponse", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "genieOfferDashboardModuleData", "provideCallbackToParkApps", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyFailure", "getRecommenderGenieOfferCardDataModel", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "dashboardDataResult", "Lcom/disney/wdpro/dash/g;", "", "retrievedDashboardDocuments", "Z", "dataModelCallback", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;", "genieOfferDashboardModelData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "Landroid/content/SharedPreferences;", "sharedPreferencesV2", "Landroid/content/SharedPreferences;", "getSharedPreferencesV2", "()Landroid/content/SharedPreferences;", "setSharedPreferencesV2", "(Landroid/content/SharedPreferences;)V", "getSharedPreferencesV2$annotations", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieOfferCardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieOfferCardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n295#2,2:184\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieOfferCardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl\n*L\n142#1:184,2\n*E\n"})
public final class RecommenderGenieOfferCardProviderImpl implements RecommenderGenieOfferCardProvider {

    @NotNull
    private static final String LETTER_T = "T";

    @NotNull
    private static final String RECOMMENDER_GENIE_PLUS_MODULE_ID = "com.disney.dashboard.module.genieoffer";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @Nullable
    private g<DashboardData> dashboardDataResult;

    @Nullable
    private RecommenderGenieOfferCardListener dataModelCallback;

    @Nullable
    private DashboardModuleData genieOfferDashboardModelData;

    @NotNull
    private final RecommenderGetHomeTileRepository getHomeTileRepository;

    @NotNull
    private final RecommenderLocationRegionRepository locationRegionRepository;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    private boolean retrievedDashboardDocuments;

    @Inject
    public SharedPreferences sharedPreferencesV2;

    @NotNull
    private final x time;

    @NotNull
    private final OldOnboardingViewModel viewModel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl", f = "RecommenderGenieOfferCardProviderImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {106, 113, 124, 127}, m = "fetchHomeTileAndProvideCallback", n = {"callback", "dateOutputFormatter", "getHomeTileDate", "callback", "dateOutputFormatter", "getHomeTileDate", "guestAffiliations", "callback", "dateOutputFormatter", "getHomeTileDate", "guestAffiliations", "regionIds", "response", "callback", "dateOutputFormatter", "getHomeTileDate", "guestAffiliations", "e"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderGenieOfferCardProviderImpl.this.fetchHomeTileAndProvideCallback(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$notifyFailure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$notifyFailure$2", f = "RecommenderGenieOfferCardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderGenieOfferCardListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = recommenderGenieOfferCardListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            t<RecommenderGenieOfferCardDataRefreshResult> tVar = new t<RecommenderGenieOfferCardDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$notifyFailure$2$response$1
            };
            tVar.setResult(false);
            this.$callback.onChange(tVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$2", f = "RecommenderGenieOfferCardProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00102 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderGenieOfferCardListener $callback;
        final /* synthetic */ RecommenderGenieOfferCardDataModelImpl $offerModelData;
        final /* synthetic */ RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1 $refreshResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00102(RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1 recommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1, RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super C00102> continuation) {
            super(2, continuation);
            this.$refreshResponse = recommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1;
            this.$offerModelData = recommenderGenieOfferCardDataModelImpl;
            this.$callback = recommenderGenieOfferCardListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00102(this.$refreshResponse, this.$offerModelData, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            setResult(new RecommenderGenieOfferCardDataRefreshResult(true, this.$offerModelData));
            setResult(true);
            this.$callback.onChange(this.$refreshResponse);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2", f = "RecommenderGenieOfferCardProviderImpl.kt", i = {}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_SINGLE_DAY_MULTIPLE_EXP_MULTIPLE_PARK_ORDER_LEVEL, 94}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderGenieOfferCardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieOfferCardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n295#2,2:184\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieOfferCardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2\n*L\n85#1:184,2\n*E\n"})
    static final class C00112 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderGenieOfferCardListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00112(RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super C00112> continuation) {
            super(2, continuation);
            this.$callback = recommenderGenieOfferCardListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderGenieOfferCardProviderImpl.this.new C00112(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
        
            if (r9.notifyFailure(r1, r8) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        
            if (r8 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r8v1, types: [com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideDashboardInfo$2] */
        /* JADX WARN: Type inference failed for: r8v10 */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String minAppVersion;
            Object next;
            Object objFetchHomeTileAndProvideCallback;
            DashboardConfigurationData configurations;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl = RecommenderGenieOfferCardProviderImpl.this;
                    Iterator it = recommenderGenieOfferCardProviderImpl.recommenderThemer.getDashboardModulesData().iterator();
                    do {
                        minAppVersion = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((DashboardModuleData) next).getConfigurations().getModuleId(), "com.disney.dashboard.module.genieoffer"));
                    recommenderGenieOfferCardProviderImpl.genieOfferDashboardModelData = (DashboardModuleData) next;
                    com.disney.wdpro.commons.utils.a aVar = RecommenderGenieOfferCardProviderImpl.this.appVersionUtils;
                    DashboardModuleData dashboardModuleData = RecommenderGenieOfferCardProviderImpl.this.genieOfferDashboardModelData;
                    if (dashboardModuleData != null && (configurations = dashboardModuleData.getConfigurations()) != null) {
                        minAppVersion = configurations.getMinAppVersion();
                    }
                    if (aVar.b(minAppVersion, false)) {
                        RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl2 = RecommenderGenieOfferCardProviderImpl.this;
                        RecommenderGenieOfferCardListener recommenderGenieOfferCardListener = this.$callback;
                        this.label = 2;
                        objFetchHomeTileAndProvideCallback = recommenderGenieOfferCardProviderImpl2.fetchHomeTileAndProvideCallback(recommenderGenieOfferCardListener, this);
                    } else {
                        RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl3 = RecommenderGenieOfferCardProviderImpl.this;
                        RecommenderGenieOfferCardListener recommenderGenieOfferCardListener2 = this.$callback;
                        this.label = 1;
                    }
                    this = objFetchHomeTileAndProvideCallback;
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
                this = objFetchHomeTileAndProvideCallback;
            } catch (Exception e) {
                RecommenderGenieOfferCardProviderImpl.this.crashHelper.recordHandledException(e);
                e.getMessage();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderGenieOfferCardProviderImpl(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull x xVar, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull RecommenderLocationRegionRepository recommenderLocationRegionRepository, @NotNull o oVar, @NotNull RecommenderGetHomeTileRepository recommenderGetHomeTileRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recommenderLocationRegionRepository, "locationRegionRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderGetHomeTileRepository, "getHomeTileRepository");
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.appVersionUtils = aVar;
        this.time = xVar;
        this.viewModel = oldOnboardingViewModel;
        this.locationRegionRepository = recommenderLocationRegionRepository;
        this.crashHelper = oVar;
        this.getHomeTileRepository = recommenderGetHomeTileRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0169, code lost:
    
        if (provideCallbackToParkApps(r8, r9, r6, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019c, code lost:
    
        if (notifyFailure(r5, r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchHomeTileAndProvideCallback(RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        SimpleDateFormat simpleDateFormat;
        List<String> list;
        RecommenderGenieOfferCardListener recommenderGenieOfferCardListener2;
        List<String> list2;
        Exception e;
        SimpleDateFormat simpleDateFormat2;
        RecommenderGenieOfferCardListener recommenderGenieOfferCardListener3;
        SimpleDateFormat simpleDateFormat3;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
                simpleDateFormat4.setTimeZone(this.time.F());
                str = simpleDateFormat4.format(this.time.i().getTime());
                l0 l0VarB = g1.b();
                RecommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$guestAffiliations$1 recommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$guestAffiliations$1 = new RecommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$guestAffiliations$1(this, null);
                anonymousClass1.L$0 = recommenderGenieOfferCardListener;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat4);
                anonymousClass1.L$2 = str;
                anonymousClass1.label = 1;
                Object objG = i.g(l0VarB, recommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$guestAffiliations$1, anonymousClass1);
                if (objG != coroutine_suspended) {
                    simpleDateFormat = simpleDateFormat4;
                    obj = objG;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                String str2 = (String) anonymousClass1.L$2;
                SimpleDateFormat simpleDateFormat5 = (SimpleDateFormat) anonymousClass1.L$1;
                RecommenderGenieOfferCardListener recommenderGenieOfferCardListener4 = (RecommenderGenieOfferCardListener) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                recommenderGenieOfferCardListener = recommenderGenieOfferCardListener4;
                simpleDateFormat = simpleDateFormat5;
            } else if (i2 == 2) {
                list2 = (List) anonymousClass1.L$3;
                str = (String) anonymousClass1.L$2;
                simpleDateFormat3 = (SimpleDateFormat) anonymousClass1.L$1;
                recommenderGenieOfferCardListener3 = (RecommenderGenieOfferCardListener) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    List<String> list3 = (List) obj;
                    RecommenderGetHomeTileRepository recommenderGetHomeTileRepository = this.getHomeTileRepository;
                    Intrinsics.checkNotNull(str);
                    String strSubstring = str.substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    V1ItineraryResponse homeTile = recommenderGetHomeTileRepository.getHomeTile(list2, strSubstring, list3, this.recommenderThemer.getInt(MerlinIntType.DashboardCacheTimeSeconds) * RecommenderConstants.RECOMMENDATION_VIEW_TYPE);
                    DashboardModuleData dashboardModuleData = this.genieOfferDashboardModelData;
                    anonymousClass1.L$0 = recommenderGenieOfferCardListener3;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(homeTile);
                    anonymousClass1.label = 3;
                } catch (Exception e2) {
                    e = e2;
                    simpleDateFormat2 = simpleDateFormat3;
                    recommenderGenieOfferCardListener2 = recommenderGenieOfferCardListener3;
                    this.crashHelper.recordHandledException(e);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderGenieOfferCardListener2);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(e);
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 4;
                }
            } else if (i2 == 3) {
                list2 = (List) anonymousClass1.L$3;
                str = (String) anonymousClass1.L$2;
                simpleDateFormat2 = (SimpleDateFormat) anonymousClass1.L$1;
                recommenderGenieOfferCardListener2 = (RecommenderGenieOfferCardListener) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    this.crashHelper.recordHandledException(e);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderGenieOfferCardListener2);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(e);
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 4;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            l0 l0VarB2 = g1.b();
            RecommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$regionIds$1 recommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$regionIds$1 = new RecommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$regionIds$1(this, null);
            anonymousClass1.L$0 = recommenderGenieOfferCardListener;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat);
            anonymousClass1.L$2 = str;
            anonymousClass1.L$3 = list;
            anonymousClass1.label = 2;
            Object objG2 = i.g(l0VarB2, recommenderGenieOfferCardProviderImpl$fetchHomeTileAndProvideCallback$regionIds$1, anonymousClass1);
            if (objG2 != coroutine_suspended) {
                SimpleDateFormat simpleDateFormat6 = simpleDateFormat;
                recommenderGenieOfferCardListener3 = recommenderGenieOfferCardListener;
                list2 = list;
                obj = objG2;
                simpleDateFormat3 = simpleDateFormat6;
                List<String> list4 = (List) obj;
                RecommenderGetHomeTileRepository recommenderGetHomeTileRepository2 = this.getHomeTileRepository;
                Intrinsics.checkNotNull(str);
                String strSubstring2 = str.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                V1ItineraryResponse homeTile2 = recommenderGetHomeTileRepository2.getHomeTile(list2, strSubstring2, list4, this.recommenderThemer.getInt(MerlinIntType.DashboardCacheTimeSeconds) * RecommenderConstants.RECOMMENDATION_VIEW_TYPE);
                DashboardModuleData dashboardModuleData2 = this.genieOfferDashboardModelData;
                anonymousClass1.L$0 = recommenderGenieOfferCardListener3;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat3);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(list4);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(homeTile2);
                anonymousClass1.label = 3;
            }
        } catch (Exception e4) {
            recommenderGenieOfferCardListener2 = recommenderGenieOfferCardListener;
            list2 = list;
            e = e4;
            simpleDateFormat2 = simpleDateFormat;
            this.crashHelper.recordHandledException(e);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderGenieOfferCardListener2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(list2);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(e);
            anonymousClass1.L$5 = null;
            anonymousClass1.label = 4;
        }
        list = (List) obj;
        this.viewModel.selectedDate$recommender_lib_release().postValue(Boxing.boxLong(this.time.i().getTimeInMillis()));
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRecommenderGenieOfferCardDataModel$lambda$0$0(RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl, g gVar) {
        recommenderGenieOfferCardProviderImpl.retrievedDashboardDocuments = true;
        recommenderGenieOfferCardProviderImpl.provideDashboardInfoIfReady();
    }

    public static /* synthetic */ void getSharedPreferencesV2$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notifyFailure(RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new AnonymousClass2(recommenderGenieOfferCardListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1] */
    public final Object provideCallbackToParkApps(V1ItineraryResponse v1ItineraryResponse, DashboardModuleData dashboardModuleData, RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super Unit> continuation) {
        Object next;
        ?? r2 = new t<RecommenderGenieOfferCardDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideCallbackToParkApps$refreshResponse$1
        };
        Float geniePlusPrice = v1ItineraryResponse.getGeniePlusPrice();
        if (geniePlusPrice == null || v1ItineraryResponse.getGeniePlusBannerState() == null) {
            Object objNotifyFailure = notifyFailure(recommenderGenieOfferCardListener, continuation);
            return objNotifyFailure == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNotifyFailure : Unit.INSTANCE;
        }
        HomeTileInfo homeTileInfo = v1ItineraryResponse.getHomeTileInfo();
        String geniePlusHomeTileStateEnum = homeTileInfo != null ? homeTileInfo.getGeniePlusHomeTileStateEnum() : null;
        Iterator<T> it = this.recommenderThemer.getDashboardModulesV2Data().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BannerCopy) next).getKey(), geniePlusHomeTileStateEnum));
        BannerCopy bannerCopy = (BannerCopy) next;
        String stringRoundOrDecimal = RecommenderItineraryUtilsKt.toStringRoundOrDecimal(geniePlusPrice.floatValue());
        if (geniePlusHomeTileStateEnum == null || bannerCopy == null || Intrinsics.areEqual(bannerCopy.getKey(), RecommenderGenieOfferCardDataModelImpl.NO_TILE)) {
            Object objNotifyFailure2 = notifyFailure(recommenderGenieOfferCardListener, continuation);
            return objNotifyFailure2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNotifyFailure2 : Unit.INSTANCE;
        }
        Object objG = i.g(g1.c(), new C00102(r2, new RecommenderGenieOfferCardDataModelImpl(this.context, dashboardModuleData, stringRoundOrDecimal, bannerCopy, v1ItineraryResponse.getGeniePlusBannerState()), recommenderGenieOfferCardListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object provideDashboardInfo(RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super Unit> continuation) {
        Object objG = q0.g(new C00112(recommenderGenieOfferCardListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    private final void provideDashboardInfoIfReady() {
        RecommenderGenieOfferCardListener recommenderGenieOfferCardListener;
        if (!this.retrievedDashboardDocuments || this.dataModelCallback == null) {
            return;
        }
        if (!getSharedPreferencesV2().getBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH_HOME_TILE, false) && (recommenderGenieOfferCardListener = this.dataModelCallback) != null) {
            i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1(this, recommenderGenieOfferCardListener, null), 3, (Object) null);
        }
        getSharedPreferencesV2().edit().putBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH_HOME_TILE, false).apply();
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProvider
    public void getRecommenderGenieOfferCardDataModel(@NotNull RecommenderGenieOfferCardListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dataModelCallback = callback;
        g<DashboardData> gVar = this.dashboardDataResult;
        if (gVar != null) {
            gVar.O1();
        }
        this.recommenderThemer.refreshDocuments();
        g<DashboardData> dashboardDocumentResult = this.recommenderThemer.getDashboardDocumentResult();
        dashboardDocumentResult.q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.a
            public final void a(Object obj) {
                RecommenderGenieOfferCardProviderImpl.getRecommenderGenieOfferCardDataModel$lambda$0$0(this.a, (g) obj);
            }
        });
        this.dashboardDataResult = dashboardDocumentResult;
    }

    @NotNull
    public final SharedPreferences getSharedPreferencesV2() {
        SharedPreferences sharedPreferences = this.sharedPreferencesV2;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferencesV2");
        return null;
    }

    public final void setSharedPreferencesV2(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferencesV2 = sharedPreferences;
    }
}
