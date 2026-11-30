package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutIdParentData;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÙ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\t\u001a\u00020\n2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\u001c\u001aQ\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2 \u0010$\u001a\u001c\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\b¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000H\u0001¢\u0006\u0004\b'\u0010(\u001a\u001c\u0010)\u001a\u00020**\u00020*2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0005H\u0000\u001a\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0000\u001a\u0012\u00100\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0000\"\u001a\u00101\u001a\u0004\u0018\u000102*\u0002038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u000e\u00106\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020-X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010>\u001a\u00020?X\u0080\u0004¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010A\"\u0016\u0010C\u001a\u00020?X\u0080\u0004¢\u0006\n\n\u0002\u0010B\u001a\u0004\bD\u0010A¨\u0006E"}, d2 = {"CommonDecorationBox", "", "type", "Landroidx/compose/material/TextFieldType;", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "singleLine", "", "enabled", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", OutlinedTextFieldKt.BorderId, "(Landroidx/compose/material/TextFieldType;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Decoration", "contentColor", "Landroidx/compose/ui/graphics/Color;", "typography", "Landroidx/compose/ui/text/TextStyle;", "contentAlpha", "", "content", "Landroidx/compose/runtime/ComposableOpenTarget;", "index", "Decoration-euL9pac", "(JLandroidx/compose/ui/text/TextStyle;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "defaultErrorSemantics", "Landroidx/compose/ui/Modifier;", "defaultErrorMessage", "widthOrZero", "", "placeable", "Landroidx/compose/ui/layout/Placeable;", "heightOrZero", "layoutId", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getLayoutId", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "TextFieldId", "PlaceholderId", "LabelId", "LeadingId", "TrailingId", "AnimationDuration", "PlaceholderAnimationDuration", "PlaceholderAnimationDelayOrDuration", "TextFieldPadding", "Landroidx/compose/ui/unit/Dp;", "getTextFieldPadding", "()F", "F", "HorizontalIconPadding", "getHorizontalIconPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldImplKt {
    public static final int AnimationDuration = 150;
    private static final float HorizontalIconPadding = 0.0f;
    public static final String LabelId = "Label";
    public static final String LeadingId = "Leading";
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;
    public static final String PlaceholderId = "Hint";
    public static final String TextFieldId = "TextField";
    private static final float TextFieldPadding = 0.0f;
    public static final String TrailingId = "Trailing";

    /* JADX INFO: renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function6<Float, Color, Color, Float, Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $border;
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ PaddingValues $contentPadding;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function2<Composer, Integer, Unit> $innerTextField;
        final /* synthetic */ InteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Function2<Composer, Integer, Unit> $label;
        final /* synthetic */ Function2<Composer, Integer, Unit> $leadingIcon;
        final /* synthetic */ Function2<Composer, Integer, Unit> $placeholder;
        final /* synthetic */ Shape $shape;
        final /* synthetic */ boolean $shouldOverrideTextStyleColor;
        final /* synthetic */ boolean $singleLine;
        final /* synthetic */ Function2<Composer, Integer, Unit> $trailingIcon;
        final /* synthetic */ String $transformedText;
        final /* synthetic */ TextFieldType $type;

        /* JADX INFO: renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$WhenMappings */
        /* JADX INFO: compiled from: TextFieldImpl.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                int[] r0 = new int[TextFieldType.values().length];
                r0[TextFieldType.Filled.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[TextFieldType.Outlined.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                $EnumSwitchMapping$0 = r0;
            }
        }

        public static /* synthetic */ Unit $r8$lambda$Wk_o7F9QhexlBSs2Nru7SpeGnJU(float r0, MutableState r1, Size r2) {
            return invoke_RIQooxk$lambda$5$lambda$4(r0, r1, r2);
        }

        AnonymousClass3(Function2<? super Composer, ? super Integer, Unit> r1, Function2<? super Composer, ? super Integer, Unit> r2, String r3, TextFieldColors r4, boolean r5, boolean r6, InteractionSource r7, Function2<? super Composer, ? super Integer, Unit> r8, Function2<? super Composer, ? super Integer, Unit> r9, Shape r10, TextFieldType r11, Function2<? super Composer, ? super Integer, Unit> r12, boolean r13, PaddingValues r14, boolean r15, Function2<? super Composer, ? super Integer, Unit> r16) {
            this.$label = r1;
            this.$placeholder = r2;
            this.$transformedText = r3;
            this.$colors = r4;
            this.$enabled = r5;
            this.$isError = r6;
            this.$interactionSource = r7;
            this.$leadingIcon = r8;
            this.$trailingIcon = r9;
            this.$shape = r10;
            this.$type = r11;
            this.$innerTextField = r12;
            this.$singleLine = r13;
            this.$contentPadding = r14;
            this.$shouldOverrideTextStyleColor = r15;
            this.$border = r16;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r10, Object r11, Object r12, Object r13, Object r14, Object r15) {
            m2575invokeRIQooxk(((Number) r10).floatValue(), ((Color) r11).unbox-impl(), ((Color) r12).unbox-impl(), ((Number) r13).floatValue(), (Composer) r14, ((Number) r15).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-RIQooxk, reason: not valid java name */
        public final void m2575invokeRIQooxk(float r20, long r21, final long r23, final float r25, Composer r26, int r27) {
            final float r7 = r20;
            ComposerKt.sourceInformation(r26, "CN(labelProgress,labelTextStyleColor:c#ui.graphics.Color,labelContentColor:c#ui.graphics.Color,placeholderAlphaProgress)161@6500L53,167@6793L54,173@7111L24:TextFieldImpl.kt#jmzs0o");
            if ((r27 & 6) == 0) goto L5;
            int r2 = r27;
        L11:
            if ((r27 & 48) != 0) goto L17;
            long r3 = r21;
            if (r26.changed(r3) == false) goto L15;
            int r5 = 32;
        L16:
            r2 = r2 | r5;
        L19:
            if ((r27 & 384) != 0) goto L27;
            if (r26.changed(r23) == false) goto L23;
            int r8 = 256;
        L24:
            r2 = r2 | r8;
            goto L27
        L23:
            r8 = 128;
        L27:
            if ((r27 & 3072) == 0) goto L29;
        L33:
            int r13 = r2;
            boolean r14 = false;
            if ((r13 & 9363) == 9362) goto L36;
            boolean r1 = true;
        L38:
            if (r26.shouldExecute(r1, r13 & 1) == true) goto L40;
            r26.skipToGroupEnd();
            return;
        L40:
            if (ComposerKt.isTraceInProgress() == false) goto L42;
            ComposerKt.traceEventStart(33336375, r13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:128)");
        L42:
            final Function2<Composer, Integer, Unit> r6 = this.$label;
            Function2 r4 = null;
            if (r6 != null) goto L45;
            r26.startReplaceGroup(986681709);
            r26.endReplaceGroup();
            int r10 = 54;
        L46:
            Function2 r9 = r4;
            if (this.$placeholder != null) goto L49;
        L53:
            r26.startReplaceGroup(988093542);
            r26.endReplaceGroup();
            Function3 r11 = null;
        L54:
            final long r12 = ((Color) this.$colors.leadingIconColor(this.$enabled, this.$isError, this.$interactionSource, r26, 0).getValue()).unbox-impl();
            final Function2<Composer, Integer, Unit> r15 = this.$leadingIcon;
            if (r15 != null) goto L57;
            r26.startReplaceGroup(988282301);
            r26.endReplaceGroup();
            Function2 r16 = null;
        L58:
            final long r17 = ((Color) this.$colors.trailingIconColor(this.$enabled, this.$isError, this.$interactionSource, r26, 0).getValue()).unbox-impl();
            final Function2<Composer, Integer, Unit> r18 = this.$trailingIcon;
            if (r18 != null) goto L61;
            r26.startReplaceGroup(988575964);
            r26.endReplaceGroup();
            Function2 r19 = null;
        L62:
            Modifier r22 = BackgroundKt.m348backgroundbw27NRU(Modifier.Companion, ((Color) this.$colors.backgroundColor(this.$enabled, r26, 0).getValue()).unbox-impl(), this.$shape);
            int r24 = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
            if (r24 == 1) goto L79;
            if (r24 != 2) goto L77;
            r26.startReplaceGroup(989436742);
            ComposerKt.sourceInformation(r26, "191@7832L38,192@7928L287,209@8638L453,201@8233L1025");
            ComposerKt.sourceInformationMarkerStart(r26, 1971580701, "CC(remember):TextFieldImpl.kt#9igjgp");
            Object r28 = r26.rememberedValue();
            if (r28 != Composer.Companion.getEmpty()) goto L68;
            r28 = SnapshotStateKt.mutableStateOf$default(Size.box-impl(Size.Companion.getZero-NH-jbRc()), null, 2, null);
            r26.updateRememberedValue(r28);
        L68:
            final MutableState r29 = (MutableState) r28;
            ComposerKt.sourceInformationMarkerEnd(r26);
            final PaddingValues r110 = this.$contentPadding;
            final Function2<Composer, Integer, Unit> r30 = this.$border;
            Function2 r31 = ComposableLambdaKt.rememberComposableLambda(-1107746014, true, new TextFieldImplKt$CommonDecorationBox$3$drawBorder$1(r29, r110, r30), r26, r10);
            Function2<Composer, Integer, Unit> r32 = this.$innerTextField;
            boolean r33 = this.$singleLine;
            ComposerKt.sourceInformationMarkerStart(r26, 1971606908, "CC(remember):TextFieldImpl.kt#9igjgp");
            if ((r13 & 14) != 4) goto L71;
            r14 = true;
        L71:
            Object r34 = r26.rememberedValue();
            if (r14 == false) goto L74;
        L75:
            r34 = new TextFieldImplKt$CommonDecorationBox$3$$ExternalSyntheticLambda0(r7, r29);
            r26.updateRememberedValue(r34);
        L76:
            ComposerKt.sourceInformationMarkerEnd(r26);
            OutlinedTextFieldKt.OutlinedTextFieldLayout(r22, r32, r11, r9, r16, r19, r33, r7, (Function1) r34, r31, this.$contentPadding, r26, 805306368 | ((r13 << 21) & 29360128), 0);
            r26.endReplaceGroup();
        L81:
            if (ComposerKt.isTraceInProgress() == false) goto L86;
            ComposerKt.traceEventEnd();
            return;
        L86:
            return;
        L74:
            if (r34 != Composer.Companion.getEmpty()) goto L76;
        L77:
            r26.startReplaceGroup(1971561250);
            r26.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
        L79:
            r26.startReplaceGroup(988856360);
            ComposerKt.sourceInformation(r26, "177@7227L483");
            TextFieldKt.TextFieldLayout(r22, this.$innerTextField, r9, r11, r16, r19, this.$singleLine, r20, this.$contentPadding, r26, (r13 << 21) & 29360128);
            r26.endReplaceGroup();
            goto L81
        L61:
            r26.startReplaceGroup(988575965);
            ComposerKt.sourceInformation(r26, "*170@6973L62");
            Function2 r35 = ComposableLambdaKt.rememberComposableLambda(262889693, true, new TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1(r17, r18), r26, r10);
            r26.endReplaceGroup();
            r19 = r35;
            goto L62
        L57:
            r26.startReplaceGroup(988282302);
            ComposerKt.sourceInformation(r26, "*164@6677L61");
            Function2 r36 = ComposableLambdaKt.rememberComposableLambda(-317090443, true, new TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1(r12, r15), r26, r10);
            r26.endReplaceGroup();
            r16 = r36;
            goto L58
        L49:
            if (this.$transformedText.length() != 0) goto L53;
            if (r25 <= 0.0f) goto L53;
            r26.startReplaceGroup(987666549);
            ComposerKt.sourceInformation(r26, "150@6042L394");
            final TextFieldColors r37 = this.$colors;
            final boolean r38 = this.$enabled;
            final Function2<Composer, Integer, Unit> r39 = this.$placeholder;
            Function3 r40 = (Function3) ComposableLambdaKt.rememberComposableLambda(-426706263, true, new TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1(r25, r37, r38, r39), r26, r10);
            r26.endReplaceGroup();
            r11 = r40;
            goto L54
        L45:
            r26.startReplaceGroup(986681710);
            ComposerKt.sourceInformation(r26, "*130@5046L621");
            final boolean r41 = this.$shouldOverrideTextStyleColor;
            r10 = 54;
            final long r42 = r3;
            Function2<Composer, Integer, Unit> r43 = new TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1(r7, r23, r6, r41, r42);
            r7 = r7;
            r4 = (Function2) ComposableLambdaKt.rememberComposableLambda(723429411, true, r43, r26, 54);
            r26.endReplaceGroup();
            goto L46
        L36:
            r1 = false;
            goto L38
        L29:
            if (r26.changed(r25) == false) goto L31;
            int r44 = 2048;
        L32:
            r2 = r2 | r44;
            goto L33
        L31:
            r44 = 1024;
            goto L32
        L15:
            r5 = 16;
            goto L16
        L17:
            r3 = r21;
            goto L19
        L5:
            if (r26.changed(r7) == false) goto L7;
            int r45 = 4;
        L8:
            r2 = r45 | r27;
            goto L11
        L7:
            r45 = 2;
            goto L8
        }

        private static final Unit invoke_RIQooxk$lambda$5$lambda$4(float r7, MutableState r8, Size r9) {
            float r0 = Float.intBitsToFloat((int) (r9.unbox-impl() >> 32)) * r7;
            float r10 = Float.intBitsToFloat((int) (r9.unbox-impl() & 4294967295L)) * r7;
            if (Float.intBitsToFloat((int) (((Size) r8.getValue()).unbox-impl() >> 32)) == r0) goto L5;
        L7:
            r8.setValue(Size.box-impl(Size.constructor-impl((Float.floatToRawIntBits(r0) << 32) | (((long) Float.floatToRawIntBits(r10)) & 4294967295L))));
        L9:
            return Unit.INSTANCE;
        L5:
            if (Float.intBitsToFloat((int) (((Size) r8.getValue()).unbox-impl() & 4294967295L)) != r10) goto L7;
            goto L7
        }
    }

    public static /* synthetic */ Unit $r8$lambda$3fW1cnsz9PxYabib0nI76skSeqQ(TextFieldType r0, String r1, Function2 r2, VisualTransformation r3, Function2 r4, Function2 r5, Function2 r6, Function2 r7, boolean r8, boolean r9, boolean r10, InteractionSource r11, PaddingValues r12, Shape r13, TextFieldColors r14, Function2 r15, int r16, int r17, Composer r18, int r19) {
        return CommonDecorationBox$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$CPZFxxHu3uLVeOR5CLj8VyACJic(long r0, TextStyle r2, Float r3, Function2 r4, int r5, int r6, Composer r7, int r8) {
        return Decoration_euL9pac$lambda$6(r0, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$hDj0W_7Xd3375mPQ9Q1yB3Ca8Qk(String r0, SemanticsPropertyReceiver r1) {
        return defaultErrorSemantics$lambda$7(r0, r1);
    }

    private static final Unit CommonDecorationBox$lambda$5(TextFieldType r20, String r21, Function2 r22, VisualTransformation r23, Function2 r24, Function2 r25, Function2 r26, Function2 r27, boolean r28, boolean r29, boolean r30, InteractionSource r31, PaddingValues r32, Shape r33, TextFieldColors r34, Function2 r35, int r36, int r37, Composer r38, int r39) {
        CommonDecorationBox(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r38, RecomposeScopeImplKt.updateChangedFlags(r36 | 1), RecomposeScopeImplKt.updateChangedFlags(r37));
        return Unit.INSTANCE;
    }

    private static final Unit Decoration_euL9pac$lambda$6(long r8, TextStyle r10, Float r11, Function2 r12, int r13, int r14, Composer r15, int r16) {
        m2574DecorationeuL9pac(r8, r10, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    public static final void CommonDecorationBox(final TextFieldType r32, final String r33, final Function2<? super Composer, ? super Integer, Unit> r34, final VisualTransformation r35, final Function2<? super Composer, ? super Integer, Unit> r36, final Function2<? super Composer, ? super Integer, Unit> r37, final Function2<? super Composer, ? super Integer, Unit> r38, final Function2<? super Composer, ? super Integer, Unit> r39, final boolean r40, final boolean r41, final boolean r42, final InteractionSource r43, final PaddingValues r44, final Shape r45, final TextFieldColors r46, final Function2<? super Composer, ? super Integer, Unit> r47, Composer r48, final int r49, final int r50) {
        Composer r6 = r48.startRestartGroup(418608794);
        ComposerKt.sourceInformation(r6, "C(CommonDecorationBox)N(type,value,innerTextField,visualTransformation,label,placeholder,leadingIcon,trailingIcon,singleLine,enabled,isError,interactionSource,contentPadding,shape,colors,border)80@3060L121,86@3257L25,106@3942L10,116@4385L10,121@4612L10,127@4852L4436,113@4277L5011:TextFieldImpl.kt#jmzs0o");
        if ((r49 & 6) == 0) goto L5;
        int r7 = r49;
    L11:
        if ((r49 & 48) == 0) goto L13;
    L17:
        int r16 = 256;
        if ((r49 & 384) != 0) goto L24;
        Function2<? super Composer, ? super Integer, Unit> r13 = r34;
        if (r6.changedInstance(r13) == false) goto L22;
        int r18 = 256;
    L23:
        r7 = r7 | r18;
    L25:
        int r19 = 1024;
        if ((r49 & 3072) == 0) goto L28;
    L32:
        int r21 = 16384;
        if ((r49 & 24576) == 0) goto L35;
    L39:
        int r24 = 131072;
        if ((r49 & 196608) != 0) goto L46;
        Function2<? super Composer, ? super Integer, Unit> r14 = r37;
        if (r6.changedInstance(r14) == false) goto L44;
        int r26 = 131072;
    L45:
        r7 = r7 | r26;
    L48:
        if ((r49 & 1572864) != 0) goto L55;
        if (r6.changedInstance(r38) == false) goto L52;
        int r27 = 1048576;
    L53:
        r7 = r7 | r27;
        goto L55
    L52:
        r27 = 524288;
    L55:
        if ((r49 & 12582912) != 0) goto L62;
        if (r6.changedInstance(r39) == false) goto L59;
        int r28 = 8388608;
    L60:
        r7 = r7 | r28;
        goto L62
    L59:
        r28 = 4194304;
    L62:
        if ((r49 & 100663296) != 0) goto L69;
        if (r6.changed(r40) == false) goto L66;
        int r29 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L67:
        r7 = r7 | r29;
        goto L69
    L66:
        r29 = 33554432;
    L69:
        if ((r49 & 805306368) != 0) goto L76;
        if (r6.changed(r41) == false) goto L73;
        int r210 = 536870912;
    L74:
        r7 = r7 | r210;
        goto L76
    L73:
        r210 = 268435456;
    L76:
        if ((r50 & 6) == 0) goto L78;
        int r211 = r50;
    L84:
        if ((r50 & 48) != 0) goto L91;
        if (r6.changed(r43) == false) goto L88;
        int r110 = 32;
    L89:
        r211 = r211 | r110;
        goto L91
    L88:
        r110 = 16;
    L91:
        if ((r50 & 384) != 0) goto L99;
        if (r6.changed(r44) == true) goto L96;
        r16 = 128;
    L96:
        r211 = r211 | r16;
    L99:
        if ((r50 & 3072) != 0) goto L106;
        if (r6.changed(r45) == false) goto L103;
        r19 = 2048;
    L103:
        r211 = r211 | r19;
    L106:
        if ((r50 & 24576) != 0) goto L113;
        if (r6.changed(r46) == true) goto L111;
        r21 = 8192;
    L111:
        r211 = r211 | r21;
    L113:
        if ((r50 & 196608) != 0) goto L120;
        if (r6.changedInstance(r47) == true) goto L118;
        r24 = 65536;
    L118:
        r211 = r211 | r24;
    L120:
        int r0 = r211;
        if ((r7 & 306783379) == 306783378) goto L123;
    L126:
        boolean r1 = true;
    L128:
        if (r6.shouldExecute(r1, r7 & 1) == true) goto L130;
        Composer r111 = r6;
        r111.skipToGroupEnd();
    L186:
        ScopeUpdateScope r2 = r111.endRestartGroup();
        if (r2 == null) goto L190;
        r2.updateScope(new TextFieldImplKt$$ExternalSyntheticLambda1(r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r49, r50));
        return;
    L190:
        return;
    L130:
        if (ComposerKt.isTraceInProgress() == false) goto L132;
        ComposerKt.traceEventStart(418608794, r7, r0, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:78)");
    L132:
        ComposerKt.sourceInformationMarkerStart(r6, -1443853485, "CC(remember):TextFieldImpl.kt#9igjgp");
        if ((r7 & 112) != 32) goto L135;
        boolean r3 = true;
    L137:
        if ((r7 & 7168) != 2048) goto L139;
        boolean r4 = true;
    L140:
        boolean r5 = r3 | r4;
        Object r8 = r6.rememberedValue();
        if (r5 == false) goto L143;
    L144:
        r8 = r35.filter(new AnnotatedString(r33, null, 2, null));
        r6.updateRememberedValue(r8);
    L145:
        ComposerKt.sourceInformationMarkerEnd(r6);
        String r9 = ((TransformedText) r8).getText().getText();
        if (((Boolean) FocusInteractionKt.collectIsFocusedAsState(r43, r6, (r0 >> 3) & 14).getValue()).booleanValue() == false) goto L149;
        InputPhase r10 = InputPhase.Focused;
    L152:
        Function3<InputPhase, Composer, Integer, Color> r11 = new TextFieldImplKt$CommonDecorationBox$labelColor$1(r46, r41, r42, r43);
        Typography r12 = MaterialTheme.INSTANCE.getTypography(r6, 6);
        TextStyle r17 = r12.getSubtitle1();
        TextStyle r15 = r12.getCaption();
        if (Color.equals-impl0(r17.getColor-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == false) goto L157;
        if (Color.equals-impl0(r15.getColor-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == true) goto L157;
    L160:
        boolean r20 = true;
    L162:
        TextFieldTransitionScope r22 = TextFieldTransitionScope.INSTANCE;
        r6.startReplaceGroup(-1443811635);
        ComposerKt.sourceInformation(r6, "");
        long r23 = MaterialTheme.INSTANCE.getTypography(r6, 6).getCaption().getColor-0d7_KjU();
        if (r20 == false) goto L169;
        r6.startReplaceGroup(-887928539);
        ComposerKt.sourceInformation(r6, "*117@4481L22");
        if (r23 != 16) goto L168;
        r23 = ((Color) r11.invoke(r10, r6, 0)).unbox-impl();
    L168:
        r6.endReplaceGroup();
    L170:
        long r25 = r23;
        r6.endReplaceGroup();
        r6.startReplaceGroup(-1443804369);
        ComposerKt.sourceInformation(r6, "");
        long r30 = MaterialTheme.INSTANCE.getTypography(r6, 6).getSubtitle1().getColor-0d7_KjU();
        if (r20 == false) goto L177;
        r6.startReplaceGroup(-1026713946);
        ComposerKt.sourceInformation(r6, "*122@4710L22");
        if (r30 != 16) goto L176;
        r30 = ((Color) r11.invoke(r10, r6, 0)).unbox-impl();
    L176:
        r6.endReplaceGroup();
    L178:
        long r212 = r30;
        r6.endReplaceGroup();
        if (r36 == null) goto L181;
        boolean r31 = true;
    L182:
        boolean r112 = r31;
        r22.m2588TransitionDTcfvLk(r10, r25, r212, r11, r112, (Function6) ComposableLambdaKt.rememberComposableLambda(33336375, true, new AnonymousClass3(r36, r14, r9, r46, r41, r42, r43, r38, r39, r45, r32, r13, r40, r44, r20, r47), r6, 54), r6, 1769472);
        r111 = r6;
        if (ComposerKt.isTraceInProgress() == false) goto L186;
        ComposerKt.traceEventEnd();
        goto L186
    L181:
        r31 = false;
        goto L182
    L177:
        r6.startReplaceGroup(798166043);
        r6.endReplaceGroup();
        goto L178
    L169:
        r6.startReplaceGroup(1218284988);
        r6.endReplaceGroup();
    L157:
        if (Color.equals-impl0(r17.getColor-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == false) goto L159;
    L161:
        r20 = false;
        goto L162
    L159:
        if (Color.equals-impl0(r15.getColor-0d7_KjU(), Color.Companion.getUnspecified-0d7_KjU()) == false) goto L161;
    L149:
        if (r9.length() != 0) goto L151;
        r10 = InputPhase.UnfocusedEmpty;
        goto L152
    L151:
        r10 = InputPhase.UnfocusedNotEmpty;
        goto L152
    L143:
        if (r8 != Composer.Companion.getEmpty()) goto L145;
    L139:
        r4 = false;
        goto L140
    L135:
        r3 = false;
        goto L137
    L123:
        if ((74899 & r0) != 74898) goto L126;
        r1 = false;
        goto L128
    L78:
        if (r6.changed(r42) == false) goto L80;
        int r213 = 4;
    L81:
        r211 = r50 | r213;
        goto L84
    L80:
        r213 = 2;
        goto L81
    L44:
        r26 = 65536;
        goto L45
    L46:
        r14 = r37;
        goto L48
    L35:
        if (r6.changedInstance(r36) == false) goto L37;
        int r113 = 16384;
    L38:
        r7 = r7 | r113;
        goto L39
    L37:
        r113 = 8192;
        goto L38
    L28:
        if (r6.changed(r35) == false) goto L30;
        int r114 = 2048;
    L31:
        r7 = r7 | r114;
        goto L32
    L30:
        r114 = 1024;
        goto L31
    L22:
        r18 = 128;
        goto L23
    L24:
        r13 = r34;
        goto L25
    L13:
        if (r6.changed(r33) == false) goto L15;
        int r115 = 32;
    L16:
        r7 = r7 | r115;
        goto L17
    L15:
        r115 = 16;
        goto L16
    L5:
        if (r6.changed(r32.ordinal()) == false) goto L7;
        int r51 = 4;
    L8:
        r7 = r51 | r49;
        goto L11
    L7:
        r51 = 2;
        goto L8
    }

    /* JADX INFO: renamed from: Decoration-euL9pac, reason: not valid java name */
    public static final void m2574DecorationeuL9pac(final long r12, TextStyle r14, Float r15, final Function2<? super Composer, ? super Integer, Unit> r16, Composer r17, final int r18, final int r19) {
        Composer r1 = r17.startRestartGroup(2064632657);
        ComposerKt.sourceInformation(r1, "C(Decoration)N(contentColor:c#ui.graphics.Color,typography,contentAlpha,content)238@9675L550:TextFieldImpl.kt#jmzs0o");
        if ((r19 & 1) == 0) goto L6;
        int r2 = r18 | 6;
    L13:
        int r3 = r19 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        int r7 = r19 & 4;
        if (r7 == 0) goto L27;
        r2 = r2 | 384;
    L34:
        if ((r19 & 8) == 0) goto L37;
        r2 = r2 | 3072;
    L44:
        if ((r2 & 1171) == 1170) goto L46;
        boolean r9 = true;
    L48:
        if (r1.shouldExecute(r9, r2 & 1) == true) goto L50;
        r1.skipToGroupEnd();
        final TextStyle r4 = r14;
        final Float r5 = r15;
    L68:
        ScopeUpdateScope r8 = r1.endRestartGroup();
        if (r8 == null) goto L72;
        r8.updateScope(new TextFieldImplKt$$ExternalSyntheticLambda2(r12, r4, r5, r16, r18, r19));
        return;
    L72:
        return;
    L50:
        if (r3 == 0) goto L52;
        TextStyle r6 = null;
    L53:
        if (r7 == 0) goto L55;
        final Float r10 = null;
    L57:
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventStart(2064632657, r2, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:236)");
    L59:
        Function2 r0 = ComposableLambdaKt.rememberComposableLambda(-650790565, true, new TextFieldImplKt$Decoration$colorAndEmphasis$1(r12, r10, r16), r1, 54);
        if (r6 == null) goto L62;
        r1.startReplaceGroup(-162878945);
        ComposerKt.sourceInformation(r1, "253@10254L46");
        TextKt.ProvideTextStyle(r6, r0, r1, ((r2 >> 3) & 14) | 48);
    L63:
        r1.endReplaceGroup();
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventEnd();
    L66:
        r4 = r6;
        r5 = r10;
        goto L68
    L62:
        r1.startReplaceGroup(-162877309);
        ComposerKt.sourceInformation(r1, "253@10306L18");
        r0.invoke(r1, 6);
        goto L63
    L55:
        r10 = r15;
        goto L57
    L52:
        r6 = r14;
        goto L53
    L46:
        r9 = false;
        goto L48
    L37:
        if ((r18 & 3072) != 0) goto L44;
        if (r1.changedInstance(r16) == false) goto L41;
        int r11 = 2048;
    L42:
        r2 = r2 | r11;
        goto L44
    L41:
        r11 = 1024;
        goto L42
    L27:
        if ((r18 & 384) != 0) goto L34;
        if (r1.changed(r15) == false) goto L31;
        int r13 = 256;
    L32:
        r2 = r2 | r13;
        goto L34
    L31:
        r13 = 128;
        goto L32
    L17:
        if ((r18 & 48) != 0) goto L23;
        if (r1.changed(r14) == false) goto L21;
        int r20 = 32;
    L22:
        r2 = r2 | r20;
        goto L23
    L21:
        r20 = 16;
        goto L22
    L6:
        if ((r18 & 6) == 0) goto L8;
        r2 = r18;
        goto L13
    L8:
        if (r1.changed(r12) == false) goto L10;
        int r21 = 4;
    L11:
        r2 = r21 | r18;
        goto L13
    L10:
        r21 = 2;
        goto L11
    }

    public static final Modifier defaultErrorSemantics(Modifier r2, boolean r3, final String r4) {
        if (r3 == true) goto L4;
        return r2;
    L4:
        return SemanticsModifierKt.semantics$default(r2, false, new TextFieldImplKt$$ExternalSyntheticLambda0(r4), 1, null);
    }

    private static final Unit defaultErrorSemantics$lambda$7(String r0, SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.error(r1, r0);
        return Unit.INSTANCE;
    }

    public static final int widthOrZero(Placeable r0) {
        if (r0 != null) goto L4;
        return 0;
    L4:
        return r0.getWidth();
    }

    public static final int heightOrZero(Placeable r0) {
        if (r0 != null) goto L4;
        return 0;
    L4:
        return r0.getHeight();
    }

    public static final Object getLayoutId(IntrinsicMeasurable r2) {
        Object r3 = r2.getParentData();
        if ((r3 instanceof LayoutIdParentData) == false) goto L5;
        LayoutIdParentData r4 = (LayoutIdParentData) r3;
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.getLayoutId();
    L5:
        r4 = null;
        goto L6
    }

    public static final float getTextFieldPadding() {
        return TextFieldPadding;
    }

    public static final float getHorizontalIconPadding() {
        return HorizontalIconPadding;
    }

    static {
        TextFieldPadding = Dp.constructor-impl(16);
        HorizontalIconPadding = Dp.constructor-impl(12);
    }
}
