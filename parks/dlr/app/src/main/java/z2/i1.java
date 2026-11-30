package z2;

import androidx.compose.ui.focus.FocusTargetNode;
import androidx.core.app.NotificationCompat;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\b\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b\"\u001c\u0010 \u001a\u00020\u0015*\u0006\u0012\u0002\b\u00030\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/e$b;", "element", "", "f", "(Landroidx/compose/ui/e$b;)I", "Landroidx/compose/ui/e$c;", "node", "g", "(Landroidx/compose/ui/e$c;)I", "", "d", "(Landroidx/compose/ui/e$c;)V", "a", "e", "remainingSet", "phase", "b", "(Landroidx/compose/ui/e$c;II)V", "selfKindSet", "c", "Lg2/m;", "", "j", "(Lg2/m;)Z", "h", "Landroidx/collection/p0;", "", "Landroidx/collection/p0;", "classToKindSetMap", "Lz2/h1;", "i", "(I)Z", "includeSelfInTraversal", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,405:1\n60#1:409\n60#1:411\n60#1:413\n60#1:415\n60#1:417\n60#1:419\n60#1:421\n60#1:423\n60#1:425\n60#1:427\n60#1:429\n60#1:437\n60#1:439\n60#1:441\n60#1:443\n60#1:445\n60#1:447\n60#1:449\n60#1:451\n60#1:453\n60#1:455\n60#1:457\n60#1:459\n60#1:461\n60#1:463\n60#1:465\n60#1:467\n60#1:469\n60#1:471\n60#1:473\n60#1:475\n63#1:497\n63#1:500\n63#1:502\n63#1:504\n63#1:506\n63#1:508\n63#1:510\n63#1:512\n106#2:406\n78#2:407\n82#2:408\n86#2:410\n90#2:412\n94#2:414\n98#2:416\n126#2:418\n122#2:420\n110#2:422\n102#2:424\n106#2:426\n150#2:428\n78#2:435\n82#2:436\n86#2:438\n90#2:440\n94#2:442\n98#2:444\n102#2:446\n106#2:448\n110#2:450\n114#2:452\n118#2:454\n122#2:456\n126#2:458\n130#2:460\n134#2:462\n138#2:464\n142#2:466\n146#2:468\n150#2:470\n154#2:472\n159#2:474\n82#2:496\n82#2:498\n106#2:499\n110#2:501\n86#2:503\n90#2:505\n102#2:507\n122#2:509\n126#2:511\n688#3,5:430\n693#3,2:476\n57#4,4:478\n57#4,4:482\n57#4,4:486\n240#5,6:490\n240#5,6:513\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n166#1:409\n169#1:411\n172#1:413\n175#1:415\n178#1:417\n182#1:419\n186#1:421\n189#1:423\n192#1:425\n195#1:427\n198#1:429\n213#1:437\n216#1:439\n219#1:441\n222#1:443\n225#1:445\n228#1:447\n231#1:449\n234#1:451\n237#1:453\n240#1:455\n243#1:457\n246#1:459\n249#1:461\n252#1:463\n255#1:465\n258#1:467\n261#1:469\n264#1:471\n267#1:473\n271#1:475\n317#1:497\n324#1:500\n331#1:502\n343#1:504\n346#1:506\n349#1:508\n353#1:510\n359#1:512\n70#1:406\n164#1:407\n166#1:408\n169#1:410\n172#1:412\n175#1:414\n178#1:416\n182#1:418\n186#1:420\n189#1:422\n192#1:424\n195#1:426\n198#1:428\n211#1:435\n213#1:436\n216#1:438\n219#1:440\n222#1:442\n225#1:444\n228#1:446\n231#1:448\n234#1:450\n237#1:452\n240#1:454\n243#1:456\n246#1:458\n249#1:460\n252#1:462\n255#1:464\n258#1:466\n261#1:468\n264#1:470\n267#1:472\n271#1:474\n317#1:496\n320#1:498\n324#1:499\n331#1:501\n343#1:503\n346#1:505\n349#1:507\n353#1:509\n359#1:511\n210#1:430,5\n210#1:476,2\n282#1:478,4\n287#1:482,4\n292#1:486,4\n304#1:490,6\n397#1:513,6\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final androidx.collection.p0<Object> f23364a = androidx.collection.z0.b();

    public static final void a(@NotNull androidx.compose.ui.e.c cVar) {
        if (!cVar.getIsAttached()) {
            w2.a.b("autoInvalidateInsertedNode called on unattached node");
        }
        b(cVar, -1, 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void b(@NotNull androidx.compose.ui.e.c cVar, int i6, int i7) throws KotlinNothingValueException {
        if (!(cVar instanceof m)) {
            c(cVar, i6 & cVar.getKindSet(), i7);
            return;
        }
        m mVar = (m) cVar;
        c(cVar, mVar.getSelfKindSet() & i6, i7);
        int i8 = (~mVar.getSelfKindSet()) & i6;
        for (androidx.compose.ui.e.c cVarN2 = mVar.getDelegate(); cVarN2 != null; cVarN2 = cVarN2.getChild()) {
            b(cVarN2, i8, i7);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(androidx.compose.ui.e.c cVar, int i6, int i7) throws KotlinNothingValueException {
        if (i7 != 0 || cVar.getShouldAutoInvalidate()) {
            if ((h1.a(2) & i6) != 0 && (cVar instanceof e0)) {
                h0.b((e0) cVar);
                if (i7 == 2) {
                    k.k(cVar, h1.a(2)).q3();
                }
            }
            if ((h1.a(128) & i6) != 0 && (cVar instanceof d0) && i7 != 2) {
                k.p(cVar).Q0();
            }
            if ((h1.a(256) & i6) != 0 && (cVar instanceof v)) {
                if (i7 == 1) {
                    j0 j0VarP = k.p(cVar);
                    j0VarP.O1(j0VarP.getGloballyPositionedObservers() + 1);
                } else if (i7 == 2) {
                    j0 j0VarP2 = k.p(cVar);
                    j0VarP2.O1(j0VarP2.getGloballyPositionedObservers() - 1);
                }
                if (i7 != 2) {
                    k.p(cVar).S0();
                }
            }
            if ((h1.a(4) & i6) != 0 && (cVar instanceof t)) {
                u.a((t) cVar);
            }
            if ((h1.a(8) & i6) != 0 && (cVar instanceof c2)) {
                k.p(cVar).b2(true);
            }
            if ((h1.a(64) & i6) != 0 && (cVar instanceof u1)) {
                v1.a((u1) cVar);
            }
            if ((h1.a(2048) & i6) != 0 && (cVar instanceof g2.m)) {
                g2.m mVar = (g2.m) cVar;
                if (j(mVar)) {
                    g2.n.a(mVar);
                }
            }
            if ((i6 & h1.a(NotificationCompat.FLAG_BUBBLE)) == 0 || !(cVar instanceof g2.e)) {
                return;
            }
            g2.f.a((g2.e) cVar);
        }
    }

    public static final void d(@NotNull androidx.compose.ui.e.c cVar) {
        if (!cVar.getIsAttached()) {
            w2.a.b("autoInvalidateRemovedNode called on unattached node");
        }
        b(cVar, -1, 2);
    }

    public static final void e(@NotNull androidx.compose.ui.e.c cVar) {
        if (!cVar.getIsAttached()) {
            w2.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        b(cVar, -1, 0);
    }

    public static final int f(@NotNull androidx.compose.ui.e.b bVar) {
        int iA = h1.a(1);
        if (bVar instanceof x2.x) {
            iA |= h1.a(2);
        }
        if (bVar instanceof f2.h) {
            iA |= h1.a(4);
        }
        if (bVar instanceof p002g3.t) {
            iA |= h1.a(8);
        }
        if (bVar instanceof t2.h0) {
            iA |= h1.a(16);
        }
        if ((bVar instanceof y2.d) || (bVar instanceof y2.j)) {
            iA |= h1.a(32);
        }
        if (bVar instanceof g2.d) {
            iA |= h1.a(NotificationCompat.FLAG_BUBBLE);
        }
        if (bVar instanceof g2.k) {
            iA |= h1.a(2048);
        }
        if (bVar instanceof x2.l0) {
            iA |= h1.a(256);
        }
        if (bVar instanceof x2.o0) {
            iA |= h1.a(64);
        }
        if ((bVar instanceof x2.m0) || (bVar instanceof x2.n0)) {
            iA |= h1.a(128);
        }
        return bVar instanceof d3.a ? h1.a(524288) | iA : iA;
    }

    public static final int g(@NotNull androidx.compose.ui.e.c cVar) {
        if (cVar.getKindSet() != 0) {
            return cVar.getKindSet();
        }
        androidx.collection.p0<Object> p0Var = f23364a;
        Object objB = b2.d.b(cVar);
        int iB = p0Var.b(objB);
        if (iB >= 0) {
            return p0Var.values[iB];
        }
        int iA = h1.a(1);
        if (cVar instanceof e0) {
            iA |= h1.a(2);
        }
        if (cVar instanceof t) {
            iA |= h1.a(4);
        }
        if (cVar instanceof c2) {
            iA |= h1.a(8);
        }
        if (cVar instanceof x1) {
            iA |= h1.a(16);
        }
        if (cVar instanceof y2.h) {
            iA |= h1.a(32);
        }
        if (cVar instanceof u1) {
            iA |= h1.a(64);
        }
        if (cVar instanceof d0) {
            iA |= h1.a(128);
        }
        if (cVar instanceof v) {
            iA |= h1.a(256);
        }
        if (cVar instanceof androidx.compose.ui.layout.b) {
            iA |= h1.a(512);
        }
        if (cVar instanceof FocusTargetNode) {
            iA |= h1.a(1024);
        }
        if (cVar instanceof g2.m) {
            iA |= h1.a(2048);
        }
        if (cVar instanceof g2.e) {
            iA |= h1.a(NotificationCompat.FLAG_BUBBLE);
        }
        if (cVar instanceof r2.e) {
            iA |= h1.a(8192);
        }
        if (cVar instanceof v2.a) {
            iA |= h1.a(16384);
        }
        if (cVar instanceof h) {
            iA |= h1.a(32768);
        }
        if (cVar instanceof r2.g) {
            iA |= h1.a(131072);
        }
        if (cVar instanceof k2) {
            iA |= h1.a(262144);
        }
        if (cVar instanceof d3.a) {
            iA |= h1.a(524288);
        }
        if (cVar instanceof o1) {
            iA |= h1.a(1048576);
        }
        if (cVar instanceof q2.e) {
            iA |= h1.a(2097152);
        }
        p0Var.u(objB, iA);
        return iA;
    }

    public static final int h(@NotNull androidx.compose.ui.e.c cVar) {
        if (!(cVar instanceof m)) {
            return g(cVar);
        }
        m mVar = (m) cVar;
        int iO2 = mVar.getSelfKindSet();
        for (androidx.compose.ui.e.c cVarN2 = mVar.getDelegate(); cVarN2 != null; cVarN2 = cVarN2.getChild()) {
            iO2 |= h(cVarN2);
        }
        return iO2;
    }

    public static final boolean i(int i6) {
        return (i6 & h1.a(128)) != 0;
    }

    private static final boolean j(g2.m mVar) {
        e eVar = e.f23293a;
        eVar.n();
        mVar.I1(eVar);
        return eVar.m();
    }
}
