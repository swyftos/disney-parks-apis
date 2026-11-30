package z2;

import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 Q2\u00020\u0001:\u0002RSB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J:\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0019\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b\u0018\u00010!¢\u0006\u0002\b#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/R*\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010>\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010F\u001a\u0004\u0018\u00010?2\b\u00100\u001a\u0004\u0018\u00010?8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010P\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006T"}, d2 = {"Lz2/f0;", "Lz2/f1;", "Lz2/j0;", "layoutNode", "Lz2/e0;", "measureNode", "<init>", "(Lz2/j0;Lz2/e0;)V", "", "W3", "()V", "F2", "Lx3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "u0", "(J)Landroidx/compose/ui/layout/v;", "", "height", "s0", "(I)I", "t0", "width", "m0", "X", "Lx3/n;", "position", "", "zIndex", "Lk2/c;", "layer", "V0", "(JFLk2/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "Lx2/a;", "alignmentLine", "j1", "(Lx2/a;)I", "Landroidx/compose/ui/graphics/c0;", "canvas", "graphicsLayer", "t3", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "value", "Y", "Lz2/e0;", "T3", "()Lz2/e0;", "X3", "(Lz2/e0;)V", "layoutModifierNode", "Z", "Lx3/b;", "U3", "()Lx3/b;", "Y3", "(Lx3/b;)V", "lookaheadConstraints", "Lz2/t0;", "h0", "Lz2/t0;", "Q2", "()Lz2/t0;", "Z3", "(Lz2/t0;)V", "lookaheadDelegate", "Landroidx/compose/ui/layout/c;", "Landroidx/compose/ui/layout/c;", "approachMeasureScope", "Landroidx/compose/ui/e$c;", "U2", "()Landroidx/compose/ui/e$c;", "tail", "V3", "()Lz2/f1;", "wrappedNonNull", "n0", "b", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,316:1\n114#2:317\n114#2:319\n247#3:318\n247#3:320\n1#4:321\n312#5,2:322\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n*L\n77#1:317\n47#1:319\n77#1:318\n47#1:320\n157#1:322,2\n*E\n"})
public final class f0 extends f1 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.graphics.i1 f23301o0;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private e0 layoutModifierNode;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @Nullable
    private x3.b lookaheadConstraints;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t0 lookaheadDelegate;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.layout.c approachMeasureScope;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lz2/f0$b;", "Lz2/t0;", "<init>", "(Lz2/f0;)V", "Lx3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "u0", "(J)Landroidx/compose/ui/layout/v;", "Lx2/a;", "alignmentLine", "", "j1", "(Lx2/a;)I", "height", "s0", "(I)I", "t0", "width", "m0", "X", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n1#1,316:1\n512#2,3:317\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n*L\n90#1:317,3\n*E\n"})
    private final class b extends t0 {
        public b() {
            super(f0.this);
        }

        @Override // z2.t0, x2.n
        public int X(int width) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.V3().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicHeight(this, lookaheadDelegate, width);
        }

        @Override // z2.s0
        public int j1(@NotNull x2.a alignmentLine) {
            int iB = g0.b(this, alignmentLine);
            o2().u(alignmentLine, iB);
            return iB;
        }

        @Override // z2.t0, x2.n
        public int m0(int width) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.V3().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicHeight(this, lookaheadDelegate, width);
        }

        @Override // z2.t0, x2.n
        public int s0(int height) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.V3().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicWidth(this, lookaheadDelegate, height);
        }

        @Override // z2.t0, x2.n
        public int t0(int height) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.V3().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicWidth(this, lookaheadDelegate, height);
        }

        @Override // x2.c0
        @NotNull
        public androidx.compose.ui.layout.v u0(long constraints) {
            f0 f0Var = f0.this;
            d1(constraints);
            f0Var.Y3(x3.b.a(constraints));
            e0 layoutModifierNode = f0Var.getLayoutModifierNode();
            t0 lookaheadDelegate = f0Var.V3().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            y2(layoutModifierNode.mo0measure3p2s80s(this, lookaheadDelegate, constraints));
            return this;
        }
    }

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013¢\u0006\u0002\b\u00158VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"z2/f0$c", "Lx2/e0;", "", "s", "()V", "", "b", "I", "getWidth", "()I", "width", "c", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements x2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ x2.e0 f23305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int height;

        c(x2.e0 e0Var, f0 f0Var) {
            this.f23305a = e0Var;
            t0 lookaheadDelegate = f0Var.getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            this.width = lookaheadDelegate.getWidth();
            t0 lookaheadDelegate2 = f0Var.getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate2);
            this.height = lookaheadDelegate2.getHeight();
        }

        @Override // x2.e0
        public int getHeight() {
            return this.height;
        }

        @Override // x2.e0
        public int getWidth() {
            return this.width;
        }

        @Override // x2.e0
        public Map<x2.a, Integer> q() {
            return this.f23305a.q();
        }

        @Override // x2.e0
        public Function1<x2.t0, Unit> r() {
            return this.f23305a.r();
        }

        @Override // x2.e0
        public void s() {
            this.f23305a.s();
        }
    }

    static {
        androidx.compose.ui.graphics.i1 i1VarA = androidx.compose.ui.graphics.m.a();
        i1VarA.l(androidx.compose.ui.graphics.i0.INSTANCE.b());
        i1VarA.s(1.0f);
        i1VarA.r(androidx.compose.ui.graphics.j1.INSTANCE.b());
        f23301o0 = i1VarA;
    }

    public f0(@NotNull j0 j0Var, @NotNull e0 e0Var) {
        super(j0Var);
        this.layoutModifierNode = e0Var;
        androidx.compose.ui.layout.c cVar = null;
        this.lookaheadDelegate = j0Var.getLookaheadRoot() != null ? new b() : null;
        if ((e0Var.getNode().getKindSet() & h1.a(512)) != 0) {
            Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            cVar = new androidx.compose.ui.layout.c(this, (androidx.compose.ui.layout.b) e0Var);
        }
        this.approachMeasureScope = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    private final void W3() {
        boolean z5;
        if (getIsShallowPlacing()) {
            return;
        }
        p3();
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        if (cVar != null) {
            androidx.compose.ui.layout.b bVarJ = cVar.getApproachNode();
            androidx.compose.ui.layout.v.a placementScope = getPlacementScope();
            t0 lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            if (bVarJ.Q(placementScope, lookaheadDelegate.getLookaheadLayoutCoordinates()) || cVar.getApproachMeasureRequired()) {
                z5 = false;
            } else {
                long jA = a();
                t0 lookaheadDelegate2 = getLookaheadDelegate();
                if (x3.r.d(jA, lookaheadDelegate2 != null ? x3.r.b(lookaheadDelegate2.s2()) : null)) {
                    long jA2 = V3().a();
                    t0 lookaheadDelegate3 = V3().getLookaheadDelegate();
                    if (x3.r.d(jA2, lookaheadDelegate3 != null ? x3.r.b(lookaheadDelegate3.s2()) : null)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
            }
            V3().A3(z5);
        }
        C1().s();
        V3().A3(false);
    }

    @Override // z2.f1
    public void F2() {
        if (getLookaheadDelegate() == null) {
            Z3(new b());
        }
    }

    @Override // z2.f1
    @Nullable
    /* JADX INFO: renamed from: Q2, reason: from getter */
    public t0 getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @NotNull
    /* JADX INFO: renamed from: T3, reason: from getter */
    public final e0 getLayoutModifierNode() {
        return this.layoutModifierNode;
    }

    @Override // z2.f1
    @NotNull
    public androidx.compose.ui.e.c U2() {
        return this.layoutModifierNode.getNode();
    }

    @Nullable
    /* JADX INFO: renamed from: U3, reason: from getter */
    public final x3.b getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z2.f1, androidx.compose.ui.layout.v
    public void V0(long position, float zIndex, @NotNull k2.c layer) {
        super.V0(position, zIndex, layer);
        W3();
    }

    @NotNull
    public final f1 V3() {
        f1 wrapped = getWrapped();
        Intrinsics.checkNotNull(wrapped);
        return wrapped;
    }

    @Override // x2.n
    public int X(int width) {
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        return cVar != null ? cVar.getApproachNode().w1(cVar, V3(), width) : this.layoutModifierNode.maxIntrinsicHeight(this, V3(), width);
    }

    public final void X3(@NotNull e0 e0Var) {
        if (!Intrinsics.areEqual(e0Var, this.layoutModifierNode)) {
            androidx.compose.ui.e.c node = e0Var.getNode();
            if ((node.getKindSet() & h1.a(512)) != 0) {
                Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                androidx.compose.ui.layout.b bVar = (androidx.compose.ui.layout.b) e0Var;
                androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
                if (cVar != null) {
                    cVar.x(bVar);
                } else {
                    cVar = new androidx.compose.ui.layout.c(this, bVar);
                }
                this.approachMeasureScope = cVar;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = e0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z2.f1, androidx.compose.ui.layout.v
    public void Y0(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) {
        super.Y0(position, zIndex, layerBlock);
        W3();
    }

    public final void Y3(@Nullable x3.b bVar) {
        this.lookaheadConstraints = bVar;
    }

    protected void Z3(@Nullable t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    @Override // z2.s0
    public int j1(@NotNull x2.a alignmentLine) {
        t0 lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.n2(alignmentLine) : g0.b(this, alignmentLine);
    }

    @Override // x2.n
    public int m0(int width) {
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        return cVar != null ? cVar.getApproachNode().Y0(cVar, V3(), width) : this.layoutModifierNode.minIntrinsicHeight(this, V3(), width);
    }

    @Override // x2.n
    public int s0(int height) {
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        return cVar != null ? cVar.getApproachNode().R(cVar, V3(), height) : this.layoutModifierNode.minIntrinsicWidth(this, V3(), height);
    }

    @Override // x2.n
    public int t0(int height) {
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        return cVar != null ? cVar.getApproachNode().i1(cVar, V3(), height) : this.layoutModifierNode.maxIntrinsicWidth(this, V3(), height);
    }

    @Override // z2.f1
    public void t3(@NotNull androidx.compose.ui.graphics.c0 canvas, @Nullable k2.c graphicsLayer) {
        f1 wrapped;
        V3().C2(canvas, graphicsLayer);
        if (!n0.b(getLayoutNode()).getShowLayoutBounds() || (wrapped = getWrapped()) == null) {
            return;
        }
        if (x3.r.e(a(), wrapped.a()) && x3.n.h(wrapped.getPosition(), x3.n.INSTANCE.b())) {
            return;
        }
        D2(canvas, f23301o0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    @Override // x2.c0
    @NotNull
    public androidx.compose.ui.layout.v u0(long constraints) throws KotlinNothingValueException {
        x2.e0 e0VarMo0measure3p2s80s;
        boolean z5;
        if (getForceMeasureWithLookaheadConstraints()) {
            x3.b bVar = this.lookaheadConstraints;
            if (bVar == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            constraints = bVar.getValue();
        }
        d1(constraints);
        androidx.compose.ui.layout.c cVar = this.approachMeasureScope;
        if (cVar != null) {
            androidx.compose.ui.layout.b bVarJ = cVar.getApproachNode();
            cVar.v(bVarJ.y1(cVar.t()) || !x3.b.e(constraints, getLookaheadConstraints()));
            if (!cVar.getApproachMeasureRequired()) {
                V3().z3(true);
            }
            e0VarMo0measure3p2s80s = bVarJ.R1(cVar, V3(), constraints);
            V3().z3(false);
            int width = e0VarMo0measure3p2s80s.getWidth();
            t0 lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            if (width == lookaheadDelegate.getWidth()) {
                int height = e0VarMo0measure3p2s80s.getHeight();
                t0 lookaheadDelegate2 = getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate2);
                z5 = height == lookaheadDelegate2.getHeight();
            }
            if (!cVar.getApproachMeasureRequired()) {
                long jA = V3().a();
                t0 lookaheadDelegate3 = V3().getLookaheadDelegate();
                if (x3.r.d(jA, lookaheadDelegate3 != null ? x3.r.b(lookaheadDelegate3.s2()) : null) && !z5) {
                    e0VarMo0measure3p2s80s = new c(e0VarMo0measure3p2s80s, this);
                }
            }
        } else {
            e0VarMo0measure3p2s80s = getLayoutModifierNode().mo0measure3p2s80s(this, V3(), constraints);
        }
        B3(e0VarMo0measure3p2s80s);
        o3();
        return this;
    }
}
