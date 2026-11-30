package uf0;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class d {
    private SoundPool a;
    private int b = -1;

    public void a() {
        SoundPool soundPool = this.a;
        if (soundPool != null) {
            try {
                soundPool.release();
            } catch (IllegalStateException unused) {
            }
            this.a = null;
            this.b = -1;
        }
    }

    public void b(Context context, int i) {
        if (i > 0) {
            SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();
            this.a = soundPoolBuild;
            this.b = soundPoolBuild.load(context, i, 1);
        }
    }

    public void c() {
        int i;
        SoundPool soundPool = this.a;
        if (soundPool == null || (i = this.b) == -1) {
            return;
        }
        soundPool.play(i, 1.0f, 1.0f, 1, 0, 1.0f);
    }
}
