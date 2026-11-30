package p002g3;

import androidx.compose.ui.e;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p1.c;
import z2.c2;
import z2.d1;
import z2.h1;
import z2.j0;
import z2.k;
import z2.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\"\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lz2/j0;", "layoutNode", "", "mergingEnabled", "Lg3/v;", "a", "(Lz2/j0;Z)Lg3/v;", "", "e", "(Lg3/v;)I", "g", "Lg3/j;", "f", "(Lg3/v;)Lg3/j;", "role", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,539:1\n90#2:540\n698#3:541\n633#3,6:542\n654#3,3:548\n639#3,2:551\n699#3:558\n642#3,2:597\n657#3,3:599\n644#3:602\n634#3:603\n701#3:604\n450#4,5:553\n455#4:559\n460#4,2:561\n462#4,8:566\n470#4,9:577\n479#4,8:589\n247#5:560\n240#6,3:563\n243#6,3:586\n1107#7:574\n1085#7,2:575\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n*L\n46#1:540\n46#1:541\n46#1:542,6\n46#1:548,3\n46#1:551,2\n46#1:558\n46#1:597,2\n46#1:599,3\n46#1:602\n46#1:603\n46#1:604\n46#1:553,5\n46#1:559\n46#1:561,2\n46#1:566,8\n46#1:577,9\n46#1:589,8\n46#1:560\n46#1:563,3\n46#1:586,3\n46#1:574\n46#1:575,2\n*E\n"})
public final class w {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a A[EDGE_INSN: B:44:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    @NotNull
    public static final v a(@NotNull j0 j0Var, boolean z5) throws KotlinNothingValueException {
        d1 nodes = j0Var.getNodes();
        int iA = h1.a(8);
        Object obj = null;
        if ((nodes.i() & iA) != 0) {
            loop0: for (e.c head = nodes.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) == 0) {
                    if ((head.getAggregateChildKindSet() & iA) != 0) {
                        break;
                        break;
                    }
                } else {
                    e.c cVarI = head;
                    c cVar = null;
                    while (cVarI != null) {
                        if (cVarI instanceof c2) {
                            obj = cVarI;
                            break loop0;
                        }
                        if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                            int i6 = 0;
                            for (e.c delegate = ((m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = delegate;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new c(new e.c[16], 0);
                                        }
                                        if (cVarI != null) {
                                            cVar.d(cVarI);
                                            cVarI = null;
                                        }
                                        cVar.d(delegate);
                                    }
                                }
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = k.i(cVar);
                    }
                    if ((head.getAggregateChildKindSet() & iA) != 0) {
                        break;
                    }
                }
            }
        }
        Intrinsics.checkNotNull(obj);
        e.c node = ((c2) obj).getNode();
        o oVarD = j0Var.d();
        if (oVarD == null) {
            oVarD = new o();
        }
        return new v(node, z5, j0Var, oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(v vVar) {
        return vVar.getId() + 2000000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j f(v vVar) {
        return (j) p.a(vVar.getUnmergedConfig(), a0.f11569a.D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(v vVar) {
        return vVar.getId() + 1000000000;
    }
}
