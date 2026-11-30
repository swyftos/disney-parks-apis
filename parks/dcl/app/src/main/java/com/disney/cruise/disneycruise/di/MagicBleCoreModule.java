package com.disney.cruise.disneycruise.di;

import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.cruise.disneycruise.vmtm.MbleCoreEnvironmentInstance;
import com.disney.cruise.disneycruise.vmtm.MbleCoreLoggerImpl;
import com.disney.cruise.disneycruise.vmtm.MbleCoreTogglesInstance;
import com.disney.cruise.disneycruise.vmtm.MbleUserInfoInstance;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBleCoreModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/di/MagicBleCoreModule;", "", "<init>", "()V", "provideMbleFeatureConfig", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "mbleCoreEnvironment", "Lcom/disney/cruise/disneycruise/vmtm/MbleCoreEnvironmentInstance;", "mbleUserInfo", "Lcom/disney/cruise/disneycruise/vmtm/MbleUserInfoInstance;", "mbleCoreToggles", "Lcom/disney/cruise/disneycruise/vmtm/MbleCoreTogglesInstance;", "mbleCoreLogger", "Lcom/disney/cruise/disneycruise/vmtm/MbleCoreLoggerImpl;", "provideMagicBLEEventLogger", "Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class MagicBleCoreModule {
    @Provides
    @Singleton
    public final MbleCoreFeatureConfig provideMbleFeatureConfig(MbleCoreEnvironmentInstance mbleCoreEnvironment, MbleUserInfoInstance mbleUserInfo, MbleCoreTogglesInstance mbleCoreToggles, MbleCoreLoggerImpl mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(mbleCoreEnvironment, "mbleCoreEnvironment");
        Intrinsics.checkNotNullParameter(mbleUserInfo, "mbleUserInfo");
        Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        return new MbleCoreFeatureConfig.Builder().setMbleCoreToggles((MbleCoreToggles) mbleCoreToggles).setMbleEnvironment((MbleCoreEnvironment) mbleCoreEnvironment).setMbleUserInfo((MbleUserInfo) mbleUserInfo).setMbleCoreLogger(mbleCoreLogger).build();
    }

    @Provides
    @Singleton
    public final MagicBLEEventLogger provideMagicBLEEventLogger(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        return new MagicBLEEventLogger(appMetricsHelper);
    }
}
