package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/e2;", "", "<init>", "()V", "Landroid/graphics/Shader$TileMode;", "a", "()Landroid/graphics/Shader$TileMode;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e2 f5127a = new e2();

    private e2() {
    }

    @NotNull
    public final Shader.TileMode a() {
        return Shader.TileMode.DECAL;
    }
}
