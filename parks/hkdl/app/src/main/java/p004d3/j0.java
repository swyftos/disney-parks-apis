package p004d3;

import androidx.collection.r;
import androidx.collection.s;
import e2.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aO\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00000\tj\b\u0012\u0004\u0012\u00020\u0000`\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u001b\u001a\u00020\u00022:\u0010\u0019\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u00160\tj\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u0016`\n2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00000\u001ej\b\u0012\u0004\u0012\u00020\u0000`\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006'"}, d2 = {"Ld3/v;", "Lkotlin/Function1;", "", "isVisible", "isFocusableContainer", "", "listToSort", "f", "(Ld3/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "geometryList", "Landroidx/collection/j0;", "containerMapToChildren", "", "b", "(Ld3/v;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/collection/j0;)V", "parentListToSort", "Landroidx/collection/r;", "containerChildrenMapping", "d", "(Ld3/v;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/collection/r;)Ljava/util/List;", "Lkotlin/Pair;", "Le2/g;", "", "rowGroupings", "node", "c", "(Ljava/util/ArrayList;Ld3/v;)Z", "", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "a", "[Ljava/util/Comparator;", "semanticComparators", "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "UnmergedConfigComparator", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsSort.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,270:1\n35#2,5:271\n35#2,5:276\n35#2,5:281\n*S KotlinDebug\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n47#1:271,5\n78#1:276,5\n125#1:281,5\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<v>[] f11806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2<v, v, Integer> f11807b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0004"}, d2 = {"Ld3/v;", "a", "b", "", "(Ld3/v;Ld3/v;)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<v, v, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11808a = new a();

        /* JADX INFO: renamed from: d3.j0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0166a extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0166a f11809a = new C0166a();

            C0166a() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f11810a = new b();

            b() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(v vVar, v vVar2) {
            o unmergedConfig = vVar.getUnmergedConfig();
            a0 a0Var = a0.f11719a;
            return Integer.valueOf(Float.compare(((Number) unmergedConfig.m(a0Var.N(), C0166a.f11809a)).floatValue(), ((Number) vVar2.getUnmergedConfig().m(a0Var.N(), b.f11810a)).floatValue()));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11811a = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m57invoke() {
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,158:1\n206#2:159\n*E\n"})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f11812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f11813b;

        public c(Comparator comparator, Comparator comparator2) {
            this.f11812a = comparator;
            this.f11813b = comparator2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            int iCompare = this.f11812a.compare(t6, t7);
            return iCompare != 0 ? iCompare : this.f11813b.compare(((v) t6).getLayoutNode(), ((v) t7).getLayoutNode());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,145:1\n208#2:146\n*E\n"})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f11814a;

        public d(Comparator comparator) {
            this.f11814a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            int iCompare = this.f11814a.compare(t6, t7);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((v) t6).getId()), Integer.valueOf(((v) t7).getId()));
        }
    }

    static {
        Comparator<v>[] comparatorArr = new Comparator[2];
        int i6 = 0;
        while (i6 < 2) {
            comparatorArr[i6] = new d(new c(i6 == 0 ? k.f11815a : h.f11788a, w2.j0.INSTANCE.b()));
            i6++;
        }
        f11806a = comparatorArr;
        f11807b = a.f11808a;
    }

    private static final void b(v vVar, ArrayList<v> arrayList, Function1<? super v, Boolean> function1, Function1<? super v, Boolean> function2, androidx.collection.j0<List<v>> j0Var) {
        boolean zBooleanValue = ((Boolean) vVar.getUnmergedConfig().m(a0.f11719a.w(), b.f11811a)).booleanValue();
        if ((zBooleanValue || ((Boolean) function2.invoke(vVar)).booleanValue()) && ((Boolean) function1.invoke(vVar)).booleanValue()) {
            arrayList.add(vVar);
        }
        if (zBooleanValue) {
            j0Var.r(vVar.getId(), f(vVar, function1, function2, vVar.m()));
            return;
        }
        List<v> listM = vVar.m();
        int size = listM.size();
        for (int i6 = 0; i6 < size; i6++) {
            b(listM.get(i6), arrayList, function1, function2, j0Var);
        }
    }

    private static final boolean c(ArrayList<Pair<g, List<v>>> arrayList, v vVar) {
        float top = vVar.l().getTop();
        float bottom = vVar.l().getBottom();
        boolean z6 = top >= bottom;
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int i6 = 0;
            while (true) {
                g gVar = (g) arrayList.get(i6).getFirst();
                boolean z7 = gVar.getTop() >= gVar.getBottom();
                if (!z6 && !z7 && Math.max(top, gVar.getTop()) < Math.min(bottom, gVar.getBottom())) {
                    arrayList.set(i6, new Pair<>(gVar.o(0.0f, top, Float.POSITIVE_INFINITY, bottom), arrayList.get(i6).getSecond()));
                    ((List) arrayList.get(i6).getSecond()).add(vVar);
                    return true;
                }
                if (i6 != lastIndex) {
                    i6++;
                }
            }
        }
        return false;
    }

    public static final List<v> d(v vVar, List<v> list, Function1<? super v, Boolean> function1, r<List<v>> rVar) {
        int size = 0;
        char c7 = vVar.r().getLayoutDirection() == t.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int lastIndex = CollectionsKt.getLastIndex(list);
        if (lastIndex >= 0) {
            int i6 = 0;
            while (true) {
                v vVar2 = list.get(i6);
                if (i6 == 0 || !c(arrayList, vVar2)) {
                    arrayList.add(new Pair(vVar2.l(), CollectionsKt.mutableListOf(new v[]{vVar2})));
                }
                if (i6 == lastIndex) {
                    break;
                }
                i6++;
            }
        }
        CollectionsKt.sortWith(arrayList, k0.f11816a);
        ArrayList arrayList2 = new ArrayList();
        Comparator<v> comparator = f11806a[c7 ^ 1];
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Pair pair = (Pair) arrayList.get(i7);
            CollectionsKt.sortWith((List) pair.getSecond(), comparator);
            arrayList2.addAll((Collection) pair.getSecond());
        }
        final Function2<v, v, Integer> function2 = f11807b;
        CollectionsKt.sortWith(arrayList2, new Comparator() { // from class: d3.i0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return j0.e(function2, obj, obj2);
            }
        });
        while (size <= CollectionsKt.getLastIndex(arrayList2)) {
            List<v> listB = rVar.b(((v) arrayList2.get(size)).getId());
            if (listB != null) {
                if (((Boolean) function1.invoke(arrayList2.get(size))).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, listB);
                size += listB.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static final List<v> f(v vVar, Function1<? super v, Boolean> function1, Function1<? super v, Boolean> function2, List<v> list) {
        androidx.collection.j0 j0VarC = s.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            b(list.get(i6), arrayList, function1, function2, j0VarC);
        }
        return d(vVar, arrayList, function2, j0VarC);
    }
}
