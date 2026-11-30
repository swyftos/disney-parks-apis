package com.disney.wdpro.beaconservices.service;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.beaconservices.di.BeaconServicesComponentProvider;
import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.beaconservices.receiver.BeaconGeofenceBroadcastReceiver;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/beaconservices/service/BeaconGeofenceTransitionWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/z$a;", "doWork", "()Landroidx/work/z$a;", "Lcom/disney/wdpro/beaconservices/manager/GeofenceManager;", "geofenceManager", "Lcom/disney/wdpro/beaconservices/manager/GeofenceManager;", "getGeofenceManager", "()Lcom/disney/wdpro/beaconservices/manager/GeofenceManager;", "setGeofenceManager", "(Lcom/disney/wdpro/beaconservices/manager/GeofenceManager;)V", "Lcom/disney/wdpro/beaconservices/manager/BeaconMonitor;", "beaconMonitor", "Lcom/disney/wdpro/beaconservices/manager/BeaconMonitor;", "getBeaconMonitor", "()Lcom/disney/wdpro/beaconservices/manager/BeaconMonitor;", "setBeaconMonitor", "(Lcom/disney/wdpro/beaconservices/manager/BeaconMonitor;)V", "Companion", "TransitionHandler", "beacon-services_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BeaconGeofenceTransitionWorker extends Worker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public BeaconMonitor beaconMonitor;

    @Inject
    public GeofenceManager geofenceManager;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/beaconservices/service/BeaconGeofenceTransitionWorker$Companion;", "", "<init>", "()V", "getPendingIntent", "Landroid/app/PendingIntent;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "intentFlag", "", "getIntentFlag", "()I", "beacon-services_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int getIntentFlag() {
            return Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        }

        @JvmStatic
        @NotNull
        public final PendingIntent getPendingIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) BeaconGeofenceBroadcastReceiver.class), getIntentFlag());
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            return broadcast;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/beaconservices/service/BeaconGeofenceTransitionWorker$TransitionHandler;", "", "onBeaconGeofenceTransition", "", "geofenceRequestId", "", "transition", "", "beacon-services_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface TransitionHandler {
        void onBeaconGeofenceTransition(@NotNull String geofenceRequestId, int transition);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeaconGeofenceTransitionWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
    }

    @JvmStatic
    @NotNull
    public static final PendingIntent getPendingIntent(@NotNull Context context) {
        return INSTANCE.getPendingIntent(context);
    }

    @NotNull
    public z.a doWork() {
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!(applicationContext instanceof BeaconServicesComponentProvider)) {
            z.a aVarA = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA, "failure(...)");
            return aVarA;
        }
        ((BeaconServicesComponentProvider) applicationContext).getBeaconServicesComponent().inject(this);
        int iD = getInputData().d("errorCode", -1);
        String[] strArrH = getInputData().h(BeaconGeofenceBroadcastReceiver.REQUEST_IDS);
        int iD2 = getInputData().d(BeaconGeofenceBroadcastReceiver.TRANSITION, 0);
        if (iD != -1) {
            if (iD == 1000) {
                Iterator<String> it = getGeofenceManager().getMonitoredGeofences().iterator();
                while (it.hasNext()) {
                    getGeofenceManager().stopMonitoring(it.next());
                }
            }
            z.a aVarA2 = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA2, "failure(...)");
            return aVarA2;
        }
        if (strArrH == null || strArrH.length == 0) {
            z.a aVarA3 = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA3, "failure(...)");
            return aVarA3;
        }
        for (String str : strArrH) {
            if (getGeofenceManager() instanceof TransitionHandler) {
                GeofenceManager geofenceManager = getGeofenceManager();
                Intrinsics.checkNotNull(geofenceManager, "null cannot be cast to non-null type com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker.TransitionHandler");
                Intrinsics.checkNotNull(str);
                ((TransitionHandler) geofenceManager).onBeaconGeofenceTransition(str, iD2);
            }
            if (getBeaconMonitor() instanceof TransitionHandler) {
                BeaconMonitor beaconMonitor = getBeaconMonitor();
                Intrinsics.checkNotNull(beaconMonitor, "null cannot be cast to non-null type com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker.TransitionHandler");
                Intrinsics.checkNotNull(str);
                ((TransitionHandler) beaconMonitor).onBeaconGeofenceTransition(str, iD2);
            }
        }
        z.a aVarD = z.a.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
        return aVarD;
    }

    @NotNull
    public final BeaconMonitor getBeaconMonitor() {
        BeaconMonitor beaconMonitor = this.beaconMonitor;
        if (beaconMonitor != null) {
            return beaconMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("beaconMonitor");
        return null;
    }

    @NotNull
    public final GeofenceManager getGeofenceManager() {
        GeofenceManager geofenceManager = this.geofenceManager;
        if (geofenceManager != null) {
            return geofenceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geofenceManager");
        return null;
    }

    public final void setBeaconMonitor(@NotNull BeaconMonitor beaconMonitor) {
        Intrinsics.checkNotNullParameter(beaconMonitor, "<set-?>");
        this.beaconMonitor = beaconMonitor;
    }

    public final void setGeofenceManager(@NotNull GeofenceManager geofenceManager) {
        Intrinsics.checkNotNullParameter(geofenceManager, "<set-?>");
        this.geofenceManager = geofenceManager;
    }
}
