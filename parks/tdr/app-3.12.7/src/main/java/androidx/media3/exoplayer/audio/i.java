package androidx.media3.exoplayer.audio;

import J0.C0884c;
import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements DefaultAudioSink.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f19838b;

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class a {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? d.f19777d : new d.b().e(true).g(z10).d();
        }
    }

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class b {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return d.f19777d;
            }
            return new d.b().e(true).f(G.f7399a > 32 && playbackOffloadSupport == 2).g(z10).d();
        }
    }

    public i(Context context) {
        this.f19837a = context;
    }

    private boolean b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f19838b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f19838b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f19838b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f19838b.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.d
    public d a(r rVar, C0884c c0884c) {
        C1466a.e(rVar);
        C1466a.e(c0884c);
        int i10 = G.f7399a;
        if (i10 < 29 || rVar.f3440C == -1) {
            return d.f19777d;
        }
        boolean zB = b(this.f19837a);
        int iD = y.d((String) C1466a.e(rVar.f3463n), rVar.f3459j);
        if (iD == 0 || i10 < G.J(iD)) {
            return d.f19777d;
        }
        int iL = G.L(rVar.f3439B);
        if (iL == 0) {
            return d.f19777d;
        }
        try {
            AudioFormat audioFormatK = G.K(rVar.f3440C, iL, iD);
            return i10 >= 31 ? b.a(audioFormatK, c0884c.a().f3343a, zB) : a.a(audioFormatK, c0884c.a().f3343a, zB);
        } catch (IllegalArgumentException unused) {
            return d.f19777d;
        }
    }
}
