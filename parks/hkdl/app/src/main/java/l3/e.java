package l3;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import g3.TextLayoutResult;
import g3.x2;
import g3.y2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\u001ak\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\f*\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "Ll3/t0;", "textFieldValue", "Ll3/i0;", "offsetMapping", "Lg3/u2;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Le2/g;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", "b", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ll3/t0;Ll3/i0;Lg3/u2;Landroid/graphics/Matrix;Le2/g;Le2/g;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", "d", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILl3/i0;Lg3/u2;Le2/g;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILl3/i0;Lg3/u2;Le2/g;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "x", "y", "c", "(Le2/g;FF)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCursorAnchorInfoBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/ui/text/input/CursorAnchorInfoBuilder_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,237:1\n54#2:238\n85#3:239\n*S KotlinDebug\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/ui/text/input/CursorAnchorInfoBuilder_androidKt\n*L\n119#1:238\n119#1:239\n*E\n"})
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, int i6, int i7, i0 i0Var, TextLayoutResult textLayoutResult, e2.g gVar) {
        ?? r6;
        int iB = i0Var.b(i6);
        int iB2 = i0Var.b(i7);
        float[] fArr = new float[(iB2 - iB) * 4];
        textLayoutResult.getMultiParagraph().c(y2.b(iB, iB2), fArr, 0);
        for (int i8 = i6; i8 < i7; i8++) {
            int iB3 = i0Var.b(i8);
            int i9 = (iB3 - iB) * 4;
            e2.g gVar2 = new e2.g(fArr[i9], fArr[i9 + 1], fArr[i9 + 2], fArr[i9 + 3]);
            boolean zR = gVar.r(gVar2);
            if (!c(gVar, gVar2.getLeft(), gVar2.getTop()) || !c(gVar, gVar2.getRight(), gVar2.getBottom())) {
                r6 = zR;
                r6 = (zR ? 1 : 0) | 2;
            }
            r6 = zR;
            if (textLayoutResult.c(iB3) == r3.i.Rtl) {
                r6 = (r6 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i8, gVar2.getLeft(), gVar2.getTop(), gVar2.getRight(), gVar2.getBottom(), r6 == true ? 1 : 0);
        }
        return builder;
    }

    @Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this function in foundation is used by the legacy BasicTextField.")
    public static final CursorAnchorInfo b(CursorAnchorInfo.Builder builder, TextFieldValue textFieldValue, i0 i0Var, TextLayoutResult textLayoutResult, Matrix matrix, e2.g gVar, e2.g gVar2, boolean z6, boolean z7, boolean z8, boolean z9) {
        builder.reset();
        builder.setMatrix(matrix);
        int iL = x2.l(textFieldValue.getSelection());
        builder.setSelectionRange(iL, x2.k(textFieldValue.getSelection()));
        if (z6) {
            d(builder, iL, i0Var, textLayoutResult, gVar);
        }
        if (z7) {
            x2 composition = textFieldValue.getComposition();
            int iL2 = composition != null ? x2.l(composition.getPackedValue()) : -1;
            x2 composition2 = textFieldValue.getComposition();
            int iK = composition2 != null ? x2.k(composition2.getPackedValue()) : -1;
            if (iL2 >= 0 && iL2 < iK) {
                builder.setComposingText(iL2, textFieldValue.m().subSequence(iL2, iK));
                a(builder, iL2, iK, i0Var, textLayoutResult, gVar);
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 && z8) {
            c.a(builder, gVar2);
        }
        if (i6 >= 34 && z9) {
            d.a(builder, textLayoutResult, gVar);
        }
        return builder.build();
    }

    private static final boolean c(e2.g gVar, float f6, float f7) {
        float left = gVar.getLeft();
        if (f6 > gVar.getRight() || left > f6) {
            return false;
        }
        return f7 <= gVar.getBottom() && gVar.getTop() <= f7;
    }

    private static final CursorAnchorInfo.Builder d(CursorAnchorInfo.Builder builder, int i6, i0 i0Var, TextLayoutResult textLayoutResult, e2.g gVar) {
        if (i6 < 0) {
            return builder;
        }
        int iB = i0Var.b(i6);
        e2.g gVarE = textLayoutResult.e(iB);
        float fCoerceIn = RangesKt.coerceIn(gVarE.getLeft(), 0.0f, (int) (textLayoutResult.getSize() >> 32));
        boolean zC = c(gVar, fCoerceIn, gVarE.getTop());
        boolean zC2 = c(gVar, fCoerceIn, gVarE.getBottom());
        boolean z6 = textLayoutResult.c(iB) == r3.i.Rtl;
        int i7 = (zC || zC2) ? 1 : 0;
        if (!zC || !zC2) {
            i7 |= 2;
        }
        if (z6) {
            i7 |= 4;
        }
        builder.setInsertionMarkerLocation(fCoerceIn, gVarE.getTop(), gVarE.getBottom(), gVarE.getBottom(), i7);
        return builder;
    }
}
