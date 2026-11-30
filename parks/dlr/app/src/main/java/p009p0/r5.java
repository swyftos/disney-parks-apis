package p009p0;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import h2.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x3.b;
import x3.c;
import x3.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lp0/r5;", "Lx2/d0;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "", "Lh2/g;", "placements", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "a", "Lkotlin/jvm/functions/Function0;", "b", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,749:1\n231#2,2:750\n35#2,5:752\n233#2:757\n304#2,2:758\n71#2,3:760\n75#2:769\n306#2:770\n231#2,2:771\n35#2,5:773\n233#2:778\n35#2,5:779\n35#2,5:784\n57#3:763\n62#3:764\n26#4:765\n32#5:766\n80#6:767\n1#7:768\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n*L\n490#1:750,2\n490#1:752,5\n490#1:757\n492#1:758,2\n492#1:760,3\n492#1:769\n492#1:770\n509#1:771,2\n509#1:773,5\n509#1:778\n518#1:779,5\n520#1:784,5\n499#1:763\n500#1:764\n503#1:765\n503#1:766\n503#1:767\n492#1:768\n*E\n"})
final class r5 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Boolean> shouldMeasureLinks;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<List<g>> placements;

    /* JADX WARN: Multi-variable type inference failed */
    public r5(@NotNull Function0<Boolean> function0, @NotNull Function0<? extends List<g>> function1) {
        this.shouldMeasureLinks = function0;
        this.placements = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(List list, List list2, v.a aVar) {
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Pair pair = (Pair) list.get(i6);
                v.a.M(aVar, (v) pair.component1(), ((n) pair.component2()).getPackedValue(), 0.0f, 2, null);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Pair pair2 = (Pair) list2.get(i7);
                v vVar = (v) pair2.component1();
                Function0 function0 = (Function0) pair2.component2();
                v.a.M(aVar, vVar, function0 != null ? ((n) function0.invoke()).getPackedValue() : n.INSTANCE.b(), 0.0f, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull m mVar, @NotNull List<? extends c0> list, long j6) {
        final ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(list.size());
        List<? extends c0> list2 = list;
        int size = list2.size();
        for (int i6 = 0; i6 < size; i6++) {
            c0 c0Var = list.get(i6);
            if (!(c0Var.getParentData() instanceof v5)) {
                arrayList2.add(c0Var);
            }
        }
        List list3 = (List) this.placements.invoke();
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size2 = list3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                g gVar = (g) list3.get(i7);
                Pair pair = gVar != null ? new Pair(((c0) arrayList2.get(i7)).u0(c.b(0, (int) Math.floor(gVar.getRight() - gVar.getLeft()), 0, (int) Math.floor(gVar.getBottom() - gVar.getTop()), 5, null)), n.c(n.d((((long) Math.round(gVar.getTop())) & 4294967295L) | (((long) Math.round(gVar.getLeft())) << 32)))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list2.size();
        for (int i8 = 0; i8 < size3; i8++) {
            c0 c0Var2 = list.get(i8);
            if (c0Var2.getParentData() instanceof v5) {
                arrayList4.add(c0Var2);
            }
        }
        final List listI = i0.I(arrayList4, this.shouldMeasureLinks);
        return m.s1(mVar, b.l(j6), b.k(j6), null, new Function1() { // from class: p0.q5
            public final Object invoke(Object obj) {
                return r5.b(arrayList, listI, (v.a) obj);
            }
        }, 4, null);
    }
}
