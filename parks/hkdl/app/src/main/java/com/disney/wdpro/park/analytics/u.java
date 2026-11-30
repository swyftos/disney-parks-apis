package com.disney.wdpro.park.analytics;

import android.content.Context;
import bp.y;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u implements dl0.e<TimeTrackerPendingStoreImpl> {
    private final dl0.j<Context> appContextProvider;
    private final dl0.j<y> sharedPreferenceUtilityProvider;

    private u(dl0.j<Context> jVar, dl0.j<y> jVar2) {
        this.appContextProvider = jVar;
        this.sharedPreferenceUtilityProvider = jVar2;
    }

    public static u a(dl0.j<Context> jVar, dl0.j<y> jVar2) {
        return new u(jVar, jVar2);
    }

    public static TimeTrackerPendingStoreImpl c(Context context, y yVar) {
        return new TimeTrackerPendingStoreImpl(context, yVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TimeTrackerPendingStoreImpl get() {
        return c((Context) this.appContextProvider.get(), (y) this.sharedPreferenceUtilityProvider.get());
    }
}
