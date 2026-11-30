package z2;

import java.util.LinkedHashMap;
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
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u001f\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u000bR$\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010H\u001a\b\u0012\u0004\u0012\u00020\f0C8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010K\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020<8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010MR\u0014\u0010W\u001a\u00020T8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010\\\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010YR\u0016\u0010^\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010JR\u0014\u0010b\u001a\u00020_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u00100R\u0014\u0010l\u001a\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u00100R\u0014\u0010p\u001a\u00020m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0016\u0010t\u001a\u0004\u0018\u00010q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006u"}, d2 = {"Lz2/t0;", "Lx2/c0;", "Lz2/s0;", "Lz2/f1;", "coordinator", "<init>", "(Lz2/f1;)V", "Lx3/n;", "position", "", "u2", "(J)V", "Lx2/a;", "alignmentLine", "", "n2", "(Lx2/a;)I", "e2", "()V", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "v2", "t2", "height", "s0", "(I)I", "t0", "width", "m0", "X", "ancestor", "", "excludingAgnosticOffset", "w2", "(Lz2/t0;Z)J", "q", "Lz2/f1;", "q2", "()Lz2/f1;", "r", "J", "I1", "()J", "x2", "", "s", "Ljava/util/Map;", "oldAlignmentLines", "Lx2/a0;", "t", "Lx2/a0;", "r2", "()Lx2/a0;", "lookaheadLayoutCoordinates", "Lx2/e0;", "result", "u", "Lx2/e0;", "y2", "(Lx2/e0;)V", "_measureResult", "Landroidx/collection/p0;", "v", "Landroidx/collection/p0;", "o2", "()Landroidx/collection/p0;", "cachedAlignmentLinesMap", "y1", "()Lz2/s0;", "child", "B1", "()Z", "hasMeasureResult", "C1", "()Lx2/e0;", "measureResult", "m1", "isLookingAhead", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "getDensity", "()F", "density", "Q1", "fontScale", "G1", "parent", "Lz2/j0;", "J0", "()Lz2/j0;", "layoutNode", "Lx2/r;", "p", "()Lx2/r;", "coordinates", "Lx3/r;", "s2", "size", "Lx3/b;", "p2", "constraints", "Lz2/b;", "m2", "()Lz2/b;", "alignmentLinesOwner", "", "g", "()Ljava/lang/Object;", "parentData", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n30#2:687\n30#2:690\n80#3:688\n80#3:691\n1#4:689\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n439#1:687\n450#1:690\n439#1:688\n450#1:691\n*E\n"})
public abstract class t0 extends s0 implements x2.c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f1 coordinator;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Map<x2.a, Integer> oldAlignmentLines;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.e0 _measureResult;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long position = x3.n.INSTANCE.b();

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x2.a0 lookaheadLayoutCoordinates = new x2.a0(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.p0<x2.a> cachedAlignmentLinesMap = androidx.collection.z0.b();

    public t0(@NotNull f1 f1Var) {
        this.coordinator = f1Var;
    }

    private final void u2(long position) {
        if (!x3.n.h(getPosition(), position)) {
            x2(position);
            u0 lookaheadPassDelegate = getLayoutNode().getLayoutDelegate().getLookaheadPassDelegate();
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.e2();
            }
            L1(this.coordinator);
        }
        if (getIsPlacingForAlignment()) {
            return;
        }
        t1(C1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y2(x2.e0 e0Var) {
        Map<x2.a, Integer> map;
        if (e0Var != null) {
            Z0(x3.r.c((((long) e0Var.getHeight()) & 4294967295L) | (((long) e0Var.getWidth()) << 32)));
        } else {
            Z0(x3.r.INSTANCE.a());
        }
        if (!Intrinsics.areEqual(this._measureResult, e0Var) && e0Var != null && ((((map = this.oldAlignmentLines) != null && !map.isEmpty()) || !e0Var.q().isEmpty()) && !Intrinsics.areEqual(e0Var.q(), this.oldAlignmentLines))) {
            m2().getAlignmentLines().m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(e0Var.q());
        }
        this._measureResult = e0Var;
    }

    @Override // z2.s0
    public boolean B1() {
        return this._measureResult != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // z2.s0
    @NotNull
    public x2.e0 C1() throws KotlinNothingValueException {
        x2.e0 e0Var = this._measureResult;
        if (e0Var != null) {
            return e0Var;
        }
        w2.a.c("LookaheadDelegate has not been measured yet when measureResult is requested.");
        throw new KotlinNothingValueException();
    }

    @Override // z2.s0
    @Nullable
    public s0 G1() {
        f1 wrappedBy = this.coordinator.getWrappedBy();
        if (wrappedBy != null) {
            return wrappedBy.getLookaheadDelegate();
        }
        return null;
    }

    @Override // z2.s0
    /* JADX INFO: renamed from: I1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    @Override // z2.s0, z2.x0
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public j0 getLayoutNode() {
        return this.coordinator.getLayoutNode();
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    public abstract int X(int width);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public final void Y0(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) {
        u2(position);
        if (getIsShallowPlacing()) {
            return;
        }
        t2();
    }

    @Override // z2.s0
    public void e2() {
        Y0(getPosition(), 0.0f, null);
    }

    @Override // x2.f0, x2.n
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object getParentData() {
        return this.coordinator.getParentData();
    }

    @Override // x3.d
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // x2.o
    @NotNull
    public x3.t getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    public abstract int m0(int width);

    @Override // z2.s0, x2.o
    public boolean m1() {
        return true;
    }

    @NotNull
    public b m2() {
        b bVarO = this.coordinator.getLayoutNode().getLayoutDelegate().o();
        Intrinsics.checkNotNull(bVarO);
        return bVarO;
    }

    public final int n2(@NotNull x2.a alignmentLine) {
        return this.cachedAlignmentLinesMap.e(alignmentLine, androidx.customview.widget.a.INVALID_ID);
    }

    @NotNull
    protected final androidx.collection.p0<x2.a> o2() {
        return this.cachedAlignmentLinesMap;
    }

    @Override // z2.s0
    @NotNull
    public x2.r p() {
        return this.lookaheadLayoutCoordinates;
    }

    public final long p2() {
        return getMeasurementConstraints();
    }

    @NotNull
    /* JADX INFO: renamed from: q2, reason: from getter */
    public final f1 getCoordinator() {
        return this.coordinator;
    }

    @NotNull
    /* JADX INFO: renamed from: r2, reason: from getter */
    public final x2.a0 getLookaheadLayoutCoordinates() {
        return this.lookaheadLayoutCoordinates;
    }

    public abstract int s0(int height);

    public final long s2() {
        return x3.r.c((((long) getWidth()) << 32) | (((long) getHeight()) & 4294967295L));
    }

    public abstract int t0(int height);

    protected void t2() {
        C1().s();
    }

    public final void v2(long position) {
        u2(x3.n.m(position, getApparentToRealOffset()));
    }

    public final long w2(@NotNull t0 ancestor, boolean excludingAgnosticOffset) {
        long jB = x3.n.INSTANCE.b();
        while (!Intrinsics.areEqual(this, ancestor)) {
            if (!this.getIsPlacedUnderMotionFrameOfReference() || !excludingAgnosticOffset) {
                jB = x3.n.m(jB, this.getPosition());
            }
            f1 wrappedBy = this.coordinator.getWrappedBy();
            Intrinsics.checkNotNull(wrappedBy);
            this = wrappedBy.getLookaheadDelegate();
            Intrinsics.checkNotNull(this);
        }
        return jB;
    }

    public void x2(long j6) {
        this.position = j6;
    }

    @Override // z2.s0
    @Nullable
    public s0 y1() {
        f1 wrapped = this.coordinator.getWrapped();
        if (wrapped != null) {
            return wrapped.getLookaheadDelegate();
        }
        return null;
    }
}
