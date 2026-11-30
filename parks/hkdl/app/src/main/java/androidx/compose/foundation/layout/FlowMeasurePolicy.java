package androidx.compose.foundation.layout;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.h1, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\"J/\u0010%\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\"J/\u0010&\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\"JK\u0010)\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-JK\u0010/\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b/\u0010*J\u0019\u00101\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b3\u00102J\u0019\u00104\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b4\u00102J\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010NR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Landroidx/compose/foundation/layout/h1;", "Lu2/i0;", "Landroidx/compose/foundation/layout/e1;", "", "isHorizontal", "Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Lu3/h;", "mainAxisSpacing", "Landroidx/compose/foundation/layout/j0;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "maxItemsInMainAxis", "maxLines", "Landroidx/compose/foundation/layout/b1;", "overflow", "<init>", "(ZLandroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;FLandroidx/compose/foundation/layout/j0;FIILandroidx/compose/foundation/layout/b1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "Lu2/o;", "Lu2/n;", "height", "c", "(Lu2/o;Ljava/util/List;I)I", "width", "j", "b", "f", "crossAxisAvailable", "crossAxisSpacing", "A", "(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/b1;)I", "arrangementSpacing", "v", "(Ljava/util/List;II)I", "mainAxisAvailable", "u", "size", "w", "(Lu2/n;I)I", "z", "B", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "h", "()Z", "Landroidx/compose/foundation/layout/i$e;", "r", "()Landroidx/compose/foundation/layout/i$e;", "Landroidx/compose/foundation/layout/i$m;", "o", "()Landroidx/compose/foundation/layout/i$m;", "d", "F", "Landroidx/compose/foundation/layout/j0;", "l", "()Landroidx/compose/foundation/layout/j0;", "g", "I", "i", "Landroidx/compose/foundation/layout/b1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n+ 2 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1585:1\n967#2,33:1586\n1000#2,40:1620\n932#2,4:1660\n936#2,11:1667\n947#2:1679\n1085#2,111:1680\n1#3:1619\n71#4,3:1664\n75#4:1678\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n*L\n868#1:1586,33\n868#1:1620,40\n885#1:1660,4\n885#1:1667,11\n885#1:1679\n902#1:1680,111\n868#1:1619\n885#1:1664,3\n885#1:1678\n*E\n"})
final /* data */ class FlowMeasurePolicy implements u2.i0, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isHorizontal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final i.e horizontalArrangement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final i.m verticalArrangement;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final float mainAxisSpacing;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final j0 crossAxisAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final float crossAxisArrangementSpacing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxLines;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final FlowLayoutOverflowState overflow;

    public /* synthetic */ FlowMeasurePolicy(boolean z6, i.e eVar, i.m mVar, float f6, j0 j0Var, float f7, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, eVar, mVar, f6, j0Var, f7, i6, i7, flowLayoutOverflowState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int A(List<? extends u2.n> measurables, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) throws NoWhenBranchMatchedException {
        int i6 = maxItemsInMainAxis;
        int i7 = maxLines;
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int[] iArr = new int[size];
        int size2 = measurables.size();
        int[] iArr2 = new int[size2];
        int size3 = measurables.size();
        for (int i8 = 0; i8 < size3; i8++) {
            u2.n nVar = measurables.get(i8);
            int iB = B(nVar, crossAxisAvailable);
            iArr[i8] = iB;
            iArr2[i8] = z(nVar, iB);
        }
        int i9 = Integer.MAX_VALUE;
        if (i7 != Integer.MAX_VALUE && i6 != Integer.MAX_VALUE) {
            i9 = i6 * i7;
        }
        int i10 = 1;
        int iMin = Math.min(i9 - (((i9 >= measurables.size() || !(overflow.getType() == y0.a.ExpandIndicator || overflow.getType() == y0.a.ExpandOrCollapseIndicator)) && (i9 < measurables.size() || i7 < overflow.getMinLinesToShowCollapse() || overflow.getType() != y0.a.ExpandOrCollapseIndicator)) ? 0 : 1), measurables.size());
        int iSum = ArraysKt.sum(iArr) + ((measurables.size() - 1) * mainAxisSpacing);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iE = iArr2[0];
        int lastIndex = ArraysKt.getLastIndex(iArr2);
        if (1 <= lastIndex) {
            int i11 = 1;
            while (true) {
                int i12 = iArr2[i11];
                if (iE < i12) {
                    iE = i12;
                }
                if (i11 == lastIndex) {
                    break;
                }
                i11++;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i13 = iArr[0];
        int lastIndex2 = ArraysKt.getLastIndex(iArr);
        if (1 <= lastIndex2) {
            while (true) {
                int i14 = iArr[i10];
                if (i13 < i14) {
                    i13 = i14;
                }
                if (i10 == lastIndex2) {
                    break;
                }
                i10++;
            }
        }
        int i15 = i13;
        int i16 = iSum;
        while (i15 <= i16 && iE != crossAxisAvailable) {
            int i17 = (i15 + i16) / 2;
            long jO = x0.o(measurables, iArr, iArr2, i17, mainAxisSpacing, crossAxisSpacing, i6, i7, overflow);
            iE = androidx.collection.o.e(jO);
            int iF = androidx.collection.o.f(jO);
            if (iE > crossAxisAvailable || iF < iMin) {
                i15 = i17 + 1;
                if (i15 > i16) {
                    return i15;
                }
            } else {
                if (iE >= crossAxisAvailable) {
                    return i17;
                }
                i16 = i17 - 1;
            }
            i6 = maxItemsInMainAxis;
            i7 = maxLines;
            iSum = i17;
        }
        return iSum;
    }

    public final int B(u2.n nVar, int i6) {
        return getIsHorizontal() ? nVar.k0(i6) : nVar.a0(i6);
    }

    @Override // u2.i0
    public int b(u2.o oVar, List<? extends List<? extends u2.n>> list, int i6) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.getOrNull(list, 1);
        u2.n nVar = list2 != null ? (u2.n) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(list, 2);
        flowLayoutOverflowState.k(nVar, list3 != null ? (u2.n) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), u3.c.b(0, i6, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends u2.n> listEmptyList = (List) CollectionsKt.firstOrNull(list);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return u(listEmptyList, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends u2.n> listEmptyList2 = (List) CollectionsKt.firstOrNull(list);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return v(listEmptyList2, i6, oVar.o1(this.mainAxisSpacing));
    }

    @Override // u2.i0
    public int c(u2.o oVar, List<? extends List<? extends u2.n>> list, int i6) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.getOrNull(list, 1);
        u2.n nVar = list2 != null ? (u2.n) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(list, 2);
        flowLayoutOverflowState.k(nVar, list3 != null ? (u2.n) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), u3.c.b(0, 0, 0, i6, 7, null));
        if (getIsHorizontal()) {
            List<? extends u2.n> listEmptyList = (List) CollectionsKt.firstOrNull(list);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return A(listEmptyList, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends u2.n> listEmptyList2 = (List) CollectionsKt.firstOrNull(list);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return u(listEmptyList2, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // u2.i0
    public u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends List<? extends u2.c0>> list, long j6) {
        if (this.maxLines == 0 || this.maxItemsInMainAxis == 0 || list.isEmpty() || (u3.b.k(j6) == 0 && this.overflow.getType() != y0.a.Visible)) {
            return androidx.compose.ui.layout.m.q1(mVar, 0, 0, null, new Function1() { // from class: androidx.compose.foundation.layout.f1
                public final Object invoke(Object obj) {
                    return FlowMeasurePolicy.x((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
        List list2 = (List) CollectionsKt.first(list);
        if (list2.isEmpty()) {
            return androidx.compose.ui.layout.m.q1(mVar, 0, 0, null, new Function1() { // from class: androidx.compose.foundation.layout.g1
                public final Object invoke(Object obj) {
                    return FlowMeasurePolicy.y((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
        List list3 = (List) CollectionsKt.getOrNull(list, 1);
        u2.c0 c0Var = list3 != null ? (u2.c0) CollectionsKt.firstOrNull(list3) : null;
        List list4 = (List) CollectionsKt.getOrNull(list, 2);
        u2.c0 c0Var2 = list4 != null ? (u2.c0) CollectionsKt.firstOrNull(list4) : null;
        this.overflow.h(list2.size());
        this.overflow.j(this, c0Var, c0Var2, j6);
        return x0.k(mVar, this, list2.iterator(), this.mainAxisSpacing, this.crossAxisArrangementSpacing, j2.c(j6, getIsHorizontal() ? z1.Horizontal : z1.Vertical), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) other;
        return this.isHorizontal == flowMeasurePolicy.isHorizontal && Intrinsics.areEqual(this.horizontalArrangement, flowMeasurePolicy.horizontalArrangement) && Intrinsics.areEqual(this.verticalArrangement, flowMeasurePolicy.verticalArrangement) && u3.h.l(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && Intrinsics.areEqual(this.crossAxisAlignment, flowMeasurePolicy.crossAxisAlignment) && u3.h.l(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && this.maxItemsInMainAxis == flowMeasurePolicy.maxItemsInMainAxis && this.maxLines == flowMeasurePolicy.maxLines && Intrinsics.areEqual(this.overflow, flowMeasurePolicy.overflow);
    }

    @Override // u2.i0
    public int f(u2.o oVar, List<? extends List<? extends u2.n>> list, int i6) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.getOrNull(list, 1);
        u2.n nVar = list2 != null ? (u2.n) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(list, 2);
        flowLayoutOverflowState.k(nVar, list3 != null ? (u2.n) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), u3.c.b(0, 0, 0, i6, 7, null));
        if (getIsHorizontal()) {
            List<? extends u2.n> listEmptyList = (List) CollectionsKt.firstOrNull(list);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return v(listEmptyList, i6, oVar.o1(this.mainAxisSpacing));
        }
        List<? extends u2.n> listEmptyList2 = (List) CollectionsKt.firstOrNull(list);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return u(listEmptyList2, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.foundation.layout.e1
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsHorizontal() {
        return this.isHorizontal;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isHorizontal) * 31) + this.horizontalArrangement.hashCode()) * 31) + this.verticalArrangement.hashCode()) * 31) + u3.h.m(this.mainAxisSpacing)) * 31) + this.crossAxisAlignment.hashCode()) * 31) + u3.h.m(this.crossAxisArrangementSpacing)) * 31) + Integer.hashCode(this.maxItemsInMainAxis)) * 31) + Integer.hashCode(this.maxLines)) * 31) + this.overflow.hashCode();
    }

    @Override // u2.i0
    public int j(u2.o oVar, List<? extends List<? extends u2.n>> list, int i6) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.getOrNull(list, 1);
        u2.n nVar = list2 != null ? (u2.n) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(list, 2);
        flowLayoutOverflowState.k(nVar, list3 != null ? (u2.n) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), u3.c.b(0, i6, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends u2.n> listEmptyList = (List) CollectionsKt.firstOrNull(list);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return u(listEmptyList, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends u2.n> listEmptyList2 = (List) CollectionsKt.firstOrNull(list);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return A(listEmptyList2, i6, oVar.o1(this.mainAxisSpacing), oVar.o1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.foundation.layout.e1
    /* JADX INFO: renamed from: l, reason: from getter */
    public j0 getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    @Override // androidx.compose.foundation.layout.e1
    /* JADX INFO: renamed from: o, reason: from getter */
    public i.m getVerticalArrangement() {
        return this.verticalArrangement;
    }

    @Override // androidx.compose.foundation.layout.e1
    /* JADX INFO: renamed from: r, reason: from getter */
    public i.e getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.isHorizontal + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + ((Object) u3.h.n(this.mainAxisSpacing)) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + ((Object) u3.h.n(this.crossAxisArrangementSpacing)) + ", maxItemsInMainAxis=" + this.maxItemsInMainAxis + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ')';
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int u(List<? extends u2.n> measurables, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) throws NoWhenBranchMatchedException {
        long jB;
        int i6 = 0;
        if (measurables.isEmpty()) {
            jB = androidx.collection.o.b(0, 0);
        } else {
            q0 q0Var = new q0(maxItemsInMainAxis, overflow, j2.a(0, mainAxisAvailable, 0, Integer.MAX_VALUE), maxLines, mainAxisSpacing, crossAxisSpacing, null);
            u2.n nVar = (u2.n) CollectionsKt.getOrNull(measurables, 0);
            int iZ = nVar != null ? z(nVar, mainAxisAvailable) : 0;
            int iB = nVar != null ? B(nVar, iZ) : 0;
            int i7 = 0;
            if (q0Var.b(measurables.size() > 1, 0, androidx.collection.o.b(mainAxisAvailable, Integer.MAX_VALUE), nVar == null ? null : androidx.collection.o.a(androidx.collection.o.b(iB, iZ)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
                androidx.collection.o oVarD = overflow.d(nVar != null, 0, 0);
                jB = androidx.collection.o.b(oVarD != null ? androidx.collection.o.f(oVarD.getPackedValue()) : 0, 0);
            } else {
                int size = measurables.size();
                int i8 = mainAxisAvailable;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i9 < size) {
                    int i14 = i8 - iB;
                    int i15 = i9 + 1;
                    int iMax = Math.max(i13, iZ);
                    u2.n nVar2 = (u2.n) CollectionsKt.getOrNull(measurables, i15);
                    int iZ2 = nVar2 != null ? z(nVar2, mainAxisAvailable) : i6;
                    int iB2 = nVar2 != null ? B(nVar2, iZ2) + mainAxisSpacing : i6;
                    boolean z6 = i9 + 2 < measurables.size();
                    int i16 = i15 - i11;
                    int i17 = i12;
                    int i18 = iB2;
                    int i19 = iZ2;
                    q0.b bVarB = q0Var.b(z6, i16, androidx.collection.o.b(i14, Integer.MAX_VALUE), nVar2 == null ? null : androidx.collection.o.a(androidx.collection.o.b(iB2, iZ2)), i17, i7, iMax, false, false);
                    if (bVarB.getIsLastItemInLine()) {
                        int iF = i7 + iMax + crossAxisSpacing;
                        q0.a aVarA = q0Var.a(bVarB, nVar2 != null, i17, iF, i14, i16);
                        int i20 = i18 - mainAxisSpacing;
                        i12 = i17 + 1;
                        if (bVarB.getIsLastItemInContainer()) {
                            if (aVarA != null) {
                                long ellipsisSize = aVarA.getEllipsisSize();
                                if (!aVarA.getPlaceEllipsisOnLastContentLine()) {
                                    iF += androidx.collection.o.f(ellipsisSize) + crossAxisSpacing;
                                }
                            }
                            i7 = iF;
                            i10 = i15;
                            break;
                        }
                        i7 = iF;
                        iB = i20;
                        i11 = i15;
                        i13 = 0;
                        i8 = mainAxisAvailable;
                    } else {
                        i8 = i14;
                        i12 = i17;
                        i13 = iMax;
                        iB = i18;
                    }
                    iZ = i19;
                    i9 = i15;
                    i10 = i9;
                    i6 = 0;
                }
                jB = androidx.collection.o.b(i7 - crossAxisSpacing, i10);
            }
        }
        return androidx.collection.o.e(jB);
    }

    public final int v(List<? extends u2.n> measurables, int height, int arrangementSpacing) {
        int i6 = this.maxItemsInMainAxis;
        int size = measurables.size();
        int i7 = 0;
        int iMax = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < size) {
            int iW = w(measurables.get(i7), height) + arrangementSpacing;
            int i10 = i7 + 1;
            if (i10 - i8 == i6 || i10 == measurables.size()) {
                iMax = Math.max(iMax, (i9 + iW) - arrangementSpacing);
                i9 = 0;
                i8 = i7;
            } else {
                i9 += iW;
            }
            i7 = i10;
        }
        return iMax;
    }

    public final int w(u2.n nVar, int i6) {
        return getIsHorizontal() ? nVar.m0(i6) : nVar.S(i6);
    }

    public final int z(u2.n nVar, int i6) {
        return getIsHorizontal() ? nVar.a0(i6) : nVar.k0(i6);
    }

    private FlowMeasurePolicy(boolean z6, i.e eVar, i.m mVar, float f6, j0 j0Var, float f7, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState) {
        this.isHorizontal = z6;
        this.horizontalArrangement = eVar;
        this.verticalArrangement = mVar;
        this.mainAxisSpacing = f6;
        this.crossAxisAlignment = j0Var;
        this.crossAxisArrangementSpacing = f7;
        this.maxItemsInMainAxis = i6;
        this.maxLines = i7;
        this.overflow = flowLayoutOverflowState;
    }
}
