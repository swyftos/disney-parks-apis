package f6;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.google.common.base.a0;
import com.google.common.base.s;
import com.google.common.base.z;
import h6.t;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    private final z<AudioManager> a;
    private final Handler b;
    private a c;
    private e6.c d;
    private int f;
    private h h;
    private boolean i;
    private float g = 1.0f;
    private int e = 0;

    public interface a {
        void executePlayerCommand(int i);

        void setVolumeMultiplier(float f);
    }

    public g(final Context context, Looper looper, a aVar) {
        this.a = a0.a(new z() { // from class: f6.f
            public final Object get() {
                return j.c(context);
            }
        });
        this.c = aVar;
        this.b = new Handler(looper);
    }

    private void c() {
        int i = this.e;
        if (i == 1 || i == 0 || this.h == null) {
            return;
        }
        j.b((AudioManager) this.a.get(), this.h);
    }

    private static int d(e6.c cVar) {
        if (cVar == null) {
            return 0;
        }
        switch (cVar.c) {
            case 0:
                t.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (cVar.a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                t.h("AudioFocusManager", "Unidentified audio usage: " + cVar.c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void e(int i) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.executePlayerCommand(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !o()) {
                l(4);
                return;
            } else {
                e(0);
                l(3);
                return;
            }
        }
        if (i == -1) {
            e(-1);
            c();
            l(1);
        } else if (i == 1) {
            l(2);
            e(1);
        } else {
            t.h("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    private int i() {
        if (this.e == 2) {
            return 1;
        }
        if (j() == 1) {
            l(2);
            return 1;
        }
        l(1);
        return -1;
    }

    private int j() {
        h hVar = this.h;
        if (hVar == null || this.i) {
            this.h = (hVar == null ? new h.b(this.f) : hVar.a()).b((e6.c) s.s(this.d)).d(o()).c(new AudioManager.OnAudioFocusChangeListener() { // from class: f6.e
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    this.a.g(i);
                }
            }, this.b).a();
            this.i = false;
        }
        return j.h((AudioManager) this.a.get(), this.h);
    }

    private void l(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        a aVar = this.c;
        if (aVar != null) {
            aVar.setVolumeMultiplier(f);
        }
    }

    private boolean m(int i) {
        return i != 1 && this.f == 1;
    }

    private boolean o() {
        e6.c cVar = this.d;
        return cVar != null && cVar.a == 1;
    }

    public float f() {
        return this.g;
    }

    public void h() {
        this.c = null;
        c();
        l(0);
    }

    public void k(e6.c cVar) {
        if (Objects.equals(this.d, cVar)) {
            return;
        }
        this.d = cVar;
        int iD = d(cVar);
        this.f = iD;
        boolean z = true;
        if (iD != 1 && iD != 0) {
            z = false;
        }
        s.e(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int n(boolean z, int i) {
        if (!m(i)) {
            c();
            l(0);
            return 1;
        }
        if (z) {
            return i();
        }
        int i2 = this.e;
        if (i2 != 1) {
            return i2 != 3 ? 1 : 0;
        }
        return -1;
    }
}
