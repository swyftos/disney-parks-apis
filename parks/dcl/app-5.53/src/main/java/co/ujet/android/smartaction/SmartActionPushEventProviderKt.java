package co.ujet.android.smartaction;

import co.ujet.android.push.PushEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class SmartActionPushEventProviderKt {
    public static final String a(PushEvent pushEvent) {
        String str = (String) pushEvent.eventData.get("ujet_noti_type");
        return str == null ? (String) pushEvent.eventData.get("noti_type") : str;
    }
}
