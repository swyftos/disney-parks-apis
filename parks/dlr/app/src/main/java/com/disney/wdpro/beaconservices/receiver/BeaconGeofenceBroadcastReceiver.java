package com.disney.wdpro.beaconservices.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.d0;
import androidx.work.f;
import androidx.work.t0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/beaconservices/receiver/BeaconGeofenceBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "beacon-services_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBeaconGeofenceBroadcastReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeaconGeofenceBroadcastReceiver.kt\ncom/disney/wdpro/beaconservices/receiver/BeaconGeofenceBroadcastReceiver\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 4 Data.kt\nandroidx/work/DataKt\n*L\n1#1,61:1\n37#2,2:62\n100#3:64\n31#4,5:65\n*S KotlinDebug\n*F\n+ 1 BeaconGeofenceBroadcastReceiver.kt\ncom/disney/wdpro/beaconservices/receiver/BeaconGeofenceBroadcastReceiver\n*L\n41#1:62,2\n45#1:64\n46#1:65,5\n*E\n"})
public final class BeaconGeofenceBroadcastReceiver extends BroadcastReceiver {

    @NotNull
    public static final String ERROR_CODE = "errorCode";

    @NotNull
    public static final String REQUEST_IDS = "geoFenceRequestIds";

    @NotNull
    public static final String TRANSITION = "geoFenceTransition";

    /* JADX WARN: Code duplicated, block: B:22:0x0094 A[LOOP:0: B:20:0x0091->B:22:0x0094, LOOP_END] */
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        int errorCode;
        int i;
        Pair[] pairArr;
        f.a aVar;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(intent, "intent");
        Objects.toString(intent);
        String[] strArr = new String[0];
        GeofencingEvent geofencingEventFromIntent = GeofencingEvent.fromIntent(intent);
        if (geofencingEventFromIntent == null || !geofencingEventFromIntent.hasError()) {
            List triggeringGeofences = geofencingEventFromIntent != null ? geofencingEventFromIntent.getTriggeringGeofences() : null;
            if (triggeringGeofences != null) {
                int geofenceTransition = geofencingEventFromIntent.getGeofenceTransition();
                ArrayList arrayList = new ArrayList();
                Iterator it = triggeringGeofences.iterator();
                while (it.hasNext()) {
                    String requestId = ((Geofence) it.next()).getRequestId();
                    Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
                    arrayList.add(requestId);
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
                i = geofenceTransition;
                errorCode = -1;
            } else {
                errorCode = -1;
            }
            d0.a aVar2 = new d0.a(BeaconGeofenceTransitionWorker.class);
            pairArr = new Pair[]{TuplesKt.to("errorCode", Integer.valueOf(errorCode)), TuplesKt.to(REQUEST_IDS, strArr), TuplesKt.to(TRANSITION, Integer.valueOf(i))};
            aVar = new f.a();
            for (int i2 = 0; i2 < 3; i2++) {
                Pair pair = pairArr[i2];
                aVar.b((String) pair.getFirst(), pair.getSecond());
            }
            f fVarA = aVar.a();
            Intrinsics.checkNotNullExpressionValue(fVarA, "dataBuilder.build()");
            t0.j(context).a(aVar2.m(fVarA).b()).a();
        }
        geofencingEventFromIntent.getErrorCode();
        errorCode = geofencingEventFromIntent.getErrorCode();
        i = 0;
        d0.a aVar3 = new d0.a(BeaconGeofenceTransitionWorker.class);
        pairArr = new Pair[]{TuplesKt.to("errorCode", Integer.valueOf(errorCode)), TuplesKt.to(REQUEST_IDS, strArr), TuplesKt.to(TRANSITION, Integer.valueOf(i))};
        aVar = new f.a();
        while (i2 < 3) {
            Pair pair2 = pairArr[i2];
            aVar.b((String) pair2.getFirst(), pair2.getSecond());
        }
        f fVarA2 = aVar.a();
        Intrinsics.checkNotNullExpressionValue(fVarA2, "dataBuilder.build()");
        t0.j(context).a(aVar3.m(fVarA2).b()).a();
    }
}
