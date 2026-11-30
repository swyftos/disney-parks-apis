package yg0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import ch0.d;
import com.microblink.blinkcard.activity.BlinkCardActivity;
import com.microblink.blinkcard.activity.edit.BlinkCardEditFieldConfiguration;
import com.microblink.blinkcard.activity.edit.BlinkCardEditStrings;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardReticleOverlayStrings;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.w;
import com.microblink.blinkcard.image.CurrentImageListener;
import com.microblink.blinkcard.image.DebugImageListener;
import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;
import tf0.o;
import tf0.p;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b extends c<o> {
    private static final long g = p.n;
    private static final String h = c.j("BlinkCardUISettings", "style");
    private static final String i = c.j("BlinkCardUISettings", "strings");
    private static final String j = c.j("BlinkCardUISettings", "beepResource");
    private static final String k = c.j("BlinkCardUISettings", "debugImageListener");
    private static final String l = c.j("BlinkCardUISettings", "currentImageListener");
    private static final String m = c.j("BlinkCardUISettings", "highResCapture");
    private static final String n = c.j("BlinkCardUISettings", "splashResource");
    private static final String o = c.j("BlinkCardUISettings", "showOcrResultMode");
    private static final String p = c.j("BlinkCardUISettings", "showEditSCreen");
    private static final String q = c.j("BlinkCardUISettings", "editScreenConfig");
    private static final String r = c.j("BlinkCardUISettings", "editScreenStrings");
    private static final String s = c.j("BlinkCardUISettings", "editScreenTheme");
    private static final String t = c.j("BlinkCardUISettings", "glareWarningEnabled");
    private static final String u = c.j("BlinkCardUISettings", "showKeepCardVisibleDialog");
    private static final String v = c.j("BlinkCardUISettings", "showOnboardingInfo");
    private static final String w = c.j("BlinkCardUISettings", "backSideScanningTimeoutMs");
    private static final String x = c.j("BlinkCardUISettings", "showTooltipTimeIntervalMs");
    private final RecognizerBundle f;

    public b(RecognizerBundle recognizerBundle) {
        this.f = recognizerBundle;
    }

    @Override // yg0.c
    public Class<?> g() {
        return BlinkCardActivity.class;
    }

    @Override // yg0.c
    public void n(Intent intent) {
        super.n(intent);
        RecognizerBundle recognizerBundle = this.f;
        if (recognizerBundle != null) {
            recognizerBundle.i(intent);
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public o o(Activity activity, d dVar) {
        return new o(new p.a(this.f).m(a(n, ug0.a.e)).d(a(j, 0)).e(k()).b(d(m, false)).g((DebugImageListener) i(k)).f((CurrentImageListener) i(l)).j((OcrResultDisplayMode) c(o, OcrResultDisplayMode.ANIMATED_DOTS)).k(v()).h(v()).i(w()).c(b(w, g)).l(u()).a(), dVar, new w(true, d(t, true), d(u, true), d(v, true), (BlinkCardReticleOverlayStrings) i(i), a(h, 0)));
    }

    public BlinkCardEditFieldConfiguration q() {
        return (BlinkCardEditFieldConfiguration) c(q, new BlinkCardEditFieldConfiguration());
    }

    public BlinkCardEditStrings r(Context context) {
        return (BlinkCardEditStrings) c(r, BlinkCardEditStrings.a(context));
    }

    public int s() {
        return a(s, 0);
    }

    public RecognizerBundle t() {
        return this.f;
    }

    public long u() {
        return b(x, p.o);
    }

    public boolean v() {
        return d(p, false);
    }

    protected boolean w() {
        return false;
    }

    public void x(int i2) {
        l(h, i2);
    }

    public void y(boolean z) {
        m(u, z);
    }

    public void z(boolean z) {
        m(v, z);
    }

    public b(Intent intent) {
        super(intent);
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        this.f = recognizerBundle;
        recognizerBundle.g(intent);
    }
}
