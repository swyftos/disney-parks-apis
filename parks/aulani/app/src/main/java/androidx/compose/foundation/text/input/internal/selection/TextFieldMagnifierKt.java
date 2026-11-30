package androidx.compose.foundation.text.input.internal.selection;

import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldMagnifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-hUlJWOE", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldMagnifierKt {

    /* JADX INFO: compiled from: TextFieldMagnifier.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[Handle.values().length];
            r0[Handle.Cursor.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[Handle.SelectionStart.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[Handle.SelectionEnd.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-hUlJWOE, reason: not valid java name */
    public static final long m1920calculateSelectionMagnifierCenterAndroidhUlJWOE(TransformedTextFieldState r7, TextFieldSelectionState r8, TextLayoutState r9, long r10) {
        long r0 = r8.m1944getHandleDragPositionF1C5BW0();
        if ((SieveCacheKt.InvalidMapping & r0) == 9205357640488583168L) goto L8;
        if (r7.getVisualText().length() == 0) goto L8;
        long r2 = r7.getVisualText().m1720getSelectiond9O1mEE();
        Handle r11 = r8.getDraggingHandle();
        if (r11 != null) goto L12;
        int r12 = -1;
    L13:
        if (r12 == (-1)) goto L44;
        if (r12 == 1) goto L22;
        if (r12 == 2) goto L22;
        if (r12 != 3) goto L21;
        int r13 = TextRange.getEnd-impl(r2);
    L23:
        TextLayoutResult r14 = r9.getLayoutResult();
        if (r14 == null) goto L26;
        float r1 = Float.intBitsToFloat((int) (r0 >> 32));
        int r15 = r14.getLineForOffset(r13);
        float r3 = r14.getLineLeft(r15);
        float r4 = r14.getLineRight(r15);
        float r5 = RangesKt.coerceIn(r1, Math.min(r3, r4), Math.max(r3, r4));
        if (IntSize.equals-impl0(r10, IntSize.Companion.getZero-YbymL2g()) == false) goto L30;
    L33:
        float r16 = r14.getLineTop(r15);
        float r17 = ((r14.getLineBottom(r15) - r16) / 2) + r16;
        long r18 = Float.floatToRawIntBits(r5);
        long r19 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r17)) & 4294967295L) | (r18 << 32));
        LayoutCoordinates r110 = r9.getTextLayoutNodeCoordinates();
        if (r110 == null) goto L42;
        if (r110.isAttached() == true) goto L39;
        r110 = null;
    L39:
        if (r110 == null) goto L42;
        r19 = TextLayoutStateKt.m1878coerceIn3MmeM6k(r19, SelectionManagerKt.visibleBounds(r110));
    L42:
        return TextLayoutStateKt.m1880fromTextLayoutToCoreUv8p0NA(r9, r19);
    L30:
        if (Math.abs(r1 - r5) <= (((int) (r10 >> 32)) / 2)) goto L33;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L26:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L21:
        throw new NoWhenBranchMatchedException();
    L22:
        r13 = TextRange.getStart-impl(r2);
        goto L23
    L44:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L12:
        r12 = WhenMappings.$EnumSwitchMapping$0[r11.ordinal()];
    L8:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }
}
