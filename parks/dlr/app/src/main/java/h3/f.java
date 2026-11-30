package h3;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;
import x3.o;
import z2.f1;
import z2.h1;
import z2.j;
import z2.j0;
import z2.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lz2/j;", "node", "", "topLeft", "bottomRight", "Lx3/n;", "windowOffset", "screenOffset", "windowSize", "Landroidx/compose/ui/graphics/e1;", "viewToWindowMatrix", "Lh3/d;", "a", "(Lz2/j;JJJJJ[F)Lh3/d;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,529:1\n82#2:530\n159#3:531\n32#3:540\n30#4:532\n53#5,3:533\n85#5:537\n90#5:539\n80#5:541\n54#6:536\n59#6:538\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n*L\n493#1:530\n503#1:531\n511#1:540\n503#1:532\n503#1:533,3\n511#1:537\n511#1:539\n511#1:541\n511#1:536\n511#1:538\n*E\n"})
public final class f {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Nullable
    public static final d a(@NotNull j jVar, long j6, long j7, long j8, long j9, long j10, @Nullable float[] fArr) throws KotlinNothingValueException {
        f1 f1VarK = k.k(jVar, h1.a(2));
        j0 j0VarP = k.p(jVar);
        if (!j0VarP.v()) {
            return null;
        }
        if (j0VarP.w0() == f1VarK) {
            return new d(j6, j7, j8, j9, j10, fArr, jVar, null);
        }
        long jD = n.d(j6);
        long jE = h2.e.e((((long) Float.floatToRawIntBits(n.i(jD))) << 32) | (((long) Float.floatToRawIntBits(n.j(jD))) & 4294967295L));
        long jA = f1VarK.p().a();
        long jD2 = o.d(j0VarP.w0().p().b0(f1VarK, jE));
        return new d(jD2, n.d((((long) (n.i(jD2) + ((int) (jA >> 32)))) << 32) | (((long) (n.j(jD2) + ((int) (jA & 4294967295L)))) & 4294967295L)), j8, j9, j10, fArr, jVar, null);
    }
}
