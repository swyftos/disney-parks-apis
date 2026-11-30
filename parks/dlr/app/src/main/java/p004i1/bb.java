package p004i1;

import androidx.compose.foundation.k1;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p008n1.h0;
import p008n1.w2;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0015"}, d2 = {"", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/foundation/k1;", "d", "(ZFJ)Landroidx/compose/foundation/k1;", "Ln1/w2;", "Li1/ya;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalRippleConfiguration", "Li1/cb;", "b", "Li1/cb;", "DefaultBoundedRipple", "DefaultUnboundedRipple", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<RippleConfiguration> f12808a = h0.h(null, new Function0() { // from class: i1.ab
        public final Object invoke() {
            return bb.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final cb f12809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final cb f12810c;

    static {
        h.Companion companion = h.INSTANCE;
        float fC = companion.c();
        i0.Companion companion2 = i0.INSTANCE;
        f12809b = new cb(true, fC, companion2.j(), (DefaultConstructorMarker) null);
        f12810c = new cb(false, companion.c(), companion2.j(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleConfiguration b() {
        return new RippleConfiguration(0L, null, 3, null);
    }

    @NotNull
    public static final w2<RippleConfiguration> c() {
        return f12808a;
    }

    @NotNull
    public static final k1 d(boolean z5, float f6, long j6) {
        if (h.j(f6, h.INSTANCE.c()) && i0.s(j6, i0.INSTANCE.j())) {
            return z5 ? f12809b : f12810c;
        }
        return new cb(z5, f6, j6, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ k1 e(boolean z5, float f6, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            f6 = h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            j6 = i0.INSTANCE.j();
        }
        return d(z5, f6, j6);
    }
}
