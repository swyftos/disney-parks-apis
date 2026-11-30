package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ#\u0010\u001a\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001f\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J#\u0010#\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010 J#\u0010$\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010 R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Landroidx/compose/foundation/layout/m;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Lx3/b;", "Lx3/r;", "N2", "(J)J", "enforceConstraints", "S2", "(JZ)J", "R2", "U2", "T2", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", "a", "F", "getAspectRatio", "()F", "P2", "(F)V", "b", "Z", "getMatchHeightConstraintsFirst", "()Z", "Q2", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,240:1\n54#2:241\n59#2:243\n85#3:242\n90#3:244\n80#3:252\n80#3:255\n80#3:258\n80#3:261\n26#4:245\n26#4:246\n26#4:247\n26#4:248\n26#4:250\n26#4:253\n26#4:256\n26#4:259\n1#5:249\n30#6:251\n30#6:254\n30#6:257\n30#6:260\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n115#1:241\n115#1:243\n115#1:242\n115#1:244\n192#1:252\n205#1:255\n217#1:258\n228#1:261\n128#1:245\n138#1:246\n148#1:247\n158#1:248\n189#1:250\n202#1:253\n214#1:256\n225#1:259\n192#1:251\n205#1:254\n217#1:257\n228#1:260\n*E\n"})
final class m extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float aspectRatio;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean matchHeightConstraintsFirst;

    public m(float f6, boolean z5) {
        this.aspectRatio = f6;
        this.matchHeightConstraintsFirst = z5;
    }

    private final long N2(long j6) {
        if (this.matchHeightConstraintsFirst) {
            long jR2 = R2(j6, true);
            x3.r.Companion companion = x3.r.INSTANCE;
            if (!x3.r.e(jR2, companion.a())) {
                return jR2;
            }
            long jS2 = S2(j6, true);
            if (!x3.r.e(jS2, companion.a())) {
                return jS2;
            }
            long jT2 = T2(j6, true);
            if (!x3.r.e(jT2, companion.a())) {
                return jT2;
            }
            long jU2 = U2(j6, true);
            if (!x3.r.e(jU2, companion.a())) {
                return jU2;
            }
            long jR3 = R2(j6, false);
            if (!x3.r.e(jR3, companion.a())) {
                return jR3;
            }
            long jS3 = S2(j6, false);
            if (!x3.r.e(jS3, companion.a())) {
                return jS3;
            }
            long jT3 = T2(j6, false);
            if (!x3.r.e(jT3, companion.a())) {
                return jT3;
            }
            long jU3 = U2(j6, false);
            if (!x3.r.e(jU3, companion.a())) {
                return jU3;
            }
        } else {
            long jS4 = S2(j6, true);
            x3.r.Companion companion2 = x3.r.INSTANCE;
            if (!x3.r.e(jS4, companion2.a())) {
                return jS4;
            }
            long jR4 = R2(j6, true);
            if (!x3.r.e(jR4, companion2.a())) {
                return jR4;
            }
            long jU4 = U2(j6, true);
            if (!x3.r.e(jU4, companion2.a())) {
                return jU4;
            }
            long jT4 = T2(j6, true);
            if (!x3.r.e(jT4, companion2.a())) {
                return jT4;
            }
            long jS5 = S2(j6, false);
            if (!x3.r.e(jS5, companion2.a())) {
                return jS5;
            }
            long jR5 = R2(j6, false);
            if (!x3.r.e(jR5, companion2.a())) {
                return jR5;
            }
            long jU5 = U2(j6, false);
            if (!x3.r.e(jU5, companion2.a())) {
                return jU5;
            }
            long jT5 = T2(j6, false);
            if (!x3.r.e(jT5, companion2.a())) {
                return jT5;
            }
        }
        return x3.r.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.Q(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final long R2(long j6, boolean z5) {
        int iRound;
        int iK = x3.b.k(j6);
        return (iK == Integer.MAX_VALUE || (iRound = Math.round(((float) iK) * this.aspectRatio)) <= 0 || (z5 && !k.c(j6, iRound, iK))) ? x3.r.INSTANCE.a() : x3.r.c((((long) iRound) << 32) | (((long) iK) & 4294967295L));
    }

    private final long S2(long j6, boolean z5) {
        int iRound;
        int iL = x3.b.l(j6);
        return (iL == Integer.MAX_VALUE || (iRound = Math.round(((float) iL) / this.aspectRatio)) <= 0 || (z5 && !k.c(j6, iL, iRound))) ? x3.r.INSTANCE.a() : x3.r.c((((long) iL) << 32) | (((long) iRound) & 4294967295L));
    }

    private final long T2(long j6, boolean z5) {
        int iM = x3.b.m(j6);
        int iRound = Math.round(iM * this.aspectRatio);
        return (iRound <= 0 || (z5 && !k.c(j6, iRound, iM))) ? x3.r.INSTANCE.a() : x3.r.c((((long) iRound) << 32) | (((long) iM) & 4294967295L));
    }

    private final long U2(long j6, boolean z5) {
        int iN = x3.b.n(j6);
        int iRound = Math.round(iN / this.aspectRatio);
        return (iRound <= 0 || (z5 && !k.c(j6, iN, iRound))) ? x3.r.INSTANCE.a() : x3.r.c((((long) iN) << 32) | (((long) iRound) & 4294967295L));
    }

    public final void P2(float f6) {
        this.aspectRatio = f6;
    }

    public final void Q2(boolean z5) {
        this.matchHeightConstraintsFirst = z5;
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return i6 != Integer.MAX_VALUE ? Math.round(i6 / this.aspectRatio) : nVar.X(i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return i6 != Integer.MAX_VALUE ? Math.round(i6 * this.aspectRatio) : nVar.t0(i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        long jN2 = N2(j6);
        if (!x3.r.e(jN2, x3.r.INSTANCE.a())) {
            j6 = x3.b.INSTANCE.c((int) (jN2 >> 32), (int) (jN2 & 4294967295L));
        }
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(j6);
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.l
            public final Object invoke(Object obj) {
                return m.O2(vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return i6 != Integer.MAX_VALUE ? Math.round(i6 / this.aspectRatio) : nVar.m0(i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return i6 != Integer.MAX_VALUE ? Math.round(i6 * this.aspectRatio) : nVar.s0(i6);
    }
}
