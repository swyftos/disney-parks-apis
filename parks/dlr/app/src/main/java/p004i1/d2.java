package p004i1;

import android.content.Context;
import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Li1/d2;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroid/content/Context;I)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d2 f13007a = new d2();

    private d2() {
    }

    public final long a(@NotNull Context context, int id) {
        return k0.b(context.getResources().getColor(id, context.getTheme()));
    }
}
