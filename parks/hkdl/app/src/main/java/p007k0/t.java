package p007k0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import d0.g;
import d0.m;
import f0.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import p002c0.f2;
import p002c0.j1;
import p010y.y;
import p2.a;
import z.a0;
import z.d4;
import z.k;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lk0/t;", "", "<init>", "()V", "Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lk0/x0;", "pagerSnapDistance", "Lz/a0;", "", "decayAnimationSpec", "Lz/k;", "snapAnimationSpec", "snapPositionalThreshold", "Lc0/f2;", "b", "(Lk0/d1;Lk0/x0;Lz/a0;Lz/k;FLandroidx/compose/runtime/Composer;II)Lc0/f2;", "Lc0/j1;", "orientation", "Lp2/a;", "d", "(Lk0/d1;Lc0/j1;Landroidx/compose/runtime/Composer;I)Lp2/a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,592:1\n97#2,4:593\n75#3:597\n75#3:598\n1282#4,6:599\n1282#4,6:605\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n385#1:593,4\n389#1:597\n390#1:598\n391#1:599,6\n434#1:605,6\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f18956a = new t();

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(d1 d1Var, u3.t tVar, float f6, float f7, float f8, float f9) {
        return g.c(d1Var, tVar, f6, f7, f8, f9);
    }

    public final f2 b(final d1 d1Var, x0 x0Var, a0<Float> a0Var, k<Float> kVar, final float f6, Composer composer, int i6, int i7) {
        boolean z6 = true;
        if ((i7 & 2) != 0) {
            x0Var = x0.INSTANCE.a(1);
        }
        if ((i7 & 4) != 0) {
            a0Var = y.b(composer, 0);
        }
        if ((i7 & 8) != 0) {
            kVar = l.j(0.0f, 400.0f, Float.valueOf(d4.b(IntCompanionObject.INSTANCE)), 1, null);
        }
        if ((i7 & 16) != 0) {
            f6 = 0.5f;
        }
        if (d.P()) {
            d.Y(1559769181, i6, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:383)");
        }
        if (!(0.0f <= f6 && f6 <= 1.0f)) {
            e.a("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f6);
        }
        u3.d dVar = (u3.d) composer.p(g1.f());
        final u3.t tVar = (u3.t) composer.p(g1.l());
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && composer.changed(d1Var)) || (i6 & 6) == 4) | composer.changed(a0Var) | composer.changed(kVar);
        if ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 || !composer.changed(x0Var)) && (i6 & 48) != 32) {
            z6 = false;
        }
        boolean zChanged2 = composer.changed(dVar) | zChanged | z6 | composer.z(tVar.ordinal());
        Object objO = composer.O();
        if (zChanged2 || objO == Composer.INSTANCE.a()) {
            objO = m.p(g.a(d1Var, x0Var, new Function3() { // from class: k0.s
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Float.valueOf(t.c(d1Var, tVar, f6, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                }
            }), a0Var, kVar);
            composer.I(objO);
        }
        f2 f2Var = (f2) objO;
        if (d.P()) {
            d.X();
        }
        return f2Var;
    }

    public final a d(d1 d1Var, j1 j1Var, Composer composer, int i6) {
        if (d.P()) {
            d.Y(877583120, i6, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:432)");
        }
        boolean z6 = ((((i6 & 14) ^ 6) > 4 && composer.changed(d1Var)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.z(j1Var.ordinal())) || (i6 & 48) == 32);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new a(d1Var, j1Var);
            composer.I(objO);
        }
        a aVar = (a) objO;
        if (d.P()) {
            d.X();
        }
        return aVar;
    }
}
