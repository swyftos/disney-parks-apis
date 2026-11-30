package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.k0;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lb1/p0;", "Lb1/y1;", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/h;", "elevation", "a", "(JFLandroidx/compose/runtime/Composer;I)J", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n*L\n70#1:102\n*E\n"})
final class p0 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f9527a = new p0();

    private p0() {
    }

    @Override // kotlin.y1
    public long a(long j6, float f6, Composer composer, int i6) {
        composer.v(-1687113661);
        if (d.P()) {
            d.Y(-1687113661, i6, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:67)");
        }
        Colors colorsA = s2.f9692a.a(composer, 6);
        if (h.g(f6, h.h(0)) <= 0 || colorsA.o()) {
            composer.v(-1095440862);
            composer.t();
        } else {
            composer.v(-1095579370);
            j6 = k0.h(b2.f(j6, f6, composer, i6 & 126), j6);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        composer.t();
        return j6;
    }
}
