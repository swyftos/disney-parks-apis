package co.ujet.android.twilio_call;

import android.content.Context;
import co.ujet.android.modulemanager.common.call.CallAccessTokenFetcher;
import co.ujet.android.modulemanager.entrypoints.call.CallTransport;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportListener;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.twilio.voice.Voice;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwilioCallTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\u0017"}, d2 = {"Lco/ujet/android/twilio_call/TwilioCallTransportFactory;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportFactory;", "()V", "transportType", "", "getTransportType", "()Ljava/lang/String;", "transportVersion", "getTransportVersion", "createCallTransport", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransport;", "context", "Landroid/content/Context;", "region", "callId", "", "participantId", "callTransportListener", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportListener;", "callAccessTokenFetcher", "Lco/ujet/android/modulemanager/common/call/CallAccessTokenFetcher;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "twilio_call_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TwilioCallTransportFactory implements CallTransportFactory {
    public static final TwilioCallTransportFactory INSTANCE = new TwilioCallTransportFactory();
    private static final String transportType = Constants.VOIP_PROVIDER_TWILIO;
    private static final String transportVersion;

    private TwilioCallTransportFactory() {
    }

    static {
        String version = Voice.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, "getVersion()");
        transportVersion = version;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory
    public String getTransportType() {
        return transportType;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory
    public String getTransportVersion() {
        return transportVersion;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory
    public CallTransport createCallTransport(Context context, String region, int callId, int participantId, CallTransportListener callTransportListener, CallAccessTokenFetcher callAccessTokenFetcher, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callTransportListener, "callTransportListener");
        Intrinsics.checkNotNullParameter(callAccessTokenFetcher, "callAccessTokenFetcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new TwilioCallTransport(context, callId, callTransportListener, callAccessTokenFetcher, logger);
    }
}
