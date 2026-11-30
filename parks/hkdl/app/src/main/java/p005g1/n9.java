package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import j1.a0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lg1/m9;", "Lj1/a0;", "value", "Lz/h0;", "a", "(Lg1/m9;Lj1/a0;)Lz/h0;", "b", "(Lj1/a0;Landroidx/compose/runtime/Composer;I)Lz/h0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n9 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14268a;

        static {
            int[] iArr = new int[a0.values().length];
            try {
                iArr[a0.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a0.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a0.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a0.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a0.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f14268a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> h0<T> a(m9 m9Var, a0 a0Var) throws NoWhenBranchMatchedException {
        switch (a.f14268a[a0Var.ordinal()]) {
            case 1:
                return m9Var.e();
            case 2:
                return m9Var.a();
            case 3:
                return m9Var.b();
            case 4:
                return m9Var.f();
            case 5:
                return m9Var.d();
            case 6:
                return m9Var.c();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final <T> h0<T> b(a0 a0Var, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-19828261, i6, -1, "androidx.compose.material3.value (MotionScheme.kt:288)");
        }
        h0<T> h0VarA = a(u7.f14993a.c(composer, 6), a0Var);
        if (d.P()) {
            d.X();
        }
        return h0VarA;
    }
}
