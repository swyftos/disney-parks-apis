package kotlin;

import androidx.compose.foundation.k1;
import androidx.compose.ui.graphics.i0;
import f1.RippleAlpha;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008k1.b0;
import p008k1.g2;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001d"}, d2 = {"", "bounded", "Lu3/h;", "radius", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/foundation/k1;", "g", "(ZFJ)Landroidx/compose/foundation/k1;", "Lk1/g2;", "Lb1/h3;", "a", "Lk1/g2;", "f", "()Lk1/g2;", "LocalRippleConfiguration", "Lb1/l3;", "b", "Lb1/l3;", "DefaultBoundedRipple", "c", "DefaultUnboundedRipple", "Lf1/c;", "d", "Lf1/c;", "LightThemeHighContrastRippleAlpha", "e", "LightThemeLowContrastRippleAlpha", "DarkThemeRippleAlpha", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<RippleConfiguration> f9336a = b0.h(null, new Function0() { // from class: b1.j3
        public final Object invoke() {
            return k3.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l3 f9337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l3 f9338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final RippleAlpha f9339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final RippleAlpha f9340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final RippleAlpha f9341f;

    static {
        h.Companion companion = h.INSTANCE;
        float fC = companion.c();
        i0.Companion companion2 = i0.INSTANCE;
        f9337b = new l3(true, fC, companion2.i(), (DefaultConstructorMarker) null);
        f9338c = new l3(false, companion.c(), companion2.i(), (DefaultConstructorMarker) null);
        f9339d = new RippleAlpha(0.16f, 0.24f, 0.08f, 0.24f);
        f9340e = new RippleAlpha(0.08f, 0.12f, 0.04f, 0.12f);
        f9341f = new RippleAlpha(0.08f, 0.12f, 0.04f, 0.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleConfiguration b() {
        return new RippleConfiguration(0L, null, 3, null);
    }

    public static final g2<RippleConfiguration> f() {
        return f9336a;
    }

    public static final k1 g(boolean z6, float f6, long j6) {
        if (h.l(f6, h.INSTANCE.c()) && i0.r(j6, i0.INSTANCE.i())) {
            return z6 ? f9337b : f9338c;
        }
        return new l3(z6, f6, j6, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ k1 h(boolean z6, float f6, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            f6 = h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            j6 = i0.INSTANCE.i();
        }
        return g(z6, f6, j6);
    }
}
