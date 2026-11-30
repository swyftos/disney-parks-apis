package b1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lb1/n;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/z0;", "b", "Landroidx/compose/ui/graphics/z0;", "c", "()Landroidx/compose/ui/graphics/z0;", "f", "(Landroidx/compose/ui/graphics/z0;)V", "imageBitmap", "Landroidx/compose/ui/graphics/c0;", "Landroidx/compose/ui/graphics/c0;", "a", "()Landroidx/compose/ui/graphics/c0;", "d", "(Landroidx/compose/ui/graphics/c0;)V", "canvas", "Lj2/a;", "Lj2/a;", "()Lj2/a;", "e", "(Lj2/a;)V", "canvasDrawScope", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f8130a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static androidx.compose.ui.graphics.z0 imageBitmap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static androidx.compose.ui.graphics.c0 canvas;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static j2.a canvasDrawScope;

    private n() {
    }

    @Nullable
    public final androidx.compose.ui.graphics.c0 a() {
        return canvas;
    }

    @Nullable
    public final j2.a b() {
        return canvasDrawScope;
    }

    @Nullable
    public final androidx.compose.ui.graphics.z0 c() {
        return imageBitmap;
    }

    public final void d(@Nullable androidx.compose.ui.graphics.c0 c0Var) {
        canvas = c0Var;
    }

    public final void e(@Nullable j2.a aVar) {
        canvasDrawScope = aVar;
    }

    public final void f(@Nullable androidx.compose.ui.graphics.z0 z0Var) {
        imageBitmap = z0Var;
    }
}
