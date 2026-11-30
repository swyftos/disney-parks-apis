package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.d0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJi\u0010'\u001a\u00020&2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(J7\u00100\u001a\u00020/2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J)\u00106\u001a\u00020&*\u00020\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00105\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010<J)\u0010?\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010<J)\u0010@\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b@\u0010<J\u0010\u0010B\u001a\u00020AHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010H\u001a\u00020-2\b\u0010G\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010JR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010K¨\u0006L"}, d2 = {"Landroidx/compose/foundation/layout/d0;", "Lu2/d0;", "Landroidx/compose/foundation/layout/y2;", "Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Ly1/e$b;", "horizontalAlignment", "<init>", "(Landroidx/compose/foundation/layout/i$m;Ly1/e$b;)V", "Landroidx/compose/ui/layout/v;", "placeable", "Landroidx/compose/foundation/layout/a3;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "Lu3/t;", "layoutDirection", "t", "(Landroidx/compose/ui/layout/v;Landroidx/compose/foundation/layout/a3;IILu3/t;)I", "k", "(Landroidx/compose/ui/layout/v;)I", "g", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "Landroidx/compose/ui/layout/m;", "measureScope", "", "d", "(I[I[ILandroidx/compose/ui/layout/m;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Lu2/e0;", "i", "([Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/m;I[III[IIII)Lu2/e0;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Lu3/b;", "a", "(IIIIZ)J", "", "Lu2/c0;", "measurables", "constraints", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "Lu2/o;", "Lu2/n;", "height", "c", "(Lu2/o;Ljava/util/List;I)I", "width", "j", "f", "b", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/i$m;", "Ly1/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,382:1\n13474#2,3:383\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy\n*L\n154#1:383,3\n*E\n"})
public final /* data */ class ColumnMeasurePolicy implements u2.d0, y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final i.m verticalArrangement;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final y1.e.b horizontalAlignment;

    public ColumnMeasurePolicy(i.m mVar, y1.e.b bVar) {
        this.verticalArrangement = mVar;
        this.horizontalAlignment = bVar;
    }

    private final int t(androidx.compose.ui.layout.v placeable, RowColumnParentData parentData, int crossAxisLayoutSize, int beforeCrossAxisAlignmentLine, u3.t layoutDirection) {
        j0 crossAxisAlignment = parentData != null ? parentData.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.a(crossAxisLayoutSize - placeable.getWidth(), layoutDirection, placeable, beforeCrossAxisAlignmentLine) : this.horizontalAlignment.a(0, crossAxisLayoutSize - placeable.getWidth(), layoutDirection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.ui.layout.v[] vVarArr, ColumnMeasurePolicy columnMeasurePolicy, int i6, int i7, androidx.compose.ui.layout.m mVar, int[] iArr, androidx.compose.ui.layout.v.a aVar) {
        int length = vVarArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            androidx.compose.ui.layout.v vVar = vVarArr[i8];
            Intrinsics.checkNotNull(vVar);
            androidx.compose.ui.layout.v.a.J(aVar, vVar, columnMeasurePolicy.t(vVar, x2.c(vVar), i6, i7, mVar.getLayoutDirection()), iArr[i9], 0.0f, 4, null);
            i8++;
            i9++;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.y2
    public long a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return b0.b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // u2.d0
    public int b(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.e(list, i6, oVar.o1(this.verticalArrangement.getSpacing()));
    }

    @Override // u2.d0
    public int c(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.h(list, i6, oVar.o1(this.verticalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public void d(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, androidx.compose.ui.layout.m measureScope) {
        this.verticalArrangement.b(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
    }

    @Override // u2.d0
    public u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
        return z2.a(this, u3.b.m(j6), u3.b.n(j6), u3.b.k(j6), u3.b.l(j6), mVar.o1(this.verticalArrangement.getSpacing()), mVar, list, new androidx.compose.ui.layout.v[list.size()], 0, list.size(), (3072 & 1024) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColumnMeasurePolicy)) {
            return false;
        }
        ColumnMeasurePolicy columnMeasurePolicy = (ColumnMeasurePolicy) other;
        return Intrinsics.areEqual(this.verticalArrangement, columnMeasurePolicy.verticalArrangement) && Intrinsics.areEqual(this.horizontalAlignment, columnMeasurePolicy.horizontalAlignment);
    }

    @Override // u2.d0
    public int f(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.f(list, i6, oVar.o1(this.verticalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public int g(androidx.compose.ui.layout.v vVar) {
        return vVar.getWidth();
    }

    public int hashCode() {
        return (this.verticalArrangement.hashCode() * 31) + this.horizontalAlignment.hashCode();
    }

    @Override // androidx.compose.foundation.layout.y2
    public u2.e0 i(final androidx.compose.ui.layout.v[] placeables, final androidx.compose.ui.layout.m measureScope, final int beforeCrossAxisAlignmentLine, final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        return androidx.compose.ui.layout.m.q1(measureScope, crossAxisLayoutSize, mainAxisLayoutSize, null, new Function1() { // from class: androidx.compose.foundation.layout.c0
            public final Object invoke(Object obj) {
                return ColumnMeasurePolicy.u(placeables, this, crossAxisLayoutSize, beforeCrossAxisAlignmentLine, measureScope, mainAxisPositions, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // u2.d0
    public int j(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.g(list, i6, oVar.o1(this.verticalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public int k(androidx.compose.ui.layout.v vVar) {
        return vVar.getHeight();
    }

    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.verticalArrangement + ", horizontalAlignment=" + this.horizontalAlignment + ')';
    }
}
