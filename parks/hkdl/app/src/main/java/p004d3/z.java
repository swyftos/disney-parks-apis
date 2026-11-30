package p004d3;

import android.os.Trace;
import androidx.collection.j0;
import androidx.collection.r;
import androidx.collection.s;
import e2.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.v;
import u3.p;
import u3.q;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f\"\u001e\u0010\u0011\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\u0003¨\u0006\u0012"}, d2 = {"Ld3/v;", "", "d", "(Ld3/v;)Z", "Ld3/y;", "", "customRootNodeId", "Landroidx/collection/r;", "Ld3/x;", "a", "(Ld3/y;I)Landroidx/collection/r;", "Le2/g;", "Le2/g;", "DefaultFakeNodeBounds", "c", "isHidden$annotations", "(Ld3/v;)V", "isHidden", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,246:1\n27#2,5:247\n35#3,5:252\n*S KotlinDebug\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n*L\n160#1:247,5\n117#1:252,5\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f11870a = new g(0.0f, 0.0f, 10.0f, 10.0f);

    public static final r<x> a(y yVar, int i6) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            v vVarD = yVar.d();
            if (vVarD.getLayoutNode().u() && vVarD.getLayoutNode().t()) {
                j0 j0Var = new j0(48);
                g0 g0VarA = h0.a();
                g0VarA.c(q.b(vVarD.k()));
                b(g0VarA, vVarD, i6, j0Var, vVarD, h0.a());
                return j0Var;
            }
            return s.a();
        } finally {
            Trace.endSection();
        }
    }

    private static final void b(g0 g0Var, v vVar, int i6, j0<x> j0Var, v vVar2, g0 g0Var2) {
        v vVarR;
        g0 g0Var3;
        v vVar3;
        int i7;
        j0<x> j0Var2;
        g0 g0Var4;
        boolean z6 = (vVar2.getLayoutNode().u() && vVar2.getLayoutNode().t()) ? false : true;
        if (!g0Var.isEmpty() || vVar2.getId() == vVar.getId()) {
            if (!z6 || vVar2.getIsFake()) {
                p pVarB = q.b(vVar2.x());
                g0Var2.c(pVarB);
                int id = vVar2.getId() == vVar.getId() ? i6 : vVar2.getId();
                if (!g0Var2.b(g0Var)) {
                    if (vVar2.getIsFake()) {
                        v vVarT = vVar2.t();
                        j0Var.r(id, new x(vVar2, q.b((vVarT == null || (vVarR = vVarT.r()) == null || !vVarR.u()) ? f11870a : vVarT.k())));
                        return;
                    } else {
                        if (id == i6) {
                            j0Var.r(id, new x(vVar2, g0Var2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                j0Var.r(id, new x(vVar2, g0Var2.getBounds()));
                List<v> listV = vVar2.v();
                int size = listV.size() - 1;
                while (-1 < size) {
                    if (listV.get(size).p().f(a0.f11719a.x())) {
                        g0Var3 = g0Var;
                        vVar3 = vVar;
                        i7 = i6;
                        j0Var2 = j0Var;
                        g0Var4 = g0Var2;
                    } else {
                        g0Var3 = g0Var;
                        vVar3 = vVar;
                        i7 = i6;
                        j0Var2 = j0Var;
                        g0Var4 = g0Var2;
                        b(g0Var3, vVar3, i7, j0Var2, listV.get(size), g0Var4);
                    }
                    size--;
                    g0Var = g0Var3;
                    vVar = vVar3;
                    i6 = i7;
                    j0Var = j0Var2;
                    g0Var2 = g0Var4;
                }
                g0 g0Var5 = g0Var;
                if (d(vVar2)) {
                    g0Var5.a(pVarB);
                }
            }
        }
    }

    public static final boolean c(v vVar) {
        if (vVar.B()) {
            return true;
        }
        o unmergedConfig = vVar.getUnmergedConfig();
        a0 a0Var = a0.f11719a;
        return unmergedConfig.f(a0Var.k()) || vVar.getUnmergedConfig().f(a0Var.p());
    }

    public static final boolean d(v vVar) {
        if (c(vVar)) {
            return false;
        }
        return vVar.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || vVar.getUnmergedConfig().g();
    }
}
