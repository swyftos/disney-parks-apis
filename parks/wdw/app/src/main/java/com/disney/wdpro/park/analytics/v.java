package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.utils.y;

/* JADX INFO: loaded from: classes22.dex */
public final class v implements jm0.e<TimeTrackerPendingStoreImpl> {
    private final jm0.j<Context> appContextProvider;
    private final jm0.j<y> sharedPreferenceUtilityProvider;

    private v(jm0.j<Context> jVar, jm0.j<y> jVar2) {
        this.appContextProvider = jVar;
        this.sharedPreferenceUtilityProvider = jVar2;
    }

    public static v a(jm0.j<Context> jVar, jm0.j<y> jVar2) {
        return new v(jVar, jVar2);
    }

    public static TimeTrackerPendingStoreImpl c(Context context, y yVar) {
        return new TimeTrackerPendingStoreImpl(context, yVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TimeTrackerPendingStoreImpl get() {
        return c((Context) this.appContextProvider.get(), (y) this.sharedPreferenceUtilityProvider.get());
    }
}
