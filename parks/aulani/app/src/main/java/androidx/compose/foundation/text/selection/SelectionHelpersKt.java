package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionHelpers.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0007"}, d2 = {"getTextDirectionForOffset", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "Landroidx/compose/ui/text/TextLayoutResult;", "offset", "", "isOffsetAnEmptyLine", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionHelpersKt {
    public static final ResolvedTextDirection getTextDirectionForOffset(TextLayoutResult r1, int r2) {
        if (isOffsetAnEmptyLine(r1, r2) == false) goto L7;
        return r1.getParagraphDirection(r2);
    L7:
        return r1.getBidiRunDirection(r2);
    }

    private static final boolean isOffsetAnEmptyLine(TextLayoutResult r3, int r4) {
        if (r3.getLayoutInput().getText().length() == 0) goto L16;
        int r0 = r3.getLineForOffset(r4);
        if (r4 == 0) goto L10;
        if (r0 != r3.getLineForOffset(r4 - 1)) goto L10;
        return false;
    L10:
        if (r4 == r3.getLayoutInput().getText().length()) goto L16;
        if (r0 != r3.getLineForOffset(r4 + 1)) goto L16;
        return false;
    L16:
        return true;
    }
}
