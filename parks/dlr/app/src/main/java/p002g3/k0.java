package p002g3;

import androidx.collection.r;
import androidx.collection.s;
import h2.g;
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
import org.jetbrains.annotations.NotNull;
import x3.t;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aO\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00000\tj\b\u0012\u0004\u0012\u00020\u0000`\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u001b\u001a\u00020\u00022:\u0010\u0019\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u00160\tj\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u0016`\n2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00000\u001ej\b\u0012\u0004\u0012\u00020\u0000`\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006'"}, d2 = {"Lg3/v;", "Lkotlin/Function1;", "", "isVisible", "isFocusableContainer", "", "listToSort", "f", "(Lg3/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "geometryList", "Landroidx/collection/j0;", "containerMapToChildren", "", "b", "(Lg3/v;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/collection/j0;)V", "parentListToSort", "Landroidx/collection/r;", "containerChildrenMapping", "d", "(Lg3/v;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/collection/r;)Ljava/util/List;", "Lkotlin/Pair;", "Lh2/g;", "", "rowGroupings", "node", "c", "(Ljava/util/ArrayList;Lg3/v;)Z", "", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "a", "[Ljava/util/Comparator;", "semanticComparators", "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "UnmergedConfigComparator", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsSort.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,270:1\n35#2,5:271\n35#2,5:276\n35#2,5:281\n*S KotlinDebug\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n47#1:271,5\n78#1:276,5\n125#1:281,5\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Comparator<v>[] f11658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Function2<v, v, Integer> f11659b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0004"}, d2 = {"Lg3/v;", "a", "b", "", "(Lg3/v;Lg3/v;)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<v, v, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f11660l = new a();

        /* JADX INFO: renamed from: g3.k0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0153a extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0153a f11661l = new C0153a();

            C0153a() {
                super(0);
            }

            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final b f11662l = new b();

            b() {
                super(0);
            }

            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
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
            a0 a0Var = a0.f11569a;
            return Integer.valueOf(Float.compare(((Number) unmergedConfig.l(a0Var.N(), C0153a.f11661l)).floatValue(), ((Number) vVar2.getUnmergedConfig().l(a0Var.N(), b.f11662l)).floatValue()));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f11663l = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m61invoke() {
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,158:1\n206#2:159\n*E\n"})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f11664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f11665b;

        public c(Comparator comparator, Comparator comparator2) {
            this.f11664a = comparator;
            this.f11665b = comparator2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t5, T t6) {
            int iCompare = this.f11664a.compare(t5, t6);
            return iCompare != 0 ? iCompare : this.f11665b.compare(((v) t5).getLayoutNode(), ((v) t6).getLayoutNode());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,145:1\n208#2:146\n*E\n"})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f11666a;

        public d(Comparator comparator) {
            this.f11666a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t5, T t6) {
            int iCompare = this.f11666a.compare(t5, t6);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((v) t5).getId()), Integer.valueOf(((v) t6).getId()));
        }
    }

    static {
        Comparator<v>[] comparatorArr = new Comparator[2];
        int i6 = 0;
        while (i6 < 2) {
            comparatorArr[i6] = new d(new c(i6 == 0 ? k.f11657a : h.f11639a, j0.INSTANCE.b()));
            i6++;
        }
        f11658a = comparatorArr;
        f11659b = a.f11660l;
    }

    private static final void b(v vVar, ArrayList<v> arrayList, Function1<? super v, Boolean> function1, Function1<? super v, Boolean> function2, androidx.collection.j0<List<v>> j0Var) {
        boolean zBooleanValue = ((Boolean) vVar.getUnmergedConfig().l(a0.f11569a.w(), b.f11663l)).booleanValue();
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
        boolean z5 = top >= bottom;
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int i6 = 0;
            while (true) {
                g gVar = (g) arrayList.get(i6).getFirst();
                boolean z6 = gVar.getTop() >= gVar.getBottom();
                if (!z5 && !z6 && Math.max(top, gVar.getTop()) < Math.min(bottom, gVar.getBottom())) {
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

    @NotNull
    public static final List<v> d(@NotNull v vVar, @NotNull List<v> list, @NotNull Function1<? super v, Boolean> function1, @NotNull r<List<v>> rVar) {
        int size = 0;
        char c6 = vVar.r().getLayoutDirection() == t.Rtl ? (char) 1 : (char) 0;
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
        CollectionsKt.sortWith(arrayList, l0.f11670a);
        ArrayList arrayList2 = new ArrayList();
        Comparator<v> comparator = f11658a[c6 ^ 1];
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Pair pair = (Pair) arrayList.get(i7);
            CollectionsKt.sortWith((List) pair.getSecond(), comparator);
            arrayList2.addAll((Collection) pair.getSecond());
        }
        final Function2<v, v, Integer> function2 = f11659b;
        CollectionsKt.sortWith(arrayList2, new Comparator() { // from class: g3.j0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return k0.e(function2, obj, obj2);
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

    @NotNull
    public static final List<v> f(@NotNull v vVar, @NotNull Function1<? super v, Boolean> function1, @NotNull Function1<? super v, Boolean> function2, @NotNull List<v> list) {
        androidx.collection.j0 j0VarC = s.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            b(list.get(i6), arrayList, function1, function2, j0VarC);
        }
        return d(vVar, arrayList, function2, j0VarC);
    }
}
