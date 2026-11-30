package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJg\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u00132\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\n*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\n*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u001a*\u00020\nH\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010'\u001a\u00020\u001a*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b'\u0010\u001dJ\u0014\u0010(\u001a\u00020\u001a*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b(\u0010 J\u0014\u0010)\u001a\u00020\u001e*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020\u001e*\u00020\u001aH\u0097\u0001¢\u0006\u0004\b+\u0010*J\u0014\u0010.\u001a\u00020-*\u00020,H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020,*\u00020-H\u0097\u0001¢\u0006\u0004\b0\u0010/JM\u00101\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0096\u0001¢\u0006\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010AR\u0014\u0010N\u001a\u00020K8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020\u001b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u001b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bR\u0010P¨\u0006T"}, d2 = {"Landroidx/compose/ui/layout/c;", "Lu2/d;", "Landroidx/compose/ui/layout/m;", "", "Lw2/f0;", "coordinator", "Landroidx/compose/ui/layout/b;", "approachNode", "<init>", "(Lw2/f0;Landroidx/compose/ui/layout/b;)V", "", "width", "height", "", "Lu2/a;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lu2/e0;", "b2", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu3/h;", "", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "a", "Lw2/f0;", "q", "()Lw2/f0;", "b", "Landroidx/compose/ui/layout/b;", "j", "()Landroidx/compose/ui/layout/b;", "x", "(Landroidx/compose/ui/layout/b;)V", "", "c", "Z", "e", "()Z", "u", "(Z)V", "approachMeasureRequired", "Lu3/r;", "t", "()J", "lookaheadSize", "i1", "isLookingAhead", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApproachMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n*L\n1#1,117:1\n115#2,5:118\n115#2,5:126\n57#2,2:132\n60#2:136\n1#3:123\n30#4:124\n80#5:125\n394#6:131\n395#6,2:134\n398#6:137\n*S KotlinDebug\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n*L\n59#1:118,5\n79#1:126,5\n99#1:132,2\n99#1:136\n64#1:124\n64#1:125\n99#1:131\n99#1:134,2\n99#1:137\n*E\n"})
public final class c implements u2.d, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w2.f0 coordinator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b approachNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean approachMeasureRequired;

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016¢\u0006\u0002\b\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/ui/layout/c$a", "Lu2/e0;", "", "s", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Lu2/a;", "c", "Ljava/util/Map;", "q", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements u2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<u2.a, Integer> alignmentLines;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Function1<t0, Unit> rulers;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<v.a, Unit> f5280e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f5281f;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i6, int i7, Map<u2.a, Integer> map, Function1<? super t0, Unit> function1, Function1<? super v.a, Unit> function2, c cVar) {
            this.f5280e = function2;
            this.f5281f = cVar;
            this.width = i6;
            this.height = i7;
            this.alignmentLines = map;
            this.rulers = function1;
        }

        @Override // u2.e0
        public int getHeight() {
            return this.height;
        }

        @Override // u2.e0
        public int getWidth() {
            return this.width;
        }

        @Override // u2.e0
        public Map<u2.a, Integer> q() {
            return this.alignmentLines;
        }

        @Override // u2.e0
        public Function1<t0, Unit> r() {
            return this.rulers;
        }

        @Override // u2.e0
        public void s() {
            this.f5280e.invoke(this.f5281f.getCoordinator().getPlacementScope());
        }
    }

    public c(w2.f0 f0Var, b bVar) {
        this.coordinator = f0Var;
        this.approachNode = bVar;
    }

    @Override // u3.d
    public float A0(float f6) {
        return this.coordinator.A0(f6);
    }

    @Override // androidx.compose.ui.layout.m
    public u2.e0 E1(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super v.a, Unit> placementBlock) {
        return this.coordinator.E1(width, height, alignmentLines, placementBlock);
    }

    @Override // u3.d
    public long J0(long j6) {
        return this.coordinator.J0(j6);
    }

    @Override // u3.d
    public long L(long j6) {
        return this.coordinator.L(j6);
    }

    @Override // u3.l
    public float M(long j6) {
        return this.coordinator.M(j6);
    }

    @Override // u3.d
    public long Q(float f6) {
        return this.coordinator.Q(f6);
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // u3.l
    public long V0(float f6) {
        return this.coordinator.V0(f6);
    }

    @Override // u3.d
    public float V1(float f6) {
        return this.coordinator.V1(f6);
    }

    @Override // u3.d
    public int Z1(long j6) {
        return this.coordinator.Z1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    public u2.e0 b2(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super t0, Unit> rulers, Function1<? super v.a, Unit> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            t2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, placementBlock, this);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getApproachMeasureRequired() {
        return this.approachMeasureRequired;
    }

    @Override // u3.d
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // u2.o
    public u3.t getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @Override // u2.o
    public boolean i1() {
        return false;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final b getApproachNode() {
        return this.approachNode;
    }

    @Override // u3.d
    public int o1(float f6) {
        return this.coordinator.o1(f6);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final w2.f0 getCoordinator() {
        return this.coordinator;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public long t() throws KotlinNothingValueException {
        w2.t0 lookaheadDelegate = this.coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        u2.e0 e0VarB1 = lookaheadDelegate.B1();
        return u3.r.c((((long) e0VarB1.getWidth()) << 32) | (((long) e0VarB1.getHeight()) & 4294967295L));
    }

    public final void u(boolean z6) {
        this.approachMeasureRequired = z6;
    }

    @Override // u3.d
    public float u1(long j6) {
        return this.coordinator.u1(j6);
    }

    public final void x(b bVar) {
        this.approachNode = bVar;
    }

    @Override // u3.d
    public float z0(int i6) {
        return this.coordinator.z0(i6);
    }
}
