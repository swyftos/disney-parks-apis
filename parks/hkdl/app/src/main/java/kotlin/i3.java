package kotlin;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import f1.RippleAlpha;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lb1/i3;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "contentColor", "", "lightTheme", "b", "(JZ)J", "Lf1/c;", "a", "(JZ)Lf1/c;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i3 f9255a = new i3();

    private i3() {
    }

    public final RippleAlpha a(long contentColor, boolean lightTheme) {
        if (lightTheme) {
            return ((double) k0.j(contentColor)) > 0.5d ? k3.f9339d : k3.f9340e;
        }
        return k3.f9341f;
    }

    public final long b(long contentColor, boolean lightTheme) {
        return (lightTheme || ((double) k0.j(contentColor)) >= 0.5d) ? contentColor : i0.INSTANCE.j();
    }
}
