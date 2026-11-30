package androidx.compose.ui.graphics;

import android.graphics.Path;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/k1;", "a", "()Landroidx/compose/ui/graphics/k1;", "Landroid/graphics/Path;", "c", "(Landroid/graphics/Path;)Landroidx/compose/ui/graphics/k1;", "", "message", "", "d", "(Ljava/lang/String;)V", "Landroidx/compose/ui/graphics/k1$b;", "Landroid/graphics/Path$Direction;", "e", "(Landroidx/compose/ui/graphics/k1$b;)Landroid/graphics/Path$Direction;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5203a;

        static {
            int[] iArr = new int[k1.b.values().length];
            try {
                iArr[k1.b.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k1.b.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5203a = iArr;
        }
    }

    @NotNull
    public static final k1 a() {
        Path path = null;
        return new n(path, 1, path);
    }

    @NotNull
    public static final k1 c(@NotNull Path path) {
        return new n(path);
    }

    public static final void d(@NotNull String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Path.Direction e(k1.b bVar) throws NoWhenBranchMatchedException {
        int i6 = a.f5203a[bVar.ordinal()];
        if (i6 == 1) {
            return Path.Direction.CCW;
        }
        if (i6 == 2) {
            return Path.Direction.CW;
        }
        throw new NoWhenBranchMatchedException();
    }
}
