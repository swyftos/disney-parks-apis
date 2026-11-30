package f6;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.google.common.base.s;
import h6.t;

/* JADX INFO: loaded from: classes13.dex */
public final class j {
    private static AudioManager a;
    private static Context b;

    public static /* synthetic */ void a(Context context, h6.j jVar) {
        a = (AudioManager) context.getSystemService("audio");
        jVar.f();
    }

    public static int b(AudioManager audioManager, h hVar) {
        return audioManager.abandonAudioFocusRequest(hVar.c());
    }

    public static synchronized AudioManager c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (b != applicationContext) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final h6.j jVar = new h6.j();
                h6.a.a().execute(new Runnable() { // from class: f6.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a(applicationContext, jVar);
                    }
                });
                jVar.b();
                return (AudioManager) s.s(a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager2;
            return (AudioManager) s.s(audioManager2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static int d(AudioManager audioManager, int i) {
        return audioManager.getStreamMaxVolume(i);
    }

    public static int e(AudioManager audioManager, int i) {
        return audioManager.getStreamMinVolume(i);
    }

    public static int f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            t.i("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    public static boolean g(AudioManager audioManager, int i) {
        return audioManager.isStreamMute(i);
    }

    public static int h(AudioManager audioManager, h hVar) {
        return audioManager.requestAudioFocus(hVar.c());
    }
}
