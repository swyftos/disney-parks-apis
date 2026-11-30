package androidx.compose.ui.graphics;

import android.graphics.PathEffect;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/o;", "Landroidx/compose/ui/graphics/l1;", "Landroid/graphics/PathEffect;", "nativePathEffect", "<init>", "(Landroid/graphics/PathEffect;)V", "b", "Landroid/graphics/PathEffect;", "a", "()Landroid/graphics/PathEffect;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o implements l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PathEffect nativePathEffect;

    public o(PathEffect pathEffect) {
        this.nativePathEffect = pathEffect;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PathEffect getNativePathEffect() {
        return this.nativePathEffect;
    }
}
