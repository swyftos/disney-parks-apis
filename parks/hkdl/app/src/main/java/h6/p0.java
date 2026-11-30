package h6;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p0 implements s0.b {
    private final Context a;
    private Boolean b;

    private static final class a {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? d.d : new d.b().e(true).g(z).d();
        }
    }

    private static final class b {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return d.d;
            }
            return new d.b().e(true).f(Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2).g(z).d();
        }
    }

    public p0(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    private boolean b(Context context) {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = androidx.media3.common.audio.j.c(context).getParameters("offloadVariableRateSupported");
            this.b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.b = Boolean.FALSE;
        }
        return this.b.booleanValue();
    }

    @Override // h6.s0.b
    public d a(androidx.media3.common.a aVar, x5.c cVar) {
        com.google.common.base.p.s(aVar);
        com.google.common.base.p.s(cVar);
        int i = Build.VERSION.SDK_INT;
        if (aVar.H == -1) {
            return d.d;
        }
        boolean zB = b(this.a);
        int iF = x5.v.f((String) com.google.common.base.p.s(aVar.o), aVar.k);
        if (iF == 0 || i < z5.t0.K(iF)) {
            return d.d;
        }
        int iM = z5.t0.M(aVar.G);
        if (iM == 0) {
            return d.d;
        }
        try {
            AudioFormat audioFormatL = z5.t0.L(aVar.H, iM, iF);
            return i >= 31 ? b.a(audioFormatL, cVar.a(), zB) : a.a(audioFormatL, cVar.a(), zB);
        } catch (IllegalArgumentException unused) {
            return d.d;
        }
    }
}
