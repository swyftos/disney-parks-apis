package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00012\b\b\u0003\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"La0/a0;", "", "initialValue", "initialVelocity", "a", "(La0/a0;FF)F", "T", "frictionMultiplier", "absVelocityThreshold", "b", "(FF)La0/a0;", "La0/j0;", "d", "(La0/j0;)La0/a0;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c0 {
    public static final float a(@NotNull a0<Float> a0Var, float f6, float f7) {
        return ((o) a0Var.a(q3.O(FloatCompanionObject.INSTANCE)).d(t.a(f6), t.a(f7))).getValue();
    }

    @NotNull
    public static final <T> a0<T> b(float f6, float f7) {
        return d(new k0(f6, f7));
    }

    public static /* synthetic */ a0 c(float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        if ((i6 & 2) != 0) {
            f7 = 0.1f;
        }
        return b(f6, f7);
    }

    @NotNull
    public static final <T> a0<T> d(@NotNull j0 j0Var) {
        return new b0(j0Var);
    }
}
