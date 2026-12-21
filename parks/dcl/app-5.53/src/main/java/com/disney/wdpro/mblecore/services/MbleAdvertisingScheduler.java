package com.disney.wdpro.mblecore.services;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MbleAdvertisingScheduler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler;", "Landroid/app/job/JobService;", "<init>", "()V", "", "message", "", "log", "(Ljava/lang/String;)V", "onCreate", "Landroid/app/job/JobParameters;", "params", "", "onStartJob", "(Landroid/app/job/JobParameters;)Z", "onStopJob", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "mbleAdvertisingManager", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "getMbleAdvertisingManager", "()Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "setMbleAdvertisingManager", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleAdvertisingScheduler extends JobService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long DEFAULT_INTERVAL = Time.minutes(15);
    private static final long EXPIRATION_TIME = Time.hours(24);
    private static boolean isScheduled;

    @Inject
    public MbleAdvertisingManager mbleAdvertisingManager;

    @Inject
    public MbleCoreLogger mbleCoreLogger;

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final MbleAdvertisingManager getMbleAdvertisingManager() throws UninitializedPropertyAccessException {
        MbleAdvertisingManager mbleAdvertisingManager = this.mbleAdvertisingManager;
        if (mbleAdvertisingManager != null) {
            return mbleAdvertisingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleAdvertisingManager");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final MbleCoreLogger getMbleCoreLogger() throws UninitializedPropertyAccessException {
        MbleCoreLogger mbleCoreLogger = this.mbleCoreLogger;
        if (mbleCoreLogger != null) {
            return mbleCoreLogger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleCoreLogger");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mblecore.di.MbleCoreComponentProvider");
        ((MbleCoreComponentProvider) application).getMbleCoreComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        log("Mble Advertising Scheduler job started.");
        long time = new Date().getTime() - params.getExtras().getLong("STARTED_AT");
        if (time < DEFAULT_INTERVAL) {
            log("Mble Advertising Scheduler not enough time elapsed, waiting for next interval.");
            return false;
        }
        log("Mble Advertising Scheduler updating advertising.");
        ResponseEvent responseEventUpdateAdvertising = getMbleAdvertisingManager().updateAdvertising();
        if (responseEventUpdateAdvertising.isSuccess()) {
            log("Mble Advertising Scheduler updated advertising successfully.");
        } else {
            log("Mble Advertising Scheduler failed to update advertising: " + responseEventUpdateAdvertising.getThrowable());
        }
        if (time >= EXPIRATION_TIME) {
            log("Mble Advertising Scheduler expired, cancelling.");
            Companion companion = INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.cancel(applicationContext);
        }
        return false;
    }

    private final void log(String message) {
        AdvertisementUtils.INSTANCE.showLog(message, getMbleCoreLogger());
    }

    /* JADX INFO: compiled from: MbleAdvertisingScheduler.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler$Companion;", "", "<init>", "()V", "JOB_ID", "", "STARTED_AT", "", "DEFAULT_INTERVAL", "", "EXPIRATION_TIME", "isScheduled", "", "jobService", "Landroid/app/job/JobScheduler;", "Landroid/content/Context;", "schedule", "", "context", "intervalMillis", "cancel", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMbleAdvertisingScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertisingScheduler.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final JobScheduler jobService(Context context) {
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            return (JobScheduler) systemService;
        }

        public final boolean isScheduled() {
            return MbleAdvertisingScheduler.isScheduled;
        }

        public static /* synthetic */ void schedule$default(Companion companion, Context context, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = MbleAdvertisingScheduler.DEFAULT_INTERVAL;
            }
            companion.schedule(context, j);
        }

        public final void schedule(Context context, long intervalMillis) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (MbleAdvertisingScheduler.isScheduled) {
                AdvertisementUtils.INSTANCE.showLog("Advertising periodic update already scheduled. Ignoring.");
                return;
            }
            JobScheduler jobSchedulerJobService = jobService(context);
            JobInfo.Builder periodic = new JobInfo.Builder(1001, new ComponentName(context.getPackageName(), MbleAdvertisingScheduler.class.getName())).setPeriodic(intervalMillis);
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putLong("STARTED_AT", new Date().getTime());
            Unit unit = Unit.INSTANCE;
            if (jobSchedulerJobService.schedule(periodic.setExtras(persistableBundle).build()) == 1) {
                AdvertisementUtils.INSTANCE.showLog("Scheduled advertising periodic update service.");
                MbleAdvertisingScheduler.isScheduled = true;
            } else {
                AdvertisementUtils.INSTANCE.showLog("Could not start advertising periodic update job.");
            }
        }

        public final void cancel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            jobService(context).cancel(1001);
            AdvertisementUtils.INSTANCE.showLog("Canceled advertising periodic update.");
            MbleAdvertisingScheduler.isScheduled = false;
        }
    }
}
