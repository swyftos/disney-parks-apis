package z2;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b\"\u0010\u001dJ\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b#\u0010\u001dJ\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010%\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0005J\u001f\u0010(\u001a\u00020\t2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\u0011J\u001d\u0010+\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b1\u0010\u0018J\u0017\u00103\u001a\u00020\r2\b\b\u0002\u00102\u001a\u00020\t¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b5\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010A\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u00104R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020-0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010N\u001a\u00020J2\u0006\u0010K\u001a\u00020J8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\bL\u0010MR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020O0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0018\u0010R\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010QR\u0016\u0010U\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0018\u0010X\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0018\u0010Z\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0018\u0010\\\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010WR\u0018\u0010^\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010WR\u0018\u0010`\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010WR\u0011\u0010b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\ba\u0010?R\u0011\u0010d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bc\u0010?R$\u0010f\u001a\u0004\u0018\u00010e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006l"}, d2 = {"Lz2/v0;", "", "Lz2/j0;", "root", "<init>", "(Lz2/j0;)V", "layoutNode", "Lx3/b;", "constraints", "", "g", "(Lz2/j0;Lx3/b;)Z", "h", "", "D", "j", "d", "()V", "affectsLookahead", "relayoutNeeded", "C", "(Lz2/j0;ZZ)Z", "i", "E", "(Lz2/j0;Z)V", "node", "A", "l", "y", "(Lz2/j0;Z)Z", "M", "(J)V", "forced", "G", "J", "F", "I", "H", "Lkotlin/Function0;", "onLayout", "v", "(Lkotlin/jvm/functions/Function0;)Z", "x", "w", "(Lz2/j0;J)V", "Lz2/r1$b;", "listener", "B", "(Lz2/r1$b;)V", "k", "forceDispatch", "e", "(Z)V", "z", "a", "Lz2/j0;", "Lz2/p;", "b", "Lz2/p;", "relayoutNodes", "c", "Z", "o", "()Z", "setDuringMeasureLayout$ui_release", "duringMeasureLayout", "duringFullMeasureLayoutPass", "Lz2/n1;", "Lz2/n1;", "onPositionedDispatcher", "Lp1/c;", "f", "Lp1/c;", "onLayoutCompletedListeners", "", "value", "s", "()J", "measureIteration", "Lz2/v0$a;", "postponedMeasureRequests", "Lx3/b;", "rootConstraints", "Lz2/q0;", "Lz2/q0;", "consistencyChecker", "u", "(Lz2/j0;)Z", "remeasureCanAffectParentSize", "t", "measuredByPlacedParent", "n", "canAffectPlacedParent", "m", "canAffectParentInLookahead", "r", "lookaheadRemeasureCanAffectParentSize", "p", "hasPendingMeasureOrLayout", "q", "hasPendingOnPositionedCallbacks", "Lz2/a2$a;", "uncaughtExceptionHandler", "Lz2/a2$a;", "getUncaughtExceptionHandler$ui_release", "()Lz2/a2$a;", "L", "(Lz2/a2$a;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasureAndLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 5 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 6 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,810:1\n514#1:829\n515#1:832\n517#1,10:834\n530#1,3:869\n527#1,9:872\n514#1:881\n515#1:884\n517#1,19:886\n514#1:918\n515#1:921\n517#1:923\n518#1,18:928\n1107#2:811\n1085#2,2:812\n1107#2:814\n1085#2,2:815\n103#3,4:817\n103#3,4:821\n57#3,4:825\n103#3,2:830\n106#3:833\n103#3,2:882\n106#3:885\n103#3,4:914\n103#3,2:919\n106#3:922\n103#3,4:924\n103#3,4:955\n103#3,4:959\n103#3,4:963\n57#3,4:986\n103#3,4:990\n222#4,5:844\n227#4,19:850\n107#5:849\n207#6:905\n207#6:946\n207#6:994\n424#7,8:906\n424#7,8:947\n643#7,2:967\n424#7,8:969\n519#7:977\n424#7,8:978\n424#7,8:995\n*S KotlinDebug\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n*L\n398#1:829\n398#1:832\n398#1:834,10\n398#1:869,3\n398#1:872,9\n432#1:881\n432#1:884\n432#1:886,19\n473#1:918\n473#1:921\n473#1:923\n473#1:928,18\n67#1:811\n67#1:812,2\n88#1:814\n88#1:815,2\n75#1:817,4\n97#1:821,4\n138#1:825,4\n398#1:830,2\n398#1:833\n432#1:882,2\n432#1:885\n472#1:914,4\n473#1:919,2\n473#1:922\n473#1:924,4\n514#1:955,4\n517#1:959,4\n518#1:963,4\n671#1:986,4\n676#1:990,4\n400#1:844,5\n400#1:850,19\n400#1:849\n452#1:905\n502#1:946\n694#1:994\n452#1:906,8\n502#1:947,8\n538#1:967,2\n542#1:969,8\n626#1:977\n627#1:978,8\n694#1:995,8\n*E\n"})
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p relayoutNodes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean duringMeasureLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean duringFullMeasureLayoutPass;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n1 onPositionedDispatcher;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<r1.b> onLayoutCompletedListeners;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long measureIteration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<a> postponedMeasureRequests;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.b rootConstraints;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final q0 consistencyChecker;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lz2/v0$a;", "", "Lz2/j0;", "node", "", "isLookahead", "isForced", "<init>", "(Lz2/j0;ZZ)V", "a", "Lz2/j0;", "()Lz2/j0;", "b", "Z", "c", "()Z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final j0 node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isLookahead;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isForced;

        public a(@NotNull j0 j0Var, boolean z5, boolean z6) {
            this.node = j0Var;
            this.isLookahead = z5;
            this.isForced = z6;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final j0 getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsForced() {
            return this.isForced;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsLookahead() {
            return this.isLookahead;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23549a;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j0.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[j0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23549a = iArr;
        }
    }

    public v0(@NotNull j0 j0Var) {
        this.root = j0Var;
        r1.Companion companion = r1.INSTANCE;
        p pVar = new p(companion.a());
        this.relayoutNodes = pVar;
        this.onPositionedDispatcher = new n1();
        this.onLayoutCompletedListeners = new p1.c<>(new r1.b[16], 0);
        this.measureIteration = 1L;
        p1.c<a> cVar = new p1.c<>(new a[16], 0);
        this.postponedMeasureRequests = cVar;
        this.consistencyChecker = companion.a() ? new q0(j0Var, pVar, cVar.i()) : null;
    }

    private final void A(j0 node, boolean affectsLookahead) {
        if (y(node, affectsLookahead)) {
            C(node, affectsLookahead, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean C(j0 layoutNode, boolean affectsLookahead, boolean relayoutNeeded) {
        x3.b bVar;
        boolean zG;
        j0 j0VarA0;
        if (layoutNode.getIsDeactivated()) {
            return false;
        }
        if (!layoutNode.v() && !layoutNode.W0() && !n(layoutNode) && !Intrinsics.areEqual(layoutNode.X0(), Boolean.TRUE) && !m(layoutNode) && !layoutNode.L()) {
            return false;
        }
        if (layoutNode == this.root) {
            bVar = this.rootConstraints;
            Intrinsics.checkNotNull(bVar);
        } else {
            bVar = null;
        }
        if (affectsLookahead) {
            zG = layoutNode.h0() ? g(layoutNode, bVar) : false;
            if (relayoutNeeded && ((zG || layoutNode.g0()) && Intrinsics.areEqual(layoutNode.X0(), Boolean.TRUE))) {
                layoutNode.b1();
            }
        } else {
            boolean zH = layoutNode.m0() ? h(layoutNode, bVar) : false;
            if (relayoutNeeded && layoutNode.e0() && (layoutNode == this.root || ((j0VarA0 = layoutNode.A0()) != null && j0VarA0.v() && layoutNode.W0()))) {
                if (layoutNode == this.root) {
                    layoutNode.t1(0, 0);
                } else {
                    layoutNode.z1();
                }
                this.onPositionedDispatcher.d(layoutNode);
                n0.b(layoutNode).getRectManager().k(layoutNode);
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
            }
            zG = zH;
        }
        i();
        return zG;
    }

    private final void D(j0 layoutNode) {
        p1.c<j0> cVarI0 = layoutNode.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (u(j0Var)) {
                if (p0.a(j0Var)) {
                    E(j0Var, true);
                } else {
                    D(j0Var);
                }
            }
        }
    }

    private final void E(j0 layoutNode, boolean affectsLookahead) {
        x3.b bVar;
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (layoutNode == this.root) {
            bVar = this.rootConstraints;
            Intrinsics.checkNotNull(bVar);
        } else {
            bVar = null;
        }
        if (affectsLookahead) {
            g(layoutNode, bVar);
        } else {
            h(layoutNode, bVar);
        }
    }

    public static /* synthetic */ boolean K(v0 v0Var, j0 j0Var, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return v0Var.J(j0Var, z5);
    }

    private final void d() {
        p1.c<r1.b> cVar = this.onLayoutCompletedListeners;
        r1.b[] bVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            bVarArr[i6].q();
        }
        this.onLayoutCompletedListeners.j();
    }

    public static /* synthetic */ void f(v0 v0Var, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        v0Var.e(z5);
    }

    private final boolean g(j0 layoutNode, x3.b constraints) {
        if (layoutNode.getLookaheadRoot() == null) {
            return false;
        }
        boolean zZ0 = constraints != null ? layoutNode.Z0(constraints) : j0.a1(layoutNode, null, 1, null);
        j0 j0VarA0 = layoutNode.A0();
        if (zZ0 && j0VarA0 != null) {
            if (j0VarA0.getLookaheadRoot() == null) {
                j0.I1(j0VarA0, false, false, false, 3, null);
                return zZ0;
            }
            if (layoutNode.q0() == j0.g.InMeasureBlock) {
                j0.E1(j0VarA0, false, false, false, 3, null);
                return zZ0;
            }
            if (layoutNode.q0() == j0.g.InLayoutBlock) {
                j0.C1(j0VarA0, false, 1, null);
            }
        }
        return zZ0;
    }

    private final boolean h(j0 layoutNode, x3.b constraints) {
        boolean zV1 = constraints != null ? layoutNode.v1(constraints) : j0.w1(layoutNode, null, 1, null);
        j0 j0VarA0 = layoutNode.A0();
        if (zV1 && j0VarA0 != null) {
            if (layoutNode.o0() == j0.g.InMeasureBlock) {
                j0.I1(j0VarA0, false, false, false, 3, null);
                return zV1;
            }
            if (layoutNode.o0() == j0.g.InLayoutBlock) {
                j0.G1(j0VarA0, false, 1, null);
            }
        }
        return zV1;
    }

    private final void i() {
        if (this.postponedMeasureRequests.getSize() != 0) {
            p1.c<a> cVar = this.postponedMeasureRequests;
            a[] aVarArr = cVar.content;
            int size = cVar.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                a aVar = aVarArr[i6];
                if (aVar.getNode().t()) {
                    if (aVar.getIsLookahead()) {
                        j0.E1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                    } else {
                        j0.I1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                    }
                }
            }
            this.postponedMeasureRequests.j();
        }
    }

    private final void j(j0 layoutNode) {
        p1.c<j0> cVarI0 = layoutNode.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (Intrinsics.areEqual(j0Var.X0(), Boolean.TRUE) && !j0Var.getIsDeactivated()) {
                if (this.relayoutNodes.f(j0Var, true)) {
                    j0Var.b1();
                }
                j(j0Var);
            }
        }
    }

    private final void l(j0 layoutNode, boolean affectsLookahead) {
        p1.c<j0> cVarI0 = layoutNode.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if ((!affectsLookahead && u(j0Var)) || (affectsLookahead && r(j0Var))) {
                if (p0.a(j0Var) && !affectsLookahead) {
                    if (j0Var.h0() && this.relayoutNodes.f(j0Var, true)) {
                        C(j0Var, true, false);
                    } else {
                        k(j0Var, true);
                    }
                }
                A(j0Var, affectsLookahead);
                if (!y(j0Var, affectsLookahead)) {
                    l(j0Var, affectsLookahead);
                }
            }
        }
        A(layoutNode, affectsLookahead);
    }

    private final boolean m(j0 j0Var) {
        z2.b bVarO;
        z2.a aVarQ;
        if (j0Var.h0()) {
            return (j0Var.q0() == j0.g.NotUsed && ((bVarO = j0Var.getLayoutDelegate().o()) == null || (aVarQ = bVarO.getAlignmentLines()) == null || !aVarQ.k())) ? false : true;
        }
        return false;
    }

    private final boolean n(j0 j0Var) {
        return j0Var.m0() && t(j0Var);
    }

    private final boolean r(j0 j0Var) {
        z2.b bVarO;
        z2.a aVarQ;
        return j0Var.q0() == j0.g.InMeasureBlock || !((bVarO = j0Var.getLayoutDelegate().o()) == null || (aVarQ = bVarO.getAlignmentLines()) == null || !aVarQ.k());
    }

    private final boolean t(j0 j0Var) {
        do {
            if (j0Var.o0() == j0.g.NotUsed && !j0Var.getLayoutDelegate().b().getAlignmentLines().k()) {
                j0 j0VarA0 = j0Var.A0();
                if ((j0VarA0 != null ? j0VarA0.f0() : null) != j0.e.Measuring) {
                    return false;
                }
            }
            j0Var = j0Var.A0();
            if (j0Var == null) {
                return false;
            }
        } while (!j0Var.v());
        return true;
    }

    private final boolean u(j0 j0Var) {
        return j0Var.o0() == j0.g.InMeasureBlock || j0Var.getLayoutDelegate().b().getAlignmentLines().k();
    }

    private final boolean y(j0 j0Var, boolean z5) {
        return z5 ? j0Var.h0() : j0Var.m0();
    }

    public final void B(@NotNull r1.b listener) {
        this.onLayoutCompletedListeners.d(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean F(@NotNull j0 layoutNode, boolean forced) throws NoWhenBranchMatchedException {
        int i6 = b.f23549a[layoutNode.f0().ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4 && i6 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((layoutNode.h0() || layoutNode.g0()) && !forced) {
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
                return false;
            }
            layoutNode.d1();
            layoutNode.c1();
            if (layoutNode.getIsDeactivated()) {
                return false;
            }
            j0 j0VarA0 = layoutNode.A0();
            if (Intrinsics.areEqual(layoutNode.X0(), Boolean.TRUE) && ((j0VarA0 == null || !j0VarA0.h0()) && (j0VarA0 == null || !j0VarA0.g0()))) {
                this.relayoutNodes.d(layoutNode, b0.LookaheadPlacement);
            } else if (layoutNode.v() && ((j0VarA0 == null || !j0VarA0.e0()) && (j0VarA0 == null || !j0VarA0.m0()))) {
                this.relayoutNodes.d(layoutNode, b0.Placement);
            }
            return !this.duringFullMeasureLayoutPass;
        }
        q0 q0Var2 = this.consistencyChecker;
        if (q0Var2 != null) {
            q0Var2.a();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean G(@NotNull j0 layoutNode, boolean forced) throws NoWhenBranchMatchedException {
        j0 j0VarA0;
        j0 j0VarA1;
        if (!(layoutNode.getLookaheadRoot() != null)) {
            w2.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i6 = b.f23549a[layoutNode.f0().ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3 && i6 != 4) {
                if (i6 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.h0() && !forced) {
                    return false;
                }
                layoutNode.e1();
                layoutNode.f1();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if ((Intrinsics.areEqual(layoutNode.X0(), Boolean.TRUE) || m(layoutNode)) && ((j0VarA0 = layoutNode.A0()) == null || !j0VarA0.h0())) {
                    this.relayoutNodes.d(layoutNode, b0.LookaheadMeasurement);
                } else if ((layoutNode.v() || n(layoutNode)) && ((j0VarA1 = layoutNode.A0()) == null || !j0VarA1.m0())) {
                    this.relayoutNodes.d(layoutNode, b0.Measurement);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.d(new a(layoutNode, true, forced));
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
        }
        return false;
    }

    public final void H(@NotNull j0 layoutNode) {
        this.onPositionedDispatcher.d(layoutNode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean I(@NotNull j0 layoutNode, boolean forced) throws NoWhenBranchMatchedException {
        int i6 = b.f23549a[layoutNode.f0().ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
            return false;
        }
        if (i6 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        j0 j0VarA0 = layoutNode.A0();
        boolean z5 = j0VarA0 == null || j0VarA0.v();
        if (!forced && (layoutNode.m0() || (layoutNode.e0() && layoutNode.v() == z5 && layoutNode.v() == layoutNode.W0()))) {
            q0 q0Var2 = this.consistencyChecker;
            if (q0Var2 != null) {
                q0Var2.a();
            }
            return false;
        }
        layoutNode.c1();
        if (!layoutNode.getIsDeactivated() && layoutNode.W0() && z5) {
            if ((j0VarA0 == null || !j0VarA0.e0()) && (j0VarA0 == null || !j0VarA0.m0())) {
                this.relayoutNodes.d(layoutNode, b0.Placement);
            }
            if (!this.duringFullMeasureLayoutPass) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean J(@NotNull j0 layoutNode, boolean forced) throws NoWhenBranchMatchedException {
        int i6 = b.f23549a[layoutNode.f0().ordinal()];
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3 && i6 != 4) {
                if (i6 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.m0() && !forced) {
                    return false;
                }
                layoutNode.f1();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if (!layoutNode.v() && !n(layoutNode)) {
                    return false;
                }
                j0 j0VarA0 = layoutNode.A0();
                if (j0VarA0 == null || !j0VarA0.m0()) {
                    this.relayoutNodes.d(layoutNode, b0.Measurement);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.d(new a(layoutNode, false, forced));
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
        }
        return false;
    }

    public final void L(@Nullable a2.a aVar) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void M(long constraints) throws NoWhenBranchMatchedException {
        x3.b bVar = this.rootConstraints;
        if (bVar == null ? false : x3.b.f(bVar.getValue(), constraints)) {
            return;
        }
        if (this.duringMeasureLayout) {
            w2.a.a("updateRootConstraints called while measuring");
        }
        this.rootConstraints = x3.b.a(constraints);
        if (this.root.getLookaheadRoot() != null) {
            this.root.e1();
        }
        this.root.f1();
        p pVar = this.relayoutNodes;
        j0 j0Var = this.root;
        pVar.d(j0Var, j0Var.getLookaheadRoot() != null ? b0.LookaheadMeasurement : b0.Measurement);
    }

    public final void e(boolean forceDispatch) {
        if (forceDispatch) {
            this.onPositionedDispatcher.e(this.root);
        }
        if (this.onPositionedDispatcher.c()) {
            this.onPositionedDispatcher.a();
        }
    }

    public final void k(@NotNull j0 layoutNode, boolean affectsLookahead) {
        if (!this.duringMeasureLayout) {
            w2.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (y(layoutNode, affectsLookahead)) {
            w2.a.a("node not yet measured");
        }
        l(layoutNode, affectsLookahead);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getDuringMeasureLayout() {
        return this.duringMeasureLayout;
    }

    public final boolean p() {
        return this.relayoutNodes.i();
    }

    public final boolean q() {
        return this.onPositionedDispatcher.c();
    }

    public final long s() {
        if (!this.duringMeasureLayout) {
            w2.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return this.measureIteration;
    }

    public final boolean v(@Nullable Function0<Unit> onLayout) {
        boolean z5;
        j0 j0VarD;
        boolean z6;
        boolean z7;
        if (!this.root.t()) {
            w2.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.v()) {
            w2.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            w2.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z8 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                if (this.relayoutNodes.i()) {
                    p pVar = this.relayoutNodes;
                    z5 = false;
                    while (true) {
                        if (!pVar.lookaheadAndAncestorMeasureSet.c()) {
                            j0VarD = pVar.lookaheadAndAncestorMeasureSet.d();
                            z7 = j0VarD.getLookaheadRoot() != null;
                            z6 = false;
                        } else if (!pVar.lookaheadAndAncestorPlaceSet.c()) {
                            j0VarD = pVar.lookaheadAndAncestorPlaceSet.d();
                            z7 = j0VarD.getLookaheadRoot() != null;
                            z6 = true;
                        } else {
                            if (pVar.approachSet.c()) {
                                break;
                            }
                            j0VarD = pVar.approachSet.d();
                            z6 = true;
                            z7 = false;
                        }
                        boolean zC = C(j0VarD, z7, z6);
                        if (!z6) {
                            if (j0VarD.g0()) {
                                this.relayoutNodes.d(j0VarD, b0.LookaheadPlacement);
                            }
                            if (j0VarD.e0()) {
                                this.relayoutNodes.d(j0VarD, b0.Placement);
                            }
                        }
                        if (j0VarD == this.root && zC) {
                            z5 = true;
                        }
                    }
                    if (onLayout != null) {
                        onLayout.invoke();
                    }
                } else {
                    z5 = false;
                }
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
                z8 = z5;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    throw th2;
                }
            }
        }
        d();
        return z8;
    }

    public final void w(@NotNull j0 layoutNode, long constraints) {
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (Intrinsics.areEqual(layoutNode, this.root)) {
            w2.a.a("measureAndLayout called on root");
        }
        if (!this.root.t()) {
            w2.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.v()) {
            w2.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            w2.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                this.relayoutNodes.j(layoutNode);
                if (g(layoutNode, x3.b.a(constraints)) || layoutNode.g0()) {
                    if (Intrinsics.areEqual(layoutNode.X0(), Boolean.TRUE)) {
                        layoutNode.b1();
                    }
                }
                j(layoutNode);
                h(layoutNode, x3.b.a(constraints));
                if (layoutNode.e0() && layoutNode.v()) {
                    layoutNode.z1();
                    this.onPositionedDispatcher.d(layoutNode);
                }
                i();
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    throw th2;
                }
            }
        }
        d();
    }

    public final void x() {
        if (this.relayoutNodes.i()) {
            if (!this.root.t()) {
                w2.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!this.root.v()) {
                w2.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                w2.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (this.relayoutNodes.g()) {
                        if (this.root.getLookaheadRoot() != null) {
                            E(this.root, true);
                        } else {
                            D(this.root);
                        }
                    }
                    E(this.root, false);
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    q0 q0Var = this.consistencyChecker;
                    if (q0Var != null) {
                        q0Var.a();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.duringMeasureLayout = false;
                        this.duringFullMeasureLayoutPass = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void z(@NotNull j0 node) {
        this.relayoutNodes.j(node);
        this.onPositionedDispatcher.f(node);
    }
}
