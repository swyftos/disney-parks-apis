package co.ujet.android.modulemanager.entrypoints.call;

import android.content.Context;
import co.ujet.android.modulemanager.common.call.CallAccessTokenFetcher;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import kotlin.Metadata;

/* JADX INFO: compiled from: CallTransportFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JB\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u0016"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportFactory;", "", "transportType", "", "getTransportType", "()Ljava/lang/String;", "transportVersion", "getTransportVersion", "createCallTransport", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransport;", "context", "Landroid/content/Context;", "region", "callId", "", "participantId", "callTransportListener", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportListener;", "callAccessTokenFetcher", "Lco/ujet/android/modulemanager/common/call/CallAccessTokenFetcher;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface CallTransportFactory {
    CallTransport createCallTransport(Context context, String region, int callId, int participantId, CallTransportListener callTransportListener, CallAccessTokenFetcher callAccessTokenFetcher, Logger logger);

    String getTransportType();

    String getTransportVersion();
}
