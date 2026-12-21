package co.ujet.android.service.call;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.SparseBooleanArray;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.common.audio.AudioPlayer;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.data.model.Call;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallAudibleMessageManager;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallAudibleMessageManager {
    public final CallAudibleMessagePlayer a;
    public final SparseBooleanArray b;
    public int c;
    public Function0 d;

    public CallAudibleMessageManager(Context context, UseCaseHandler useCaseHandler, GetAudibleMessages getAudibleMessages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        this.a = new CallAudibleMessagePlayer(context, useCaseHandler, getAudibleMessages);
        this.b = new SparseBooleanArray();
    }

    public final void a() {
        MediaPlayer mediaPlayer;
        CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
        AudioPlayer audioPlayer = callAudibleMessagePlayer.b;
        if (audioPlayer != null && (mediaPlayer = audioPlayer.a) != null && mediaPlayer.isPlaying()) {
            AudioPlayer audioPlayer2 = callAudibleMessagePlayer.b;
            MediaPlayer mediaPlayer2 = audioPlayer2.a;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
                audioPlayer2.a.release();
                audioPlayer2.a = null;
            }
            callAudibleMessagePlayer.b.b = null;
        }
        callAudibleMessagePlayer.c = 5;
        this.a.o = null;
        this.c = 0;
        this.d = null;
    }

    public static boolean a(Call call) {
        CallStatus callStatusU;
        Intrinsics.checkNotNullParameter(call, "call");
        if (call.v() != CallType.Incoming || (callStatusU = call.u()) == null) {
            return false;
        }
        return callStatusU == CallStatus.Scheduled || callStatusU == CallStatus.Queued || callStatusU == CallStatus.Assigned || callStatusU == CallStatus.VaAssigned || callStatusU == CallStatus.Connecting || callStatusU == CallStatus.Switching;
    }
}
