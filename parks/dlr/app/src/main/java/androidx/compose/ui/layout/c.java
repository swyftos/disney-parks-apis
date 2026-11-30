package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.t0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJg\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u00132\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\n*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\n*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u001a*\u00020\nH\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010'\u001a\u00020\u001a*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b'\u0010\u001dJ\u0014\u0010(\u001a\u00020\u001a*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b(\u0010 J\u0014\u0010)\u001a\u00020\u001e*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020\u001e*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b+\u0010*J\u0014\u0010.\u001a\u00020-*\u00020,H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020,*\u00020-H\u0097\u0001¢\u0006\u0004\b0\u0010/JM\u00101\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0096\u0001¢\u0006\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010AR\u0014\u0010N\u001a\u00020K8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020\u001b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u001b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bR\u0010P¨\u0006T"}, d2 = {"Landroidx/compose/ui/layout/c;", "Lx2/d;", "Landroidx/compose/ui/layout/m;", "", "Lz2/f0;", "coordinator", "Landroidx/compose/ui/layout/b;", "approachNode", "<init>", "(Lz2/f0;Landroidx/compose/ui/layout/b;)V", "", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lx2/e0;", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx3/h;", "", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "a", "Lz2/f0;", "q", "()Lz2/f0;", "b", "Landroidx/compose/ui/layout/b;", "j", "()Landroidx/compose/ui/layout/b;", "x", "(Landroidx/compose/ui/layout/b;)V", "", "c", "Z", "g", "()Z", "v", "(Z)V", "approachMeasureRequired", "Lx3/r;", "t", "()J", "lookaheadSize", "m1", "isLookingAhead", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApproachMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n*L\n1#1,117:1\n115#2,5:118\n115#2,5:126\n57#2,2:132\n60#2:136\n1#3:123\n30#4:124\n80#5:125\n394#6:131\n395#6,2:134\n398#6:137\n*S KotlinDebug\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n*L\n59#1:118,5\n79#1:126,5\n99#1:132,2\n99#1:136\n64#1:124\n64#1:125\n99#1:131\n99#1:134,2\n99#1:137\n*E\n"})
public final class c implements x2.d, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.f0 coordinator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b approachNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean approachMeasureRequired;

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016¢\u0006\u0002\b\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/ui/layout/c$a", "Lx2/e0;", "", "s", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Lx2/a;", "c", "Ljava/util/Map;", "q", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements x2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<x2.a, Integer> alignmentLines;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Function1<t0, Unit> rulers;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<v.a, Unit> f5333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f5334f;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i6, int i7, Map<x2.a, Integer> map, Function1<? super t0, Unit> function1, Function1<? super v.a, Unit> function2, c cVar) {
            this.f5333e = function2;
            this.f5334f = cVar;
            this.width = i6;
            this.height = i7;
            this.alignmentLines = map;
            this.rulers = function1;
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
            return this.alignmentLines;
        }

        @Override // x2.e0
        public Function1<t0, Unit> r() {
            return this.rulers;
        }

        @Override // x2.e0
        public void s() {
            this.f5333e.invoke(this.f5334f.getCoordinator().getPlacementScope());
        }
    }

    public c(@NotNull z2.f0 f0Var, @NotNull b bVar) {
        this.coordinator = f0Var;
        this.approachNode = bVar;
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public x2.e0 E1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @NotNull Function1<? super v.a, Unit> placementBlock) {
        return this.coordinator.E1(width, height, alignmentLines, placementBlock);
    }

    @Override // x3.d
    public long K0(long j6) {
        return this.coordinator.K0(j6);
    }

    @Override // x3.d
    public long O(long j6) {
        return this.coordinator.O(j6);
    }

    @Override // x3.l
    public float P(long j6) {
        return this.coordinator.P(j6);
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // x3.d
    public float T1(float f6) {
        return this.coordinator.T1(f6);
    }

    @Override // x3.d
    public long V(float f6) {
        return this.coordinator.V(f6);
    }

    @Override // x3.l
    public long X0(float f6) {
        return this.coordinator.X0(f6);
    }

    @Override // x3.d
    public int Y1(long j6) {
        return this.coordinator.Y1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            w2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, placementBlock, this);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getApproachMeasureRequired() {
        return this.approachMeasureRequired;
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

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final b getApproachNode() {
        return this.approachNode;
    }

    @Override // x2.o
    public boolean m1() {
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final z2.f0 getCoordinator() {
        return this.coordinator;
    }

    @Override // x3.d
    public int r1(float f6) {
        return this.coordinator.r1(f6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public long t() throws KotlinNothingValueException {
        z2.t0 lookaheadDelegate = this.coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        x2.e0 e0VarC1 = lookaheadDelegate.C1();
        return x3.r.c((((long) e0VarC1.getWidth()) << 32) | (((long) e0VarC1.getHeight()) & 4294967295L));
    }

    public final void v(boolean z5) {
        this.approachMeasureRequired = z5;
    }

    @Override // x3.d
    public float v0(int i6) {
        return this.coordinator.v0(i6);
    }

    @Override // x3.d
    public float v1(long j6) {
        return this.coordinator.v1(j6);
    }

    @Override // x3.d
    public float w0(float f6) {
        return this.coordinator.w0(f6);
    }

    public final void x(@NotNull b bVar) {
        this.approachNode = bVar;
    }
}
