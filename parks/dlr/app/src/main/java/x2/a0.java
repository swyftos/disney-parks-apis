package x2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.f1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010(R\u0016\u00102\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0014\u00107\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lx2/a0;", "Lx2/r;", "Lz2/t0;", "lookaheadDelegate", "<init>", "(Lz2/t0;)V", "Lh2/e;", "relativeToScreen", "j", "(J)J", "relativeToLocal", "x", "relativeToWindow", "d0", "N", "R", "sourceCoordinates", "relativeToSource", "b0", "(Lx2/r;J)J", "", "includeMotionFrameOfReference", "l0", "(Lx2/r;JZ)J", "clipBounds", "Lh2/g;", "M", "(Lx2/r;Z)Lh2/g;", "Landroidx/compose/ui/graphics/e1;", "matrix", "", "a0", "(Lx2/r;[F)V", "o0", "([F)V", "a", "Lz2/t0;", "getLookaheadDelegate", "()Lz2/t0;", "c", "()J", "lookaheadOffset", "Lz2/f1;", "b", "()Lz2/f1;", "coordinator", "Lx3/r;", "size", "Q", "()Lx2/r;", "parentLayoutCoordinates", "Y", "parentCoordinates", "t", "()Z", "isAttached", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,201:1\n1#2:202\n30#3:203\n80#4:204\n53#4,3:215\n53#4,3:220\n53#4,3:225\n57#5,4:205\n57#5,4:209\n159#6:213\n159#6:218\n159#6:223\n30#7:214\n30#7:219\n30#7:224\n*S KotlinDebug\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n*L\n35#1:203\n35#1:204\n116#1:215,3\n135#1:220,3\n155#1:225,3\n42#1:205,4\n50#1:209,4\n116#1:213\n135#1:218\n155#1:223\n116#1:214\n135#1:219\n155#1:224\n*E\n"})
public final class a0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.t0 lookaheadDelegate;

    public a0(@NotNull z2.t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    private final long c() {
        z2.t0 t0VarA = b0.a(this.lookaheadDelegate);
        r rVarP = t0VarA.p();
        h2.e.Companion companion = h2.e.INSTANCE;
        return h2.e.p(b0(rVarP, companion.c()), b().b0(t0VarA.getCoordinator(), companion.c()));
    }

    @Override // x2.r
    @NotNull
    public h2.g M(@NotNull r sourceCoordinates, boolean clipBounds) {
        return b().M(sourceCoordinates, clipBounds);
    }

    @Override // x2.r
    public long N(long relativeToLocal) {
        return b().N(h2.e.q(relativeToLocal, c()));
    }

    @Override // x2.r
    @Nullable
    public r Q() {
        z2.t0 lookaheadDelegate;
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        f1 wrappedBy = b().getLayoutNode().w0().getWrappedBy();
        if (wrappedBy == null || (lookaheadDelegate = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.p();
    }

    @Override // x2.r
    public long R(long relativeToLocal) {
        return b().R(h2.e.q(relativeToLocal, c()));
    }

    @Override // x2.r
    @Nullable
    public r Y() {
        z2.t0 lookaheadDelegate;
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        f1 wrappedBy = b().getWrappedBy();
        if (wrappedBy == null || (lookaheadDelegate = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.p();
    }

    @Override // x2.r
    public long a() {
        z2.t0 t0Var = this.lookaheadDelegate;
        return x3.r.c((((long) t0Var.getWidth()) << 32) | (((long) t0Var.getHeight()) & 4294967295L));
    }

    @Override // x2.r
    public void a0(@NotNull r sourceCoordinates, @NotNull float[] matrix) {
        b().a0(sourceCoordinates, matrix);
    }

    @NotNull
    public final f1 b() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // x2.r
    public long b0(@NotNull r sourceCoordinates, long relativeToSource) {
        return l0(sourceCoordinates, relativeToSource, true);
    }

    @Override // x2.r
    public long d0(long relativeToWindow) {
        return h2.e.q(b().d0(relativeToWindow), c());
    }

    @Override // x2.r
    public long j(long relativeToScreen) {
        return h2.e.q(b().j(relativeToScreen), c());
    }

    @Override // x2.r
    public long l0(@NotNull r sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (!(sourceCoordinates instanceof a0)) {
            z2.t0 t0VarA = b0.a(this.lookaheadDelegate);
            long jL0 = l0(t0VarA.getLookaheadLayoutCoordinates(), relativeToSource, includeMotionFrameOfReference);
            long position = t0VarA.getPosition();
            float fI = x3.n.i(position);
            long jP = h2.e.p(jL0, h2.e.e((4294967295L & ((long) Float.floatToRawIntBits(x3.n.j(position)))) | (Float.floatToRawIntBits(fI) << 32)));
            r rVarY = t0VarA.getCoordinator().Y();
            if (rVarY == null) {
                rVarY = t0VarA.getCoordinator().p();
            }
            return h2.e.q(jP, rVarY.l0(sourceCoordinates, h2.e.INSTANCE.c(), includeMotionFrameOfReference));
        }
        z2.t0 t0Var = ((a0) sourceCoordinates).lookaheadDelegate;
        t0Var.getCoordinator().k3();
        z2.t0 lookaheadDelegate = b().G2(t0Var.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            long jL = x3.n.l(x3.n.m(t0Var.w2(lookaheadDelegate, !includeMotionFrameOfReference), x3.o.d(relativeToSource)), this.lookaheadDelegate.w2(lookaheadDelegate, !includeMotionFrameOfReference));
            return h2.e.e((((long) Float.floatToRawIntBits(x3.n.i(jL))) << 32) | (((long) Float.floatToRawIntBits(x3.n.j(jL))) & 4294967295L));
        }
        z2.t0 t0VarA2 = b0.a(t0Var);
        long jM = x3.n.m(x3.n.m(t0Var.w2(t0VarA2, !includeMotionFrameOfReference), t0VarA2.getPosition()), x3.o.d(relativeToSource));
        z2.t0 t0VarA3 = b0.a(this.lookaheadDelegate);
        long jL2 = x3.n.l(jM, x3.n.m(this.lookaheadDelegate.w2(t0VarA3, !includeMotionFrameOfReference), t0VarA3.getPosition()));
        long jE = h2.e.e((((long) Float.floatToRawIntBits(x3.n.i(jL2))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(x3.n.j(jL2)))));
        f1 wrappedBy = t0VarA3.getCoordinator().getWrappedBy();
        Intrinsics.checkNotNull(wrappedBy);
        f1 wrappedBy2 = t0VarA2.getCoordinator().getWrappedBy();
        Intrinsics.checkNotNull(wrappedBy2);
        return wrappedBy.l0(wrappedBy2, jE, includeMotionFrameOfReference);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.r
    public void o0(@NotNull float[] matrix) throws KotlinNothingValueException {
        b().o0(matrix);
    }

    @Override // x2.r
    public boolean t() {
        return b().t();
    }

    @Override // x2.r
    public long x(long relativeToLocal) {
        return b().x(h2.e.q(relativeToLocal, c()));
    }
}
