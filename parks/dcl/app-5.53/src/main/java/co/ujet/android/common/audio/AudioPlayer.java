package co.ujet.android.common.audio;

import android.media.MediaPlayer;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.call.CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AudioPlayer implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
    public MediaPlayer a;
    public TaskCallback b = null;

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        MediaPlayer mediaPlayer2 = this.a;
        if (mediaPlayer2 != null) {
            if (mediaPlayer2.isPlaying()) {
                this.a.stop();
            }
            this.a.reset();
            this.a.release();
            this.a = null;
        }
        TaskCallback taskCallback = this.b;
        if (taskCallback == null) {
            return false;
        }
        taskCallback.onTaskFailure();
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.a.start();
    }

    public final void a(String str, final CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1 callAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1) {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.a.stop();
            }
            this.a.reset();
            this.a.release();
            this.a = null;
        }
        MediaPlayer mediaPlayer2 = new MediaPlayer();
        this.a = mediaPlayer2;
        mediaPlayer2.setAudioStreamType(0);
        this.a.setOnPreparedListener(null);
        this.a.setOnErrorListener(null);
        this.b = callAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1;
        this.a.setOnPreparedListener(this);
        this.a.setOnErrorListener(this);
        try {
            this.a.setDataSource(str);
            this.a.setLooping(true);
            this.a.prepareAsync();
            this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: co.ujet.android.common.audio.AudioPlayer$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    callAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1.onTaskSuccess(null);
                }
            });
        } catch (IOException e) {
            callAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1.onTaskFailure();
            Logger.b(e, "Failed to stream the audio", new Object[0]);
        }
    }

    public final void a(String str, boolean z, final TaskCallback taskCallback) {
        File file = new File(str);
        if (!file.isFile()) {
            Logger.f("File not exists %s", str);
            taskCallback.onTaskFailure();
            return;
        }
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.a.stop();
            }
            this.a.reset();
            this.a.release();
            this.a = null;
        }
        MediaPlayer mediaPlayer2 = new MediaPlayer();
        this.a = mediaPlayer2;
        mediaPlayer2.setAudioStreamType(0);
        this.a.setOnPreparedListener(null);
        this.a.setOnErrorListener(null);
        try {
            this.a.setDataSource(file.getAbsolutePath());
            this.a.prepare();
            this.a.setLooping(z);
            this.a.start();
            this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: co.ujet.android.common.audio.AudioPlayer$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    taskCallback.onTaskSuccess(null);
                }
            });
        } catch (IOException e) {
            taskCallback.onTaskSuccess(null);
            Logger.b(e, "Failed to play the audio %s", str);
        }
    }
}
