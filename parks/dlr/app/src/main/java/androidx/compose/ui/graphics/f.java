package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.ULong;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/i0$a;", "", "colorLong", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/ui/graphics/i0$a;J)J", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    public static final long a(@NotNull i0.Companion companion, long j6) {
        long j7 = 63 & j6;
        if (j7 >= 16) {
            j6 = (j6 & (-64)) | (j7 + 1);
        }
        return i0.n(ULong.constructor-impl(j6));
    }
}
