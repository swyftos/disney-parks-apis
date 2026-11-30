package androidx.media3.common.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AudioManager f8799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f8800b;

    public static /* synthetic */ void a(Context context, z5.l lVar) {
        f8799a = (AudioManager) context.getSystemService("audio");
        lVar.g();
    }

    public static int b(AudioManager audioManager, h hVar) {
        return audioManager.abandonAudioFocusRequest(hVar.c());
    }

    public static synchronized AudioManager c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f8800b != applicationContext) {
                f8799a = null;
            }
            AudioManager audioManager = f8799a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final z5.l lVar = new z5.l();
                z5.c.a().execute(new Runnable() { // from class: androidx.media3.common.audio.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a(applicationContext, lVar);
                    }
                });
                lVar.c();
                return (AudioManager) com.google.common.base.p.s(f8799a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            f8799a = audioManager2;
            return (AudioManager) com.google.common.base.p.s(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int d(AudioManager audioManager, int i6) {
        return audioManager.getStreamMaxVolume(i6);
    }

    public static int e(AudioManager audioManager, int i6) {
        return audioManager.getStreamMinVolume(i6);
    }

    public static int f(AudioManager audioManager, int i6) {
        try {
            return audioManager.getStreamVolume(i6);
        } catch (RuntimeException e7) {
            v.i("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i6, e7);
            return audioManager.getStreamMaxVolume(i6);
        }
    }

    public static boolean g(AudioManager audioManager, int i6) {
        return audioManager.isStreamMute(i6);
    }

    public static int h(AudioManager audioManager, h hVar) {
        return audioManager.requestAudioFocus(hVar.c());
    }
}
