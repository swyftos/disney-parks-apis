package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.TextOverflow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0011\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001e\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "<init>", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/text/TextLayoutResult;)V", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "", "end", "shouldClip", "", "getShouldClip", "()Z", "copy", "Companion", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class StaticTextSelectionParams {
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final StaticTextSelectionParams Empty = null;
    private final LayoutCoordinates layoutCoordinates;
    private final TextLayoutResult textLayoutResult;

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams$Companion;", "", "<init>", "()V", "Empty", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "getEmpty", "()Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final StaticTextSelectionParams getEmpty() {
            return StaticTextSelectionParams.access$getEmpty$cp();
        }
    }

    public StaticTextSelectionParams(LayoutCoordinates r1, TextLayoutResult r2) {
        this.layoutCoordinates = r1;
        this.textLayoutResult = r2;
    }

    public static final /* synthetic */ StaticTextSelectionParams access$getEmpty$cp() {
        return Empty;
    }

    public final LayoutCoordinates getLayoutCoordinates() {
        return this.layoutCoordinates;
    }

    public final TextLayoutResult getTextLayoutResult() {
        return this.textLayoutResult;
    }

    static {
        Companion = new Companion(null);
        $stable = 8;
        Empty = new StaticTextSelectionParams(null, null);
    }

    public Path getPathForRange(int r1, int r2) {
        TextLayoutResult r0 = this.textLayoutResult;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getPathForRange(r1, r2);
    }

    public boolean getShouldClip() {
        TextLayoutResult r3 = this.textLayoutResult;
        if (r3 != null) goto L5;
    L10:
        return false;
    L5:
        if (TextOverflow.equals-impl0(r3.getLayoutInput().getOverflow-gIe3tQ8(), TextOverflow.Companion.getVisible-gIe3tQ8()) == true) goto L10;
        if (r3.getHasVisualOverflow() == false) goto L10;
        return true;
    }

    public static /* synthetic */ StaticTextSelectionParams copy$default(StaticTextSelectionParams r0, LayoutCoordinates r1, TextLayoutResult r2, int r3, Object r4) {
        if (r4 != null) goto L12;
        if ((r3 & 1) == 0) goto L7;
        r1 = r0.layoutCoordinates;
    L7:
        if ((r3 & 2) == 0) goto L10;
        r2 = r0.textLayoutResult;
    L10:
        return r0.copy(r1, r2);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    public final StaticTextSelectionParams copy(LayoutCoordinates r1, TextLayoutResult r2) {
        return new StaticTextSelectionParams(r1, r2);
    }
}
