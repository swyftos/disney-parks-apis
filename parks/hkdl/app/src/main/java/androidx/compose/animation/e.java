package androidx.compose.animation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.r;
import z.d4;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lz/h0;", "Lu3/r;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", "a", "(Landroidx/compose/ui/Modifier;Lz/h0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "J", "c", "()J", "InvalidSize", "", "d", "(J)Z", "isValid", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/AnimationModifierKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,269:1\n30#2:270\n80#3:271\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/AnimationModifierKt\n*L\n137#1:270\n137#1:271\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f2648a;

    static {
        long j6 = Integer.MIN_VALUE;
        f2648a = r.c((j6 & 4294967295L) | (j6 << 32));
    }

    public static final Modifier a(Modifier modifier, h0<r> h0Var, Function2<? super r, ? super r, Unit> function2) {
        return c2.e.b(modifier).then(new SizeAnimationModifierElement(h0Var, y1.e.INSTANCE.o(), function2));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, h0 h0Var, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, r.b(d4.f(r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function2 = null;
        }
        return a(modifier, h0Var, function2);
    }

    public static final long c() {
        return f2648a;
    }

    public static final boolean d(long j6) {
        return !r.e(j6, f2648a);
    }
}
