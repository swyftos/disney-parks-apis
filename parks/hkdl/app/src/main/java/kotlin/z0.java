package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.a;
import u3.h;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012¨\u0006\u0019"}, d2 = {"Lb1/z0;", "", "<init>", "()V", "Lz/u2;", "", "b", "Lz/u2;", "getAnimationSpec", "()Lz/u2;", "AnimationSpec", "Lu3/h;", "c", "F", "()F", "Elevation", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "Landroidx/compose/ui/graphics/x1;", "d", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "shape", "scrimColor", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,838:1\n113#2:839\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerDefaults\n*L\n708#1:839\n*E\n"})
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f9885a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final u2<Float> AnimationSpec = new u2<>(256, 0, null, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = h.h(16);

    private z0() {
    }

    @JvmName(name = "getBackgroundColor")
    public final long a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-788676020, i6, -1, "androidx.compose.material.DrawerDefaults.<get-backgroundColor> (Drawer.kt:704)");
        }
        long jN = s2.f9692a.a(composer, 6).n();
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    public final float b() {
        return Elevation;
    }

    @JvmName(name = "getScrimColor")
    public final long c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(617225966, i6, -1, "androidx.compose.material.DrawerDefaults.<get-scrimColor> (Drawer.kt:715)");
        }
        long jP = i0.p(s2.f9692a.a(composer, 6).i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (d.P()) {
            d.X();
        }
        return jP;
    }

    @JvmName(name = "getShape")
    public final x1 d(Composer composer, int i6) {
        if (d.P()) {
            d.Y(2041803618, i6, -1, "androidx.compose.material.DrawerDefaults.<get-shape> (Drawer.kt:711)");
        }
        a large = s2.f9692a.b(composer, 6).getLarge();
        if (d.P()) {
            d.X();
        }
        return large;
    }
}
