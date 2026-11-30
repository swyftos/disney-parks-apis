package j2;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.utils.StreamSearcher;
import be.j;
import be.m0;
import be.z;
import com.airbnb.lottie.p;
import h2.k;
import h2.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;
import x2.u0;
import x3.n;
import x3.s;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÍ\u0001\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010%\u001a\u00020$*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006(²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0004\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lbe/j;", "composition", "Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/e;", "modifier", "", "outlineMasksAndMattes", "applyOpacityToLayers", "applyShadowToLayers", "enableMergePaths", "Lbe/m0;", "renderMode", "maintainOriginalImageBounds", "Lfe/n;", "dynamicProperties", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "clipToCompositionBounds", "clipTextToBoundingBox", "", "", "Landroid/graphics/Typeface;", "fontMap", "Lbe/a;", "asyncUpdates", "safeMode", "", "a", "(Lbe/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZZZZLbe/m0;ZLfe/n;Lb2/e;Lx2/h;ZZLjava/util/Map;Lbe/a;ZLn1/m;III)V", "Lh2/k;", "Lx2/u0;", "scale", "Lx3/r;", "g", "(JJ)J", "setDynamicProperties", "lottie-compose_release"}, k = 2, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,308:1\n1116#2,6:309\n1116#2,6:315\n1116#2,6:321\n1116#2,6:328\n1116#2,6:334\n74#3:327\n81#4:340\n107#4,2:341\n81#4:343\n*S KotlinDebug\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt\n*L\n99#1:309,6\n100#1:315,6\n101#1:321,6\n176#1:328,6\n237#1:334,6\n106#1:327\n101#1:340\n101#1:341,2\n226#1:343\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ boolean A;
        final /* synthetic */ boolean B;
        final /* synthetic */ Map<String, Typeface> C;
        final /* synthetic */ be.a D;
        final /* synthetic */ boolean E;
        final /* synthetic */ int F;
        final /* synthetic */ int G;
        final /* synthetic */ int H;
        final /* synthetic */ j l;
        final /* synthetic */ Function0<Float> p;
        final /* synthetic */ androidx.compose.ui.e q;
        final /* synthetic */ boolean r;
        final /* synthetic */ boolean s;
        final /* synthetic */ boolean t;
        final /* synthetic */ boolean u;
        final /* synthetic */ m0 v;
        final /* synthetic */ boolean w;
        final /* synthetic */ n x;
        final /* synthetic */ b2.e y;
        final /* synthetic */ h z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(j jVar, Function0<Float> function0, androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, boolean z4, m0 m0Var, boolean z5, n nVar, b2.e eVar2, h hVar, boolean z6, boolean z7, Map<String, ? extends Typeface> map, be.a aVar, boolean z8, int i, int i2, int i3) {
            super(2);
            this.l = jVar;
            this.p = function0;
            this.q = eVar;
            this.r = z;
            this.s = z2;
            this.t = z3;
            this.u = z4;
            this.v = m0Var;
            this.w = z5;
            this.x = nVar;
            this.y = eVar2;
            this.z = hVar;
            this.A = z6;
            this.B = z7;
            this.C = map;
            this.D = aVar;
            this.E = z8;
            this.F = i;
            this.G = i2;
            this.H = i3;
        }

        public final void a(@Nullable m mVar, int i) {
            e.a(this.l, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, mVar, b3.a(this.F | 1), b3.a(this.G), this.H);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: fe.e$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @SourceDebugExtension({"SMAP\nLottieAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt$LottieAnimation$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,308:1\n246#2:309\n*S KotlinDebug\n*F\n+ 1 LottieAnimation.kt\ncom/airbnb/lottie/compose/LottieAnimationKt$LottieAnimation$2\n*L\n111#1:309\n*E\n"})
    static final class f extends Lambda implements Function1<j2.f, Unit> {
        final /* synthetic */ boolean A;
        final /* synthetic */ boolean B;
        final /* synthetic */ boolean C;
        final /* synthetic */ boolean D;
        final /* synthetic */ boolean E;
        final /* synthetic */ boolean F;
        final /* synthetic */ Context G;
        final /* synthetic */ Function0<Float> H;
        final /* synthetic */ b2<n> I;
        final /* synthetic */ Rect l;
        final /* synthetic */ h p;
        final /* synthetic */ b2.e q;
        final /* synthetic */ Matrix r;
        final /* synthetic */ p s;
        final /* synthetic */ boolean t;
        final /* synthetic */ boolean u;
        final /* synthetic */ m0 v;
        final /* synthetic */ be.a w;
        final /* synthetic */ j x;
        final /* synthetic */ Map<String, Typeface> y;
        final /* synthetic */ n z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Rect rect, h hVar, b2.e eVar, Matrix matrix, p pVar, boolean z, boolean z2, m0 m0Var, be.a aVar, j jVar, Map<String, ? extends Typeface> map, n nVar, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Context context, Function0<Float> function0, b2<n> b2Var) {
            super(1);
            this.l = rect;
            this.p = hVar;
            this.q = eVar;
            this.r = matrix;
            this.s = pVar;
            this.t = z;
            this.u = z2;
            this.v = m0Var;
            this.w = aVar;
            this.x = jVar;
            this.y = map;
            this.z = nVar;
            this.A = z3;
            this.B = z4;
            this.C = z5;
            this.D = z6;
            this.E = z7;
            this.F = z8;
            this.G = context;
            this.H = function0;
            this.I = b2Var;
        }

        public final void a(@NotNull j2.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
            Rect rect = this.l;
            h hVar = this.p;
            b2.e eVar = this.q;
            Matrix matrix = this.r;
            p pVar = this.s;
            boolean z = this.t;
            boolean z2 = this.u;
            m0 m0Var = this.v;
            be.a aVar = this.w;
            j jVar = this.x;
            Map<String, Typeface> map = this.y;
            n nVar = this.z;
            boolean z3 = this.A;
            boolean z4 = this.B;
            boolean z5 = this.C;
            boolean z6 = this.D;
            boolean z7 = this.E;
            boolean z8 = this.F;
            Context context = this.G;
            Function0<Float> function0 = this.H;
            b2<n> b2Var = this.I;
            c0 c0VarD = fVar.D0().d();
            long jA = l.a(rect.width(), rect.height());
            long jA2 = s.a(MathKt.roundToInt(k.k(fVar.b())), MathKt.roundToInt(k.i(fVar.b())));
            long jA3 = hVar.a(jA, fVar.b());
            long jA4 = eVar.a(e.g(jA, jA3), jA2, fVar.getLayoutDirection());
            matrix.reset();
            matrix.preTranslate(n.i(jA4), n.j(jA4));
            matrix.preScale(u0.b(jA3), u0.c(jA3));
            pVar.E(z.MergePathsApi19, z);
            pVar.X0(z2);
            pVar.U0(m0Var);
            pVar.w0(aVar);
            pVar.z0(jVar);
            pVar.C0(map);
            if (nVar != e.b(b2Var)) {
                n nVarB = e.b(b2Var);
                if (nVarB != null) {
                    nVarB.b(pVar);
                }
                if (nVar != null) {
                    nVar.a(pVar);
                }
                e.c(b2Var, nVar);
            }
            pVar.R0(z3);
            pVar.u0(z4);
            pVar.v0(z5);
            pVar.H0(z6);
            pVar.y0(z7);
            pVar.x0(z8);
            ie.h hVarV = pVar.V();
            if (pVar.u(context) || hVarV == null) {
                pVar.T0(((Number) function0.invoke()).floatValue());
            } else {
                pVar.T0(hVarV.b);
            }
            pVar.setBounds(0, 0, rect.width(), rect.height());
            pVar.B(androidx.compose.ui.graphics.c.d(c0VarD), matrix);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ boolean A;
        final /* synthetic */ boolean B;
        final /* synthetic */ Map<String, Typeface> C;
        final /* synthetic */ be.a D;
        final /* synthetic */ boolean E;
        final /* synthetic */ int F;
        final /* synthetic */ int G;
        final /* synthetic */ int H;
        final /* synthetic */ j l;
        final /* synthetic */ Function0<Float> p;
        final /* synthetic */ androidx.compose.ui.e q;
        final /* synthetic */ boolean r;
        final /* synthetic */ boolean s;
        final /* synthetic */ boolean t;
        final /* synthetic */ boolean u;
        final /* synthetic */ m0 v;
        final /* synthetic */ boolean w;
        final /* synthetic */ n x;
        final /* synthetic */ b2.e y;
        final /* synthetic */ h z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(j jVar, Function0<Float> function0, androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, boolean z4, m0 m0Var, boolean z5, n nVar, b2.e eVar2, h hVar, boolean z6, boolean z7, Map<String, ? extends Typeface> map, be.a aVar, boolean z8, int i, int i2, int i3) {
            super(2);
            this.l = jVar;
            this.p = function0;
            this.q = eVar;
            this.r = z;
            this.s = z2;
            this.t = z3;
            this.u = z4;
            this.v = m0Var;
            this.w = z5;
            this.x = nVar;
            this.y = eVar2;
            this.z = hVar;
            this.A = z6;
            this.B = z7;
            this.C = map;
            this.D = aVar;
            this.E = z8;
            this.F = i;
            this.G = i2;
            this.H = i3;
        }

        public final void a(@Nullable m mVar, int i) {
            e.a(this.l, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, mVar, b3.a(this.F | 1), b3.a(this.G), this.H);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @JvmOverloads
    public static final void a(@Nullable j jVar, @NotNull Function0<Float> function0, @Nullable androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, boolean z4, @Nullable m0 m0Var, boolean z5, @Nullable n nVar, @Nullable b2.e eVar2, @Nullable h hVar, boolean z6, boolean z7, @Nullable Map<String, ? extends Typeface> map, @Nullable be.a aVar, boolean z8, @Nullable m mVar, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(function0, "progress");
        m mVarA = mVar.A(382909894);
        androidx.compose.ui.e eVar3 = (i3 & 4) != 0 ? androidx.compose.ui.e.a : eVar;
        boolean z9 = (i3 & 8) != 0 ? false : z;
        boolean z10 = (i3 & 16) != 0 ? false : z2;
        boolean z11 = (i3 & 32) != 0 ? true : z3;
        boolean z12 = (i3 & 64) != 0 ? false : z4;
        m0 m0Var2 = (i3 & 128) != 0 ? m0.AUTOMATIC : m0Var;
        boolean z13 = (i3 & 256) != 0 ? false : z5;
        n nVar2 = (i3 & 512) != 0 ? null : nVar;
        b2.e eVarE = (i3 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? b2.e.a.e() : eVar2;
        h hVarE = (i3 & 2048) != 0 ? h.a.e() : hVar;
        boolean z14 = (i3 & 4096) != 0 ? true : z6;
        boolean z15 = (i3 & 8192) != 0 ? false : z7;
        Map<String, ? extends Typeface> map2 = (i3 & 16384) != 0 ? null : map;
        be.a aVar2 = (i3 & 32768) != 0 ? be.a.AUTOMATIC : aVar;
        boolean z16 = (i3 & 65536) != 0 ? false : z8;
        if (w.P()) {
            w.Y(382909894, i, i2, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:97)");
        }
        mVarA.L(185152185);
        Object objN = mVarA.N();
        m.a aVar3 = m.a;
        if (objN == aVar3.a()) {
            objN = new p();
            mVarA.G(objN);
        }
        p pVar = (p) objN;
        mVarA.X();
        mVarA.L(185152232);
        Object objN2 = mVarA.N();
        if (objN2 == aVar3.a()) {
            objN2 = new Matrix();
            mVarA.G(objN2);
        }
        Matrix matrix = (Matrix) objN2;
        mVarA.X();
        mVarA.L(185152312);
        boolean zChanged = mVarA.changed(jVar);
        Object objN3 = mVarA.N();
        if (zChanged || objN3 == aVar3.a()) {
            objN3 = j4.i((Object) null, (i4) null, 2, (Object) null);
            mVarA.G(objN3);
        }
        b2 b2Var = (b2) objN3;
        mVarA.X();
        mVarA.L(185152364);
        if (jVar == null || jVar.d() == 0.0f) {
            n nVar3 = nVar2;
            b2.e eVar4 = eVarE;
            m0 m0Var3 = m0Var2;
            androidx.compose.ui.e eVar5 = eVar3;
            boolean z17 = z9;
            boolean z18 = z10;
            boolean z19 = z11;
            boolean z20 = z14;
            boolean z21 = z15;
            boolean z22 = z16;
            Map<String, ? extends Typeface> map3 = map2;
            h hVar2 = hVarE;
            boolean z23 = z13;
            be.a aVar4 = aVar2;
            q.b(eVar5, mVarA, (i >> 6) & 14);
            mVarA.X();
            if (w.P()) {
                w.X();
            }
            w3 w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new a(jVar, function0, eVar5, z17, z18, z19, z12, m0Var3, z23, nVar3, eVar4, hVar2, z20, z21, map3, aVar4, z22, i, i2, i3));
                return;
            }
            return;
        }
        mVarA.X();
        Rect rectB = jVar.b();
        Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
        androidx.compose.ui.e eVarA = g.a(eVar3, rectB.width(), rectB.height());
        h hVar3 = hVarE;
        be.a aVar5 = aVar2;
        Map<String, ? extends Typeface> map4 = map2;
        n nVar4 = nVar2;
        androidx.compose.ui.e eVar6 = eVar3;
        boolean z24 = z12;
        b2.e eVar7 = eVarE;
        m0 m0Var4 = m0Var2;
        boolean z25 = z16;
        f fVar = new f(rectB, hVar3, eVar7, matrix, pVar, z24, z25, m0Var4, aVar5, jVar, map4, nVar4, z9, z10, z11, z13, z14, z15, context, function0, b2Var);
        boolean z26 = z13;
        boolean z27 = z9;
        boolean z28 = z10;
        boolean z29 = z14;
        boolean z30 = z15;
        boolean z31 = z11;
        androidx.compose.foundation.w.b(eVarA, fVar, mVarA, 0);
        if (w.P()) {
            w.X();
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 != null) {
            w3VarC2.a(new c(jVar, function0, eVar6, z27, z28, z31, z24, m0Var4, z26, nVar4, eVar7, hVar3, z29, z30, map4, aVar5, z25, i, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n b(b2<n> b2Var) {
        return (n) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(b2<n> b2Var, n nVar) {
        b2Var.setValue(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j, long j2) {
        return s.a((int) (k.k(j) * u0.b(j2)), (int) (k.i(j) * u0.c(j2)));
    }
}
