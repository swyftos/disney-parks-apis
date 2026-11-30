package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004²\u0006\n\u0010\u0005\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"textFieldMinSize", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "foundation_release", "typeface", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldSizeKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldSize.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ TextStyle $style;

        public static /* synthetic */ Unit $r8$lambda$lgc2__HL5DUKMimuL6DEL14SPM4(Placeable r0, Placeable.PlacementScope r1) {
            return invoke$lambda$6$lambda$5$lambda$4(r0, r1);
        }

        public static /* synthetic */ MeasureResult $r8$lambda$qGQeCW1UA1Hf6Vf43ycx7gSoats(TextFieldSize r0, MeasureScope r1, Measurable r2, Constraints r3) {
            return invoke$lambda$6$lambda$5(r0, r1, r2, r3);
        }

        AnonymousClass1(TextStyle r1) {
            this.$style = r1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            return invoke((Modifier) r1, (Composer) r2, ((Number) r3).intValue());
        }

        public final Modifier invoke(Modifier r8, Composer r9, int r10) {
            r9.startReplaceGroup(1582736677);
            ComposerKt.sourceInformation(r9, "C37@1534L7,38@1595L7,39@1650L7,41@1683L76,43@1788L341,52@2154L101,58@2373L488:TextFieldSize.kt#423gt5");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(1582736677, r10, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
        L5:
            CompositionLocal r11 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r12 = r9.consume(r11);
            ComposerKt.sourceInformationMarkerEnd(r9);
            Density r3 = (Density) r12;
            CompositionLocal r13 = CompositionLocalsKt.getLocalFontFamilyResolver();
            ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r14 = r9.consume(r13);
            ComposerKt.sourceInformationMarkerEnd(r9);
            FontFamily.Resolver r4 = (FontFamily.Resolver) r14;
            CompositionLocal r15 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r16 = r9.consume(r15);
            ComposerKt.sourceInformationMarkerEnd(r9);
            LayoutDirection r2 = (LayoutDirection) r16;
            ComposerKt.sourceInformationMarkerStart(r9, 591529713, "CC(remember):TextFieldSize.kt#9igjgp");
            boolean r17 = r9.changed(this.$style) | r9.changed(((Enum) r2).ordinal());
            TextStyle r0 = this.$style;
            Object r1 = r9.rememberedValue();
            if (r17 == false) goto L8;
        L9:
            r1 = TextStyleKt.resolveDefaults(r0, r2);
            r9.updateRememberedValue(r1);
        L10:
            TextStyle r18 = (TextStyle) r1;
            ComposerKt.sourceInformationMarkerEnd(r9);
            ComposerKt.sourceInformationMarkerStart(r9, 591533338, "CC(remember):TextFieldSize.kt#9igjgp");
            boolean r5 = r9.changed(r4) | r9.changed(r18);
            Object r6 = r9.rememberedValue();
            if (r5 == false) goto L13;
        L14:
            FontFamily r7 = r18.getFontFamily();
            FontWeight r19 = r18.getFontWeight();
            if (r19 != null) goto L17;
            r19 = FontWeight.Companion.getNormal();
        L17:
            FontStyle r20 = r18.getFontStyle-4Lr2A7w();
            if (r20 == null) goto L20;
            int r21 = r20.unbox-impl();
        L21:
            FontSynthesis r22 = r18.getFontSynthesis-ZQGJjVo();
            if (r22 == null) goto L24;
            int r23 = r22.unbox-impl();
        L25:
            r6 = r4.resolve-DPcqOEQ(r7, r19, r21, r23);
            r9.updateRememberedValue(r6);
        L26:
            State r24 = (State) r6;
            ComposerKt.sourceInformationMarkerEnd(r9);
            ComposerKt.sourceInformationMarkerStart(r9, 591544810, "CC(remember):TextFieldSize.kt#9igjgp");
            TextStyle r25 = this.$style;
            Object r26 = r9.rememberedValue();
            if (r26 != Composer.Companion.getEmpty()) goto L29;
            TextFieldSize r27 = new TextFieldSize(r2, r3, r4, r25, invoke$lambda$2(r24));
            r9.updateRememberedValue(r27);
            r26 = r27;
        L29:
            final TextFieldSize r28 = (TextFieldSize) r26;
            ComposerKt.sourceInformationMarkerEnd(r9);
            r28.update(r2, r3, r4, r18, invoke$lambda$2(r24));
            Modifier r29 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart(r9, 591552205, "CC(remember):TextFieldSize.kt#9igjgp");
            boolean r30 = r9.changedInstance(r28);
            Object r110 = r9.rememberedValue();
            if (r30 == false) goto L32;
        L33:
            r110 = new TextFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1(r28);
            r9.updateRememberedValue(r110);
        L34:
            ComposerKt.sourceInformationMarkerEnd(r9);
            Modifier r31 = LayoutModifierKt.layout(r29, (Function3) r110);
            if (ComposerKt.isTraceInProgress() == false) goto L37;
            ComposerKt.traceEventEnd();
        L37:
            r9.endReplaceGroup();
            return r31;
        L32:
            if (r110 != Composer.Companion.getEmpty()) goto L34;
        L24:
            r23 = FontSynthesis.Companion.getAll-GVVA2EU();
            goto L25
        L20:
            r21 = FontStyle.Companion.getNormal-_-LCdwA();
            goto L21
        L13:
            if (r6 != Composer.Companion.getEmpty()) goto L26;
        L8:
            if (r1 != Composer.Companion.getEmpty()) goto L10;
            goto L9
        }

        private static final MeasureResult invoke$lambda$6$lambda$5(TextFieldSize r10, MeasureScope r11, Measurable r12, Constraints r13) {
            long r0 = r10.m1639getMinSizeYbymL2g();
            final Placeable r14 = r12.measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r13.unbox-impl(), RangesKt.coerceIn((int) (r0 >> 32), Constraints.getMinWidth-impl(r13.unbox-impl()), Constraints.getMaxWidth-impl(r13.unbox-impl())), 0, RangesKt.coerceIn((int) (r0 & 4294967295L), Constraints.getMinHeight-impl(r13.unbox-impl()), Constraints.getMaxHeight-impl(r13.unbox-impl())), 0, 10, null));
            return MeasureScope.layout$default(r11, r14.getWidth(), r14.getHeight(), null, new TextFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda0(r14), 4, null);
        }

        private static final Unit invoke$lambda$6$lambda$5$lambda$4(Placeable r7, Placeable.PlacementScope r8) {
            Placeable.PlacementScope.placeRelative$default(r8, r7, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        private static final Object invoke$lambda$2(State<? extends Object> r0) {
            return r0.getValue();
        }
    }

    public static final Modifier textFieldMinSize(Modifier r2, TextStyle r3) {
        return ComposedModifierKt.composed$default(r2, null, new AnonymousClass1(r3), 1, null);
    }
}
