package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.di;

import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportingModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/di/ReportingModule;", "", "<init>", "()V", "provideReporting", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "reporter", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "provideReporting$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module(includes = {MADrawableSpecModule.class})
public final class ReportingModule {
    @Provides
    public final HawkeyeReporterProvider provideReporting$dcl_magicband_plus_release(NewRelicAnalyticsHelper reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new HawkeyeReporterProvider(reporter);
    }
}
