package kotlin;

import androidx.compose.ui.graphics.k0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lc1/y0;", "Lc1/k2;", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/h;", "elevation", "a", "(JFLn1/m;I)J", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n*L\n70#1:102\n*E\n"})
final class y0 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y0 f10122a = new y0();

    private y0() {
    }

    @Override // kotlin.k2
    public long a(long j6, float f6, @Nullable m mVar, int i6) {
        mVar.s(-1687113661);
        if (w.P()) {
            w.Y(-1687113661, i6, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:67)");
        }
        Colors colorsA = z3.f10204a.a(mVar, 6);
        if (h.g(f6, h.h(0)) <= 0 || colorsA.o()) {
            mVar.s(-1095440862);
            mVar.q();
        } else {
            mVar.s(-1095579370);
            j6 = k0.g(n2.f(j6, f6, mVar, i6 & 126), j6);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return j6;
    }
}
