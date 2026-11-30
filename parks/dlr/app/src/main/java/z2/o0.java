package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010,\u001a\u00020%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\"\u00104\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0012\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\"\u00107\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\u001fR\"\u0010=\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010A\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R*\u0010E\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0012\u001a\u0004\b1\u0010\u001d\"\u0004\bD\u0010\u001fR*\u0010H\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0012\u001a\u0004\b-\u0010\u001d\"\u0004\bG\u0010\u001fR*\u0010J\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b!\u0010:\"\u0004\bI\u0010<R*\u0010N\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0012\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001fR*\u0010Q\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010\u001fR*\u0010T\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0016\u001a\u0004\b&\u0010:\"\u0004\bS\u0010<R\u001a\u0010Y\u001a\u00020U8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010V\u001a\u0004\bW\u0010XR(\u0010^\u001a\u0004\u0018\u00010Z2\b\u0010B\u001a\u0004\u0018\u00010Z8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bL\u0010[\u001a\u0004\b\\\u0010]R\u0011\u0010b\u001a\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010d\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bC\u0010cR\u0013\u0010e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bF\u0010cR\u0014\u0010f\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010:R\u0014\u0010h\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010:R\u0014\u0010j\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u001dR\u0014\u0010k\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u001dR\u0014\u0010n\u001a\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010mR\u0016\u0010o\u001a\u0004\u0018\u00010l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010m¨\u0006p"}, d2 = {"Lz2/o0;", "", "Lz2/j0;", "layoutNode", "<init>", "(Lz2/j0;)V", "", "D", "()V", "G", "E", "F", "H", "Lx3/b;", "constraints", "J", "(J)V", "a", "Z", "B", "K", "C", "I", "Lz2/j0;", "l", "()Lz2/j0;", "", "b", "g", "()Z", "P", "(Z)V", "detachedFromParentLookaheadPass", "c", "h", "Q", "detachedFromParentLookaheadPlacement", "Lz2/j0$e;", "d", "Lz2/j0$e;", "n", "()Lz2/j0$e;", "R", "(Lz2/j0$e;)V", "layoutState", "e", "t", "W", "lookaheadMeasurePending", "f", "r", "U", "lookaheadLayoutPending", "s", "V", "lookaheadLayoutPendingForAlignment", "", "x", "()I", "X", "(I)V", "nextChildLookaheadPlaceOrder", "i", "y", "Y", "nextChildPlaceOrder", "value", "j", "O", "coordinatesAccessedDuringPlacement", "k", "N", "coordinatesAccessedDuringModifierPlacement", "L", "childrenAccessingCoordinatesDuringPlacement", "m", "q", "T", "lookaheadCoordinatesAccessedDuringPlacement", "p", "S", "lookaheadCoordinatesAccessedDuringModifierPlacement", "o", "M", "childrenAccessingLookaheadCoordinatesDuringPlacement", "Lz2/w0;", "Lz2/w0;", "v", "()Lz2/w0;", "measurePassDelegate", "Lz2/u0;", "Lz2/u0;", "u", "()Lz2/u0;", "lookaheadPassDelegate", "Lz2/f1;", "z", "()Lz2/f1;", "outerCoordinator", "()Lx3/b;", "lastConstraints", "lastLookaheadConstraints", "height", "A", "width", "w", "measurePending", "layoutPending", "Lz2/b;", "()Lz2/b;", "alignmentLinesOwner", "lookaheadAlignmentLinesOwner", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"})
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean detachedFromParentLookaheadPass;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean detachedFromParentLookaheadPlacement;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadMeasurePending;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadLayoutPending;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadLayoutPendingForAlignment;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int nextChildLookaheadPlaceOrder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int nextChildPlaceOrder;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean coordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean coordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int childrenAccessingCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int childrenAccessingLookaheadCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u0 lookaheadPassDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j0.e layoutState = j0.e.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final w0 measurePassDelegate = new w0(this);

    public o0(@NotNull j0 j0Var) {
        this.layoutNode = j0Var;
    }

    public final int A() {
        return this.measurePassDelegate.getWidth();
    }

    public final void B() {
        this.measurePassDelegate.V1();
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.R1();
        }
    }

    public final void C() {
        this.measurePassDelegate.v2(true);
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.q2(true);
        }
    }

    public final void D() {
        this.measurePassDelegate.h2();
    }

    public final void E() {
        this.lookaheadLayoutPending = true;
        this.lookaheadLayoutPendingForAlignment = true;
    }

    public final void F() {
        this.lookaheadMeasurePending = true;
    }

    public final void G() {
        this.measurePassDelegate.i2();
    }

    public final void H() {
        j0.e eVarF0 = this.layoutNode.f0();
        if (eVarF0 == j0.e.LayingOut || eVarF0 == j0.e.LookaheadLayingOut) {
            if (this.measurePassDelegate.getLayingOutChildren()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarF0 == j0.e.LookaheadLayingOut) {
            u0 u0Var = this.lookaheadPassDelegate;
            if (u0Var == null || !u0Var.getLayingOutChildren()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.lookaheadPassDelegate = null;
        this.lookaheadLayoutPending = false;
        this.lookaheadMeasurePending = false;
    }

    public final void J(long constraints) {
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.m2(constraints);
        }
    }

    public final void K() {
        a aVarQ;
        this.measurePassDelegate.getAlignmentLines().p();
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var == null || (aVarQ = u0Var.getAlignmentLines()) == null) {
            return;
        }
        aVarQ.p();
    }

    public final void L(int i6) {
        int i7 = this.childrenAccessingCoordinatesDuringPlacement;
        this.childrenAccessingCoordinatesDuringPlacement = i6;
        if ((i7 == 0) != (i6 == 0)) {
            j0 j0VarA0 = this.layoutNode.A0();
            o0 layoutDelegate = j0VarA0 != null ? j0VarA0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i6 == 0) {
                    layoutDelegate.L(layoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.L(layoutDelegate.childrenAccessingCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    public final void M(int i6) {
        int i7 = this.childrenAccessingLookaheadCoordinatesDuringPlacement;
        this.childrenAccessingLookaheadCoordinatesDuringPlacement = i6;
        if ((i7 == 0) != (i6 == 0)) {
            j0 j0VarA0 = this.layoutNode.A0();
            o0 layoutDelegate = j0VarA0 != null ? j0VarA0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i6 == 0) {
                    layoutDelegate.M(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.M(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    public final void N(boolean z5) {
        if (this.coordinatesAccessedDuringModifierPlacement != z5) {
            this.coordinatesAccessedDuringModifierPlacement = z5;
            if (z5 && !this.coordinatesAccessedDuringPlacement) {
                L(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z5 || this.coordinatesAccessedDuringPlacement) {
                    return;
                }
                L(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void O(boolean z5) {
        if (this.coordinatesAccessedDuringPlacement != z5) {
            this.coordinatesAccessedDuringPlacement = z5;
            if (z5 && !this.coordinatesAccessedDuringModifierPlacement) {
                L(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z5 || this.coordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                L(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void P(boolean z5) {
        this.detachedFromParentLookaheadPass = z5;
    }

    public final void Q(boolean z5) {
        this.detachedFromParentLookaheadPlacement = z5;
    }

    public final void R(@NotNull j0.e eVar) {
        this.layoutState = eVar;
    }

    public final void S(boolean z5) {
        if (this.lookaheadCoordinatesAccessedDuringModifierPlacement != z5) {
            this.lookaheadCoordinatesAccessedDuringModifierPlacement = z5;
            if (z5 && !this.lookaheadCoordinatesAccessedDuringPlacement) {
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z5 || this.lookaheadCoordinatesAccessedDuringPlacement) {
                    return;
                }
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void T(boolean z5) {
        if (this.lookaheadCoordinatesAccessedDuringPlacement != z5) {
            this.lookaheadCoordinatesAccessedDuringPlacement = z5;
            if (z5 && !this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z5 || this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void U(boolean z5) {
        this.lookaheadLayoutPending = z5;
    }

    public final void V(boolean z5) {
        this.lookaheadLayoutPendingForAlignment = z5;
    }

    public final void W(boolean z5) {
        this.lookaheadMeasurePending = z5;
    }

    public final void X(int i6) {
        this.nextChildLookaheadPlaceOrder = i6;
    }

    public final void Y(int i6) {
        this.nextChildPlaceOrder = i6;
    }

    public final void Z() {
        j0 j0VarA0;
        if (this.measurePassDelegate.B2() && (j0VarA0 = this.layoutNode.A0()) != null) {
            j0.I1(j0VarA0, false, false, false, 7, null);
        }
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var == null || !u0Var.z2()) {
            return;
        }
        if (p0.a(this.layoutNode)) {
            j0 j0VarA1 = this.layoutNode.A0();
            if (j0VarA1 != null) {
                j0.I1(j0VarA1, false, false, false, 7, null);
                return;
            }
            return;
        }
        j0 j0VarA2 = this.layoutNode.A0();
        if (j0VarA2 != null) {
            j0.E1(j0VarA2, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.lookaheadPassDelegate == null) {
            this.lookaheadPassDelegate = new u0(this);
        }
    }

    @NotNull
    public final b b() {
        return this.measurePassDelegate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.childrenAccessingCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.childrenAccessingLookaheadCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.coordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.coordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPass() {
        return this.detachedFromParentLookaheadPass;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPlacement() {
        return this.detachedFromParentLookaheadPlacement;
    }

    public final int i() {
        return this.measurePassDelegate.getHeight();
    }

    @Nullable
    public final x3.b j() {
        return this.measurePassDelegate.y1();
    }

    @Nullable
    public final x3.b k() {
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            return u0Var.getLookaheadConstraints();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    public final boolean m() {
        return this.measurePassDelegate.getLayoutPending();
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final j0.e getLayoutState() {
        return this.layoutState;
    }

    @Nullable
    public final b o() {
        return this.lookaheadPassDelegate;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.lookaheadCoordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.lookaheadCoordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getLookaheadLayoutPending() {
        return this.lookaheadLayoutPending;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getLookaheadLayoutPendingForAlignment() {
        return this.lookaheadLayoutPendingForAlignment;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getLookaheadMeasurePending() {
        return this.lookaheadMeasurePending;
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final u0 getLookaheadPassDelegate() {
        return this.lookaheadPassDelegate;
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final w0 getMeasurePassDelegate() {
        return this.measurePassDelegate;
    }

    public final boolean w() {
        return this.measurePassDelegate.getMeasurePending();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getNextChildLookaheadPlaceOrder() {
        return this.nextChildLookaheadPlaceOrder;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getNextChildPlaceOrder() {
        return this.nextChildPlaceOrder;
    }

    @NotNull
    public final f1 z() {
        return this.layoutNode.getNodes().getOuterCoordinator();
    }
}
