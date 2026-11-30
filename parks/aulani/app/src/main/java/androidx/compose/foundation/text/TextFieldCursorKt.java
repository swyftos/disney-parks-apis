package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldCursor.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"cursor", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "enabled", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldCursorKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldCursor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ Brush $cursorBrush;
        final /* synthetic */ OffsetMapping $offsetMapping;
        final /* synthetic */ LegacyTextFieldState $state;
        final /* synthetic */ TextFieldValue $value;

        /* JADX INFO: renamed from: $r8$lambda$wNcNIeXhSLKH5-vLfSUekzmg5LQ, reason: not valid java name */
        public static /* synthetic */ Unit m1607$r8$lambda$wNcNIeXhSLKH5vLfSUekzmg5LQ(CursorAnimationState r0, OffsetMapping r1, TextFieldValue r2, LegacyTextFieldState r3, Brush r4, ContentDrawScope r5) {
            return invoke$lambda$4$lambda$3(r0, r1, r2, r3, r4, r5);
        }

        AnonymousClass1(Brush r1, LegacyTextFieldState r2, TextFieldValue r3, OffsetMapping r4) {
            this.$cursorBrush = r1;
            this.$state = r2;
            this.$value = r3;
            this.$offsetMapping = r4;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            return invoke((Modifier) r1, (Composer) r2, ((Number) r3).intValue());
        }

        public final Modifier invoke(Modifier r12, Composer r13, int r14) {
            r13.startReplaceGroup(-84507373);
            ComposerKt.sourceInformation(r13, "C46@1735L7,47@1777L63,54@2290L7:TextFieldCursor.kt#423gt5");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(-84507373, r14, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
        L5:
            CompositionLocal r15 = CompositionLocalsKt.getLocalCursorBlinkEnabled();
            ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r16 = r13.consume(r15);
            ComposerKt.sourceInformationMarkerEnd(r13);
            boolean r17 = ((Boolean) r16).booleanValue();
            ComposerKt.sourceInformationMarkerStart(r13, 392796434, "CC(remember):TextFieldCursor.kt#9igjgp");
            boolean r2 = r13.changed(r17);
            Object r4 = r13.rememberedValue();
            if (r2 == false) goto L8;
        L9:
            r4 = new CursorAnimationState(r17);
            r13.updateRememberedValue(r4);
        L10:
            final CursorAnimationState r6 = (CursorAnimationState) r4;
            ComposerKt.sourceInformationMarkerEnd(r13);
            SolidColor r18 = this.$cursorBrush;
            if ((r18 instanceof SolidColor) == true) goto L13;
        L15:
            boolean r19 = true;
        L16:
            CompositionLocal r3 = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r0 = r13.consume(r3);
            ComposerKt.sourceInformationMarkerEnd(r13);
            if (((WindowInfo) r0).isWindowFocused() == true) goto L19;
        L34:
            r13.startReplaceGroup(-705473241);
            r13.endReplaceGroup();
            Modifier r11 = Modifier.Companion;
        L36:
            if (ComposerKt.isTraceInProgress() == false) goto L38;
            ComposerKt.traceEventEnd();
        L38:
            r13.endReplaceGroup();
            return r11;
        L19:
            if (this.$state.getHasFocus() == false) goto L34;
            if (TextRange.getCollapsed-impl(this.$value.getSelection-d9O1mEE()) == false) goto L34;
            if (r19 == false) goto L34;
            r13.startReplaceGroup(-707487962);
            ComposerKt.sourceInformation(r13, "58@2517L81,58@2462L136,61@2631L1888");
            AnnotatedString r110 = this.$value.getAnnotatedString();
            TextRange r1 = TextRange.box-impl(this.$value.getSelection-d9O1mEE());
            ComposerKt.sourceInformationMarkerStart(r13, 392820132, "CC(remember):TextFieldCursor.kt#9igjgp");
            boolean r5 = r13.changedInstance(r6);
            TextFieldCursorKt$cursor$1$1$1 r7 = r13.rememberedValue();
            if (r5 == false) goto L26;
        L27:
            r7 = new TextFieldCursorKt$cursor$1$1$1(r6, null);
            r13.updateRememberedValue(r7);
        L28:
            ComposerKt.sourceInformationMarkerEnd(r13);
            EffectsKt.LaunchedEffect(r110, r1, (Function2) r7, r13, 0);
            ComposerKt.sourceInformationMarkerStart(r13, 392825587, "CC(remember):TextFieldCursor.kt#9igjgp");
            boolean r111 = (((r13.changedInstance(r6) | r13.changedInstance(this.$offsetMapping)) | r13.changed(this.$value)) | r13.changedInstance(this.$state)) | r13.changed(this.$cursorBrush);
            final OffsetMapping r8 = this.$offsetMapping;
            final TextFieldValue r9 = this.$value;
            final LegacyTextFieldState r10 = this.$state;
            final Brush r112 = this.$cursorBrush;
            Object r113 = r13.rememberedValue();
            if (r111 == false) goto L31;
        L32:
            Function1 r20 = new TextFieldCursorKt$cursor$1$$ExternalSyntheticLambda0(r6, r8, r9, r10, r112);
            r13.updateRememberedValue(r20);
            r113 = r20;
        L33:
            ComposerKt.sourceInformationMarkerEnd(r13);
            r11 = DrawModifierKt.drawWithContent(r12, (Function1) r113);
            r13.endReplaceGroup();
            goto L36
        L31:
            if (r113 != Composer.Companion.getEmpty()) goto L33;
        L26:
            if (r7 != Composer.Companion.getEmpty()) goto L28;
        L13:
            if (r18.getValue-0d7_KjU() != 16) goto L15;
            r19 = false;
            goto L16
        L8:
            if (r4 != Composer.Companion.getEmpty()) goto L10;
            goto L9
        }

        private static final Unit invoke$lambda$4$lambda$3(CursorAnimationState r16, OffsetMapping r17, TextFieldValue r18, LegacyTextFieldState r19, Brush r20, ContentDrawScope r21) {
            r21.drawContent();
            float r9 = r16.getCursorAlpha();
            if (r9 == 0.0f) goto L18;
            int r2 = r17.originalToTransformed(TextRange.getStart-impl(r18.getSelection-d9O1mEE()));
            TextLayoutResultProxy r3 = r19.getLayoutResult();
            if (r3 == null) goto L11;
            TextLayoutResult r4 = r3.getValue();
            if (r4 == null) goto L11;
            Rect r5 = r4.getCursorRect(r2);
            if (r5 == null) goto L11;
        L12:
            float r6 = RangesKt.coerceAtLeast((float) Math.floor(r21.toPx-0680j_4(TextFieldCursor_androidKt.getDefaultCursorThickness())), 1.0f);
            float r7 = r6 / 2;
            float r1 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(r5.getLeft() + r7, Float.intBitsToFloat((int) (r21.getSize-NH-jbRc() >> 32)) - r7), r7);
            if ((((int) r6) % 2) != 1) goto L15;
            float r8 = ((float) Math.floor(r1)) + 0.5f;
        L16:
            float r10 = r5.getTop();
            long r11 = Float.floatToRawIntBits(r8);
            long r12 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r10)) & 4294967295L) | (r11 << 32));
            float r13 = r5.getBottom();
            long r14 = Float.floatToRawIntBits(r8);
            DrawScope r0 = (DrawScope) r21;
            DrawScope.drawLine-1RTmtNc$default(r0, r20, r12, Offset.constructor-impl((((long) Float.floatToRawIntBits(r13)) & 4294967295L) | (r14 << 32)), r6, 0, null, r9, null, 0, 432, null);
            goto L18
        L15:
            r8 = (float) Math.rint(r1);
        L11:
            r5 = new Rect(0.0f, 0.0f, 0.0f, 0.0f);
        L18:
            return Unit.INSTANCE;
        }
    }

    public static final Modifier cursor(Modifier r0, LegacyTextFieldState r1, TextFieldValue r2, OffsetMapping r3, Brush r4, boolean r5) {
        if (r5 == true) goto L4;
        return r0;
    L4:
        return ComposedModifierKt.composed$default(r0, null, new AnonymousClass1(r4, r1, r2, r3), 1, null);
    }
}
