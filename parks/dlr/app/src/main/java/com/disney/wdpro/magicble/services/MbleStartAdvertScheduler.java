package com.disney.wdpro.magicble.services;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.di.MbleComponentProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.magicble.utils.MbleUtils;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/magicble/services/MbleStartAdvertScheduler;", "Landroid/app/job/JobService;", "<init>", "()V", "", "performAction", "onCreate", "Landroid/app/job/JobParameters;", "params", "", "onStartJob", "(Landroid/app/job/JobParameters;)Z", "onStopJob", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "mbleCoreManager", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "getMbleCoreManager$magic_ble_lib_release", "()Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "setMbleCoreManager$magic_ble_lib_release", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;)V", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "getConfigProvider$magic_ble_lib_release", "()Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "setConfigProvider$magic_ble_lib_release", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;)V", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleLocalStorageManager", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "getMbleLocalStorageManager$magic_ble_lib_release", "()Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "setMbleLocalStorageManager$magic_ble_lib_release", "(Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext$magic_ble_lib_release", "()Landroid/content/Context;", "setContext$magic_ble_lib_release", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime$magic_ble_lib_release", "()Lcom/disney/wdpro/commons/x;", "setTime$magic_ble_lib_release", "(Lcom/disney/wdpro/commons/x;)V", "Companion", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleStartAdvertScheduler extends JobService {

    @Inject
    public MbleConfigProvider configProvider;

    @Inject
    public Context context;

    @Inject
    public MbleCoreManager mbleCoreManager;

    @Inject
    public MbleLocalStorageManager mbleLocalStorageManager;

    @Inject
    public x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int JOB_ID = MbleStartAdvertScheduler.class.getSimpleName().hashCode();
    private static final long DEFAULT_INTERVAL = x.I(8);

    @NotNull
    private static final String CREATED_DATE_KEY = "CREATED_DATE";
    private static final long EXPIRATION_TIME = x.d(2);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0007J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/magicble/services/MbleStartAdvertScheduler$Companion;", "", "<init>", "()V", "JOB_ID", "", "DEFAULT_INTERVAL", "", "CREATED_DATE_KEY", "", "EXPIRATION_TIME", "schedule", "", "context", "Landroid/content/Context;", "intervalMillis", "cancel", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void schedule$default(Companion companion, Context context, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = MbleStartAdvertScheduler.DEFAULT_INTERVAL;
            }
            companion.schedule(context, j);
        }

        public final void cancel(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(MbleStartAdvertScheduler.JOB_ID);
            MbleUtils.INSTANCE.showLog("Canceled MbleStartAdvertScheduler");
        }

        @JvmOverloads
        public final void schedule(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            schedule$default(this, context, 0L, 2, null);
        }

        private Companion() {
        }

        @JvmOverloads
        public final void schedule(@NotNull Context context, long intervalMillis) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("jobscheduler");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putLong(MbleStartAdvertScheduler.CREATED_DATE_KEY, new Date().getTime());
            if (((JobScheduler) systemService).schedule(new JobInfo.Builder(MbleStartAdvertScheduler.JOB_ID, new ComponentName(context.getPackageName(), MbleStartAdvertScheduler.class.getName())).setPeriodic(intervalMillis).setExtras(persistableBundle).build()) == 1) {
                MbleUtils.INSTANCE.showLog("Scheduled MbleStartAdvertScheduler");
            }
        }
    }

    private final void performAction() {
        if (MbleUtils.INSTANCE.isAdvertisingDisabledInCastArea(getConfigProvider$magic_ble_lib_release(), getTime$magic_ble_lib_release(), getMbleLocalStorageManager$magic_ble_lib_release())) {
            return;
        }
        MbleCoreManager.startAdvertising$default(getMbleCoreManager$magic_ble_lib_release(), null, 1, null);
        INSTANCE.cancel(getContext$magic_ble_lib_release());
    }

    @NotNull
    public final MbleConfigProvider getConfigProvider$magic_ble_lib_release() {
        MbleConfigProvider mbleConfigProvider = this.configProvider;
        if (mbleConfigProvider != null) {
            return mbleConfigProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configProvider");
        return null;
    }

    @NotNull
    public final Context getContext$magic_ble_lib_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @NotNull
    public final MbleCoreManager getMbleCoreManager$magic_ble_lib_release() {
        MbleCoreManager mbleCoreManager = this.mbleCoreManager;
        if (mbleCoreManager != null) {
            return mbleCoreManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleCoreManager");
        return null;
    }

    @NotNull
    public final MbleLocalStorageManager getMbleLocalStorageManager$magic_ble_lib_release() {
        MbleLocalStorageManager mbleLocalStorageManager = this.mbleLocalStorageManager;
        if (mbleLocalStorageManager != null) {
            return mbleLocalStorageManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleLocalStorageManager");
        return null;
    }

    @NotNull
    public final x getTime$magic_ble_lib_release() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.magicble.di.MbleComponentProvider");
        ((MbleComponentProvider) application).getMbleComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        performAction();
        PersistableBundle extras = params.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        if (new Date().getTime() - extras.getLong(CREATED_DATE_KEY) < EXPIRATION_TIME) {
            return false;
        }
        MbleUtils.INSTANCE.showLog("MbleStartAdvertScheduler expired, cancelling");
        INSTANCE.cancel(getContext$magic_ble_lib_release());
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    public final void setConfigProvider$magic_ble_lib_release(@NotNull MbleConfigProvider mbleConfigProvider) {
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "<set-?>");
        this.configProvider = mbleConfigProvider;
    }

    public final void setContext$magic_ble_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setMbleCoreManager$magic_ble_lib_release(@NotNull MbleCoreManager mbleCoreManager) {
        Intrinsics.checkNotNullParameter(mbleCoreManager, "<set-?>");
        this.mbleCoreManager = mbleCoreManager;
    }

    public final void setMbleLocalStorageManager$magic_ble_lib_release(@NotNull MbleLocalStorageManager mbleLocalStorageManager) {
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "<set-?>");
        this.mbleLocalStorageManager = mbleLocalStorageManager;
    }

    public final void setTime$magic_ble_lib_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
