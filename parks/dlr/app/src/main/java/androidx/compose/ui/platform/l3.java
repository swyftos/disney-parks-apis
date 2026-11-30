package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/l3;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/ui/graphics/r1;", "target", "", "a", "(Landroid/view/View;Landroidx/compose/ui/graphics/r1;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l3 f5876a = new l3();

    private l3() {
    }

    public final void a(@NotNull View view, @Nullable androidx.compose.ui.graphics.r1 target) {
        view.setRenderEffect(null);
    }
}
