package p007l0;

import androidx.collection.s;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.x;
import androidx.compose.runtime.snapshots.g;
import b2.e;
import e0.o;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p005k0.g0;
import p005k0.h0;
import p005k0.n1;
import p008n1.m;
import p008n1.w;
import x2.e0;
import x3.b;
import x3.c;
import x3.n;

/* JADX INFO: renamed from: l0.p0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lkotlin/Function0;", "Ll0/h0;", "itemProviderLambda", "Ll0/d1;", "state", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", "reverseLayout", "Ld0/j1;", "orientation", "", "beyondViewportPageCount", "Lx3/h;", "pageSpacing", "Ll0/o;", "pageSize", "Lb2/e$b;", "horizontalAlignment", "Lb2/e$c;", "verticalAlignment", "Le0/o;", "snapPosition", "Lkotlinx/coroutines/p0;", "coroutineScope", "pageCount", "Lk0/g0;", "a", "(Lkotlin/jvm/functions/Function0;Ll0/d1;Landroidx/compose/foundation/layout/s2;ZLd0/j1;IFLl0/o;Lb2/e$b;Lb2/e$c;Le0/o;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;Ln1/m;II)Lk0/g0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,227:1\n1282#2,6:228\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n*L\n59#1:228,6\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: l0.p0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,227:1\n32#2:228\n32#2:230\n80#3:229\n80#3:231\n604#4,7:232\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n*L\n127#1:228\n134#1:230\n127#1:229\n134#1:231\n167#1:232,7\n*E\n"})
    static final class a implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d1 f17842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1 f17843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s2 f17844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17845d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f17846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ o f17847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<h0> f17848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<Integer> f17849h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e.c f17850i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ e.b f17851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f17852k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o f17853l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p0 f17854m;

        a(d1 d1Var, j1 j1Var, s2 s2Var, boolean z5, float f6, o oVar, kotlin.jvm.functions.Function0<h0> function0, kotlin.jvm.functions.Function0<Integer> function1, e.c cVar, e.b bVar, int i6, o oVar2, p0 p0Var) {
            this.f17842a = d1Var;
            this.f17843b = j1Var;
            this.f17844c = s2Var;
            this.f17845d = z5;
            this.f17846e = f6;
            this.f17847f = oVar;
            this.f17848g = function0;
            this.f17849h = function1;
            this.f17850i = cVar;
            this.f17851j = bVar;
            this.f17852k = i6;
            this.f17853l = oVar2;
            this.f17854m = p0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 c(h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(c.g(j6, i8 + i6), c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // p005k0.g0
        public final e0 a(final h0 h0Var, final long j6) throws KotlinNothingValueException {
            int i6;
            long jD;
            n1.a(this.f17842a.A());
            j1 j1Var = this.f17843b;
            j1 j1Var2 = j1.Vertical;
            boolean z5 = j1Var == j1Var2;
            x.a(j6, z5 ? j1Var2 : j1.Horizontal);
            int iR1 = z5 ? h0Var.r1(this.f17844c.c(h0Var.getLayoutDirection())) : h0Var.r1(p2.k(this.f17844c, h0Var.getLayoutDirection()));
            int iR2 = z5 ? h0Var.r1(this.f17844c.b(h0Var.getLayoutDirection())) : h0Var.r1(p2.j(this.f17844c, h0Var.getLayoutDirection()));
            int iR3 = h0Var.r1(this.f17844c.getTop());
            int iR4 = h0Var.r1(this.f17844c.getBottom());
            final int i7 = iR3 + iR4;
            final int i8 = iR1 + iR2;
            int i9 = z5 ? i7 : i8;
            if (z5 && !this.f17845d) {
                i6 = iR3;
            } else if (z5 && this.f17845d) {
                i6 = iR4;
            } else {
                i6 = (z5 || this.f17845d) ? iR2 : iR1;
            }
            int i10 = i9 - i6;
            long jI = c.i(j6, -i8, -i7);
            this.f17842a.f0(h0Var);
            int iR5 = h0Var.r1(this.f17846e);
            int iK = z5 ? b.k(j6) - i7 : b.l(j6) - i8;
            if (!this.f17845d || iK > 0) {
                jD = n.d((((long) iR1) << 32) | (((long) iR3) & 4294967295L));
            } else {
                if (!z5) {
                    iR1 += iK;
                }
                if (z5) {
                    iR3 += iK;
                }
                jD = n.d((((long) iR3) & 4294967295L) | (((long) iR1) << 32));
            }
            long j7 = jD;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.f17847f.a(h0Var, iK, iR5), 0);
            this.f17842a.g0(c.b(0, this.f17843b == j1Var2 ? b.l(jI) : iCoerceAtLeast, 0, this.f17843b != j1Var2 ? b.k(jI) : iCoerceAtLeast, 5, null));
            h0 h0Var2 = (h0) this.f17848g.invoke();
            int i11 = iK + i6 + i10;
            g.Companion companion = g.INSTANCE;
            d1 d1Var = this.f17842a;
            o oVar = this.f17853l;
            g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            g gVarE = companion.e(gVarD);
            try {
                int iT = d1Var.T(h0Var2, d1Var.s());
                int iL = c0.l(oVar, i11, iCoerceAtLeast, iR5, i6, i10, d1Var.s(), d1Var.t(), d1Var.E());
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                q0 q0VarL = n0.l(h0Var, ((Number) this.f17849h.invoke()).intValue(), h0Var2, iK, i6, i10, iR5, iT, iL, jI, this.f17843b, this.f17850i, this.f17851j, this.f17845d, j7, iCoerceAtLeast, this.f17852k, p005k0.o.a(h0Var2, this.f17842a.getPinnedPages(), this.f17842a.getBeyondBoundsInfo()), this.f17853l, this.f17842a.J(), this.f17854m, new Function3() { // from class: l0.o0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return Function0.a.c(h0Var, j6, i8, i7, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                }, s.c());
                d1.l(this.f17842a, q0VarL, h0Var.m1(), false, 4, null);
                return q0VarL;
            } catch (Throwable th) {
                companion.l(gVarD, gVarE, function1G);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132 A[PHI: r3
  0x0132: PHI (r3v20 int) = (r3v18 int), (r3v21 int) binds: [B:102:0x0130, B:98:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x016b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090 A[PHI: r4
  0x0090: PHI (r4v23 b2.e$b) = (r4v21 b2.e$b), (r4v24 b2.e$b) binds: [B:44:0x008e, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[PHI: r9
  0x00ac: PHI (r9v13 b2.e$c) = (r9v10 b2.e$c), (r9v14 b2.e$c) binds: [B:54:0x00aa, B:50:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8 A[PHI: r12
  0x00c8: PHI (r12v11 float) = (r12v9 float), (r12v12 float) binds: [B:64:0x00c6, B:60:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4 A[PHI: r13
  0x00e4: PHI (r13v11 l0.o) = (r13v9 l0.o), (r13v12 l0.o) binds: [B:74:0x00e2, B:70:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe A[PHI: r14
  0x00fe: PHI (r14v11 e0.o) = (r14v8 e0.o), (r14v12 e0.o) binds: [B:84:0x00fc, B:80:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    @NotNull
    public static final g0 a(@NotNull kotlin.jvm.functions.Function0<h0> function0, @NotNull d1 d1Var, @NotNull s2 s2Var, boolean z5, @NotNull j1 j1Var, int i6, float f6, @NotNull o oVar, @Nullable e.b bVar, @Nullable e.c cVar, @NotNull o oVar2, @NotNull p0 p0Var, @NotNull kotlin.jvm.functions.Function0<Integer> function1, @Nullable m mVar, int i7, int i8) {
        e.b bVar2;
        boolean z6;
        e.c cVar2;
        boolean z7;
        float f7;
        boolean z8;
        o oVar3;
        boolean z9;
        o oVar4;
        boolean z10;
        int i9;
        boolean z11;
        boolean zChanged;
        Object objN;
        if (w.P()) {
            w.Y(-1294131537, i7, i8, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:58)");
        }
        boolean z12 = ((((i7 & 112) ^ 48) > 32 && mVar.changed(d1Var)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && mVar.changed(s2Var)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && mVar.t(z5)) || (i7 & 3072) == 2048) | ((((57344 & i7) ^ 24576) > 16384 && mVar.w(j1Var.ordinal())) || (i7 & 24576) == 16384);
        if (((234881024 & i7) ^ 100663296) > 67108864) {
            bVar2 = bVar;
            if (mVar.changed(bVar2)) {
                z6 = true;
            }
            boolean z13 = z12 | z6;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                cVar2 = cVar;
                if (!mVar.changed(cVar2)) {
                    z7 = true;
                }
                boolean z14 = z13 | z7;
                if (((3670016 & i7) ^ 1572864) > 1048576) {
                    f7 = f6;
                    if (!mVar.u(f7)) {
                        z8 = true;
                    }
                    boolean z15 = z14 | z8;
                    if (((29360128 & i7) ^ 12582912) > 8388608) {
                        oVar3 = oVar;
                        if (!mVar.changed(oVar3)) {
                            z9 = true;
                        }
                        boolean z16 = z15 | z9;
                        if (((i8 & 14) ^ 6) > 4) {
                            oVar4 = oVar2;
                            if (!mVar.changed(oVar4)) {
                                z10 = true;
                            }
                            boolean z17 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z16 | z10;
                            if (((458752 & i7) ^ 196608) > 131072) {
                                i9 = i6;
                                if (!mVar.w(i9)) {
                                    z11 = true;
                                }
                                zChanged = z17 | z11 | mVar.changed(p0Var);
                                objN = mVar.N();
                                if (zChanged || objN == m.INSTANCE.a()) {
                                    a aVar = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                    mVar.G(aVar);
                                    objN = aVar;
                                }
                                g0 g0Var = (g0) objN;
                                if (w.P()) {
                                    w.X();
                                }
                                return g0Var;
                            }
                            i9 = i6;
                            if ((i7 & 196608) == 131072) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zChanged = z17 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar2 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar2);
                                objN = aVar2;
                            } else {
                                a aVar3 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar3);
                                objN = aVar3;
                            }
                            g0 g0Var2 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var2;
                        }
                        oVar4 = oVar2;
                        if ((i8 & 6) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z18 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z16 | z10;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!mVar.w(i9)) {
                                z11 = true;
                            }
                            zChanged = z18 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar4 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar4);
                                objN = aVar4;
                            } else {
                                a aVar5 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar5);
                                objN = aVar5;
                            }
                            g0 g0Var3 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var3;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged = z18 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar6 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar6);
                            objN = aVar6;
                        } else {
                            a aVar7 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar7);
                            objN = aVar7;
                        }
                        g0 g0Var4 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var4;
                    }
                    oVar3 = oVar;
                    if ((12582912 & i7) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z19 = z15 | z9;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!mVar.changed(oVar4)) {
                            z10 = true;
                        }
                        boolean z110 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z19 | z10;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!mVar.w(i9)) {
                                z11 = true;
                            }
                            zChanged = z110 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar8 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar8);
                                objN = aVar8;
                            } else {
                                a aVar9 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar9);
                                objN = aVar9;
                            }
                            g0 g0Var5 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var5;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged = z110 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar10 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar10);
                            objN = aVar10;
                        } else {
                            a aVar11 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11);
                            objN = aVar11;
                        }
                        g0 g0Var6 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var6;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z111 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z19 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z111 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar12 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar12);
                            objN = aVar12;
                        } else {
                            a aVar13 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar13);
                            objN = aVar13;
                        }
                        g0 g0Var7 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var7;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z111 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar14 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar14);
                        objN = aVar14;
                    } else {
                        a aVar15 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar15);
                        objN = aVar15;
                    }
                    g0 g0Var8 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var8;
                }
                f7 = f6;
                if ((1572864 & i7) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z112 = z14 | z8;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!mVar.changed(oVar3)) {
                        z9 = true;
                    }
                    boolean z113 = z112 | z9;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!mVar.changed(oVar4)) {
                            z10 = true;
                        }
                        boolean z114 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z113 | z10;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!mVar.w(i9)) {
                                z11 = true;
                            }
                            zChanged = z114 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar16 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar16);
                                objN = aVar16;
                            } else {
                                a aVar17 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar17);
                                objN = aVar17;
                            }
                            g0 g0Var9 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var9;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged = z114 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar18 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar18);
                            objN = aVar18;
                        } else {
                            a aVar19 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar19);
                            objN = aVar19;
                        }
                        g0 g0Var10 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var10;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z115 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z113 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z115 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar110);
                            objN = aVar110;
                        } else {
                            a aVar111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar111);
                            objN = aVar111;
                        }
                        g0 g0Var11 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var11;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z115 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar112);
                        objN = aVar112;
                    } else {
                        a aVar113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar113);
                        objN = aVar113;
                    }
                    g0 g0Var12 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var12;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z116 = z112 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z117 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z116 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z117 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar114);
                            objN = aVar114;
                        } else {
                            a aVar115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar115);
                            objN = aVar115;
                        }
                        g0 g0Var13 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var13;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z117 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar116);
                        objN = aVar116;
                    } else {
                        a aVar117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar117);
                        objN = aVar117;
                    }
                    g0 g0Var14 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var14;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z118 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z116 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z118 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar118);
                        objN = aVar118;
                    } else {
                        a aVar119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar119);
                        objN = aVar119;
                    }
                    g0 g0Var15 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var15;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z118 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar1110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1110);
                    objN = aVar1110;
                } else {
                    a aVar1111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111);
                    objN = aVar1111;
                }
                g0 g0Var16 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var16;
            }
            cVar2 = cVar;
            if ((805306368 & i7) == 536870912) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z119 = z13 | z7;
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                f7 = f6;
                if (!mVar.u(f7)) {
                    z8 = true;
                }
                boolean z1110 = z119 | z8;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!mVar.changed(oVar3)) {
                        z9 = true;
                    }
                    boolean z1111 = z1110 | z9;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!mVar.changed(oVar4)) {
                            z10 = true;
                        }
                        boolean z1112 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111 | z10;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!mVar.w(i9)) {
                                z11 = true;
                            }
                            zChanged = z1112 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar1112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar1112);
                                objN = aVar1112;
                            } else {
                                a aVar1113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar1113);
                                objN = aVar1113;
                            }
                            g0 g0Var17 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var17;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged = z1112 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar1114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1114);
                            objN = aVar1114;
                        } else {
                            a aVar1115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1115);
                            objN = aVar1115;
                        }
                        g0 g0Var18 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var18;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1113 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z1113 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar1116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1116);
                            objN = aVar1116;
                        } else {
                            a aVar1117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1117);
                            objN = aVar1117;
                        }
                        g0 g0Var19 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var19;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z1113 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar1118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar1118);
                        objN = aVar1118;
                    } else {
                        a aVar1119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar1119);
                        objN = aVar1119;
                    }
                    g0 g0Var110 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var110;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z1114 = z1110 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z1115 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1114 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z1115 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar11110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11110);
                            objN = aVar11110;
                        } else {
                            a aVar11111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11111);
                            objN = aVar11111;
                        }
                        g0 g0Var111 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var111;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z1115 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11112);
                        objN = aVar11112;
                    } else {
                        a aVar11113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11113);
                        objN = aVar11113;
                    }
                    g0 g0Var112 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var112;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1116 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1114 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z1116 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11114);
                        objN = aVar11114;
                    } else {
                        a aVar11115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11115);
                        objN = aVar11115;
                    }
                    g0 g0Var113 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z1116 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar11116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11116);
                    objN = aVar11116;
                } else {
                    a aVar11117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11117);
                    objN = aVar11117;
                }
                g0 g0Var114 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var114;
            }
            f7 = f6;
            if ((1572864 & i7) == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z1117 = z119 | z8;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!mVar.changed(oVar3)) {
                    z9 = true;
                }
                boolean z1118 = z1117 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z1119 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1118 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z1119 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar11118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11118);
                            objN = aVar11118;
                        } else {
                            a aVar11119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11119);
                            objN = aVar11119;
                        }
                        g0 g0Var115 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var115;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z1119 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111110);
                        objN = aVar111110;
                    } else {
                        a aVar111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111);
                        objN = aVar111111;
                    }
                    g0 g0Var116 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var116;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z11110 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1118 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z11110 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111112);
                        objN = aVar111112;
                    } else {
                        a aVar111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111113);
                        objN = aVar111113;
                    }
                    g0 g0Var117 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var117;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z11110 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111114);
                    objN = aVar111114;
                } else {
                    a aVar111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111115);
                    objN = aVar111115;
                }
                g0 g0Var118 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var118;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z11111 = z1117 | z9;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!mVar.changed(oVar4)) {
                    z10 = true;
                }
                boolean z11112 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11111 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z11112 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111116);
                        objN = aVar111116;
                    } else {
                        a aVar111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111117);
                        objN = aVar111117;
                    }
                    g0 g0Var119 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var119;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z11112 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111118);
                    objN = aVar111118;
                } else {
                    a aVar111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111119);
                    objN = aVar111119;
                }
                g0 g0Var1110 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var1110;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11113 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11111 | z10;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!mVar.w(i9)) {
                    z11 = true;
                }
                zChanged = z11113 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar1111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111110);
                    objN = aVar1111110;
                } else {
                    a aVar1111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111);
                    objN = aVar1111111;
                }
                g0 g0Var1111 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var1111;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged = z11113 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar1111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111112);
                objN = aVar1111112;
            } else {
                a aVar1111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111113);
                objN = aVar1111113;
            }
            g0 g0Var1112 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var1112;
        }
        bVar2 = bVar;
        if ((100663296 & i7) == 67108864) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z120 = z12 | z6;
        if (((1879048192 & i7) ^ 805306368) > 536870912) {
            cVar2 = cVar;
            if (!mVar.changed(cVar2)) {
                z7 = true;
            }
            boolean z1120 = z120 | z7;
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                f7 = f6;
                if (!mVar.u(f7)) {
                    z8 = true;
                }
                boolean z11114 = z1120 | z8;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!mVar.changed(oVar3)) {
                        z9 = true;
                    }
                    boolean z11115 = z11114 | z9;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!mVar.changed(oVar4)) {
                            z10 = true;
                        }
                        boolean z11116 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11115 | z10;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!mVar.w(i9)) {
                                z11 = true;
                            }
                            zChanged = z11116 | z11 | mVar.changed(p0Var);
                            objN = mVar.N();
                            if (zChanged) {
                                a aVar1111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar1111114);
                                objN = aVar1111114;
                            } else {
                                a aVar1111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                mVar.G(aVar1111115);
                                objN = aVar1111115;
                            }
                            g0 g0Var1113 = (g0) objN;
                            if (w.P()) {
                                w.X();
                            }
                            return g0Var1113;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged = z11116 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar1111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111116);
                            objN = aVar1111116;
                        } else {
                            a aVar1111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111117);
                            objN = aVar1111117;
                        }
                        g0 g0Var1114 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var1114;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z11117 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11115 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z11117 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar1111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111118);
                            objN = aVar1111118;
                        } else {
                            a aVar1111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111119);
                            objN = aVar1111119;
                        }
                        g0 g0Var1115 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var1115;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z11117 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111110);
                        objN = aVar11111110;
                    } else {
                        a aVar11111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111111);
                        objN = aVar11111111;
                    }
                    g0 g0Var1116 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var1116;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11118 = z11114 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z11119 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11118 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z11119 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar11111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11111112);
                            objN = aVar11111112;
                        } else {
                            a aVar11111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar11111113);
                            objN = aVar11111113;
                        }
                        g0 g0Var1117 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var1117;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z11119 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111114);
                        objN = aVar11111114;
                    } else {
                        a aVar11111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111115);
                        objN = aVar11111115;
                    }
                    g0 g0Var1118 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var1118;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111110 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z11118 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z111110 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111116);
                        objN = aVar11111116;
                    } else {
                        a aVar11111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111117);
                        objN = aVar11111117;
                    }
                    g0 g0Var1119 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var1119;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z111110 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar11111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111118);
                    objN = aVar11111118;
                } else {
                    a aVar11111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111119);
                    objN = aVar11111119;
                }
                g0 g0Var11110 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var11110;
            }
            f7 = f6;
            if ((1572864 & i7) == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z111111 = z1120 | z8;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!mVar.changed(oVar3)) {
                    z9 = true;
                }
                boolean z111112 = z111111 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z111113 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111112 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z111113 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar111111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar111111110);
                            objN = aVar111111110;
                        } else {
                            a aVar111111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar111111111);
                            objN = aVar111111111;
                        }
                        g0 g0Var11111 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var11111;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z111113 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111112);
                        objN = aVar111111112;
                    } else {
                        a aVar111111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111113);
                        objN = aVar111111113;
                    }
                    g0 g0Var11112 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var11112;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111114 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111112 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z111114 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111114);
                        objN = aVar111111114;
                    } else {
                        a aVar111111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111115);
                        objN = aVar111111115;
                    }
                    g0 g0Var11113 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var11113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z111114 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar111111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111116);
                    objN = aVar111111116;
                } else {
                    a aVar111111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111117);
                    objN = aVar111111117;
                }
                g0 g0Var11114 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var11114;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z111115 = z111111 | z9;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!mVar.changed(oVar4)) {
                    z10 = true;
                }
                boolean z111116 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111115 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z111116 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111118);
                        objN = aVar111111118;
                    } else {
                        a aVar111111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111119);
                        objN = aVar111111119;
                    }
                    g0 g0Var11115 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var11115;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z111116 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar1111111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111110);
                    objN = aVar1111111110;
                } else {
                    a aVar1111111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111111);
                    objN = aVar1111111111;
                }
                g0 g0Var11116 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var11116;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z111117 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111115 | z10;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!mVar.w(i9)) {
                    z11 = true;
                }
                zChanged = z111117 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar1111111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111112);
                    objN = aVar1111111112;
                } else {
                    a aVar1111111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111113);
                    objN = aVar1111111113;
                }
                g0 g0Var11117 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var11117;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged = z111117 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar1111111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111114);
                objN = aVar1111111114;
            } else {
                a aVar1111111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111115);
                objN = aVar1111111115;
            }
            g0 g0Var11118 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var11118;
        }
        cVar2 = cVar;
        if ((805306368 & i7) == 536870912) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z1121 = z120 | z7;
        if (((3670016 & i7) ^ 1572864) > 1048576) {
            f7 = f6;
            if (!mVar.u(f7)) {
                z8 = true;
            }
            boolean z111118 = z1121 | z8;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!mVar.changed(oVar3)) {
                    z9 = true;
                }
                boolean z111119 = z111118 | z9;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!mVar.changed(oVar4)) {
                        z10 = true;
                    }
                    boolean z1111110 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111119 | z10;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!mVar.w(i9)) {
                            z11 = true;
                        }
                        zChanged = z1111110 | z11 | mVar.changed(p0Var);
                        objN = mVar.N();
                        if (zChanged) {
                            a aVar1111111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111111116);
                            objN = aVar1111111116;
                        } else {
                            a aVar1111111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            mVar.G(aVar1111111117);
                            objN = aVar1111111117;
                        }
                        g0 g0Var11119 = (g0) objN;
                        if (w.P()) {
                            w.X();
                        }
                        return g0Var11119;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged = z1111110 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar1111111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar1111111118);
                        objN = aVar1111111118;
                    } else {
                        a aVar1111111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar1111111119);
                        objN = aVar1111111119;
                    }
                    g0 g0Var111110 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var111110;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1111111 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z111119 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z1111111 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11111111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111111110);
                        objN = aVar11111111110;
                    } else {
                        a aVar11111111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111111111);
                        objN = aVar11111111111;
                    }
                    g0 g0Var111111 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var111111;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z1111111 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar11111111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111112);
                    objN = aVar11111111112;
                } else {
                    a aVar11111111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111113);
                    objN = aVar11111111113;
                }
                g0 g0Var111112 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var111112;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z1111112 = z111118 | z9;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!mVar.changed(oVar4)) {
                    z10 = true;
                }
                boolean z1111113 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111112 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z1111113 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar11111111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111111114);
                        objN = aVar11111111114;
                    } else {
                        a aVar11111111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar11111111115);
                        objN = aVar11111111115;
                    }
                    g0 g0Var111113 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var111113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z1111113 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar11111111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111116);
                    objN = aVar11111111116;
                } else {
                    a aVar11111111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111117);
                    objN = aVar11111111117;
                }
                g0 g0Var111114 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var111114;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z1111114 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111112 | z10;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!mVar.w(i9)) {
                    z11 = true;
                }
                zChanged = z1111114 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar11111111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111118);
                    objN = aVar11111111118;
                } else {
                    a aVar11111111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar11111111119);
                    objN = aVar11111111119;
                }
                g0 g0Var111115 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var111115;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged = z1111114 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar111111111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar111111111110);
                objN = aVar111111111110;
            } else {
                a aVar111111111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar111111111111);
                objN = aVar111111111111;
            }
            g0 g0Var111116 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var111116;
        }
        f7 = f6;
        if ((1572864 & i7) == 1048576) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z1111115 = z1121 | z8;
        if (((29360128 & i7) ^ 12582912) > 8388608) {
            oVar3 = oVar;
            if (!mVar.changed(oVar3)) {
                z9 = true;
            }
            boolean z1111116 = z1111115 | z9;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!mVar.changed(oVar4)) {
                    z10 = true;
                }
                boolean z1111117 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111116 | z10;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!mVar.w(i9)) {
                        z11 = true;
                    }
                    zChanged = z1111117 | z11 | mVar.changed(p0Var);
                    objN = mVar.N();
                    if (zChanged) {
                        a aVar111111111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111111112);
                        objN = aVar111111111112;
                    } else {
                        a aVar111111111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        mVar.G(aVar111111111113);
                        objN = aVar111111111113;
                    }
                    g0 g0Var111117 = (g0) objN;
                    if (w.P()) {
                        w.X();
                    }
                    return g0Var111117;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged = z1111117 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar111111111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111111114);
                    objN = aVar111111111114;
                } else {
                    a aVar111111111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111111115);
                    objN = aVar111111111115;
                }
                g0 g0Var111118 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var111118;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z1111118 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111116 | z10;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!mVar.w(i9)) {
                    z11 = true;
                }
                zChanged = z1111118 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar111111111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111111116);
                    objN = aVar111111111116;
                } else {
                    a aVar111111111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar111111111117);
                    objN = aVar111111111117;
                }
                g0 g0Var111119 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var111119;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged = z1111118 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar111111111118 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar111111111118);
                objN = aVar111111111118;
            } else {
                a aVar111111111119 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar111111111119);
                objN = aVar111111111119;
            }
            g0 g0Var1111110 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var1111110;
        }
        oVar3 = oVar;
        if ((12582912 & i7) == 8388608) {
            z9 = true;
        } else {
            z9 = false;
        }
        boolean z1111119 = z1111115 | z9;
        if (((i8 & 14) ^ 6) > 4) {
            oVar4 = oVar2;
            if (!mVar.changed(oVar4)) {
                z10 = true;
            }
            boolean z11111110 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111119 | z10;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!mVar.w(i9)) {
                    z11 = true;
                }
                zChanged = z11111110 | z11 | mVar.changed(p0Var);
                objN = mVar.N();
                if (zChanged) {
                    a aVar1111111111110 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111111110);
                    objN = aVar1111111111110;
                } else {
                    a aVar1111111111111 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    mVar.G(aVar1111111111111);
                    objN = aVar1111111111111;
                }
                g0 g0Var1111111 = (g0) objN;
                if (w.P()) {
                    w.X();
                }
                return g0Var1111111;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged = z11111110 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar1111111111112 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111111112);
                objN = aVar1111111111112;
            } else {
                a aVar1111111111113 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111111113);
                objN = aVar1111111111113;
            }
            g0 g0Var1111112 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var1111112;
        }
        oVar4 = oVar2;
        if ((i8 & 6) == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11111111 = ((((i8 & 896) ^ 384) <= 256 && mVar.changed(function1)) || (i8 & 384) == 256) | z1111119 | z10;
        if (((458752 & i7) ^ 196608) > 131072) {
            i9 = i6;
            if (!mVar.w(i9)) {
                z11 = true;
            }
            zChanged = z11111111 | z11 | mVar.changed(p0Var);
            objN = mVar.N();
            if (zChanged) {
                a aVar1111111111114 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111111114);
                objN = aVar1111111111114;
            } else {
                a aVar1111111111115 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                mVar.G(aVar1111111111115);
                objN = aVar1111111111115;
            }
            g0 g0Var1111113 = (g0) objN;
            if (w.P()) {
                w.X();
            }
            return g0Var1111113;
        }
        i9 = i6;
        if ((i7 & 196608) == 131072) {
            z11 = true;
        } else {
            z11 = false;
        }
        zChanged = z11111111 | z11 | mVar.changed(p0Var);
        objN = mVar.N();
        if (zChanged) {
            a aVar1111111111116 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
            mVar.G(aVar1111111111116);
            objN = aVar1111111111116;
        } else {
            a aVar1111111111117 = new a(d1Var, j1Var, s2Var, z5, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
            mVar.G(aVar1111111111117);
            objN = aVar1111111111117;
        }
        g0 g0Var1111114 = (g0) objN;
        if (w.P()) {
            w.X();
        }
        return g0Var1111114;
    }
}
