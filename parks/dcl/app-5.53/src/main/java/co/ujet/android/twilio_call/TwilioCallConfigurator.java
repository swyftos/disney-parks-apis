package co.ujet.android.twilio_call;

import androidx.annotation.Keep;
import co.ujet.android.modulemanager.Configurable;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.UjetModule;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwilioCallConfigurator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¨\u0006\t"}, d2 = {"Lco/ujet/android/twilio_call/TwilioCallConfigurator;", "Lco/ujet/android/modulemanager/Configurable;", "()V", "configure", "", "configurationsMap", "", "", "", "twilio_call_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TwilioCallConfigurator implements Configurable {
    @Override // co.ujet.android.modulemanager.Configurable
    public boolean isEnabled() {
        return Configurable.DefaultImpls.isEnabled(this);
    }

    @Override // co.ujet.android.modulemanager.Configurable
    public void configure(Map<String, ? extends Object> configurationsMap) {
        Intrinsics.checkNotNullParameter(configurationsMap, "configurationsMap");
        EntryPointFactory entryPointFactory = EntryPointFactory.INSTANCE;
        entryPointFactory.registerEntryPoint(CallTransportFactory.class, TwilioCallTransportFactory.INSTANCE);
        entryPointFactory.registerEntryPoint(UjetModule.class, TwilioCallUjetModule.INSTANCE);
    }
}
