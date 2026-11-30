package j3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u001aG\u0010\u0007\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u0013\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u0000*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\t*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0018\u00010\u0000\"\u0004\b\u0000\u0010\u00172\u0016\u0010\u0018\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\"\"\u0014\u0010%\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"", "Lj3/e$d;", "Lj3/p2;", "spanStyles", "Lj3/h0;", "paragraphStyles", "Lj3/e$a;", "e", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lj3/e;", "defaultParagraphStyle", "k", "(Lj3/e;Lj3/h0;)Ljava/util/List;", "", "start", "end", "Lkotlin/Function1;", "", "predicate", "h", "(Lj3/e;IILkotlin/jvm/functions/Function1;)Ljava/util/List;", "l", "(Lj3/e;II)Lj3/e;", "T", "ranges", "g", "(Ljava/util/List;II)Ljava/util/List;", "lStart", "lEnd", "rStart", "rEnd", "j", "(IIII)Z", "f", "()Lj3/e;", "a", "Lj3/e;", "EmptyAnnotatedString", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1616:1\n35#2,5:1617\n35#2,5:1622\n35#2,5:1628\n251#2,2:1633\n35#2,3:1635\n39#2:1658\n253#2:1659\n231#2,2:1660\n35#2,5:1662\n233#2:1667\n251#2,2:1668\n35#2,5:1670\n253#2:1675\n151#2,2:1676\n35#2,5:1678\n153#2:1683\n251#2,2:1688\n35#2,5:1690\n253#2:1695\n1053#3:1627\n101#4,10:1638\n101#4,10:1648\n118#5,4:1684\n1#6:1696\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1065#1:1617,5\n1066#1:1622,5\n1108#1:1628,5\n1218#1:1633,2\n1218#1:1635,3\n1218#1:1658\n1218#1:1659\n1244#1:1660,2\n1244#1:1662,5\n1244#1:1667\n1247#1:1668,2\n1247#1:1670,5\n1247#1:1675\n1280#1:1676,2\n1280#1:1678,5\n1280#1:1683\n1530#1:1688,2\n1530#1:1690,5\n1530#1:1695\n1101#1:1627\n1221#1:1638,10\n1222#1:1648,10\n1524#1:1684,4\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final e f16940a;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,102:1\n1101#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t5, T t6) {
            return ComparisonsKt.compareValues(Integer.valueOf(((e.Range) t5).h()), Integer.valueOf(((e.Range) t6).h()));
        }
    }

    static {
        List list = null;
        f16940a = new e("", list, 2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<e.Range<? extends e.a>> e(List<e.Range<SpanStyle>> list, List<e.Range<ParagraphStyle>> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(list.get(i6));
        }
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            arrayList.add(list2.get(i7));
        }
        return arrayList;
    }

    @NotNull
    public static final e f() {
        return f16940a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<e.Range<T>> g(List<? extends e.Range<? extends T>> list, int i6, int i7) {
        if (!(i6 <= i7)) {
            p3.a.a("start (" + i6 + ") should be less than or equal to end (" + i7 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            e.Range<? extends T> range = list.get(i8);
            if (j(i6, i7, range.h(), range.f())) {
                arrayList.add(new e.Range(range.g(), Math.max(i6, range.h()) - i6, Math.min(i7, range.f()) - i6, range.getTag()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List<e.Range<? extends e.a>> h(e eVar, int i6, int i7, Function1<? super e.a, Boolean> function1) {
        List<e.Range<? extends e.a>> listC;
        if (i6 == i7 || (listC = eVar.c()) == null) {
            return null;
        }
        if (i6 != 0 || i7 < eVar.getText().length()) {
            ArrayList arrayList = new ArrayList(listC.size());
            int size = listC.size();
            for (int i8 = 0; i8 < size; i8++) {
                e.Range<? extends e.a> range = listC.get(i8);
                if ((function1 != null ? ((Boolean) function1.invoke(range.g())).booleanValue() : true) && j(i6, i7, range.h(), range.f())) {
                    arrayList.add(new e.Range(range.g(), RangesKt.coerceIn(range.h(), i6, i7) - i6, RangesKt.coerceIn(range.f(), i6, i7) - i6, range.getTag()));
                }
            }
            return arrayList;
        }
        if (function1 == null) {
            return listC;
        }
        ArrayList arrayList2 = new ArrayList(listC.size());
        int size2 = listC.size();
        for (int i9 = 0; i9 < size2; i9++) {
            e.Range<? extends e.a> range2 = listC.get(i9);
            if (((Boolean) function1.invoke(range2.g())).booleanValue()) {
                arrayList2.add(range2);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ List i(e eVar, int i6, int i7, Function1 function1, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            function1 = null;
        }
        return h(eVar, i6, i7, function1);
    }

    public static final boolean j(int i6, int i7, int i8, int i9) {
        return ((i6 < i9) & (i8 < i7)) | (((i6 == i7) | (i8 == i9)) & (i6 == i8));
    }

    @NotNull
    public static final List<e.Range<ParagraphStyle>> k(@NotNull e eVar, @NotNull ParagraphStyle h0Var) {
        List listEmptyList;
        List<e.Range<ParagraphStyle>> listG = eVar.g();
        if (listG == null || (listEmptyList = CollectionsKt.sortedWith(listG, new a())) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int size = listEmptyList.size();
        int iF = 0;
        for (int i6 = 0; i6 < size; i6++) {
            e.Range range = (e.Range) listEmptyList.get(i6);
            e.Range rangeE = e.Range.e(range, h0Var.l((ParagraphStyle) range.g()), 0, 0, null, 14, null);
            while (iF < rangeE.h() && !arrayDeque.isEmpty()) {
                e.Range range2 = (e.Range) arrayDeque.last();
                if (rangeE.h() < range2.f()) {
                    arrayList.add(new e.Range(range2.g(), iF, rangeE.h()));
                    iF = rangeE.h();
                } else {
                    arrayList.add(new e.Range(range2.g(), iF, range2.f()));
                    iF = range2.f();
                    while (!arrayDeque.isEmpty() && iF == ((e.Range) arrayDeque.last()).f()) {
                        arrayDeque.removeLast();
                    }
                }
            }
            if (iF < rangeE.h()) {
                arrayList.add(new e.Range(h0Var, iF, rangeE.h()));
                iF = rangeE.h();
            }
            e.Range range3 = (e.Range) arrayDeque.lastOrNull();
            if (range3 == null) {
                arrayDeque.add(new e.Range(rangeE.g(), rangeE.h(), rangeE.f()));
            } else if (range3.h() == rangeE.h() && range3.f() == rangeE.f()) {
                arrayDeque.removeLast();
                arrayDeque.add(new e.Range(((ParagraphStyle) range3.g()).l((ParagraphStyle) rangeE.g()), rangeE.h(), rangeE.f()));
            } else if (range3.h() == range3.f()) {
                arrayList.add(new e.Range(range3.g(), range3.h(), range3.f()));
                arrayDeque.removeLast();
                arrayDeque.add(new e.Range(rangeE.g(), rangeE.h(), rangeE.f()));
            } else {
                if (range3.f() < rangeE.f()) {
                    throw new IllegalArgumentException();
                }
                arrayDeque.add(new e.Range(((ParagraphStyle) range3.g()).l((ParagraphStyle) rangeE.g()), rangeE.h(), rangeE.f()));
            }
        }
        while (iF <= eVar.getText().length() && !arrayDeque.isEmpty()) {
            e.Range range4 = (e.Range) arrayDeque.last();
            arrayList.add(new e.Range(range4.g(), iF, range4.f()));
            iF = range4.f();
            while (!arrayDeque.isEmpty() && iF == ((e.Range) arrayDeque.last()).f()) {
                arrayDeque.removeLast();
            }
        }
        if (iF < eVar.getText().length()) {
            arrayList.add(new e.Range(h0Var, iF, eVar.getText().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new e.Range(h0Var, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l(e eVar, int i6, int i7) {
        String strSubstring;
        if (i6 != i7) {
            strSubstring = eVar.getText().substring(i6, i7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List<e.Range<? extends e.a>> listH = h(eVar, i6, i7, new Function1() { // from class: j3.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.m((e.a) obj));
            }
        });
        if (listH == null) {
            listH = CollectionsKt.emptyList();
        }
        return new e(strSubstring, listH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(e.a aVar) {
        return !(aVar instanceof ParagraphStyle);
    }
}
