package p004i1;

import a0.h0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Li1/r9;", "Lm1/b0;", "value", "La0/h0;", "a", "(Li1/r9;Lm1/b0;)La0/h0;", "b", "(Lm1/b0;Ln1/m;I)La0/h0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s9 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15009a;

        static {
            int[] iArr = new int[b0.values().length];
            try {
                iArr[b0.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b0.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b0.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b0.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b0.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b0.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f15009a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <T> h0<T> a(@NotNull r9 r9Var, @NotNull b0 b0Var) throws NoWhenBranchMatchedException {
        switch (a.f15009a[b0Var.ordinal()]) {
            case 1:
                return r9Var.e();
            case 2:
                return r9Var.a();
            case 3:
                return r9Var.b();
            case 4:
                return r9Var.f();
            case 5:
                return r9Var.d();
            case 6:
                return r9Var.c();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final <T> h0<T> b(@NotNull b0 b0Var, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-19828261, i6, -1, "androidx.compose.material3.value (MotionScheme.kt:288)");
        }
        h0<T> h0VarA = a(z7.f15925a.c(mVar, 6), b0Var);
        if (w.P()) {
            w.X();
        }
        return h0VarA;
    }
}
