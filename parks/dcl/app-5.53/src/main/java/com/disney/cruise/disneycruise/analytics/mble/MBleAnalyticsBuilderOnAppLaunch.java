package com.disney.cruise.disneycruise.analytics.mble;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleAnalyticsBuilderOnAppLaunch.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalyticsBuilderOnAppLaunch;", "", "Landroid/content/Context;", "context", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;", "mBleAnalytics", "<init>", "(Landroid/content/Context;Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;)V", "Landroid/content/Context;", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MBleAnalyticsBuilderOnAppLaunch {
    private final Context context;
    private final MBleAnalytics mBleAnalytics;

    @Inject
    public MBleAnalyticsBuilderOnAppLaunch(Context context, MBleAnalytics mBleAnalytics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBleAnalytics, "mBleAnalytics");
        this.context = context;
        this.mBleAnalytics = mBleAnalytics;
    }
}
