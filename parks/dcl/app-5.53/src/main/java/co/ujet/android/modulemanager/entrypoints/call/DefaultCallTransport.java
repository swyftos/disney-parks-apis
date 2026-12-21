package co.ujet.android.modulemanager.entrypoints.call;

import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.MediaConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultCallTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/DefaultCallTransport;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransport;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "(Lco/ujet/android/modulemanager/entrypoints/log/Logger;)V", "connect", "", "disconnect", "getState", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", MediaConstants.PlayerState.MUTE, "unMute", "Companion", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultCallTransport implements CallTransport {
    private static final String LOG_MESSAGE = "This is a placeholder in case of a missing call transport dependency";
    private final Logger logger;

    public DefaultCallTransport(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransport
    public void connect() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransport
    public CallTransportState getState() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
        return CallTransportState.Disconnected.INSTANCE;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransport
    public void mute() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransport
    public void unMute() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransport
    public void disconnect() {
        this.logger.d(LOG_MESSAGE, new Object[0]);
    }
}
