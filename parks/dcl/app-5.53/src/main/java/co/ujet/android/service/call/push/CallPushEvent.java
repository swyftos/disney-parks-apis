package co.ujet.android.service.call.push;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lco/ujet/android/service/call/push/CallPushEvent;", "", "Lco/ujet/android/service/call/push/BargedCall;", "Lco/ujet/android/service/call/push/CallStatusChanged;", "Lco/ujet/android/service/call/push/CallTransferred;", "Lco/ujet/android/service/call/push/ConnectCall;", "Lco/ujet/android/service/call/push/ParticipantLeft;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class CallPushEvent {
    public final int a;

    public CallPushEvent(int i) {
        this.a = i;
    }
}
