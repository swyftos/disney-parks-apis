package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import g3.Placeholder;
import g3.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import u2.c0;
import u2.d0;
import u2.e0;
import u3.b;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u001aa\u0010\r\u001a:\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u00060\u0005*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\"\u0010\u0013\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\"L\u0010\u0018\u001a:\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017*\u0018\b\u0000\u0010\u0019\"\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0012\u0004\u0012\u00020\b0\u0007*0\b\u0000\u0010\u001a\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u00072\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007¨\u0006\u001b"}, d2 = {"Lg3/e;", "", "", "Lo0/d2;", "inlineContent", "Lkotlin/Pair;", "", "Lg3/e$d;", "Lg3/e0;", "Landroidx/compose/foundation/text/PlaceholderRange;", "Lkotlin/Function1;", "", "Landroidx/compose/foundation/text/InlineContentRange;", "e", "(Lg3/e;Ljava/util/Map;)Lkotlin/Pair;", "", "d", "(Lg3/e;)Z", "text", "inlineContents", "b", "(Lg3/e;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "a", "Lkotlin/Pair;", "EmptyInlineContent", "PlaceholderRange", "InlineContentRange", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,81:1\n35#2,5:82\n35#2,3:87\n39#2:129\n1282#3,6:90\n80#4:96\n78#4,8:97\n87#4,3:114\n90#4,2:123\n94#4:128\n391#5,9:105\n400#5,3:125\n4360#6,6:117\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n*L\n47#1:82,5\n69#1:87,3\n69#1:129\n70#1:90,6\n70#1:96\n70#1:97,8\n70#1:114,3\n70#1:123,2\n70#1:128\n70#1:105,9\n70#1:125,3\n70#1:117,6\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pair<List<e.Range<Placeholder>>, List<e.Range<Function3<String, Composer, Integer, Unit>>>> f20072a = new Pair<>(CollectionsKt.emptyList(), CollectionsKt.emptyList());

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,81:1\n151#2,2:82\n35#2,5:84\n153#2:89\n35#2,5:90\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n*L\n71#1:82,2\n71#1:84,5\n71#1:89\n73#1:90,5\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20073a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, v.a aVar) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                v.a.R(aVar, (v) list.get(i6), 0, 0, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(list.get(i6).n0(j6));
            }
            return m.q1(mVar, b.l(j6), b.k(j6), null, new Function1() { // from class: o0.h
                public final Object invoke(Object obj) {
                    return i.a.d(arrayList, (v.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(final e eVar, final List<e.Range<Function3<String, Composer, Integer, Unit>>> list, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1794596951);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(list) ? 32 : 16;
        }
        int i8 = 0;
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (d.P()) {
                d.Y(-1794596951, i7, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:67)");
            }
            int size = list.size();
            int i9 = 0;
            while (i9 < size) {
                e.Range<Function3<String, Composer, Integer, Unit>> range = list.get(i9);
                Function3<String, Composer, Integer, Unit> function3A = range.a();
                int start = range.getStart();
                int end = range.getEnd();
                Object objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = a.f20073a;
                    composerD.I(objO);
                }
                d0 d0Var = (d0) objO;
                Modifier.Companion companion = Modifier.INSTANCE;
                int iHashCode = Long.hashCode(g.b(composerD, i8));
                p008k1.c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, companion);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                int i10 = i8;
                q3.b(composerA, d0Var, companion2.e());
                q3.b(composerA, c0VarI, companion2.g());
                Function2<w2.g, Integer, Unit> function2B = companion2.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, companion2.f());
                function3A.invoke(eVar.subSequence(start, end).getText(), composerD, Integer.valueOf(i10));
                composerD.l();
                i9++;
                i8 = i10;
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.g
                public final Object invoke(Object obj, Object obj2) {
                    return i.c(eVar, list, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(e eVar, List list, int i6, Composer composer, int i7) {
        b(eVar, list, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean d(e eVar) {
        return eVar.q("androidx.compose.foundation.text.inlineContent", 0, eVar.getText().length());
    }

    public static final Pair<List<e.Range<Placeholder>>, List<e.Range<Function3<String, Composer, Integer, Unit>>>> e(e eVar, Map<String, d2> map) {
        if (map == null || map.isEmpty()) {
            return f20072a;
        }
        List<e.Range<String>> listK = eVar.k("androidx.compose.foundation.text.inlineContent", 0, eVar.getText().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listK.size();
        for (int i6 = 0; i6 < size; i6++) {
            e.Range<String> range = listK.get(i6);
            d2 d2Var = map.get(range.g());
            if (d2Var != null) {
                arrayList.add(new e.Range(d2Var.getPlaceholder(), range.h(), range.f()));
                arrayList2.add(new e.Range(d2Var.a(), range.h(), range.f()));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }
}
