package p007l0;

import a0.a0;
import a0.e4;
import a0.k;
import a0.l;
import androidx.compose.ui.platform.g1;
import e0.g;
import g0.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.g2;
import p001d0.j1;
import p008n1.m;
import p008n1.w;
import p010z.y;
import s2.a;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ll0/t;", "", "<init>", "()V", "Ll0/d1;", "state", "Ll0/x0;", "pagerSnapDistance", "La0/a0;", "", "decayAnimationSpec", "La0/k;", "snapAnimationSpec", "snapPositionalThreshold", "Ld0/g2;", "b", "(Ll0/d1;Ll0/x0;La0/a0;La0/k;FLn1/m;II)Ld0/g2;", "Ld0/j1;", "orientation", "Ls2/a;", "d", "(Ll0/d1;Ld0/j1;Ln1/m;I)Ls2/a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,592:1\n97#2,4:593\n75#3:597\n75#3:598\n1282#4,6:599\n1282#4,6:605\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n385#1:593,4\n389#1:597\n390#1:598\n391#1:599,6\n434#1:605,6\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t f17883a = new t();

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(d1 d1Var, x3.t tVar, float f6, float f7, float f8, float f9) {
        return g.c(d1Var, tVar, f6, f7, f8, f9);
    }

    @NotNull
    public final g2 b(@NotNull final d1 d1Var, @Nullable x0 x0Var, @Nullable a0<Float> a0Var, @Nullable k<Float> kVar, final float f6, @Nullable m mVar, int i6, int i7) {
        boolean z5 = true;
        if ((i7 & 2) != 0) {
            x0Var = x0.INSTANCE.a(1);
        }
        if ((i7 & 4) != 0) {
            a0Var = y.b(mVar, 0);
        }
        if ((i7 & 8) != 0) {
            kVar = l.j(0.0f, 400.0f, Float.valueOf(e4.b(IntCompanionObject.INSTANCE)), 1, null);
        }
        if ((i7 & 16) != 0) {
            f6 = 0.5f;
        }
        if (w.P()) {
            w.Y(1559769181, i6, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:383)");
        }
        if (!(0.0f <= f6 && f6 <= 1.0f)) {
            e.a("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f6);
        }
        d dVar = (d) mVar.l(g1.f());
        final x3.t tVar = (x3.t) mVar.l(g1.l());
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && mVar.changed(d1Var)) || (i6 & 6) == 4) | mVar.changed(a0Var) | mVar.changed(kVar);
        if ((((i6 & 112) ^ 48) <= 32 || !mVar.changed(x0Var)) && (i6 & 48) != 32) {
            z5 = false;
        }
        boolean zChanged2 = mVar.changed(dVar) | zChanged | z5 | mVar.w(tVar.ordinal());
        Object objN = mVar.N();
        if (zChanged2 || objN == m.INSTANCE.a()) {
            objN = e0.m.p(g.a(d1Var, x0Var, new Function3() { // from class: l0.s
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Float.valueOf(t.c(d1Var, tVar, f6, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                }
            }), a0Var, kVar);
            mVar.G(objN);
        }
        g2 g2Var = (g2) objN;
        if (w.P()) {
            w.X();
        }
        return g2Var;
    }

    @NotNull
    public final a d(@NotNull d1 d1Var, @NotNull j1 j1Var, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(877583120, i6, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:432)");
        }
        boolean z5 = ((((i6 & 14) ^ 6) > 4 && mVar.changed(d1Var)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.w(j1Var.ordinal())) || (i6 & 48) == 32);
        Object objN = mVar.N();
        if (z5 || objN == m.INSTANCE.a()) {
            objN = new a(d1Var, j1Var);
            mVar.G(objN);
        }
        a aVar = (a) objN;
        if (w.P()) {
            w.X();
        }
        return aVar;
    }
}
