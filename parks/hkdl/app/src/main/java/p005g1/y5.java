package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import j1.q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lg1/y5;", "", "<init>", "()V", "Lu3/h;", "b", "F", "()F", "Thickness", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/runtime/Composer;I)J", "color", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y5 f15450a = new y5();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Thickness = q.f18042a.b();

    private y5() {
    }

    @JvmName(name = "getColor")
    public final long a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(77461041, i6, -1, "androidx.compose.material3.DividerDefaults.<get-color> (Divider.kt:116)");
        }
        long jN = d2.n(q.f18042a.a(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    public final float b() {
        return Thickness;
    }
}
