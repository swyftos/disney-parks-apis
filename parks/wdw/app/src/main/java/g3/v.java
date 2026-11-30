package g3;

import android.graphics.Rect;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h2.d;
import h2.e;
import h2.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import li.b;
import org.jetbrains.annotations.Nullable;
import x2.h0;
import z2.j0;

/* JADX INFO: renamed from: ki.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\t\u001a'\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lg3/v;", "rootNode", "Lh2/e;", "targetCoordinates", "Lui/d;", "c", "(Lg3/v;Lh2/e;)Lui/d;", "b", "d", "(Lg3/v;)Lui/d;", "node", "a", ResidentOffersDataFactory.EMPTY_STRING, "Lx2/h0;", "modifierInfos", "Lki/a;", "classNameResolver", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Ljava/util/List;Lki/a;)Z", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollerProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollerProvider.kt\ncom/contentsquare/android/compose/analytics/scroller/ScrollerProviderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1#2:101\n1747#3,3:102\n*S KotlinDebug\n*F\n+ 1 ScrollerProvider.kt\ncom/contentsquare/android/compose/analytics/scroller/ScrollerProviderKt\n*L\n92#1:102,3\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: ki.c$a */
    public static final class a extends Lambda implements Function1<d, g3.v> {
        public static final a l = new a();

        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            d dVar = (d) obj;
            Intrinsics.checkNotNullParameter(dVar, "node");
            return dVar.g();
        }
    }

    @Nullable
    public static final ui.d a(g3.v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "node");
        o oVarP = vVar.p();
        a0 a0Var = a0.a;
        l lVar = (l) p.a(oVarP, a0Var.O());
        o oVarP2 = vVar.p();
        n nVar = n.a;
        g3.a aVar = (g3.a) p.a(oVarP2, nVar.u());
        Function2 function2 = aVar != null ? (Function2) aVar.a() : null;
        if (lVar == null || function2 == null) {
            return null;
        }
        boolean zF = f(vVar.r().x(), null, 2, null);
        b bVar = (b) p.a(vVar.p(), a0Var.a());
        int iMax = Math.max(bVar != null ? bVar.a() : 0, zF ? 1 : 0);
        g3.a aVar2 = (g3.a) p.a(vVar.p(), nVar.w());
        Function1 function1 = aVar2 != null ? (Function1) aVar2.a() : null;
        g gVarL = vVar.l();
        Rect rect = new Rect((int) gVarL.i(), (int) gVarL.l(), (int) gVarL.j(), (int) gVarL.e());
        return (iMax != 1 || function1 == null) ? new b(String.valueOf(vVar.r().w()), rect, lVar, function2) : new li.a(function1, function2, lVar, rect, j0.b(vVar));
    }

    private static final ui.d b(g3.v vVar, e eVar) {
        if (eVar == null) {
            return null;
        }
        Iterator it = SequencesKt.mapNotNull(CollectionsKt.asSequence(gj.g.l(new h2.a().c(j0.b(vVar), eVar.t()))), a.l).iterator();
        while (it.hasNext()) {
            ui.d dVarA = a((g3.v) it.next());
            if (dVarA != null) {
                return dVarA;
            }
        }
        return null;
    }

    @Nullable
    public static final ui.d c(g3.v vVar, e eVar) {
        Intrinsics.checkNotNullParameter(vVar, "rootNode");
        ui.d dVarB = b(vVar, eVar);
        return dVarB == null ? d(vVar) : dVarB;
    }

    private static final ui.d d(g3.v vVar) {
        ui.d dVarA = a(vVar);
        if (dVarA != null) {
            return dVarA;
        }
        Iterator it = vVar.m().iterator();
        while (it.hasNext()) {
            ui.d dVarD = d((g3.v) it.next());
            if (dVarD != null) {
                return dVarD;
            }
        }
        return null;
    }

    public static final boolean e(List<h0> list, g3.a aVar) {
        Intrinsics.checkNotNullParameter(list, "modifierInfos");
        Intrinsics.checkNotNullParameter(aVar, "classNameResolver");
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith$default((String) aVar.invoke(((h0) it.next()).b()), "LazyLayout", false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean f(List list, g3.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = new b();
        }
        return e(list, aVar);
    }
}
