package j0;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.w1;
import p008n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aü\u0002\u0010:\u001a\u0002092\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'23\u0010.\u001a/\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0-0\u001d0)2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00000)2\b\u00102\u001a\u0004\u0018\u0001012/\u00108\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050)¢\u0006\u0002\b6\u0012\u0004\u0012\u00020703H\u0000¢\u0006\u0004\b:\u0010;\u001aM\u0010@\u001a\b\u0012\u0004\u0012\u00020=0\u001d2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00102\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u001d2\b\u0010?\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0093\u0001\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001a0J2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020=0\u001d2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bK\u0010L\u001a-\u0010P\u001a\u000205\"\u0004\b\u0000\u0010M*\b\u0012\u0004\u0012\u00028\u00000J2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0004\bP\u0010Q¨\u0006R"}, d2 = {"", "itemsCount", "Lj0/w0;", "measuredLineProvider", "Lj0/u0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "", "scrollToBeConsumed", "Lx3/b;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/j$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "reverseLayout", "Lx3/d;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Lj0/t0;", "itemAnimator", "slotsPerLine", "", "pinnedItems", "isInLookaheadScope", "isLookingAhead", "Lj0/l0;", "approachLayoutInfo", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lk0/n1;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "Lkotlin/Pair;", "prefetchInfoRetriever", "itemIndex", "lineIndexProvider", "Lk0/w1;", "stickyItemsScrollBehavior", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "Lx2/e0;", "layout", "Lj0/s0;", "i", "(ILj0/w0;Lj0/u0;IIIIIIFJZLandroidx/compose/foundation/layout/j$m;Landroidx/compose/foundation/layout/j$e;ZLx3/d;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLj0/l0;Lkotlinx/coroutines/p0;Ln1/b2;Landroidx/compose/ui/graphics/v0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lk0/w1;Lkotlin/jvm/functions/Function3;)Lj0/s0;", "lastVisibleItemIndex", "Lj0/v0;", "visibleLines", "lastApproachLayoutInfo", "h", "(IILj0/w0;ZLjava/util/List;Lj0/l0;)Ljava/util/List;", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "", "f", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/j$m;Landroidx/compose/foundation/layout/j$e;ZLx3/d;)Ljava/util/List;", "T", "", "arr", "e", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,640:1\n472#1,3:660\n475#1,16:666\n492#1:683\n472#1,3:684\n475#1:690\n476#1,15:699\n492#1:715\n97#2,4:641\n97#2,4:645\n97#2,4:656\n51#2,4:739\n97#2,4:751\n109#2,5:755\n109#2,5:760\n54#3:649\n59#3:651\n54#3:716\n59#3:718\n85#4:650\n90#4:652\n85#4:717\n90#4:719\n26#5:653\n26#5:654\n26#5:655\n35#6,3:663\n39#6:682\n35#6,3:687\n103#6:691\n35#6,3:692\n39#6:697\n104#6:698\n39#6:714\n35#6,5:720\n35#6,5:725\n103#6:731\n35#6,3:732\n39#6:737\n104#6:738\n134#6,2:743\n35#6,5:745\n136#6:750\n53#6,5:765\n35#6,5:770\n35#6,5:775\n35#6,5:780\n35#6,5:785\n12574#7,2:695\n12574#7,2:735\n1#8:730\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n*L\n292#1:660,3\n292#1:666,16\n292#1:683\n310#1:684,3\n310#1:690\n310#1:699,15\n310#1:715\n83#1:641,4\n84#1:645,4\n285#1:656,4\n567#1:739,4\n573#1:751,4\n580#1:755,5\n585#1:760,5\n108#1:649\n109#1:651\n395#1:716\n397#1:718\n108#1:650\n109#1:652\n395#1:717\n397#1:719\n139#1:653\n267#1:654\n268#1:655\n292#1:663,3\n292#1:682\n310#1:687,3\n317#1:691\n317#1:692,3\n317#1:697\n317#1:698\n310#1:714\n400#1:720,5\n474#1:725,5\n535#1:731\n535#1:732,3\n535#1:737\n535#1:738\n570#1:743,2\n570#1:745,5\n570#1:750\n613#1:765,5\n620#1:770,5\n625#1:775,5\n440#1:780,5\n441#1:785,5\n318#1:695,2\n535#1:735,2\n*E\n"})
public final class r0 {
    private static final <T> void e(List<T> list, T[] tArr) {
        for (T t5 : tArr) {
            list.add(t5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<t0> f(List<v0> list, List<t0> list2, List<t0> list3, int i6, int i7, int i8, int i9, int i10, boolean z5, androidx.compose.foundation.layout.j.m mVar, androidx.compose.foundation.layout.j.e eVar, boolean z6, x3.d dVar) throws KotlinNothingValueException {
        int i11 = z5 ? i7 : i6;
        boolean z7 = i8 < Math.min(i11, i9);
        if (z7) {
            if (!(i10 == 0)) {
                g0.e.c("non-zero firstLineScrollOffset");
            }
        }
        List<v0> list4 = list;
        int size = list4.size();
        int length = 0;
        for (int i12 = 0; i12 < size; i12++) {
            length += list.get(i12).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (z7) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                g0.e.a("no items");
            }
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i13 = 0; i13 < size2; i13++) {
                iArr[i13] = list.get(g(i13, z6, size2)).getMainAxisSize();
            }
            int[] iArr2 = new int[size2];
            if (z5) {
                if (mVar == null) {
                    g0.e.b("null verticalArrangement");
                    throw new KotlinNothingValueException();
                }
                mVar.b(dVar, i11, iArr, iArr2);
            } else {
                if (eVar == null) {
                    g0.e.b("null horizontalArrangement");
                    throw new KotlinNothingValueException();
                }
                eVar.c(dVar, i11, iArr, x3.t.Ltr, iArr2);
            }
            IntProgression indices = ArraysKt.getIndices(iArr2);
            if (z6) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    v0 v0Var = list.get(g(first, z6, size2));
                    if (z6) {
                        mainAxisSize = (i11 - mainAxisSize) - v0Var.getMainAxisSize();
                    }
                    e(arrayList, v0Var.f(mainAxisSize, i6, i7));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size() - 1;
            if (size3 >= 0) {
                int mainAxisSizeWithSpacings = i10;
                while (true) {
                    int i14 = size3 - 1;
                    t0 t0Var = list2.get(size3);
                    mainAxisSizeWithSpacings -= t0Var.getMainAxisSizeWithSpacings();
                    t0Var.h(mainAxisSizeWithSpacings, 0, i6, i7);
                    arrayList.add(t0Var);
                    if (i14 < 0) {
                        break;
                    }
                    size3 = i14;
                }
            }
            int size4 = list4.size();
            int mainAxisSizeWithSpacings2 = i10;
            for (int i15 = 0; i15 < size4; i15++) {
                v0 v0Var2 = list.get(i15);
                e(arrayList, v0Var2.f(mainAxisSizeWithSpacings2, i6, i7));
                mainAxisSizeWithSpacings2 += v0Var2.getMainAxisSizeWithSpacings();
            }
            int size5 = list3.size();
            for (int i16 = 0; i16 < size5; i16++) {
                t0 t0Var2 = list3.get(i16);
                t0Var2.h(mainAxisSizeWithSpacings2, 0, i6, i7);
                arrayList.add(t0Var2);
                mainAxisSizeWithSpacings2 += t0Var2.getMainAxisSizeWithSpacings();
            }
        }
        return arrayList;
    }

    private static final int g(int i6, boolean z5, int i7) {
        return !z5 ? i6 : (i7 - i6) - 1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    private static final List<v0> h(int i6, int i7, w0 w0Var, boolean z5, List<v0> list, l0 l0Var) {
        v vVar;
        int index;
        int iMin;
        ArrayList arrayList = null;
        if (z5 && l0Var != null && !l0Var.h().isEmpty()) {
            List<v> listH = l0Var.h();
            int size = listH.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    vVar = null;
                    break;
                }
                if (listH.get(size).getIndex() > i6 && (size == 0 || listH.get(size - 1).getIndex() <= i6)) {
                    vVar = listH.get(size);
                    break;
                }
            }
            v vVar2 = (v) CollectionsKt.last(l0Var.h());
            v0 v0Var = (v0) CollectionsKt.lastOrNull(list);
            int index2 = v0Var != null ? v0Var.getIndex() + 1 : 0;
            if (vVar != null && (index = vVar.getIndex()) <= (iMin = Math.min(vVar2.getIndex(), i7 - 1))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size2) {
                                t0[] items = arrayList.get(i8).getItems();
                                int length = items.length;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= length) {
                                        i8++;
                                    } else if (items[i9].getIndex() != index) {
                                        i9++;
                                    }
                                }
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                v0 v0VarC = w0Var.c(index2);
                                index2++;
                                arrayList.add(v0VarC);
                            }
                        }
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        v0 v0VarC2 = w0Var.c(index2);
                        index2++;
                        arrayList.add(v0VarC2);
                    }
                    if (index == iMin) {
                        break;
                    }
                    index++;
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x041d  */
    @NotNull
    public static final s0 i(int i6, @NotNull final w0 w0Var, @NotNull final u0 u0Var, int i7, int i8, int i9, int i10, int i11, int i12, float f6, long j6, boolean z5, @Nullable androidx.compose.foundation.layout.j.m mVar, @Nullable androidx.compose.foundation.layout.j.e eVar, boolean z6, @NotNull x3.d dVar, @NotNull LazyLayoutItemAnimator<t0> lazyLayoutItemAnimator, int i13, @NotNull List<Integer> list, boolean z7, final boolean z8, @Nullable l0 l0Var, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull final b2<Unit> b2Var, @NotNull androidx.compose.ui.graphics.v0 v0Var, @NotNull Function1<? super Integer, ? extends List<Pair<Integer, x3.b>>> function1, @NotNull Function1<? super Integer, Integer> function2, @Nullable w1 w1Var, @NotNull Function3<? super Integer, ? super Integer, ? super Function1<? super androidx.compose.ui.layout.v.a, Unit>, ? extends x2.e0> function3) {
        int i14;
        ArrayDeque arrayDequePlus;
        int i15;
        t0[] items;
        t0 t0Var;
        int i16;
        int i17;
        int i18 = i6;
        boolean z9 = true;
        if (!(i8 >= 0)) {
            g0.e.a("negative beforeContentPadding");
        }
        if (!(i9 >= 0)) {
            g0.e.a("negative afterContentPadding");
        }
        if (i18 <= 0) {
            int iN = x3.b.n(j6);
            int iM = x3.b.m(j6);
            lazyLayoutItemAnimator.m(0, iN, iM, new ArrayList(), u0Var.g(), u0Var, z5, z8, i13, z7, 0, 0, p0Var, v0Var);
            if (!z8) {
                long jI = lazyLayoutItemAnimator.i();
                if (!x3.r.e(jI, x3.r.INSTANCE.a())) {
                    iN = x3.c.g(j6, (int) (jI >> 32));
                    iM = x3.c.f(j6, (int) (jI & 4294967295L));
                }
            }
            return new s0(null, 0, false, 0.0f, (x2.e0) function3.invoke(Integer.valueOf(iN), Integer.valueOf(iM), new Function1() { // from class: j0.n0
                public final Object invoke(Object obj) {
                    return r0.l((androidx.compose.ui.layout.v.a) obj);
                }
            }), 0.0f, false, p0Var, dVar, i13, function1, function2, CollectionsKt.emptyList(), -i8, i7 + i9, 0, z6, z5 ? p001d0.j1.Vertical : p001d0.j1.Horizontal, i9, i10);
        }
        int iRound = Math.round(f6);
        int i19 = i12 - iRound;
        if (i11 == 0 && i19 < 0) {
            iRound += i19;
            i19 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i20 = -i8;
        int i21 = (i10 < 0 ? i10 : 0) + i20;
        int mainAxisSizeWithSpacings = i19 + i21;
        int i22 = i11;
        while (mainAxisSizeWithSpacings < 0 && i22 > 0) {
            i22--;
            v0 v0VarC = w0Var.c(i22);
            arrayDeque.add(0, v0VarC);
            mainAxisSizeWithSpacings += v0VarC.getMainAxisSizeWithSpacings();
        }
        if (mainAxisSizeWithSpacings < i21) {
            iRound -= i21 - mainAxisSizeWithSpacings;
            mainAxisSizeWithSpacings = i21;
        }
        int mainAxisSizeWithSpacings2 = mainAxisSizeWithSpacings - i21;
        int i23 = i7 + i9;
        int i24 = i22;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i23, 0);
        int mainAxisSizeWithSpacings3 = -mainAxisSizeWithSpacings2;
        int i25 = i24;
        int i26 = 0;
        boolean z10 = false;
        while (i26 < arrayDeque.size()) {
            if (mainAxisSizeWithSpacings3 >= iCoerceAtLeast) {
                arrayDeque.remove(i26);
                Unit unit = Unit.INSTANCE;
                z10 = true;
            } else {
                i25++;
                mainAxisSizeWithSpacings3 += ((v0) arrayDeque.get(i26)).getMainAxisSizeWithSpacings();
                i26++;
            }
        }
        int i27 = i24;
        boolean z11 = z10;
        int i28 = i25;
        while (i28 < i18 && (mainAxisSizeWithSpacings3 < iCoerceAtLeast || mainAxisSizeWithSpacings3 <= 0 || arrayDeque.isEmpty())) {
            v0 v0VarC2 = w0Var.c(i28);
            if (v0VarC2.e()) {
                break;
            }
            mainAxisSizeWithSpacings3 += v0VarC2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings3 <= i21) {
                i16 = iCoerceAtLeast;
                i17 = i21;
                if (((t0) ArraysKt.last(v0VarC2.getItems())).getIndex() != i6 - 1) {
                    mainAxisSizeWithSpacings2 -= v0VarC2.getMainAxisSizeWithSpacings();
                    Unit unit2 = Unit.INSTANCE;
                    i27 = i28 + 1;
                    z11 = true;
                }
                i28++;
                i18 = i6;
                iCoerceAtLeast = i16;
                i21 = i17;
            } else {
                i16 = iCoerceAtLeast;
                i17 = i21;
            }
            arrayDeque.add(v0VarC2);
            i28++;
            i18 = i6;
            iCoerceAtLeast = i16;
            i21 = i17;
        }
        if (mainAxisSizeWithSpacings3 < i7) {
            int i29 = i7 - mainAxisSizeWithSpacings3;
            mainAxisSizeWithSpacings2 -= i29;
            mainAxisSizeWithSpacings3 += i29;
            while (mainAxisSizeWithSpacings2 < i8 && i27 > 0) {
                i27--;
                v0 v0VarC3 = w0Var.c(i27);
                arrayDeque.add(0, v0VarC3);
                mainAxisSizeWithSpacings2 += v0VarC3.getMainAxisSizeWithSpacings();
            }
            i14 = i29 + iRound;
            if (mainAxisSizeWithSpacings2 < 0) {
                i14 += mainAxisSizeWithSpacings2;
                mainAxisSizeWithSpacings3 += mainAxisSizeWithSpacings2;
                mainAxisSizeWithSpacings2 = 0;
            }
        } else {
            i14 = iRound;
        }
        float f7 = (MathKt.getSign(Math.round(f6)) != MathKt.getSign(i14) || Math.abs(Math.round(f6)) < Math.abs(i14)) ? f6 : i14;
        float f8 = f6 - f7;
        float f9 = 0.0f;
        if (z8 && i14 > iRound && f8 <= 0.0f) {
            f9 = (i14 - iRound) + f8;
        }
        float f10 = f9;
        if (!(mainAxisSizeWithSpacings2 >= 0)) {
            g0.e.a("negative initial offset");
        }
        int i30 = -mainAxisSizeWithSpacings2;
        v0 v0Var2 = (v0) arrayDeque.first();
        t0 t0Var2 = (t0) ArraysKt.firstOrNull(v0Var2.getItems());
        int index = t0Var2 != null ? t0Var2.getIndex() : 0;
        v0 v0Var3 = (v0) arrayDeque.lastOrNull();
        int index2 = (v0Var3 == null || (items = v0Var3.getItems()) == null || (t0Var = (t0) ArraysKt.lastOrNull(items)) == null) ? 0 : t0Var.getIndex();
        List<Integer> list2 = list;
        int size = list2.size();
        List listEmptyList = null;
        List listEmptyList2 = null;
        int i31 = 0;
        while (i31 < size) {
            int i32 = size;
            int iIntValue = list.get(i31).intValue();
            if (iIntValue >= 0 && iIntValue < index) {
                int iE = w0Var.e(iIntValue);
                t0 t0VarA = u0Var.a(iIntValue, 0, iE, w0Var.a(0, iE));
                if (listEmptyList2 == null) {
                    listEmptyList2 = new ArrayList();
                }
                List list3 = listEmptyList2;
                list3.add(t0VarA);
                listEmptyList2 = list3;
            }
            i31++;
            size = i32;
            index = index;
        }
        int i33 = index;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        int i34 = index2;
        List<v0> listH = h(i34, i6, w0Var, z8, arrayDeque, l0Var);
        int i35 = i6;
        w0 w0Var2 = w0Var;
        int size2 = list2.size();
        int i36 = 0;
        while (i36 < size2) {
            int i37 = size2;
            int iIntValue2 = list.get(i36).intValue();
            int i38 = i36;
            if (i34 + 1 <= iIntValue2 && iIntValue2 < i35) {
                if (z8) {
                    int size3 = listH.size();
                    int i39 = 0;
                    while (true) {
                        if (i39 < size3) {
                            int i40 = i39;
                            t0[] items2 = listH.get(i39).getItems();
                            int i41 = size3;
                            int length = items2.length;
                            int i42 = 0;
                            while (true) {
                                if (i42 < length) {
                                    int i43 = i42;
                                    if (items2[i42].getIndex() != iIntValue2) {
                                        i42 = i43 + 1;
                                    }
                                } else {
                                    i39 = i40 + 1;
                                    size3 = i41;
                                }
                            }
                        }
                    }
                }
                int iE2 = w0Var2.e(iIntValue2);
                t0 t0VarA2 = u0Var.a(iIntValue2, 0, iE2, w0Var2.a(0, iE2));
                if (listEmptyList == null) {
                    listEmptyList = new ArrayList();
                }
                List list4 = listEmptyList;
                list4.add(t0VarA2);
                listEmptyList = list4;
            }
            i36 = i38 + 1;
            i35 = i6;
            w0Var2 = w0Var;
            size2 = i37;
            arrayDeque = arrayDeque;
            listH = listH;
        }
        ArrayDeque arrayDeque2 = arrayDeque;
        List<v0> list5 = listH;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list6 = listEmptyList;
        if (i8 > 0 || i10 < 0) {
            int size4 = arrayDeque2.size();
            int i44 = 0;
            while (true) {
                arrayDequePlus = arrayDeque2;
                if (i44 >= size4) {
                    break;
                }
                int mainAxisSizeWithSpacings4 = ((v0) arrayDequePlus.get(i44)).getMainAxisSizeWithSpacings();
                if (mainAxisSizeWithSpacings2 == 0 || mainAxisSizeWithSpacings4 > mainAxisSizeWithSpacings2 || i44 == CollectionsKt.getLastIndex(arrayDequePlus)) {
                    break;
                }
                mainAxisSizeWithSpacings2 -= mainAxisSizeWithSpacings4;
                i44++;
                v0Var2 = (v0) arrayDequePlus.get(i44);
                arrayDeque2 = arrayDequePlus;
            }
        } else {
            arrayDequePlus = arrayDeque2;
        }
        int i45 = mainAxisSizeWithSpacings2;
        v0 v0Var4 = v0Var2;
        int iL = z5 ? x3.b.l(j6) : x3.c.g(j6, mainAxisSizeWithSpacings3);
        int iF = z5 ? x3.c.f(j6, mainAxisSizeWithSpacings3) : x3.b.k(j6);
        if (!list5.isEmpty()) {
            arrayDequePlus = CollectionsKt.plus(arrayDequePlus, list5);
        }
        ArrayDeque arrayDeque3 = arrayDequePlus;
        int i46 = iF;
        float f11 = f7;
        int i47 = mainAxisSizeWithSpacings3;
        final List<t0> listF = f(arrayDeque3, listEmptyList2, list6, iL, i46, i47, i7, i30, z5, mVar, eVar, z6, dVar);
        lazyLayoutItemAnimator.m((int) f11, iL, i46, listF, u0Var.g(), u0Var, z5, z8, i13, z7, i45, i47, p0Var, v0Var);
        if (z8) {
            i15 = i46;
        } else {
            long jI2 = lazyLayoutItemAnimator.i();
            if (x3.r.e(jI2, x3.r.INSTANCE.a())) {
                i15 = i46;
            } else {
                int i48 = z5 ? i46 : iL;
                iL = x3.c.g(j6, Math.max(iL, (int) (jI2 >> 32)));
                int iF2 = x3.c.f(j6, Math.max(i46, (int) (jI2 & 4294967295L)));
                int i49 = z5 ? iF2 : iL;
                if (i49 != i48) {
                    int size5 = listF.size();
                    for (int i50 = 0; i50 < size5; i50++) {
                        listF.get(i50).v(i49);
                    }
                }
                i15 = iF2;
            }
        }
        int i51 = iL;
        final List listB = p005k0.z0.b(w1Var, i33, i34, listF, u0Var.f(), i8, i9, i51, i15, new Function1() { // from class: j0.o0
            public final Object invoke(Object obj) {
                return r0.m(w0Var, u0Var, ((Integer) obj).intValue());
            }
        });
        if (i34 == i6 - 1 && i47 <= i7) {
            z9 = false;
        }
        return new s0(v0Var4, i45, z9, f11, (x2.e0) function3.invoke(Integer.valueOf(i51), Integer.valueOf(i15), new Function1() { // from class: j0.p0
            public final Object invoke(Object obj) {
                return r0.j(b2Var, listF, listB, z8, (androidx.compose.ui.layout.v.a) obj);
            }
        }), f10, z11, p0Var, dVar, i13, function1, function2, p005k0.l0.c(i33, i34, listF, listB), i20, i23, i6, z6, z5 ? p001d0.j1.Vertical : p001d0.j1.Horizontal, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(b2 b2Var, final List list, final List list2, final boolean z5, androidx.compose.ui.layout.v.a aVar) {
        aVar.s0(new Function1() { // from class: j0.q0
            public final Object invoke(Object obj) {
                return r0.k(list, list2, z5, (androidx.compose.ui.layout.v.a) obj);
            }
        });
        p005k0.n1.a(b2Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, List list2, boolean z5, androidx.compose.ui.layout.v.a aVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((t0) list.get(i6)).t(aVar, z5);
        }
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((t0) list2.get(i7)).t(aVar, z5);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 m(w0 w0Var, u0 u0Var, int i6) {
        int iE = w0Var.e(i6);
        return u0Var.a(i6, 0, iE, w0Var.a(0, iE));
    }
}
