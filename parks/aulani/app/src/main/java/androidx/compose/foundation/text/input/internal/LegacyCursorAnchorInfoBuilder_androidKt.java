package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\u001ad\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0000\u001a,\u0010\u0013\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a4\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u001c\u0010\u0019\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¨\u0006\u001d"}, d2 = {"build", "Landroid/view/inputmethod/CursorAnchorInfo;", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "matrix", "Landroid/graphics/Matrix;", "innerTextFieldBounds", "Landroidx/compose/ui/geometry/Rect;", "decorationBoxBounds", "includeInsertionMarker", "", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "setInsertionMarker", "selectionStart", "", "addCharacterBounds", "startOffset", "endOffset", "containsInclusive", "x", "", "y", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LegacyCursorAnchorInfoBuilder_androidKt {
    public static /* synthetic */ CursorAnchorInfo build$default(CursorAnchorInfo.Builder r1, TextFieldValue r2, OffsetMapping r3, TextLayoutResult r4, Matrix r5, Rect r6, Rect r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12, Object r13) {
        if ((r12 & 64) == 0) goto L6;
        r8 = true;
    L6:
        if ((r12 & 128) == 0) goto L9;
        r9 = true;
    L9:
        if ((r12 & 256) == 0) goto L12;
        r10 = true;
    L12:
        if ((r12 & 512) == 0) goto L15;
        r11 = true;
    L15:
        return build(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static final CursorAnchorInfo build(CursorAnchorInfo.Builder r6, TextFieldValue r7, OffsetMapping r8, TextLayoutResult r9, Matrix r10, Rect r11, Rect r12, boolean r13, boolean r14, boolean r15, boolean r16) {
        r6.reset();
        r6.setMatrix(r10);
        int r17 = TextRange.getMin-impl(r7.getSelection-d9O1mEE());
        r6.setSelectionRange(r17, TextRange.getMax-impl(r7.getSelection-d9O1mEE()));
        if (r13 == false) goto L5;
        setInsertionMarker(r6, r17, r8, r9, r11);
    L5:
        if (r14 == false) goto L18;
        TextRange r18 = r7.getComposition-MzsxiRA();
        int r19 = -1;
        if (r18 == null) goto L9;
        int r1 = TextRange.getMin-impl(r18.unbox-impl());
    L10:
        TextRange r110 = r7.getComposition-MzsxiRA();
        if (r110 == null) goto L13;
        r19 = TextRange.getMax-impl(r110.unbox-impl());
    L13:
        int r2 = r19;
        if (r1 < 0) goto L18;
        if (r1 >= r2) goto L18;
        r6.setComposingText(r1, r7.getText().subSequence(r1, r2));
        addCharacterBounds(r6, r1, r2, r8, r9, r11);
        goto L18
    L9:
        r1 = -1;
    L18:
        if (Build.VERSION.SDK_INT < 33) goto L22;
        if (r15 == false) goto L22;
        CursorAnchorInfoApi33Helper.setEditorBoundsInfo(r6, r12);
    L22:
        if (Build.VERSION.SDK_INT < 34) goto L26;
        if (r16 == false) goto L26;
        CursorAnchorInfoApi34Helper.addVisibleLineBounds(r6, r9, r11);
    L26:
        return r6.build();
    }

    private static final CursorAnchorInfo.Builder setInsertionMarker(CursorAnchorInfo.Builder r9, int r10, OffsetMapping r11, TextLayoutResult r12, Rect r13) {
        if (r10 >= 0) goto L4;
        return r9;
    L4:
        int r14 = r11.originalToTransformed(r10);
        Rect r15 = r12.getCursorRect(r14);
        float r4 = RangesKt.coerceIn(r15.getLeft(), 0.0f, (int) (r12.getSize-YbymL2g() >> 32));
        boolean r0 = containsInclusive(r13, r4, r15.getTop());
        boolean r16 = containsInclusive(r13, r4, r15.getBottom());
        int r1 = 1;
        if (r12.getBidiRunDirection(r14) != ResolvedTextDirection.Rtl) goto L7;
        boolean r17 = true;
    L8:
        if (r0 == true) goto L12;
        if (r16 == true) goto L12;
        r1 = 0;
    L12:
        if (r0 == false) goto L14;
        if (r16 == false) goto L14;
    L15:
        if (r17 == false) goto L17;
        r1 = r1 | 4;
    L17:
        r9.setInsertionMarkerLocation(r4, r15.getTop(), r15.getBottom(), r15.getBottom(), r1);
        return r9;
    L14:
        r1 = r1 | 2;
        goto L15
    L7:
        r17 = false;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static final CursorAnchorInfo.Builder addCharacterBounds(CursorAnchorInfo.Builder r17, int r18, int r19, OffsetMapping r20, TextLayoutResult r21, Rect r22) {
        int r4 = r20.originalToTransformed(r18);
        int r5 = r20.originalToTransformed(r19);
        float[] r6 = new float[(r5 - r4) * 4];
        r21.getMultiParagraph().fillBoundingBoxes-8ffj60Q(TextRangeKt.TextRange(r4, r5), r6, 0);
        int r11 = r18;
    L3:
        if (r11 >= r19) goto L13;
        int r2 = r20.originalToTransformed(r11);
        int r7 = (r2 - r4) * 4;
        Rect r8 = new Rect(r6[r7], r6[r7 + 1], r6[r7 + 2], r6[r7 + 3]);
        boolean r9 = r22.overlaps(r8);
        if (containsInclusive(r22, r8.getLeft(), r8.getTop()) == false) goto L8;
        ?? r10 = r9;
        if (containsInclusive(r22, r8.getRight(), r8.getBottom()) == false) goto L8;
    L10:
        if (r21.getBidiRunDirection(r2) != ResolvedTextDirection.Rtl) goto L12;
        r10 = (r10 == true ? 1 : 0) | 4;
    L12:
        r17.addCharacterBounds(r11, r8.getLeft(), r8.getTop(), r8.getRight(), r8.getBottom(), r10 == true ? 1 : 0);
        r11 = r11 + 1;
    L8:
        r10 = (r9 ? 1 : 0) | 2;
        goto L10
    L13:
        return r17;
    }

    public static final boolean containsInclusive(Rect r2, float r3, float r4) {
        float r0 = r2.getLeft();
        if (r3 <= r2.getRight()) goto L5;
        return false;
    L5:
        if (r0 > r3) goto L14;
        float r5 = r2.getTop();
        if (r4 <= r2.getBottom()) goto L9;
        return false;
    L9:
        if (r5 > r4) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }
}
