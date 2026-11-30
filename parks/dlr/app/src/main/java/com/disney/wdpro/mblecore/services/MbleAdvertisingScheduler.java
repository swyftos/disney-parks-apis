package com.disney.wdpro.mblecore.services;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import java.util.Date;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler;", "Landroid/app/job/JobService;", "<init>", "()V", "", "message", "", "log", "(Ljava/lang/String;)V", "onCreate", "Landroid/app/job/JobParameters;", "params", "", "onStartJob", "(Landroid/app/job/JobParameters;)Z", "onStopJob", "onDestroy", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "mbleAdvertisingManager", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "getMbleAdvertisingManager", "()Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "setMbleAdvertisingManager", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "Lkotlinx/coroutines/p0;", "jobScope", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "updateJob", "Lkotlinx/coroutines/f2;", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleAdvertisingScheduler extends JobService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long DEFAULT_INTERVAL = x.N(15);
    private static final long EXPIRATION_TIME = x.I(24);
    private static final int JOB_ID = 1001;

    @NotNull
    private static final String STARTED_AT = "STARTED_AT";
    private static boolean isScheduled;

    @NotNull
    private final p0 jobScope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.b()));

    @Inject
    public MbleAdvertisingManager mbleAdvertisingManager;

    @Inject
    public MbleCoreLogger mbleCoreLogger;

    @Nullable
    private f2 updateJob;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler$Companion;", "", "<init>", "()V", "JOB_ID", "", MbleAdvertisingScheduler.STARTED_AT, "", "DEFAULT_INTERVAL", "", "EXPIRATION_TIME", "isScheduled", "", "jobService", "Landroid/app/job/JobScheduler;", "Landroid/content/Context;", "schedule", "", "context", "intervalMillis", "cancel", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMbleAdvertisingScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertisingScheduler.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final JobScheduler jobService(Context context) {
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            return (JobScheduler) systemService;
        }

        public static /* synthetic */ void schedule$default(Companion companion, Context context, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = MbleAdvertisingScheduler.DEFAULT_INTERVAL;
            }
            companion.schedule(context, j);
        }

        public final void cancel(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            jobService(context).cancel(MbleAdvertisingScheduler.JOB_ID);
            AdvertisementUtils.INSTANCE.showLog("Canceled advertising periodic update.");
            MbleAdvertisingScheduler.isScheduled = false;
        }

        public final boolean isScheduled() {
            return MbleAdvertisingScheduler.isScheduled;
        }

        public final void schedule(@NotNull Context context, long intervalMillis) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (MbleAdvertisingScheduler.isScheduled) {
                AdvertisementUtils.INSTANCE.showLog("Advertising periodic update already scheduled. Ignoring.");
                return;
            }
            JobScheduler jobSchedulerJobService = jobService(context);
            JobInfo.Builder periodic = new JobInfo.Builder(MbleAdvertisingScheduler.JOB_ID, new ComponentName(context.getPackageName(), MbleAdvertisingScheduler.class.getName())).setPeriodic(intervalMillis);
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putLong(MbleAdvertisingScheduler.STARTED_AT, new Date().getTime());
            Unit unit = Unit.INSTANCE;
            if (jobSchedulerJobService.schedule(periodic.setExtras(persistableBundle).build()) != 1) {
                AdvertisementUtils.INSTANCE.showLog("Could not start advertising periodic update job.");
            } else {
                AdvertisementUtils.INSTANCE.showLog("Scheduled advertising periodic update service.");
                MbleAdvertisingScheduler.isScheduled = true;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler$onStartJob$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler$onStartJob$1", f = "MbleAdvertisingScheduler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ JobParameters $params;
        final /* synthetic */ long $totalElapsed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, JobParameters jobParameters, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$totalElapsed = j;
            this.$params = jobParameters;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleAdvertisingScheduler.this.new AnonymousClass1(this.$totalElapsed, this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleAdvertisingScheduler.this.log("Mble Advertising Scheduler updating advertising.");
            t tVarUpdateAdvertising = MbleAdvertisingScheduler.this.getMbleAdvertisingManager().updateAdvertising();
            if (tVarUpdateAdvertising.isSuccess()) {
                MbleAdvertisingScheduler.this.log("Mble Advertising Scheduler updated advertising successfully.");
            } else {
                MbleAdvertisingScheduler.this.log("Mble Advertising Scheduler failed to update advertising: " + tVarUpdateAdvertising.getThrowable());
            }
            if (this.$totalElapsed >= MbleAdvertisingScheduler.EXPIRATION_TIME) {
                MbleAdvertisingScheduler.this.log("Mble Advertising Scheduler expired, cancelling.");
                Companion companion = MbleAdvertisingScheduler.INSTANCE;
                Context applicationContext = MbleAdvertisingScheduler.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                companion.cancel(applicationContext);
            }
            MbleAdvertisingScheduler.this.jobFinished(this.$params, false);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String message) {
        AdvertisementUtils.INSTANCE.showLog(message, getMbleCoreLogger());
    }

    @NotNull
    public final MbleAdvertisingManager getMbleAdvertisingManager() {
        MbleAdvertisingManager mbleAdvertisingManager = this.mbleAdvertisingManager;
        if (mbleAdvertisingManager != null) {
            return mbleAdvertisingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleAdvertisingManager");
        return null;
    }

    @NotNull
    public final MbleCoreLogger getMbleCoreLogger() {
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

    @Override // android.app.Service
    public void onDestroy() {
        q0.f(this.jobScope, (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        log("Mble Advertising Scheduler job started.");
        long time = new Date().getTime() - params.getExtras().getLong(STARTED_AT);
        if (time < DEFAULT_INTERVAL) {
            log("Mble Advertising Scheduler not enough time elapsed, waiting for next interval.");
            return false;
        }
        this.updateJob = i.d(this.jobScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(time, params, null), 3, (Object) null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        f2 f2Var = this.updateJob;
        if (f2Var == null) {
            return false;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        return false;
    }

    public final void setMbleAdvertisingManager(@NotNull MbleAdvertisingManager mbleAdvertisingManager) {
        Intrinsics.checkNotNullParameter(mbleAdvertisingManager, "<set-?>");
        this.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public final void setMbleCoreLogger(@NotNull MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "<set-?>");
        this.mbleCoreLogger = mbleCoreLogger;
    }
}
