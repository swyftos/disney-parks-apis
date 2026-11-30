package eg0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import ig0.d;
import ze0.o;
import ze0.p;

/* JADX INFO: loaded from: classes8.dex */
public class b extends c<o> {
    private static final long g = p.n;
    private static final String h = c.k("BlinkCardUISettings", ComposeSessionReplayConstants.CSS.STYLE);
    private static final String i = c.k("BlinkCardUISettings", "strings");
    private static final String j = c.k("BlinkCardUISettings", "beepResource");
    private static final String k = c.k("BlinkCardUISettings", "debugImageListener");
    private static final String l = c.k("BlinkCardUISettings", "currentImageListener");
    private static final String m = c.k("BlinkCardUISettings", "highResCapture");
    private static final String n = c.k("BlinkCardUISettings", "splashResource");
    private static final String o = c.k("BlinkCardUISettings", "showOcrResultMode");
    private static final String p = c.k("BlinkCardUISettings", "showEditSCreen");
    private static final String q = c.k("BlinkCardUISettings", "editScreenConfig");
    private static final String r = c.k("BlinkCardUISettings", "editScreenStrings");
    private static final String s = c.k("BlinkCardUISettings", "editScreenTheme");
    private static final String t = c.k("BlinkCardUISettings", "glareWarningEnabled");
    private static final String u = c.k("BlinkCardUISettings", "showKeepCardVisibleDialog");
    private static final String v = c.k("BlinkCardUISettings", "showOnboardingInfo");
    private static final String w = c.k("BlinkCardUISettings", "backSideScanningTimeoutMs");
    private static final String x = c.k("BlinkCardUISettings", "showTooltipTimeIntervalMs");
    private final RecognizerBundle f;

    public b(RecognizerBundle recognizerBundle) {
        this.f = recognizerBundle;
    }

    @Override // eg0.c
    public Class<?> g() {
        return BlinkCardActivity.class;
    }

    @Override // eg0.c
    public void n(Intent intent) {
        super.n(intent);
        RecognizerBundle recognizerBundle = this.f;
        if (recognizerBundle != null) {
            recognizerBundle.h(intent);
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public o o(Activity activity, d dVar) {
        return new o(new p.a(this.f).m(a(n, ag0.a.e)).d(a(j, 0)).e(j()).b(d(m, false)).g((DebugImageListener) i(k)).f((CurrentImageListener) i(l)).j((OcrResultDisplayMode) c(o, OcrResultDisplayMode.ANIMATED_DOTS)).k(v()).h(v()).i(w()).c(b(w, g)).l(u()).a(), dVar, new w(true, d(t, true), d(u, true), d(v, true), (BlinkCardReticleOverlayStrings) i(i), a(h, 0)));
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
        recognizerBundle.f(intent);
    }
}
