package p002c0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p010y.y;
import u3.t;
import y1.k;
import z.a0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lc0/s1;", "", "<init>", "()V", "Lc0/w0;", "a", "(Landroidx/compose/runtime/Composer;I)Lc0/w0;", "Lu3/t;", "layoutDirection", "Lc0/j1;", "orientation", "", "reverseScrolling", "b", "(Lu3/t;Lc0/j1;Z)Z", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1070:1\n1282#2,6:1071\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n*L\n549#1:1071,6\n*E\n"})
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s1 f10432a = new s1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10433b = 0;

    private s1() {
    }

    public final w0 a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1107739818, i6, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:546)");
        }
        a0 a0VarB = y.b(composer, 0);
        boolean zChanged = composer.changed(a0VarB);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            k kVar = null;
            objO = new a0(a0VarB, kVar, 2, kVar);
            composer.I(objO);
        }
        a0 a0Var = (a0) objO;
        if (d.P()) {
            d.X();
        }
        return a0Var;
    }

    public final boolean b(t layoutDirection, j1 orientation, boolean reverseScrolling) {
        return (layoutDirection != t.Rtl || orientation == j1.Vertical) ? !reverseScrolling : reverseScrolling;
    }
}
