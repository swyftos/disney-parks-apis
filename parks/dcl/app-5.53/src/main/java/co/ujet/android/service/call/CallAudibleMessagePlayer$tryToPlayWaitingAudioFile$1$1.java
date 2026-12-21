package co.ujet.android.service.call;

import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.audio.AudioPlayer;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/call/CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1", "Lco/ujet/android/common/TaskCallback;", "Ljava/lang/Void;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1 implements TaskCallback<Void> {
    public final /* synthetic */ CallAudibleMessagePlayer a;

    public CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1(CallAudibleMessagePlayer callAudibleMessagePlayer) {
        this.a = callAudibleMessagePlayer;
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskFailure() {
        CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
        int i = callAudibleMessagePlayer.m;
        if (i != 3) {
            if (i == 4) {
                callAudibleMessagePlayer.c = 5;
            }
        } else {
            AudioPlayer audioPlayer = callAudibleMessagePlayer.b;
            if (audioPlayer != null) {
                audioPlayer.a(callAudibleMessagePlayer.j, true, new CallAudibleMessagePlayer$tryToPlayGlobalWaitMusic$1(callAudibleMessagePlayer));
            }
        }
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskSuccess(Void r1) {
        this.a.c = 5;
    }
}
