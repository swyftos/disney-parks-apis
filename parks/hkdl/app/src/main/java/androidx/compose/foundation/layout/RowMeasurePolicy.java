package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.d3, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010%Ji\u0010,\u001a\u00020\u001b2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0&2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u001f2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J7\u00104\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J)\u00109\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010:J)\u0010<\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010:J)\u0010=\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010:J)\u0010>\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010:J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u001a\u0010F\u001a\u0002022\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010HR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010I¨\u0006J"}, d2 = {"Landroidx/compose/foundation/layout/d3;", "Lu2/d0;", "Landroidx/compose/foundation/layout/y2;", "Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Ly1/e$c;", "verticalAlignment", "<init>", "(Landroidx/compose/foundation/layout/i$e;Ly1/e$c;)V", "Landroidx/compose/ui/layout/v;", "placeable", "Landroidx/compose/foundation/layout/a3;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "t", "(Landroidx/compose/ui/layout/v;Landroidx/compose/foundation/layout/a3;II)I", "k", "(Landroidx/compose/ui/layout/v;)I", "g", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "measureScope", "", "d", "(I[I[ILandroidx/compose/ui/layout/m;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "i", "([Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/m;I[III[IIII)Lu2/e0;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "a", "(IIIIZ)J", "Lu2/o;", "Lu2/n;", "height", "c", "(Lu2/o;Ljava/util/List;I)I", "width", "j", "f", "b", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/i$e;", "Ly1/e$c;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,405:1\n13474#2,3:406\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n*L\n186#1:406,3\n*E\n"})
public final /* data */ class RowMeasurePolicy implements u2.d0, y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final i.e horizontalArrangement;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final y1.e.c verticalAlignment;

    public RowMeasurePolicy(i.e eVar, y1.e.c cVar) {
        this.horizontalArrangement = eVar;
        this.verticalAlignment = cVar;
    }

    private final int t(androidx.compose.ui.layout.v placeable, RowColumnParentData parentData, int crossAxisLayoutSize, int beforeCrossAxisAlignmentLine) {
        j0 crossAxisAlignment = parentData != null ? parentData.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.a(crossAxisLayoutSize - placeable.getHeight(), u3.t.Ltr, placeable, beforeCrossAxisAlignmentLine) : this.verticalAlignment.a(0, crossAxisLayoutSize - placeable.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.ui.layout.v[] vVarArr, RowMeasurePolicy rowMeasurePolicy, int i6, int i7, int[] iArr, androidx.compose.ui.layout.v.a aVar) {
        int length = vVarArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            androidx.compose.ui.layout.v vVar = vVarArr[i8];
            Intrinsics.checkNotNull(vVar);
            androidx.compose.ui.layout.v.a.J(aVar, vVar, iArr[i9], rowMeasurePolicy.t(vVar, x2.c(vVar), i6, i7), 0.0f, 4, null);
            i8++;
            i9++;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.y2
    public long a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return b3.a(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // u2.d0
    public int b(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.a(list, i6, oVar.o1(this.horizontalArrangement.getSpacing()));
    }

    @Override // u2.d0
    public int c(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.d(list, i6, oVar.o1(this.horizontalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public void d(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, androidx.compose.ui.layout.m measureScope) {
        this.horizontalArrangement.c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
    }

    @Override // u2.d0
    public u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
        return z2.a(this, u3.b.n(j6), u3.b.m(j6), u3.b.l(j6), u3.b.k(j6), mVar.o1(this.horizontalArrangement.getSpacing()), mVar, list, new androidx.compose.ui.layout.v[list.size()], 0, list.size(), (3072 & 1024) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowMeasurePolicy)) {
            return false;
        }
        RowMeasurePolicy rowMeasurePolicy = (RowMeasurePolicy) other;
        return Intrinsics.areEqual(this.horizontalArrangement, rowMeasurePolicy.horizontalArrangement) && Intrinsics.areEqual(this.verticalAlignment, rowMeasurePolicy.verticalAlignment);
    }

    @Override // u2.d0
    public int f(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.b(list, i6, oVar.o1(this.horizontalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public int g(androidx.compose.ui.layout.v vVar) {
        return vVar.getHeight();
    }

    public int hashCode() {
        return (this.horizontalArrangement.hashCode() * 31) + this.verticalAlignment.hashCode();
    }

    @Override // androidx.compose.foundation.layout.y2
    public u2.e0 i(final androidx.compose.ui.layout.v[] placeables, androidx.compose.ui.layout.m measureScope, final int beforeCrossAxisAlignmentLine, final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        return androidx.compose.ui.layout.m.q1(measureScope, mainAxisLayoutSize, crossAxisLayoutSize, null, new Function1() { // from class: androidx.compose.foundation.layout.c3
            public final Object invoke(Object obj) {
                return RowMeasurePolicy.u(placeables, this, crossAxisLayoutSize, beforeCrossAxisAlignmentLine, mainAxisPositions, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // u2.d0
    public int j(u2.o oVar, List<? extends u2.n> list, int i6) {
        return u1.f3619a.c(list, i6, oVar.o1(this.horizontalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.y2
    public int k(androidx.compose.ui.layout.v vVar) {
        return vVar.getWidth();
    }

    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.horizontalArrangement + ", verticalAlignment=" + this.verticalAlignment + ')';
    }
}
