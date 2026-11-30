package h2;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.a0;
import g3.j;
import g3.o;
import g3.p;
import g3.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.e;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001a\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000eH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$JM\u0010&\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00042\u0006\u0010%\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lfi/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "T", "parent", "Lfi/d;", "currentLayoutNode", "Lh2/g;", "parentBounds", ResidentOffersDataFactory.EMPTY_STRING, "indexInParent", ResidentOffersDataFactory.EMPTY_STRING, "clipToParent", "Lh2/e;", "offset", "isForSessionReplay", "Lfi/b;", "callback", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Ljava/lang/Object;Lfi/d;Lh2/g;IZJZLfi/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "nodesPath", "node", "targetCoordinates", "a", "(Ljava/util/List;Lfi/d;J)V", "Lg3/v;", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lg3/v;)Ljava/lang/String;", "fullSizeRect", "clippedRect", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lh2/g;Lh2/g;)F", "root", "e", "(Lfi/d;ZZJLfi/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lfi/d;J)Ljava/util/List;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeTreeWalker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeTreeWalker.kt\ncom/contentsquare/android/compose/ComposeTreeWalker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n1864#2,3:221\n1855#2,2:224\n*S KotlinDebug\n*F\n+ 1 ComposeTreeWalker.kt\ncom/contentsquare/android/compose/ComposeTreeWalker\n*L\n153#1:221,3\n183#1:224,2\n*E\n"})
public final class a {
    private final void a(List<d> nodesPath, d node, long targetCoordinates) {
        if (node.getBounds().b(targetCoordinates)) {
            nodesPath.add(node);
            Iterator<T> it = node.getChildren().iterator();
            while (it.hasNext()) {
                a(nodesPath, (d) it.next(), targetCoordinates);
            }
        }
    }

    private final float b(g fullSizeRect, g clippedRect) {
        if (fullSizeRect.q() || clippedRect.q()) {
            return 0.0f;
        }
        return 1 - ((clippedRect.h() * clippedRect.n()) / (fullSizeRect.h() * fullSizeRect.n()));
    }

    private final String d(v node) {
        o oVarP;
        j jVar = (node == null || (oVarP = node.p()) == null) ? null : (j) p.a(oVarP, a0.a.D());
        if (node == null) {
            return "Sem";
        }
        if (jVar != null) {
            return "Sem.Role." + jVar;
        }
        o oVarP2 = node.p();
        a0 a0Var = a0.a;
        if (oVarP2.g(a0Var.g())) {
            return "Sem.EditableText";
        }
        return node.p().g(a0Var.J()) ? "Sem.Text" : "Sem";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void f(a aVar, d dVar, boolean z, boolean z2, long j, b bVar, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            j = e.b.c();
        }
        aVar.e(dVar, z3, z4, j, bVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final <T> void g(T parent, d currentLayoutNode, g parentBounds, int indexInParent, boolean clipToParent, long offset, boolean isForSessionReplay, b<T> callback) throws NoWhenBranchMatchedException {
        g gVar;
        boolean z = clipToParent;
        e eVarJ = currentLayoutNode.j();
        g gVarT = isForSessionReplay ? currentLayoutNode.o().t(e.q(offset, eVarJ.getOffset())) : currentLayoutNode.getBounds();
        if (z) {
            g gVarB = g.b(gVarT, parentBounds);
            if (Intrinsics.areEqual(gVarB, g.e.a())) {
                return;
            } else {
                gVar = gVarB;
            }
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            gVar = gVarT;
        }
        T tA = callback.a(parent, currentLayoutNode, gVar, gVarT, d(currentLayoutNode.g()), indexInParent, b(gVarT, gVar));
        long jQ = isForSessionReplay ? e.q(currentLayoutNode.i().m(), e.p(offset, eVarJ.getScroll())) : e.b.c();
        int i = 0;
        for (T t : currentLayoutNode.getChildren()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            g gVar2 = gVar;
            g(tA, (d) t, gVar2, z2.a.a(currentLayoutNode, i), z, jQ, isForSessionReplay, callback);
            z = clipToParent;
            gVar = gVar2;
            i = i2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void h(a aVar, Object obj, d dVar, g gVar, int i, boolean z, long j, boolean z2, b bVar, int i2, Object obj2) throws NoWhenBranchMatchedException {
        if ((i2 & 1) != 0) {
            obj = null;
        }
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        aVar.g(obj, dVar, gVar, i, z, j, z2, bVar);
    }

    @NotNull
    public final List<d> c(d root, long targetCoordinates) {
        Intrinsics.checkNotNullParameter(root, "root");
        ArrayList arrayList = new ArrayList();
        a(arrayList, root, targetCoordinates);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> void e(d root, boolean clipToParent, boolean isForSessionReplay, long offset, b<T> callback) throws NoWhenBranchMatchedException {
        long j;
        g bounds;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isForSessionReplay) {
            j = offset;
            bounds = root.o().t(j);
        } else {
            j = offset;
            bounds = root.getBounds();
        }
        h(this, null, root, bounds, 0, clipToParent, j, isForSessionReplay, callback, 1, null);
    }
}
