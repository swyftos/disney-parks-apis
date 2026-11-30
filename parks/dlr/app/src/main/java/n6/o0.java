package n6;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o0 implements r0.b {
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

    public o0(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    private boolean b(Context context) {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = f6.j.c(context).getParameters("offloadVariableRateSupported");
            this.b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.b = Boolean.FALSE;
        }
        return this.b.booleanValue();
    }

    @Override // n6.r0.b
    public d a(androidx.media3.common.a aVar, e6.c cVar) {
        com.google.common.base.s.s(aVar);
        com.google.common.base.s.s(cVar);
        int i = Build.VERSION.SDK_INT;
        if (aVar.H == -1) {
            return d.d;
        }
        boolean zB = b(this.a);
        int iF = e6.v.f((String) com.google.common.base.s.s(aVar.o), aVar.k);
        if (iF == 0 || i < h6.q0.K(iF)) {
            return d.d;
        }
        int iM = h6.q0.M(aVar.G);
        if (iM == 0) {
            return d.d;
        }
        try {
            AudioFormat audioFormatL = h6.q0.L(aVar.H, iM, iF);
            return i >= 31 ? b.a(audioFormatL, cVar.a(), zB) : a.a(audioFormatL, cVar.a(), zB);
        } catch (IllegalArgumentException unused) {
            return d.d;
        }
    }
}
