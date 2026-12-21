package co.ujet.android.service.call.push;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/push/ParticipantLeft;", "Lco/ujet/android/service/call/push/CallPushEvent;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ParticipantLeft extends CallPushEvent {
    public final int b;
    public final String c;

    public ParticipantLeft(int i, int i2, String str) {
        super(i);
        this.b = i2;
        this.c = str;
    }
}
