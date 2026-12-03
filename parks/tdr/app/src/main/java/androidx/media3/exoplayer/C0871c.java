package androidx.media3.exoplayer;

import K0.C0396c;
import N0.C0574a;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0871c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f10530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f10532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0396c f10533d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10535f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f10537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10538i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10536g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10534e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$a */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f10539a;

        public a(Handler handler) {
            this.f10539a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i5) {
            this.f10539a.post(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    C0871c.this.h(i5);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void G(float f5);

        void H(int i5);
    }

    public C0871c(Context context, Handler handler, b bVar) {
        this.f10530a = (AudioManager) C0574a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f10532c = bVar;
        this.f10531b = new a(handler);
    }

    private void a() {
        this.f10530a.abandonAudioFocus(this.f10531b);
    }

    private void b() {
        int i5 = this.f10534e;
        if (i5 == 1 || i5 == 0) {
            return;
        }
        if (N0.G.f3052a >= 26) {
            c();
        } else {
            a();
        }
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f10537h;
        if (audioFocusRequest != null) {
            this.f10530a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(C0396c c0396c) {
        if (c0396c == null) {
            return 0;
        }
        switch (c0396c.f1784c) {
            case 0:
                N0.m.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (c0396c.f1782a == 1) {
                    return 2;
                }
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                N0.m.h("AudioFocusManager", "Unidentified audio usage: " + c0396c.f1784c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void f(int i5) {
        b bVar = this.f10532c;
        if (bVar != null) {
            bVar.H(i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i5) {
        if (i5 == -3 || i5 == -2) {
            if (i5 != -2 && !q()) {
                n(4);
                return;
            } else {
                f(0);
                n(3);
                return;
            }
        }
        if (i5 == -1) {
            f(-1);
            b();
            n(1);
        } else if (i5 == 1) {
            n(2);
            f(1);
        } else {
            N0.m.h("AudioFocusManager", "Unknown focus change type: " + i5);
        }
    }

    private int j() {
        if (this.f10534e == 2) {
            return 1;
        }
        if ((N0.G.f3052a >= 26 ? l() : k()) == 1) {
            n(2);
            return 1;
        }
        n(1);
        return -1;
    }

    private int k() {
        return this.f10530a.requestAudioFocus(this.f10531b, N0.G.j0(((C0396c) C0574a.e(this.f10533d)).f1784c), this.f10535f);
    }

    private int l() {
        AudioFocusRequest audioFocusRequest = this.f10537h;
        if (audioFocusRequest == null || this.f10538i) {
            this.f10537h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f10535f) : new AudioFocusRequest.Builder(this.f10537h)).setAudioAttributes(((C0396c) C0574a.e(this.f10533d)).a().f1788a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f10531b).build();
            this.f10538i = false;
        }
        return this.f10530a.requestAudioFocus(this.f10537h);
    }

    private void n(int i5) {
        if (this.f10534e == i5) {
            return;
        }
        this.f10534e = i5;
        float f5 = i5 == 4 ? 0.2f : 1.0f;
        if (this.f10536g == f5) {
            return;
        }
        this.f10536g = f5;
        b bVar = this.f10532c;
        if (bVar != null) {
            bVar.G(f5);
        }
    }

    private boolean o(int i5) {
        return i5 != 1 && this.f10535f == 1;
    }

    private boolean q() {
        C0396c c0396c = this.f10533d;
        return c0396c != null && c0396c.f1782a == 1;
    }

    public float g() {
        return this.f10536g;
    }

    public void i() {
        this.f10532c = null;
        b();
        n(0);
    }

    public void m(C0396c c0396c) {
        if (N0.G.c(this.f10533d, c0396c)) {
            return;
        }
        this.f10533d = c0396c;
        int iE = e(c0396c);
        this.f10535f = iE;
        boolean z4 = true;
        if (iE != 1 && iE != 0) {
            z4 = false;
        }
        C0574a.b(z4, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z4, int i5) {
        if (!o(i5)) {
            b();
            n(0);
            return 1;
        }
        if (z4) {
            return j();
        }
        int i6 = this.f10534e;
        if (i6 != 1) {
            return i6 != 3 ? 1 : 0;
        }
        return -1;
    }
}
