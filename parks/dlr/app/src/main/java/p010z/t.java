package p010z;

import a0.b;
import a0.e;
import a0.k;
import a0.l;
import a0.o1;
import a0.r;
import a0.w2;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.v4;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "targetValue", "La0/k;", "animationSpec", "", "label", "Lkotlin/Function1;", "", "finishedListener", "Ln1/v4;", "b", "(JLa0/k;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln1/m;II)Ln1/v4;", "initialValue", "La0/b;", "La0/r;", "a", "(J)La0/b;", "La0/o1;", "La0/o1;", "colorDefaultSpring", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleValueAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,111:1\n1282#2,6:112\n*S KotlinDebug\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n*L\n64#1:112,6\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final o1<i0> f23088a = l.j(0.0f, 0.0f, null, 7, null);

    @NotNull
    public static final b<i0, r> a(long j6) {
        return new b<>(i0.m(j6), (w2) Function1.a(i0.INSTANCE).invoke(i0.v(j6)), null, null, 12, null);
    }

    @NotNull
    public static final v4<i0> b(long j6, @Nullable k<i0> kVar, @Nullable String str, @Nullable Function1<? super i0, Unit> function1, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            kVar = f23088a;
        }
        k<i0> kVar2 = kVar;
        if ((i7 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i7 & 8) != 0) {
            function1 = null;
        }
        Function1<? super i0, Unit> function2 = function1;
        if (w.P()) {
            w.Y(-451899108, i6, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zChanged = mVar.changed(i0.v(j6));
        Object objN = mVar.N();
        if (zChanged || objN == m.INSTANCE.a()) {
            objN = (w2) Function1.a(i0.INSTANCE).invoke(i0.v(j6));
            mVar.G(objN);
        }
        int i8 = i6 << 6;
        v4<i0> v4VarG = e.g(i0.m(j6), (w2) objN, kVar2, null, str2, function2, mVar, (i6 & 14) | ((i6 << 3) & 896) | (57344 & i8) | (i8 & 458752), 8);
        if (w.P()) {
            w.X();
        }
        return v4VarG;
    }
}
