package androidx.media3.common.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.baidu.location.LocationClient;
import com.google.common.base.w;
import com.google.common.base.x;
import java.util.Objects;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<AudioManager> f8777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f8778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f8779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x5.c f8780d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8782f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f8784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8785i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f8783g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8781e = 0;

    public interface a {
        void f(float f6);

        void g(int i6);
    }

    public g(final Context context, Looper looper, a aVar) {
        this.f8777a = x.a(new w() { // from class: androidx.media3.common.audio.f
            public final Object get() {
                return j.c(context);
            }
        });
        this.f8779c = aVar;
        this.f8778b = new Handler(looper);
    }

    private void c() {
        int i6 = this.f8781e;
        if (i6 == 1 || i6 == 0 || this.f8784h == null) {
            return;
        }
        j.b((AudioManager) this.f8777a.get(), this.f8784h);
    }

    private static int d(x5.c cVar) {
        if (cVar == null) {
            return 0;
        }
        switch (cVar.f22950c) {
            case 0:
                v.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                if (cVar.f22948a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                v.h("AudioFocusManager", "Unidentified audio usage: " + cVar.f22950c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void e(int i6) {
        a aVar = this.f8779c;
        if (aVar != null) {
            aVar.g(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i6) {
        if (i6 == -3 || i6 == -2) {
            if (i6 != -2 && !o()) {
                l(4);
                return;
            } else {
                e(0);
                l(3);
                return;
            }
        }
        if (i6 == -1) {
            e(-1);
            c();
            l(1);
        } else if (i6 == 1) {
            l(2);
            e(1);
        } else {
            v.h("AudioFocusManager", "Unknown focus change type: " + i6);
        }
    }

    private int i() {
        if (this.f8781e == 2) {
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
        h hVar = this.f8784h;
        if (hVar == null || this.f8785i) {
            this.f8784h = (hVar == null ? new h.b(this.f8782f) : hVar.a()).b((x5.c) com.google.common.base.p.s(this.f8780d)).d(o()).c(new AudioManager.OnAudioFocusChangeListener() { // from class: androidx.media3.common.audio.e
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i6) {
                    this.f8775a.g(i6);
                }
            }, this.f8778b).a();
            this.f8785i = false;
        }
        return j.h((AudioManager) this.f8777a.get(), this.f8784h);
    }

    private void l(int i6) {
        if (this.f8781e == i6) {
            return;
        }
        this.f8781e = i6;
        float f6 = i6 == 4 ? 0.2f : 1.0f;
        if (this.f8783g == f6) {
            return;
        }
        this.f8783g = f6;
        a aVar = this.f8779c;
        if (aVar != null) {
            aVar.f(f6);
        }
    }

    private boolean m(int i6) {
        return i6 != 1 && this.f8782f == 1;
    }

    private boolean o() {
        x5.c cVar = this.f8780d;
        return cVar != null && cVar.f22948a == 1;
    }

    public float f() {
        return this.f8783g;
    }

    public void h() {
        this.f8779c = null;
        c();
        l(0);
    }

    public void k(x5.c cVar) {
        if (Objects.equals(this.f8780d, cVar)) {
            return;
        }
        this.f8780d = cVar;
        int iD = d(cVar);
        this.f8782f = iD;
        boolean z6 = true;
        if (iD != 1 && iD != 0) {
            z6 = false;
        }
        com.google.common.base.p.e(z6, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int n(boolean z6, int i6) {
        if (!m(i6)) {
            c();
            l(0);
            return 1;
        }
        if (z6) {
            return i();
        }
        int i7 = this.f8781e;
        if (i7 != 1) {
            return i7 != 3 ? 1 : 0;
        }
        return -1;
    }
}
