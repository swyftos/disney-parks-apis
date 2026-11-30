package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import com.disney.wdpro.recommender.services.model.GetHomeTileResponse;
import com.disney.wdpro.recommender.services.model.Queue;
import com.disney.wdpro.recommender.services.model.QueueBoardingGroupType;
import com.disney.wdpro.recommender.services.model.QueueDayPhase;
import com.disney.wdpro.recommender.services.model.QueuePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001SB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010!J)\u0010(\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00109R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010<R\u0016\u0010=\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR$\u0010O\u001a\u00020&2\u0006\u0010J\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010R\u001a\u00020&2\u0006\u0010J\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010N¨\u0006T"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProviderImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "recommenderServiceApi", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "locationRegionRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Landroid/content/SharedPreferences;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardListener;", "callback", "", "provideDashboardInfo", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardListener;)V", "notifyFailure", "", "callbackTime", "setUpTimedUpdate", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardListener;)V", "facilityId", "checkFacilityStatus", "Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "getHomeTileResponse", "", "hasOnboarded", "transformData", "(Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;ZLcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardListener;)V", "", "mockDataId", "provideMockResponse", "(ILcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardListener;)V", "", "density", "getDrawableFolder", "(F)Ljava/lang/String;", "getRecommenderVirtualQueueDashboardDataModel", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/analytics/o;", "_useMockData", "Z", "_useMockTimer", "I", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "dashboardDataResult", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "itineraryDataResult", "value", "getUseMockData", "()Z", "setUseMockData", "(Z)V", "useMockData", "getUseMockTimer", "setUseMockTimer", "useMockTimer", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderVirtualQueueDashboardProviderImpl implements RecommenderVirtualQueueDashboardProvider {

    @NotNull
    public static final String GET_DATA_DASHBOARD_DATA_THREAD = "GetDataDashboardDataThread";

    @NotNull
    public static final String GET_RECOMMENDER_VQ_DASHBOARD_DATA_THREAD = "GetRecommenderVQDashboardDataThread";
    private static final boolean MOCK_MULTIPLES_QUEUES_OPEN = true;

    @NotNull
    private static final String MOCK_MULTIPLES_QUEUES_OPENING_TIME = "12:15:00";
    private static final boolean MOCK_MULTIPLE_QUEUES_UPCOMING = true;
    private static final int MOCK_QUEUE_BOARDING_GROUP_125 = 125;
    private static final int MOCK_QUEUE_BOARDING_GROUP_42 = 42;

    @NotNull
    private static final String MOCK_QUEUE_CONTENT_ID = "vq_default";
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END_15 = 15;
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END_45 = 45;
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START_12 = 12;
    private static final int MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START_40 = 40;

    @NotNull
    private static final String MOCK_QUEUE_EXPIRES_AT = "21:25:00";

    @NotNull
    private static final String MOCK_QUEUE_EXTERNAL_DEFINITION_ID = "80010110;entityType=Attraction";

    @NotNull
    private static final String MOCK_QUEUE_ID = "123";
    private static final boolean MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE = false;
    private static final boolean MOCK_QUEUE_IS_ACCEPTING_JOINS_TRUE = true;
    private static final boolean MOCK_QUEUE_IS_SUMMONED = true;

    @NotNull
    private static final String MOCK_QUEUE_NAME = "Big Thunder Mountain Railroad";
    private static final int MOCK_QUEUE_PROGRESS_0 = 0;
    private static final int MOCK_QUEUE_PROGRESS_100 = 100;
    private static final int MOCK_QUEUE_PROGRESS_55 = 55;
    private static final int MOCK_QUEUE_WAIT_TIME_60 = 60;
    public static final int PROGRESS_25 = 25;
    public static final int PROGRESS_50 = 50;
    public static final int PROGRESS_75 = 75;
    public static final long UPDATE_DELAY = 5000;
    private boolean _useMockData;
    private boolean _useMockTimer;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @Nullable
    private com.disney.wdpro.dash.g<DashboardData> dashboardDataResult;

    @NotNull
    private final FacilityManager facilityManager;

    @Nullable
    private Handler handler;

    @Nullable
    private com.disney.wdpro.dash.g<ItineraryData> itineraryDataResult;

    @NotNull
    private final RecommenderLocationRegionRepository locationRegionRepository;
    private int mockDataId;

    @NotNull
    private final RecommenderServiceApi recommenderServiceApi;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderVirtualQueueDashboardProviderImpl(@NotNull Context context, @NotNull RecommenderServiceApi recommenderServiceApi, @NotNull RecommenderThemer recommenderThemer, @NotNull SharedPreferences sharedPreferences, @NotNull x xVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull FacilityManager facilityManager, @NotNull AuthenticationManager authenticationManager, @NotNull RecommenderLocationRegionRepository recommenderLocationRegionRepository, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderServiceApi, "recommenderServiceApi");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(recommenderLocationRegionRepository, "locationRegionRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.recommenderServiceApi = recommenderServiceApi;
        this.recommenderThemer = recommenderThemer;
        this.sharedPreferences = sharedPreferences;
        this.time = xVar;
        this.appVersionUtils = aVar;
        this.facilityManager = facilityManager;
        this.authenticationManager = authenticationManager;
        this.locationRegionRepository = recommenderLocationRegionRepository;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void checkFacilityStatus(final String facilityId, final RecommenderVirtualQueueDashboardListener callback) throws NoWhenBranchMatchedException {
        int i;
        Handler handler;
        WaitTimeInfo facilityStatus = this.facilityManager.getFacilityStatus(facilityId);
        if (facilityStatus != null) {
            if (!facilityStatus.isVirtualQueue()) {
                provideDashboardInfo(callback);
            } else {
                if (!this.recommenderThemer.getBoolean(MerlinBooleanType.DashboardAllowStatusUpdates) || (i = this.recommenderThemer.getInt(MerlinIntType.DashboardStatusUpdateMinutes) * RecommenderConstants.MILLISECONDS_PER_MINUTE) <= 0 || (handler = this.handler) == null) {
                    return;
                }
                handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.f
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // java.lang.Runnable
                    public final void run() throws NoWhenBranchMatchedException {
                        this.a.checkFacilityStatus(facilityId, callback);
                    }
                }, i);
            }
        }
    }

    private final String getDrawableFolder(float density) {
        double d = density;
        if (d < 1.5d) {
            return RecommenderConstants.DRAWABLE_MDPI;
        }
        if (d < 2.0d) {
            return RecommenderConstants.DRAWABLE_HDPI;
        }
        if (d < 3.0d) {
            return RecommenderConstants.DRAWABLE_XHDPI;
        }
        if (d < 4.0d) {
            return RecommenderConstants.DRAWABLE_XXHDPI;
        }
        return d >= 4.0d ? RecommenderConstants.DRAWABLE_XXXHDPI : RecommenderConstants.DRAWABLE_HDPI;
    }

    private final void notifyFailure(final RecommenderVirtualQueueDashboardListener callback) {
        HandlerThread handlerThread = new HandlerThread(GET_RECOMMENDER_VQ_DASHBOARD_DATA_THREAD);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.handler = handler;
        handler.post(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.l
            @Override // java.lang.Runnable
            public final void run() {
                RecommenderVirtualQueueDashboardProviderImpl.notifyFailure$lambda$0(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyFailure$lambda$0(RecommenderVirtualQueueDashboardListener recommenderVirtualQueueDashboardListener) {
        t<RecommenderVirtualQueueDashboardDataRefreshResult> tVar = new t<RecommenderVirtualQueueDashboardDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl$notifyFailure$1$response$1
        };
        tVar.setResult(MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE);
        recommenderVirtualQueueDashboardListener.onChange(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void provideDashboardInfo(final RecommenderVirtualQueueDashboardListener callback) throws NoWhenBranchMatchedException {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (!this.recommenderThemer.refreshDocuments()) {
            notifyFailure(callback);
            return;
        }
        String string = this.recommenderThemer.getString(MerlinStringType.DashboardMinAppVersion);
        boolean zB = MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE;
        if (string != null && !StringsKt.isBlank(string)) {
            zB = this.appVersionUtils.b(string, MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE);
        }
        if (!zB) {
            notifyFailure(callback);
            return;
        }
        if (!get_useMockData()) {
            HandlerThread handlerThread = new HandlerThread(GET_RECOMMENDER_VQ_DASHBOARD_DATA_THREAD);
            handlerThread.start();
            Handler handler2 = new Handler(handlerThread.getLooper());
            this.handler = handler2;
            handler2.post(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.i
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    RecommenderVirtualQueueDashboardProviderImpl.provideDashboardInfo$lambda$1(this.a, callback);
                }
            });
            return;
        }
        provideMockResponse(this.mockDataId, callback);
        this.mockDataId = (this.mockDataId + 1) % 9;
        if (get_useMockTimer()) {
            HandlerThread handlerThread2 = new HandlerThread(GET_DATA_DASHBOARD_DATA_THREAD);
            handlerThread2.start();
            Handler handler3 = new Handler(handlerThread2.getLooper());
            this.handler = handler3;
            handler3.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.h
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    this.a.provideDashboardInfo(callback);
                }
            }, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x0093  */
    public static final void provideDashboardInfo$lambda$1(final RecommenderVirtualQueueDashboardProviderImpl recommenderVirtualQueueDashboardProviderImpl, final RecommenderVirtualQueueDashboardListener recommenderVirtualQueueDashboardListener) throws NoWhenBranchMatchedException {
        String string;
        Object objC;
        Queue queue;
        String nextScheduledOpenTime;
        Queue queue2;
        final String externalDefinitionId;
        int i;
        Handler handler;
        String expiresAt;
        String string2;
        String drawableFolder = recommenderVirtualQueueDashboardProviderImpl.getDrawableFolder(recommenderVirtualQueueDashboardProviderImpl.context.getResources().getDisplayMetrics().density);
        t<RecommenderVirtualQueueDashboardDataRefreshResult> tVar = new t<RecommenderVirtualQueueDashboardDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl$provideDashboardInfo$2$response$1
        };
        DashboardTypeData dashboardType = recommenderVirtualQueueDashboardProviderImpl.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_PRE_ARRIVAL);
        if (!recommenderVirtualQueueDashboardProviderImpl.authenticationManager.isUserAuthenticated()) {
            tVar.setResult(new RecommenderVirtualQueueDashboardDataRefreshResult(true, new RecommenderVirtualQueueDashboardDataModelImpl(null, dashboardType, drawableFolder, null, null, recommenderVirtualQueueDashboardProviderImpl.time)));
            tVar.setResult(true);
            recommenderVirtualQueueDashboardListener.onChange(tVar);
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(recommenderVirtualQueueDashboardProviderImpl.authenticationManager.getUserSwid(), recommenderVirtualQueueDashboardProviderImpl.sharedPreferences.getString(RecommenderConstants.LAST_USER_ID, ""));
        boolean z = MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE;
        if (!zAreEqual || (string2 = recommenderVirtualQueueDashboardProviderImpl.sharedPreferences.getString(RecommenderConstants.REC_ONBOARDING_DATE, null)) == null) {
            string = null;
        } else {
            Calendar calendarI = recommenderVirtualQueueDashboardProviderImpl.time.i();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            simpleDateFormat.setTimeZone(recommenderVirtualQueueDashboardProviderImpl.time.F());
            if (Intrinsics.areEqual(simpleDateFormat.format(calendarI.getTime()), string2)) {
                string = recommenderVirtualQueueDashboardProviderImpl.sharedPreferences.getString(RecommenderConstants.REC_ONBOARDING_PARK, null);
                z = true;
            } else {
                string = null;
            }
        }
        if (z) {
            dashboardType = recommenderVirtualQueueDashboardProviderImpl.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_POST_ONBOARDING);
        }
        try {
            objC = recommenderVirtualQueueDashboardProviderImpl.recommenderServiceApi.getHomeTile(string, (List) kotlinx.coroutines.i.f((CoroutineContext) null, new RecommenderVirtualQueueDashboardProviderImpl$provideDashboardInfo$2$regionsIds$1(recommenderVirtualQueueDashboardProviderImpl, null), 1, (Object) null)).c();
            try {
                recommenderVirtualQueueDashboardProviderImpl.transformData((GetHomeTileResponse) objC, z, recommenderVirtualQueueDashboardListener);
            } catch (Exception e) {
                e = e;
                e.getMessage();
            }
        } catch (Exception e2) {
            e = e2;
            objC = null;
        }
        if (objC == null) {
            tVar.setResult(new RecommenderVirtualQueueDashboardDataRefreshResult(true, new RecommenderVirtualQueueDashboardDataModelImpl(null, dashboardType, drawableFolder, null, null, recommenderVirtualQueueDashboardProviderImpl.time)));
            recommenderVirtualQueueDashboardListener.onChange(tVar);
            return;
        }
        GetHomeTileResponse getHomeTileResponse = (GetHomeTileResponse) objC;
        QueuePosition position = getHomeTileResponse.getPosition();
        String expiresAt2 = position != null ? position.getExpiresAt() : null;
        if (expiresAt2 == null || StringsKt.isBlank(expiresAt2)) {
            Queue queue3 = getHomeTileResponse.getQueue();
            String nextScheduledOpenTime2 = queue3 != null ? queue3.getNextScheduledOpenTime() : null;
            if (nextScheduledOpenTime2 != null && !StringsKt.isBlank(nextScheduledOpenTime2) && (queue = getHomeTileResponse.getQueue()) != null && (nextScheduledOpenTime = queue.getNextScheduledOpenTime()) != null) {
                recommenderVirtualQueueDashboardProviderImpl.setUpTimedUpdate(nextScheduledOpenTime, recommenderVirtualQueueDashboardListener);
            }
        } else {
            QueuePosition position2 = getHomeTileResponse.getPosition();
            if (position2 != null && (expiresAt = position2.getExpiresAt()) != null) {
                recommenderVirtualQueueDashboardProviderImpl.setUpTimedUpdate(expiresAt, recommenderVirtualQueueDashboardListener);
            }
        }
        if (getHomeTileResponse.getPosition() == null) {
            Queue queue4 = getHomeTileResponse.getQueue();
            String externalDefinitionId2 = queue4 != null ? queue4.getExternalDefinitionId() : null;
            if (externalDefinitionId2 == null || StringsKt.isBlank(externalDefinitionId2) || (queue2 = getHomeTileResponse.getQueue()) == null || (externalDefinitionId = queue2.getExternalDefinitionId()) == null || !recommenderVirtualQueueDashboardProviderImpl.recommenderThemer.getBoolean(MerlinBooleanType.DashboardAllowStatusUpdates) || (i = recommenderVirtualQueueDashboardProviderImpl.recommenderThemer.getInt(MerlinIntType.DashboardStatusUpdateMinutes) * RecommenderConstants.MILLISECONDS_PER_MINUTE) <= 0 || (handler = recommenderVirtualQueueDashboardProviderImpl.handler) == null) {
                return;
            }
            handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.g
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    this.a.checkFacilityStatus(externalDefinitionId, recommenderVirtualQueueDashboardListener);
                }
            }, i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final void provideMockResponse(int mockDataId, RecommenderVirtualQueueDashboardListener callback) throws NoWhenBranchMatchedException {
        QueuePosition queuePosition;
        Queue queue;
        Boolean bool;
        Boolean bool2;
        String str;
        Integer numValueOf = Integer.valueOf(MOCK_QUEUE_BOARDING_GROUP_42);
        Integer numValueOf2 = Integer.valueOf(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_END_15);
        Integer numValueOf3 = Integer.valueOf(MOCK_QUEUE_CURRENT_ARRIVING_GROUP_START_12);
        boolean z = MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE;
        switch (mockDataId) {
            case 1:
                z = true;
                queuePosition = null;
                queue = null;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 2:
                Queue queue2 = new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, numValueOf3, numValueOf2, (Boolean) null, MOCK_QUEUE_EXTERNAL_DEFINITION_ID, (String) null, MOCK_QUEUE_CONTENT_ID, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null);
                queuePosition = new QueuePosition(MOCK_QUEUE_ID, Integer.valueOf(MOCK_QUEUE_PROGRESS_55), numValueOf, (Boolean) null, (String) null, QueueBoardingGroupType.PRIMARY, 60, (Boolean) null, (String) null, 384, (DefaultConstructorMarker) null);
                queue = queue2;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 3:
                Queue queue3 = new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, 40, 45, (Boolean) null, MOCK_QUEUE_EXTERNAL_DEFINITION_ID, (String) null, MOCK_QUEUE_CONTENT_ID, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null);
                queuePosition = new QueuePosition(MOCK_QUEUE_ID, 100, numValueOf, Boolean.TRUE, MOCK_QUEUE_EXPIRES_AT, QueueBoardingGroupType.PRIMARY, (Integer) null, (Boolean) null, (String) null, 384, (DefaultConstructorMarker) null);
                queue = queue3;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 4:
                queue = new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, 40, 45, (Boolean) null, MOCK_QUEUE_EXTERNAL_DEFINITION_ID, (String) null, MOCK_QUEUE_CONTENT_ID, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null);
                queuePosition = new QueuePosition(MOCK_QUEUE_ID, 0, Integer.valueOf(MOCK_QUEUE_BOARDING_GROUP_125), (Boolean) null, (String) null, QueueBoardingGroupType.BACKUP, (Integer) null, (Boolean) null, (String) null, 384, (DefaultConstructorMarker) null);
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 5:
                queue = new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, numValueOf3, numValueOf2, Boolean.TRUE, MOCK_QUEUE_EXTERNAL_DEFINITION_ID, (String) null, MOCK_QUEUE_CONTENT_ID, 60, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null);
                queuePosition = null;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 6:
                bool = Boolean.TRUE;
                queuePosition = null;
                queue = null;
                bool2 = null;
                str = bool2;
                break;
            case 7:
                queue = new Queue(MOCK_QUEUE_ID, MOCK_QUEUE_NAME, numValueOf3, numValueOf2, Boolean.FALSE, MOCK_QUEUE_EXTERNAL_DEFINITION_ID, MOCK_QUEUE_EXPIRES_AT, MOCK_QUEUE_CONTENT_ID, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 130560, (DefaultConstructorMarker) null);
                queuePosition = null;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
            case 8:
                bool2 = Boolean.TRUE;
                str = MOCK_MULTIPLES_QUEUES_OPENING_TIME;
                queuePosition = null;
                queue = null;
                bool = null;
                break;
            default:
                queuePosition = null;
                queue = null;
                bool = null;
                bool2 = bool;
                str = bool2;
                break;
        }
        transformData(new GetHomeTileResponse(queuePosition, queue, bool, bool2, str), z, callback);
    }

    private final void setUpTimedUpdate(String callbackTime, final RecommenderVirtualQueueDashboardListener callback) {
        Handler handler;
        if (this.recommenderThemer.getBoolean(MerlinBooleanType.DashboardAllowTimedUpdates)) {
            try {
                Date time = this.time.i().getTime();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", this.time.r());
                simpleDateFormat.setTimeZone(this.time.F());
                long time2 = (simpleDateFormat.parse(callbackTime).getTime() - simpleDateFormat.parse(simpleDateFormat.format(time)).getTime()) + ((long) (this.recommenderThemer.getInt(MerlinIntType.DashboardTimeDriftMinutes) * RecommenderConstants.MILLISECONDS_PER_MINUTE));
                if (time2 <= 0 || (handler = this.handler) == null) {
                    return;
                }
                handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.e
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // java.lang.Runnable
                    public final void run() throws NoWhenBranchMatchedException {
                        this.a.provideDashboardInfo(callback);
                    }
                }, time2);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void transformData(GetHomeTileResponse getHomeTileResponse, boolean hasOnboarded, RecommenderVirtualQueueDashboardListener callback) throws NoWhenBranchMatchedException {
        DashboardTypeData dashboardTypeData;
        String str;
        String str2;
        DashboardTypeData dashboardType;
        String string;
        String string2;
        String string3;
        DashboardTypeData dashboardType2 = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_PRE_ARRIVAL);
        String drawableFolder = getDrawableFolder(this.context.getResources().getDisplayMetrics().density);
        String string4 = null;
        if (getHomeTileResponse != null) {
            QueuePosition position = getHomeTileResponse.getPosition();
            Queue queue = getHomeTileResponse.getQueue();
            if (position != null) {
                if (Intrinsics.areEqual(position.isSummoned(), Boolean.TRUE)) {
                    dashboardType = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_SUMMONED);
                    string4 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress5Url);
                    string3 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress5Accessibility);
                } else {
                    if (position.getBoardingGroupType() == QueueBoardingGroupType.BACKUP) {
                        dashboardType = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_BACKUP);
                        string4 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress0Url);
                        string3 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress0Accessibility);
                    } else {
                        dashboardType = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_STATUS_UPDATE);
                        Integer progress = position.getProgress();
                        if (progress != null) {
                            int iIntValue = progress.intValue();
                            if (iIntValue < 25) {
                                string2 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress1Url);
                                string = this.recommenderThemer.getString(MerlinStringType.DashboardProgress1Accessibility);
                            } else if (iIntValue < 50) {
                                string2 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress2Url);
                                string = this.recommenderThemer.getString(MerlinStringType.DashboardProgress2Accessibility);
                            } else if (iIntValue < 75) {
                                string2 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress3Url);
                                string = this.recommenderThemer.getString(MerlinStringType.DashboardProgress3Accessibility);
                            } else {
                                string2 = this.recommenderThemer.getString(MerlinStringType.DashboardProgress4Url);
                                string = this.recommenderThemer.getString(MerlinStringType.DashboardProgress4Accessibility);
                            }
                            string4 = string2;
                        }
                    }
                    dashboardType2 = dashboardType;
                    dashboardTypeData = dashboardType2;
                    str2 = string;
                    str = string4;
                }
                string = string3;
                dashboardType2 = dashboardType;
                dashboardTypeData = dashboardType2;
                str2 = string;
                str = string4;
            } else {
                if (queue != null) {
                    dashboardType = Intrinsics.areEqual(queue.isAcceptingJoins(), Boolean.TRUE) ? this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_OPEN) : this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_UPCOMING);
                } else {
                    Boolean multipleQueuesOpen = getHomeTileResponse.getMultipleQueuesOpen();
                    boolean zBooleanValue = MOCK_QUEUE_IS_ACCEPTING_JOINS_FALSE;
                    if (multipleQueuesOpen != null ? multipleQueuesOpen.booleanValue() : false) {
                        dashboardType2 = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_MULTIPLE_OPEN);
                    } else {
                        Boolean multipleQueuesUpcoming = getHomeTileResponse.getMultipleQueuesUpcoming();
                        if (multipleQueuesUpcoming != null) {
                            zBooleanValue = multipleQueuesUpcoming.booleanValue();
                        }
                        if (zBooleanValue) {
                            dashboardType2 = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_VQ_MULTIPLE_UPCOMING);
                        } else if (hasOnboarded) {
                            dashboardType2 = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_POST_ONBOARDING);
                        }
                    }
                }
                string = null;
                dashboardTypeData = dashboardType2;
                str2 = string;
                str = string4;
            }
            dashboardType2 = dashboardType;
            string = null;
            dashboardTypeData = dashboardType2;
            str2 = string;
            str = string4;
        } else {
            if (hasOnboarded) {
                dashboardType2 = this.recommenderThemer.getDashboardType(RecommenderConstants.DASHBOARD_POST_ONBOARDING);
            }
            dashboardTypeData = dashboardType2;
            str = null;
            str2 = null;
        }
        t<RecommenderVirtualQueueDashboardDataRefreshResult> tVar = new t<RecommenderVirtualQueueDashboardDataRefreshResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl$transformData$response$1
        };
        tVar.setResult(new RecommenderVirtualQueueDashboardDataRefreshResult(true, new RecommenderVirtualQueueDashboardDataModelImpl(getHomeTileResponse, dashboardTypeData, drawableFolder, str, str2, this.time)));
        tVar.setResult(true);
        callback.onChange(tVar);
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider
    public void getRecommenderVirtualQueueDashboardDataModel(@NotNull final RecommenderVirtualQueueDashboardListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.disney.wdpro.dash.g<DashboardData> gVar = this.dashboardDataResult;
        if (gVar != null) {
            gVar.H1();
        }
        com.disney.wdpro.dash.g<DashboardData> dashboardDocumentResult = this.recommenderThemer.getDashboardDocumentResult();
        dashboardDocumentResult.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.j
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(Object obj) throws NoWhenBranchMatchedException {
                this.a.provideDashboardInfo(callback);
            }
        });
        this.dashboardDataResult = dashboardDocumentResult;
        com.disney.wdpro.dash.g<ItineraryData> gVar2 = this.itineraryDataResult;
        if (gVar2 != null) {
            gVar2.H1();
        }
        com.disney.wdpro.dash.g<ItineraryData> itineraryDocumentResult = this.recommenderThemer.getItineraryDocumentResult();
        itineraryDocumentResult.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(Object obj) throws NoWhenBranchMatchedException {
                this.a.provideDashboardInfo(callback);
            }
        });
        this.itineraryDataResult = itineraryDocumentResult;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider
    /* JADX INFO: renamed from: getUseMockData, reason: from getter */
    public boolean get_useMockData() {
        return this._useMockData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider
    /* JADX INFO: renamed from: getUseMockTimer, reason: from getter */
    public boolean get_useMockTimer() {
        return this._useMockTimer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider
    public void setUseMockData(boolean z) {
        this._useMockData = z;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider
    public void setUseMockTimer(boolean z) {
        this._useMockTimer = z;
    }
}
