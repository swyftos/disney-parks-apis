package a3;

import h2.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002g3.a0;
import p002g3.c;
import p002g3.o;
import p002g3.p;
import p002g3.v;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00160\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001b\u001a\u00020\b*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lg3/v;", "node", "Ly4/j;", "info", "", "d", "(Lg3/v;Ly4/j;)V", "e", "", "b", "(Lg3/v;)Z", "", "items", "a", "(Ljava/util/List;)Z", "Lg3/b;", "Ly4/j$g;", "kotlin.jvm.PlatformType", "f", "(Lg3/b;)Ly4/j$g;", "Lg3/c;", "itemNode", "Ly4/j$h;", "g", "(Lg3/c;Lg3/v;)Ly4/j$h;", "c", "(Lg3/b;)Z", "isLazyCollection", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,158:1\n35#2,5:159\n35#2,5:164\n368#2,7:169\n375#2,3:186\n399#2,6:189\n65#3:176\n69#3:179\n71#3:195\n65#3:196\n73#3:199\n69#3:200\n60#4:177\n70#4:180\n53#4,3:183\n60#4:197\n70#4:201\n22#5:178\n22#5:181\n22#5:198\n30#6:182\n*S KotlinDebug\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n*L\n43#1:159,5\n87#1:164,5\n124#1:169,7\n124#1:186,3\n133#1:189,6\n126#1:176\n127#1:179\n130#1:195\n130#1:196\n130#1:199\n130#1:200\n126#1:177\n127#1:180\n125#1:183,3\n130#1:197\n130#1:201\n126#1:178\n127#1:181\n130#1:198\n125#1:182\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a3.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0005a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0005a f622l = new C0005a();

        C0005a() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m1invoke() {
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f623l = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m2invoke() {
            return Boolean.FALSE;
        }
    }

    private static final boolean a(List<v> list) {
        List listEmptyList;
        long packedValue;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            v vVar = list.get(0);
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i6 = 0;
            while (i6 < lastIndex) {
                i6++;
                v vVar2 = list.get(i6);
                v vVar3 = vVar2;
                v vVar4 = vVar;
                arrayList.add(e.d(e.e((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (vVar4.k().g() >> 32)) - Float.intBitsToFloat((int) (vVar3.k().g() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (vVar4.k().g() & 4294967295L)) - Float.intBitsToFloat((int) (vVar3.k().g() & 4294967295L))))) & 4294967295L))));
                vVar = vVar2;
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList.size() == 1) {
            packedValue = ((e) CollectionsKt.first(listEmptyList)).getPackedValue();
        } else {
            if (listEmptyList.isEmpty()) {
                z3.b.g("Empty collection can't be reduced.");
            }
            Object objFirst = CollectionsKt.first(listEmptyList);
            int lastIndex2 = CollectionsKt.getLastIndex(listEmptyList);
            if (1 <= lastIndex2) {
                int i7 = 1;
                while (true) {
                    objFirst = e.d(e.q(((e) objFirst).getPackedValue(), ((e) listEmptyList.get(i7)).getPackedValue()));
                    if (i7 == lastIndex2) {
                        break;
                    }
                    i7++;
                }
            }
            packedValue = ((e) objFirst).getPackedValue();
        }
        return Float.intBitsToFloat((int) (4294967295L & packedValue)) < Float.intBitsToFloat((int) (packedValue >> 32));
    }

    public static final boolean b(@NotNull v vVar) {
        o oVarP = vVar.p();
        a0 a0Var = a0.f11569a;
        return (p.a(oVarP, a0Var.a()) == null && p.a(vVar.p(), a0Var.E()) == null) ? false : true;
    }

    private static final boolean c(p002g3.b bVar) {
        return bVar.getRowCount() < 0 || bVar.getColumnCount() < 0;
    }

    public static final void d(@NotNull v vVar, @NotNull j jVar) {
        o oVarP = vVar.p();
        a0 a0Var = a0.f11569a;
        p002g3.b bVar = (p002g3.b) p.a(oVarP, a0Var.a());
        if (bVar != null) {
            jVar.s0(f(bVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (p.a(vVar.p(), a0Var.E()) != null) {
            List<v> listV = vVar.v();
            int size = listV.size();
            for (int i6 = 0; i6 < size; i6++) {
                v vVar2 = listV.get(i6);
                if (vVar2.p().g(a0.f11569a.F())) {
                    arrayList.add(vVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        jVar.s0(j.g.e(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void e(@NotNull v vVar, @NotNull j jVar) {
        o oVarP = vVar.p();
        a0 a0Var = a0.f11569a;
        c cVar = (c) p.a(oVarP, a0Var.b());
        if (cVar != null) {
            jVar.t0(g(cVar, vVar));
        }
        v vVarT = vVar.t();
        if (vVarT == null || p.a(vVarT.p(), a0Var.E()) == null) {
            return;
        }
        p002g3.b bVar = (p002g3.b) p.a(vVarT.p(), a0Var.a());
        if ((bVar == null || !c(bVar)) && vVar.p().g(a0Var.F())) {
            ArrayList arrayList = new ArrayList();
            List<v> listV = vVarT.v();
            int size = listV.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                v vVar2 = listV.get(i7);
                if (vVar2.p().g(a0.f11569a.F())) {
                    arrayList.add(vVar2);
                    if (vVar2.getLayoutNode().B0() < vVar.getLayoutNode().B0()) {
                        i6++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            j.h hVarA = j.h.a(zA ? 0 : i6, 1, zA ? i6 : 0, 1, false, ((Boolean) vVar.p().l(a0.f11569a.F(), C0005a.f622l)).booleanValue());
            if (hVarA != null) {
                jVar.t0(hVarA);
            }
        }
    }

    private static final j.g f(p002g3.b bVar) {
        return j.g.e(bVar.getRowCount(), bVar.getColumnCount(), false, 0);
    }

    private static final j.h g(c cVar, v vVar) {
        return j.h.a(cVar.getRowIndex(), cVar.getRowSpan(), cVar.getColumnIndex(), cVar.getColumnSpan(), false, ((Boolean) vVar.p().l(a0.f11569a.F(), b.f623l)).booleanValue());
    }
}
