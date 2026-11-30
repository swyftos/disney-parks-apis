package hk0;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wl {
    public static j4 a(e0 audioRecordingSource, hj audioEncoder, a8 sourceToEncoderBridge, g9 encoderToMuxerBridge, n3 onEventObserver, Handler asyncAudioEncoderHandler, ym audioConfig, boolean z, jf mediaTransaction) {
        Intrinsics.checkNotNullParameter(audioRecordingSource, "audioRecordingSource");
        Intrinsics.checkNotNullParameter(audioEncoder, "audioEncoder");
        Intrinsics.checkNotNullParameter(sourceToEncoderBridge, "sourceToEncoderBridge");
        Intrinsics.checkNotNullParameter(encoderToMuxerBridge, "encoderToMuxerBridge");
        Intrinsics.checkNotNullParameter(onEventObserver, "onEventObserver");
        Intrinsics.checkNotNullParameter(asyncAudioEncoderHandler, "asyncAudioEncoderHandler");
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        return new j4(audioRecordingSource, audioEncoder, sourceToEncoderBridge, encoderToMuxerBridge, onEventObserver, asyncAudioEncoderHandler, audioConfig, z, mediaTransaction);
    }
}
