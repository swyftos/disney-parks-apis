package p007k0;

import androidx.collection.s;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.x;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.snapshots.g;
import com.baidu.location.LocationConst;
import d0.o;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import p002c0.j1;
import p006j0.g0;
import p006j0.h0;
import p006j0.n1;
import u2.e0;
import u3.b;
import u3.c;
import u3.n;
import y1.e;

/* JADX INFO: renamed from: k0.p0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lkotlin/Function0;", "Lk0/h0;", "itemProviderLambda", "Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "reverseLayout", "Lc0/j1;", "orientation", "", "beyondViewportPageCount", "Lu3/h;", "pageSpacing", "Lk0/o;", "pageSize", "Ly1/e$b;", "horizontalAlignment", "Ly1/e$c;", "verticalAlignment", "Ld0/o;", "snapPosition", "Lkotlinx/coroutines/p0;", "coroutineScope", "pageCount", "Lj0/g0;", "a", "(Lkotlin/jvm/functions/Function0;Lk0/d1;Landroidx/compose/foundation/layout/r2;ZLc0/j1;IFLk0/o;Ly1/e$b;Ly1/e$c;Ld0/o;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lj0/g0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,227:1\n1282#2,6:228\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n*L\n59#1:228,6\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: k0.p0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,227:1\n32#2:228\n32#2:230\n80#3:229\n80#3:231\n604#4,7:232\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n*L\n127#1:228\n134#1:230\n127#1:229\n134#1:231\n167#1:232,7\n*E\n"})
    static final class a implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d1 f18915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1 f18916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2 f18917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f18918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f18919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ o f18920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<h0> f18921g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<Integer> f18922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e.c f18923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ e.b f18924j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f18925k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o f18926l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p0 f18927m;

        a(d1 d1Var, j1 j1Var, r2 r2Var, boolean z6, float f6, o oVar, kotlin.jvm.functions.Function0<h0> function0, kotlin.jvm.functions.Function0<Integer> function1, e.c cVar, e.b bVar, int i6, o oVar2, p0 p0Var) {
            this.f18915a = d1Var;
            this.f18916b = j1Var;
            this.f18917c = r2Var;
            this.f18918d = z6;
            this.f18919e = f6;
            this.f18920f = oVar;
            this.f18921g = function0;
            this.f18922h = function1;
            this.f18923i = cVar;
            this.f18924j = bVar;
            this.f18925k = i6;
            this.f18926l = oVar2;
            this.f18927m = p0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 c(h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(c.g(j6, i8 + i6), c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // p006j0.g0
        public final e0 a(final h0 h0Var, final long j6) throws KotlinNothingValueException {
            int i6;
            long jD;
            n1.a(this.f18915a.A());
            j1 j1Var = this.f18916b;
            j1 j1Var2 = j1.Vertical;
            boolean z6 = j1Var == j1Var2;
            x.a(j6, z6 ? j1Var2 : j1.Horizontal);
            int iO1 = z6 ? h0Var.o1(this.f18917c.c(h0Var.getLayoutDirection())) : h0Var.o1(o2.k(this.f18917c, h0Var.getLayoutDirection()));
            int iO2 = z6 ? h0Var.o1(this.f18917c.b(h0Var.getLayoutDirection())) : h0Var.o1(o2.j(this.f18917c, h0Var.getLayoutDirection()));
            int iO3 = h0Var.o1(this.f18917c.getTop());
            int iO4 = h0Var.o1(this.f18917c.getBottom());
            final int i7 = iO3 + iO4;
            final int i8 = iO1 + iO2;
            int i9 = z6 ? i7 : i8;
            if (z6 && !this.f18918d) {
                i6 = iO3;
            } else if (z6 && this.f18918d) {
                i6 = iO4;
            } else {
                i6 = (z6 || this.f18918d) ? iO2 : iO1;
            }
            int i10 = i9 - i6;
            long jI = c.i(j6, -i8, -i7);
            this.f18915a.e0(h0Var);
            int iO5 = h0Var.o1(this.f18919e);
            int iK = z6 ? b.k(j6) - i7 : b.l(j6) - i8;
            if (!this.f18918d || iK > 0) {
                jD = n.d((((long) iO1) << 32) | (((long) iO3) & 4294967295L));
            } else {
                if (!z6) {
                    iO1 += iK;
                }
                if (z6) {
                    iO3 += iK;
                }
                jD = n.d((((long) iO3) & 4294967295L) | (((long) iO1) << 32));
            }
            long j7 = jD;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.f18920f.a(h0Var, iK, iO5), 0);
            this.f18915a.f0(c.b(0, this.f18916b == j1Var2 ? b.l(jI) : iCoerceAtLeast, 0, this.f18916b != j1Var2 ? b.k(jI) : iCoerceAtLeast, 5, null));
            h0 h0Var2 = (h0) this.f18921g.invoke();
            int i11 = iK + i6 + i10;
            g.Companion companion = g.INSTANCE;
            d1 d1Var = this.f18915a;
            o oVar = this.f18926l;
            g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            g gVarE = companion.e(gVarD);
            try {
                int iS = d1Var.S(h0Var2, d1Var.s());
                int iL = c0.l(oVar, i11, iCoerceAtLeast, iO5, i6, i10, d1Var.s(), d1Var.t(), d1Var.D());
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                q0 q0VarL = n0.l(h0Var, ((Number) this.f18922h.invoke()).intValue(), h0Var2, iK, i6, i10, iO5, iS, iL, jI, this.f18916b, this.f18923i, this.f18924j, this.f18918d, j7, iCoerceAtLeast, this.f18925k, p006j0.o.a(h0Var2, this.f18915a.getPinnedPages(), this.f18915a.getBeyondBoundsInfo()), this.f18926l, this.f18915a.I(), this.f18927m, new Function3() { // from class: k0.o0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return Function0.a.c(h0Var, j6, i8, i7, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                }, s.c());
                d1.l(this.f18915a, q0VarL, h0Var.i1(), false, 4, null);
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
  0x0090: PHI (r4v23 y1.e$b) = (r4v21 y1.e$b), (r4v24 y1.e$b) binds: [B:44:0x008e, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[PHI: r9
  0x00ac: PHI (r9v13 y1.e$c) = (r9v10 y1.e$c), (r9v14 y1.e$c) binds: [B:54:0x00aa, B:50:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8 A[PHI: r12
  0x00c8: PHI (r12v11 float) = (r12v9 float), (r12v12 float) binds: [B:64:0x00c6, B:60:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4 A[PHI: r13
  0x00e4: PHI (r13v11 k0.o) = (r13v9 k0.o), (r13v12 k0.o) binds: [B:74:0x00e2, B:70:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe A[PHI: r14
  0x00fe: PHI (r14v11 d0.o) = (r14v8 d0.o), (r14v12 d0.o) binds: [B:84:0x00fc, B:80:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    public static final g0 a(kotlin.jvm.functions.Function0<h0> function0, d1 d1Var, r2 r2Var, boolean z6, j1 j1Var, int i6, float f6, o oVar, e.b bVar, e.c cVar, o oVar2, p0 p0Var, kotlin.jvm.functions.Function0<Integer> function1, Composer composer, int i7, int i8) {
        e.b bVar2;
        boolean z7;
        e.c cVar2;
        boolean z8;
        float f7;
        boolean z9;
        o oVar3;
        boolean z10;
        o oVar4;
        boolean z11;
        int i9;
        boolean z12;
        boolean zChanged;
        Object objO;
        if (d.P()) {
            d.Y(-1294131537, i7, i8, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:58)");
        }
        boolean z13 = ((((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(d1Var)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && composer.changed(r2Var)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && composer.w(z6)) || (i7 & 3072) == 2048) | ((((57344 & i7) ^ 24576) > 16384 && composer.z(j1Var.ordinal())) || (i7 & 24576) == 16384);
        if (((234881024 & i7) ^ 100663296) > 67108864) {
            bVar2 = bVar;
            if (composer.changed(bVar2)) {
                z7 = true;
            }
            boolean z14 = z13 | z7;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                cVar2 = cVar;
                if (!composer.changed(cVar2)) {
                    z8 = true;
                }
                boolean z15 = z14 | z8;
                if (((3670016 & i7) ^ 1572864) > 1048576) {
                    f7 = f6;
                    if (!composer.x(f7)) {
                        z9 = true;
                    }
                    boolean z16 = z15 | z9;
                    if (((29360128 & i7) ^ 12582912) > 8388608) {
                        oVar3 = oVar;
                        if (!composer.changed(oVar3)) {
                            z10 = true;
                        }
                        boolean z17 = z16 | z10;
                        if (((i8 & 14) ^ 6) > 4) {
                            oVar4 = oVar2;
                            if (!composer.changed(oVar4)) {
                                z11 = true;
                            }
                            boolean z18 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z17 | z11;
                            if (((458752 & i7) ^ 196608) > 131072) {
                                i9 = i6;
                                if (!composer.z(i9)) {
                                    z12 = true;
                                }
                                zChanged = z18 | z12 | composer.changed(p0Var);
                                objO = composer.O();
                                if (zChanged || objO == Composer.INSTANCE.a()) {
                                    a aVar = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                    composer.I(aVar);
                                    objO = aVar;
                                }
                                g0 g0Var = (g0) objO;
                                if (d.P()) {
                                    d.X();
                                }
                                return g0Var;
                            }
                            i9 = i6;
                            if ((i7 & 196608) == 131072) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            zChanged = z18 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar2 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar2);
                                objO = aVar2;
                            } else {
                                a aVar3 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar3);
                                objO = aVar3;
                            }
                            g0 g0Var2 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var2;
                        }
                        oVar4 = oVar2;
                        if ((i8 & 6) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z19 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z17 | z11;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!composer.z(i9)) {
                                z12 = true;
                            }
                            zChanged = z19 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar4 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar4);
                                objO = aVar4;
                            } else {
                                a aVar5 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar5);
                                objO = aVar5;
                            }
                            g0 g0Var3 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var3;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z19 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar6 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar6);
                            objO = aVar6;
                        } else {
                            a aVar7 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar7);
                            objO = aVar7;
                        }
                        g0 g0Var4 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var4;
                    }
                    oVar3 = oVar;
                    if ((12582912 & i7) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z110 = z16 | z10;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!composer.changed(oVar4)) {
                            z11 = true;
                        }
                        boolean z111 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z110 | z11;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!composer.z(i9)) {
                                z12 = true;
                            }
                            zChanged = z111 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar8 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar8);
                                objO = aVar8;
                            } else {
                                a aVar9 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar9);
                                objO = aVar9;
                            }
                            g0 g0Var5 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var5;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z111 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar10 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar10);
                            objO = aVar10;
                        } else {
                            a aVar11 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11);
                            objO = aVar11;
                        }
                        g0 g0Var6 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var6;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z112 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z110 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z112 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar12 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar12);
                            objO = aVar12;
                        } else {
                            a aVar13 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar13);
                            objO = aVar13;
                        }
                        g0 g0Var7 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var7;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z112 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar14 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar14);
                        objO = aVar14;
                    } else {
                        a aVar15 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar15);
                        objO = aVar15;
                    }
                    g0 g0Var8 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var8;
                }
                f7 = f6;
                if ((1572864 & i7) == 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z113 = z15 | z9;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!composer.changed(oVar3)) {
                        z10 = true;
                    }
                    boolean z114 = z113 | z10;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!composer.changed(oVar4)) {
                            z11 = true;
                        }
                        boolean z115 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z114 | z11;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!composer.z(i9)) {
                                z12 = true;
                            }
                            zChanged = z115 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar16 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar16);
                                objO = aVar16;
                            } else {
                                a aVar17 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar17);
                                objO = aVar17;
                            }
                            g0 g0Var9 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var9;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z115 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar18 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar18);
                            objO = aVar18;
                        } else {
                            a aVar19 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar19);
                            objO = aVar19;
                        }
                        g0 g0Var10 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var10;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z116 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z114 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z116 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar110);
                            objO = aVar110;
                        } else {
                            a aVar111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar111);
                            objO = aVar111;
                        }
                        g0 g0Var11 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var11;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z116 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar112);
                        objO = aVar112;
                    } else {
                        a aVar113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar113);
                        objO = aVar113;
                    }
                    g0 g0Var12 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var12;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z117 = z113 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z118 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z117 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z118 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar114);
                            objO = aVar114;
                        } else {
                            a aVar115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar115);
                            objO = aVar115;
                        }
                        g0 g0Var13 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var13;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z118 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar116);
                        objO = aVar116;
                    } else {
                        a aVar117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar117);
                        objO = aVar117;
                    }
                    g0 g0Var14 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var14;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z119 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z117 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z119 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar118);
                        objO = aVar118;
                    } else {
                        a aVar119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar119);
                        objO = aVar119;
                    }
                    g0 g0Var15 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var15;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z119 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar1110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1110);
                    objO = aVar1110;
                } else {
                    a aVar1111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111);
                    objO = aVar1111;
                }
                g0 g0Var16 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var16;
            }
            cVar2 = cVar;
            if ((805306368 & i7) == 536870912) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z120 = z14 | z8;
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                f7 = f6;
                if (!composer.x(f7)) {
                    z9 = true;
                }
                boolean z1110 = z120 | z9;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!composer.changed(oVar3)) {
                        z10 = true;
                    }
                    boolean z1111 = z1110 | z10;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!composer.changed(oVar4)) {
                            z11 = true;
                        }
                        boolean z1112 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111 | z11;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!composer.z(i9)) {
                                z12 = true;
                            }
                            zChanged = z1112 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar1112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar1112);
                                objO = aVar1112;
                            } else {
                                a aVar1113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar1113);
                                objO = aVar1113;
                            }
                            g0 g0Var17 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var17;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z1112 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar1114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1114);
                            objO = aVar1114;
                        } else {
                            a aVar1115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1115);
                            objO = aVar1115;
                        }
                        g0 g0Var18 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var18;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z1113 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z1113 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar1116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1116);
                            objO = aVar1116;
                        } else {
                            a aVar1117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1117);
                            objO = aVar1117;
                        }
                        g0 g0Var19 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var19;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z1113 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar1118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar1118);
                        objO = aVar1118;
                    } else {
                        a aVar1119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar1119);
                        objO = aVar1119;
                    }
                    g0 g0Var110 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var110;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1114 = z1110 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z1115 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1114 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z1115 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar11110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11110);
                            objO = aVar11110;
                        } else {
                            a aVar11111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11111);
                            objO = aVar11111;
                        }
                        g0 g0Var111 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var111;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z1115 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11112);
                        objO = aVar11112;
                    } else {
                        a aVar11113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11113);
                        objO = aVar11113;
                    }
                    g0 g0Var112 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var112;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1116 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1114 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z1116 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11114);
                        objO = aVar11114;
                    } else {
                        a aVar11115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11115);
                        objO = aVar11115;
                    }
                    g0 g0Var113 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z1116 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar11116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11116);
                    objO = aVar11116;
                } else {
                    a aVar11117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11117);
                    objO = aVar11117;
                }
                g0 g0Var114 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var114;
            }
            f7 = f6;
            if ((1572864 & i7) == 1048576) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z1117 = z120 | z9;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!composer.changed(oVar3)) {
                    z10 = true;
                }
                boolean z1118 = z1117 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z1119 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1118 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z1119 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar11118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11118);
                            objO = aVar11118;
                        } else {
                            a aVar11119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11119);
                            objO = aVar11119;
                        }
                        g0 g0Var115 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var115;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z1119 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111110);
                        objO = aVar111110;
                    } else {
                        a aVar111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111);
                        objO = aVar111111;
                    }
                    g0 g0Var116 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var116;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z11110 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1118 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z11110 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111112);
                        objO = aVar111112;
                    } else {
                        a aVar111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111113);
                        objO = aVar111113;
                    }
                    g0 g0Var117 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var117;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z11110 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111114);
                    objO = aVar111114;
                } else {
                    a aVar111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111115);
                    objO = aVar111115;
                }
                g0 g0Var118 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var118;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11111 = z1117 | z10;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!composer.changed(oVar4)) {
                    z11 = true;
                }
                boolean z11112 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11111 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z11112 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111116);
                        objO = aVar111116;
                    } else {
                        a aVar111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111117);
                        objO = aVar111117;
                    }
                    g0 g0Var119 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var119;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z11112 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111118);
                    objO = aVar111118;
                } else {
                    a aVar111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111119);
                    objO = aVar111119;
                }
                g0 g0Var1110 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var1110;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z11113 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11111 | z11;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!composer.z(i9)) {
                    z12 = true;
                }
                zChanged = z11113 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar1111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111110);
                    objO = aVar1111110;
                } else {
                    a aVar1111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111);
                    objO = aVar1111111;
                }
                g0 g0Var1111 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var1111;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z11113 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar1111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111112);
                objO = aVar1111112;
            } else {
                a aVar1111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111113);
                objO = aVar1111113;
            }
            g0 g0Var1112 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var1112;
        }
        bVar2 = bVar;
        if ((100663296 & i7) == 67108864) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z121 = z13 | z7;
        if (((1879048192 & i7) ^ 805306368) > 536870912) {
            cVar2 = cVar;
            if (!composer.changed(cVar2)) {
                z8 = true;
            }
            boolean z122 = z121 | z8;
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                f7 = f6;
                if (!composer.x(f7)) {
                    z9 = true;
                }
                boolean z11114 = z122 | z9;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    oVar3 = oVar;
                    if (!composer.changed(oVar3)) {
                        z10 = true;
                    }
                    boolean z11115 = z11114 | z10;
                    if (((i8 & 14) ^ 6) > 4) {
                        oVar4 = oVar2;
                        if (!composer.changed(oVar4)) {
                            z11 = true;
                        }
                        boolean z11116 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11115 | z11;
                        if (((458752 & i7) ^ 196608) > 131072) {
                            i9 = i6;
                            if (!composer.z(i9)) {
                                z12 = true;
                            }
                            zChanged = z11116 | z12 | composer.changed(p0Var);
                            objO = composer.O();
                            if (zChanged) {
                                a aVar1111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar1111114);
                                objO = aVar1111114;
                            } else {
                                a aVar1111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                                composer.I(aVar1111115);
                                objO = aVar1111115;
                            }
                            g0 g0Var1113 = (g0) objO;
                            if (d.P()) {
                                d.X();
                            }
                            return g0Var1113;
                        }
                        i9 = i6;
                        if ((i7 & 196608) == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z11116 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar1111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111116);
                            objO = aVar1111116;
                        } else {
                            a aVar1111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111117);
                            objO = aVar1111117;
                        }
                        g0 g0Var1114 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var1114;
                    }
                    oVar4 = oVar2;
                    if ((i8 & 6) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z11117 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11115 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z11117 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar1111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111118);
                            objO = aVar1111118;
                        } else {
                            a aVar1111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111119);
                            objO = aVar1111119;
                        }
                        g0 g0Var1115 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var1115;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z11117 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111110);
                        objO = aVar11111110;
                    } else {
                        a aVar11111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111111);
                        objO = aVar11111111;
                    }
                    g0 g0Var1116 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var1116;
                }
                oVar3 = oVar;
                if ((12582912 & i7) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z11118 = z11114 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z11119 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11118 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z11119 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar11111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11111112);
                            objO = aVar11111112;
                        } else {
                            a aVar11111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar11111113);
                            objO = aVar11111113;
                        }
                        g0 g0Var1117 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var1117;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z11119 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111114);
                        objO = aVar11111114;
                    } else {
                        a aVar11111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111115);
                        objO = aVar11111115;
                    }
                    g0 g0Var1118 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var1118;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z111110 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z11118 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z111110 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111116);
                        objO = aVar11111116;
                    } else {
                        a aVar11111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111117);
                        objO = aVar11111117;
                    }
                    g0 g0Var1119 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var1119;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z111110 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar11111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111118);
                    objO = aVar11111118;
                } else {
                    a aVar11111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111119);
                    objO = aVar11111119;
                }
                g0 g0Var11110 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var11110;
            }
            f7 = f6;
            if ((1572864 & i7) == 1048576) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z111111 = z122 | z9;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!composer.changed(oVar3)) {
                    z10 = true;
                }
                boolean z111112 = z111111 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z111113 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111112 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z111113 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar111111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar111111110);
                            objO = aVar111111110;
                        } else {
                            a aVar111111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar111111111);
                            objO = aVar111111111;
                        }
                        g0 g0Var11111 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var11111;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z111113 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111112);
                        objO = aVar111111112;
                    } else {
                        a aVar111111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111113);
                        objO = aVar111111113;
                    }
                    g0 g0Var11112 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var11112;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z111114 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111112 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z111114 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111114);
                        objO = aVar111111114;
                    } else {
                        a aVar111111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111115);
                        objO = aVar111111115;
                    }
                    g0 g0Var11113 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var11113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z111114 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar111111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111116);
                    objO = aVar111111116;
                } else {
                    a aVar111111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111117);
                    objO = aVar111111117;
                }
                g0 g0Var11114 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var11114;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z111115 = z111111 | z10;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!composer.changed(oVar4)) {
                    z11 = true;
                }
                boolean z111116 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111115 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z111116 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111118);
                        objO = aVar111111118;
                    } else {
                        a aVar111111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111119);
                        objO = aVar111111119;
                    }
                    g0 g0Var11115 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var11115;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z111116 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar1111111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111110);
                    objO = aVar1111111110;
                } else {
                    a aVar1111111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111111);
                    objO = aVar1111111111;
                }
                g0 g0Var11116 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var11116;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z111117 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111115 | z11;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!composer.z(i9)) {
                    z12 = true;
                }
                zChanged = z111117 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar1111111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111112);
                    objO = aVar1111111112;
                } else {
                    a aVar1111111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111113);
                    objO = aVar1111111113;
                }
                g0 g0Var11117 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var11117;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z111117 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar1111111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111114);
                objO = aVar1111111114;
            } else {
                a aVar1111111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111115);
                objO = aVar1111111115;
            }
            g0 g0Var11118 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var11118;
        }
        cVar2 = cVar;
        if ((805306368 & i7) == 536870912) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z123 = z121 | z8;
        if (((3670016 & i7) ^ 1572864) > 1048576) {
            f7 = f6;
            if (!composer.x(f7)) {
                z9 = true;
            }
            boolean z111118 = z123 | z9;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                oVar3 = oVar;
                if (!composer.changed(oVar3)) {
                    z10 = true;
                }
                boolean z111119 = z111118 | z10;
                if (((i8 & 14) ^ 6) > 4) {
                    oVar4 = oVar2;
                    if (!composer.changed(oVar4)) {
                        z11 = true;
                    }
                    boolean z1111110 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111119 | z11;
                    if (((458752 & i7) ^ 196608) > 131072) {
                        i9 = i6;
                        if (!composer.z(i9)) {
                            z12 = true;
                        }
                        zChanged = z1111110 | z12 | composer.changed(p0Var);
                        objO = composer.O();
                        if (zChanged) {
                            a aVar1111111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111111116);
                            objO = aVar1111111116;
                        } else {
                            a aVar1111111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                            composer.I(aVar1111111117);
                            objO = aVar1111111117;
                        }
                        g0 g0Var11119 = (g0) objO;
                        if (d.P()) {
                            d.X();
                        }
                        return g0Var11119;
                    }
                    i9 = i6;
                    if ((i7 & 196608) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z1111110 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar1111111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar1111111118);
                        objO = aVar1111111118;
                    } else {
                        a aVar1111111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar1111111119);
                        objO = aVar1111111119;
                    }
                    g0 g0Var111110 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var111110;
                }
                oVar4 = oVar2;
                if ((i8 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1111111 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z111119 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z1111111 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11111111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111111110);
                        objO = aVar11111111110;
                    } else {
                        a aVar11111111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111111111);
                        objO = aVar11111111111;
                    }
                    g0 g0Var111111 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var111111;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z1111111 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar11111111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111112);
                    objO = aVar11111111112;
                } else {
                    a aVar11111111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111113);
                    objO = aVar11111111113;
                }
                g0 g0Var111112 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var111112;
            }
            oVar3 = oVar;
            if ((12582912 & i7) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z1111112 = z111118 | z10;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!composer.changed(oVar4)) {
                    z11 = true;
                }
                boolean z1111113 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111112 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z1111113 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar11111111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111111114);
                        objO = aVar11111111114;
                    } else {
                        a aVar11111111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar11111111115);
                        objO = aVar11111111115;
                    }
                    g0 g0Var111113 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var111113;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z1111113 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar11111111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111116);
                    objO = aVar11111111116;
                } else {
                    a aVar11111111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111117);
                    objO = aVar11111111117;
                }
                g0 g0Var111114 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var111114;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1111114 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111112 | z11;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!composer.z(i9)) {
                    z12 = true;
                }
                zChanged = z1111114 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar11111111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111118);
                    objO = aVar11111111118;
                } else {
                    a aVar11111111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar11111111119);
                    objO = aVar11111111119;
                }
                g0 g0Var111115 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var111115;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z1111114 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar111111111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar111111111110);
                objO = aVar111111111110;
            } else {
                a aVar111111111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar111111111111);
                objO = aVar111111111111;
            }
            g0 g0Var111116 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var111116;
        }
        f7 = f6;
        if ((1572864 & i7) == 1048576) {
            z9 = true;
        } else {
            z9 = false;
        }
        boolean z1111115 = z123 | z9;
        if (((29360128 & i7) ^ 12582912) > 8388608) {
            oVar3 = oVar;
            if (!composer.changed(oVar3)) {
                z10 = true;
            }
            boolean z1111116 = z1111115 | z10;
            if (((i8 & 14) ^ 6) > 4) {
                oVar4 = oVar2;
                if (!composer.changed(oVar4)) {
                    z11 = true;
                }
                boolean z1111117 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111116 | z11;
                if (((458752 & i7) ^ 196608) > 131072) {
                    i9 = i6;
                    if (!composer.z(i9)) {
                        z12 = true;
                    }
                    zChanged = z1111117 | z12 | composer.changed(p0Var);
                    objO = composer.O();
                    if (zChanged) {
                        a aVar111111111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111111112);
                        objO = aVar111111111112;
                    } else {
                        a aVar111111111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                        composer.I(aVar111111111113);
                        objO = aVar111111111113;
                    }
                    g0 g0Var111117 = (g0) objO;
                    if (d.P()) {
                        d.X();
                    }
                    return g0Var111117;
                }
                i9 = i6;
                if ((i7 & 196608) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z1111117 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar111111111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111111114);
                    objO = aVar111111111114;
                } else {
                    a aVar111111111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111111115);
                    objO = aVar111111111115;
                }
                g0 g0Var111118 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var111118;
            }
            oVar4 = oVar2;
            if ((i8 & 6) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1111118 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111116 | z11;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!composer.z(i9)) {
                    z12 = true;
                }
                zChanged = z1111118 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar111111111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111111116);
                    objO = aVar111111111116;
                } else {
                    a aVar111111111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar111111111117);
                    objO = aVar111111111117;
                }
                g0 g0Var111119 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var111119;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z1111118 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar111111111118 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar111111111118);
                objO = aVar111111111118;
            } else {
                a aVar111111111119 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar111111111119);
                objO = aVar111111111119;
            }
            g0 g0Var1111110 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var1111110;
        }
        oVar3 = oVar;
        if ((12582912 & i7) == 8388608) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z1111119 = z1111115 | z10;
        if (((i8 & 14) ^ 6) > 4) {
            oVar4 = oVar2;
            if (!composer.changed(oVar4)) {
                z11 = true;
            }
            boolean z11111110 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111119 | z11;
            if (((458752 & i7) ^ 196608) > 131072) {
                i9 = i6;
                if (!composer.z(i9)) {
                    z12 = true;
                }
                zChanged = z11111110 | z12 | composer.changed(p0Var);
                objO = composer.O();
                if (zChanged) {
                    a aVar1111111111110 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111111110);
                    objO = aVar1111111111110;
                } else {
                    a aVar1111111111111 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                    composer.I(aVar1111111111111);
                    objO = aVar1111111111111;
                }
                g0 g0Var1111111 = (g0) objO;
                if (d.P()) {
                    d.X();
                }
                return g0Var1111111;
            }
            i9 = i6;
            if ((i7 & 196608) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z11111110 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar1111111111112 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111111112);
                objO = aVar1111111111112;
            } else {
                a aVar1111111111113 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111111113);
                objO = aVar1111111111113;
            }
            g0 g0Var1111112 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var1111112;
        }
        oVar4 = oVar2;
        if ((i8 & 6) == 4) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z11111111 = ((((i8 & 896) ^ 384) <= 256 && composer.changed(function1)) || (i8 & 384) == 256) | z1111119 | z11;
        if (((458752 & i7) ^ 196608) > 131072) {
            i9 = i6;
            if (!composer.z(i9)) {
                z12 = true;
            }
            zChanged = z11111111 | z12 | composer.changed(p0Var);
            objO = composer.O();
            if (zChanged) {
                a aVar1111111111114 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111111114);
                objO = aVar1111111111114;
            } else {
                a aVar1111111111115 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
                composer.I(aVar1111111111115);
                objO = aVar1111111111115;
            }
            g0 g0Var1111113 = (g0) objO;
            if (d.P()) {
                d.X();
            }
            return g0Var1111113;
        }
        i9 = i6;
        if ((i7 & 196608) == 131072) {
            z12 = true;
        } else {
            z12 = false;
        }
        zChanged = z11111111 | z12 | composer.changed(p0Var);
        objO = composer.O();
        if (zChanged) {
            a aVar1111111111116 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
            composer.I(aVar1111111111116);
            objO = aVar1111111111116;
        } else {
            a aVar1111111111117 = new a(d1Var, j1Var, r2Var, z6, f7, oVar3, function0, function1, cVar2, bVar2, i9, oVar4, p0Var);
            composer.I(aVar1111111111117);
            objO = aVar1111111111117;
        }
        g0 g0Var1111114 = (g0) objO;
        if (d.P()) {
            d.X();
        }
        return g0Var1111114;
    }
}
