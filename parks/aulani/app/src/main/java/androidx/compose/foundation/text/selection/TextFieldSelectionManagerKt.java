package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.IntSize;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\u0014\u0010\t\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"TextFieldSelectionHandle", "", "isStartHandle", "", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "(ZLandroidx/compose/ui/text/style/ResolvedTextDirection;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "isSelectionHandleInVisibleBound", "calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-O0kMr_c", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;J)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldSelectionManagerKt {

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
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

    public static /* synthetic */ Unit $r8$lambda$gxw0hlJRMZsag8BGNiseRYaPYtI(boolean r0, ResolvedTextDirection r1, TextFieldSelectionManager r2, int r3, Composer r4, int r5) {
        return TextFieldSelectionHandle$lambda$3(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit TextFieldSelectionHandle$lambda$3(boolean r0, ResolvedTextDirection r1, TextFieldSelectionManager r2, int r3, Composer r4, int r5) {
        TextFieldSelectionHandle(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    public static final void TextFieldSelectionHandle(final boolean r12, final ResolvedTextDirection r13, final TextFieldSelectionManager r14, Composer r15, final int r16) {
        Composer r8 = r15.startRestartGroup(-1344558920);
        ComposerKt.sourceInformation(r8, "C(TextFieldSelectionHandle)N(isStartHandle,direction,manager)1250@52762L78,1253@52888L44,1259@53191L51,1252@52846L403:TextFieldSelectionManager.kt#eksfi3");
        if ((r16 & 6) == 0) goto L5;
        int r2 = r16;
    L11:
        if ((r16 & 48) != 0) goto L18;
        if (r8.changed(((Enum) r13).ordinal()) == false) goto L15;
        int r4 = 32;
    L16:
        r2 = r2 | r4;
        goto L18
    L15:
        r4 = 16;
    L18:
        if ((r16 & 384) == 0) goto L20;
    L24:
        boolean r6 = false;
        if ((r2 & 147) == 146) goto L27;
        boolean r5 = true;
    L29:
        if (r8.shouldExecute(r5, r2 & 1) == true) goto L31;
        r8.skipToGroupEnd();
    L59:
        ScopeUpdateScope r0 = r8.endRestartGroup();
        if (r0 == null) goto L63;
        r0.updateScope(new TextFieldSelectionManagerKt$$ExternalSyntheticLambda0(r12, r13, r14, r16));
        return;
    L63:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(-1344558920, r2, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1249)");
    L33:
        ComposerKt.sourceInformationMarkerStart(r8, 664039814, "CC(remember):TextFieldSelectionManager.kt#9igjgp");
        int r1 = r2 & 14;
        if (r1 != 4) goto L36;
        boolean r7 = true;
    L37:
        boolean r9 = r7 | r8.changed(r14);
        Object r10 = r8.rememberedValue();
        if (r9 == false) goto L40;
    L41:
        r10 = r14.handleDragObserver$foundation_release(r12);
        r8.updateRememberedValue(r10);
    L42:
        final TextDragObserver r11 = (TextDragObserver) r10;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 664043812, "CC(remember):TextFieldSelectionManager.kt#9igjgp");
        boolean r17 = r8.changedInstance(r14);
        if (r1 != 4) goto L45;
        r6 = true;
    L45:
        boolean r3 = r17 | r6;
        OffsetProvider r18 = r8.rememberedValue();
        if (r3 == false) goto L48;
    L49:
        r18 = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1(r14, r12);
        r8.updateRememberedValue(r18);
    L50:
        OffsetProvider r19 = (OffsetProvider) r18;
        ComposerKt.sourceInformationMarkerEnd(r8);
        boolean r20 = TextRange.getReversed-impl(r14.getValue$foundation_release().getSelection-d9O1mEE());
        float r21 = r14.getHandleLineHeight$foundation_release(r12);
        Modifier r22 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r8, 664053515, "CC(remember):TextFieldSelectionManager.kt#9igjgp");
        boolean r23 = r8.changedInstance(r11);
        PointerInputEventHandler r24 = r8.rememberedValue();
        if (r23 == false) goto L53;
    L54:
        r24 = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1(r11);
        r8.updateRememberedValue(r24);
    L55:
        ComposerKt.sourceInformationMarkerEnd(r8);
        AndroidSelectionHandles_androidKt.m2032SelectionHandlewLIcFTc(r19, r12, r13, r20, 0, r21, SuspendingPointerInputFilterKt.pointerInput(r22, r11, (PointerInputEventHandler) r24), r8, (r2 << 3) & PointerIconCompat.TYPE_TEXT, 16);
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventEnd();
        goto L59
    L53:
        if (r24 != Composer.Companion.getEmpty()) goto L55;
    L48:
        if (r18 != Composer.Companion.getEmpty()) goto L50;
    L40:
        if (r10 != Composer.Companion.getEmpty()) goto L42;
    L36:
        r7 = false;
        goto L37
    L27:
        r5 = false;
        goto L29
    L20:
        if (r8.changedInstance(r14) == false) goto L22;
        int r25 = 256;
    L23:
        r2 = r2 | r25;
        goto L24
    L22:
        r25 = 128;
        goto L23
    L5:
        if (r8.changed(r12) == false) goto L7;
        int r26 = 4;
    L8:
        r2 = r26 | r16;
        goto L11
    L7:
        r26 = 2;
        goto L8
    }

    public static final boolean isSelectionHandleInVisibleBound(TextFieldSelectionManager r1, boolean r2) {
        LegacyTextFieldState r0 = r1.getState$foundation_release();
        if (r0 == null) goto L10;
        LayoutCoordinates r3 = r0.getLayoutCoordinates();
        if (r3 == null) goto L12;
        Rect r4 = SelectionManagerKt.visibleBounds(r3);
        if (r4 != null) goto L9;
        return false;
    L9:
        return SelectionManagerKt.m2106containsInclusiveUv8p0NA(r4, r1.m2138getHandlePositiontuRUvjQ$foundation_release(r2));
    L12:
        return false;
    L10:
        return false;
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m2147calculateSelectionMagnifierCenterAndroidO0kMr_c(TextFieldSelectionManager r7, long r8) {
        Offset r0 = r7.m2136getCurrentDragPosition_m7T9E();
        if (r0 == null) goto L52;
        long r1 = r0.unbox-impl();
        CharSequence r2 = r7.getTransformedText$foundation_release();
        if (r2 == null) goto L50;
        if (r2.length() == 0) goto L50;
        Handle r3 = r7.getDraggingHandle();
        if (r3 != null) goto L12;
        int r4 = -1;
    L13:
        if (r4 == (-1)) goto L48;
        if (r4 == 1) goto L22;
        if (r4 == 2) goto L22;
        if (r4 != 3) goto L21;
        int r5 = TextRange.getEnd-impl(r7.getValue$foundation_release().getSelection-d9O1mEE());
    L23:
        LegacyTextFieldState r6 = r7.getState$foundation_release();
        if (r6 == null) goto L46;
        TextLayoutResultProxy r9 = r6.getLayoutResult();
        if (r9 == null) goto L46;
        LegacyTextFieldState r10 = r7.getState$foundation_release();
        if (r10 == null) goto L44;
        TextDelegate r11 = r10.getTextDelegate();
        if (r11 == null) goto L44;
        AnnotatedString r12 = r11.getText();
        if (r12 == null) goto L44;
        int r13 = RangesKt.coerceIn(r7.getOffsetMapping$foundation_release().originalToTransformed(r5), 0, r12.length());
        float r14 = Float.intBitsToFloat((int) (r9.m1646translateDecorationToInnerCoordinatesMKHz9U$foundation_release(r1) >> 32));
        TextLayoutResult r15 = r9.getValue();
        int r16 = r15.getLineForOffset(r13);
        float r17 = r15.getLineLeft(r16);
        float r18 = r15.getLineRight(r16);
        float r19 = RangesKt.coerceIn(r14, Math.min(r17, r18), Math.max(r17, r18));
        if (IntSize.equals-impl0(r8, IntSize.Companion.getZero-YbymL2g()) == false) goto L38;
    L41:
        float r20 = r15.getLineTop(r16);
        float r21 = ((r15.getLineBottom(r16) - r20) / 2) + r20;
        return Offset.constructor-impl((Float.floatToRawIntBits(r19) << 32) | (Float.floatToRawIntBits(r21) & 4294967295L));
    L38:
        if (Math.abs(r14 - r19) <= (((int) (r8 >> 32)) / 2)) goto L41;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L44:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L46:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L21:
        throw new NoWhenBranchMatchedException();
    L22:
        r5 = TextRange.getStart-impl(r7.getValue$foundation_release().getSelection-d9O1mEE());
        goto L23
    L48:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L12:
        r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
    L50:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L52:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }
}
