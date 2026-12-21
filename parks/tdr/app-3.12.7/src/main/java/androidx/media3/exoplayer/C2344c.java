package androidx.media3.exoplayer;

import J0.C0884c;
import M0.C1466a;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2344c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f19882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f19883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f19884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0884c f19885d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19887f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f19889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19890i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f19888g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19886e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$a */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f19891a;

        public a(Handler handler) {
            this.f19891a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f19891a.post(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    C2344c.this.h(i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void G(float f10);

        void H(int i10);
    }

    public C2344c(Context context, Handler handler, b bVar) {
        this.f19882a = (AudioManager) C1466a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f19884c = bVar;
        this.f19883b = new a(handler);
    }

    private void a() {
        this.f19882a.abandonAudioFocus(this.f19883b);
    }

    private void b() {
        int i10 = this.f19886e;
        if (i10 == 1 || i10 == 0) {
            return;
        }
        if (M0.G.f7399a >= 26) {
            c();
        } else {
            a();
        }
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f19889h;
        if (audioFocusRequest != null) {
            this.f19882a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(C0884c c0884c) {
        if (c0884c == null) {
            return 0;
        }
        switch (c0884c.f3339c) {
            case 0:
                M0.m.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (c0884c.f3337a == 1) {
                    return 2;
                }
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                M0.m.h("AudioFocusManager", "Unidentified audio usage: " + c0884c.f3339c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void f(int i10) {
        b bVar = this.f19884c;
        if (bVar != null) {
            bVar.H(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !q()) {
                n(4);
                return;
            } else {
                f(0);
                n(3);
                return;
            }
        }
        if (i10 == -1) {
            f(-1);
            b();
            n(1);
        } else if (i10 == 1) {
            n(2);
            f(1);
        } else {
            M0.m.h("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int j() {
        if (this.f19886e == 2) {
            return 1;
        }
        if ((M0.G.f7399a >= 26 ? l() : k()) == 1) {
            n(2);
            return 1;
        }
        n(1);
        return -1;
    }

    private int k() {
        return this.f19882a.requestAudioFocus(this.f19883b, M0.G.j0(((C0884c) C1466a.e(this.f19885d)).f3339c), this.f19887f);
    }

    private int l() {
        AudioFocusRequest audioFocusRequest = this.f19889h;
        if (audioFocusRequest == null || this.f19890i) {
            this.f19889h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f19887f) : new AudioFocusRequest.Builder(this.f19889h)).setAudioAttributes(((C0884c) C1466a.e(this.f19885d)).a().f3343a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f19883b).build();
            this.f19890i = false;
        }
        return this.f19882a.requestAudioFocus(this.f19889h);
    }

    private void n(int i10) {
        if (this.f19886e == i10) {
            return;
        }
        this.f19886e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f19888g == f10) {
            return;
        }
        this.f19888g = f10;
        b bVar = this.f19884c;
        if (bVar != null) {
            bVar.G(f10);
        }
    }

    private boolean o(int i10) {
        return i10 != 1 && this.f19887f == 1;
    }

    private boolean q() {
        C0884c c0884c = this.f19885d;
        return c0884c != null && c0884c.f3337a == 1;
    }

    public float g() {
        return this.f19888g;
    }

    public void i() {
        this.f19884c = null;
        b();
        n(0);
    }

    public void m(C0884c c0884c) {
        if (M0.G.c(this.f19885d, c0884c)) {
            return;
        }
        this.f19885d = c0884c;
        int iE = e(c0884c);
        this.f19887f = iE;
        boolean z10 = true;
        if (iE != 1 && iE != 0) {
            z10 = false;
        }
        C1466a.b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z10, int i10) {
        if (!o(i10)) {
            b();
            n(0);
            return 1;
        }
        if (z10) {
            return j();
        }
        int i11 = this.f19886e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}
