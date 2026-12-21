package co.ujet.android.push.inappivrcall;

import co.ujet.android.data.constant.CallStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/inappivrcall/CallStatusChanged;", "Lco/ujet/android/push/inappivrcall/IVRCallPushEvent;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallStatusChanged extends IVRCallPushEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallStatusChanged(int i, CallStatus callStatus) {
        super(i);
        Intrinsics.checkNotNullParameter(callStatus, "callStatus");
    }
}
