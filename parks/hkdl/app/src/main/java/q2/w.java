package q2;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import kotlin.Metadata;
import w2.DpTouchBoundsExpansion;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lq2/v;", "icon", "", "overrideDescendants", "a", "(Landroidx/compose/ui/Modifier;Lq2/v;Z)Landroidx/compose/ui/Modifier;", "Lw2/s;", "touchBoundsExpansion", "c", "(Landroidx/compose/ui/Modifier;Lq2/v;ZLw2/s;)Landroidx/compose/ui/Modifier;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {
    public static final Modifier a(Modifier modifier, v vVar, boolean z6) {
        return modifier.then(new PointerHoverIconModifierElement(vVar, z6));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, v vVar, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return a(modifier, vVar, z6);
    }

    public static final Modifier c(Modifier modifier, v vVar, boolean z6, DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        return modifier.then(new StylusHoverIconModifierElement(vVar, z6, dpTouchBoundsExpansion));
    }
}
