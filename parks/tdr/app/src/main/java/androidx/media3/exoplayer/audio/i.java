package androidx.media3.exoplayer.audio;

import K0.C0396c;
import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements DefaultAudioSink.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f10486b;

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class a {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? d.f10425d : new d.b().e(true).g(z4).d();
        }
    }

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class b {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return d.f10425d;
            }
            return new d.b().e(true).f(G.f3052a > 32 && playbackOffloadSupport == 2).g(z4).d();
        }
    }

    public i(Context context) {
        this.f10485a = context;
    }

    private boolean b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f10486b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f10486b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f10486b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f10486b.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.d
    public d a(r rVar, C0396c c0396c) {
        C0574a.e(rVar);
        C0574a.e(c0396c);
        int i5 = G.f3052a;
        if (i5 < 29 || rVar.f1885C == -1) {
            return d.f10425d;
        }
        boolean zB = b(this.f10485a);
        int iD = y.d((String) C0574a.e(rVar.f1908n), rVar.f1904j);
        if (iD == 0 || i5 < G.J(iD)) {
            return d.f10425d;
        }
        int iL = G.L(rVar.f1884B);
        if (iL == 0) {
            return d.f10425d;
        }
        try {
            AudioFormat audioFormatK = G.K(rVar.f1885C, iL, iD);
            return i5 >= 31 ? b.a(audioFormatK, c0396c.a().f1788a, zB) : a.a(audioFormatK, c0396c.a().f1788a, zB);
        } catch (IllegalArgumentException unused) {
            return d.f10425d;
        }
    }
}
