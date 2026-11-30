package i0;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p005k0.n1;
import p005k0.w1;
import p008n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0013\u001a\u009c\u0002\u00101\u001a\u0002002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2/\u0010/\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*¢\u0006\u0002\b-\u0012\u0004\u0012\u00020.0)H\u0000¢\u0006\u0004\b1\u00102\u001ac\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u0018032\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u0006\u00105\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b7\u00108\u001a;\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u00109\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001bH\u0002¢\u0006\u0004\b:\u0010;\u001a\u0093\u0001\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0018032\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u0010E¨\u0006F"}, d2 = {"", "itemsCount", "Li0/l0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "scrollToBeConsumed", "Lx3/b;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/j$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "reverseLayout", "Lx3/d;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Li0/k0;", "itemAnimator", "beyondBoundsItemCount", "", "pinnedItems", "hasLookaheadOccurred", "isLookingAhead", "Li0/c0;", "approachLayoutInfo", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lk0/n1;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lk0/w1;", "stickyItemsPlacement", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "Lx2/e0;", "layout", "Li0/j0;", "i", "(ILi0/l0;IIIIIIFJZLandroidx/compose/foundation/layout/j$m;Landroidx/compose/foundation/layout/j$e;ZLx3/d;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLi0/c0;Lkotlinx/coroutines/p0;Ln1/b2;Landroidx/compose/ui/graphics/v0;Lk0/w1;Lkotlin/jvm/functions/Function3;)Li0/j0;", "", "visibleItems", "consumedScroll", "lastApproachLayoutInfo", "g", "(Ljava/util/List;Li0/l0;IILjava/util/List;FZLi0/c0;)Ljava/util/List;", "currentFirstItemIndex", "h", "(ILi0/l0;ILjava/util/List;)Ljava/util/List;", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "e", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/j$m;Landroidx/compose/foundation/layout/j$e;ZLx3/d;)Ljava/util/List;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,682:1\n97#2,4:683\n97#2,4:687\n97#2,4:698\n51#2,4:752\n97#2,4:756\n109#2,5:760\n109#2,5:765\n54#3:691\n59#3:693\n54#3:712\n59#3:714\n85#4:692\n90#4:694\n85#4:713\n90#4:715\n26#5:695\n26#5:696\n26#5:697\n35#6,5:702\n35#6,5:707\n35#6,5:716\n118#6:721\n35#6,5:722\n119#6:727\n118#6:728\n35#6,5:729\n119#6:734\n118#6:735\n35#6,5:736\n119#6:741\n35#6,5:742\n53#6,5:747\n35#6,5:770\n35#6,5:775\n35#6,5:780\n35#6,5:785\n35#6,5:790\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n81#1:683,4\n82#1:687,4\n289#1:698,4\n608#1:752,4\n615#1:756,4\n626#1:760,5\n634#1:765,5\n107#1:691\n108#1:693\n390#1:712\n392#1:714\n107#1:692\n108#1:694\n390#1:713\n392#1:715\n142#1:695\n271#1:696\n272#1:697\n323#1:702,5\n339#1:707,5\n395#1:716,5\n510#1:721\n510#1:722,5\n510#1:727\n530#1:728\n530#1:729,5\n530#1:734\n531#1:735\n531#1:736,5\n531#1:741\n552#1:742,5\n579#1:747,5\n661#1:770,5\n668#1:775,5\n674#1:780,5\n436#1:785,5\n438#1:790,5\n*E\n"})
public final class i0 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<k0> e(List<k0> list, List<k0> list2, List<k0> list3, int i6, int i7, int i8, int i9, int i10, boolean z5, androidx.compose.foundation.layout.j.m mVar, androidx.compose.foundation.layout.j.e eVar, boolean z6, x3.d dVar) throws KotlinNothingValueException {
        int i11 = z5 ? i7 : i6;
        int i12 = 0;
        boolean z7 = i8 < Math.min(i11, i9);
        if (z7) {
            if (!(i10 == 0)) {
                g0.e.c("non-zero itemsScrollOffset");
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (z7) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                g0.e.a("no extra items");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i12 < size) {
                iArr[i12] = list.get(f(i12, z6, size)).getSize();
                i12++;
            }
            int[] iArr2 = new int[size];
            if (z5) {
                if (mVar == null) {
                    g0.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                mVar.b(dVar, i11, iArr, iArr2);
            } else {
                if (eVar == null) {
                    g0.e.b("null horizontalArrangement when isVertical == false");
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
                    int size2 = iArr2[first];
                    k0 k0Var = list.get(f(first, z6, size));
                    if (z6) {
                        size2 = (i11 - size2) - k0Var.getSize();
                    }
                    k0Var.q(size2, i6, i7);
                    arrayList.add(k0Var);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int mainAxisSizeWithSpacings = i10;
            for (int i13 = 0; i13 < size3; i13++) {
                k0 k0Var2 = list2.get(i13);
                mainAxisSizeWithSpacings -= k0Var2.getMainAxisSizeWithSpacings();
                k0Var2.q(mainAxisSizeWithSpacings, i6, i7);
                arrayList.add(k0Var2);
            }
            int size4 = list.size();
            int mainAxisSizeWithSpacings2 = i10;
            for (int i14 = 0; i14 < size4; i14++) {
                k0 k0Var3 = list.get(i14);
                k0Var3.q(mainAxisSizeWithSpacings2, i6, i7);
                arrayList.add(k0Var3);
                mainAxisSizeWithSpacings2 += k0Var3.getMainAxisSizeWithSpacings();
            }
            int size5 = list3.size();
            while (i12 < size5) {
                k0 k0Var4 = list3.get(i12);
                k0Var4.q(mainAxisSizeWithSpacings2, i6, i7);
                arrayList.add(k0Var4);
                mainAxisSizeWithSpacings2 += k0Var4.getMainAxisSizeWithSpacings();
                i12++;
            }
        }
        return arrayList;
    }

    private static final int f(int i6, boolean z5, int i7) {
        return !z5 ? i6 : (i7 - i6) - 1;
    }

    private static final List<k0> g(List<k0> list, l0 l0Var, int i6, int i7, List<Integer> list2, float f6, boolean z5, c0 c0Var) {
        ArrayList arrayList;
        s sVar;
        k0 k0Var;
        k0 k0Var2;
        int mainAxisSizeWithSpacings;
        k0 k0Var3;
        int index;
        int iMin;
        k0 k0Var4;
        k0 k0Var5;
        int i8 = i6 - 1;
        int iMin2 = Math.min(((k0) CollectionsKt.last(list)).getIndex() + i7, i8);
        int index2 = ((k0) CollectionsKt.last(list)).getIndex() + 1;
        if (index2 <= iMin2) {
            int i9 = index2;
            arrayList = null;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l0.f(l0Var, i9, 0L, 2, null));
                if (i9 == iMin2) {
                    break;
                }
                i9++;
            }
        } else {
            arrayList = null;
        }
        if (z5 && c0Var != null && !c0Var.h().isEmpty()) {
            List<s> listH = c0Var.h();
            int size = listH.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    sVar = null;
                    break;
                }
                if (listH.get(size).getIndex() > iMin2 && (size == 0 || listH.get(size - 1).getIndex() <= iMin2)) {
                    sVar = listH.get(size);
                    break;
                }
            }
            s sVar2 = (s) CollectionsKt.last(c0Var.h());
            if (sVar != null && (index = sVar.getIndex()) <= (iMin = Math.min(sVar2.getIndex(), i8))) {
                int i10 = index;
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size2) {
                                k0Var5 = null;
                                break;
                            }
                            k0Var5 = arrayList.get(i11);
                            if (k0Var5.getIndex() == i10) {
                                break;
                            }
                            i11++;
                        }
                        k0Var4 = k0Var5;
                    } else {
                        k0Var4 = null;
                    }
                    if (k0Var4 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(l0.f(l0Var, i10, 0L, 2, null));
                    }
                    if (i10 == iMin) {
                        break;
                    }
                    i10++;
                }
            }
            float viewportEndOffset = ((c0Var.getViewportEndOffset() - sVar2.getOffset()) - sVar2.getSize()) - f6;
            if (viewportEndOffset > 0.0f) {
                int index3 = sVar2.getIndex() + 1;
                int i12 = 0;
                while (index3 < i6 && i12 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size3) {
                                k0Var3 = null;
                                break;
                            }
                            k0Var3 = list.get(i13);
                            if (k0Var3.getIndex() == index3) {
                                break;
                            }
                            i13++;
                        }
                        k0Var = k0Var3;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size4) {
                                k0Var2 = null;
                                break;
                            }
                            k0Var2 = arrayList.get(i14);
                            if (k0Var2.getIndex() == index3) {
                                break;
                            }
                            i14++;
                        }
                        k0Var = k0Var2;
                    } else {
                        k0Var = null;
                    }
                    if (k0Var != null) {
                        index3++;
                        mainAxisSizeWithSpacings = k0Var.getMainAxisSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(l0.f(l0Var, index3, 0L, 2, null));
                        index3++;
                        mainAxisSizeWithSpacings = ((k0) CollectionsKt.last(arrayList)).getMainAxisSizeWithSpacings();
                    }
                    i12 += mainAxisSizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((k0) CollectionsKt.last(arrayList)).getIndex() > iMin2) {
            iMin2 = ((k0) CollectionsKt.last(arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i15 = 0; i15 < size5; i15++) {
            int iIntValue = list2.get(i15).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l0.f(l0Var, iIntValue, 0L, 2, null));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<k0> h(int i6, l0 l0Var, int i7, List<Integer> list) {
        l0 l0Var2;
        int iMax = Math.max(0, i6 - i7);
        int i8 = i6 - 1;
        ArrayList arrayList = null;
        if (iMax <= i8) {
            int i9 = i8;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                l0Var2 = l0Var;
                arrayList.add(l0.f(l0Var2, i9, 0L, 2, null));
                if (i9 == iMax) {
                    break;
                }
                i9--;
                l0Var = l0Var2;
            }
        } else {
            l0Var2 = l0Var;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(l0.f(l0Var2, iIntValue, 0L, 2, null));
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:146:0x039d  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e9  */
    @NotNull
    public static final j0 i(int i6, @NotNull final l0 l0Var, int i7, int i8, int i9, int i10, int i11, int i12, float f6, long j6, boolean z5, @Nullable androidx.compose.foundation.layout.j.m mVar, @Nullable androidx.compose.foundation.layout.j.e eVar, boolean z6, @NotNull x3.d dVar, @NotNull LazyLayoutItemAnimator<k0> lazyLayoutItemAnimator, int i13, @NotNull List<Integer> list, boolean z7, final boolean z8, @Nullable c0 c0Var, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull final b2<Unit> b2Var, @NotNull androidx.compose.ui.graphics.v0 v0Var, @Nullable w1 w1Var, @NotNull Function3<? super Integer, ? super Integer, ? super Function1<? super androidx.compose.ui.layout.v.a, Unit>, ? extends x2.e0> function3) throws KotlinNothingValueException {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        l0 l0Var2;
        int i19;
        int i20;
        int i21;
        int i22;
        Integer numValueOf;
        if (!(i8 >= 0)) {
            g0.e.a("invalid beforeContentPadding");
        }
        if (!(i9 >= 0)) {
            g0.e.a("invalid afterContentPadding");
        }
        if (i6 <= 0) {
            int iN = x3.b.n(j6);
            int iM = x3.b.m(j6);
            lazyLayoutItemAnimator.m(0, iN, iM, new ArrayList(), l0Var.i(), l0Var, z5, z8, 1, z7, 0, 0, p0Var, v0Var);
            if (!z8) {
                long jI = lazyLayoutItemAnimator.i();
                if (!x3.r.e(jI, x3.r.INSTANCE.a())) {
                    iN = x3.c.g(j6, (int) (jI >> 32));
                    iM = x3.c.f(j6, (int) (jI & 4294967295L));
                }
            }
            return new j0(null, 0, false, 0.0f, (x2.e0) function3.invoke(Integer.valueOf(iN), Integer.valueOf(iM), new Function1() { // from class: i0.e0
                public final Object invoke(Object obj) {
                    return i0.l((androidx.compose.ui.layout.v.a) obj);
                }
            }), 0.0f, false, p0Var, dVar, l0Var.getChildConstraints(), CollectionsKt.emptyList(), -i8, i7 + i9, 0, z6, z5 ? j1.Vertical : j1.Horizontal, i9, i10, null);
        }
        int i23 = i6;
        int i24 = i11;
        if (i24 >= i23) {
            i24 = i23 - 1;
            i14 = 0;
        } else {
            i14 = i12;
        }
        int iRound = Math.round(f6);
        int i25 = i14 - iRound;
        if (i24 == 0 && i25 < 0) {
            iRound += i25;
            i25 = 0;
        }
        int i26 = iRound;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i27 = -i8;
        int i28 = (i10 < 0 ? i10 : 0) + i27;
        int mainAxisSizeWithSpacings = i25 + i28;
        int iMax = 0;
        while (mainAxisSizeWithSpacings < 0 && i24 > 0) {
            int i29 = i24 - 1;
            int i30 = i28;
            k0 k0VarF = l0.f(l0Var, i29, 0L, 2, null);
            arrayDeque.add(0, k0VarF);
            iMax = Math.max(iMax, k0VarF.getCrossAxisSize());
            mainAxisSizeWithSpacings = k0VarF.getMainAxisSizeWithSpacings() + mainAxisSizeWithSpacings;
            i24 = i29;
            i28 = i30;
            i27 = i27;
            i26 = i26;
        }
        int i31 = mainAxisSizeWithSpacings;
        int i32 = i26;
        int i33 = i27;
        int i34 = i28;
        int i35 = iMax;
        if (i31 < i34) {
            i16 = i32 - (i34 - i31);
            i15 = i34;
        } else {
            i15 = i31;
            i16 = i32;
        }
        int i36 = i15 - i34;
        int i37 = i7 + i9;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i37, 0);
        int mainAxisSizeWithSpacings2 = -i36;
        int i38 = i24;
        int i39 = 0;
        boolean z9 = false;
        while (i39 < arrayDeque.size()) {
            if (mainAxisSizeWithSpacings2 >= iCoerceAtLeast) {
                arrayDeque.remove(i39);
                Unit unit = Unit.INSTANCE;
                z9 = true;
            } else {
                i38++;
                mainAxisSizeWithSpacings2 += ((k0) arrayDeque.get(i39)).getMainAxisSizeWithSpacings();
                i39++;
            }
        }
        int i40 = i24;
        int i41 = i35;
        int mainAxisSizeWithSpacings3 = i36;
        int i42 = mainAxisSizeWithSpacings2;
        int i43 = i37;
        int i44 = i38;
        while (i44 < i23 && (i42 < iCoerceAtLeast || i42 <= 0 || arrayDeque.isEmpty())) {
            int i45 = i43;
            int i46 = i42;
            int i47 = iCoerceAtLeast;
            int i48 = i41;
            int i49 = i40;
            k0 k0VarF2 = l0.f(l0Var, i44, 0L, 2, null);
            int i50 = i44;
            int mainAxisSizeWithSpacings4 = k0VarF2.getMainAxisSizeWithSpacings() + i46;
            if (mainAxisSizeWithSpacings4 > i34 || i50 == i6 - 1) {
                int iMax2 = Math.max(i48, k0VarF2.getCrossAxisSize());
                arrayDeque.add(k0VarF2);
                i40 = i49;
                i48 = iMax2;
            } else {
                mainAxisSizeWithSpacings3 -= k0VarF2.getMainAxisSizeWithSpacings();
                Unit unit2 = Unit.INSTANCE;
                i40 = i50 + 1;
                z9 = true;
            }
            i42 = mainAxisSizeWithSpacings4;
            i43 = i45;
            iCoerceAtLeast = i47;
            i44 = i50 + 1;
            i41 = i48;
            i23 = i6;
        }
        int iMax3 = i41;
        int i51 = i44;
        int i52 = i43;
        int i53 = i40;
        int i54 = i42;
        if (i54 < i7) {
            int i55 = i7 - i54;
            mainAxisSizeWithSpacings3 -= i55;
            i54 += i55;
            i19 = i53;
            while (mainAxisSizeWithSpacings3 < i8 && i19 > 0) {
                i19--;
                k0 k0VarF3 = l0.f(l0Var, i19, 0L, 2, null);
                arrayDeque.add(0, k0VarF3);
                iMax3 = Math.max(iMax3, k0VarF3.getCrossAxisSize());
                mainAxisSizeWithSpacings3 += k0VarF3.getMainAxisSizeWithSpacings();
                i51 = i51;
            }
            i17 = i51;
            i18 = 0;
            l0Var2 = l0Var;
            i20 = i55 + i16;
            if (mainAxisSizeWithSpacings3 < 0) {
                i20 += mainAxisSizeWithSpacings3;
                i54 += mainAxisSizeWithSpacings3;
                mainAxisSizeWithSpacings3 = 0;
            }
        } else {
            i17 = i51;
            i18 = 0;
            l0Var2 = l0Var;
            i19 = i53;
            i20 = i16;
        }
        float f7 = (MathKt.getSign(Math.round(f6)) != MathKt.getSign(i20) || Math.abs(Math.round(f6)) < Math.abs(i20)) ? f6 : i20;
        float f8 = f6 - f7;
        float f9 = 0.0f;
        if (z8 && i20 > i16 && f8 <= 0.0f) {
            f9 = (i20 - i16) + f8;
        }
        float f10 = f9;
        if ((mainAxisSizeWithSpacings3 >= 0 ? 1 : i18) == 0) {
            g0.e.a("negative currentFirstItemScrollOffset");
        }
        int i56 = -mainAxisSizeWithSpacings3;
        k0 k0Var = (k0) arrayDeque.first();
        if (i8 <= 0 && i10 >= 0) {
            i21 = i56;
            break;
        }
        int size = arrayDeque.size();
        while (true) {
            if (i18 >= size) {
                i21 = i56;
                break;
            }
            i21 = i56;
            int mainAxisSizeWithSpacings5 = ((k0) arrayDeque.get(i18)).getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings3 == 0 || mainAxisSizeWithSpacings5 > mainAxisSizeWithSpacings3 || i18 == CollectionsKt.getLastIndex(arrayDeque)) {
                break;
            }
            mainAxisSizeWithSpacings3 -= mainAxisSizeWithSpacings5;
            i18++;
            k0Var = (k0) arrayDeque.get(i18);
            i56 = i21;
        }
        int i57 = mainAxisSizeWithSpacings3;
        k0 k0Var2 = k0Var;
        List<k0> listH = h(i19, l0Var2, i13, list);
        int size2 = listH.size();
        int i58 = 0;
        while (i58 < size2) {
            iMax3 = Math.max(iMax3, listH.get(i58).getCrossAxisSize());
            i58++;
            l0Var2 = l0Var;
        }
        List<k0> listG = g(arrayDeque, l0Var2, i6, i13, list, f7, z8, c0Var);
        int size3 = listG.size();
        int iMax4 = iMax3;
        for (int i59 = 0; i59 < size3; i59++) {
            iMax4 = Math.max(iMax4, listG.get(i59).getCrossAxisSize());
        }
        boolean z10 = Intrinsics.areEqual(k0Var2, arrayDeque.first()) && listH.isEmpty() && listG.isEmpty();
        int iG = x3.c.g(j6, z5 ? iMax4 : i54);
        if (z5) {
            iMax4 = i54;
        }
        int iF = x3.c.f(j6, iMax4);
        float f11 = f7;
        int i60 = i54;
        final List<k0> listE = e(arrayDeque, listH, listG, iG, iF, i60, i7, i21, z5, mVar, eVar, z6, dVar);
        int iG2 = iG;
        lazyLayoutItemAnimator.m((int) f11, iG2, iF, listE, l0Var.i(), l0Var, z5, z8, 1, z7, i57, i60, p0Var, v0Var);
        if (z8) {
            i22 = iF;
        } else {
            long jI2 = lazyLayoutItemAnimator.i();
            if (x3.r.e(jI2, x3.r.INSTANCE.a())) {
                i22 = iF;
            } else {
                int i61 = z5 ? iF : iG2;
                iG2 = x3.c.g(j6, Math.max(iG2, (int) (jI2 >> 32)));
                int iF2 = x3.c.f(j6, Math.max(iF, (int) (jI2 & 4294967295L)));
                int i62 = z5 ? iF2 : iG2;
                if (i62 != i61) {
                    int size4 = listE.size();
                    for (int i63 = 0; i63 < size4; i63++) {
                        listE.get(i63).r(i62);
                    }
                }
                i22 = iF2;
            }
        }
        int i64 = iG2;
        k0 k0Var3 = (k0) arrayDeque.firstOrNull();
        int index = k0Var3 != null ? k0Var3.getIndex() : 0;
        k0 k0Var4 = (k0) arrayDeque.lastOrNull();
        final List listB = p005k0.z0.b(w1Var, index, k0Var4 != null ? k0Var4.getIndex() : 0, listE, l0Var.h(), i8, i9, i64, i22, new Function1() { // from class: i0.f0
            public final Object invoke(Object obj) {
                return i0.m(l0Var, ((Integer) obj).intValue());
            }
        });
        Integer numValueOf2 = null;
        if (z10) {
            k0 k0Var5 = (k0) CollectionsKt.firstOrNull(listE);
            if (k0Var5 != null) {
                numValueOf = Integer.valueOf(k0Var5.getIndex());
            } else {
                numValueOf = null;
            }
        } else {
            k0 k0Var6 = (k0) arrayDeque.firstOrNull();
            if (k0Var6 != null) {
                numValueOf = Integer.valueOf(k0Var6.getIndex());
            } else {
                numValueOf = null;
            }
        }
        if (z10) {
            k0 k0Var7 = (k0) CollectionsKt.lastOrNull(listE);
            if (k0Var7 != null) {
                numValueOf2 = Integer.valueOf(k0Var7.getIndex());
            }
        } else {
            k0 k0Var8 = (k0) arrayDeque.lastOrNull();
            if (k0Var8 != null) {
                numValueOf2 = Integer.valueOf(k0Var8.getIndex());
            }
        }
        return new j0(k0Var2, i57, i17 < i6 || i60 > i7, f11, (x2.e0) function3.invoke(Integer.valueOf(i64), Integer.valueOf(i22), new Function1() { // from class: i0.g0
            public final Object invoke(Object obj) {
                return i0.j(b2Var, listE, listB, z8, (androidx.compose.ui.layout.v.a) obj);
            }
        }), f10, z9, p0Var, dVar, l0Var.getChildConstraints(), p005k0.l0.c(numValueOf != null ? numValueOf.intValue() : 0, numValueOf2 != null ? numValueOf2.intValue() : 0, listE, listB), i33, i52, i6, z6, z5 ? j1.Vertical : j1.Horizontal, i9, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(b2 b2Var, final List list, final List list2, final boolean z5, androidx.compose.ui.layout.v.a aVar) {
        aVar.s0(new Function1() { // from class: i0.h0
            public final Object invoke(Object obj) {
                return i0.k(list, list2, z5, (androidx.compose.ui.layout.v.a) obj);
            }
        });
        n1.a(b2Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, List list2, boolean z5, androidx.compose.ui.layout.v.a aVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((k0) list.get(i6)).p(aVar, z5);
        }
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((k0) list2.get(i7)).p(aVar, z5);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 m(l0 l0Var, int i6) {
        return l0.f(l0Var, i6, 0L, 2, null);
    }
}
