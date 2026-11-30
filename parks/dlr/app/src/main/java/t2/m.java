package t2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003J%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\"8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'¨\u0006)"}, d2 = {"Lt2/m;", "", "<init>", "()V", "Landroidx/collection/b0;", "Lt2/a0;", "changes", "Lx2/r;", "parentCoordinates", "Lt2/h;", "internalPointerEvent", "", "isInBounds", "a", "(Landroidx/collection/b0;Lx2/r;Lt2/h;Z)Z", "f", "e", "(Lt2/h;)Z", "", "d", "Landroidx/compose/ui/e$c;", "pointerInputModifierNode", "i", "(Landroidx/compose/ui/e$c;)V", "c", "", "pointerIdValue", "Landroidx/collection/q0;", "Lt2/l;", "hitNodes", "h", "(JLandroidx/collection/q0;)V", "b", "(Lt2/h;)V", "Lp1/c;", "Lp1/c;", "g", "()Lp1/c;", "children", "Landroidx/collection/q0;", "removeMatchingPointerInputModifierNodeList", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,688:1\n1107#2:689\n1085#2,2:690\n424#3,8:692\n424#3,8:700\n424#3,8:708\n424#3,8:716\n472#3:724\n424#3,8:725\n44#3:733\n472#3:734\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n*L\n234#1:689\n234#1:690,2\n246#1:692,8\n273#1:700,8\n293#1:708,8\n302#1:716,8\n319#1:724\n343#1:725,8\n347#1:733\n348#1:734\n*E\n"})
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<Node> children = new p1.c<>(new Node[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.q0<m> removeMatchingPointerInputModifierNodeList = new androidx.collection.q0<>(10);

    public boolean a(@NotNull androidx.collection.b0<PointerInputChange> changes, @NotNull x2.r parentCoordinates, @NotNull h internalPointerEvent, boolean isInBounds) {
        p1.c<Node> cVar = this.children;
        Node[] lVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            z5 = lVarArr[i6].a(changes, parentCoordinates, internalPointerEvent, isInBounds) || z5;
        }
        return z5;
    }

    public void b(@NotNull h internalPointerEvent) {
        int size = this.children.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (this.children.content[size].getPointerIds().f()) {
                this.children.u(size);
            }
        }
    }

    public final void c() {
        this.children.j();
    }

    public void d() {
        p1.c<Node> cVar = this.children;
        Node[] lVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            lVarArr[i6].d();
        }
    }

    public boolean e(@NotNull h internalPointerEvent) {
        p1.c<Node> cVar = this.children;
        Node[] lVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            z5 = lVarArr[i6].e(internalPointerEvent) || z5;
        }
        b(internalPointerEvent);
        return z5;
    }

    public boolean f(@NotNull androidx.collection.b0<PointerInputChange> changes, @NotNull x2.r parentCoordinates, @NotNull h internalPointerEvent, boolean isInBounds) {
        p1.c<Node> cVar = this.children;
        Node[] lVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            z5 = lVarArr[i6].f(changes, parentCoordinates, internalPointerEvent, isInBounds) || z5;
        }
        return z5;
    }

    @NotNull
    public final p1.c<Node> g() {
        return this.children;
    }

    public void h(long pointerIdValue, @NotNull androidx.collection.q0<Node> hitNodes) {
        p1.c<Node> cVar = this.children;
        Node[] lVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            lVarArr[i6].h(pointerIdValue, hitNodes);
        }
    }

    public void i(@NotNull androidx.compose.ui.e.c pointerInputModifierNode) {
        this.removeMatchingPointerInputModifierNodeList.u();
        this.removeMatchingPointerInputModifierNodeList.n(this);
        while (this.removeMatchingPointerInputModifierNodeList.h()) {
            androidx.collection.q0<m> q0Var = this.removeMatchingPointerInputModifierNodeList;
            m mVarB = q0Var.B(q0Var.get_size() - 1);
            int i6 = 0;
            while (i6 < mVarB.children.getSize()) {
                Node lVar = mVarB.children.content[i6];
                if (Intrinsics.areEqual(lVar.getModifierNode(), pointerInputModifierNode)) {
                    mVarB.children.s(lVar);
                    lVar.d();
                } else {
                    this.removeMatchingPointerInputModifierNodeList.n(lVar);
                    i6++;
                }
            }
        }
    }
}
