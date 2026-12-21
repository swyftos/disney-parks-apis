package co.ujet.android.twilio_call;

import co.ujet.android.modulemanager.common.UjetModule;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: TwilioCallUjetModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lco/ujet/android/twilio_call/TwilioCallUjetModule;", "Lco/ujet/android/modulemanager/common/UjetModule;", "()V", "moduleName", "", "getModuleName", "()Ljava/lang/String;", "twilio_call_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TwilioCallUjetModule implements UjetModule {
    public static final TwilioCallUjetModule INSTANCE = new TwilioCallUjetModule();
    private static final String moduleName = Constants.TWILIO_CALL_MODULE;

    private TwilioCallUjetModule() {
    }

    @Override // co.ujet.android.modulemanager.common.UjetModule
    public String getModuleName() {
        return moduleName;
    }
}
