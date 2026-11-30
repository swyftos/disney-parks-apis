package t2;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.h1;
import z2.x1;

/* JADX INFO: renamed from: t2.l, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001d\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109¨\u0006>"}, d2 = {"Lt2/l;", "Lt2/m;", "Landroidx/compose/ui/e$c;", "modifierNode", "<init>", "(Landroidx/compose/ui/e$c;)V", "Lt2/o;", "oldEvent", "newEvent", "", "m", "(Lt2/o;Lt2/o;)Z", "", "j", "()V", "", "pointerIdValue", "Landroidx/collection/q0;", "hitNodes", "h", "(JLandroidx/collection/q0;)V", "Landroidx/collection/b0;", "Lt2/a0;", "changes", "Lx2/r;", "parentCoordinates", "Lt2/h;", "internalPointerEvent", "isInBounds", "f", "(Landroidx/collection/b0;Lx2/r;Lt2/h;Z)Z", "e", "(Lt2/h;)Z", "a", "d", "n", "b", "(Lt2/h;)V", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/ui/e$c;", "k", "()Landroidx/compose/ui/e$c;", "Lu2/b;", "Lu2/b;", "l", "()Lu2/b;", "pointerIds", "Landroidx/collection/b0;", "relevantChanges", "Lx2/r;", "coordinates", "g", "Lt2/o;", "pointerEvent", "Z", "wasIn", "i", "isIn", "hasExited", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n*L\n1#1,688:1\n633#1,5:697\n640#1:798\n633#1,5:799\n640#1:856\n424#2,8:689\n424#2,8:746\n424#2,8:848\n424#2,8:917\n94#3:702\n94#3:754\n94#3:804\n94#3:857\n94#3:925\n450#4,6:703\n460#4,2:710\n462#4,8:715\n470#4,9:726\n479#4,8:738\n450#4,6:755\n460#4,2:762\n462#4,8:767\n470#4,9:778\n479#4,8:790\n450#4,6:805\n460#4,2:812\n462#4,8:817\n470#4,9:828\n479#4,8:840\n450#4,6:858\n460#4,2:865\n462#4,8:870\n470#4,9:881\n479#4,8:893\n450#4,6:926\n460#4,2:933\n462#4,8:938\n470#4,9:949\n479#4,8:961\n247#5:709\n247#5:761\n247#5:811\n247#5:864\n247#5:932\n240#6,3:712\n243#6,3:735\n240#6,3:764\n243#6,3:787\n240#6,3:814\n243#6,3:837\n240#6,3:867\n243#6,3:890\n240#6,3:935\n243#6,3:958\n1107#7:723\n1085#7,2:724\n1107#7:775\n1085#7,2:776\n1107#7:825\n1085#7,2:826\n1107#7:878\n1085#7,2:879\n1107#7:946\n1085#7,2:947\n111#8,2:901\n111#8,2:906\n35#9,3:903\n39#9:908\n118#9:910\n35#9,5:911\n119#9:916\n35#9,3:969\n39#9:973\n40#10:909\n67#10:972\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n*L\n410#1:697,5\n410#1:798\n449#1:799,5\n449#1:856\n395#1:689,8\n421#1:746,8\n459#1:848,8\n650#1:917,8\n415#1:702\n435#1:754\n453#1:804\n487#1:857\n651#1:925\n415#1:703,6\n415#1:710,2\n415#1:715,8\n415#1:726,9\n415#1:738,8\n435#1:755,6\n435#1:762,2\n435#1:767,8\n435#1:778,9\n435#1:790,8\n453#1:805,6\n453#1:812,2\n453#1:817,8\n453#1:828,9\n453#1:840,8\n487#1:858,6\n487#1:865,2\n487#1:870,8\n487#1:881,9\n487#1:893,8\n651#1:926,6\n651#1:933,2\n651#1:938,8\n651#1:949,9\n651#1:961,8\n415#1:709\n435#1:761\n453#1:811\n487#1:864\n651#1:932\n415#1:712,3\n415#1:735,3\n435#1:764,3\n435#1:787,3\n453#1:814,3\n453#1:837,3\n487#1:867,3\n487#1:890,3\n651#1:935,3\n651#1:958,3\n415#1:723\n415#1:724,2\n435#1:775\n435#1:776,2\n453#1:825\n453#1:826,2\n487#1:878\n487#1:879,2\n651#1:946\n651#1:947,2\n504#1:901,2\n514#1:906,2\n509#1:903,3\n509#1:908\n563#1:910\n563#1:911,5\n563#1:916\n665#1:969,3\n665#1:973\n549#1:909\n676#1:972\n*E\n"})
public final class Node extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final androidx.compose.ui.e.c modifierNode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.r coordinates;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private o pointerEvent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean wasIn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final u2.b pointerIds = new u2.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.b0<PointerInputChange> relevantChanges = new androidx.collection.b0<>(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isIn = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean hasExited = true;

    public Node(@NotNull androidx.compose.ui.e.c cVar) {
        this.modifierNode = cVar;
    }

    private final void j() {
        this.relevantChanges.a();
        this.coordinates = null;
    }

    private final boolean m(o oldEvent, o newEvent) {
        if (oldEvent == null || oldEvent.c().size() != newEvent.c().size()) {
            return true;
        }
        int size = newEvent.c().size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!h2.e.j(oldEvent.c().get(i6).getPosition(), newEvent.c().get(i6).getPosition())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:107:0x028e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0260  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v29 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // t2.m
    public boolean a(@org.jetbrains.annotations.NotNull androidx.collection.b0<t2.PointerInputChange> r46, @org.jetbrains.annotations.NotNull x2.r r47, @org.jetbrains.annotations.NotNull t2.h r48, boolean r49) {
        /*
            Method dump skipped, instruction units count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.Node.a(androidx.collection.b0, x2.r, t2.h, boolean):boolean");
    }

    @Override // t2.m
    public void b(@NotNull h internalPointerEvent) {
        super.b(internalPointerEvent);
        o oVar = this.pointerEvent;
        if (oVar == null) {
            return;
        }
        this.wasIn = this.isIn;
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            PointerInputChange pointerInputChange = listC.get(i6);
            boolean pressed = pointerInputChange.getPressed();
            boolean zA = internalPointerEvent.a(pointerInputChange.getId());
            boolean z5 = this.isIn;
            if ((!pressed && !zA) || (!pressed && !z5)) {
                this.pointerIds.g(pointerInputChange.getId());
            }
        }
        this.isIn = false;
        this.hasExited = s.i(oVar.getType(), s.INSTANCE.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // t2.m
    public void d() {
        p1.c<Node> cVarG = g();
        Node[] nodeArr = cVarG.content;
        int size = cVarG.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            nodeArr[i6].d();
        }
        androidx.compose.ui.e.c cVarI = this.modifierNode;
        int iA = h1.a(16);
        p1.c cVar = null;
        while (cVarI != 0) {
            if (cVarI instanceof x1) {
                ((x1) cVarI).t0();
            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate();
                int i7 = 0;
                cVarI = cVarI;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i7++;
                        if (i7 == 1) {
                            cVarI = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                            }
                            if (cVarI != 0) {
                                cVar.d(cVarI);
                                cVarI = 0;
                            }
                            cVar.d(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    cVarI = cVarI;
                }
                if (i7 == 1) {
                }
            }
            cVarI = z2.k.i(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // t2.m
    public boolean e(@org.jetbrains.annotations.NotNull t2.h r14) {
        /*
            r13 = this;
            androidx.collection.b0<t2.a0> r0 = r13.relevantChanges
            boolean r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto Lb
            goto L9c
        Lb:
            androidx.compose.ui.e$c r0 = r13.modifierNode
            boolean r0 = r0.getIsAttached()
            if (r0 != 0) goto L15
            goto L9c
        L15:
            t2.o r0 = r13.pointerEvent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            x2.r r2 = r13.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r2 = r2.a()
            androidx.compose.ui.e$c r4 = r13.modifierNode
            r5 = 16
            int r6 = z2.h1.a(r5)
            r7 = 0
            r8 = r7
        L2d:
            r9 = 1
            if (r4 == 0) goto L7d
            boolean r10 = r4 instanceof z2.x1
            if (r10 == 0) goto L3c
            z2.x1 r4 = (z2.x1) r4
            t2.q r9 = t2.q.Final
            r4.d1(r0, r9, r2)
            goto L78
        L3c:
            int r10 = r4.getKindSet()
            r10 = r10 & r6
            if (r10 == 0) goto L78
            boolean r10 = r4 instanceof z2.m
            if (r10 == 0) goto L78
            r10 = r4
            z2.m r10 = (z2.m) r10
            androidx.compose.ui.e$c r10 = r10.getDelegate()
            r11 = r1
        L4f:
            if (r10 == 0) goto L75
            int r12 = r10.getKindSet()
            r12 = r12 & r6
            if (r12 == 0) goto L70
            int r11 = r11 + 1
            if (r11 != r9) goto L5e
            r4 = r10
            goto L70
        L5e:
            if (r8 != 0) goto L67
            p1.c r8 = new p1.c
            androidx.compose.ui.e$c[] r12 = new androidx.compose.ui.e.c[r5]
            r8.<init>(r12, r1)
        L67:
            if (r4 == 0) goto L6d
            r8.d(r4)
            r4 = r7
        L6d:
            r8.d(r10)
        L70:
            androidx.compose.ui.e$c r10 = r10.getChild()
            goto L4f
        L75:
            if (r11 != r9) goto L78
            goto L2d
        L78:
            androidx.compose.ui.e$c r4 = z2.k.b(r8)
            goto L2d
        L7d:
            androidx.compose.ui.e$c r0 = r13.modifierNode
            boolean r0 = r0.getIsAttached()
            if (r0 == 0) goto L9b
            p1.c r0 = r13.g()
            T[] r2 = r0.content
            int r0 = r0.getSize()
        L8f:
            if (r1 >= r0) goto L9b
            r3 = r2[r1]
            t2.l r3 = (t2.Node) r3
            r3.e(r14)
            int r1 = r1 + 1
            goto L8f
        L9b:
            r1 = r9
        L9c:
            r13.b(r14)
            r13.j()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.Node.e(t2.h):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // t2.m
    public boolean f(@org.jetbrains.annotations.NotNull androidx.collection.b0<t2.PointerInputChange> r12, @org.jetbrains.annotations.NotNull x2.r r13, @org.jetbrains.annotations.NotNull t2.h r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.Node.f(androidx.collection.b0, x2.r, t2.h, boolean):boolean");
    }

    @Override // t2.m
    public void h(long pointerIdValue, @NotNull androidx.collection.q0<Node> hitNodes) {
        if (this.pointerIds.c(pointerIdValue) && !hitNodes.a(this)) {
            this.pointerIds.g(pointerIdValue);
            this.relevantChanges.j(pointerIdValue);
        }
        p1.c<Node> cVarG = g();
        Node[] nodeArr = cVarG.content;
        int size = cVarG.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            nodeArr[i6].h(pointerIdValue, hitNodes);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final androidx.compose.ui.e.c getModifierNode() {
        return this.modifierNode;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final u2.b getPointerIds() {
        return this.pointerIds;
    }

    public final void n() {
        this.isIn = true;
    }

    @NotNull
    public String toString() {
        return "Node(modifierNode=" + this.modifierNode + ", children=" + g() + ", pointerIds=" + this.pointerIds + ')';
    }
}
