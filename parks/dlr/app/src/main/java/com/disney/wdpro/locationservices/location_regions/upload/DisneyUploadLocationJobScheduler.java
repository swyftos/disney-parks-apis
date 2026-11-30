package com.disney.wdpro.locationservices.location_regions.upload;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.locationservices.location_core.AppScope;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model.UploadSingleGuestGPSLocationsRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.AnonymousConfigurationSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseServiceResponse;
import com.disney.wdpro.locationservices.location_regions.domain.common.NetworkStatusException;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadSingleGuestGPSLocationsUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001YB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fR\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationJobScheduler;", "Landroid/app/job/JobService;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result$Error;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isServiceAuthError", "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result$Error;)Z", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "activeConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "pruneAndGetGuestLocation", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pruneOldItems", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;)V", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;", "requestParams", "guestLocation", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", "uploadToServer", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCreate", "Landroid/app/job/JobParameters;", "params", "onStopJob", "(Landroid/app/job/JobParameters;)Z", "onStartJob", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "remoteConfigManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "getRemoteConfigManager", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "setRemoteConfigManager", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;)V", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "gpsPointsCacheManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "getGpsPointsCacheManager", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "setGpsPointsCacheManager", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;)V", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadSingleGuestGPSLocationsUseCase;", "uploadGPSUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadSingleGuestGPSLocationsUseCase;", "getUploadGPSUseCase$location_regions_release", "()Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadSingleGuestGPSLocationsUseCase;", "setUploadGPSUseCase$location_regions_release", "(Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadSingleGuestGPSLocationsUseCase;)V", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "getDisneyLocationEventLogger", "()Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "setDisneyLocationEventLogger", "(Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;)V", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "disneyLocationRegionFeatureFlags", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "getDisneyLocationRegionFeatureFlags", "()Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "setDisneyLocationRegionFeatureFlags", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;)V", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "disneyMagicAccessAuth", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "getDisneyMagicAccessAuth", "()Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "setDisneyMagicAccessAuth", "(Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;)V", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "anonymousConfigurationSavedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "getAnonymousConfigurationSavedPrefs$location_regions_release", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "setAnonymousConfigurationSavedPrefs$location_regions_release", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;)V", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyUploadLocationJobScheduler extends JobService implements p0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int JOB_ID = 2035679;
    private final /* synthetic */ AppScope $$delegate_0 = AppScope.INSTANCE;

    @Inject
    public AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs;

    @Inject
    public DisneyLocationEventLogger disneyLocationEventLogger;

    @Inject
    public DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags;

    @Inject
    public DisneyMagicAccessAuth disneyMagicAccessAuth;

    @Inject
    public GPSPointsCacheManager gpsPointsCacheManager;

    @Nullable
    private f2 job;

    @Inject
    public RemoteConfigManager remoteConfigManager;

    @Inject
    public UploadSingleGuestGPSLocationsUseCase uploadGPSUseCase;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationJobScheduler$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "JOB_ID", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "enqueueWork", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "minimumLatency", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "enqueueWork$location_regions_release", "cancel", "cancel$location_regions_release", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void enqueueWork$location_regions_release$default(Companion companion, Context context, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = 0;
            }
            companion.enqueueWork$location_regions_release(context, j);
        }

        public final void cancel$location_regions_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(DisneyUploadLocationJobScheduler.JOB_ID);
        }

        public final void enqueueWork$location_regions_release(@NotNull Context context, long minimumLatency) {
            Intrinsics.checkNotNullParameter(context, "context");
            JobInfo jobInfoBuild = new JobInfo.Builder(DisneyUploadLocationJobScheduler.JOB_ID, new ComponentName(context, (Class<?>) DisneyUploadLocationJobScheduler.class)).setMinimumLatency(minimumLatency).setRequiredNetworkType(1).build();
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).schedule(jobInfoBuild);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$onStartJob$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$onStartJob$1", f = "DisneyUploadLocationJobScheduler.kt", i = {1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {89, 91, 120, 126}, m = "invokeSuspend", n = {"isServiceAuthError", "guestLocation", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "guestIdentifier", "requestParams", "isServiceAuthError", "guestLocation", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "guestIdentifier", "requestParams", "result", "isServiceAuthError"}, s = {"I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ClientConfigDTO $activeRemoteConfig;
        final /* synthetic */ LocationRegionsAnonymousConfiguration $configuration;
        final /* synthetic */ JobParameters $params;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ClientConfigDTO clientConfigDTO, LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration, JobParameters jobParameters, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activeRemoteConfig = clientConfigDTO;
            this.$configuration = locationRegionsAnonymousConfiguration;
            this.$params = jobParameters;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyUploadLocationJobScheduler.this.new AnonymousClass1(this.$activeRemoteConfig, this.$configuration, this.$params, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00ca A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:42:0x010a  */
        /* JADX WARN: Code duplicated, block: B:43:0x0113  */
        /* JADX WARN: Code duplicated, block: B:46:0x013c  */
        /* JADX WARN: Code duplicated, block: B:49:0x0144 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:50:0x0146  */
        /* JADX WARN: Code duplicated, block: B:51:0x0168  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v9, types: [boolean] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x013c -> B:47:0x013e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 381
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$pruneAndGetGuestLocation$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$pruneAndGetGuestLocation$2", f = "DisneyUploadLocationJobScheduler.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super GuestLocationsDTO>, Object> {
        final /* synthetic */ ClientConfigDTO $activeConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ClientConfigDTO clientConfigDTO, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$activeConfig = clientConfigDTO;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyUploadLocationJobScheduler.this.new AnonymousClass2(this.$activeConfig, continuation);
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
            DisneyUploadLocationJobScheduler.this.pruneOldItems(this.$activeConfig);
            GPSPointsCacheManager gpsPointsCacheManager = DisneyUploadLocationJobScheduler.this.getGpsPointsCacheManager();
            Integer numBoxInt = Boxing.boxInt(this.$activeConfig.getQueue().getFlushSize());
            this.label = 1;
            Object guestLocation = gpsPointsCacheManager.getGuestLocation(numBoxInt, this);
            return guestLocation == coroutine_suspended ? coroutine_suspended : guestLocation;
        }

        public final Object invoke(p0 p0Var, Continuation<? super GuestLocationsDTO> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$uploadToServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler", f = "DisneyUploadLocationJobScheduler.kt", i = {0, 0, 1, 1, 1}, l = {182, 186}, m = "uploadToServer", n = {"requestParams", "guestLocation", "requestParams", "guestLocation", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00511(Continuation<? super C00511> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyUploadLocationJobScheduler.this.uploadToServer(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$uploadToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler$uploadToServer$2", f = "DisneyUploadLocationJobScheduler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDisneyUploadLocationJobScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUploadLocationJobScheduler.kt\ncom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationJobScheduler$uploadToServer$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n1563#2:218\n1634#2,3:219\n*S KotlinDebug\n*F\n+ 1 DisneyUploadLocationJobScheduler.kt\ncom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationJobScheduler$uploadToServer$2\n*L\n187#1:218\n187#1:219,3\n*E\n"})
    static final class C00522 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ GuestLocationsDTO $guestLocation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00522(GuestLocationsDTO guestLocationsDTO, Continuation<? super C00522> continuation) {
            super(2, continuation);
            this.$guestLocation = guestLocationsDTO;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyUploadLocationJobScheduler.this.new C00522(this.$guestLocation, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GPSPointsCacheManager gpsPointsCacheManager = DisneyUploadLocationJobScheduler.this.getGpsPointsCacheManager();
            List<GPSPointDTO> gpsPoints = this.$guestLocation.getGpsPoints();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(gpsPoints, 10));
            Iterator<T> it = gpsPoints.iterator();
            while (it.hasNext()) {
                arrayList.add(((GPSPointDTO) it.next()).getUuid());
            }
            gpsPointsCacheManager.deleteLocationsByIds(CollectionsKt.toSet(arrayList));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isServiceAuthError(Result.Error<? extends Exception> result) {
        Exception error = result.getError();
        if (error instanceof NetworkStatusException) {
            return CollectionsKt.listOf(new Integer[]{401, 403}).contains(Integer.valueOf(((NetworkStatusException) error).getStatusCode()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object pruneAndGetGuestLocation(ClientConfigDTO clientConfigDTO, Continuation<? super GuestLocationsDTO> continuation) {
        return i.g(g1.b(), new AnonymousClass2(clientConfigDTO, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pruneOldItems(ClientConfigDTO activeConfig) {
        getGpsPointsCacheManager().deleteAllLocationsOlderThanDate(new Date(new Date().getTime() - TimeUnit.SECONDS.toMillis(activeConfig.getQueue().getMaxAgeInSeconds())));
        getGpsPointsCacheManager().deleteOldestItemsThatExceedRowLimit(activeConfig.getQueue().getMaxSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uploadToServer(UploadSingleGuestGPSLocationsRequestParams uploadSingleGuestGPSLocationsRequestParams, GuestLocationsDTO guestLocationsDTO, Continuation<? super Result<BaseServiceResponse, ? extends Exception>> continuation) throws NoWhenBranchMatchedException {
        C00511 c00511;
        Result result;
        if (continuation instanceof C00511) {
            c00511 = (C00511) continuation;
            int i = c00511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00511.label = i - Integer.MIN_VALUE;
            } else {
                c00511 = new C00511(continuation);
            }
        } else {
            c00511 = new C00511(continuation);
        }
        Object objInvoke = c00511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00511.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            UploadSingleGuestGPSLocationsUseCase uploadGPSUseCase$location_regions_release = getUploadGPSUseCase$location_regions_release();
            c00511.L$0 = SpillingKt.nullOutSpilledVariable(uploadSingleGuestGPSLocationsRequestParams);
            c00511.L$1 = guestLocationsDTO;
            c00511.label = 1;
            objInvoke = uploadGPSUseCase$location_regions_release.invoke(uploadSingleGuestGPSLocationsRequestParams, c00511);
            if (objInvoke != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            guestLocationsDTO = (GuestLocationsDTO) c00511.L$1;
            uploadSingleGuestGPSLocationsRequestParams = (UploadSingleGuestGPSLocationsRequestParams) c00511.L$0;
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            result = (Result) c00511.L$2;
            guestLocationsDTO = (GuestLocationsDTO) c00511.L$1;
            ResultKt.throwOnFailure(objInvoke);
        }
        getDisneyLocationEventLogger().logEvent(new DisneyLocationEvent.SuccessUploadGPS(guestLocationsDTO.getGpsPoints()));
        return result;
        Result result2 = (Result) objInvoke;
        if (!(result2 instanceof Result.Success)) {
            if (!(result2 instanceof Result.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            DisneyLocationEventLogger disneyLocationEventLogger = getDisneyLocationEventLogger();
            String message = ((Exception) ((Result.Error) result2).getError()).getMessage();
            if (message == null) {
                message = "General error without message";
            }
            disneyLocationEventLogger.logEvent(new DisneyLocationEvent.FailedToUploadGPSToService(message));
            return result2;
        }
        if (!((BaseServiceResponse) ((Result.Success) result2).getData()).isSuccess()) {
            return result2;
        }
        l0 l0VarB = g1.b();
        C00522 c00522 = new C00522(guestLocationsDTO, null);
        c00511.L$0 = SpillingKt.nullOutSpilledVariable(uploadSingleGuestGPSLocationsRequestParams);
        c00511.L$1 = guestLocationsDTO;
        c00511.L$2 = result2;
        c00511.label = 2;
        if (i.g(l0VarB, c00522, c00511) != coroutine_suspended) {
            result = result2;
            getDisneyLocationEventLogger().logEvent(new DisneyLocationEvent.SuccessUploadGPS(guestLocationsDTO.getGpsPoints()));
            return result;
        }
        return coroutine_suspended;
    }

    @NotNull
    public final AnonymousConfigurationSavedPrefs getAnonymousConfigurationSavedPrefs$location_regions_release() {
        AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs = this.anonymousConfigurationSavedPrefs;
        if (anonymousConfigurationSavedPrefs != null) {
            return anonymousConfigurationSavedPrefs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("anonymousConfigurationSavedPrefs");
        return null;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final DisneyLocationEventLogger getDisneyLocationEventLogger() {
        DisneyLocationEventLogger disneyLocationEventLogger = this.disneyLocationEventLogger;
        if (disneyLocationEventLogger != null) {
            return disneyLocationEventLogger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disneyLocationEventLogger");
        return null;
    }

    @NotNull
    public final DisneyLocationRegionFeatureFlags getDisneyLocationRegionFeatureFlags() {
        DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags = this.disneyLocationRegionFeatureFlags;
        if (disneyLocationRegionFeatureFlags != null) {
            return disneyLocationRegionFeatureFlags;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disneyLocationRegionFeatureFlags");
        return null;
    }

    @NotNull
    public final DisneyMagicAccessAuth getDisneyMagicAccessAuth() {
        DisneyMagicAccessAuth disneyMagicAccessAuth = this.disneyMagicAccessAuth;
        if (disneyMagicAccessAuth != null) {
            return disneyMagicAccessAuth;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disneyMagicAccessAuth");
        return null;
    }

    @NotNull
    public final GPSPointsCacheManager getGpsPointsCacheManager() {
        GPSPointsCacheManager gPSPointsCacheManager = this.gpsPointsCacheManager;
        if (gPSPointsCacheManager != null) {
            return gPSPointsCacheManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gpsPointsCacheManager");
        return null;
    }

    @NotNull
    public final RemoteConfigManager getRemoteConfigManager() {
        RemoteConfigManager remoteConfigManager = this.remoteConfigManager;
        if (remoteConfigManager != null) {
            return remoteConfigManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfigManager");
        return null;
    }

    @NotNull
    public final UploadSingleGuestGPSLocationsUseCase getUploadGPSUseCase$location_regions_release() {
        UploadSingleGuestGPSLocationsUseCase uploadSingleGuestGPSLocationsUseCase = this.uploadGPSUseCase;
        if (uploadSingleGuestGPSLocationsUseCase != null) {
            return uploadSingleGuestGPSLocationsUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uploadGPSUseCase");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider");
        ((DisneyLocationRegionsComponentProvider) application).getDisneyLocationRegionsComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@Nullable JobParameters params) {
        LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration = getAnonymousConfigurationSavedPrefs$location_regions_release().get();
        ClientConfigDTO activeRemoteConfig = getRemoteConfigManager().getActiveRemoteConfig();
        if (locationRegionsAnonymousConfiguration == null || activeRemoteConfig == null || !activeRemoteConfig.getEnabled() || !getDisneyLocationRegionFeatureFlags().isEnabled()) {
            return false;
        }
        this.job = i.d(this, (CoroutineContext) null, (r0) null, new AnonymousClass1(activeRemoteConfig, locationRegionsAnonymousConfiguration, params, null), 3, (Object) null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@Nullable JobParameters params) {
        f2 f2Var = this.job;
        if (f2Var == null) {
            return false;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        return false;
    }

    public final void setAnonymousConfigurationSavedPrefs$location_regions_release(@NotNull AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs) {
        Intrinsics.checkNotNullParameter(anonymousConfigurationSavedPrefs, "<set-?>");
        this.anonymousConfigurationSavedPrefs = anonymousConfigurationSavedPrefs;
    }

    public final void setDisneyLocationEventLogger(@NotNull DisneyLocationEventLogger disneyLocationEventLogger) {
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "<set-?>");
        this.disneyLocationEventLogger = disneyLocationEventLogger;
    }

    public final void setDisneyLocationRegionFeatureFlags(@NotNull DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionFeatureFlags, "<set-?>");
        this.disneyLocationRegionFeatureFlags = disneyLocationRegionFeatureFlags;
    }

    public final void setDisneyMagicAccessAuth(@NotNull DisneyMagicAccessAuth disneyMagicAccessAuth) {
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuth, "<set-?>");
        this.disneyMagicAccessAuth = disneyMagicAccessAuth;
    }

    public final void setGpsPointsCacheManager(@NotNull GPSPointsCacheManager gPSPointsCacheManager) {
        Intrinsics.checkNotNullParameter(gPSPointsCacheManager, "<set-?>");
        this.gpsPointsCacheManager = gPSPointsCacheManager;
    }

    public final void setRemoteConfigManager(@NotNull RemoteConfigManager remoteConfigManager) {
        Intrinsics.checkNotNullParameter(remoteConfigManager, "<set-?>");
        this.remoteConfigManager = remoteConfigManager;
    }

    public final void setUploadGPSUseCase$location_regions_release(@NotNull UploadSingleGuestGPSLocationsUseCase uploadSingleGuestGPSLocationsUseCase) {
        Intrinsics.checkNotNullParameter(uploadSingleGuestGPSLocationsUseCase, "<set-?>");
        this.uploadGPSUseCase = uploadSingleGuestGPSLocationsUseCase;
    }
}
