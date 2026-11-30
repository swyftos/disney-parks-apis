package p007k0;

import androidx.collection.j0;
import androidx.compose.foundation.layout.i;
import androidx.compose.ui.layout.v;
import d0.o;
import d0.p;
import f0.e;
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
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import p002c0.j1;
import p006j0.h0;
import p006j0.n1;
import p008k1.o1;
import u2.c0;
import u2.e0;
import u3.b;
import u3.c;
import u3.d;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u001a\u0082\u0002\u0010,\u001a\u00020+*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2/\u0010'\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%\u0012\u0004\u0012\u00020&0!2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00190(H\u0000¢\u0006\u0004\b,\u0010-\u001aO\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00192\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002000\"H\u0002¢\u0006\u0004\b2\u00103\u001aG\u00105\u001a\b\u0012\u0004\u0012\u0002000\u00192\u0006\u00104\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002000\"H\u0002¢\u0006\u0004\b5\u00106\u001aO\u0010:\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u0002000\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b:\u0010;\u001a{\u0010@\u001a\u000200*\u00020\u00002\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00190(H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0093\u0001\u0010M\u001a\b\u0012\u0004\u0012\u0002000L*\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u0002000\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u0002000\u00192\f\u0010D\u001a\b\u0012\u0004\u0012\u0002000\u00192\u0006\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lj0/h0;", "", "pageCount", "Lk0/h0;", "pagerItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "Lu3/b;", "constraints", "Lc0/j1;", "orientation", "Ly1/e$c;", "verticalAlignment", "Ly1/e$b;", "horizontalAlignment", "", "reverseLayout", "Lu3/n;", "visualPageOffset", "pageAvailableSize", "beyondViewportPageCount", "", "pinnedPages", "Ld0/o;", "snapPosition", "Lj0/n1;", "placementScopeInvalidator", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "Lu2/e0;", "layout", "Landroidx/collection/j0;", "Landroidx/compose/ui/layout/v;", "placeablesCache", "Lk0/q0;", "l", "(Lj0/h0;ILk0/h0;IIIIIIJLc0/j1;Ly1/e$c;Ly1/e$b;ZJIILjava/util/List;Ld0/o;Lk1/o1;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function3;Landroidx/collection/j0;)Lk0/q0;", "currentLastPage", "pagesCount", "Lk0/m;", "getAndMeasure", "i", "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "currentFirstPage", "j", "(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "viewportSize", "visiblePagesInfo", "itemSize", "f", "(ILjava/util/List;IIILd0/o;I)Lk0/m;", "index", "childConstraints", "Lu3/t;", "layoutDirection", "k", "(Lj0/h0;IJLk0/h0;JLc0/j1;Ly1/e$b;Ly1/e$c;Lu3/t;ZILandroidx/collection/j0;)Lk0/m;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "Lu3/d;", "density", "", "g", "(Lj0/h0;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILc0/j1;ZLu3/d;II)Ljava/util/List;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,720:1\n716#1,4:729\n716#1,4:733\n716#1,4:737\n716#1,4:741\n716#1,4:745\n716#1,4:749\n716#1,4:791\n97#2,4:721\n97#2,4:725\n97#2,4:753\n51#2,4:818\n97#2,4:822\n35#3,5:757\n35#3,5:762\n231#3,2:767\n35#3,5:769\n233#3:774\n231#3,2:775\n35#3,5:777\n233#3:782\n231#3,2:783\n35#3,5:785\n233#3:790\n35#3,5:795\n35#3,5:800\n169#3,12:805\n35#3,5:826\n35#3,5:831\n35#3,5:836\n35#3,5:841\n1#4:817\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n*L\n75#1:729,4\n143#1:733,4\n164#1:737,4\n186#1:741,4\n225#1:745,4\n250#1:749,4\n465#1:791,4\n69#1:721,4\n70#1:725,4\n308#1:753,4\n644#1:818,4\n652#1:822,4\n356#1:757,5\n382#1:762,5\n419#1:767,2\n419#1:769,5\n419#1:774\n426#1:775,2\n426#1:777,5\n426#1:782\n430#1:783,2\n430#1:785,5\n430#1:790\n525#1:795,5\n550#1:800,5\n569#1:805,12\n690#1:826,5\n697#1:831,5\n703#1:836,5\n483#1:841,5\n*E\n"})
public final class n0 {
    private static final m f(int i6, List<m> list, int i7, int i8, int i9, o oVar, int i10) {
        m mVar;
        if (list.isEmpty()) {
            mVar = null;
        } else {
            m mVar2 = list.get(0);
            m mVar3 = mVar2;
            float f6 = -Math.abs(p.a(i6, i7, i8, i9, mVar3.getOffset(), mVar3.getIndex(), oVar, i10));
            int lastIndex = CollectionsKt.getLastIndex(list);
            if (1 <= lastIndex) {
                int i11 = 1;
                while (true) {
                    m mVar4 = list.get(i11);
                    m mVar5 = mVar4;
                    float f7 = -Math.abs(p.a(i6, i7, i8, i9, mVar5.getOffset(), mVar5.getIndex(), oVar, i10));
                    if (Float.compare(f6, f7) < 0) {
                        f6 = f7;
                        mVar2 = mVar4;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
            mVar = mVar2;
        }
        return mVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<m> g(h0 h0Var, List<m> list, List<m> list2, List<m> list3, int i6, int i7, int i8, int i9, int i10, j1 j1Var, boolean z6, d dVar, int i11, int i12) throws KotlinNothingValueException {
        ArrayList arrayList;
        int i13 = i10;
        int i14 = i12 + i11;
        int i15 = j1Var == j1.Vertical ? i7 : i6;
        int i16 = 0;
        boolean z7 = i8 < Math.min(i15, i9);
        if (z7) {
            if (!(i13 == 0)) {
                e.c("non-zero pagesScrollOffset=" + i13);
            }
        }
        ArrayList arrayList2 = new ArrayList(list.size() + list2.size() + list3.size());
        if (z7) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                e.a("No extra pages");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i16 < size) {
                iArr[i16] = i12;
                i16++;
            }
            int[] iArr2 = new int[size];
            i.f fVarC = i.a.f3449a.c(h0Var.z0(i11));
            if (j1Var == j1.Vertical) {
                fVarC.b(dVar, i15, iArr, iArr2);
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                fVarC.c(dVar, i15, iArr, t.Ltr, iArr2);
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
                    m mVar = list.get(h(first, z6, size));
                    if (z6) {
                        size2 = (i15 - size2) - mVar.getSize();
                    }
                    mVar.h(size2, i6, i7);
                    arrayList.add(mVar);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            arrayList = arrayList2;
            int size3 = list2.size();
            int i17 = i13;
            for (int i18 = 0; i18 < size3; i18++) {
                m mVar2 = list2.get(i18);
                i17 -= i14;
                mVar2.h(i17, i6, i7);
                arrayList.add(mVar2);
            }
            int size4 = list.size();
            for (int i19 = 0; i19 < size4; i19++) {
                m mVar3 = list.get(i19);
                mVar3.h(i13, i6, i7);
                arrayList.add(mVar3);
                i13 += i14;
            }
            int size5 = list3.size();
            while (i16 < size5) {
                m mVar4 = list3.get(i16);
                mVar4.h(i13, i6, i7);
                arrayList.add(mVar4);
                i13 += i14;
                i16++;
            }
        }
        return arrayList;
    }

    private static final int h(int i6, boolean z6, int i7) {
        return !z6 ? i6 : (i7 - i6) - 1;
    }

    private static final List<m> i(int i6, int i7, int i8, List<Integer> list, Function1<? super Integer, m> function1) {
        int iMin = Math.min(i8, (i7 - i6) - 1) + i6;
        int i9 = i6 + 1;
        ArrayList arrayList = null;
        if (i9 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i9)));
                if (i9 == iMin) {
                    break;
                }
                i9++;
            }
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iIntValue = list.get(i10).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i7) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<m> j(int i6, int i7, List<Integer> list, Function1<? super Integer, m> function1) {
        int iMax = Math.max(0, i6 - i7);
        int i8 = i6 - 1;
        ArrayList arrayList = null;
        if (iMax <= i8) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i8)));
                if (i8 == iMax) {
                    break;
                }
                i8--;
            }
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            int iIntValue = list.get(i9).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final m k(h0 h0Var, int i6, long j6, h0 h0Var2, long j7, j1 j1Var, y1.e.b bVar, y1.e.c cVar, t tVar, boolean z6, int i7, j0<List<v>> j0Var) {
        List<v> list;
        Object objC = h0Var2.c(i6);
        List<v> listB = j0Var.b(i6);
        if (listB != null) {
            list = listB;
        } else {
            List<c0> listC2 = h0Var.c2(i6);
            int size = listC2.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                arrayList.add(listC2.get(i8).n0(j6));
            }
            j0Var.r(i6, arrayList);
            list = arrayList;
        }
        return new m(i6, i7, list, j7, objC, j1Var, bVar, cVar, tVar, z6, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final q0 l(final h0 h0Var, int i6, final h0 h0Var2, int i7, int i8, int i9, int i10, int i11, int i12, long j6, final j1 j1Var, final y1.e.c cVar, final y1.e.b bVar, final boolean z6, final long j7, final int i13, int i14, List<Integer> list, o oVar, final o1<Unit> o1Var, p0 p0Var, Function3<? super Integer, ? super Integer, ? super Function1<? super v.a, Unit>, ? extends e0> function3, final j0<List<v>> j0Var) throws KotlinNothingValueException {
        int i15;
        boolean z7;
        int iMax;
        int i16;
        int i17;
        int i18;
        List<m> arrayList;
        List arrayList2;
        List arrayList3;
        int i19;
        if (!(i8 >= 0)) {
            e.a("negative beforeContentPadding");
        }
        if (!(i9 >= 0)) {
            e.a("negative afterContentPadding");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i13 + i10, 0);
        int iCoerceAtMost = RangesKt.coerceAtMost(i14, i6);
        if (i6 <= 0) {
            return new q0(CollectionsKt.emptyList(), i13, i10, i9, j1Var, -i8, i7 + i9, false, iCoerceAtMost, null, null, 0.0f, 0, false, oVar, (e0) function3.invoke(Integer.valueOf(b.n(j6)), Integer.valueOf(b.m(j6)), new Function1() { // from class: k0.i0
                public final Object invoke(Object obj) {
                    return n0.q((v.a) obj);
                }
            }), false, null, null, p0Var, 393216, null);
        }
        j1 j1Var2 = j1Var;
        j1 j1Var3 = j1.Vertical;
        final long jB = c.b(0, j1Var2 == j1Var3 ? b.l(j6) : i13, 0, j1Var2 != j1Var3 ? b.k(j6) : i13, 5, null);
        int i20 = i11;
        int i21 = i12;
        while (i20 > 0 && i21 > 0) {
            i20--;
            i21 -= iCoerceAtLeast;
        }
        int i22 = i21 * (-1);
        if (i20 >= i6) {
            i20 = i6 - 1;
            i22 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i23 = -i8;
        int i24 = (i10 < 0 ? i10 : 0) + i23;
        int i25 = i22 + i24;
        int iMax2 = 0;
        while (i25 < 0 && i20 > 0) {
            int i26 = i20 - 1;
            m mVarK = k(h0Var, i26, jB, h0Var2, j7, j1Var2, bVar, cVar, h0Var.getLayoutDirection(), z6, i13, j0Var);
            arrayDeque.add(0, mVarK);
            iMax2 = Math.max(iMax2, mVarK.getCrossAxisSize());
            i25 += iCoerceAtLeast;
            i24 = i24;
            i20 = i26;
            j1Var2 = j1Var;
        }
        int i27 = i24;
        int i28 = iMax2;
        if (i25 < i27) {
            i25 = i27;
        }
        int i29 = i25 - i27;
        int i30 = i7 + i9;
        int i31 = i20;
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i30, 0);
        int i32 = -i29;
        int i33 = i31;
        int i34 = 0;
        boolean z8 = false;
        while (i34 < arrayDeque.size()) {
            if (i32 >= iCoerceAtLeast2) {
                arrayDeque.remove(i34);
                Unit unit = Unit.INSTANCE;
                z8 = true;
            } else {
                i33++;
                i32 += iCoerceAtLeast;
                i34++;
            }
        }
        int i35 = i29;
        int iMax3 = i28;
        int i36 = i33;
        boolean z9 = z8;
        while (i36 < i6 && (i32 < iCoerceAtLeast2 || i32 <= 0 || arrayDeque.isEmpty())) {
            int i37 = iCoerceAtLeast2;
            int i38 = i36;
            m mVarK2 = k(h0Var, i38, jB, h0Var2, j7, j1Var, bVar, cVar, h0Var.getLayoutDirection(), z6, i13, j0Var);
            int i39 = i35;
            int i40 = i6 - 1;
            i32 += i38 == i40 ? i13 : iCoerceAtLeast;
            if (i32 > i27 || i38 == i40) {
                iMax3 = Math.max(iMax3, mVarK2.getCrossAxisSize());
                arrayDeque.add(mVarK2);
                i19 = i31;
                i35 = i39;
            } else {
                i19 = i38 + 1;
                i35 = i39 - iCoerceAtLeast;
                Unit unit2 = Unit.INSTANCE;
                z9 = true;
            }
            i36 = i38 + 1;
            i31 = i19;
            iCoerceAtLeast2 = i37;
        }
        int i41 = i35;
        if (i32 < i7) {
            int i42 = i7 - i32;
            i16 = i41 - i42;
            i32 += i42;
            iMax = iMax3;
            i17 = i31;
            while (i16 < i8 && i17 > 0) {
                int i43 = i17 - 1;
                m mVarK3 = k(h0Var, i43, jB, h0Var2, j7, j1Var, bVar, cVar, h0Var.getLayoutDirection(), z6, i13, j0Var);
                arrayDeque.add(0, mVarK3);
                iMax = Math.max(iMax, mVarK3.getCrossAxisSize());
                i16 += iCoerceAtLeast;
                i36 = i36;
                i17 = i43;
            }
            i15 = i36;
            z7 = false;
            if (i16 < 0) {
                i32 += i16;
                i16 = 0;
            }
        } else {
            i15 = i36;
            z7 = false;
            iMax = iMax3;
            i16 = i41;
            i17 = i31;
        }
        if (!(i16 >= 0 ? true : z7)) {
            e.a("invalid currentFirstPageScrollOffset");
        }
        int i44 = iMax;
        int i45 = -i16;
        m mVar = (m) arrayDeque.first();
        if (i8 > 0 || i10 < 0) {
            int size = arrayDeque.size();
            i18 = i45;
            int i46 = 0;
            while (i46 < size && i16 != 0 && iCoerceAtLeast <= i16 && i46 != CollectionsKt.getLastIndex(arrayDeque)) {
                i16 -= iCoerceAtLeast;
                i46++;
                mVar = (m) arrayDeque.get(i46);
            }
        } else {
            i18 = i45;
        }
        int i47 = i16;
        m mVar2 = mVar;
        List<m> listJ = j(i17, iCoerceAtMost, list, new Function1() { // from class: k0.j0
            public final Object invoke(Object obj) {
                return n0.m(h0Var, jB, h0Var2, j7, j1Var, bVar, cVar, z6, i13, j0Var, ((Integer) obj).intValue());
            }
        });
        int iMax4 = i44;
        int i48 = 0;
        for (int size2 = listJ.size(); i48 < size2; size2 = size2) {
            iMax4 = Math.max(iMax4, listJ.get(i48).getCrossAxisSize());
            i48++;
        }
        List<m> listI = i(((m) arrayDeque.last()).getIndex(), i6, iCoerceAtMost, list, new Function1() { // from class: k0.k0
            public final Object invoke(Object obj) {
                return n0.n(h0Var, jB, h0Var2, j7, j1Var, bVar, cVar, z6, i13, j0Var, ((Integer) obj).intValue());
            }
        });
        int size3 = listI.size();
        int iMax5 = iMax4;
        for (int i49 = 0; i49 < size3; i49++) {
            iMax5 = Math.max(iMax5, listI.get(i49).getCrossAxisSize());
        }
        boolean z10 = Intrinsics.areEqual(mVar2, arrayDeque.first()) && listJ.isEmpty() && listI.isEmpty();
        j1 j1Var4 = j1.Vertical;
        int iG = c.g(j6, j1Var == j1Var4 ? iMax5 : i32);
        if (j1Var == j1Var4) {
            iMax5 = i32;
        }
        int iF = c.f(j6, iMax5);
        int i50 = iCoerceAtLeast;
        int i51 = i15;
        int i52 = i32;
        final List<m> listG = g(h0Var, arrayDeque, listJ, listI, iG, iF, i52, i7, i18, j1Var, z6, h0Var, i10, i13);
        if (z10) {
            arrayList = listG;
        } else {
            arrayList = new ArrayList<>(listG.size());
            int size4 = listG.size();
            int i53 = 0;
            while (i53 < size4) {
                m mVar3 = listG.get(i53);
                m mVar4 = mVar3;
                int i54 = i50;
                int i55 = i51;
                if (mVar4.getIndex() >= ((m) arrayDeque.first()).getIndex() && mVar4.getIndex() <= ((m) arrayDeque.last()).getIndex()) {
                    arrayList.add(mVar3);
                }
                i53++;
                i50 = i54;
                i51 = i55;
            }
        }
        int i56 = i50;
        int i57 = i51;
        if (listJ.isEmpty()) {
            arrayList2 = CollectionsKt.emptyList();
        } else {
            arrayList2 = new ArrayList(listG.size());
            int size5 = listG.size();
            for (int i58 = 0; i58 < size5; i58++) {
                m mVar5 = listG.get(i58);
                if (mVar5.getIndex() < ((m) arrayDeque.first()).getIndex()) {
                    arrayList2.add(mVar5);
                }
            }
        }
        List list2 = arrayList2;
        if (listI.isEmpty()) {
            arrayList3 = CollectionsKt.emptyList();
        } else {
            arrayList3 = new ArrayList(listG.size());
            int size6 = listG.size();
            for (int i59 = 0; i59 < size6; i59++) {
                m mVar6 = listG.get(i59);
                if (mVar6.getIndex() > ((m) arrayDeque.last()).getIndex()) {
                    arrayList3.add(mVar6);
                }
            }
        }
        List list3 = arrayList3;
        int i60 = i7 + i8 + i9;
        m mVarF = f(i60, arrayList, i8, i9, i13, oVar, i6);
        return new q0(arrayList, i13, i10, i9, j1Var, i23, i30, z6, iCoerceAtMost, mVar2, mVarF, i56 == 0 ? 0.0f : RangesKt.coerceIn((oVar.a(i60, i13, i8, i9, mVarF != null ? mVarF.getIndex() : 0, i6) - (mVarF != null ? mVarF.getOffset() : 0)) / i56, -0.5f, 0.5f), i47, i57 < i6 || i52 > i7, oVar, (e0) function3.invoke(Integer.valueOf(iG), Integer.valueOf(iF), new Function1() { // from class: k0.l0
            public final Object invoke(Object obj) {
                return n0.o(o1Var, listG, (v.a) obj);
            }
        }), z9, list2, list3, p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m m(h0 h0Var, long j6, h0 h0Var2, long j7, j1 j1Var, y1.e.b bVar, y1.e.c cVar, boolean z6, int i6, j0 j0Var, int i7) {
        return k(h0Var, i7, j6, h0Var2, j7, j1Var, bVar, cVar, h0Var.getLayoutDirection(), z6, i6, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m n(h0 h0Var, long j6, h0 h0Var2, long j7, j1 j1Var, y1.e.b bVar, y1.e.c cVar, boolean z6, int i6, j0 j0Var, int i7) {
        return k(h0Var, i7, j6, h0Var2, j7, j1Var, bVar, cVar, h0Var.getLayoutDirection(), z6, i6, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(o1 o1Var, final List list, v.a aVar) {
        aVar.n0(new Function1() { // from class: k0.m0
            public final Object invoke(Object obj) {
                return n0.p(list, (v.a) obj);
            }
        });
        n1.a(o1Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(List list, v.a aVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((m) list.get(i6)).g(aVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(v.a aVar) {
        return Unit.INSTANCE;
    }
}
