package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.t, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/layout/t;", "Lu2/d0;", "Ly1/e;", "alignment", "", "propagateMinConstraints", "<init>", "(Ly1/e;Z)V", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ly1/e;", "b", "Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n+ 2 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,332:1\n202#2:333\n71#3,5:334\n71#3,5:339\n13474#4,3:344\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n*L\n136#1:333\n166#1:334,5\n187#1:339,5\n196#1:344,3\n*E\n"})
final /* data */ class BoxMeasurePolicy implements u2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final y1.e alignment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean propagateMinConstraints;

    public BoxMeasurePolicy(y1.e eVar, boolean z6) {
        this.alignment = eVar;
        this.propagateMinConstraints = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.layout.v vVar, u2.c0 c0Var, androidx.compose.ui.layout.m mVar, int i6, int i7, BoxMeasurePolicy boxMeasurePolicy, androidx.compose.ui.layout.v.a aVar) {
        p.j(aVar, vVar, c0Var, mVar.getLayoutDirection(), i6, i7, boxMeasurePolicy.alignment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.v[] vVarArr, List list, androidx.compose.ui.layout.m mVar, Ref.IntRef intRef, Ref.IntRef intRef2, BoxMeasurePolicy boxMeasurePolicy, androidx.compose.ui.layout.v.a aVar) {
        int length = vVarArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            androidx.compose.ui.layout.v vVar = vVarArr[i6];
            Intrinsics.checkNotNull(vVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            p.j(aVar, vVar, (u2.c0) list.get(i7), mVar.getLayoutDirection(), intRef.element, intRef2.element, boxMeasurePolicy.alignment);
            i6++;
            i7++;
        }
        return Unit.INSTANCE;
    }

    @Override // u2.d0
    public u2.e0 e(final androidx.compose.ui.layout.m mVar, final List<? extends u2.c0> list, long j6) {
        int iN;
        int iM;
        androidx.compose.ui.layout.v vVarN0;
        if (list.isEmpty()) {
            return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j6), u3.b.m(j6), null, new Function1() { // from class: androidx.compose.foundation.layout.q
                public final Object invoke(Object obj) {
                    return BoxMeasurePolicy.h((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
        long jB = this.propagateMinConstraints ? j6 : u3.b.b(j6 & (-8589934589L));
        if (list.size() == 1) {
            final u2.c0 c0Var = list.get(0);
            if (p.h(c0Var)) {
                iN = u3.b.n(j6);
                iM = u3.b.m(j6);
                vVarN0 = c0Var.n0(u3.b.INSTANCE.c(u3.b.n(j6), u3.b.m(j6)));
            } else {
                vVarN0 = c0Var.n0(jB);
                iN = Math.max(u3.b.n(j6), vVarN0.getWidth());
                iM = Math.max(u3.b.m(j6), vVarN0.getHeight());
            }
            final int i6 = iN;
            final int i7 = iM;
            final androidx.compose.ui.layout.v vVar = vVarN0;
            return androidx.compose.ui.layout.m.q1(mVar, i6, i7, null, new Function1() { // from class: androidx.compose.foundation.layout.r
                public final Object invoke(Object obj) {
                    return BoxMeasurePolicy.i(vVar, c0Var, mVar, i6, i7, this, (androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
        final androidx.compose.ui.layout.v[] vVarArr = new androidx.compose.ui.layout.v[list.size()];
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = u3.b.n(j6);
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = u3.b.m(j6);
        List<? extends u2.c0> list2 = list;
        int size = list2.size();
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            u2.c0 c0Var2 = list.get(i8);
            if (p.h(c0Var2)) {
                z6 = true;
            } else {
                androidx.compose.ui.layout.v vVarN1 = c0Var2.n0(jB);
                vVarArr[i8] = vVarN1;
                intRef.element = Math.max(intRef.element, vVarN1.getWidth());
                intRef2.element = Math.max(intRef2.element, vVarN1.getHeight());
            }
        }
        if (z6) {
            int i9 = intRef.element;
            int i10 = i9 != Integer.MAX_VALUE ? i9 : 0;
            int i11 = intRef2.element;
            long jA = u3.c.a(i10, i9, i11 != Integer.MAX_VALUE ? i11 : 0, i11);
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                u2.c0 c0Var3 = list.get(i12);
                if (p.h(c0Var3)) {
                    vVarArr[i12] = c0Var3.n0(jA);
                }
            }
        }
        return androidx.compose.ui.layout.m.q1(mVar, intRef.element, intRef2.element, null, new Function1() { // from class: androidx.compose.foundation.layout.s
            public final Object invoke(Object obj) {
                return BoxMeasurePolicy.k(vVarArr, list, mVar, intRef, intRef2, this, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) other;
        return Intrinsics.areEqual(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public int hashCode() {
        return (this.alignment.hashCode() * 31) + Boolean.hashCode(this.propagateMinConstraints);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.alignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ')';
    }
}
