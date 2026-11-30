package y2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.d1;
import z2.h1;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R$\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Ly2/h;", "Ly2/k;", "Lz2/j;", "Ly2/g;", "Z", "()Ly2/g;", "providedValues", "T", "Ly2/c;", "j", "(Ly2/c;)Ljava/lang/Object;", "current", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,237:1\n103#2,4:238\n103#2,4:242\n103#2,4:246\n57#2,4:257\n98#3:250\n248#4,5:251\n91#4:256\n92#4,8:261\n450#4,6:269\n460#4,2:276\n462#4,8:281\n470#4,9:292\n479#4,8:304\n101#4,7:312\n247#5:275\n240#6,3:278\n243#6,3:301\n1107#7:289\n1085#7,2:290\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNode\n*L\n151#1:238,4\n154#1:242,4\n167#1:246,4\n171#1:257,4\n171#1:250\n171#1:251,5\n171#1:256\n171#1:261,8\n171#1:269,6\n171#1:276,2\n171#1:281,8\n171#1:292,9\n171#1:304,8\n171#1:312,7\n171#1:275\n171#1:278,3\n171#1:301,3\n171#1:289\n171#1:290,2\n*E\n"})
public interface h extends k, z2.j {
    @NotNull
    default g Z() {
        return b.f22895a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [p1.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p1.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // y2.k
    default <T> T j(@NotNull c<T> cVar) throws KotlinNothingValueException {
        d1 nodes;
        if (!getNode().getIsAttached()) {
            w2.a.a("ModifierLocal accessed from an unattached node");
        }
        int iA = h1.a(32);
        if (!getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = getNode().getParent();
        j0 j0VarP = z2.k.p(this);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        ?? I = parent;
                        ?? cVar2 = 0;
                        while (I != 0) {
                            if (I instanceof h) {
                                h hVar = (h) I;
                                if (hVar.Z().a(cVar)) {
                                    return (T) hVar.Z().b(cVar);
                                }
                            } else if ((I.getKindSet() & iA) != 0 && (I instanceof z2.m)) {
                                androidx.compose.ui.e.c delegate = ((z2.m) I).getDelegate();
                                int i6 = 0;
                                I = I;
                                cVar2 = cVar2;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVar2 = cVar2;
                                            I = delegate;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (I != 0) {
                                                cVar2.d(I);
                                                I = 0;
                                            }
                                            cVar2.d(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    I = I;
                                    cVar2 = cVar2;
                                }
                                if (i6 == 1) {
                                }
                            }
                            I = z2.k.i(cVar2);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        return (T) cVar.a().invoke();
    }
}
