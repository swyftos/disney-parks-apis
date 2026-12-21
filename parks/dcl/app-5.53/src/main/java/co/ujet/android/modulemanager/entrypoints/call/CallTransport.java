package co.ujet.android.modulemanager.entrypoints.call;

import com.adobe.marketing.mobile.MediaConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: CallTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransport;", "", "connect", "", "disconnect", "getState", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", MediaConstants.PlayerState.MUTE, "unMute", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface CallTransport {
    void connect();

    void disconnect();

    CallTransportState getState();

    void mute();

    void unMute();
}
