package androidx.compose.material;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0019\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u0005¢\u0006\u0004\b$\u0010%JM\u0010&\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u0005H\u0007¢\u0006\u0004\b+\u0010,J5\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u0005¢\u0006\u0004\b3\u00104J5\u00105\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u0005¢\u0006\u0004\b6\u00104J5\u00107\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u0005¢\u0006\u0004\b8\u00104Já\u0001\u00109\u001a\u00020!2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020;2\b\b\u0002\u0010?\u001a\u00020;2\b\b\u0002\u0010@\u001a\u00020;2\b\b\u0002\u0010A\u001a\u00020;2\b\b\u0002\u0010B\u001a\u00020;2\b\b\u0002\u0010C\u001a\u00020;2\b\b\u0002\u0010D\u001a\u00020;2\b\b\u0002\u0010E\u001a\u00020;2\b\b\u0002\u0010F\u001a\u00020;2\b\b\u0002\u0010G\u001a\u00020;2\b\b\u0002\u0010H\u001a\u00020;2\b\b\u0002\u0010I\u001a\u00020;2\b\b\u0002\u0010J\u001a\u00020;2\b\b\u0002\u0010K\u001a\u00020;2\b\b\u0002\u0010L\u001a\u00020;2\b\b\u0002\u0010M\u001a\u00020;2\b\b\u0002\u0010N\u001a\u00020;2\b\b\u0002\u0010O\u001a\u00020;H\u0007¢\u0006\u0004\bP\u0010QJá\u0001\u0010R\u001a\u00020!2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020;2\b\b\u0002\u0010?\u001a\u00020;2\b\b\u0002\u0010S\u001a\u00020;2\b\b\u0002\u0010T\u001a\u00020;2\b\b\u0002\u0010U\u001a\u00020;2\b\b\u0002\u0010V\u001a\u00020;2\b\b\u0002\u0010D\u001a\u00020;2\b\b\u0002\u0010E\u001a\u00020;2\b\b\u0002\u0010F\u001a\u00020;2\b\b\u0002\u0010G\u001a\u00020;2\b\b\u0002\u0010H\u001a\u00020;2\b\b\u0002\u0010I\u001a\u00020;2\b\b\u0002\u0010J\u001a\u00020;2\b\b\u0002\u0010K\u001a\u00020;2\b\b\u0002\u0010L\u001a\u00020;2\b\b\u0002\u0010M\u001a\u00020;2\b\b\u0002\u0010N\u001a\u00020;2\b\b\u0002\u0010O\u001a\u00020;H\u0007¢\u0006\u0004\bW\u0010QJÌ\u0001\u0010X\u001a\u00020'2\u0006\u0010Y\u001a\u00020Z2\u0011\u0010[\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u001c2\u0006\u0010_\u001a\u00020`2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0015\b\u0002\u0010a\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010b\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010c\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010d\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\b\b\u0002\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010e\u001a\u00020.H\u0007¢\u0006\u0002\u0010fJá\u0001\u0010g\u001a\u00020'2\u0006\u0010Y\u001a\u00020Z2\u0011\u0010[\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u001c2\u0006\u0010_\u001a\u00020`2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0015\b\u0002\u0010a\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010b\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010c\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010d\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\b\b\u0002\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010e\u001a\u00020.2\u0013\b\u0002\u0010h\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]H\u0007¢\u0006\u0002\u0010iJÂ\u0001\u0010X\u001a\u00020'2\u0006\u0010Y\u001a\u00020Z2\u0011\u0010[\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u001c2\u0006\u0010_\u001a\u00020`2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0015\b\u0002\u0010a\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010b\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010c\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010d\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010e\u001a\u00020.H\u0007¢\u0006\u0002\u0010jJ×\u0001\u0010g\u001a\u00020'2\u0006\u0010Y\u001a\u00020Z2\u0011\u0010[\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u001c2\u0006\u0010_\u001a\u00020`2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0015\b\u0002\u0010a\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010b\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010c\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\u0015\b\u0002\u0010d\u001a\u000f\u0012\u0004\u0012\u00020'\u0018\u00010\\¢\u0006\u0002\b]2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010e\u001a\u00020.2\u0013\b\u0002\u0010h\u001a\r\u0012\u0004\u0012\u00020'0\\¢\u0006\u0002\b]H\u0007¢\u0006\u0002\u0010kR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u000e\u0010\u0017\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Landroidx/compose/material/TextFieldDefaults;", "", "<init>", "()V", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "getMinHeight-D9Ej5fM", "()F", "F", "MinWidth", "getMinWidth-D9Ej5fM", "IconOpacity", "", "TextFieldShape", "Landroidx/compose/ui/graphics/Shape;", "getTextFieldShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "OutlinedTextFieldShape", "getOutlinedTextFieldShape", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "FocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "BackgroundOpacity", "UnfocusedIndicatorLineOpacity", "indicatorLine", "Landroidx/compose/ui/Modifier;", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material/TextFieldColors;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "indicatorLine-gv0btCI", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "BorderBox", "", "shape", "focusedBorderThickness", "unfocusedBorderThickness", "BorderBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "textFieldWithLabelPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "start", "end", "top", "bottom", "textFieldWithLabelPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "textFieldWithoutLabelPadding", "textFieldWithoutLabelPadding-a9UjIt4", "outlinedTextFieldPadding", "outlinedTextFieldPadding-a9UjIt4", "textFieldColors", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "backgroundColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "textFieldColors-dx8h9Zs", "(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Landroidx/compose/material/TextFieldColors;", "outlinedTextFieldColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "outlinedTextFieldColors-dx8h9Zs", "TextFieldDecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "contentPadding", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "OutlinedTextFieldDecorationBox", OutlinedTextFieldKt.BorderId, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextFieldDefaults {
    public static final int $stable = 0;
    public static final float BackgroundOpacity = 0.12f;
    private static final float FocusedBorderThickness = 0.0f;
    public static final TextFieldDefaults INSTANCE = null;
    public static final float IconOpacity = 0.54f;
    private static final float MinHeight = 0.0f;
    private static final float MinWidth = 0.0f;
    private static final float UnfocusedBorderThickness = 0.0f;
    public static final float UnfocusedIndicatorLineOpacity = 0.42f;

    public static /* synthetic */ Unit $r8$lambda$06BFqdOe5ZpqNnL9CQsc_UUuq7o(TextFieldDefaults r0, String r1, Function2 r2, boolean r3, boolean r4, VisualTransformation r5, InteractionSource r6, boolean r7, Function2 r8, Function2 r9, Function2 r10, Function2 r11, TextFieldColors r12, PaddingValues r13, Function2 r14, int r15, int r16, int r17, Composer r18, int r19) {
        return OutlinedTextFieldDecorationBox$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$8NP5eeAgGx1KAmTUrXcnIBP5O8I(TextFieldDefaults r0, String r1, Function2 r2, boolean r3, boolean r4, VisualTransformation r5, InteractionSource r6, boolean r7, Function2 r8, Function2 r9, Function2 r10, Function2 r11, TextFieldColors r12, PaddingValues r13, int r14, int r15, int r16, Composer r17, int r18) {
        return TextFieldDecorationBox$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    /* JADX INFO: renamed from: $r8$lambda$CSbR50a4UfA-HHjizZ7KiiC5D1s, reason: not valid java name */
    public static /* synthetic */ Unit m2556$r8$lambda$CSbR50a4UfAHHjizZ7KiiC5D1s(TextFieldDefaults r0, String r1, Function2 r2, boolean r3, boolean r4, VisualTransformation r5, InteractionSource r6, boolean r7, Function2 r8, Function2 r9, Function2 r10, Function2 r11, Shape r12, TextFieldColors r13, PaddingValues r14, Function2 r15, int r16, int r17, int r18, Composer r19, int r20) {
        return OutlinedTextFieldDecorationBox$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public static /* synthetic */ Unit $r8$lambda$Npr1PPlS0xRYF0XAm_4nCVnItZQ(TextFieldDefaults r0, String r1, Function2 r2, boolean r3, boolean r4, VisualTransformation r5, InteractionSource r6, boolean r7, Function2 r8, Function2 r9, Function2 r10, Function2 r11, Shape r12, TextFieldColors r13, PaddingValues r14, int r15, int r16, int r17, Composer r18, int r19) {
        return TextFieldDecorationBox$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$U_KZH0ATsYWAIeFIqxPlD8fV_TQ(TextFieldDefaults r0, boolean r1, boolean r2, InteractionSource r3, TextFieldColors r4, Shape r5, float r6, float r7, int r8, int r9, Composer r10, int r11) {
        return BorderBox_nbWgWpA$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit BorderBox_nbWgWpA$lambda$1(TextFieldDefaults r12, boolean r13, boolean r14, InteractionSource r15, TextFieldColors r16, Shape r17, float r18, float r19, int r20, int r21, Composer r22, int r23) {
        r12.m2561BorderBoxnbWgWpA(r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextFieldDecorationBox$lambda$3(TextFieldDefaults r21, String r22, Function2 r23, boolean r24, boolean r25, VisualTransformation r26, InteractionSource r27, boolean r28, Function2 r29, Function2 r30, Function2 r31, Function2 r32, Shape r33, TextFieldColors r34, PaddingValues r35, Function2 r36, int r37, int r38, int r39, Composer r40, int r41) {
        r21.OutlinedTextFieldDecorationBox(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r40, RecomposeScopeImplKt.updateChangedFlags(r37 | 1), RecomposeScopeImplKt.updateChangedFlags(r38), r39);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextFieldDecorationBox$lambda$5(TextFieldDefaults r20, String r21, Function2 r22, boolean r23, boolean r24, VisualTransformation r25, InteractionSource r26, boolean r27, Function2 r28, Function2 r29, Function2 r30, Function2 r31, TextFieldColors r32, PaddingValues r33, Function2 r34, int r35, int r36, int r37, Composer r38, int r39) {
        r20.OutlinedTextFieldDecorationBox(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldDecorationBox$lambda$2(TextFieldDefaults r20, String r21, Function2 r22, boolean r23, boolean r24, VisualTransformation r25, InteractionSource r26, boolean r27, Function2 r28, Function2 r29, Function2 r30, Function2 r31, Shape r32, TextFieldColors r33, PaddingValues r34, int r35, int r36, int r37, Composer r38, int r39) {
        r20.TextFieldDecorationBox(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldDecorationBox$lambda$4(TextFieldDefaults r19, String r20, Function2 r21, boolean r22, boolean r23, VisualTransformation r24, InteractionSource r25, boolean r26, Function2 r27, Function2 r28, Function2 r29, Function2 r30, TextFieldColors r31, PaddingValues r32, int r33, int r34, int r35, Composer r36, int r37) {
        r19.TextFieldDecorationBox(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r36, RecomposeScopeImplKt.updateChangedFlags(r33 | 1), RecomposeScopeImplKt.updateChangedFlags(r34), r35);
        return Unit.INSTANCE;
    }

    private TextFieldDefaults() {
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2563getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m2564getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    public final Shape getTextFieldShape(Composer r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r8, -1117199624, "C(<get-TextFieldShape>)221@8326L6:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1117199624, r9, -1, "androidx.compose.material.TextFieldDefaults.<get-TextFieldShape> (TextFieldDefaults.kt:221)");
    L5:
        CornerBasedShape r7 = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(r8, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r7;
    }

    public final Shape getOutlinedTextFieldShape(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, 1899109048, "C(<get-OutlinedTextFieldShape>)228@8634L6:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1899109048, r4, -1, "androidx.compose.material.TextFieldDefaults.<get-OutlinedTextFieldShape> (TextFieldDefaults.kt:228)");
    L5:
        CornerBasedShape r2 = MaterialTheme.INSTANCE.getShapes(r3, 6).getSmall();
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r2;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2565getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2562getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2557indicatorLinegv0btCI$default(TextFieldDefaults r8, Modifier r9, boolean r10, boolean r11, InteractionSource r12, TextFieldColors r13, float r14, float r15, int r16, Object r17) {
        if ((r16 & 16) == 0) goto L5;
        r14 = FocusedBorderThickness;
    L5:
        float r6 = r14;
        if ((r16 & 32) == 0) goto L8;
        float r7 = UnfocusedBorderThickness;
    L10:
        return r8.m2566indicatorLinegv0btCI(r9, r10, r11, r12, r13, r6, r7);
    L8:
        r7 = r15;
        goto L10
    }

    /* JADX INFO: renamed from: BorderBox-nbWgWpA, reason: not valid java name */
    public final void m2561BorderBoxnbWgWpA(final boolean r20, final boolean r21, final InteractionSource r22, final TextFieldColors r23, Shape r24, float r25, float r26, Composer r27, final int r28, final int r29) {
        Composer r2 = r27.startRestartGroup(943754022);
        ComposerKt.sourceInformation(r2, "C(BorderBox)N(enabled,isError,interactionSource,colors,shape,focusedBorderThickness:c#ui.unit.Dp,unfocusedBorderThickness:c#ui.unit.Dp)326@12897L333,334@13239L47:TextFieldDefaults.kt#jmzs0o");
        if ((r29 & 1) == 0) goto L5;
        int r3 = r28 | 6;
        boolean r11 = r20;
    L14:
        if ((r29 & 2) == 0) goto L16;
        r3 = r3 | 48;
        boolean r12 = r21;
    L24:
        if ((r29 & 4) == 0) goto L26;
        r3 = r3 | 384;
        InteractionSource r13 = r22;
    L34:
        if ((r29 & 8) == 0) goto L36;
        r3 = r3 | 3072;
        TextFieldColors r5 = r23;
    L44:
        if ((r28 & 24576) == 0) goto L46;
        Shape r4 = r24;
    L55:
        if ((196608 & r28) == 0) goto L57;
        float r6 = r25;
    L66:
        if ((1572864 & r28) == 0) goto L68;
        float r7 = r26;
    L77:
        if ((r29 & 128) == 0) goto L80;
        r3 = r3 | 12582912;
    L87:
        if ((4793491 & r3) == 4793490) goto L89;
        boolean r8 = true;
    L91:
        if (r2.shouldExecute(r8, r3 & 1) == false) goto L123;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "321@12700L22");
        if ((r28 & 1) == 0) goto L107;
        if (r2.getDefaultsInvalid() == true) goto L107;
        r2.skipToGroupEnd();
        if ((r29 & 16) == 0) goto L101;
        r3 = r3 & (-57345);
    L101:
        if ((r29 & 32) == 0) goto L104;
        r3 = r3 & (-458753);
    L104:
        if ((r29 & 64) != 0) goto L115;
    L116:
        float r15 = r6;
        float r16 = r7;
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L119;
        ComposerKt.traceEventStart(943754022, r3, -1, "androidx.compose.material.TextFieldDefaults.BorderBox (TextFieldDefaults.kt:324)");
    L119:
        int r0 = r3 & 8190;
        int r9 = r3 >> 3;
        BoxKt.Box(BorderKt.border(Modifier.Companion, (BorderStroke) TextFieldDefaultsKt.m2572access$animateBorderStrokeAsStateNuRrP5Q(r11, r12, r13, r5, r15, r16, r2, (r0 | (57344 & r9)) | (r9 & 458752)).getValue(), r4), r2, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L122;
        ComposerKt.traceEventEnd();
    L122:
        final float r10 = r15;
        final float r14 = r16;
    L124:
        final Shape r17 = r4;
        ScopeUpdateScope r18 = r2.endRestartGroup();
        if (r18 == null) goto L128;
        r18.updateScope(new TextFieldDefaults$$ExternalSyntheticLambda4(this, r20, r21, r22, r23, r17, r10, r14, r28, r29));
        return;
    L128:
        return;
    L115:
        r3 = r3 & (-3670017);
    L107:
        if ((r29 & 16) == 0) goto L110;
        r4 = getOutlinedTextFieldShape(r2, (r3 >> 21) & 14);
        r3 = r3 & (-57345);
    L110:
        if ((r29 & 32) == 0) goto L113;
        r6 = FocusedBorderThickness;
        r3 = r3 & (-458753);
    L113:
        if ((r29 & 64) == 0) goto L116;
        r7 = UnfocusedBorderThickness;
        goto L115
    L123:
        r2.skipToGroupEnd();
        r14 = r7;
        r10 = r6;
        goto L124
    L89:
        r8 = false;
        goto L91
    L80:
        if ((r28 & 12582912) != 0) goto L87;
        if (r2.changed(this) == false) goto L84;
        int r19 = 8388608;
    L85:
        r3 = r3 | r19;
        goto L87
    L84:
        r19 = 4194304;
        goto L85
    L68:
        if ((r29 & 64) != 0) goto L72;
        r7 = r26;
        if (r2.changed(r7) == false) goto L73;
        int r30 = 1048576;
    L74:
        r3 = r3 | r30;
    L73:
        r30 = 524288;
        goto L74
    L72:
        r7 = r26;
        goto L73
    L57:
        if ((r29 & 32) != 0) goto L61;
        r6 = r25;
        if (r2.changed(r6) == false) goto L62;
        int r31 = 131072;
    L63:
        r3 = r3 | r31;
    L62:
        r31 = 65536;
        goto L63
    L61:
        r6 = r25;
        goto L62
    L46:
        if ((r29 & 16) != 0) goto L50;
        r4 = r24;
        if (r2.changed(r4) == false) goto L51;
        int r32 = 16384;
    L52:
        r3 = r3 | r32;
    L51:
        r32 = 8192;
        goto L52
    L50:
        r4 = r24;
        goto L51
    L36:
        r5 = r23;
        if ((r28 & 3072) != 0) goto L44;
        if (r2.changed(r5) == false) goto L41;
        int r33 = 2048;
    L42:
        r3 = r3 | r33;
        goto L44
    L41:
        r33 = 1024;
        goto L42
    L26:
        r13 = r22;
        if ((r28 & 384) != 0) goto L34;
        if (r2.changed(r13) == false) goto L31;
        int r34 = 256;
    L32:
        r3 = r3 | r34;
        goto L34
    L31:
        r34 = 128;
        goto L32
    L16:
        r12 = r21;
        if ((r28 & 48) != 0) goto L24;
        if (r2.changed(r12) == false) goto L21;
        int r35 = 32;
    L22:
        r3 = r3 | r35;
        goto L24
    L21:
        r35 = 16;
        goto L22
    L5:
        r11 = r20;
        if ((r28 & 6) == 0) goto L8;
        r3 = r28;
        goto L14
    L8:
        if (r2.changed(r11) == false) goto L10;
        int r36 = 4;
    L11:
        r3 = r36 | r28;
        goto L14
    L10:
        r36 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2559textFieldWithLabelPaddinga9UjIt4$default(TextFieldDefaults r0, float r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = TextFieldImplKt.getTextFieldPadding();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = TextFieldImplKt.getTextFieldPadding();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = TextFieldKt.getFirstBaselineOffset();
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = TextFieldKt.getTextFieldBottomPadding();
    L15:
        return r0.m2570textFieldWithLabelPaddinga9UjIt4(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2570textFieldWithLabelPaddinga9UjIt4(float r1, float r2, float r3, float r4) {
        return PaddingKt.m1020PaddingValuesa9UjIt4(r1, r3, r2, r4);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2560textFieldWithoutLabelPaddinga9UjIt4$default(TextFieldDefaults r0, float r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = TextFieldImplKt.getTextFieldPadding();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = TextFieldImplKt.getTextFieldPadding();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = TextFieldImplKt.getTextFieldPadding();
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = TextFieldImplKt.getTextFieldPadding();
    L15:
        return r0.m2571textFieldWithoutLabelPaddinga9UjIt4(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2571textFieldWithoutLabelPaddinga9UjIt4(float r1, float r2, float r3, float r4) {
        return PaddingKt.m1020PaddingValuesa9UjIt4(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2558outlinedTextFieldPaddinga9UjIt4$default(TextFieldDefaults r0, float r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = TextFieldImplKt.getTextFieldPadding();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = TextFieldImplKt.getTextFieldPadding();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = TextFieldImplKt.getTextFieldPadding();
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = TextFieldImplKt.getTextFieldPadding();
    L15:
        return r0.m2568outlinedTextFieldPaddinga9UjIt4(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2568outlinedTextFieldPaddinga9UjIt4(float r1, float r2, float r3, float r4) {
        return PaddingKt.m1020PaddingValuesa9UjIt4(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: textFieldColors-dx8h9Zs, reason: not valid java name */
    public final TextFieldColors m2569textFieldColorsdx8h9Zs(long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, Composer r95, int r96, int r97, int r98, int r99) {
        ComposerKt.sourceInformationMarkerStart(r95, 231892599, "C(textFieldColors)N(textColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,focusedIndicatorColor:c#ui.graphics.Color,unfocusedIndicatorColor:c#ui.graphics.Color,disabledIndicatorColor:c#ui.graphics.Color,errorIndicatorColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,trailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,placeholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color)374@14935L7,374@14966L7,375@15039L8,376@15097L6,377@15190L6,378@15254L6,379@15321L6,379@15362L4,381@15436L6,382@15588L8,383@15650L6,384@15712L6,385@15841L8,387@15958L6,388@16089L8,389@16154L6,390@16217L6,390@16258L4,391@16316L6,391@16351L6,392@16434L8,393@16492L6,394@16554L6,394@16589L6,395@16675L8:TextFieldDefaults.kt#jmzs0o");
        if ((r99 & 1) == 0) goto L5;
        CompositionLocal r2 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r95, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r95.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r95);
        long r6 = ((Color) r3).unbox-impl();
        CompositionLocal r4 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r95, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r95.consume(r4);
        ComposerKt.sourceInformationMarkerEnd(r95);
        long r7 = Color.copy-wmQWz5c$default(r6, ((Number) r5).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L7:
        if ((r99 & 2) == 0) goto L9;
        long r9 = Color.copy-wmQWz5c$default(r7, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r99 & 4) == 0) goto L13;
        long r35 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r99 & 8) == 0) goto L17;
        long r11 = MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU();
    L19:
        if ((r99 & 16) == 0) goto L21;
        long r13 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L23:
        if ((r99 & 32) == 0) goto L25;
        long r15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r99 & 64) == 0) goto L29;
        long r17 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, null);
    L31:
        if ((r99 & 128) == 0) goto L33;
        long r52 = r17;
        long r19 = r52;
        long r21 = Color.copy-wmQWz5c$default(r52, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L35:
        if ((r99 & 256) == 0) goto L37;
        long r18 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L39:
        if ((r99 & 512) == 0) goto L41;
        long r23 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L43:
        if ((r99 & 1024) == 0) goto L45;
        long r54 = r23;
        long r24 = Color.copy-wmQWz5c$default(r54, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r25 = r54;
    L47:
        if ((r99 & 2048) == 0) goto L49;
        long r27 = r25;
    L51:
        if ((r99 & 4096) == 0) goto L53;
        long r29 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L55:
        if ((r99 & 8192) == 0) goto L57;
        long r56 = r29;
        long r210 = Color.copy-wmQWz5c$default(r56, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r31 = r56;
    L59:
        if ((r99 & 16384) == 0) goto L61;
        long r33 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L63:
        if ((32768 & r99) == 0) goto L65;
        long r37 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L67:
        if ((65536 & r99) == 0) goto L69;
        long r39 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L71:
        if ((131072 & r99) == 0) goto L73;
        long r58 = r39;
        long r310 = Color.copy-wmQWz5c$default(r58, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r41 = r58;
    L75:
        if ((262144 & r99) == 0) goto L77;
        long r43 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L79:
        if ((524288 & r99) == 0) goto L81;
        long r45 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L83:
        if ((r99 & 1048576) == 0) goto L85;
        long r510 = r45;
        long r47 = Color.copy-wmQWz5c$default(r510, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L87:
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventStart(231892599, r96, r97, "androidx.compose.material.TextFieldDefaults.textFieldColors (TextFieldDefaults.kt:397)");
    L89:
        DefaultTextFieldColors r8 = new DefaultTextFieldColors(r7, r9, r11, r13, r15, r19, r18, r21, r25, r24, r27, r31, r210, r33, r35, r37, r41, r310, r43, r45, r47, null);
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventEnd();
    L92:
        ComposerKt.sourceInformationMarkerEnd(r95);
        return r8;
    L85:
        r47 = r93;
        goto L87
    L81:
        r45 = r91;
        goto L83
    L77:
        r43 = r89;
        goto L79
    L73:
        r41 = r39;
        r310 = r87;
        goto L75
    L69:
        r39 = r85;
        goto L71
    L65:
        r37 = r83;
        goto L67
    L61:
        r33 = r81;
        goto L63
    L57:
        r31 = r29;
        r210 = r79;
        goto L59
    L53:
        r29 = r77;
        goto L55
    L49:
        r27 = r75;
        goto L51
    L45:
        r25 = r23;
        r24 = r73;
        goto L47
    L41:
        r23 = r71;
        goto L43
    L37:
        r18 = r69;
        goto L39
    L33:
        r19 = r17;
        r21 = r67;
        goto L35
    L29:
        r17 = r65;
        goto L31
    L25:
        r15 = r63;
        goto L27
    L21:
        r13 = r61;
        goto L23
    L17:
        r11 = r59;
        goto L19
    L13:
        r35 = r57;
        goto L15
    L9:
        r9 = r55;
        goto L11
    L5:
        r7 = r53;
        goto L7
    }

    /* JADX INFO: renamed from: outlinedTextFieldColors-dx8h9Zs, reason: not valid java name */
    public final TextFieldColors m2567outlinedTextFieldColorsdx8h9Zs(long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, Composer r95, int r96, int r97, int r98, int r99) {
        ComposerKt.sourceInformationMarkerStart(r95, 1762667317, "C(outlinedTextFieldColors)N(textColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,focusedBorderColor:c#ui.graphics.Color,unfocusedBorderColor:c#ui.graphics.Color,disabledBorderColor:c#ui.graphics.Color,errorBorderColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,trailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,placeholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color)428@18205L7,428@18236L7,429@18309L8,431@18415L6,432@18479L6,433@18543L6,433@18584L4,435@18655L6,435@18698L8,436@18793L8,437@18852L6,438@18914L6,439@19043L8,441@19160L6,442@19291L8,443@19356L6,444@19419L6,444@19460L4,445@19518L6,445@19553L6,446@19636L8,447@19694L6,448@19756L6,448@19791L6,449@19877L8:TextFieldDefaults.kt#jmzs0o");
        if ((r99 & 1) == 0) goto L5;
        CompositionLocal r2 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r95, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r95.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r95);
        long r6 = ((Color) r3).unbox-impl();
        CompositionLocal r4 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r95, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r95.consume(r4);
        ComposerKt.sourceInformationMarkerEnd(r95);
        long r7 = Color.copy-wmQWz5c$default(r6, ((Number) r5).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L7:
        if ((r99 & 2) == 0) goto L9;
        long r9 = Color.copy-wmQWz5c$default(r7, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r99 & 4) == 0) goto L13;
        long r35 = Color.Companion.getTransparent-0d7_KjU();
    L15:
        if ((r99 & 8) == 0) goto L17;
        long r11 = MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU();
    L19:
        if ((r99 & 16) == 0) goto L21;
        long r13 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L23:
        if ((r99 & 32) == 0) goto L25;
        long r15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r99 & 64) == 0) goto L29;
        long r17 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L31:
        if ((r99 & 128) == 0) goto L33;
        long r52 = r17;
        long r19 = r52;
        long r21 = Color.copy-wmQWz5c$default(r52, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L35:
        if ((r99 & 256) == 0) goto L37;
        long r18 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L39:
        if ((r99 & 512) == 0) goto L41;
        long r23 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L43:
        if ((r99 & 1024) == 0) goto L45;
        long r54 = r23;
        long r24 = Color.copy-wmQWz5c$default(r54, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r25 = r54;
    L47:
        if ((r99 & 2048) == 0) goto L49;
        long r27 = r25;
    L51:
        if ((r99 & 4096) == 0) goto L53;
        long r29 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L55:
        if ((r99 & 8192) == 0) goto L57;
        long r56 = r29;
        long r210 = Color.copy-wmQWz5c$default(r56, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r31 = r56;
    L59:
        if ((r99 & 16384) == 0) goto L61;
        long r33 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L63:
        if ((32768 & r99) == 0) goto L65;
        long r37 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L67:
        if ((65536 & r99) == 0) goto L69;
        long r39 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L71:
        if ((131072 & r99) == 0) goto L73;
        long r58 = r39;
        long r310 = Color.copy-wmQWz5c$default(r58, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r41 = r58;
    L75:
        if ((262144 & r99) == 0) goto L77;
        long r43 = MaterialTheme.INSTANCE.getColors(r95, 6).m2271getError0d7_KjU();
    L79:
        if ((524288 & r99) == 0) goto L81;
        long r45 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r95, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L83:
        if ((r99 & 1048576) == 0) goto L85;
        long r510 = r45;
        long r47 = Color.copy-wmQWz5c$default(r510, ContentAlpha.INSTANCE.getDisabled(r95, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L87:
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventStart(1762667317, r96, r97, "androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors (TextFieldDefaults.kt:451)");
    L89:
        DefaultTextFieldColors r8 = new DefaultTextFieldColors(r7, r9, r11, r13, r15, r19, r18, r21, r25, r24, r27, r31, r210, r33, r35, r37, r41, r310, r43, r45, r47, null);
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventEnd();
    L92:
        ComposerKt.sourceInformationMarkerEnd(r95);
        return r8;
    L85:
        r47 = r93;
        goto L87
    L81:
        r45 = r91;
        goto L83
    L77:
        r43 = r89;
        goto L79
    L73:
        r41 = r39;
        r310 = r87;
        goto L75
    L69:
        r39 = r85;
        goto L71
    L65:
        r37 = r83;
        goto L67
    L61:
        r33 = r81;
        goto L63
    L57:
        r31 = r29;
        r210 = r79;
        goto L59
    L53:
        r29 = r77;
        goto L55
    L49:
        r27 = r75;
        goto L51
    L45:
        r25 = r23;
        r24 = r73;
        goto L47
    L41:
        r23 = r71;
        goto L43
    L37:
        r18 = r69;
        goto L39
    L33:
        r19 = r17;
        r21 = r67;
        goto L35
    L29:
        r17 = r65;
        goto L31
    L25:
        r15 = r63;
        goto L27
    L21:
        r13 = r61;
        goto L23
    L17:
        r11 = r59;
        goto L19
    L13:
        r35 = r57;
        goto L15
    L9:
        r9 = r55;
        goto L11
    L5:
        r7 = r53;
        goto L7
    }

    public final void TextFieldDecorationBox(final String r62, final Function2<? super Composer, ? super Integer, Unit> r63, final boolean r64, final boolean r65, final VisualTransformation r66, final InteractionSource r67, boolean r68, Function2<? super Composer, ? super Integer, Unit> r69, Function2<? super Composer, ? super Integer, Unit> r70, Function2<? super Composer, ? super Integer, Unit> r71, Function2<? super Composer, ? super Integer, Unit> r72, Shape r73, TextFieldColors r74, PaddingValues r75, Composer r76, final int r77, final int r78, int r79) {
        int r3 = r79;
        Composer r5 = r76.startRestartGroup(2088762355);
        ComposerKt.sourceInformation(r5, "C(TextFieldDecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,shape,colors,contentPadding)548@25578L624:TextFieldDefaults.kt#jmzs0o");
        if ((r3 & 1) == 0) goto L6;
        int r9 = r77 | 6;
    L14:
        if ((r3 & 2) == 0) goto L17;
        r9 = r9 | 48;
    L25:
        if ((r3 & 4) == 0) goto L28;
        r9 = r9 | 384;
    L35:
        int r17 = 1024;
        if ((r3 & 8) == 0) goto L39;
        r9 = r9 | 3072;
    L46:
        int r20 = 16384;
        if ((r3 & 16) == 0) goto L50;
        r9 = r9 | 24576;
    L58:
        if ((r3 & 32) == 0) goto L61;
        r9 = r9 | 196608;
    L67:
        int r19 = r3 & 64;
        if (r19 == 0) goto L70;
        r9 = r9 | 1572864;
        final boolean r8 = r68;
    L77:
        int r11 = r3 & 128;
        if (r11 == 0) goto L80;
        r9 = r9 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r12 = r69;
    L87:
        int r14 = r3 & 256;
        if (r14 == 0) goto L90;
        r9 = r9 | 100663296;
        Function2<? super Composer, ? super Integer, Unit> r15 = r70;
    L97:
        int r0 = r3 & 512;
        if (r0 == 0) goto L101;
        r9 = r9 | 805306368;
    L108:
        int r1 = r3 & 1024;
        if (r1 == 0) goto L112;
        int r22 = r78 | 6;
    L120:
        if ((r78 & 48) != 0) goto L131;
        if ((r3 & 2048) != 0) goto L127;
        if (r5.changed(r73) == false) goto L127;
        int r23 = 32;
    L128:
        r22 = r22 | r23;
    L127:
        r23 = 16;
    L131:
        if ((r78 & 384) != 0) goto L142;
        if ((r3 & 4096) != 0) goto L138;
        if (r5.changed(r74) == false) goto L138;
        int r25 = 256;
    L139:
        r22 = r22 | r25;
    L138:
        r25 = 128;
    L142:
        if ((r78 & 3072) != 0) goto L151;
        if ((r3 & 8192) != 0) goto L149;
        if (r5.changed(r75) == false) goto L149;
        r17 = 2048;
    L149:
        r22 = r22 | r17;
    L151:
        int r2 = r22;
        if ((r3 & 16384) == 0) goto L155;
        r2 = r2 | 24576;
    L162:
        if ((306783379 & r9) == 306783378) goto L164;
    L167:
        boolean r4 = true;
    L169:
        if (r5.shouldExecute(r4, r9 & 1) == false) goto L225;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "539@25293L14,540@25343L17");
        if ((r77 & 1) != 0) goto L173;
    L185:
        if (r19 == 0) goto L187;
        boolean r50 = false;
    L189:
        if (r11 == 0) goto L191;
        Function2<? super Composer, ? super Integer, Unit> r51 = null;
    L192:
        if (r14 == 0) goto L194;
        Function2<? super Composer, ? super Integer, Unit> r52 = null;
    L195:
        if (r0 == 0) goto L197;
        Function2<? super Composer, ? super Integer, Unit> r53 = null;
    L198:
        if (r1 == 0) goto L200;
        Function2<? super Composer, ? super Integer, Unit> r54 = null;
    L202:
        if ((r3 & 2048) == 0) goto L204;
        int r6 = r2 & (-113);
        Shape r7 = getTextFieldShape(r5, (r2 >> 12) & 14);
    L206:
        if ((r3 & 4096) == 0) goto L208;
        int r10 = r6;
        int r58 = r9;
        TextFieldColors r13 = m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r5, 0, 0, (r6 >> 9) & 112, 2097151);
        Composer r21 = r5;
        r2 = r10 & (-897);
    L209:
        r3 = r79;
        if ((r3 & 8192) == 0) goto L215;
        if (r51 != null) goto L213;
        PaddingValues r16 = m2560textFieldWithoutLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    L214:
        r2 = r2 & (-7169);
        PaddingValues r18 = r16;
    L216:
        TextFieldColors r110 = r13;
        boolean r111 = r50;
        final Function2<? super Composer, ? super Integer, Unit> r24 = r51;
        final Function2<? super Composer, ? super Integer, Unit> r112 = r52;
        final Function2<? super Composer, ? super Integer, Unit> r113 = r53;
        final Function2<? super Composer, ? super Integer, Unit> r114 = r54;
    L217:
        r21.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L220;
        int r115 = r58;
        ComposerKt.traceEventStart(2088762355, r115, r2, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:547)");
    L221:
        int r26 = r115 << 3;
        int r27 = ((r26 & 896) | ((r26 & 112) | 6)) | ((r115 >> 3) & 7168);
        int r28 = r115 >> 9;
        int r29 = (((((r27 | (57344 & r28)) | (458752 & r28)) | (r28 & 3670016)) | ((r2 << 21) & 29360128)) | ((r115 << 15) & 234881024)) | ((r115 << 21) & 1879048192);
        int r30 = ((((r115 >> 18) & 14) | 196608) | ((r115 >> 12) & 112)) | ((r2 >> 3) & 896);
        int r31 = r2 << 6;
        TextFieldImplKt.CommonDecorationBox(TextFieldType.Filled, r62, r63, r66, r24, r112, r113, r114, r65, r64, r111, r67, r18, r7, r110, null, r21, r29, (r30 | (r31 & 7168)) | (r31 & 57344));
        if (ComposerKt.isTraceInProgress() == false) goto L224;
        ComposerKt.traceEventEnd();
    L224:
        r8 = r111;
        final PaddingValues r116 = r18;
        final Shape r117 = r7;
        final TextFieldColors r118 = r110;
    L226:
        ScopeUpdateScope r32 = r21.endRestartGroup();
        if (r32 == null) goto L230;
        final int r119 = r3;
        r32.updateScope(new TextFieldDefaults$$ExternalSyntheticLambda2(this, r62, r63, r64, r65, r66, r67, r8, r24, r112, r113, r114, r117, r118, r116, r77, r78, r119));
        return;
    L230:
        return;
    L220:
        r115 = r58;
        goto L221
    L213:
        r16 = m2559textFieldWithLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        goto L214
    L215:
        r18 = r75;
        goto L216
    L208:
        r2 = r6;
        r21 = r5;
        r58 = r9;
        r13 = r74;
        goto L209
    L204:
        r6 = r2;
        r7 = r73;
        goto L206
    L200:
        r54 = r72;
        goto L202
    L197:
        r53 = r71;
        goto L198
    L194:
        r52 = r15;
        goto L195
    L191:
        r51 = r12;
        goto L192
    L187:
        r50 = r8;
        goto L189
    L173:
        if (r5.getDefaultsInvalid() == true) goto L185;
        r5.skipToGroupEnd();
        if ((r3 & 2048) == 0) goto L179;
        r2 = r2 & (-113);
    L179:
        if ((r3 & 4096) == 0) goto L182;
        r2 = r2 & (-897);
    L182:
        if ((r3 & 8192) == 0) goto L184;
        r2 = r2 & (-7169);
    L184:
        r113 = r71;
        r7 = r73;
        r110 = r74;
        r18 = r75;
        r21 = r5;
        r58 = r9;
        r24 = r12;
        r112 = r15;
        r114 = r72;
        r111 = r8;
        goto L217
    L225:
        r21 = r5;
        r21.skipToGroupEnd();
        r113 = r71;
        r117 = r73;
        r118 = r74;
        r24 = r12;
        r112 = r15;
        r114 = r72;
        r116 = r75;
        goto L226
    L164:
        if ((r2 & 9363) != 9362) goto L167;
        r4 = false;
        goto L169
    L155:
        if ((r78 & 24576) != 0) goto L162;
        if (r5.changed(this) == true) goto L160;
        r20 = 8192;
    L160:
        r2 = r2 | r20;
        goto L162
    L112:
        if ((r78 & 6) == 0) goto L114;
        r22 = r78;
        goto L120
    L114:
        if (r5.changedInstance(r72) == false) goto L116;
        int r210 = 4;
    L117:
        r22 = r78 | r210;
        goto L120
    L116:
        r210 = 2;
        goto L117
    L101:
        if ((r77 & 805306368) != 0) goto L108;
        if (r5.changedInstance(r71) == false) goto L105;
        int r211 = 536870912;
    L106:
        r9 = r9 | r211;
        goto L108
    L105:
        r211 = 268435456;
        goto L106
    L90:
        r15 = r70;
        if ((r77 & 100663296) != 0) goto L97;
        if (r5.changedInstance(r15) == false) goto L95;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r9 = r9 | r212;
        goto L97
    L95:
        r212 = 33554432;
        goto L96
    L80:
        r12 = r69;
        if ((r77 & 12582912) != 0) goto L87;
        if (r5.changedInstance(r12) == false) goto L85;
        int r213 = 8388608;
    L86:
        r9 = r9 | r213;
        goto L87
    L85:
        r213 = 4194304;
        goto L86
    L70:
        r8 = r68;
        if ((r77 & 1572864) != 0) goto L77;
        if (r5.changed(r8) == false) goto L75;
        int r214 = 1048576;
    L76:
        r9 = r9 | r214;
        goto L77
    L75:
        r214 = 524288;
        goto L76
    L61:
        if ((r77 & 196608) != 0) goto L67;
        if (r5.changed(r67) == false) goto L65;
        int r120 = 131072;
    L66:
        r9 = r9 | r120;
        goto L67
    L65:
        r120 = 65536;
        goto L66
    L50:
        if ((r77 & 24576) != 0) goto L58;
        if (r5.changed(r66) == false) goto L54;
        int r121 = 16384;
    L55:
        r9 = r9 | r121;
        goto L58
    L54:
        r121 = 8192;
        goto L55
    L39:
        if ((r77 & 3072) != 0) goto L46;
        if (r5.changed(r65) == false) goto L43;
        int r122 = 2048;
    L44:
        r9 = r9 | r122;
        goto L46
    L43:
        r122 = 1024;
        goto L44
    L28:
        if ((r77 & 384) != 0) goto L35;
        if (r5.changed(r64) == false) goto L32;
        int r123 = 256;
    L33:
        r9 = r9 | r123;
        goto L35
    L32:
        r123 = 128;
        goto L33
    L17:
        if ((r77 & 48) != 0) goto L25;
        if (r5.changedInstance(r63) == false) goto L21;
        int r124 = 32;
    L22:
        r9 = r9 | r124;
        goto L25
    L21:
        r124 = 16;
        goto L22
    L6:
        if ((r77 & 6) == 0) goto L8;
        r9 = r77;
        goto L14
    L8:
        if (r5.changed(r62) == false) goto L10;
        int r33 = 4;
    L11:
        r9 = r33 | r77;
        goto L14
    L10:
        r33 = 2;
        goto L11
    }

    public final void OutlinedTextFieldDecorationBox(final String r62, final Function2<? super Composer, ? super Integer, Unit> r63, final boolean r64, final boolean r65, final VisualTransformation r66, final InteractionSource r67, boolean r68, Function2<? super Composer, ? super Integer, Unit> r69, Function2<? super Composer, ? super Integer, Unit> r70, Function2<? super Composer, ? super Integer, Unit> r71, Function2<? super Composer, ? super Integer, Unit> r72, Shape r73, TextFieldColors r74, PaddingValues r75, Function2<? super Composer, ? super Integer, Unit> r76, Composer r77, final int r78, final int r79, int r80) {
        int r3 = r80;
        Composer r5 = r77.startRestartGroup(1154925202);
        ComposerKt.sourceInformation(r5, "C(OutlinedTextFieldDecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,shape,colors,contentPadding,border)641@30953L628:TextFieldDefaults.kt#jmzs0o");
        if ((r3 & 1) == 0) goto L6;
        int r9 = r78 | 6;
    L14:
        if ((r3 & 2) == 0) goto L17;
        r9 = r9 | 48;
    L25:
        if ((r3 & 4) == 0) goto L28;
        r9 = r9 | 384;
    L35:
        int r17 = 1024;
        if ((r3 & 8) == 0) goto L39;
        r9 = r9 | 3072;
    L46:
        int r20 = 16384;
        if ((r3 & 16) == 0) goto L50;
        r9 = r9 | 24576;
    L58:
        if ((r3 & 32) == 0) goto L61;
        r9 = r9 | 196608;
    L67:
        int r19 = r3 & 64;
        if (r19 == 0) goto L70;
        r9 = r9 | 1572864;
        final boolean r8 = r68;
    L77:
        int r11 = r3 & 128;
        if (r11 == 0) goto L80;
        r9 = r9 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r12 = r69;
    L87:
        int r14 = r3 & 256;
        if (r14 == 0) goto L90;
        r9 = r9 | 100663296;
        Function2<? super Composer, ? super Integer, Unit> r15 = r70;
    L97:
        int r0 = r3 & 512;
        if (r0 == 0) goto L101;
        r9 = r9 | 805306368;
    L108:
        int r1 = r3 & 1024;
        if (r1 == 0) goto L112;
        int r23 = r79 | 6;
    L120:
        if ((r79 & 48) != 0) goto L131;
        if ((r3 & 2048) != 0) goto L127;
        if (r5.changed(r73) == false) goto L127;
        int r24 = 32;
    L128:
        r23 = r23 | r24;
    L127:
        r24 = 16;
    L131:
        if ((r79 & 384) != 0) goto L142;
        if ((r3 & 4096) != 0) goto L138;
        if (r5.changed(r74) == false) goto L138;
        int r26 = 256;
    L139:
        r23 = r23 | r26;
    L138:
        r26 = 128;
    L142:
        if ((r79 & 3072) != 0) goto L151;
        if ((r3 & 8192) != 0) goto L149;
        if (r5.changed(r75) == false) goto L149;
        r17 = 2048;
    L149:
        r23 = r23 | r17;
    L151:
        int r2 = r23;
        int r4 = r3 & 16384;
        if (r4 == 0) goto L154;
        int r18 = r2 | 24576;
    L163:
        if ((r3 & 32768) == 0) goto L166;
        r18 = r18 | 196608;
    L173:
        if ((r9 & 306783379) == 306783378) goto L175;
    L178:
        boolean r6 = true;
    L180:
        if (r5.shouldExecute(r6, r9 & 1) == false) goto L236;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "634@30656L22,635@30714L25,637@30850L85");
        if ((r78 & 1) != 0) goto L184;
    L196:
        if (r19 == 0) goto L198;
        boolean r7 = false;
    L200:
        if (r11 == 0) goto L202;
        Function2<? super Composer, ? super Integer, Unit> r49 = null;
    L203:
        if (r14 == 0) goto L205;
        Function2<? super Composer, ? super Integer, Unit> r50 = null;
    L206:
        if (r0 == 0) goto L208;
        Function2<? super Composer, ? super Integer, Unit> r51 = null;
    L209:
        if (r1 == 0) goto L211;
        Function2<? super Composer, ? super Integer, Unit> r52 = null;
    L213:
        if ((r3 & 2048) == 0) goto L215;
        Shape r10 = getOutlinedTextFieldShape(r5, (r18 >> 15) & 14);
        r18 = r18 & (-113);
        Shape r53 = r10;
    L217:
        if ((r3 & 4096) == 0) goto L219;
        int r55 = r4;
        int r59 = r9;
        TextFieldColors r13 = m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r5, 0, 0, (r18 >> 12) & 112, 2097151);
        Composer r16 = r5;
        int r21 = r18 & (-897);
    L220:
        r3 = r80;
        if ((r3 & 8192) == 0) goto L223;
        PaddingValues r22 = m2558outlinedTextFieldPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        r21 = r21 & (-7169);
    L224:
        if (r55 == 0) goto L226;
        final boolean r710 = r7;
        final TextFieldColors r711 = r13;
        final Shape r712 = r53;
        boolean r25 = r710;
        TextFieldColors r27 = r711;
        Shape r28 = r712;
        Function2<? super Composer, ? super Integer, Unit> r29 = (Function2) ComposableLambdaKt.rememberComposableLambda(1212923596, true, new AnonymousClass1(r64, r710, r67, r711, r712), r16, 54);
    L227:
        PaddingValues r110 = r22;
        TextFieldColors r111 = r27;
        Shape r112 = r28;
        boolean r113 = r25;
        final Function2<? super Composer, ? super Integer, Unit> r30 = r49;
        final Function2<? super Composer, ? super Integer, Unit> r114 = r50;
        final Function2<? super Composer, ? super Integer, Unit> r115 = r51;
        final Function2<? super Composer, ? super Integer, Unit> r116 = r52;
    L228:
        r16.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L231;
        int r117 = r59;
        ComposerKt.traceEventStart(1154925202, r117, r21, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:640)");
    L232:
        int r31 = r117 << 3;
        int r32 = ((r31 & 896) | ((r31 & 112) | 6)) | ((r117 >> 3) & 7168);
        int r33 = r117 >> 9;
        int r34 = r21 << 6;
        Composer r210 = r16;
        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, r62, r63, r66, r30, r114, r115, r116, r65, r64, r113, r67, r110, r112, r111, r29, r210, (((((r32 | (57344 & r33)) | (458752 & r33)) | (r33 & 3670016)) | ((r21 << 21) & 29360128)) | ((r117 << 15) & 234881024)) | ((r117 << 21) & 1879048192), ((((((r117 >> 18) & 14) | ((r117 >> 12) & 112)) | ((r21 >> 3) & 896)) | (r34 & 7168)) | (r34 & 57344)) | ((r21 << 3) & 458752));
        Composer r44 = r210;
        if (ComposerKt.isTraceInProgress() == false) goto L235;
        ComposerKt.traceEventEnd();
    L235:
        r8 = r113;
        final PaddingValues r118 = r110;
        final Shape r119 = r112;
        final TextFieldColors r120 = r111;
        final Function2<? super Composer, ? super Integer, Unit> r121 = r29;
    L237:
        ScopeUpdateScope r35 = r44.endRestartGroup();
        if (r35 == null) goto L241;
        final int r122 = r3;
        r35.updateScope(new TextFieldDefaults$$ExternalSyntheticLambda3(this, r62, r63, r64, r65, r66, r67, r8, r30, r114, r115, r116, r119, r120, r118, r121, r78, r79, r122));
        return;
    L241:
        return;
    L231:
        r117 = r59;
        goto L232
    L226:
        r25 = r7;
        r27 = r13;
        r28 = r53;
        r29 = r76;
        goto L227
    L223:
        r22 = r75;
        goto L224
    L219:
        r16 = r5;
        r59 = r9;
        r21 = r18;
        r55 = r4;
        r13 = r74;
        goto L220
    L215:
        r53 = r73;
        goto L217
    L211:
        r52 = r72;
        goto L213
    L208:
        r51 = r71;
        goto L209
    L205:
        r50 = r15;
        goto L206
    L202:
        r49 = r12;
        goto L203
    L198:
        r7 = r8;
        goto L200
    L184:
        if (r5.getDefaultsInvalid() == true) goto L196;
        r5.skipToGroupEnd();
        if ((r3 & 2048) == 0) goto L189;
        r18 = r18 & (-113);
    L189:
        r21 = r18;
        if ((r3 & 4096) == 0) goto L193;
        r21 = r21 & (-897);
    L193:
        if ((r3 & 8192) == 0) goto L195;
        r21 = r21 & (-7169);
    L195:
        r115 = r71;
        r112 = r73;
        r111 = r74;
        r110 = r75;
        r29 = r76;
        r16 = r5;
        r59 = r9;
        r30 = r12;
        r114 = r15;
        r116 = r72;
        r113 = r8;
        goto L228
    L236:
        r44 = r5;
        r44.skipToGroupEnd();
        r115 = r71;
        r119 = r73;
        r120 = r74;
        r121 = r76;
        r30 = r12;
        r114 = r15;
        r116 = r72;
        r118 = r75;
        goto L237
    L175:
        if ((r18 & 74899) != 74898) goto L178;
        r6 = false;
        goto L180
    L166:
        if ((r79 & 196608) != 0) goto L173;
        if (r5.changed(this) == false) goto L170;
        int r123 = 131072;
    L171:
        r18 = r18 | r123;
        goto L173
    L170:
        r123 = 65536;
        goto L171
    L154:
        r18 = r2;
        if ((r79 & 24576) != 0) goto L163;
        if (r5.changedInstance(r76) == true) goto L160;
        r20 = 8192;
    L160:
        r18 = r18 | r20;
        goto L163
    L112:
        if ((r79 & 6) == 0) goto L114;
        r23 = r79;
        goto L120
    L114:
        if (r5.changedInstance(r72) == false) goto L116;
        int r211 = 4;
    L117:
        r23 = r79 | r211;
        goto L120
    L116:
        r211 = 2;
        goto L117
    L101:
        if ((r78 & 805306368) != 0) goto L108;
        if (r5.changedInstance(r71) == false) goto L105;
        int r212 = 536870912;
    L106:
        r9 = r9 | r212;
        goto L108
    L105:
        r212 = 268435456;
        goto L106
    L90:
        r15 = r70;
        if ((r78 & 100663296) != 0) goto L97;
        if (r5.changedInstance(r15) == false) goto L95;
        int r213 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r9 = r9 | r213;
        goto L97
    L95:
        r213 = 33554432;
        goto L96
    L80:
        r12 = r69;
        if ((r78 & 12582912) != 0) goto L87;
        if (r5.changedInstance(r12) == false) goto L85;
        int r214 = 8388608;
    L86:
        r9 = r9 | r214;
        goto L87
    L85:
        r214 = 4194304;
        goto L86
    L70:
        r8 = r68;
        if ((r78 & 1572864) != 0) goto L77;
        if (r5.changed(r8) == false) goto L75;
        int r215 = 1048576;
    L76:
        r9 = r9 | r215;
        goto L77
    L75:
        r215 = 524288;
        goto L76
    L61:
        if ((r78 & 196608) != 0) goto L67;
        if (r5.changed(r67) == false) goto L65;
        int r124 = 131072;
    L66:
        r9 = r9 | r124;
        goto L67
    L65:
        r124 = 65536;
        goto L66
    L50:
        if ((r78 & 24576) != 0) goto L58;
        if (r5.changed(r66) == false) goto L54;
        int r125 = 16384;
    L55:
        r9 = r9 | r125;
        goto L58
    L54:
        r125 = 8192;
        goto L55
    L39:
        if ((r78 & 3072) != 0) goto L46;
        if (r5.changed(r65) == false) goto L43;
        int r126 = 2048;
    L44:
        r9 = r9 | r126;
        goto L46
    L43:
        r126 = 1024;
        goto L44
    L28:
        if ((r78 & 384) != 0) goto L35;
        if (r5.changed(r64) == false) goto L32;
        int r127 = 256;
    L33:
        r9 = r9 | r127;
        goto L35
    L32:
        r127 = 128;
        goto L33
    L17:
        if ((r78 & 48) != 0) goto L25;
        if (r5.changedInstance(r63) == false) goto L21;
        int r128 = 32;
    L22:
        r9 = r9 | r128;
        goto L25
    L21:
        r128 = 16;
        goto L22
    L6:
        if ((r78 & 6) == 0) goto L8;
        r9 = r78;
        goto L14
    L8:
        if (r5.changed(r62) == false) goto L10;
        int r36 = 4;
    L11:
        r9 = r36 | r78;
        goto L14
    L10:
        r36 = 2;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `shape` parameter.")
    public final /* synthetic */ void TextFieldDecorationBox(final String r58, final Function2 r59, final boolean r60, final boolean r61, final VisualTransformation r62, final InteractionSource r63, boolean r64, Function2 r65, Function2 r66, Function2 r67, Function2 r68, TextFieldColors r69, PaddingValues r70, Composer r71, final int r72, final int r73, final int r74) {
        Composer r15 = r71.startRestartGroup(-380568);
        ComposerKt.sourceInformation(r15, "C(TextFieldDecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,colors,contentPadding)699@33036L14,687@32567L568:TextFieldDefaults.kt#jmzs0o");
        if ((r74 & 1) == 0) goto L6;
        int r8 = r72 | 6;
    L14:
        if ((r74 & 2) == 0) goto L17;
        r8 = r8 | 48;
    L25:
        if ((r74 & 4) == 0) goto L28;
        r8 = r8 | 384;
    L35:
        int r17 = 1024;
        if ((r74 & 8) == 0) goto L39;
        r8 = r8 | 3072;
    L47:
        if ((r74 & 16) == 0) goto L50;
        r8 = r8 | 24576;
    L58:
        if ((r74 & 32) == 0) goto L61;
        r8 = r8 | 196608;
    L67:
        int r19 = r74 & 64;
        if (r19 == 0) goto L70;
        r8 = r8 | 1572864;
        boolean r7 = r64;
    L77:
        int r10 = r74 & 128;
        if (r10 == 0) goto L80;
        r8 = r8 | 12582912;
        Function2 r11 = r65;
    L87:
        int r13 = r74 & 256;
        if (r13 == 0) goto L90;
        r8 = r8 | 100663296;
        Function2 r14 = r66;
    L97:
        int r0 = r74 & 512;
        if (r0 == 0) goto L101;
        r8 = r8 | 805306368;
    L108:
        int r1 = r74 & 1024;
        if (r1 == 0) goto L112;
        int r20 = r73 | 6;
    L120:
        if ((r73 & 48) != 0) goto L131;
        if ((r74 & 2048) != 0) goto L127;
        if (r15.changed(r69) == false) goto L127;
        int r21 = 32;
    L128:
        r20 = r20 | r21;
    L127:
        r21 = 16;
    L131:
        if ((r73 & 384) != 0) goto L141;
        if ((r74 & 4096) != 0) goto L138;
        if (r15.changed(r70) == false) goto L138;
        int r23 = 256;
    L139:
        r20 = r20 | r23;
    L138:
        r23 = 128;
    L141:
        int r2 = r20;
        if ((r74 & 8192) == 0) goto L145;
        r2 = r2 | 3072;
    L151:
        if ((306783379 & r8) == 306783378) goto L153;
    L156:
        boolean r3 = true;
    L158:
        if (r15.shouldExecute(r3, r8 & 1) == false) goto L207;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "679@32332L17");
        if ((r72 & 1) != 0) goto L162;
    L171:
        if (r19 == 0) goto L173;
        boolean r49 = false;
    L175:
        if (r10 == 0) goto L177;
        Function2 r50 = null;
    L178:
        if (r13 == 0) goto L180;
        Function2 r51 = null;
    L181:
        if (r0 == 0) goto L183;
        Function2 r52 = null;
    L184:
        if (r1 == 0) goto L186;
        Function2 r53 = null;
    L188:
        if ((r74 & 2048) == 0) goto L190;
        int r47 = (r2 >> 6) & 112;
        int r54 = r2;
        int r55 = r8;
        int r4 = r74;
        final TextFieldColors r16 = m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r15, 0, 0, r47, 2097151);
        r15 = r15;
        int r5 = r54 & (-113);
    L192:
        if ((r4 & 4096) == 0) goto L197;
        if (r50 != null) goto L195;
        PaddingValues r6 = m2560textFieldWithoutLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        TextFieldDefaults r9 = this;
    L196:
        r5 = r5 & (-897);
        final PaddingValues r18 = r6;
    L198:
        r7 = r49;
        Function2 r12 = r50;
        Function2 r22 = r51;
        Function2 r110 = r52;
        Function2 r111 = r53;
    L199:
        r15.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L202;
        int r24 = r55;
        ComposerKt.traceEventStart(-380568, r24, r5, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:687)");
    L203:
        int r25 = r5 & 14;
        int r26 = r5 << 3;
        r9.TextFieldDecorationBox(r58, r59, r60, r61, r62, r63, r7, r12, r22, r110, r111, r9.getTextFieldShape(r15, (r5 >> 9) & 14), r16, r18, r15, r24 & 2147483646, ((r25 | (r26 & 896)) | (r26 & 7168)) | (r26 & 57344), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L206;
        ComposerKt.traceEventEnd();
    L206:
        final Function2 r112 = r111;
        final Function2 r113 = r110;
        final Function2 r114 = r22;
        final Function2 r27 = r12;
    L208:
        final boolean r28 = r7;
        ScopeUpdateScope r29 = r15.endRestartGroup();
        if (r29 == null) goto L212;
        r29.updateScope(new TextFieldDefaults$$ExternalSyntheticLambda1(this, r58, r59, r60, r61, r62, r63, r28, r27, r114, r113, r112, r16, r18, r72, r73, r74));
        return;
    L212:
        return;
    L202:
        r24 = r55;
        goto L203
    L195:
        r6 = m2559textFieldWithLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        r9 = this;
        goto L196
    L197:
        r9 = this;
        r18 = r70;
        goto L198
    L190:
        int r56 = r2;
        r4 = r74;
        r55 = r8;
        r16 = r69;
        r5 = r56;
        goto L192
    L186:
        r53 = r68;
        goto L188
    L183:
        r52 = r67;
        goto L184
    L180:
        r51 = r14;
        goto L181
    L177:
        r50 = r11;
        goto L178
    L173:
        r49 = r7;
        goto L175
    L162:
        if (r15.getDefaultsInvalid() == true) goto L171;
        r15.skipToGroupEnd();
        if ((r74 & 2048) == 0) goto L168;
        r2 = r2 & (-113);
    L168:
        if ((r74 & 4096) == 0) goto L170;
        r2 = r2 & (-897);
    L170:
        r9 = this;
        r110 = r67;
        r16 = r69;
        r5 = r2;
        r55 = r8;
        r12 = r11;
        r22 = r14;
        r111 = r68;
        r18 = r70;
        goto L199
    L207:
        r15.skipToGroupEnd();
        r112 = r68;
        r16 = r69;
        r27 = r11;
        r114 = r14;
        r113 = r67;
        r18 = r70;
        goto L208
    L153:
        if ((r2 & 1171) != 1170) goto L156;
        r3 = false;
        goto L158
    L145:
        if ((r73 & 3072) != 0) goto L151;
        if (r15.changed(this) == false) goto L149;
        r17 = 2048;
    L149:
        r2 = r2 | r17;
        goto L151
    L112:
        if ((r73 & 6) == 0) goto L114;
        r20 = r73;
        goto L120
    L114:
        if (r15.changedInstance(r68) == false) goto L116;
        int r210 = 4;
    L117:
        r20 = r73 | r210;
        goto L120
    L116:
        r210 = 2;
        goto L117
    L101:
        if ((r72 & 805306368) != 0) goto L108;
        if (r15.changedInstance(r67) == false) goto L105;
        int r211 = 536870912;
    L106:
        r8 = r8 | r211;
        goto L108
    L105:
        r211 = 268435456;
        goto L106
    L90:
        r14 = r66;
        if ((r72 & 100663296) != 0) goto L97;
        if (r15.changedInstance(r14) == false) goto L95;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r8 = r8 | r212;
        goto L97
    L95:
        r212 = 33554432;
        goto L96
    L80:
        r11 = r65;
        if ((r72 & 12582912) != 0) goto L87;
        if (r15.changedInstance(r11) == false) goto L85;
        int r213 = 8388608;
    L86:
        r8 = r8 | r213;
        goto L87
    L85:
        r213 = 4194304;
        goto L86
    L70:
        r7 = r64;
        if ((r72 & 1572864) != 0) goto L77;
        if (r15.changed(r7) == false) goto L75;
        int r214 = 1048576;
    L76:
        r8 = r8 | r214;
        goto L77
    L75:
        r214 = 524288;
        goto L76
    L61:
        if ((r72 & 196608) != 0) goto L67;
        if (r15.changed(r63) == false) goto L65;
        int r115 = 131072;
    L66:
        r8 = r8 | r115;
        goto L67
    L65:
        r115 = 65536;
        goto L66
    L50:
        if ((r72 & 24576) != 0) goto L58;
        if (r15.changed(r62) == false) goto L54;
        int r116 = 16384;
    L55:
        r8 = r8 | r116;
        goto L58
    L54:
        r116 = 8192;
        goto L55
    L39:
        if ((r72 & 3072) != 0) goto L47;
        if (r15.changed(r61) == false) goto L43;
        int r117 = 2048;
    L44:
        r8 = r8 | r117;
        goto L47
    L43:
        r117 = 1024;
        goto L44
    L28:
        if ((r72 & 384) != 0) goto L35;
        if (r15.changed(r60) == false) goto L32;
        int r118 = 256;
    L33:
        r8 = r8 | r118;
        goto L35
    L32:
        r118 = 128;
        goto L33
    L17:
        if ((r72 & 48) != 0) goto L25;
        if (r15.changedInstance(r59) == false) goto L21;
        int r119 = 32;
    L22:
        r8 = r8 | r119;
        goto L25
    L21:
        r119 = 16;
        goto L22
    L6:
        if ((r72 & 6) == 0) goto L8;
        r8 = r72;
        goto L14
    L8:
        if (r15.changed(r58) == false) goto L10;
        int r30 = 4;
    L11:
        r8 = r30 | r72;
        goto L14
    L10:
        r30 = 2;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `shape` parameter.")
    public final /* synthetic */ void OutlinedTextFieldDecorationBox(final String r62, final Function2 r63, final boolean r64, final boolean r65, final VisualTransformation r66, final InteractionSource r67, boolean r68, Function2 r69, Function2 r70, Function2 r71, Function2 r72, TextFieldColors r73, PaddingValues r74, Function2 r75, Composer r76, final int r77, final int r78, final int r79) {
        Composer r7 = r76.startRestartGroup(-2141154809);
        ComposerKt.sourceInformation(r7, "C(OutlinedTextFieldDecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,colors,contentPadding,border)738@34577L22,726@34100L613:TextFieldDefaults.kt#jmzs0o");
        if ((r79 & 1) == 0) goto L6;
        int r11 = r77 | 6;
    L14:
        if ((r79 & 2) == 0) goto L17;
        r11 = r11 | 48;
    L24:
        int r16 = 256;
        if ((r79 & 4) == 0) goto L28;
        r11 = r11 | 384;
    L34:
        int r18 = 1024;
        if ((r79 & 8) == 0) goto L38;
        r11 = r11 | 3072;
    L45:
        int r21 = 16384;
        if ((r79 & 16) == 0) goto L49;
        r11 = r11 | 24576;
    L57:
        if ((r79 & 32) == 0) goto L60;
        r11 = r11 | 196608;
    L66:
        int r23 = r79 & 64;
        if (r23 == 0) goto L69;
        r11 = r11 | 1572864;
        final boolean r9 = r68;
    L76:
        int r10 = r79 & 128;
        if (r10 == 0) goto L79;
        r11 = r11 | 12582912;
        Function2 r13 = r69;
    L86:
        int r14 = r79 & 256;
        if (r14 == 0) goto L90;
        r11 = r11 | 100663296;
    L96:
        int r2 = r79 & 512;
        if (r2 == 0) goto L100;
        r11 = r11 | 805306368;
    L107:
        int r3 = r79 & 1024;
        if (r3 == 0) goto L111;
        int r24 = r78 | 6;
    L119:
        if ((r78 & 48) != 0) goto L130;
        if ((r79 & 2048) != 0) goto L126;
        if (r7.changed(r73) == false) goto L126;
        int r25 = 32;
    L127:
        r24 = r24 | r25;
    L126:
        r25 = 16;
    L130:
        if ((r78 & 384) != 0) goto L140;
        if ((r79 & 4096) != 0) goto L137;
        if (r7.changed(r74) == false) goto L137;
    L138:
        r24 = r24 | r16;
    L137:
        r16 = 128;
    L140:
        int r4 = r24;
        int r5 = r79 & 8192;
        if (r5 == 0) goto L143;
        int r6 = r4 | 3072;
    L152:
        if ((r79 & 16384) == 0) goto L155;
        r6 = r6 | 24576;
    L162:
        if ((306783379 & r11) == 306783378) goto L164;
    L167:
        boolean r1 = true;
    L169:
        if (r7.shouldExecute(r1, r11 & 1) == false) goto L218;
        r7.startDefaults();
        ComposerKt.sourceInformation(r7, "722@33888L25,724@34024L58");
        if ((r77 & 1) != 0) goto L173;
    L182:
        if (r23 == 0) goto L184;
        boolean r8 = false;
    L186:
        if (r10 == 0) goto L188;
        Function2 r49 = null;
    L189:
        if (r14 == 0) goto L191;
        Function2 r50 = null;
    L192:
        if (r2 == 0) goto L194;
        Function2 r51 = null;
    L195:
        if (r3 == 0) goto L197;
        Function2 r52 = null;
    L199:
        if ((r79 & 2048) == 0) goto L201;
        int r12 = r6;
        int r57 = r5;
        int r0 = r79;
        int r58 = r11;
        final TextFieldColors r15 = m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r7, 0, 0, (r6 >> 9) & 112, 2097151);
        Composer r17 = r7;
        r6 = r12 & (-113);
    L203:
        if ((r0 & 4096) == 0) goto L205;
        final PaddingValues r19 = m2558outlinedTextFieldPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        TextFieldDefaults r20 = this;
        r6 = r6 & (-897);
    L206:
        if (r57 == 0) goto L208;
        final boolean r22 = r64;
        r9 = r8;
        final Function2 r110 = (Function2) ComposableLambdaKt.rememberComposableLambda(-1922186815, true, new AnonymousClass3(r22, r9, r67, r15), r17, 54);
    L209:
        Function2 r26 = r49;
        Function2 r111 = r51;
        Function2 r112 = r52;
    L210:
        r17.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L213;
        int r27 = r58;
        ComposerKt.traceEventStart(-2141154809, r27, r6, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:726)");
    L214:
        int r28 = r6 & 14;
        int r29 = r6 << 3;
        int r113 = (((r28 | (r29 & 896)) | (r29 & 7168)) | (57344 & r29)) | (r29 & 458752);
        Composer r114 = r17;
        boolean r30 = r22;
        boolean r31 = r9;
        Function2 r32 = r50;
        r20.OutlinedTextFieldDecorationBox(r62, r63, r30, r65, r66, r67, r31, r26, r32, r111, r112, r20.getOutlinedTextFieldShape(r17, (r6 >> 12) & 14), r15, r19, r110, r114, r27 & 2147483646, r113, 0);
        Composer r44 = r114;
        if (ComposerKt.isTraceInProgress() == false) goto L217;
        ComposerKt.traceEventEnd();
    L217:
        final Function2 r115 = r112;
        final Function2 r116 = r111;
        final Function2 r117 = r32;
        final Function2 r33 = r26;
        final boolean r34 = r31;
    L219:
        ScopeUpdateScope r35 = r44.endRestartGroup();
        if (r35 == null) goto L223;
        r35.updateScope(new TextFieldDefaults$$ExternalSyntheticLambda0(this, r62, r63, r64, r65, r66, r67, r34, r33, r117, r116, r115, r15, r19, r110, r77, r78, r79));
        return;
    L223:
        return;
    L213:
        r27 = r58;
        goto L214
    L208:
        r22 = r64;
        r9 = r8;
        r110 = r75;
        goto L209
    L205:
        r20 = this;
        r19 = r74;
        goto L206
    L201:
        int r54 = r6;
        r0 = r79;
        r17 = r7;
        r58 = r11;
        r57 = r5;
        r15 = r73;
        r6 = r54;
        goto L203
    L197:
        r52 = r72;
        goto L199
    L194:
        r51 = r71;
        goto L195
    L191:
        r50 = r70;
        goto L192
    L188:
        r49 = r13;
        goto L189
    L184:
        r8 = r9;
        goto L186
    L173:
        if (r7.getDefaultsInvalid() == true) goto L182;
        r7.skipToGroupEnd();
        if ((r79 & 2048) == 0) goto L179;
        r6 = r6 & (-113);
    L179:
        if ((r79 & 4096) == 0) goto L181;
        r6 = r6 & (-897);
    L181:
        r50 = r70;
        r111 = r71;
        r19 = r74;
        r110 = r75;
        r17 = r7;
        r58 = r11;
        r26 = r13;
        r112 = r72;
        r15 = r73;
        r22 = r64;
        r20 = this;
        goto L210
    L218:
        r44 = r7;
        r44.skipToGroupEnd();
        r117 = r70;
        r116 = r71;
        r115 = r72;
        r19 = r74;
        r110 = r75;
        r34 = r9;
        r33 = r13;
        r15 = r73;
        goto L219
    L164:
        if ((r6 & 9363) != 9362) goto L167;
        r1 = false;
        goto L169
    L155:
        if ((r78 & 24576) != 0) goto L162;
        if (r7.changed(this) == true) goto L160;
        r21 = 8192;
    L160:
        r6 = r6 | r21;
        goto L162
    L143:
        int r118 = r4;
        if ((r78 & 3072) != 0) goto L150;
        if (r7.changedInstance(r75) == false) goto L148;
        r18 = 2048;
    L148:
        r118 = r118 | r18;
    L150:
        r6 = r118;
        goto L152
    L111:
        if ((r78 & 6) == 0) goto L113;
        r24 = r78;
        goto L119
    L113:
        if (r7.changedInstance(r72) == false) goto L115;
        int r210 = 4;
    L116:
        r24 = r78 | r210;
        goto L119
    L115:
        r210 = 2;
        goto L116
    L100:
        if ((r77 & 805306368) != 0) goto L107;
        if (r7.changedInstance(r71) == false) goto L104;
        int r211 = 536870912;
    L105:
        r11 = r11 | r211;
        goto L107
    L104:
        r211 = 268435456;
        goto L105
    L90:
        if ((r77 & 100663296) != 0) goto L96;
        if (r7.changedInstance(r70) == false) goto L94;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r11 = r11 | r212;
        goto L96
    L94:
        r212 = 33554432;
        goto L95
    L79:
        r13 = r69;
        if ((r77 & 12582912) != 0) goto L86;
        if (r7.changedInstance(r13) == false) goto L84;
        int r213 = 8388608;
    L85:
        r11 = r11 | r213;
        goto L86
    L84:
        r213 = 4194304;
        goto L85
    L69:
        r9 = r68;
        if ((r77 & 1572864) != 0) goto L76;
        if (r7.changed(r9) == false) goto L74;
        int r214 = 1048576;
    L75:
        r11 = r11 | r214;
        goto L76
    L74:
        r214 = 524288;
        goto L75
    L60:
        if ((r77 & 196608) != 0) goto L66;
        if (r7.changed(r67) == false) goto L64;
        int r215 = 131072;
    L65:
        r11 = r11 | r215;
        goto L66
    L64:
        r215 = 65536;
        goto L65
    L49:
        if ((r77 & 24576) != 0) goto L57;
        if (r7.changed(r66) == false) goto L53;
        int r216 = 16384;
    L54:
        r11 = r11 | r216;
        goto L57
    L53:
        r216 = 8192;
        goto L54
    L38:
        if ((r77 & 3072) != 0) goto L45;
        if (r7.changed(r65) == false) goto L42;
        int r217 = 2048;
    L43:
        r11 = r11 | r217;
        goto L45
    L42:
        r217 = 1024;
        goto L43
    L28:
        if ((r77 & 384) != 0) goto L34;
        if (r7.changed(r64) == false) goto L32;
        int r119 = 256;
    L33:
        r11 = r11 | r119;
        goto L34
    L32:
        r119 = 128;
        goto L33
    L17:
        if ((r77 & 48) != 0) goto L24;
        if (r7.changedInstance(r63) == false) goto L21;
        int r120 = 32;
    L22:
        r11 = r11 | r120;
        goto L24
    L21:
        r120 = 16;
        goto L22
    L6:
        if ((r77 & 6) == 0) goto L8;
        r11 = r77;
        goto L14
    L8:
        if (r7.changed(r62) == false) goto L10;
        int r121 = 4;
    L11:
        r11 = r121 | r77;
        goto L14
    L10:
        r121 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI, reason: not valid java name */
    public final Modifier m2566indicatorLinegv0btCI(Modifier r9, boolean r10, boolean r11, InteractionSource r12, TextFieldColors r13, float r14, float r15) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        final boolean r1 = r10;
        final boolean r2 = r11;
        final InteractionSource r3 = r12;
        final TextFieldColors r4 = r13;
        final float r5 = r14;
        final float r6 = r15;
        Function1<InspectorInfo, Unit> r0 = new TextFieldDefaults$indicatorLinegv0btCI$$inlined$debugInspectorInfo$1(r1, r2, r3, r4, r5, r6);
    L6:
        final float r7 = r6;
        final float r8 = r5;
        final TextFieldColors r16 = r4;
        final InteractionSource r17 = r3;
        final boolean r18 = r2;
        final boolean r19 = r1;
        return ComposedModifierKt.composed(r9, r0, new TextFieldDefaults$indicatorLine$2(r19, r18, r17, r16, r8, r7));
    L5:
        r1 = r10;
        r2 = r11;
        r3 = r12;
        r4 = r13;
        r5 = r14;
        r6 = r15;
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L6
    }

    static {
        INSTANCE = new TextFieldDefaults();
        MinHeight = Dp.constructor-impl(56);
        MinWidth = Dp.constructor-impl(280);
        UnfocusedBorderThickness = Dp.constructor-impl(1);
        FocusedBorderThickness = Dp.constructor-impl(2);
    }
}
