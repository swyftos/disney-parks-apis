package com.disney.cruise.disneycruise.di.mble;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalytics;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.Module;
import dagger.Provides;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleAnalyticsModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/MBleAnalyticsModule;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "context", "Landroid/content/Context;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Landroid/content/Context;)V", "provideMBleAnalytics", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;", "provideMbleAnalyticsBuilderOnAppLaunch", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalyticsBuilderOnAppLaunch;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MBleAnalyticsModule {
    private final Context context;
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public MBleAnalyticsModule(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, Context context) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "helper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.helper = dclOnBoardAnalyticsHelper;
        this.context = context;
    }

    @Provides
    public final MBleAnalytics provideMBleAnalytics() {
        return new MBleAnalytics(this.helper);
    }

    @Provides
    public final MBleAnalyticsBuilderOnAppLaunch provideMbleAnalyticsBuilderOnAppLaunch() {
        return new MBleAnalyticsBuilderOnAppLaunch(this.context, provideMBleAnalytics());
    }
}
