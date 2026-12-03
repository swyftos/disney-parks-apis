package com.braze.location;

import Q4.e;
import com.braze.models.BrazeGeofence;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: GooglePlayLocationUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/braze/models/BrazeGeofence;", "LQ4/e;", "toGeofence", "(Lcom/braze/models/BrazeGeofence;)LQ4/e;", "android-sdk-location_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GooglePlayLocationUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final e toGeofence(BrazeGeofence brazeGeofence) {
        t.f(brazeGeofence, "<this>");
        e.a aVar = new e.a();
        aVar.e(brazeGeofence.getId()).b(brazeGeofence.getLatitude(), brazeGeofence.getLongitude(), brazeGeofence.getRadiusMeter()).d(brazeGeofence.getNotificationResponsivenessMs()).c(-1L);
        boolean enterEvents = brazeGeofence.getEnterEvents();
        int i5 = enterEvents;
        if (brazeGeofence.getExitEvents()) {
            i5 = (enterEvents ? 1 : 0) | 2;
        }
        aVar.f(i5);
        e eVarA = aVar.a();
        t.e(eVarA, "build(...)");
        return eVarA;
    }
}
