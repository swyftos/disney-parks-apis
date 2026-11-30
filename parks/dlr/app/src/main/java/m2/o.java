package m2;

import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.z1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u0002*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0017\u0010\u001b\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u001a\u0010\u0014\"\u0017\u0010\u001f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/i0;", "other", "", "e", "(JJ)Z", "g", "(J)J", "Landroidx/compose/ui/graphics/j0;", "f", "(Landroidx/compose/ui/graphics/j0;)Z", "", "Lm2/h;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "EmptyPath", "Landroidx/compose/ui/graphics/z1;", "b", "I", "()I", "DefaultStrokeLineCap", "Landroidx/compose/ui/graphics/a2;", "c", "DefaultStrokeLineJoin", "Landroidx/compose/ui/graphics/x;", "getDefaultTintBlendMode", "DefaultTintBlendMode", "J", "getDefaultTintColor", "()J", "DefaultTintColor", "Landroidx/compose/ui/graphics/m1;", "DefaultFillType", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final List<h> f19296a = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f19297b = z1.INSTANCE.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19298c = a2.INSTANCE.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f19299d = x.INSTANCE.z();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f19300e = i0.INSTANCE.i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19301f = m1.INSTANCE.b();

    public static final int a() {
        return f19301f;
    }

    public static final int b() {
        return f19297b;
    }

    public static final int c() {
        return f19298c;
    }

    @NotNull
    public static final List<h> d() {
        return f19296a;
    }

    public static final boolean e(long j6, long j7) {
        return i0.x(j6) == i0.x(j7) && i0.w(j6) == i0.w(j7) && i0.u(j6) == i0.u(j7);
    }

    public static final boolean f(@Nullable j0 j0Var) {
        if (!(j0Var instanceof BlendModeColorFilter)) {
            return j0Var == null;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) j0Var;
        int blendMode = blendModeColorFilter.getBlendMode();
        x.Companion companion = x.INSTANCE;
        return x.G(blendMode, companion.z()) || x.G(blendModeColorFilter.getBlendMode(), companion.B());
    }

    public static final long g(long j6) {
        return i0.t(j6) == 1.0f ? j6 : i0.q(j6, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}
