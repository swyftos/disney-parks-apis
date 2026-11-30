package androidx.compose.foundation;

import android.os.Build;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a©\u0001\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001¢\u0006\u0002\b\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\f*\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Lx3/d;", "Lh2/e;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Lx3/k;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Lx3/h;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/c2;", "platformMagnifierFactory", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/c2;)Landroidx/compose/ui/e;", "", "sdkVersion", "c", "(I)Z", "other", "a", "(FF)Z", "Lg3/f0;", "Lkotlin/Function0;", "Lg3/f0;", "b", "()Lg3/f0;", "MagnifierPositionInRoot", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final p002g3.f0<Function0<h2.e>> f4253a = new p002g3.f0<>("MagnifierPositionInRoot", (Function2) null, 2, (DefaultConstructorMarker) null);

    public static final boolean a(float f6, float f7) {
        return (Float.isNaN(f6) && Float.isNaN(f7)) || f6 == f7;
    }

    @NotNull
    public static final p002g3.f0<Function0<h2.e>> b() {
        return f4253a;
    }

    public static final boolean c(int i6) {
        return i6 >= 28;
    }

    public static /* synthetic */ boolean d(int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = Build.VERSION.SDK_INT;
        }
        return c(i6);
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull Function1<? super x3.d, h2.e> function1, @Nullable Function1<? super x3.d, h2.e> function2, @Nullable Function1<? super x3.k, Unit> function3, float f6, boolean z5, long j6, float f7, float f8, boolean z6, @Nullable c2 c2Var) {
        if (d(0, 1, null)) {
            return eVar.then(new MagnifierElement(function1, function2, function3, f6, z5, j6, f7, f8, z6, c2Var == null ? c2.INSTANCE.a() : c2Var, null));
        }
        return eVar;
    }

    public static /* synthetic */ androidx.compose.ui.e f(androidx.compose.ui.e eVar, Function1 function1, Function1 function2, Function1 function3, float f6, boolean z5, long j6, float f7, float f8, boolean z6, c2 c2Var, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            function2 = null;
        }
        if ((i6 & 4) != 0) {
            function3 = null;
        }
        if ((i6 & 8) != 0) {
            f6 = Float.NaN;
        }
        if ((i6 & 16) != 0) {
            z5 = false;
        }
        if ((i6 & 32) != 0) {
            j6 = x3.k.INSTANCE.a();
        }
        if ((i6 & 64) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        if ((i6 & 128) != 0) {
            f8 = x3.h.INSTANCE.c();
        }
        if ((i6 & 256) != 0) {
            z6 = true;
        }
        if ((i6 & 512) != 0) {
            c2Var = null;
        }
        return e(eVar, function1, function2, function3, f6, z5, j6, f7, f8, z6, c2Var);
    }
}
