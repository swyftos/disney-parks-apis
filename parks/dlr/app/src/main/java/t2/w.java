package t2;

import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.DpTouchBoundsExpansion;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "Lt2/v;", "icon", "", "overrideDescendants", "a", "(Landroidx/compose/ui/e;Lt2/v;Z)Landroidx/compose/ui/e;", "Lz2/s;", "touchBoundsExpansion", "c", "(Landroidx/compose/ui/e;Lt2/v;ZLz2/s;)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull v vVar, boolean z5) {
        return eVar.then(new PointerHoverIconModifierElement(vVar, z5));
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, v vVar, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return a(eVar, vVar, z5);
    }

    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, @NotNull v vVar, boolean z5, @Nullable DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        return eVar.then(new StylusHoverIconModifierElement(vVar, z5, dpTouchBoundsExpansion));
    }
}
