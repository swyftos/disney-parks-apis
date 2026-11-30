package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u0088\u0001\u000e\u0092\u0001\u00020\t¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/k2;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", "a", "(IIII)J", "Lx3/b;", "c", "Landroidx/compose/foundation/layout/a2;", "orientation", "(JLandroidx/compose/foundation/layout/a2;)J", "value", "b", "(J)J", "f", "d", "(JIIII)J", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,699:1\n210#1:700\n213#1:701\n219#1:702\n216#1:703\n219#1:704\n210#1,10:705\n216#1,4:715\n210#1,4:719\n213#1:723\n219#1:724\n219#1:725\n213#1:726\n210#1:727\n213#1:728\n216#1:729\n219#1:730\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n248#1:700\n249#1:701\n250#1:702\n250#1:703\n251#1:704\n257#1:705,10\n259#1:715,4\n259#1:719,4\n265#1:723\n267#1:724\n273#1:725\n275#1:726\n279#1:727\n280#1:728\n281#1:729\n282#1:730\n*E\n"})
public final class k2 {
    public static long a(int i6, int i7, int i8, int i9) {
        return b(x3.c.a(i6, i7, i8, i9));
    }

    private static long b(long j6) {
        return j6;
    }

    public static long c(long j6, @NotNull a2 a2Var) {
        a2 a2Var2 = a2.Horizontal;
        return a(a2Var == a2Var2 ? x3.b.n(j6) : x3.b.m(j6), a2Var == a2Var2 ? x3.b.l(j6) : x3.b.k(j6), a2Var == a2Var2 ? x3.b.m(j6) : x3.b.n(j6), a2Var == a2Var2 ? x3.b.k(j6) : x3.b.l(j6));
    }

    public static final long d(long j6, int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, i9);
    }

    public static /* synthetic */ long e(long j6, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = x3.b.n(j6);
        }
        int i11 = i6;
        if ((i10 & 2) != 0) {
            i7 = x3.b.l(j6);
        }
        int i12 = i7;
        if ((i10 & 4) != 0) {
            i8 = x3.b.m(j6);
        }
        int i13 = i8;
        if ((i10 & 8) != 0) {
            i9 = x3.b.k(j6);
        }
        return d(j6, i11, i12, i13, i9);
    }

    public static final long f(long j6, @NotNull a2 a2Var) {
        return a2Var == a2.Horizontal ? x3.c.a(x3.b.n(j6), x3.b.l(j6), x3.b.m(j6), x3.b.k(j6)) : x3.c.a(x3.b.m(j6), x3.b.k(j6), x3.b.n(j6), x3.b.l(j6));
    }
}
