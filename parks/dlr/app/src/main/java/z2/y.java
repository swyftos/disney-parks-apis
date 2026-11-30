package z2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 I2\u00020\u0001:\u0002JKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010#\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001f¢\u0006\u0002\b!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b,\u0010-J7\u00108\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u001a\u0010?\u001a\u00020:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R.\u0010H\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006L"}, d2 = {"Lz2/y;", "Lz2/f1;", "Lz2/j0;", "layoutNode", "<init>", "(Lz2/j0;)V", "", "T3", "()V", "F2", "Lx3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "u0", "(J)Landroidx/compose/ui/layout/v;", "", "height", "s0", "(I)I", "width", "m0", "t0", "X", "Lx3/n;", "position", "", "zIndex", "Lk2/c;", "layer", "V0", "(JFLk2/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "Lx2/a;", "alignmentLine", "j1", "(Lx2/a;)I", "Landroidx/compose/ui/graphics/c0;", "canvas", "graphicsLayer", "t3", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "Lz2/f1$f;", "hitTestSource", "Lh2/e;", "pointerPosition", "Lz2/w;", "hitTestResult", "Lt2/o0;", "pointerType", "", "isInLayer", "e3", "(Lz2/f1$f;JLz2/w;IZ)V", "Lz2/g2;", "Y", "Lz2/g2;", "S3", "()Lz2/g2;", "tail", "Lz2/t0;", "value", "Z", "Lz2/t0;", "Q2", "()Lz2/t0;", "U3", "(Lz2/t0;)V", "lookaheadDelegate", "h0", "b", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n+ 2 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n1#1,250:1\n312#2,2:251\n207#3:253\n424#4,8:254\n424#4,8:263\n209#4,7:274\n1#5:262\n139#6:271\n238#7,2:272\n240#7,2:281\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n*L\n120#1:251,2\n123#1:253\n123#1:254,8\n175#1:263,8\n213#1:274,7\n201#1:271\n209#1:272,2\n209#1:281,2\n*E\n"})
public final class y extends f1 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.graphics.i1 f23592m0;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private final g2 tail;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @Nullable
    private t0 lookaheadDelegate;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lz2/y$b;", "Lz2/t0;", "<init>", "(Lz2/y;)V", "Lx3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "u0", "(J)Landroidx/compose/ui/layout/v;", "Lx2/a;", "alignmentLine", "", "j1", "(Lx2/a;)I", "", "t2", "()V", "height", "s0", "(I)I", "width", "m0", "t0", "X", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n512#2,2:251\n514#2:262\n207#3:253\n424#4,8:254\n1#5:263\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n*L\n74#1:251,2\n74#1:262\n77#1:253\n77#1:254,8\n*E\n"})
    private final class b extends t0 {
        public b() {
            super(y.this);
        }

        @Override // z2.t0, x2.n
        public int X(int width) {
            return getLayoutNode().i1(width);
        }

        @Override // z2.s0
        public int j1(@NotNull x2.a alignmentLine) {
            Integer num = m2().E().get(alignmentLine);
            int iIntValue = num != null ? num.intValue() : androidx.customview.widget.a.INVALID_ID;
            o2().u(alignmentLine, iIntValue);
            return iIntValue;
        }

        @Override // z2.t0, x2.n
        public int m0(int width) {
            return getLayoutNode().m1(width);
        }

        @Override // z2.t0, x2.n
        public int s0(int height) {
            return getLayoutNode().n1(height);
        }

        @Override // z2.t0, x2.n
        public int t0(int height) {
            return getLayoutNode().j1(height);
        }

        @Override // z2.t0
        protected void t2() {
            u0 u0VarI0 = getLayoutNode().i0();
            Intrinsics.checkNotNull(u0VarI0);
            u0VarI0.l2();
        }

        @Override // x2.c0
        @NotNull
        public androidx.compose.ui.layout.v u0(long constraints) {
            d1(constraints);
            p1.c<j0> cVarI0 = getLayoutNode().I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                u0 u0VarI0 = j0VarArr[i6].i0();
                Intrinsics.checkNotNull(u0VarI0);
                u0VarI0.v2(j0.g.NotUsed);
            }
            y2(getLayoutNode().getMeasurePolicy().c(this, getLayoutNode().O(), constraints));
            return this;
        }
    }

    static {
        androidx.compose.ui.graphics.i1 i1VarA = androidx.compose.ui.graphics.m.a();
        i1VarA.l(androidx.compose.ui.graphics.i0.INSTANCE.h());
        i1VarA.s(1.0f);
        i1VarA.r(androidx.compose.ui.graphics.j1.INSTANCE.b());
        f23592m0 = i1VarA;
    }

    public y(@NotNull j0 j0Var) {
        super(j0Var);
        this.tail = new g2();
        U2().L2(this);
        this.lookaheadDelegate = j0Var.getLookaheadRoot() != null ? new b() : null;
    }

    private final void T3() {
        if (getIsShallowPlacing()) {
            return;
        }
        getLayoutNode().l0().p2();
    }

    @Override // z2.f1
    public void F2() {
        if (getLookaheadDelegate() == null) {
            U3(new b());
        }
    }

    @Override // z2.f1
    @Nullable
    /* JADX INFO: renamed from: Q2, reason: from getter */
    public t0 getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // z2.f1
    @NotNull
    /* JADX INFO: renamed from: S3, reason: from getter and merged with bridge method [inline-methods] */
    public g2 U2() {
        return this.tail;
    }

    protected void U3(@Nullable t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z2.f1, androidx.compose.ui.layout.v
    public void V0(long position, float zIndex, @NotNull k2.c layer) {
        super.V0(position, zIndex, layer);
        T3();
    }

    @Override // x2.n
    public int X(int width) {
        return getLayoutNode().g1(width);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z2.f1, androidx.compose.ui.layout.v
    public void Y0(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) {
        super.Y0(position, zIndex, layerBlock);
        T3();
    }

    @Override // z2.f1
    public void e3(@NotNull f1.f hitTestSource, long pointerPosition, @NotNull w hitTestResult, int pointerType, boolean isInLayer) {
        f1.f fVar;
        boolean z5 = false;
        if (hitTestSource.d(getLayoutNode())) {
            if (R3(pointerPosition)) {
                z5 = true;
            } else if (t2.o0.g(pointerType, t2.o0.INSTANCE.d()) && (Float.floatToRawIntBits(B2(pointerPosition, R2())) & Integer.MAX_VALUE) < 2139095040) {
                isInLayer = false;
                z5 = true;
            }
        }
        if (z5) {
            int i6 = hitTestResult.hitDepth;
            p1.c<j0> cVarH0 = getLayoutNode().H0();
            j0[] j0VarArr = cVarH0.content;
            int size = cVarH0.getSize() - 1;
            while (size >= 0) {
                j0 j0Var = j0VarArr[size];
                if (j0Var.v()) {
                    fVar = hitTestSource;
                    fVar.b(j0Var, pointerPosition, hitTestResult, pointerType, isInLayer);
                    if (!hitTestResult.p()) {
                        continue;
                    } else if (!j0Var.w0().F3()) {
                        break;
                    } else {
                        hitTestResult.d();
                    }
                } else {
                    fVar = hitTestSource;
                }
                size--;
                hitTestSource = fVar;
            }
            hitTestResult.hitDepth = i6;
        }
    }

    @Override // z2.s0
    public int j1(@NotNull x2.a alignmentLine) {
        t0 lookaheadDelegate = getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.j1(alignmentLine);
        }
        Integer num = K2().E().get(alignmentLine);
        return num != null ? num.intValue() : androidx.customview.widget.a.INVALID_ID;
    }

    @Override // x2.n
    public int m0(int width) {
        return getLayoutNode().k1(width);
    }

    @Override // x2.n
    public int s0(int height) {
        return getLayoutNode().l1(height);
    }

    @Override // x2.n
    public int t0(int height) {
        return getLayoutNode().h1(height);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // z2.f1
    public void t3(@NotNull androidx.compose.ui.graphics.c0 canvas, @Nullable k2.c graphicsLayer) throws Throwable {
        r1 r1VarB = n0.b(getLayoutNode());
        p1.c<j0> cVarH0 = getLayoutNode().H0();
        j0[] j0VarArr = cVarH0.content;
        int size = cVarH0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.v()) {
                j0Var.draw$ui_release(canvas, graphicsLayer);
            }
        }
        if (r1VarB.getShowLayoutBounds()) {
            D2(canvas, f23592m0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.c0
    @NotNull
    public androidx.compose.ui.layout.v u0(long constraints) throws KotlinNothingValueException {
        if (getForceMeasureWithLookaheadConstraints()) {
            t0 lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            constraints = lookaheadDelegate.p2();
        }
        d1(constraints);
        p1.c<j0> cVarI0 = getLayoutNode().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6].l0().x2(j0.g.NotUsed);
        }
        B3(getLayoutNode().getMeasurePolicy().c(this, getLayoutNode().P(), constraints));
        o3();
        return this;
    }
}
