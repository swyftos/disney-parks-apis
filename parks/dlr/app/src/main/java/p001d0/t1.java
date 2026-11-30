package p001d0;

import a0.a0;
import b2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import p010z.y;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ld0/t1;", "", "<init>", "()V", "Ld0/w0;", "a", "(Ln1/m;I)Ld0/w0;", "Lx3/t;", "layoutDirection", "Ld0/j1;", "orientation", "", "reverseScrolling", "b", "(Lx3/t;Ld0/j1;Z)Z", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1070:1\n1282#2,6:1071\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n*L\n549#1:1071,6\n*E\n"})
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t1 f10934a = new t1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10935b = 0;

    private t1() {
    }

    @NotNull
    public final w0 a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1107739818, i6, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:546)");
        }
        a0 a0VarB = y.b(mVar, 0);
        boolean zChanged = mVar.changed(a0VarB);
        Object objN = mVar.N();
        if (zChanged || objN == m.INSTANCE.a()) {
            k kVar = null;
            objN = new a0(a0VarB, kVar, 2, kVar);
            mVar.G(objN);
        }
        a0 a0Var = (a0) objN;
        if (w.P()) {
            w.X();
        }
        return a0Var;
    }

    public final boolean b(@NotNull t layoutDirection, @NotNull j1 orientation, boolean reverseScrolling) {
        return (layoutDirection != t.Rtl || orientation == j1.Vertical) ? !reverseScrolling : reverseScrolling;
    }
}
