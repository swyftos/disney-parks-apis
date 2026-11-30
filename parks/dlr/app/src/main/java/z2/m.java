package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0010¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0007H\u0010¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\"\u0010\u0003R \u0010(\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0015¨\u0006/"}, d2 = {"Lz2/m;", "Landroidx/compose/ui/e$c;", "<init>", "()V", "", "delegateKindSet", "delegateNode", "", "R2", "(ILandroidx/compose/ui/e$c;)V", "newKindSet", "", "recalculateOwner", "Q2", "(IZ)V", "Lz2/f1;", "coordinator", "L2", "(Lz2/f1;)V", "owner", "C2", "(Landroidx/compose/ui/e$c;)V", "Lz2/j;", "T", "delegatableNode", "M2", "(Lz2/j;)Lz2/j;", "instance", "P2", "(Lz2/j;)V", "t2", "z2", "A2", "u2", "y2", "a", "I", "O2", "()I", "getSelfKindSet$ui_release$annotations", "selfKindSet", "b", "Landroidx/compose/ui/e$c;", "N2", "()Landroidx/compose/ui/e$c;", "setDelegate$ui_release", "delegate", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDelegatingNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n1#1,279:1\n240#1,6:280\n240#1,6:286\n240#1,6:306\n240#1,6:312\n240#1,6:318\n240#1,6:324\n240#1,6:330\n57#2,4:292\n57#2,4:302\n82#3:296\n82#3:298\n82#3:300\n63#4:297\n63#4:299\n63#4:301\n*S KotlinDebug\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n44#1:280,6\n61#1:286,6\n249#1:306,6\n260#1:312,6\n266#1:318,6\n270#1:324,6\n276#1:330,6\n90#1:292,4\n187#1:302,4\n112#1:296\n168#1:298\n182#1:300\n112#1:297\n168#1:299\n182#1:301\n*E\n"})
public abstract class m extends androidx.compose.ui.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int selfKindSet = i1.g(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.e.c delegate;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    private final void Q2(int newKindSet, boolean recalculateOwner) {
        ?? parent;
        androidx.compose.ui.e.c child;
        int kindSet = getKindSet();
        G2(newKindSet);
        if (kindSet != newKindSet) {
            if (k.h(this)) {
                B2(newKindSet);
            }
            if (getIsAttached()) {
                androidx.compose.ui.e.c node = getNode();
                while (parent != 0) {
                    newKindSet |= parent.getKindSet();
                    parent.G2(newKindSet);
                    if (parent == node) {
                        break;
                    }
                    this = this;
                    parent = parent.getParent();
                }
                if (recalculateOwner && parent == node) {
                    newKindSet = i1.h(node);
                    node.G2(newKindSet);
                }
                int aggregateChildKindSet = newKindSet | ((parent == 0 || (child = parent.getChild()) == null) ? 0 : child.getAggregateChildKindSet());
                for (?? parent2 = parent; parent2 != 0; parent2 = parent2.getParent()) {
                    aggregateChildKindSet |= parent2.getKindSet();
                    parent2.B2(aggregateChildKindSet);
                }
            }
        }
    }

    private final void R2(int delegateKindSet, androidx.compose.ui.e.c delegateNode) {
        int kindSet = getKindSet();
        if ((delegateKindSet & h1.a(2)) == 0 || (h1.a(2) & kindSet) == 0 || (this instanceof e0)) {
            return;
        }
        w2.a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + delegateNode);
    }

    @Override // androidx.compose.ui.e.c
    public void A2() {
        super.A2();
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.A2();
        }
    }

    @Override // androidx.compose.ui.e.c
    public void C2(@NotNull androidx.compose.ui.e.c owner) {
        super.C2(owner);
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.C2(owner);
        }
    }

    @Override // androidx.compose.ui.e.c
    public void L2(@Nullable f1 coordinator) {
        super.L2(coordinator);
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.L2(coordinator);
        }
    }

    @NotNull
    protected final <T extends j> T M2(@NotNull T delegatableNode) {
        androidx.compose.ui.e.c node = delegatableNode.getNode();
        if (node != delegatableNode) {
            androidx.compose.ui.e.c cVar = delegatableNode instanceof androidx.compose.ui.e.c ? (androidx.compose.ui.e.c) delegatableNode : null;
            androidx.compose.ui.e.c parent = cVar != null ? cVar.getParent() : null;
            if (node == getNode() && Intrinsics.areEqual(parent, this)) {
                return delegatableNode;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (node.getIsAttached()) {
            w2.a.b("Cannot delegate to an already attached node");
        }
        node.C2(getNode());
        int kindSet = getKindSet();
        int iH = i1.h(node);
        node.G2(iH);
        R2(iH, node);
        node.D2(this.delegate);
        this.delegate = node;
        node.I2(this);
        Q2(getKindSet() | iH, false);
        if (getIsAttached()) {
            if ((iH & h1.a(2)) == 0 || (kindSet & h1.a(2)) != 0) {
                L2(getCoordinator());
            } else {
                d1 nodes = k.p(this).getNodes();
                getNode().L2(null);
                nodes.D();
            }
            node.t2();
            node.z2();
            i1.a(node);
        }
        return delegatableNode;
    }

    @Nullable
    /* JADX INFO: renamed from: N2, reason: from getter */
    public final androidx.compose.ui.e.c getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final int getSelfKindSet() {
        return this.selfKindSet;
    }

    protected final void P2(@NotNull j instance) {
        androidx.compose.ui.e.c cVar = null;
        for (androidx.compose.ui.e.c child = this.delegate; child != null; child = child.getChild()) {
            if (child == instance) {
                if (child.getIsAttached()) {
                    i1.d(child);
                    child.A2();
                    child.u2();
                }
                child.C2(child);
                child.B2(0);
                if (cVar == null) {
                    this.delegate = child.getChild();
                } else {
                    cVar.D2(child.getChild());
                }
                child.D2(null);
                child.I2(null);
                int kindSet = getKindSet();
                int iH = i1.h(this);
                Q2(iH, true);
                if (getIsAttached() && (kindSet & h1.a(2)) != 0 && (h1.a(2) & iH) == 0) {
                    d1 nodes = k.p(this).getNodes();
                    getNode().L2(null);
                    nodes.D();
                    return;
                }
                return;
            }
            cVar = child;
        }
        throw new IllegalStateException(("Could not find delegate: " + instance).toString());
    }

    @Override // androidx.compose.ui.e.c
    public void t2() {
        super.t2();
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.L2(getCoordinator());
            if (!delegate.getIsAttached()) {
                delegate.t2();
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    public void u2() {
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.u2();
        }
        super.u2();
    }

    @Override // androidx.compose.ui.e.c
    public void y2() {
        super.y2();
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.y2();
        }
    }

    @Override // androidx.compose.ui.e.c
    public void z2() {
        for (androidx.compose.ui.e.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.z2();
        }
        super.z2();
    }
}
