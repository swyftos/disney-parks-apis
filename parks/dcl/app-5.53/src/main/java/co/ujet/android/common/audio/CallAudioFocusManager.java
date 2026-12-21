package co.ujet.android.common.audio;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService$callAudioFocusListener$1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CallAudioFocusManager implements AudioManager.OnAudioFocusChangeListener {
    public final Listener a;
    public final AudioManager b;
    public AudioFocusRequest c;
    public boolean d;

    public interface Listener {
        void a();

        void b();
    }

    public CallAudioFocusManager(Context context, UjetCallService$callAudioFocusListener$1 ujetCallService$callAudioFocusListener$1) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.b = audioManager;
        if (audioManager == null) {
            Logger.f("Audio is not available on this device", new Object[0]);
        }
        this.a = ujetCallService$callAudioFocusListener$1;
    }

    public final void a() {
        if (this.b == null || !this.d) {
            return;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: co.ujet.android.common.audio.CallAudioFocusManager.1
            @Override // java.lang.Runnable
            public final void run() {
                CallAudioFocusManager.this.b.setMode(0);
                CallAudioFocusManager callAudioFocusManager = CallAudioFocusManager.this;
                callAudioFocusManager.b.abandonAudioFocusRequest(callAudioFocusManager.c);
                CallAudioFocusManager.this.d = false;
            }
        });
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        if (i == -1) {
            Logger.a("Audio focus change: AUDIOFOCUS_LOSS", new Object[0]);
            this.a.a();
            return;
        }
        if (i == -2) {
            Logger.a("Audio focus change: AUDIOFOCUS_LOSS_TRANSIENT", new Object[0]);
            this.a.a();
            return;
        }
        if (i == -3) {
            Logger.a("Audio focus change: AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK", new Object[0]);
            return;
        }
        if (i == 1) {
            Logger.a("Audio focus change: AUDIOFOCUS_GAIN", new Object[0]);
            this.a.b();
        } else if (i == 2) {
            Logger.a("Audio focus change: AUDIOFOCUS_GAIN_TRANSIENT", new Object[0]);
            this.a.b();
        } else if (i == 3) {
            Logger.a("Audio focus change: AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK", new Object[0]);
        }
    }
}
