package g2;

import androidx.collection.i1;
import androidx.collection.u0;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.core.app.NotificationCompat;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.d1;
import z2.h1;
import z2.j0;
import z2.r1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e¨\u0006 "}, d2 = {"Lg2/g;", "", "Lg2/l;", "focusOwner", "Lz2/r1;", "owner", "<init>", "(Lg2/l;Lz2/r1;)V", "", "c", "()V", "d", "Landroidx/compose/ui/focus/FocusTargetNode;", "node", "f", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Lg2/e;", "g", "(Lg2/e;)V", "e", "", "b", "()Z", "a", "Lg2/l;", "Lz2/r1;", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "focusTargetNodes", "focusEventNodes", "Z", "isInvalidationScheduled", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusInvalidationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,119:1\n231#2,3:120\n200#2,7:123\n211#2,3:131\n214#2,9:135\n234#2:144\n231#2,3:177\n200#2,7:180\n211#2,3:188\n214#2,9:192\n234#2:201\n1399#3:130\n1270#3:134\n1399#3:187\n1270#3:191\n118#4,9:145\n118#4:168\n54#5:154\n91#6:155\n92#6,8:160\n101#6,7:170\n57#7,4:156\n247#8:169\n*S KotlinDebug\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n*L\n61#1:120,3\n61#1:123,7\n61#1:131,3\n61#1:135,9\n61#1:144\n98#1:177,3\n98#1:180,7\n98#1:188,3\n98#1:192,9\n98#1:201\n61#1:130\n61#1:134\n98#1:187\n98#1:191\n70#1:145,9\n76#1:168\n70#1:154\n69#1:155\n69#1:160,8\n69#1:170,7\n69#1:156,4\n76#1:169\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final l focusOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1 owner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u0<FocusTargetNode> focusTargetNodes = i1.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u0<e> focusEventNodes = i1.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInvalidationScheduled;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, g.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException, KotlinNothingValueException {
            m59invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m59invoke() throws NoWhenBranchMatchedException, KotlinNothingValueException {
            ((g) ((CallableReference) this).receiver).c();
        }
    }

    public g(@NotNull l lVar, @NotNull r1 r1Var) {
        this.focusOwner = lVar;
        this.owner = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:69:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0141 A[LOOP:4: B:60:0x0113->B:70:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0144 A[EDGE_INSN: B:91:0x0144->B:71:0x0144 BREAK  A[LOOP:4: B:60:0x0113->B:70:0x0141], SYNTHETIC] */
    public final void c() throws NoWhenBranchMatchedException, KotlinNothingValueException {
        d1 nodes;
        long j6;
        FocusTargetNode activeFocusTargetNode = this.focusOwner.getActiveFocusTargetNode();
        long j7 = 255;
        if (activeFocusTargetNode == null) {
            u0<e> u0Var = this.focusEventNodes;
            Object[] objArr = u0Var.elements;
            long[] jArr = u0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j8 = jArr[i6];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j8 & j7) < 128) {
                                ((e) objArr[(i6 << 3) + i8]).H(r.Inactive);
                            }
                            j8 >>= 8;
                            i8++;
                            j7 = j7;
                        }
                        j6 = j7;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        j6 = j7;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    j7 = j6;
                }
            }
        } else if (activeFocusTargetNode.getIsAttached()) {
            if (this.focusTargetNodes.a(activeFocusTargetNode)) {
                activeFocusTargetNode.V2();
            }
            r rVarZ0 = activeFocusTargetNode.Z0();
            int iA = h1.a(1024) | h1.a(NotificationCompat.FLAG_BUBBLE);
            if (!activeFocusTargetNode.getNode().getIsAttached()) {
                w2.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c node = activeFocusTargetNode.getNode();
            j0 j0VarP = z2.k.p(activeFocusTargetNode);
            int i9 = 0;
            while (j0VarP != null) {
                if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iA) != 0) {
                            if ((h1.a(1024) & node.getKindSet()) != 0) {
                                i9++;
                            }
                            if ((node instanceof e) && this.focusEventNodes.a(node)) {
                                if (i9 <= 1) {
                                    ((e) node).H(rVarZ0);
                                } else {
                                    ((e) node).H(r.ActiveParent);
                                }
                                this.focusEventNodes.y(node);
                            }
                        }
                        node = node.getParent();
                    }
                }
                j0VarP = j0VarP.A0();
                node = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
            }
            u0<e> u0Var2 = this.focusEventNodes;
            Object[] objArr2 = u0Var2.elements;
            long[] jArr2 = u0Var2.metadata;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j9 = jArr2[i10];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length2) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((j9 & 255) < 128) {
                                ((e) objArr2[(i10 << 3) + i12]).H(r.Inactive);
                            }
                            j9 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length2) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        d();
        this.focusTargetNodes.m();
        this.focusEventNodes.m();
        this.isInvalidationScheduled = false;
    }

    private final void d() {
        if (this.focusOwner.getActiveFocusTargetNode() == null || this.focusOwner.s() == r.Inactive) {
            this.focusOwner.b();
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsInvalidationScheduled() {
        return this.isInvalidationScheduled;
    }

    public final void e() {
        if (this.isInvalidationScheduled) {
            return;
        }
        this.owner.H(new a(this));
        this.isInvalidationScheduled = true;
    }

    public final void f(@NotNull FocusTargetNode node) {
        if (this.focusTargetNodes.h(node)) {
            e();
        }
    }

    public final void g(@NotNull e node) {
        if (this.focusEventNodes.h(node)) {
            e();
        }
    }
}
