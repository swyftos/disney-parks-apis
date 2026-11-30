package p005k0;

import androidx.collection.p;
import androidx.customview.widget.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u001a\u007f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0015\u001a\u00020\u0003*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lk0/j0;", "T", "Lk0/w1;", "", "firstVisibleItemIndex", "lastVisibleItemIndex", "", "positionedItems", "Landroidx/collection/p;", "stickyItems", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "Lkotlin/Function1;", "getAndMeasure", "", "b", "(Lk0/w1;IILjava/util/List;Landroidx/collection/p;IIIILkotlin/jvm/functions/Function1;)Ljava/util/List;", "c", "(Lk0/j0;)I", "mainAxisOffset", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutStickyItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1#2:219\n366#3:220\n237#3,4:229\n242#3:240\n231#4,2:221\n35#4,5:223\n233#4:228\n360#5,7:233\n*S KotlinDebug\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n*L\n180#1:220\n189#1:229,4\n189#1:240\n186#1:221,2\n186#1:223,5\n186#1:228\n190#1:233,7\n*E\n"})
public final class z0 {
    @NotNull
    public static final <T extends j0> List<T> b(@Nullable w1 w1Var, int i6, int i7, @NotNull List<T> list, @NotNull p pVar, int i8, int i9, int i10, int i11, @NotNull Function1<? super Integer, ? extends T> function1) {
        w1 w1Var2 = w1Var;
        if (w1Var2 == null || list.isEmpty() || pVar._size == 0) {
            return CollectionsKt.emptyList();
        }
        p pVarB = w1Var2.b(i6, i7, pVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            T t5 = list.get(i12);
            if (pVar.c(t5.getIndex())) {
                arrayList2.add(t5);
            }
        }
        int[] iArr = pVarB.content;
        int i13 = pVarB._size;
        int i14 = 0;
        while (i14 < i13) {
            int i15 = iArr[i14];
            Iterator<T> it = list.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (it.next().getIndex() == i15) {
                    break;
                }
                i16++;
            }
            T tRemove = i16 == -1 ? (j0) function1.invoke(Integer.valueOf(i15)) : list.remove(i16);
            ArrayList arrayList3 = arrayList2;
            j0 j0Var = tRemove;
            int iA = w1Var2.a(arrayList3, i15, tRemove.l(), i16 == -1 ? a.INVALID_ID : c(tRemove), i8, i9, i10, i11);
            j0Var.c(true);
            j0Var.h(iA, 0, i10, i11);
            arrayList.add(j0Var);
            i14++;
            w1Var2 = w1Var;
            arrayList2 = arrayList3;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(j0 j0Var) {
        long jN = j0Var.n(0);
        return j0Var.f() ? n.j(jN) : n.i(jN);
    }
}
