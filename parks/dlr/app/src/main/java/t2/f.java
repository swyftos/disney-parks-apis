package t2;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u001a\u0010.\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lt2/f;", "", "Lx2/r;", "rootCoordinates", "<init>", "(Lx2/r;)V", "Landroidx/compose/ui/e$c;", "pointerInputNode", "", "g", "(Landroidx/compose/ui/e$c;)V", "", "pointerId", "Landroidx/collection/q0;", "Lt2/l;", "hitNodes", "f", "(JLandroidx/collection/q0;)V", "Lt2/z;", "", "pointerInputNodes", "", "prunePointerIdsAndChangesNotInNodesList", "b", "(JLjava/util/List;Z)V", "Lt2/h;", "internalPointerEvent", "isInBounds", "d", "(Lt2/h;Z)Z", "c", "()V", "e", "a", "Lx2/r;", "Z", "dispatchingEvent", "dispatchCancelAfterDispatchedEvent", "clearNodeCacheAfterDispatchedEvent", "removeSpecificNodesAfterDispatchedEvent", "Landroidx/collection/q0;", "nodesToRemove", "Lt2/m;", "Lt2/m;", "getRoot$ui_release", "()Lt2/m;", "root", "Landroidx/collection/m0;", "h", "Landroidx/collection/m0;", "hitPointerIdsAndNodes", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n+ 4 LongObjectMap.kt\nandroidx/collection/MutableLongObjectMap\n+ 5 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,688:1\n348#2,7:689\n128#3:696\n128#3:701\n679#4:697\n679#4:702\n1516#5:698\n1516#5:703\n1#6:699\n1#6:700\n1#6:704\n382#7,4:705\n354#7,6:709\n364#7,3:716\n367#7,9:720\n386#7:729\n1399#8:715\n1270#8:719\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n*L\n89#1:689,7\n93#1:696\n108#1:701\n96#1:697\n111#1:702\n97#1:698\n111#1:703\n96#1:699\n111#1:704\n121#1:705,4\n121#1:709,6\n121#1:716,3\n121#1:720,9\n121#1:729\n121#1:715\n121#1:719\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x2.r rootCoordinates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchingEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchCancelAfterDispatchedEvent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean clearNodeCacheAfterDispatchedEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean removeSpecificNodesAfterDispatchedEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.q0<androidx.compose.ui.e.c> nodesToRemove = new androidx.collection.q0<>(0, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m root = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.m0<androidx.collection.q0<Node>> hitPointerIdsAndNodes = new androidx.collection.m0<>(10);

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.c f21796p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.e.c cVar) {
            super(0);
            this.f21796p = cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m71invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m71invoke() {
            f.this.g(this.f21796p);
        }
    }

    public f(@NotNull x2.r rVar) {
        this.rootCoordinates = rVar;
    }

    private final void f(long pointerId, androidx.collection.q0<Node> hitNodes) {
        this.root.h(pointerId, hitNodes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(androidx.compose.ui.e.c pointerInputNode) {
        if (!this.dispatchingEvent) {
            this.root.i(pointerInputNode);
        } else {
            this.removeSpecificNodesAfterDispatchedEvent = true;
            this.nodesToRemove.n(pointerInputNode);
        }
    }

    public final void b(long pointerId, @NotNull List<? extends androidx.compose.ui.e.c> pointerInputNodes, boolean prunePointerIdsAndChangesNotInNodesList) {
        Node node;
        m mVar = this.root;
        this.hitPointerIdsAndNodes.g();
        int size = pointerInputNodes.size();
        boolean z5 = true;
        for (int i6 = 0; i6 < size; i6++) {
            androidx.compose.ui.e.c cVar = pointerInputNodes.get(i6);
            if (cVar.getIsAttached()) {
                cVar.E2(new a(cVar));
                if (z5) {
                    p1.c<Node> cVarG = mVar.g();
                    Node[] nodeArr = cVarG.content;
                    int size2 = cVarG.getSize();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            node = null;
                            break;
                        }
                        node = nodeArr[i7];
                        if (Intrinsics.areEqual(node.getModifierNode(), cVar)) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    Node node2 = node;
                    if (node2 != null) {
                        node2.n();
                        node2.getPointerIds().a(pointerId);
                        androidx.collection.m0<androidx.collection.q0<Node>> m0Var = this.hitPointerIdsAndNodes;
                        androidx.collection.q0<Node> q0VarB = m0Var.b(pointerId);
                        if (q0VarB == null) {
                            q0VarB = new androidx.collection.q0<>(0, 1, null);
                            m0Var.q(pointerId, q0VarB);
                        }
                        q0VarB.n(node2);
                        mVar = node2;
                    } else {
                        z5 = false;
                    }
                }
                Node node3 = new Node(cVar);
                node3.getPointerIds().a(pointerId);
                androidx.collection.m0<androidx.collection.q0<Node>> m0Var2 = this.hitPointerIdsAndNodes;
                androidx.collection.q0<Node> q0VarB2 = m0Var2.b(pointerId);
                if (q0VarB2 == null) {
                    q0VarB2 = new androidx.collection.q0<>(0, 1, null);
                    m0Var2.q(pointerId, q0VarB2);
                }
                q0VarB2.n(node3);
                mVar.g().d(node3);
                mVar = node3;
            }
        }
        if (!prunePointerIdsAndChangesNotInNodesList) {
            return;
        }
        androidx.collection.m0<androidx.collection.q0<Node>> m0Var3 = this.hitPointerIdsAndNodes;
        long[] jArr = m0Var3.keys;
        Object[] objArr = m0Var3.values;
        long[] jArr2 = m0Var3.metadata;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j6 = jArr2[i8];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j6) < 128) {
                        int i11 = (i8 << 3) + i10;
                        f(jArr[i11], (androidx.collection.q0) objArr[i11]);
                    }
                    j6 >>= 8;
                }
                if (i9 != 8) {
                    return;
                }
            }
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    public final void c() {
        if (this.clearNodeCacheAfterDispatchedEvent) {
            this.clearNodeCacheAfterDispatchedEvent = true;
        } else {
            this.root.c();
        }
    }

    public final boolean d(@NotNull h internalPointerEvent, boolean isInBounds) {
        if (!this.root.a(internalPointerEvent.b(), this.rootCoordinates, internalPointerEvent, isInBounds)) {
            return false;
        }
        boolean z5 = true;
        this.dispatchingEvent = true;
        boolean zF = this.root.f(internalPointerEvent.b(), this.rootCoordinates, internalPointerEvent, isInBounds);
        if (!this.root.e(internalPointerEvent) && !zF) {
            z5 = false;
        }
        this.dispatchingEvent = false;
        if (this.removeSpecificNodesAfterDispatchedEvent) {
            this.removeSpecificNodesAfterDispatchedEvent = false;
            int i6 = this.nodesToRemove.get_size();
            for (int i7 = 0; i7 < i6; i7++) {
                g(this.nodesToRemove.d(i7));
            }
            this.nodesToRemove.u();
        }
        if (this.dispatchCancelAfterDispatchedEvent) {
            this.dispatchCancelAfterDispatchedEvent = false;
            e();
        }
        if (this.clearNodeCacheAfterDispatchedEvent) {
            this.clearNodeCacheAfterDispatchedEvent = false;
            c();
        }
        return z5;
    }

    public final void e() {
        if (this.dispatchingEvent) {
            this.dispatchCancelAfterDispatchedEvent = true;
        } else {
            this.root.d();
            c();
        }
    }
}
