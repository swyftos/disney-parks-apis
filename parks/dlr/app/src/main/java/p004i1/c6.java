package p004i1;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import m1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Li1/c6;", "", "<init>", "()V", "Lx3/h;", "b", "F", "()F", "Thickness", "Landroidx/compose/ui/graphics/i0;", "a", "(Ln1/m;I)J", "color", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c6 f12856a = new c6();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Thickness = q.f18659a.b();

    private c6() {
    }

    @JvmName(name = "getColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(77461041, i6, -1, "androidx.compose.material3.DividerDefaults.<get-color> (Divider.kt:116)");
        }
        long jN = h2.n(q.f18659a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    public final float b() {
        return Thickness;
    }
}
