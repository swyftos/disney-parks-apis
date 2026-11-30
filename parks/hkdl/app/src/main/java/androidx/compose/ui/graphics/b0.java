package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "shader", "Landroidx/compose/ui/graphics/t1;", "a", "(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/t1;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b0 {

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/graphics/b0$a", "Landroidx/compose/ui/graphics/t1;", "Le2/k;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends t1 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Shader f5054f;

        a(Shader shader) {
            this.f5054f = shader;
        }

        @Override // androidx.compose.ui.graphics.t1
        public Shader b(long size) {
            return this.f5054f;
        }
    }

    public static final t1 a(Shader shader) {
        return new a(shader);
    }
}
