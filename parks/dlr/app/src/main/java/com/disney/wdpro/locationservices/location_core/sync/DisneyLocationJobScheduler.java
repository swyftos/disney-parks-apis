package com.disney.wdpro.locationservices.location_core.sync;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import android.os.PersistableBundle;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.AppScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationJobScheduler;", "Landroid/app/job/JobService;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "Landroid/app/job/JobParameters;", "params", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onStartJob", "(Landroid/app/job/JobParameters;)Z", "onStopJob", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationJobScheduler extends JobService implements p0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_ACCURACY = "accuracy";

    @NotNull
    private static final String EXTRA_LATITUDE = "latitude";

    @NotNull
    private static final String EXTRA_LONGITUDE = "longitude";

    @NotNull
    private static final String EXTRA_PROVIDER = "provider";

    @NotNull
    private static final String EXTRA_SOURCE = "source";

    @NotNull
    private static final String EXTRA_TIME = "time";

    @NotNull
    private static final String EXTRA_VERTICAL_ACCURACY = "vertical_accuracy";
    private static final int JOB_ID = 2035678;
    private final /* synthetic */ AppScope $$delegate_0 = AppScope.INSTANCE;

    @Nullable
    private f2 job;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationJobScheduler$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "EXTRA_LATITUDE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "EXTRA_LONGITUDE", "EXTRA_ACCURACY", "EXTRA_VERTICAL_ACCURACY", "EXTRA_PROVIDER", "EXTRA_TIME", "EXTRA_SOURCE", "JOB_ID", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "scheduleJob", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "location", "Landroid/location/Location;", DisneyLocationJobScheduler.EXTRA_SOURCE, "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "scheduleJob$location_core_release", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void scheduleJob$location_core_release(@NotNull Context context, @NotNull Location location, @NotNull DisneyLocationSource source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(source, DisneyLocationJobScheduler.EXTRA_SOURCE);
            ComponentName componentName = new ComponentName(context, (Class<?>) DisneyLocationJobScheduler.class);
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putDouble(DisneyLocationJobScheduler.EXTRA_LATITUDE, location.getLatitude());
            persistableBundle.putDouble(DisneyLocationJobScheduler.EXTRA_LONGITUDE, location.getLongitude());
            persistableBundle.putDouble(DisneyLocationJobScheduler.EXTRA_ACCURACY, location.getAccuracy());
            persistableBundle.putDouble(DisneyLocationJobScheduler.EXTRA_VERTICAL_ACCURACY, location.getVerticalAccuracyMeters());
            persistableBundle.putString(DisneyLocationJobScheduler.EXTRA_PROVIDER, location.getProvider());
            persistableBundle.putLong(DisneyLocationJobScheduler.EXTRA_TIME, location.getTime());
            persistableBundle.putString(DisneyLocationJobScheduler.EXTRA_SOURCE, source.name());
            JobInfo jobInfoBuild = new JobInfo.Builder(DisneyLocationJobScheduler.JOB_ID, componentName).setExtras(persistableBundle).setMinimumLatency(0L).setOverrideDeadline(0L).build();
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).schedule(jobInfoBuild);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.sync.DisneyLocationJobScheduler$onStartJob$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.sync.DisneyLocationJobScheduler$onStartJob$1", f = "DisneyLocationJobScheduler.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Location $location;
        final /* synthetic */ JobParameters $params;
        final /* synthetic */ DisneyLocationSource $source;
        int label;
        final /* synthetic */ DisneyLocationJobScheduler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Location location, DisneyLocationSource disneyLocationSource, DisneyLocationJobScheduler disneyLocationJobScheduler, JobParameters jobParameters, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$location = location;
            this.$source = disneyLocationSource;
            this.this$0 = disneyLocationJobScheduler;
            this.$params = jobParameters;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$location, this.$source, this.this$0, this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisneyLocationUpdateDelegate disneyLocationUpdateDelegate = DisneyLocationUpdateDelegate.INSTANCE;
                Location location = this.$location;
                DisneyLocationSource disneyLocationSource = this.$source;
                this.label = 1;
                if (disneyLocationUpdateDelegate.handleLocation(location, disneyLocationSource, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.jobFinished(this.$params, false);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PersistableBundle extras = params.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        double d = extras.getDouble(EXTRA_LATITUDE);
        double d2 = extras.getDouble(EXTRA_LONGITUDE);
        float f = (float) extras.getDouble(EXTRA_ACCURACY);
        String string = extras.getString(EXTRA_PROVIDER);
        long j = extras.getLong(EXTRA_TIME);
        Location location = new Location(string);
        location.setLatitude(d);
        location.setLongitude(d2);
        location.setAccuracy(f);
        location.setTime(j);
        String string2 = extras.getString(EXTRA_SOURCE);
        if (string2 == null) {
            return false;
        }
        this.job = i.d(this, (CoroutineContext) null, (r0) null, new AnonymousClass1(location, DisneyLocationSource.valueOf(string2), this, params, null), 3, (Object) null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        f2 f2Var = this.job;
        if (f2Var == null) {
            return false;
        }
        f2Var.cancel(new CancellationException("DisneyLocationJobScheduler job canceled. This may be due to an influx of locations."));
        return false;
    }
}
