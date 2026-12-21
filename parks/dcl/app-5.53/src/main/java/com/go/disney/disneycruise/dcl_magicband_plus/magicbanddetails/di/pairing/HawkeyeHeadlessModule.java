package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing;

import android.app.Application;
import android.content.Context;
import androidx.room.Room;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTEventLogger;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleEventLogger;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.DbCipherUtils;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeHeadlessModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/pairing/HawkeyeHeadlessModule;", "", "<init>", "()V", "provideHawkeyeHeadless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "context", "Landroid/content/Context;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {MADrawableSpecModule.class})
public final class HawkeyeHeadlessModule {
    @Provides
    public final HawkeyeHeadless provideHawkeyeHeadless(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DbCipherUtils dbCipherUtils = DbCipherUtils.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        dbCipherUtils.fixCorruptDB((Application) applicationContext, "hawkeye_token_state.db");
        HawkeyeHeadlessImpl hawkeyeHeadlessImpl = new HawkeyeHeadlessImpl(context, Room.databaseBuilder(context, HawkeyeDeviceStatesDatabase.class, "hawkeye_token_state.db").fallbackToDestructiveMigration().build());
        hawkeyeHeadlessImpl.initialize(SetsKt.setOf(new HawkeyeBleEventLogger() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule$provideHawkeyeHeadless$1$bleLogger$1
            public void log(HawkeyeBleLogEvent bleLogEvent) {
                Intrinsics.checkNotNullParameter(bleLogEvent, "bleLogEvent");
                if (bleLogEvent instanceof HawkeyeBleLogEvent.UnknownBleFailureEvent) {
                    LogInstrumentation.e("TAG bleLogEvent", "UnknownBleFailureEvent " + bleLogEvent);
                    return;
                }
                if (bleLogEvent instanceof HawkeyeBleLogEvent.ScanFailedEvent) {
                    LogInstrumentation.e("TAG bleLogEvent", "ScanFailedEvent " + bleLogEvent);
                    return;
                }
                LogInstrumentation.e("TAG bleLogEvent", "else " + bleLogEvent);
            }
        }), SetsKt.setOf(new HawkeyeAGTEventLogger() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule$provideHawkeyeHeadless$1$agtLogger$1
            public void log(HawkeyeAGTLogEvent agtLogEvent) {
                Intrinsics.checkNotNullParameter(agtLogEvent, "agtLogEvent");
                if (agtLogEvent instanceof HawkeyeAGTLogEvent.UnknownFailureEvent) {
                    LogInstrumentation.d("HawkeyeAGTLogEvent", String.valueOf(agtLogEvent));
                } else {
                    LogInstrumentation.d("HawkeyeAGTLogEvent", String.valueOf(agtLogEvent));
                }
            }
        }));
        return hawkeyeHeadlessImpl;
    }
}
