package m2;

import androidx.compose.ui.graphics.j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.e4;
import p008n1.q4;
import p008n1.z1;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R+\u0010/\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00106R(\u0010=\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010@\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00138@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0018\"\u0004\b?\u0010\u001aR$\u0010F\u001a\u00020A2\u0006\u00108\u001a\u00020A8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0018¨\u0006H"}, d2 = {"Lm2/q;", "Ll2/d;", "Lm2/c;", "root", "<init>", "(Lm2/c;)V", "Lj2/f;", "", "m", "(Lj2/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/j0;)Z", "Lh2/k;", "<set-?>", "g", "Ln1/b2;", "s", "()J", "x", "(J)V", "size", "h", "q", "()Z", "t", "(Z)V", "autoMirror", "Lm2/m;", "i", "Lm2/m;", "getVector$ui_release", "()Lm2/m;", "vector", "", "j", "Ln1/z1;", "r", "()I", "v", "(I)V", "invalidateCount", "k", "F", "currentAlpha", "l", "Landroidx/compose/ui/graphics/j0;", "currentColorFilter", "I", "drawCount", "value", "getIntrinsicColorFilter$ui_release", "()Landroidx/compose/ui/graphics/j0;", "u", "(Landroidx/compose/ui/graphics/j0;)V", "intrinsicColorFilter", "getViewportSize-NH-jbRc$ui_release", "y", "viewportSize", "", "getName$ui_release", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "name", "intrinsicSize", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,474:1\n85#2:475\n117#2,2:476\n85#2:478\n117#2,2:479\n78#3:481\n111#3,2:482\n262#4:484\n263#4:505\n167#5,6:485\n249#5,14:491\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n*L\n188#1:475\n188#1:476,2\n190#1:478\n190#1:479,2\n226#1:481\n226#1:482,2\n240#1:484\n240#1:505\n240#1:485,6\n240#1:491,14\n*E\n"})
public final class q extends l2.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f19302n = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 size;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 autoMirror;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m vector;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 invalidateCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float currentAlpha;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j0 currentColorFilter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int drawCount;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m69invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m69invoke() {
            if (q.this.drawCount == q.this.r()) {
                q.this.v(q.this.r() + 1);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q() {
        c cVar = null;
        this(cVar, 1, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r() {
        return this.invalidateCount.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i6) {
        this.invalidateCount.f(i6);
    }

    @Override // l2.d
    protected boolean a(float alpha) {
        this.currentAlpha = alpha;
        return true;
    }

    @Override // l2.d
    protected boolean b(@Nullable j0 colorFilter) {
        this.currentColorFilter = colorFilter;
        return true;
    }

    @Override // l2.d
    /* JADX INFO: renamed from: k */
    public long getIntrinsicSize() {
        return s();
    }

    @Override // l2.d
    protected void m(@NotNull j2.f fVar) {
        m mVar = this.vector;
        j0 j0VarK = this.currentColorFilter;
        if (j0VarK == null) {
            j0VarK = mVar.k();
        }
        if (q() && fVar.getLayoutDirection() == t.Rtl) {
            long jI0 = fVar.I0();
            j2.d drawContext = fVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.d().u();
            try {
                drawContext.getTransform().f(-1.0f, 1.0f, jI0);
                mVar.i(fVar, this.currentAlpha, j0VarK);
                drawContext.d().o();
                drawContext.e(jB);
            } catch (Throwable th) {
                drawContext.d().o();
                drawContext.e(jB);
                throw th;
            }
        } else {
            mVar.i(fVar, this.currentAlpha, j0VarK);
        }
        this.drawCount = r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q() {
        return ((Boolean) this.autoMirror.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long s() {
        return ((h2.k) this.size.getValue()).getPackedValue();
    }

    public final void t(boolean z5) {
        this.autoMirror.setValue(Boolean.valueOf(z5));
    }

    public final void u(@Nullable j0 j0Var) {
        this.vector.n(j0Var);
    }

    public final void w(@NotNull String str) {
        this.vector.p(str);
    }

    public final void x(long j6) {
        this.size.setValue(h2.k.c(j6));
    }

    public final void y(long j6) {
        this.vector.q(j6);
    }

    public q(@NotNull c cVar) {
        this.size = q4.d(h2.k.c(h2.k.INSTANCE.b()), null, 2, null);
        this.autoMirror = q4.d(Boolean.FALSE, null, 2, null);
        m mVar = new m(cVar);
        mVar.o(new a());
        this.vector = mVar;
        this.invalidateCount = e4.a(0);
        this.currentAlpha = 1.0f;
        this.drawCount = -1;
    }

    public /* synthetic */ q(c cVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new c() : cVar);
    }
}
