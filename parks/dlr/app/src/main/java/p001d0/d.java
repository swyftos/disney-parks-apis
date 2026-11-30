package p001d0;

import a0.a0;
import a0.c0;
import a0.k;
import a0.l;
import androidx.compose.foundation.gestures.a;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, d2 = {"Ld0/d;", "", "<init>", "()V", "T", "Ld0/l;", "state", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "La0/k;", "animationSpec", "Ld0/g2;", "c", "(Ld0/l;Lkotlin/jvm/functions/Function1;La0/k;Ln1/m;II)Ld0/g2;", "b", "La0/k;", "f", "()La0/k;", "SnapAnimationSpec", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "PositionalThreshold", "La0/a0;", "d", "La0/a0;", "()La0/a0;", "DecayAnimationSpec", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1751:1\n75#2:1752\n1282#3,6:1753\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n*L\n1520#1:1752\n1521#1:1753,6\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f10561a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final k<Float> SnapAnimationSpec = l.l(0, 0, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final Function1<Float, Float> PositionalThreshold = new Function1() { // from class: d0.c
        public final Object invoke(Object obj) {
            return Float.valueOf(d.b(((Float) obj).floatValue()));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a0<Float> DecayAnimationSpec = c0.c(0.0f, 0.0f, 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10565e = 8;

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(float f6) {
        return f6 / 2.0f;
    }

    @NotNull
    public final <T> g2 c(@NotNull l<T> lVar, @Nullable Function1<? super Float, Float> function1, @Nullable k<Float> kVar, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            function1 = PositionalThreshold;
        }
        if ((i7 & 4) != 0) {
            kVar = SnapAnimationSpec;
        }
        if (w.P()) {
            w.Y(-952742024, i6, -1, "androidx.compose.foundation.gestures.AnchoredDraggableDefaults.flingBehavior (AnchoredDraggable.kt:1518)");
        }
        x3.d dVar = (x3.d) mVar.l(g1.f());
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && mVar.changed(lVar)) || (i6 & 6) == 4) | mVar.changed(dVar) | ((((i6 & 112) ^ 48) > 32 && mVar.changed(function1)) || (i6 & 48) == 32) | mVar.changed(kVar);
        Object objN = mVar.N();
        if (zChanged || objN == m.INSTANCE.a()) {
            objN = a.t(lVar, dVar, function1, kVar);
            mVar.G(objN);
        }
        g2 g2Var = (g2) objN;
        if (w.P()) {
            w.X();
        }
        return g2Var;
    }

    @NotNull
    public final a0<Float> d() {
        return DecayAnimationSpec;
    }

    @NotNull
    public final Function1<Float, Float> e() {
        return PositionalThreshold;
    }

    @NotNull
    public final k<Float> f() {
        return SnapAnimationSpec;
    }
}
