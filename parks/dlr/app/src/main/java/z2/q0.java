package z2;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001b"}, d2 = {"Lz2/q0;", "", "Lz2/j0;", "root", "Lz2/p;", "relayoutNodes", "", "Lz2/v0$a;", "postponedMeasureRequests", "<init>", "(Lz2/j0;Lz2/p;Ljava/util/List;)V", "node", "", "c", "(Lz2/j0;)Z", "b", "", "f", "(Lz2/j0;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "a", "()V", "Lz2/j0;", "Lz2/p;", "Ljava/util/List;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutTreeConsistencyChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n35#2,5:155\n118#2:160\n35#2,5:161\n119#2:166\n103#2:167\n35#2,5:168\n104#2:173\n118#2:174\n35#2,5:175\n119#2:180\n35#2,5:181\n*S KotlinDebug\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n*L\n45#1:155,5\n59#1:160\n59#1:161,5\n59#1:166\n86#1:167\n86#1:168,5\n86#1:173\n93#1:174\n93#1:175,5\n93#1:180\n147#1:181,5\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p relayoutNodes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<v0.a> postponedMeasureRequests;

    public q0(@NotNull j0 j0Var, @NotNull p pVar, @NotNull List<v0.a> list) {
        this.root = j0Var;
        this.relayoutNodes = pVar;
        this.postponedMeasureRequests = list;
    }

    private final boolean b(j0 j0Var) {
        v0.a aVar;
        j0 j0VarA0 = j0Var.A0();
        v0.a aVar2 = null;
        j0.e eVarF0 = j0VarA0 != null ? j0VarA0.f0() : null;
        if (j0Var.v() || (j0Var.B0() != Integer.MAX_VALUE && j0VarA0 != null && j0VarA0.v())) {
            if (j0Var.m0()) {
                List<v0.a> list = this.postponedMeasureRequests;
                int size = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        aVar = null;
                        break;
                    }
                    aVar = list.get(i6);
                    v0.a aVar3 = aVar;
                    if (Intrinsics.areEqual(aVar3.getNode(), j0Var) && !aVar3.getIsLookahead()) {
                        break;
                    }
                    i6++;
                }
                if (aVar != null) {
                    return true;
                }
            }
            if (j0Var.getIsDeactivated()) {
                return true;
            }
            if (j0Var.m0()) {
                return this.relayoutNodes.e(j0Var) || j0Var.f0() == j0.e.LookaheadMeasuring || (j0VarA0 != null && j0VarA0.m0()) || ((j0VarA0 != null && j0VarA0.h0()) || eVarF0 == j0.e.Measuring);
            }
            if (j0Var.e0()) {
                if (!this.relayoutNodes.e(j0Var) && j0VarA0 != null && !j0VarA0.m0() && !j0VarA0.e0() && eVarF0 != j0.e.Measuring && eVarF0 != j0.e.LayingOut) {
                    List<v0.a> list2 = this.postponedMeasureRequests;
                    int size2 = list2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        if (!Intrinsics.areEqual(list2.get(i7).getNode(), j0Var)) {
                        }
                    }
                    if (j0Var.f0() != j0.e.Measuring) {
                        return false;
                    }
                }
                return true;
            }
        }
        if (Intrinsics.areEqual(j0Var.X0(), Boolean.TRUE)) {
            if (j0Var.h0()) {
                List<v0.a> list3 = this.postponedMeasureRequests;
                int size3 = list3.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    v0.a aVar4 = list3.get(i8);
                    v0.a aVar5 = aVar4;
                    if (Intrinsics.areEqual(aVar5.getNode(), j0Var) && aVar5.getIsLookahead()) {
                        aVar2 = aVar4;
                        break;
                    }
                }
                if (aVar2 != null) {
                    return true;
                }
            }
            if (j0Var.h0()) {
                return this.relayoutNodes.f(j0Var, true) || (j0VarA0 != null && j0VarA0.h0()) || eVarF0 == j0.e.LookaheadMeasuring || (j0VarA0 != null && j0VarA0.m0() && Intrinsics.areEqual(j0Var.getLookaheadRoot(), j0Var));
            }
            if (j0Var.g0() && !this.relayoutNodes.f(j0Var, true) && j0VarA0 != null && !j0VarA0.h0() && !j0VarA0.g0() && eVarF0 != j0.e.LookaheadMeasuring && eVarF0 != j0.e.LookaheadLayingOut && (!j0VarA0.e0() || !Intrinsics.areEqual(j0Var.getLookaheadRoot(), j0Var))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(j0 node) {
        if (!b(node)) {
            return false;
        }
        List<j0> listQ = node.Q();
        int size = listQ.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!c(listQ.get(i6))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tree state:");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        e(this, sb, this.root, 0);
        return sb.toString();
    }

    private static final void e(q0 q0Var, StringBuilder sb, j0 j0Var, int i6) {
        String strF = q0Var.f(j0Var);
        if (strF.length() > 0) {
            for (int i7 = 0; i7 < i6; i7++) {
                sb.append("..");
            }
            sb.append(strF);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            i6++;
        }
        List<j0> listQ = j0Var.Q();
        int size = listQ.size();
        for (int i8 = 0; i8 < size; i8++) {
            e(q0Var, sb, listQ.get(i8), i6);
        }
    }

    private final String f(j0 node) {
        StringBuilder sb = new StringBuilder();
        sb.append(node);
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(node.f0());
        sb2.append(']');
        sb.append(sb2.toString());
        if (!node.v()) {
            sb.append("[!isPlaced]");
        }
        sb.append("[measuredByParent=" + node.o0() + ']');
        if (!b(node)) {
            sb.append("[INCONSISTENT]");
        }
        return sb.toString();
    }

    public final void a() {
        if (c(this.root)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
