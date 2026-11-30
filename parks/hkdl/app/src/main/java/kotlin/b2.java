package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.g2;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lu3/h;", "elevation", "f", "(JFLandroidx/compose/runtime/Composer;I)J", "Lk1/g2;", "Lb1/y1;", "a", "Lk1/g2;", "h", "()Lk1/g2;", "LocalElevationOverlay", "b", "g", "LocalAbsoluteElevation", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n*L\n100#1:102\n*E\n"})
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<y1> f9013a = b0.j(new Function0() { // from class: b1.z1
        public final Object invoke() {
            return b2.d();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g2<h> f9014b = b0.h(null, new Function0() { // from class: b1.a2
        public final Object invoke() {
            return b2.c();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c() {
        return h.e(h.h(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y1 d() {
        return p0.f9527a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long f(long j6, float f6, Composer composer, int i6) {
        if (d.P()) {
            d.Y(1613340891, i6, -1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:85)");
        }
        long jP = i0.p(f0.d(j6, composer, i6 & 14), ((((float) Math.log(f6 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (d.P()) {
            d.X();
        }
        return jP;
    }

    public static final g2<h> g() {
        return f9014b;
    }

    public static final g2<y1> h() {
        return f9013a;
    }
}
