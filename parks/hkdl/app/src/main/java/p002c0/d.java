package p002c0;

import androidx.compose.foundation.gestures.a;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import z.a0;
import z.c0;
import z.k;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, d2 = {"Lc0/d;", "", "<init>", "()V", "T", "Lc0/l;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lz/k;", "animationSpec", "Lc0/f2;", "c", "(Lc0/l;Lkotlin/jvm/functions/Function1;Lz/k;Landroidx/compose/runtime/Composer;II)Lc0/f2;", "b", "Lz/k;", "f", "()Lz/k;", "SnapAnimationSpec", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "PositionalThreshold", "Lz/a0;", "d", "Lz/a0;", "()Lz/a0;", "DecayAnimationSpec", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1751:1\n75#2:1752\n1282#3,6:1753\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n*L\n1520#1:1752\n1521#1:1753,6\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10101a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final k<Float> SnapAnimationSpec = l.l(0, 0, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Function1<Float, Float> PositionalThreshold = new Function1() { // from class: c0.c
        public final Object invoke(Object obj) {
            return Float.valueOf(d.b(((Float) obj).floatValue()));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final a0<Float> DecayAnimationSpec = c0.c(0.0f, 0.0f, 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10105e = 8;

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(float f6) {
        return f6 / 2.0f;
    }

    public final <T> f2 c(l<T> lVar, Function1<? super Float, Float> function1, k<Float> kVar, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            function1 = PositionalThreshold;
        }
        if ((i7 & 4) != 0) {
            kVar = SnapAnimationSpec;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-952742024, i6, -1, "androidx.compose.foundation.gestures.AnchoredDraggableDefaults.flingBehavior (AnchoredDraggable.kt:1518)");
        }
        u3.d dVar = (u3.d) composer.p(g1.f());
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && composer.changed(lVar)) || (i6 & 6) == 4) | composer.changed(dVar) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(function1)) || (i6 & 48) == 32) | composer.changed(kVar);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = a.r(lVar, dVar, function1, kVar);
            composer.I(objO);
        }
        f2 f2Var = (f2) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return f2Var;
    }

    public final a0<Float> d() {
        return DecayAnimationSpec;
    }

    public final Function1<Float, Float> e() {
        return PositionalThreshold;
    }

    public final k<Float> f() {
        return SnapAnimationSpec;
    }
}
