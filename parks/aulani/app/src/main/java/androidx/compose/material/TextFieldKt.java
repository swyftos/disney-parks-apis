package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0085\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0002\u0010$\u001a\u0093\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00101\u001a\u0087\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00102\u001a\u0093\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u0002032\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00104\u001a\u0087\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u0002032\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00105\u001a\u009a\u0001\u00106\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u00107\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\r2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010(¢\u0006\u0002\b\r2\u0013\u00108\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0013\u00109\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\u0010>\u001a?\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020/2\u0006\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010H\u001aW\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020/2\u0006\u0010E\u001a\u00020F2\u0006\u0010P\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002¢\u0006\u0004\bQ\u0010R\u001at\u0010S\u001a\u00020\u0001*\u00020T2\u0006\u0010U\u001a\u00020/2\u0006\u0010V\u001a\u00020/2\u0006\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010Z\u001a\u0004\u0018\u00010X2\b\u0010[\u001a\u0004\u0018\u00010X2\b\u0010\\\u001a\u0004\u0018\u00010X2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010]\u001a\u00020/2\u0006\u0010^\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010P\u001a\u00020;H\u0002\u001aZ\u0010_\u001a\u00020\u0001*\u00020T2\u0006\u0010U\u001a\u00020/2\u0006\u0010V\u001a\u00020/2\u0006\u0010`\u001a\u00020X2\b\u0010Z\u001a\u0004\u0018\u00010X2\b\u0010[\u001a\u0004\u0018\u00010X2\b\u0010\\\u001a\u0004\u0018\u00010X2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010P\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002\u001a\u0014\u0010a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010b\u001a\u00020cH\u0000\"\u0016\u0010d\u001a\u00020eX\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010g\"\u0016\u0010i\u001a\u00020eX\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bj\u0010g\"\u0016\u0010k\u001a\u00020eX\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bl\u0010g¨\u0006m"}, d2 = {TextFieldImplKt.TextFieldId, "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "isError", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "value", "", "onValueChange", "Lkotlin/Function1;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "minLines", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "TextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "calculateWidth", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "constraints", "Landroidx/compose/ui/unit/Constraints;", "calculateWidth-VsPV1Ek", "(IIIIIJ)I", "calculateHeight", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "density", "calculateHeight-O3s9Psw", "(IZIIIIJFLandroidx/compose/foundation/layout/PaddingValues;)I", "placeWithLabel", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "width", "height", "textfieldPlaceable", "Landroidx/compose/ui/layout/Placeable;", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "placeWithoutLabel", "textPlaceable", "drawIndicatorLine", "indicatorBorder", "Landroidx/compose/foundation/BorderStroke;", "FirstBaselineOffset", "Landroidx/compose/ui/unit/Dp;", "getFirstBaselineOffset", "()F", "F", "TextFieldBottomPadding", "getTextFieldBottomPadding", "TextFieldTopPadding", "getTextFieldTopPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldKt {
    private static final float FirstBaselineOffset = 0.0f;
    private static final float TextFieldBottomPadding = 0.0f;
    private static final float TextFieldTopPadding = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.TextFieldKt$TextField$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements TextFieldDecorator {
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Function2<Composer, Integer, Unit> $label;
        final /* synthetic */ Function2<Composer, Integer, Unit> $leadingIcon;
        final /* synthetic */ TextFieldLineLimits $lineLimits;
        final /* synthetic */ OutputTransformation $outputTransformation;
        final /* synthetic */ Function2<Composer, Integer, Unit> $placeholder;
        final /* synthetic */ Shape $shape;
        final /* synthetic */ TextFieldState $state;
        final /* synthetic */ Function2<Composer, Integer, Unit> $trailingIcon;

        /* JADX INFO: renamed from: $r8$lambda$AMIwqyfslC-0V94A7wYb8mzFtzo, reason: not valid java name */
        public static /* synthetic */ Unit m2583$r8$lambda$AMIwqyfslC0V94A7wYb8mzFtzo(AnonymousClass1 r0, Function2 r1, int r2, Composer r3, int r4) {
            return Decoration$lambda$2(r0, r1, r2, r3, r4);
        }

        AnonymousClass1(OutputTransformation r1, TextFieldState r2, TextFieldLineLimits r3, boolean r4, MutableInteractionSource r5, boolean r6, Function2<? super Composer, ? super Integer, Unit> r7, Function2<? super Composer, ? super Integer, Unit> r8, Function2<? super Composer, ? super Integer, Unit> r9, Function2<? super Composer, ? super Integer, Unit> r10, Shape r11, TextFieldColors r12) {
            this.$outputTransformation = r1;
            this.$state = r2;
            this.$lineLimits = r3;
            this.$enabled = r4;
            this.$interactionSource = r5;
            this.$isError = r6;
            this.$label = r7;
            this.$placeholder = r8;
            this.$leadingIcon = r9;
            this.$trailingIcon = r10;
            this.$shape = r11;
            this.$colors = r12;
        }

        private static final Unit Decoration$lambda$2(AnonymousClass1 r0, Function2 r1, int r2, Composer r3, int r4) {
            r0.Decoration(r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.text.input.TextFieldDecorator
        public final void Decoration(final Function2<? super Composer, ? super Integer, Unit> r21, Composer r22, final int r23) {
            Composer r2 = r22.startRestartGroup(-1516988351);
            ComposerKt.sourceInformation(r2, "C(Decoration)N(innerTextField)239@12524L606:TextField.kt#jmzs0o");
            if ((r23 & 6) == 0) goto L5;
            int r4 = r23;
        L11:
            if ((r23 & 48) != 0) goto L18;
            if (r2.changed(this) == false) goto L15;
            int r5 = 32;
        L16:
            r4 = r4 | r5;
            goto L18
        L15:
            r5 = 16;
        L18:
            if ((r4 & 19) == 18) goto L20;
            boolean r6 = true;
        L22:
            if (r2.shouldExecute(r6, r4 & 1) == true) goto L24;
            Composer r16 = r2;
            r16.skipToGroupEnd();
        L43:
            ScopeUpdateScope r1 = r16.endRestartGroup();
            if (r1 == null) goto L49;
            r1.updateScope(new TextFieldKt$TextField$1$$ExternalSyntheticLambda0(this, r21, r23));
            return;
        L49:
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L27;
            ComposerKt.traceEventStart(-1516988351, r4, -1, "androidx.compose.material.TextField.<no name provided>.Decoration (TextField.kt:226)");
        L27:
            if (this.$outputTransformation != null) goto L29;
            String r3 = this.$state.getText().toString();
        L36:
            TextFieldDefaults r7 = TextFieldDefaults.INSTANCE;
            VisualTransformation r8 = VisualTransformation.Companion.getNone();
            boolean r9 = Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE);
            int r10 = r4;
            r16 = r2;
            String r11 = r3;
            r7.TextFieldDecorationBox(r11, r21, this.$enabled, r9, r8, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, null, r16, ((r10 << 3) & 112) | 24576, 24576, 8192);
            if (ComposerKt.isTraceInProgress() == false) goto L43;
            ComposerKt.traceEventEnd();
            goto L43
        L29:
            TextFieldState r12 = this.$state;
            TextFieldBuffer r13 = r12.startEdit();
            r12.commitEdit(r13);     // Catch: Throwable -> L39
            r12.finishEditing();
            OutputTransformation r14 = this.$outputTransformation;
            if (r13 != null) goto L34;
            Intrinsics.throwUninitializedPropertyAccessException("buffer");
            TextFieldBuffer r15 = null;
        L35:
            r14.transformOutput(r15);
            r3 = r13.asCharSequence().toString();
            goto L36
        L34:
            r15 = r13;
        L39:
            th = move-exception;
            r12.finishEditing();
            throw th;
        L20:
            r6 = false;
            goto L22
        L5:
            if (r2.changedInstance(r21) == false) goto L7;
            int r17 = 4;
        L8:
            r4 = r23 | r17;
            goto L11
        L7:
            r17 = 2;
            goto L8
        }
    }

    public static /* synthetic */ Unit $r8$lambda$8E3oEVoOE5r8_mMxFtPHXivULtE(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, int r16, MutableInteractionSource r17, Shape r18, TextFieldColors r19, int r20, int r21, int r22, Composer r23, int r24) {
        return TextField$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    /* JADX INFO: renamed from: $r8$lambda$O5vzSXWz5DTaYVTWJCaViH-c6iA, reason: not valid java name */
    public static /* synthetic */ Unit m2577$r8$lambda$O5vzSXWz5DTaYVTWJCaViHc6iA(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, int r16, MutableInteractionSource r17, Shape r18, TextFieldColors r19, int r20, int r21, int r22, Composer r23, int r24) {
        return TextField$lambda$10(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    public static /* synthetic */ Unit $r8$lambda$UPJuD3hcRpaONX8d0hEABbcnGJo(Modifier r0, Function2 r1, Function2 r2, Function3 r3, Function2 r4, Function2 r5, boolean r6, float r7, PaddingValues r8, int r9, Composer r10, int r11) {
        return TextFieldLayout$lambda$19(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: $r8$lambda$VPiqxvUUEnyzK2K-zqiP3xjKTXw, reason: not valid java name */
    public static /* synthetic */ Unit m2578$r8$lambda$VPiqxvUUEnyzK2KzqiP3xjKTXw(TextFieldState r0, Modifier r1, boolean r2, boolean r3, TextStyle r4, Function2 r5, Function2 r6, Function2 r7, Function2 r8, boolean r9, InputTransformation r10, OutputTransformation r11, KeyboardOptions r12, KeyboardActionHandler r13, TextFieldLineLimits r14, ScrollState r15, Shape r16, TextFieldColors r17, MutableInteractionSource r18, int r19, int r20, int r21, Composer r22, int r23) {
        return TextField$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    public static /* synthetic */ Unit $r8$lambda$Wr7u9OkwSs5NO3ztcjGoh4NhsYk(float r0, BorderStroke r1, ContentDrawScope r2) {
        return drawIndicatorLine$lambda$22(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$feFMqvtZiEl1ApGp3GPbgZWXLxo(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, MutableInteractionSource r16, Shape r17, TextFieldColors r18, int r19, int r20, int r21, Composer r22, int r23) {
        return TextField$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    public static /* synthetic */ Unit $r8$lambda$mt5OttVlcFzluwex_AIDiFzBQkU(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, MutableInteractionSource r16, Shape r17, TextFieldColors r18, int r19, int r20, int r21, Composer r22, int r23) {
        return TextField$lambda$12(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    private static final Unit TextField$lambda$10(TextFieldValue r25, Function1 r26, Modifier r27, boolean r28, boolean r29, TextStyle r30, Function2 r31, Function2 r32, Function2 r33, Function2 r34, boolean r35, VisualTransformation r36, KeyboardOptions r37, KeyboardActions r38, boolean r39, int r40, int r41, MutableInteractionSource r42, Shape r43, TextFieldColors r44, int r45, int r46, int r47, Composer r48, int r49) {
        TextField(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    private static final Unit TextField$lambda$12(TextFieldValue r24, Function1 r25, Modifier r26, boolean r27, boolean r28, TextStyle r29, Function2 r30, Function2 r31, Function2 r32, Function2 r33, boolean r34, VisualTransformation r35, KeyboardOptions r36, KeyboardActions r37, boolean r38, int r39, MutableInteractionSource r40, Shape r41, TextFieldColors r42, int r43, int r44, int r45, Composer r46, int r47) {
        TextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit TextField$lambda$2(TextFieldState r24, Modifier r25, boolean r26, boolean r27, TextStyle r28, Function2 r29, Function2 r30, Function2 r31, Function2 r32, boolean r33, InputTransformation r34, OutputTransformation r35, KeyboardOptions r36, KeyboardActionHandler r37, TextFieldLineLimits r38, ScrollState r39, Shape r40, TextFieldColors r41, MutableInteractionSource r42, int r43, int r44, int r45, Composer r46, int r47) {
        TextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit TextField$lambda$5(String r25, Function1 r26, Modifier r27, boolean r28, boolean r29, TextStyle r30, Function2 r31, Function2 r32, Function2 r33, Function2 r34, boolean r35, VisualTransformation r36, KeyboardOptions r37, KeyboardActions r38, boolean r39, int r40, int r41, MutableInteractionSource r42, Shape r43, TextFieldColors r44, int r45, int r46, int r47, Composer r48, int r49) {
        TextField(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    private static final Unit TextField$lambda$7(String r24, Function1 r25, Modifier r26, boolean r27, boolean r28, TextStyle r29, Function2 r30, Function2 r31, Function2 r32, Function2 r33, boolean r34, VisualTransformation r35, KeyboardOptions r36, KeyboardActions r37, boolean r38, int r39, MutableInteractionSource r40, Shape r41, TextFieldColors r42, int r43, int r44, int r45, Composer r46, int r47) {
        TextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldLayout$lambda$19(Modifier r12, Function2 r13, Function2 r14, Function3 r15, Function2 r16, Function2 r17, boolean r18, float r19, PaddingValues r20, int r21, Composer r22, int r23) {
        TextFieldLayout(r12, r13, r14, r15, r16, r17, r18, r19, r20, r22, RecomposeScopeImplKt.updateChangedFlags(r21 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$calculateHeight-O3s9Psw, reason: not valid java name */
    public static final /* synthetic */ int m2579access$calculateHeightO3s9Psw(int r0, boolean r1, int r2, int r3, int r4, int r5, long r6, float r8, PaddingValues r9) {
        return m2581calculateHeightO3s9Psw(r0, r1, r2, r3, r4, r5, r6, r8, r9);
    }

    /* JADX INFO: renamed from: access$calculateWidth-VsPV1Ek, reason: not valid java name */
    public static final /* synthetic */ int m2580access$calculateWidthVsPV1Ek(int r0, int r1, int r2, int r3, int r4, long r5) {
        return m2582calculateWidthVsPV1Ek(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void access$placeWithLabel(Placeable.PlacementScope r0, int r1, int r2, Placeable r3, Placeable r4, Placeable r5, Placeable r6, Placeable r7, boolean r8, int r9, int r10, float r11, float r12) {
        placeWithLabel(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static final /* synthetic */ void access$placeWithoutLabel(Placeable.PlacementScope r0, int r1, int r2, Placeable r3, Placeable r4, Placeable r5, Placeable r6, boolean r7, float r8, PaddingValues r9) {
        placeWithoutLabel(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static final void TextField(final TextFieldState r72, Modifier r73, boolean r74, boolean r75, TextStyle r76, Function2<? super Composer, ? super Integer, Unit> r77, Function2<? super Composer, ? super Integer, Unit> r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, boolean r81, InputTransformation r82, OutputTransformation r83, KeyboardOptions r84, KeyboardActionHandler r85, TextFieldLineLimits r86, ScrollState r87, Shape r88, TextFieldColors r89, MutableInteractionSource r90, Composer r91, final int r92, final int r93, final int r94) {
        Composer r3 = r91.startRestartGroup(-345138714);
        ComposerKt.sourceInformation(r3, "C(TextField)N(state,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,inputTransformation,outputTransformation,keyboardOptions,onKeyboardAction,lineLimits,scrollState,shape,colors,interactionSource)209@11147L38,217@11492L20,204@10944L2203:TextField.kt#jmzs0o");
        if ((r94 & 1) == 0) goto L6;
        int r7 = r92 | 6;
    L13:
        int r8 = r94 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L23:
        Modifier r11 = r73;
    L24:
        int r12 = r94 & 4;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        boolean r15 = r74;
    L35:
        int r16 = r94 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r7 = r7 | 3072;
    L46:
        int r20 = 8192;
        if ((r92 & 24576) == 0) goto L49;
        TextStyle r6 = r76;
    L57:
        int r22 = r94 & 32;
        if (r22 == 0) goto L60;
        r7 = r7 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r9 = r77;
    L67:
        int r27 = r94 & 64;
        if (r27 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r78;
    L77:
        int r13 = r94 & 128;
        if (r13 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r14 = r79;
    L87:
        int r0 = r94 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r94 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r94 & 1024;
        if (r2 == 0) goto L113;
        int r19 = r93 | 6;
    L120:
        int r4 = r94 & 2048;
        if (r4 == 0) goto L124;
        r19 = r19 | 48;
    L131:
        int r5 = r19;
        int r18 = r94 & 4096;
        if (r18 == 0) goto L134;
        int r21 = r5 | 384;
    L143:
        int r23 = r94 & 8192;
        if (r23 == 0) goto L146;
        int r26 = r21 | 3072;
    L155:
        if ((r93 & 24576) != 0) goto L165;
        if ((r94 & 16384) != 0) goto L162;
        if (r3.changed(r86) == false) goto L162;
        r20 = 16384;
    L162:
        r26 = r26 | r20;
    L165:
        if ((r93 & 196608) != 0) goto L175;
        if ((r94 & 32768) == 0) goto L169;
    L171:
        int r110 = 65536;
    L172:
        r26 = r26 | r110;
        goto L175
    L169:
        if (r3.changed(r87) == false) goto L171;
        r110 = 131072;
    L175:
        if ((r93 & 1572864) != 0) goto L185;
        if ((r94 & 65536) == 0) goto L179;
    L181:
        int r111 = 524288;
    L182:
        r26 = r26 | r111;
        goto L185
    L179:
        if (r3.changed(r88) == false) goto L181;
        r111 = 1048576;
    L185:
        if ((r93 & 12582912) != 0) goto L194;
        if ((r94 & 131072) == 0) goto L189;
    L191:
        int r112 = 4194304;
    L192:
        r26 = r26 | r112;
        goto L194
    L189:
        if (r3.changed(r89) == false) goto L191;
        r112 = 8388608;
    L194:
        int r52 = r94 & 262144;
        if (r52 == 0) goto L198;
        r26 = r26 | 100663296;
    L205:
        if ((r7 & 306783379) == 306783378) goto L207;
    L210:
        boolean r24 = true;
    L212:
        if (r3.shouldExecute(r24, r7 & 1) == false) goto L311;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "182@9813L7,193@10376L21,194@10436L14,195@10500L17");
        if ((r92 & 1) != 0) goto L216;
    L234:
        if (r8 == 0) goto L236;
        Modifier r25 = (Modifier) Modifier.Companion;
    L237:
        if (r12 == 0) goto L239;
        boolean r53 = true;
    L240:
        if (r16 == 0) goto L242;
        boolean r54 = false;
    L244:
        if ((r94 & 16) == 0) goto L246;
        CompositionLocal r28 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r29 = r3.consume(r28);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r6 = (TextStyle) r29;
        r7 = r7 & (-57345);
    L246:
        TextStyle r55 = r6;
        int r56 = r7;
        if (r22 == 0) goto L249;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L250:
        if (r27 == 0) goto L252;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L253:
        if (r13 == 0) goto L255;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L256:
        if (r0 == 0) goto L258;
        Function2<? super Composer, ? super Integer, Unit> r60 = null;
    L259:
        if (r1 == 0) goto L261;
        boolean r61 = false;
    L262:
        if (r2 == 0) goto L264;
        InputTransformation r62 = null;
    L265:
        if (r4 == 0) goto L267;
        OutputTransformation r63 = null;
    L268:
        if (r18 == 0) goto L270;
        KeyboardOptions r64 = KeyboardOptions.Companion.getDefault();
    L271:
        if (r23 == 0) goto L273;
        KeyboardActionHandler r65 = null;
    L275:
        if ((r94 & 16384) == 0) goto L277;
        r26 = r26 & (-57345);
        TextFieldLineLimits r66 = TextFieldLineLimits.Companion.getDefault();
    L279:
        if ((32768 & r94) == 0) goto L281;
        r26 = r26 & (-458753);
        ScrollState r67 = ScrollKt.rememberScrollState(0, r3, 0, 1);
    L283:
        if ((r94 & 65536) == 0) goto L285;
        r26 = r26 & (-3670017);
        Shape r68 = TextFieldDefaults.INSTANCE.getTextFieldShape(r3, 6);
    L286:
        int r69 = r26;
        if ((r94 & 131072) == 0) goto L289;
        MutableInteractionSource r30 = null;
        TextFieldColors r31 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r32 = r3;
        int r210 = r69 & (-29360129);
    L290:
        r11 = r25;
        if (r52 == 0) goto L293;
        MutableInteractionSource r33 = r30;
        int r34 = r210;
        r15 = r53;
        r6 = r55;
        r7 = r56;
        r9 = r57;
        r10 = r58;
    L294:
        r32.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L297;
        ComposerKt.traceEventStart(-345138714, r7, r34, "androidx.compose.material.TextField (TextField.kt:197)");
    L297:
        if (r33 != null) goto L302;
        r32.startReplaceGroup(125309749);
        ComposerKt.sourceInformation(r32, "199@10661L39");
        ComposerKt.sourceInformationMarkerStart(r32, -965789075, "CC(remember):TextField.kt#9igjgp");
        Object r113 = r32.rememberedValue();
        if (r113 != Composer.Companion.getEmpty()) goto L301;
        r113 = InteractionSourceKt.MutableInteractionSource();
        r32.updateRememberedValue(r113);
    L301:
        MutableInteractionSource r114 = (MutableInteractionSource) r113;
        ComposerKt.sourceInformationMarkerEnd(r32);
        r32.endReplaceGroup();
    L303:
        r32.startReplaceGroup(-965783980);
        ComposerKt.sourceInformation(r32, "*201@10840L18");
        long r115 = r6.getColor-0d7_KjU();
        if (r115 != 16) goto L307;
        r115 = ((Color) r31.textColor(r15, r32, ((r7 >> 6) & 14) | ((r34 >> 18) & 112)).getValue()).unbox-impl();
    L307:
        r32.endReplaceGroup();
        TextStyle r116 = r6.merge(new TextStyle(r115, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        TextFieldColors r710 = r31;
        Modifier r711 = r11;
        boolean r712 = r61;
        MutableInteractionSource r117 = r33;
        Modifier r35 = SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m2557indicatorLinegv0btCI$default(TextFieldDefaults.INSTANCE, r711, r15, r712, r114, r710, 0.0f, 0.0f, 48, null), r712, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r32, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM());
        Brush r36 = new SolidColor(((Color) r710.cursorColor(r712, r32, ((r7 >> 27) & 14) | ((r34 >> 18) & 112)).getValue()).unbox-impl(), null);
        boolean r713 = r15;
        OutputTransformation r714 = r63;
        TextFieldLineLimits r715 = r66;
        Brush r37 = r36;
        int r38 = r7 & 8078;
        int r39 = r34 << 12;
        Composer r810 = r32;
        MutableInteractionSource r811 = r114;
        boolean r716 = r15;
        boolean r717 = r54;
        InputTransformation r718 = r62;
        OutputTransformation r812 = r63;
        KeyboardOptions r719 = r64;
        KeyboardActionHandler r813 = r65;
        TextFieldLineLimits r814 = r66;
        ScrollState r815 = r67;
        BasicTextFieldKt.BasicTextField(r72, r35, r716, r717, r718, r116, r719, r813, r814, null, r811, r37, r812, new AnonymousClass1(r714, r72, r715, r713, r114, r712, r9, r10, r59, r60, r68, r710), r815, r810, (((r38 | (r39 & 57344)) | (r39 & 3670016)) | (r39 & 29360128)) | (r39 & 234881024), ((r34 << 3) & 896) | ((r34 >> 3) & 57344), 512);
        Composer r47 = r810;
        if (ComposerKt.isTraceInProgress() == false) goto L310;
        ComposerKt.traceEventEnd();
    L310:
        final TextStyle r40 = r6;
        final Function2<? super Composer, ? super Integer, Unit> r41 = r9;
        final Function2<? super Composer, ? super Integer, Unit> r42 = r10;
        final Modifier r43 = r711;
        final MutableInteractionSource r118 = r117;
        final boolean r44 = r54;
        final Function2<? super Composer, ? super Integer, Unit> r45 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r46 = r60;
        final OutputTransformation r119 = r63;
        final KeyboardOptions r120 = r64;
        final KeyboardActionHandler r121 = r65;
        final ScrollState r122 = r67;
        final Shape r123 = r68;
        final boolean r124 = r712;
        final TextFieldColors r125 = r710;
        final boolean r48 = r15;
        final InputTransformation r126 = r62;
        final TextFieldLineLimits r127 = r66;
    L312:
        ScopeUpdateScope r49 = r47.endRestartGroup();
        if (r49 == null) goto L316;
        r49.updateScope(new TextFieldKt$$ExternalSyntheticLambda5(r72, r43, r48, r44, r40, r41, r42, r45, r46, r124, r126, r119, r120, r121, r127, r122, r123, r125, r118, r92, r93, r94));
        return;
    L316:
        return;
    L302:
        r32.startReplaceGroup(-965789726);
        r32.endReplaceGroup();
        r114 = r33;
        goto L303
    L293:
        r34 = r210;
        r15 = r53;
        r6 = r55;
        r7 = r56;
        r9 = r57;
        r10 = r58;
        r33 = r90;
        goto L294
    L289:
        r32 = r3;
        r30 = null;
        r31 = r89;
        r210 = r69;
        goto L290
    L285:
        r68 = r88;
        goto L286
    L281:
        r67 = r87;
        goto L283
    L277:
        r66 = r86;
        goto L279
    L273:
        r65 = r85;
        goto L275
    L270:
        r64 = r84;
        goto L271
    L267:
        r63 = r83;
        goto L268
    L264:
        r62 = r82;
        goto L265
    L261:
        r61 = r81;
        goto L262
    L258:
        r60 = r80;
        goto L259
    L255:
        r59 = r14;
        goto L256
    L252:
        r58 = r10;
        goto L253
    L249:
        r57 = r9;
        goto L250
    L242:
        r54 = r75;
        goto L244
    L239:
        r53 = r15;
        goto L240
    L236:
        r25 = r11;
        goto L237
    L216:
        if (r3.getDefaultsInvalid() == true) goto L234;
        r3.skipToGroupEnd();
        if ((r94 & 16) == 0) goto L222;
        r7 = r7 & (-57345);
    L222:
        if ((r94 & 16384) == 0) goto L225;
        r26 = r26 & (-57345);
    L225:
        if ((32768 & r94) == 0) goto L228;
        r26 = r26 & (-458753);
    L228:
        if ((r94 & 65536) == 0) goto L231;
        r26 = r26 & (-3670017);
    L231:
        if ((r94 & 131072) == 0) goto L233;
        r26 = r26 & (-29360129);
    L233:
        r32 = r3;
        r54 = r75;
        r60 = r80;
        r61 = r81;
        r62 = r82;
        r63 = r83;
        r64 = r84;
        r65 = r85;
        r66 = r86;
        r67 = r87;
        r68 = r88;
        r31 = r89;
        r33 = r90;
        r59 = r14;
        r34 = r26;
        goto L294
    L311:
        r47 = r3;
        r47.skipToGroupEnd();
        r44 = r75;
        r119 = r83;
        r120 = r84;
        r122 = r87;
        r123 = r88;
        r125 = r89;
        r118 = r90;
        r40 = r6;
        r41 = r9;
        r42 = r10;
        r43 = r11;
        r45 = r14;
        r48 = r15;
        r46 = r80;
        r124 = r81;
        r126 = r82;
        r121 = r85;
        r127 = r86;
        goto L312
    L207:
        if ((r26 & 38347923) != 38347922) goto L210;
        r24 = false;
        goto L212
    L198:
        if ((r93 & 100663296) != 0) goto L205;
        if (r3.changed(r90) == false) goto L202;
        int r128 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L203:
        r26 = r26 | r128;
        goto L205
    L202:
        r128 = 33554432;
        goto L203
    L146:
        r26 = r21;
        if ((r93 & 3072) != 0) goto L155;
        if (r3.changed(r85) == true) goto L152;
        r17 = 1024;
    L152:
        r26 = r26 | r17;
        goto L155
    L134:
        int r129 = r5;
        if ((r93 & 384) != 0) goto L142;
        if (r3.changed(r84) == false) goto L139;
        int r211 = 256;
    L140:
        r129 = r129 | r211;
        goto L142
    L139:
        r211 = 128;
    L142:
        r21 = r129;
        goto L143
    L124:
        if ((r93 & 48) != 0) goto L131;
        if (r3.changed(r83) == false) goto L128;
        int r212 = 32;
    L129:
        r19 = r19 | r212;
        goto L131
    L128:
        r212 = 16;
        goto L129
    L113:
        if ((r93 & 6) == 0) goto L115;
        r19 = r93;
        goto L120
    L115:
        if (r3.changed(r82) == false) goto L117;
        int r130 = 4;
    L118:
        r19 = r93 | r130;
        goto L120
    L117:
        r130 = 2;
        goto L118
    L102:
        if ((r92 & 805306368) != 0) goto L109;
        if (r3.changed(r81) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r92 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r80) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r79;
        if ((r92 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r14) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r78;
        if ((r92 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r213 = 1048576;
    L76:
        r7 = r7 | r213;
        goto L77
    L75:
        r213 = 524288;
        goto L76
    L60:
        r9 = r77;
        if ((r92 & 196608) != 0) goto L67;
        if (r3.changedInstance(r9) == false) goto L65;
        int r214 = 131072;
    L66:
        r7 = r7 | r214;
        goto L67
    L65:
        r214 = 65536;
        goto L66
    L49:
        if ((r94 & 16) != 0) goto L53;
        r6 = r76;
        if (r3.changed(r6) == false) goto L54;
        int r215 = 16384;
    L55:
        r7 = r7 | r215;
    L54:
        r215 = 8192;
        goto L55
    L53:
        r6 = r76;
        goto L54
    L39:
        if ((r92 & 3072) != 0) goto L46;
        if (r3.changed(r75) == false) goto L43;
        int r131 = 2048;
    L44:
        r7 = r7 | r131;
        goto L46
    L43:
        r131 = 1024;
        goto L44
    L28:
        if ((r92 & 384) != 0) goto L34;
        r15 = r74;
        if (r3.changed(r15) == false) goto L32;
        int r132 = 256;
    L33:
        r7 = r7 | r132;
        goto L35
    L32:
        r132 = 128;
        goto L33
    L17:
        if ((r92 & 48) != 0) goto L23;
        r11 = r73;
        if (r3.changed(r11) == false) goto L21;
        int r133 = 32;
    L22:
        r7 = r7 | r133;
        goto L24
    L21:
        r133 = 16;
        goto L22
    L6:
        if ((r92 & 6) == 0) goto L8;
        r7 = r92;
        goto L13
    L8:
        if (r3.changed(r72) == false) goto L10;
        int r50 = 4;
    L11:
        r7 = r50 | r92;
        goto L13
    L10:
        r50 = 2;
        goto L11
    }

    public static final void TextField(final String r73, final Function1<? super String, Unit> r74, Modifier r75, boolean r76, boolean r77, TextStyle r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, Function2<? super Composer, ? super Integer, Unit> r81, Function2<? super Composer, ? super Integer, Unit> r82, boolean r83, VisualTransformation r84, KeyboardOptions r85, KeyboardActions r86, boolean r87, int r88, int r89, MutableInteractionSource r90, Shape r91, TextFieldColors r92, Composer r93, final int r94, final int r95, final int r96) {
        Composer r3 = r93.startRestartGroup(179130848);
        ComposerKt.sourceInformation(r3, "C(TextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,interactionSource,shape,colors)356@19163L38,365@19547L20,374@19901L787,351@18960L1735:TextField.kt#jmzs0o");
        if ((r96 & 1) == 0) goto L6;
        int r7 = r94 | 6;
    L14:
        if ((r96 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r11 = r96 & 4;
        if (r11 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Modifier r14 = r75;
    L35:
        int r15 = r96 & 8;
        int r16 = 2048;
        if (r15 == 0) goto L39;
        r7 = r7 | 3072;
    L46:
        int r18 = r96 & 16;
        int r19 = 8192;
        if (r18 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        boolean r6 = r77;
    L58:
        if ((r94 & 196608) != 0) goto L66;
        TextStyle r9 = r78;
        if ((r96 & 32) == 0) goto L62;
    L64:
        int r22 = 65536;
    L65:
        r7 = r7 | r22;
    L67:
        int r23 = r96 & 64;
        if (r23 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r79;
    L77:
        int r12 = r96 & 128;
        if (r12 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r13 = r80;
    L87:
        int r0 = r96 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r96 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r96 & 1024;
        if (r2 == 0) goto L113;
        int r20 = r95 | 6;
    L120:
        int r4 = r96 & 2048;
        if (r4 == 0) goto L124;
        r20 = r20 | 48;
    L131:
        int r5 = r20;
        int r8 = r96 & 4096;
        if (r8 == 0) goto L134;
        int r21 = r5 | 384;
    L143:
        if ((r95 & 3072) != 0) goto L153;
        if ((r96 & 8192) != 0) goto L150;
        if (r3.changed(r86) == false) goto L150;
    L151:
        r21 = r21 | r16;
    L150:
        r16 = 1024;
    L153:
        int r17 = r21;
        int r24 = r96 & 16384;
        if (r24 == 0) goto L156;
        int r110 = r17 | 24576;
    L164:
        if ((r95 & 196608) != 0) goto L173;
        if ((r96 & 32768) == 0) goto L168;
    L170:
        int r111 = 65536;
    L171:
        r110 = r110 | r111;
        goto L173
    L168:
        if (r3.changed(r88) == false) goto L170;
        r111 = 131072;
    L173:
        int r112 = r96 & 65536;
        if (r112 == 0) goto L177;
        r110 = r110 | 1572864;
    L183:
        int r25 = r96 & 131072;
        if (r25 == 0) goto L187;
        r110 = r110 | 12582912;
    L194:
        if ((r95 & 100663296) != 0) goto L204;
        if ((r96 & 262144) == 0) goto L198;
    L200:
        int r26 = 33554432;
    L201:
        r110 = r110 | r26;
        goto L204
    L198:
        if (r3.changed(r91) == false) goto L200;
        r26 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L204:
        if ((r95 & 805306368) != 0) goto L213;
        if ((r96 & 524288) == 0) goto L208;
    L210:
        int r27 = 268435456;
    L211:
        r110 = r110 | r27;
        goto L213
    L208:
        if (r3.changed(r92) == false) goto L210;
        r27 = 536870912;
    L213:
        int r28 = r110;
        if ((r7 & 306783379) == 306783378) goto L216;
    L219:
        boolean r29 = true;
    L221:
        if (r3.shouldExecute(r29, r7 & 1) == false) goto L323;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "329@17865L7,342@18509L14,343@18573L17");
        if ((r94 & 1) != 0) goto L225;
    L243:
        if (r11 == 0) goto L245;
        Modifier r30 = (Modifier) Modifier.Companion;
    L246:
        if (r15 == 0) goto L248;
        boolean r53 = true;
    L249:
        if (r18 == 0) goto L251;
        boolean r54 = false;
    L253:
        if ((r96 & 32) == 0) goto L255;
        CompositionLocal r31 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r32 = r3.consume(r31);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r55 = (TextStyle) r32;
    L256:
        int r56 = r7;
        if (r23 == 0) goto L259;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L260:
        if (r12 == 0) goto L262;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L263:
        if (r0 == 0) goto L265;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L266:
        if (r1 == 0) goto L268;
        Function2<? super Composer, ? super Integer, Unit> r60 = null;
    L269:
        if (r2 == 0) goto L271;
        boolean r61 = false;
    L272:
        if (r4 == 0) goto L274;
        VisualTransformation r62 = VisualTransformation.Companion.getNone();
    L275:
        if (r8 == 0) goto L277;
        KeyboardOptions r63 = KeyboardOptions.Companion.getDefault();
    L279:
        if ((r96 & 8192) == 0) goto L281;
        int r33 = r28 & (-7169);
        KeyboardActions r34 = new KeyboardActions(null, null, null, null, null, null, 63, null);
    L282:
        if (r24 == 0) goto L284;
        boolean r64 = false;
    L286:
        if ((32768 & r96) == 0) goto L291;
        if (r64 == false) goto L289;
        int r35 = 1;
    L290:
        r33 = r33 & (-458753);
        int r65 = r35;
    L292:
        if (r112 == 0) goto L294;
        int r66 = 1;
    L295:
        if (r25 == 0) goto L297;
        MutableInteractionSource r67 = null;
    L299:
        if ((262144 & r96) == 0) goto L301;
        r33 = r33 & (-234881025);
        Shape r68 = TextFieldDefaults.INSTANCE.getTextFieldShape(r3, 6);
    L302:
        int r69 = r33;
        if ((r96 & 524288) == 0) goto L305;
        TextFieldColors r36 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r37 = r3;
        int r38 = r69 & (-1879048193);
        KeyboardActions r113 = r34;
        r14 = r30;
        boolean r39 = r53;
        boolean r40 = r54;
        TextStyle r41 = r55;
        int r42 = r56;
        VisualTransformation r114 = r62;
        KeyboardOptions r115 = r63;
        boolean r116 = r64;
        int r117 = r65;
    L306:
        r37.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L309;
        ComposerKt.traceEventStart(179130848, r42, r38, "androidx.compose.material.TextField (TextField.kt:344)");
    L309:
        if (r67 != null) goto L314;
        r37.startReplaceGroup(2138736091);
        ComposerKt.sourceInformation(r37, "346@18677L39");
        ComposerKt.sourceInformationMarkerStart(r37, 346086151, "CC(remember):TextField.kt#9igjgp");
        Object r43 = r37.rememberedValue();
        if (r43 != Composer.Companion.getEmpty()) goto L313;
        r43 = InteractionSourceKt.MutableInteractionSource();
        r37.updateRememberedValue(r43);
    L313:
        MutableInteractionSource r44 = (MutableInteractionSource) r43;
        ComposerKt.sourceInformationMarkerEnd(r37);
        r37.endReplaceGroup();
    L315:
        r37.startReplaceGroup(346091246);
        ComposerKt.sourceInformation(r37, "*348@18856L18");
        long r118 = r41.getColor-0d7_KjU();
        if (r118 != 16) goto L319;
        r118 = ((Color) r36.textColor(r39, r37, ((r42 >> 9) & 14) | ((r38 >> 24) & 112)).getValue()).unbox-impl();
    L319:
        r37.endReplaceGroup();
        TextStyle r45 = r41.merge(new TextStyle(r118, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        final TextFieldColors r810 = r36;
        final boolean r710 = r39;
        Modifier r711 = r14;
        final boolean r712 = r61;
        TextStyle r811 = r41;
        Modifier r46 = SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m2557indicatorLinegv0btCI$default(TextFieldDefaults.INSTANCE, r711, r710, r712, r44, r810, 0.0f, 0.0f, 48, null), r712, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r37, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM());
        Color r47 = (Color) r810.cursorColor(r712, r37, (r38 & 14) | ((r38 >> 24) & 112)).getValue();
        final MutableInteractionSource r812 = r44;
        final boolean r713 = r116;
        final VisualTransformation r714 = r114;
        final Function2<? super Composer, ? super Integer, Unit> r813 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r814 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r815 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r816 = r60;
        final Shape r817 = r68;
        int r48 = r38 << 12;
        Composer r210 = r37;
        int r119 = r66;
        BasicTextFieldKt.BasicTextField(r73, r74, r46, r710, r40, r45, r115, r113, r116, r117, r119, r114, null, r812, new SolidColor(r47.unbox-impl(), null), ComposableLambdaKt.rememberComposableLambda(-83351293, true, new AnonymousClass3(r73, r710, r713, r714, r812, r712, r813, r814, r815, r816, r817, r810), r37, 54), r210, ((((r42 & 64638) | (3670016 & r48)) | (29360128 & r48)) | (234881024 & r48)) | (r48 & 1879048192), (((r38 >> 18) & 14) | 196608) | (r38 & 112), 4096);
        Composer r49 = r210;
        if (ComposerKt.isTraceInProgress() == false) goto L322;
        ComposerKt.traceEventEnd();
    L322:
        VisualTransformation r50 = r114;
        final boolean r120 = r116;
        final VisualTransformation r121 = r50;
        final TextStyle r51 = r811;
        final TextFieldColors r211 = r810;
        final boolean r52 = r40;
        final int r122 = r117;
        final int r123 = r119;
        final Modifier r70 = r711;
        final boolean r71 = r710;
        final Function2<? super Composer, ? super Integer, Unit> r72 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r97 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r98 = r59;
        final MutableInteractionSource r124 = r67;
        final Shape r125 = r68;
        final KeyboardOptions r126 = r115;
        final KeyboardActions r127 = r113;
        final Function2<? super Composer, ? super Integer, Unit> r128 = r60;
        final boolean r129 = r712;
    L324:
        ScopeUpdateScope r99 = r49.endRestartGroup();
        if (r99 == null) goto L328;
        r99.updateScope(new TextFieldKt$$ExternalSyntheticLambda1(r73, r74, r70, r71, r52, r51, r72, r97, r98, r128, r129, r121, r126, r127, r120, r122, r123, r124, r125, r211, r94, r95, r96));
        return;
    L328:
        return;
    L314:
        r37.startReplaceGroup(346085500);
        r37.endReplaceGroup();
        r44 = r67;
        goto L315
    L305:
        r37 = r3;
        r36 = r92;
        r113 = r34;
        r14 = r30;
        r39 = r53;
        r40 = r54;
        r41 = r55;
        r42 = r56;
        r114 = r62;
        r115 = r63;
        r116 = r64;
        r117 = r65;
        r38 = r69;
        goto L306
    L301:
        r68 = r91;
        goto L302
    L297:
        r67 = r90;
        goto L299
    L294:
        r66 = r89;
        goto L295
    L289:
        r35 = Integer.MAX_VALUE;
        goto L290
    L291:
        r65 = r88;
        goto L292
    L284:
        r64 = r87;
        goto L286
    L281:
        r33 = r28;
        r34 = r86;
        goto L282
    L277:
        r63 = r85;
        goto L279
    L274:
        r62 = r84;
        goto L275
    L271:
        r61 = r83;
        goto L272
    L268:
        r60 = r82;
        goto L269
    L265:
        r59 = r81;
        goto L266
    L262:
        r58 = r13;
        goto L263
    L259:
        r57 = r10;
        goto L260
    L255:
        r55 = r9;
        goto L256
    L251:
        r54 = r6;
        goto L253
    L248:
        r53 = r76;
        goto L249
    L245:
        r30 = r14;
        goto L246
    L225:
        if (r3.getDefaultsInvalid() == true) goto L243;
        r3.skipToGroupEnd();
        if ((r96 & 32) == 0) goto L231;
        r7 = r7 & (-458753);
    L231:
        if ((r96 & 8192) == 0) goto L234;
        r28 = r28 & (-7169);
    L234:
        if ((32768 & r96) == 0) goto L237;
        r28 = r28 & (-458753);
    L237:
        if ((262144 & r96) == 0) goto L240;
        r28 = r28 & (-234881025);
    L240:
        if ((r96 & 524288) == 0) goto L242;
        r28 = r28 & (-1879048193);
    L242:
        r37 = r3;
        r59 = r81;
        r60 = r82;
        r61 = r83;
        r114 = r84;
        r113 = r86;
        r116 = r87;
        r66 = r89;
        r67 = r90;
        r68 = r91;
        r36 = r92;
        r40 = r6;
        r42 = r7;
        r57 = r10;
        r58 = r13;
        r39 = r76;
        r115 = r85;
        r117 = r88;
        r38 = r28;
        r41 = r9;
        goto L306
    L323:
        r49 = r3;
        r49.skipToGroupEnd();
        r71 = r76;
        r129 = r83;
        r121 = r84;
        r120 = r87;
        r122 = r88;
        r123 = r89;
        r124 = r90;
        r125 = r91;
        r211 = r92;
        r52 = r6;
        r51 = r9;
        r72 = r10;
        r97 = r13;
        r70 = r14;
        r98 = r81;
        r128 = r82;
        r126 = r85;
        r127 = r86;
        goto L324
    L216:
        if ((306783379 & r28) != 306783378) goto L219;
        r29 = false;
        goto L221
    L187:
        if ((r95 & 12582912) != 0) goto L194;
        if (r3.changed(r90) == false) goto L191;
        int r212 = 8388608;
    L192:
        r110 = r110 | r212;
        goto L194
    L191:
        r212 = 4194304;
        goto L192
    L177:
        if ((r95 & 1572864) != 0) goto L183;
        if (r3.changed(r89) == false) goto L181;
        int r213 = 1048576;
    L182:
        r110 = r110 | r213;
        goto L183
    L181:
        r213 = 524288;
        goto L182
    L156:
        r110 = r17;
        if ((r95 & 24576) != 0) goto L164;
        if (r3.changed(r87) == false) goto L161;
        r19 = 16384;
    L161:
        r110 = r110 | r19;
        goto L164
    L134:
        r21 = r5;
        if ((r95 & 384) != 0) goto L143;
        if (r3.changed(r85) == false) goto L139;
        int r214 = 256;
    L140:
        r21 = r21 | r214;
        goto L143
    L139:
        r214 = 128;
        goto L140
    L124:
        if ((r95 & 48) != 0) goto L131;
        if (r3.changed(r84) == false) goto L128;
        int r215 = 32;
    L129:
        r20 = r20 | r215;
        goto L131
    L128:
        r215 = 16;
        goto L129
    L113:
        if ((r95 & 6) == 0) goto L115;
        r20 = r95;
        goto L120
    L115:
        if (r3.changed(r83) == false) goto L117;
        int r216 = 4;
    L118:
        r20 = r95 | r216;
        goto L120
    L117:
        r216 = 2;
        goto L118
    L102:
        if ((r94 & 805306368) != 0) goto L109;
        if (r3.changedInstance(r82) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r94 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r81) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r13 = r80;
        if ((r94 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r13) == false) goto L85;
        int r217 = 8388608;
    L86:
        r7 = r7 | r217;
        goto L87
    L85:
        r217 = 4194304;
        goto L86
    L70:
        r10 = r79;
        if ((r94 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r218 = 1048576;
    L76:
        r7 = r7 | r218;
        goto L77
    L75:
        r218 = 524288;
        goto L76
    L62:
        if (r3.changed(r9) == false) goto L64;
        r22 = 131072;
        goto L65
    L66:
        r9 = r78;
        goto L67
    L50:
        if ((r94 & 24576) != 0) goto L56;
        r6 = r77;
        if (r3.changed(r6) == false) goto L54;
        int r219 = 16384;
    L55:
        r7 = r7 | r219;
        goto L58
    L54:
        r219 = 8192;
        goto L55
    L39:
        if ((r94 & 3072) != 0) goto L46;
        if (r3.changed(r76) == false) goto L43;
        int r130 = 2048;
    L44:
        r7 = r7 | r130;
        goto L46
    L43:
        r130 = 1024;
        goto L44
    L28:
        if ((r94 & 384) != 0) goto L34;
        r14 = r75;
        if (r3.changed(r14) == false) goto L32;
        int r131 = 256;
    L33:
        r7 = r7 | r131;
        goto L35
    L32:
        r131 = 128;
        goto L33
    L17:
        if ((r94 & 48) != 0) goto L24;
        if (r3.changedInstance(r74) == false) goto L21;
        int r132 = 32;
    L22:
        r7 = r7 | r132;
        goto L24
    L21:
        r132 = 16;
        goto L22
    L6:
        if ((r94 & 6) == 0) goto L8;
        r7 = r94;
        goto L14
    L8:
        if (r3.changed(r73) == false) goto L10;
        int r100 = 4;
    L11:
        r7 = r100 | r94;
        goto L14
    L10:
        r100 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    public static final /* synthetic */ void TextField(final String r71, final Function1 r72, Modifier r73, boolean r74, boolean r75, TextStyle r76, Function2 r77, Function2 r78, Function2 r79, Function2 r80, boolean r81, VisualTransformation r82, KeyboardOptions r83, KeyboardActions r84, boolean r85, int r86, MutableInteractionSource r87, Shape r88, TextFieldColors r89, Composer r90, final int r91, final int r92, final int r93) {
        Composer r3 = r90.startRestartGroup(378210749);
        ComposerKt.sourceInformation(r3, "C(TextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,interactionSource,shape,colors)422@21837L409:TextField.kt#jmzs0o");
        if ((r93 & 1) == 0) goto L6;
        int r7 = r91 | 6;
    L14:
        if ((r93 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r11 = r93 & 4;
        if (r11 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Modifier r14 = r73;
    L35:
        int r15 = r93 & 8;
        int r16 = 2048;
        if (r15 == 0) goto L39;
        r7 = r7 | 3072;
    L45:
        boolean r5 = r74;
    L46:
        int r18 = r93 & 16;
        int r19 = 16384;
        if (r18 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        boolean r6 = r75;
    L58:
        if ((r91 & 196608) != 0) goto L66;
        TextStyle r9 = r76;
        if ((r93 & 32) == 0) goto L62;
    L64:
        int r26 = 65536;
    L65:
        r7 = r7 | r26;
    L67:
        int r27 = r93 & 64;
        if (r27 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2 r10 = r77;
    L77:
        int r12 = r93 & 128;
        if (r12 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2 r13 = r78;
    L87:
        int r0 = r93 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r93 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r93 & 1024;
        if (r2 == 0) goto L113;
        int r21 = r92 | 6;
    L120:
        int r4 = r93 & 2048;
        if (r4 == 0) goto L124;
        r21 = r21 | 48;
    L131:
        int r8 = r21;
        int r17 = r93 & 4096;
        if (r17 == 0) goto L134;
        int r22 = r8 | 384;
    L143:
        if ((r92 & 3072) != 0) goto L153;
        if ((r93 & 8192) != 0) goto L150;
        if (r3.changed(r84) == false) goto L150;
    L151:
        r22 = r22 | r16;
    L150:
        r16 = 1024;
    L153:
        int r20 = r22;
        int r23 = r93 & 16384;
        if (r23 == 0) goto L156;
        int r110 = r20 | 24576;
    L164:
        int r111 = r93 & 32768;
        if (r111 == 0) goto L168;
        r110 = r110 | 196608;
    L174:
        int r24 = r93 & 65536;
        if (r24 == 0) goto L178;
        r110 = r110 | 1572864;
    L185:
        if ((r92 & 12582912) != 0) goto L195;
        if ((r93 & 131072) == 0) goto L189;
    L191:
        int r25 = 4194304;
    L192:
        r110 = r110 | r25;
        goto L195
    L189:
        if (r3.changed(r88) == false) goto L191;
        r25 = 8388608;
    L195:
        if ((r92 & 100663296) != 0) goto L204;
        if ((r93 & 262144) == 0) goto L199;
    L201:
        int r28 = 33554432;
    L202:
        r110 = r110 | r28;
        goto L204
    L199:
        if (r3.changed(r89) == false) goto L201;
        r28 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L204:
        int r29 = r110;
        if ((r7 & 306783379) == 306783378) goto L207;
    L210:
        boolean r30 = true;
    L212:
        if (r3.shouldExecute(r30, r7 & 1) == false) goto L297;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "406@21049L7,417@21603L39,419@21685L6,420@21810L17");
        if ((r91 & 1) != 0) goto L216;
    L231:
        if (r11 == 0) goto L233;
        Modifier r31 = (Modifier) Modifier.Companion;
    L234:
        if (r15 == 0) goto L236;
        boolean r53 = true;
    L237:
        if (r18 == 0) goto L239;
        boolean r54 = false;
    L241:
        if ((r93 & 32) == 0) goto L243;
        CompositionLocal r32 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r33 = r3.consume(r32);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r55 = (TextStyle) r33;
    L244:
        int r56 = r7;
        if (r27 == 0) goto L247;
        Function2 r57 = null;
    L248:
        if (r12 == 0) goto L250;
        Function2 r58 = null;
    L251:
        if (r0 == 0) goto L253;
        Function2 r59 = null;
    L254:
        if (r1 == 0) goto L256;
        Function2 r60 = null;
    L257:
        if (r2 == 0) goto L259;
        boolean r61 = false;
    L260:
        if (r4 == 0) goto L262;
        VisualTransformation r62 = VisualTransformation.Companion.getNone();
    L263:
        if (r17 == 0) goto L265;
        KeyboardOptions r63 = KeyboardOptions.Companion.getDefault();
    L267:
        if ((r93 & 8192) == 0) goto L269;
        int r34 = r29 & (-7169);
        KeyboardActions r35 = new KeyboardActions(null, null, null, null, null, null, 63, null);
    L270:
        if (r23 == 0) goto L272;
        boolean r64 = false;
    L273:
        if (r111 == 0) goto L275;
        int r65 = Integer.MAX_VALUE;
    L276:
        if (r24 == 0) goto L281;
        ComposerKt.sourceInformationMarkerStart(r3, -1611661404, "CC(remember):TextField.kt#9igjgp");
        Object r36 = r3.rememberedValue();
        if (r36 != Composer.Companion.getEmpty()) goto L280;
        r36 = InteractionSourceKt.MutableInteractionSource();
        r3.updateRememberedValue(r36);
    L280:
        ComposerKt.sourceInformationMarkerEnd(r3);
        MutableInteractionSource r66 = (MutableInteractionSource) r36;
    L283:
        if ((r93 & 131072) == 0) goto L285;
        r34 = r34 & (-29360129);
        Shape r67 = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(r3, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
    L286:
        int r68 = r34;
        if ((262144 & r93) == 0) goto L289;
        Composer r47 = r3;
        KeyboardActions r112 = r35;
        Modifier r37 = r31;
        TextFieldColors r210 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r47, 0, 0, 48, 2097151);
        r29 = r68 & (-234881025);
        boolean r38 = r53;
        boolean r39 = r54;
        r9 = r55;
        int r40 = r56;
        r10 = r57;
        Function2 r113 = r58;
        Function2 r114 = r59;
        Function2 r115 = r60;
        boolean r116 = r61;
        VisualTransformation r117 = r62;
        KeyboardOptions r118 = r63;
        boolean r119 = r64;
        int r120 = r65;
        MutableInteractionSource r211 = r66;
        Shape r212 = r67;
    L290:
        r47.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L293;
        ComposerKt.traceEventStart(378210749, r40, r29, "androidx.compose.material.TextField (TextField.kt:421)");
    L293:
        int r213 = r40 & 2147483646;
        int r41 = ((((((r29 & 14) | 1572864) | (r29 & 112)) | (r29 & 896)) | (r29 & 7168)) | (57344 & r29)) | (458752 & r29);
        int r42 = r29 << 3;
        TextField(r71, r72, r37, r38, r39, r9, r10, r113, r114, r115, r116, r117, r118, r112, r119, r120, 1, r211, r212, r210, r47, r213, ((r41 | (29360128 & r42)) | (234881024 & r42)) | (r42 & 1879048192), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L296;
        ComposerKt.traceEventEnd();
    L296:
        final Modifier r43 = r37;
        final boolean r44 = r38;
        final boolean r45 = r39;
        final TextStyle r46 = r9;
        final Function2 r48 = r10;
        final Function2 r49 = r113;
        final Function2 r50 = r114;
        final Function2 r121 = r115;
        final boolean r122 = r116;
        final VisualTransformation r123 = r117;
        final KeyboardOptions r124 = r118;
        final KeyboardActions r125 = r112;
        final boolean r126 = r119;
        final int r127 = r120;
        final MutableInteractionSource r128 = r211;
        final Shape r129 = r212;
        final TextFieldColors r130 = r210;
    L298:
        ScopeUpdateScope r51 = r47.endRestartGroup();
        if (r51 == null) goto L302;
        r51.updateScope(new TextFieldKt$$ExternalSyntheticLambda4(r71, r72, r43, r44, r45, r46, r48, r49, r50, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r91, r92, r93));
        return;
    L302:
        return;
    L289:
        r47 = r3;
        r210 = r89;
        r112 = r35;
        r37 = r31;
        r38 = r53;
        r39 = r54;
        r9 = r55;
        r40 = r56;
        r10 = r57;
        r113 = r58;
        r114 = r59;
        r115 = r60;
        r116 = r61;
        r117 = r62;
        r118 = r63;
        r119 = r64;
        r120 = r65;
        r211 = r66;
        r212 = r67;
        r29 = r68;
        goto L290
    L285:
        r67 = r88;
        goto L286
    L281:
        r66 = r87;
        goto L283
    L275:
        r65 = r86;
        goto L276
    L272:
        r64 = r85;
        goto L273
    L269:
        r34 = r29;
        r35 = r84;
        goto L270
    L265:
        r63 = r83;
        goto L267
    L262:
        r62 = r82;
        goto L263
    L259:
        r61 = r81;
        goto L260
    L256:
        r60 = r80;
        goto L257
    L253:
        r59 = r79;
        goto L254
    L250:
        r58 = r13;
        goto L251
    L247:
        r57 = r10;
        goto L248
    L243:
        r55 = r9;
        goto L244
    L239:
        r54 = r6;
        goto L241
    L236:
        r53 = r5;
        goto L237
    L233:
        r31 = r14;
        goto L234
    L216:
        if (r3.getDefaultsInvalid() == true) goto L231;
        r3.skipToGroupEnd();
        if ((r93 & 32) == 0) goto L222;
        r7 = r7 & (-458753);
    L222:
        if ((r93 & 8192) == 0) goto L225;
        r29 = r29 & (-7169);
    L225:
        if ((r93 & 131072) == 0) goto L228;
        r29 = r29 & (-29360129);
    L228:
        if ((262144 & r93) == 0) goto L230;
        r29 = r29 & (-234881025);
    L230:
        r114 = r79;
        r117 = r82;
        r118 = r83;
        r112 = r84;
        r119 = r85;
        r120 = r86;
        r211 = r87;
        r212 = r88;
        r210 = r89;
        r47 = r3;
        r39 = r6;
        r40 = r7;
        r113 = r13;
        r37 = r14;
        r115 = r80;
        r116 = r81;
        r38 = r5;
        goto L290
    L297:
        r47 = r3;
        r47.skipToGroupEnd();
        r122 = r81;
        r123 = r82;
        r126 = r85;
        r127 = r86;
        r128 = r87;
        r129 = r88;
        r130 = r89;
        r44 = r5;
        r45 = r6;
        r46 = r9;
        r48 = r10;
        r49 = r13;
        r43 = r14;
        r50 = r79;
        r121 = r80;
        r124 = r83;
        r125 = r84;
        goto L298
    L207:
        if ((38347923 & r29) != 38347922) goto L210;
        r30 = false;
        goto L212
    L178:
        if ((r92 & 1572864) != 0) goto L185;
        if (r3.changed(r87) == false) goto L182;
        int r214 = 1048576;
    L183:
        r110 = r110 | r214;
        goto L185
    L182:
        r214 = 524288;
        goto L183
    L168:
        if ((r92 & 196608) != 0) goto L174;
        if (r3.changed(r86) == false) goto L172;
        int r215 = 131072;
    L173:
        r110 = r110 | r215;
        goto L174
    L172:
        r215 = 65536;
        goto L173
    L156:
        r110 = r20;
        if ((r92 & 24576) != 0) goto L164;
        if (r3.changed(r85) == true) goto L162;
        r19 = 8192;
    L162:
        r110 = r110 | r19;
        goto L164
    L134:
        r22 = r8;
        if ((r92 & 384) != 0) goto L143;
        if (r3.changed(r83) == false) goto L139;
        int r216 = 256;
    L140:
        r22 = r22 | r216;
        goto L143
    L139:
        r216 = 128;
        goto L140
    L124:
        if ((r92 & 48) != 0) goto L131;
        if (r3.changed(r82) == false) goto L128;
        int r217 = 32;
    L129:
        r21 = r21 | r217;
        goto L131
    L128:
        r217 = 16;
        goto L129
    L113:
        if ((r92 & 6) == 0) goto L115;
        r21 = r92;
        goto L120
    L115:
        if (r3.changed(r81) == false) goto L117;
        int r218 = 4;
    L118:
        r21 = r92 | r218;
        goto L120
    L117:
        r218 = 2;
        goto L118
    L102:
        if ((r91 & 805306368) != 0) goto L109;
        if (r3.changedInstance(r80) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r91 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r79) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r13 = r78;
        if ((r91 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r13) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r77;
        if ((r91 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r219 = 1048576;
    L76:
        r7 = r7 | r219;
        goto L77
    L75:
        r219 = 524288;
        goto L76
    L62:
        if (r3.changed(r9) == false) goto L64;
        r26 = 131072;
        goto L65
    L66:
        r9 = r76;
        goto L67
    L50:
        if ((r91 & 24576) != 0) goto L56;
        r6 = r75;
        if (r3.changed(r6) == false) goto L54;
        int r220 = 16384;
    L55:
        r7 = r7 | r220;
        goto L58
    L54:
        r220 = 8192;
        goto L55
    L39:
        if ((r91 & 3072) != 0) goto L45;
        r5 = r74;
        if (r3.changed(r5) == false) goto L43;
        int r131 = 2048;
    L44:
        r7 = r7 | r131;
        goto L46
    L43:
        r131 = 1024;
        goto L44
    L28:
        if ((r91 & 384) != 0) goto L34;
        r14 = r73;
        if (r3.changed(r14) == false) goto L32;
        int r132 = 256;
    L33:
        r7 = r7 | r132;
        goto L35
    L32:
        r132 = 128;
        goto L33
    L17:
        if ((r91 & 48) != 0) goto L24;
        if (r3.changedInstance(r72) == false) goto L21;
        int r133 = 32;
    L22:
        r7 = r7 | r133;
        goto L24
    L21:
        r133 = 16;
        goto L22
    L6:
        if ((r91 & 6) == 0) goto L8;
        r7 = r91;
        goto L14
    L8:
        if (r3.changed(r71) == false) goto L10;
        int r52 = 4;
    L11:
        r7 = r52 | r91;
        goto L14
    L10:
        r52 = 2;
        goto L11
    }

    public static final void TextField(final TextFieldValue r73, final Function1<? super TextFieldValue, Unit> r74, Modifier r75, boolean r76, boolean r77, TextStyle r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, Function2<? super Composer, ? super Integer, Unit> r81, Function2<? super Composer, ? super Integer, Unit> r82, boolean r83, VisualTransformation r84, KeyboardOptions r85, KeyboardActions r86, boolean r87, int r88, int r89, MutableInteractionSource r90, Shape r91, TextFieldColors r92, Composer r93, final int r94, final int r95, final int r96) {
        Composer r3 = r93.startRestartGroup(-1470183117);
        ComposerKt.sourceInformation(r3, "C(TextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,interactionSource,shape,colors)546@28465L38,555@28849L20,564@29203L792,541@28262L1740:TextField.kt#jmzs0o");
        if ((r96 & 1) == 0) goto L6;
        int r7 = r94 | 6;
    L14:
        if ((r96 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r11 = r96 & 4;
        if (r11 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Modifier r14 = r75;
    L35:
        int r15 = r96 & 8;
        int r16 = 2048;
        if (r15 == 0) goto L39;
        r7 = r7 | 3072;
    L46:
        int r18 = r96 & 16;
        int r19 = 8192;
        if (r18 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        boolean r6 = r77;
    L58:
        if ((r94 & 196608) != 0) goto L66;
        TextStyle r9 = r78;
        if ((r96 & 32) == 0) goto L62;
    L64:
        int r22 = 65536;
    L65:
        r7 = r7 | r22;
    L67:
        int r23 = r96 & 64;
        if (r23 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r79;
    L77:
        int r12 = r96 & 128;
        if (r12 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r13 = r80;
    L87:
        int r0 = r96 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r96 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r96 & 1024;
        if (r2 == 0) goto L113;
        int r20 = r95 | 6;
    L120:
        int r4 = r96 & 2048;
        if (r4 == 0) goto L124;
        r20 = r20 | 48;
    L131:
        int r5 = r20;
        int r8 = r96 & 4096;
        if (r8 == 0) goto L134;
        int r21 = r5 | 384;
    L143:
        if ((r95 & 3072) != 0) goto L153;
        if ((r96 & 8192) != 0) goto L150;
        if (r3.changed(r86) == false) goto L150;
    L151:
        r21 = r21 | r16;
    L150:
        r16 = 1024;
    L153:
        int r17 = r21;
        int r24 = r96 & 16384;
        if (r24 == 0) goto L156;
        int r110 = r17 | 24576;
    L164:
        if ((r95 & 196608) != 0) goto L173;
        if ((r96 & 32768) == 0) goto L168;
    L170:
        int r111 = 65536;
    L171:
        r110 = r110 | r111;
        goto L173
    L168:
        if (r3.changed(r88) == false) goto L170;
        r111 = 131072;
    L173:
        int r112 = r96 & 65536;
        if (r112 == 0) goto L177;
        r110 = r110 | 1572864;
    L183:
        int r25 = r96 & 131072;
        if (r25 == 0) goto L187;
        r110 = r110 | 12582912;
    L194:
        if ((r95 & 100663296) != 0) goto L204;
        if ((r96 & 262144) == 0) goto L198;
    L200:
        int r26 = 33554432;
    L201:
        r110 = r110 | r26;
        goto L204
    L198:
        if (r3.changed(r91) == false) goto L200;
        r26 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L204:
        if ((r95 & 805306368) != 0) goto L213;
        if ((r96 & 524288) == 0) goto L208;
    L210:
        int r27 = 268435456;
    L211:
        r110 = r110 | r27;
        goto L213
    L208:
        if (r3.changed(r92) == false) goto L210;
        r27 = 536870912;
    L213:
        int r28 = r110;
        if ((r7 & 306783379) == 306783378) goto L216;
    L219:
        boolean r29 = true;
    L221:
        if (r3.shouldExecute(r29, r7 & 1) == false) goto L323;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "519@27167L7,532@27811L14,533@27875L17");
        if ((r94 & 1) != 0) goto L225;
    L243:
        if (r11 == 0) goto L245;
        Modifier r30 = (Modifier) Modifier.Companion;
    L246:
        if (r15 == 0) goto L248;
        boolean r53 = true;
    L249:
        if (r18 == 0) goto L251;
        boolean r54 = false;
    L253:
        if ((r96 & 32) == 0) goto L255;
        CompositionLocal r31 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r32 = r3.consume(r31);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r55 = (TextStyle) r32;
    L256:
        int r56 = r7;
        if (r23 == 0) goto L259;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L260:
        if (r12 == 0) goto L262;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L263:
        if (r0 == 0) goto L265;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L266:
        if (r1 == 0) goto L268;
        Function2<? super Composer, ? super Integer, Unit> r60 = null;
    L269:
        if (r2 == 0) goto L271;
        boolean r61 = false;
    L272:
        if (r4 == 0) goto L274;
        VisualTransformation r62 = VisualTransformation.Companion.getNone();
    L275:
        if (r8 == 0) goto L277;
        KeyboardOptions r63 = KeyboardOptions.Companion.getDefault();
    L279:
        if ((r96 & 8192) == 0) goto L281;
        int r33 = r28 & (-7169);
        KeyboardActions r34 = new KeyboardActions(null, null, null, null, null, null, 63, null);
    L282:
        if (r24 == 0) goto L284;
        boolean r64 = false;
    L286:
        if ((32768 & r96) == 0) goto L291;
        if (r64 == false) goto L289;
        int r35 = 1;
    L290:
        r33 = r33 & (-458753);
        int r65 = r35;
    L292:
        if (r112 == 0) goto L294;
        int r66 = 1;
    L295:
        if (r25 == 0) goto L297;
        MutableInteractionSource r67 = null;
    L299:
        if ((262144 & r96) == 0) goto L301;
        r33 = r33 & (-234881025);
        Shape r68 = TextFieldDefaults.INSTANCE.getTextFieldShape(r3, 6);
    L302:
        int r69 = r33;
        if ((r96 & 524288) == 0) goto L305;
        TextFieldColors r36 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r37 = r3;
        int r38 = r69 & (-1879048193);
        KeyboardActions r113 = r34;
        r14 = r30;
        boolean r39 = r53;
        boolean r40 = r54;
        TextStyle r41 = r55;
        int r42 = r56;
        VisualTransformation r114 = r62;
        KeyboardOptions r115 = r63;
        boolean r116 = r64;
        int r117 = r65;
    L306:
        r37.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L309;
        ComposerKt.traceEventStart(-1470183117, r42, r38, "androidx.compose.material.TextField (TextField.kt:534)");
    L309:
        if (r67 != null) goto L314;
        r37.startReplaceGroup(1852286888);
        ComposerKt.sourceInformation(r37, "536@27979L39");
        ComposerKt.sourceInformationMarkerStart(r37, 198298522, "CC(remember):TextField.kt#9igjgp");
        Object r43 = r37.rememberedValue();
        if (r43 != Composer.Companion.getEmpty()) goto L313;
        r43 = InteractionSourceKt.MutableInteractionSource();
        r37.updateRememberedValue(r43);
    L313:
        MutableInteractionSource r44 = (MutableInteractionSource) r43;
        ComposerKt.sourceInformationMarkerEnd(r37);
        r37.endReplaceGroup();
    L315:
        r37.startReplaceGroup(198303617);
        ComposerKt.sourceInformation(r37, "*538@28158L18");
        long r118 = r41.getColor-0d7_KjU();
        if (r118 != 16) goto L319;
        r118 = ((Color) r36.textColor(r39, r37, ((r42 >> 9) & 14) | ((r38 >> 24) & 112)).getValue()).unbox-impl();
    L319:
        r37.endReplaceGroup();
        TextStyle r45 = r41.merge(new TextStyle(r118, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        final TextFieldColors r810 = r36;
        final boolean r710 = r39;
        Modifier r711 = r14;
        final boolean r712 = r61;
        TextStyle r811 = r41;
        Modifier r46 = SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m2557indicatorLinegv0btCI$default(TextFieldDefaults.INSTANCE, r711, r710, r712, r44, r810, 0.0f, 0.0f, 48, null), r712, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r37, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM());
        Color r47 = (Color) r810.cursorColor(r712, r37, (r38 & 14) | ((r38 >> 24) & 112)).getValue();
        final MutableInteractionSource r812 = r44;
        final boolean r713 = r116;
        final VisualTransformation r714 = r114;
        final Function2<? super Composer, ? super Integer, Unit> r813 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r814 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r815 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r816 = r60;
        final Shape r817 = r68;
        int r48 = r38 << 12;
        Composer r210 = r37;
        int r119 = r66;
        BasicTextFieldKt.BasicTextField(r73, r74, r46, r710, r40, r45, r115, r113, r116, r117, r119, r114, null, r812, new SolidColor(r47.unbox-impl(), null), ComposableLambdaKt.rememberComposableLambda(1565379926, true, new AnonymousClass7(r73, r710, r713, r714, r812, r712, r813, r814, r815, r816, r817, r810), r37, 54), r210, ((((r42 & 64638) | (3670016 & r48)) | (29360128 & r48)) | (234881024 & r48)) | (r48 & 1879048192), (((r38 >> 18) & 14) | 196608) | (r38 & 112), 4096);
        Composer r49 = r210;
        if (ComposerKt.isTraceInProgress() == false) goto L322;
        ComposerKt.traceEventEnd();
    L322:
        VisualTransformation r50 = r114;
        final boolean r120 = r116;
        final VisualTransformation r121 = r50;
        final TextStyle r51 = r811;
        final TextFieldColors r211 = r810;
        final boolean r52 = r40;
        final int r122 = r117;
        final int r123 = r119;
        final Modifier r70 = r711;
        final boolean r71 = r710;
        final Function2<? super Composer, ? super Integer, Unit> r72 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r97 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r98 = r59;
        final MutableInteractionSource r124 = r67;
        final Shape r125 = r68;
        final KeyboardOptions r126 = r115;
        final KeyboardActions r127 = r113;
        final Function2<? super Composer, ? super Integer, Unit> r128 = r60;
        final boolean r129 = r712;
    L324:
        ScopeUpdateScope r99 = r49.endRestartGroup();
        if (r99 == null) goto L328;
        r99.updateScope(new TextFieldKt$$ExternalSyntheticLambda3(r73, r74, r70, r71, r52, r51, r72, r97, r98, r128, r129, r121, r126, r127, r120, r122, r123, r124, r125, r211, r94, r95, r96));
        return;
    L328:
        return;
    L314:
        r37.startReplaceGroup(198297871);
        r37.endReplaceGroup();
        r44 = r67;
        goto L315
    L305:
        r37 = r3;
        r36 = r92;
        r113 = r34;
        r14 = r30;
        r39 = r53;
        r40 = r54;
        r41 = r55;
        r42 = r56;
        r114 = r62;
        r115 = r63;
        r116 = r64;
        r117 = r65;
        r38 = r69;
        goto L306
    L301:
        r68 = r91;
        goto L302
    L297:
        r67 = r90;
        goto L299
    L294:
        r66 = r89;
        goto L295
    L289:
        r35 = Integer.MAX_VALUE;
        goto L290
    L291:
        r65 = r88;
        goto L292
    L284:
        r64 = r87;
        goto L286
    L281:
        r33 = r28;
        r34 = r86;
        goto L282
    L277:
        r63 = r85;
        goto L279
    L274:
        r62 = r84;
        goto L275
    L271:
        r61 = r83;
        goto L272
    L268:
        r60 = r82;
        goto L269
    L265:
        r59 = r81;
        goto L266
    L262:
        r58 = r13;
        goto L263
    L259:
        r57 = r10;
        goto L260
    L255:
        r55 = r9;
        goto L256
    L251:
        r54 = r6;
        goto L253
    L248:
        r53 = r76;
        goto L249
    L245:
        r30 = r14;
        goto L246
    L225:
        if (r3.getDefaultsInvalid() == true) goto L243;
        r3.skipToGroupEnd();
        if ((r96 & 32) == 0) goto L231;
        r7 = r7 & (-458753);
    L231:
        if ((r96 & 8192) == 0) goto L234;
        r28 = r28 & (-7169);
    L234:
        if ((32768 & r96) == 0) goto L237;
        r28 = r28 & (-458753);
    L237:
        if ((262144 & r96) == 0) goto L240;
        r28 = r28 & (-234881025);
    L240:
        if ((r96 & 524288) == 0) goto L242;
        r28 = r28 & (-1879048193);
    L242:
        r37 = r3;
        r59 = r81;
        r60 = r82;
        r61 = r83;
        r114 = r84;
        r113 = r86;
        r116 = r87;
        r66 = r89;
        r67 = r90;
        r68 = r91;
        r36 = r92;
        r40 = r6;
        r42 = r7;
        r57 = r10;
        r58 = r13;
        r39 = r76;
        r115 = r85;
        r117 = r88;
        r38 = r28;
        r41 = r9;
        goto L306
    L323:
        r49 = r3;
        r49.skipToGroupEnd();
        r71 = r76;
        r129 = r83;
        r121 = r84;
        r120 = r87;
        r122 = r88;
        r123 = r89;
        r124 = r90;
        r125 = r91;
        r211 = r92;
        r52 = r6;
        r51 = r9;
        r72 = r10;
        r97 = r13;
        r70 = r14;
        r98 = r81;
        r128 = r82;
        r126 = r85;
        r127 = r86;
        goto L324
    L216:
        if ((306783379 & r28) != 306783378) goto L219;
        r29 = false;
        goto L221
    L187:
        if ((r95 & 12582912) != 0) goto L194;
        if (r3.changed(r90) == false) goto L191;
        int r212 = 8388608;
    L192:
        r110 = r110 | r212;
        goto L194
    L191:
        r212 = 4194304;
        goto L192
    L177:
        if ((r95 & 1572864) != 0) goto L183;
        if (r3.changed(r89) == false) goto L181;
        int r213 = 1048576;
    L182:
        r110 = r110 | r213;
        goto L183
    L181:
        r213 = 524288;
        goto L182
    L156:
        r110 = r17;
        if ((r95 & 24576) != 0) goto L164;
        if (r3.changed(r87) == false) goto L161;
        r19 = 16384;
    L161:
        r110 = r110 | r19;
        goto L164
    L134:
        r21 = r5;
        if ((r95 & 384) != 0) goto L143;
        if (r3.changed(r85) == false) goto L139;
        int r214 = 256;
    L140:
        r21 = r21 | r214;
        goto L143
    L139:
        r214 = 128;
        goto L140
    L124:
        if ((r95 & 48) != 0) goto L131;
        if (r3.changed(r84) == false) goto L128;
        int r215 = 32;
    L129:
        r20 = r20 | r215;
        goto L131
    L128:
        r215 = 16;
        goto L129
    L113:
        if ((r95 & 6) == 0) goto L115;
        r20 = r95;
        goto L120
    L115:
        if (r3.changed(r83) == false) goto L117;
        int r216 = 4;
    L118:
        r20 = r95 | r216;
        goto L120
    L117:
        r216 = 2;
        goto L118
    L102:
        if ((r94 & 805306368) != 0) goto L109;
        if (r3.changedInstance(r82) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r94 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r81) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r13 = r80;
        if ((r94 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r13) == false) goto L85;
        int r217 = 8388608;
    L86:
        r7 = r7 | r217;
        goto L87
    L85:
        r217 = 4194304;
        goto L86
    L70:
        r10 = r79;
        if ((r94 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r218 = 1048576;
    L76:
        r7 = r7 | r218;
        goto L77
    L75:
        r218 = 524288;
        goto L76
    L62:
        if (r3.changed(r9) == false) goto L64;
        r22 = 131072;
        goto L65
    L66:
        r9 = r78;
        goto L67
    L50:
        if ((r94 & 24576) != 0) goto L56;
        r6 = r77;
        if (r3.changed(r6) == false) goto L54;
        int r219 = 16384;
    L55:
        r7 = r7 | r219;
        goto L58
    L54:
        r219 = 8192;
        goto L55
    L39:
        if ((r94 & 3072) != 0) goto L46;
        if (r3.changed(r76) == false) goto L43;
        int r130 = 2048;
    L44:
        r7 = r7 | r130;
        goto L46
    L43:
        r130 = 1024;
        goto L44
    L28:
        if ((r94 & 384) != 0) goto L34;
        r14 = r75;
        if (r3.changed(r14) == false) goto L32;
        int r131 = 256;
    L33:
        r7 = r7 | r131;
        goto L35
    L32:
        r131 = 128;
        goto L33
    L17:
        if ((r94 & 48) != 0) goto L24;
        if (r3.changedInstance(r74) == false) goto L21;
        int r132 = 32;
    L22:
        r7 = r7 | r132;
        goto L24
    L21:
        r132 = 16;
        goto L22
    L6:
        if ((r94 & 6) == 0) goto L8;
        r7 = r94;
        goto L14
    L8:
        if (r3.changed(r73) == false) goto L10;
        int r100 = 4;
    L11:
        r7 = r100 | r94;
        goto L14
    L10:
        r100 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    public static final /* synthetic */ void TextField(final TextFieldValue r71, final Function1 r72, Modifier r73, boolean r74, boolean r75, TextStyle r76, Function2 r77, Function2 r78, Function2 r79, Function2 r80, boolean r81, VisualTransformation r82, KeyboardOptions r83, KeyboardActions r84, boolean r85, int r86, MutableInteractionSource r87, Shape r88, TextFieldColors r89, Composer r90, final int r91, final int r92, final int r93) {
        Composer r3 = r90.startRestartGroup(1181426320);
        ComposerKt.sourceInformation(r3, "C(TextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,interactionSource,shape,colors)611@31095L409:TextField.kt#jmzs0o");
        if ((r93 & 1) == 0) goto L6;
        int r7 = r91 | 6;
    L14:
        if ((r93 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r11 = r93 & 4;
        if (r11 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Modifier r14 = r73;
    L35:
        int r15 = r93 & 8;
        int r16 = 2048;
        if (r15 == 0) goto L39;
        r7 = r7 | 3072;
    L45:
        boolean r5 = r74;
    L46:
        int r18 = r93 & 16;
        int r19 = 16384;
        if (r18 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        boolean r6 = r75;
    L58:
        if ((r91 & 196608) != 0) goto L66;
        TextStyle r9 = r76;
        if ((r93 & 32) == 0) goto L62;
    L64:
        int r26 = 65536;
    L65:
        r7 = r7 | r26;
    L67:
        int r27 = r93 & 64;
        if (r27 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2 r10 = r77;
    L77:
        int r12 = r93 & 128;
        if (r12 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2 r13 = r78;
    L87:
        int r0 = r93 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r93 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r93 & 1024;
        if (r2 == 0) goto L113;
        int r21 = r92 | 6;
    L120:
        int r4 = r93 & 2048;
        if (r4 == 0) goto L124;
        r21 = r21 | 48;
    L131:
        int r8 = r21;
        int r17 = r93 & 4096;
        if (r17 == 0) goto L134;
        int r22 = r8 | 384;
    L143:
        if ((r92 & 3072) != 0) goto L153;
        if ((r93 & 8192) != 0) goto L150;
        if (r3.changed(r84) == false) goto L150;
    L151:
        r22 = r22 | r16;
    L150:
        r16 = 1024;
    L153:
        int r20 = r22;
        int r23 = r93 & 16384;
        if (r23 == 0) goto L156;
        int r110 = r20 | 24576;
    L164:
        int r111 = r93 & 32768;
        if (r111 == 0) goto L168;
        r110 = r110 | 196608;
    L174:
        int r24 = r93 & 65536;
        if (r24 == 0) goto L178;
        r110 = r110 | 1572864;
    L185:
        if ((r92 & 12582912) != 0) goto L195;
        if ((r93 & 131072) == 0) goto L189;
    L191:
        int r25 = 4194304;
    L192:
        r110 = r110 | r25;
        goto L195
    L189:
        if (r3.changed(r88) == false) goto L191;
        r25 = 8388608;
    L195:
        if ((r92 & 100663296) != 0) goto L204;
        if ((r93 & 262144) == 0) goto L199;
    L201:
        int r28 = 33554432;
    L202:
        r110 = r110 | r28;
        goto L204
    L199:
        if (r3.changed(r89) == false) goto L201;
        r28 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L204:
        int r29 = r110;
        if ((r7 & 306783379) == 306783378) goto L207;
    L210:
        boolean r30 = true;
    L212:
        if (r3.shouldExecute(r30, r7 & 1) == false) goto L297;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "596@30372L7,607@30926L39,608@31004L14,609@31068L17");
        if ((r91 & 1) != 0) goto L216;
    L231:
        if (r11 == 0) goto L233;
        Modifier r31 = (Modifier) Modifier.Companion;
    L234:
        if (r15 == 0) goto L236;
        boolean r53 = true;
    L237:
        if (r18 == 0) goto L239;
        boolean r54 = false;
    L241:
        if ((r93 & 32) == 0) goto L243;
        CompositionLocal r32 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r33 = r3.consume(r32);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r55 = (TextStyle) r33;
    L244:
        int r56 = r7;
        if (r27 == 0) goto L247;
        Function2 r57 = null;
    L248:
        if (r12 == 0) goto L250;
        Function2 r58 = null;
    L251:
        if (r0 == 0) goto L253;
        Function2 r59 = null;
    L254:
        if (r1 == 0) goto L256;
        Function2 r60 = null;
    L257:
        if (r2 == 0) goto L259;
        boolean r61 = false;
    L260:
        if (r4 == 0) goto L262;
        VisualTransformation r62 = VisualTransformation.Companion.getNone();
    L263:
        if (r17 == 0) goto L265;
        KeyboardOptions r63 = KeyboardOptions.Companion.getDefault();
    L267:
        if ((r93 & 8192) == 0) goto L269;
        int r34 = r29 & (-7169);
        KeyboardActions r35 = new KeyboardActions(null, null, null, null, null, null, 63, null);
    L270:
        if (r23 == 0) goto L272;
        boolean r64 = false;
    L273:
        if (r111 == 0) goto L275;
        int r65 = Integer.MAX_VALUE;
    L276:
        if (r24 == 0) goto L281;
        ComposerKt.sourceInformationMarkerStart(r3, 1479356855, "CC(remember):TextField.kt#9igjgp");
        Object r36 = r3.rememberedValue();
        if (r36 != Composer.Companion.getEmpty()) goto L280;
        r36 = InteractionSourceKt.MutableInteractionSource();
        r3.updateRememberedValue(r36);
    L280:
        ComposerKt.sourceInformationMarkerEnd(r3);
        MutableInteractionSource r66 = (MutableInteractionSource) r36;
    L283:
        if ((r93 & 131072) == 0) goto L285;
        r34 = r34 & (-29360129);
        Shape r67 = TextFieldDefaults.INSTANCE.getTextFieldShape(r3, 6);
    L286:
        int r68 = r34;
        if ((262144 & r93) == 0) goto L289;
        Composer r47 = r3;
        KeyboardActions r112 = r35;
        Modifier r37 = r31;
        TextFieldColors r210 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r47, 0, 0, 48, 2097151);
        r29 = r68 & (-234881025);
        boolean r38 = r53;
        boolean r39 = r54;
        r9 = r55;
        int r40 = r56;
        r10 = r57;
        Function2 r113 = r58;
        Function2 r114 = r59;
        Function2 r115 = r60;
        boolean r116 = r61;
        VisualTransformation r117 = r62;
        KeyboardOptions r118 = r63;
        boolean r119 = r64;
        int r120 = r65;
        MutableInteractionSource r211 = r66;
        Shape r212 = r67;
    L290:
        r47.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L293;
        ComposerKt.traceEventStart(1181426320, r40, r29, "androidx.compose.material.TextField (TextField.kt:610)");
    L293:
        int r213 = r40 & 2147483646;
        int r41 = ((((((r29 & 14) | 1572864) | (r29 & 112)) | (r29 & 896)) | (r29 & 7168)) | (57344 & r29)) | (458752 & r29);
        int r42 = r29 << 3;
        TextField(r71, r72, r37, r38, r39, r9, r10, r113, r114, r115, r116, r117, r118, r112, r119, r120, 1, r211, r212, r210, r47, r213, ((r41 | (29360128 & r42)) | (234881024 & r42)) | (r42 & 1879048192), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L296;
        ComposerKt.traceEventEnd();
    L296:
        final Modifier r43 = r37;
        final boolean r44 = r38;
        final boolean r45 = r39;
        final TextStyle r46 = r9;
        final Function2 r48 = r10;
        final Function2 r49 = r113;
        final Function2 r50 = r114;
        final Function2 r121 = r115;
        final boolean r122 = r116;
        final VisualTransformation r123 = r117;
        final KeyboardOptions r124 = r118;
        final KeyboardActions r125 = r112;
        final boolean r126 = r119;
        final int r127 = r120;
        final MutableInteractionSource r128 = r211;
        final Shape r129 = r212;
        final TextFieldColors r130 = r210;
    L298:
        ScopeUpdateScope r51 = r47.endRestartGroup();
        if (r51 == null) goto L302;
        r51.updateScope(new TextFieldKt$$ExternalSyntheticLambda2(r71, r72, r43, r44, r45, r46, r48, r49, r50, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r91, r92, r93));
        return;
    L302:
        return;
    L289:
        r47 = r3;
        r210 = r89;
        r112 = r35;
        r37 = r31;
        r38 = r53;
        r39 = r54;
        r9 = r55;
        r40 = r56;
        r10 = r57;
        r113 = r58;
        r114 = r59;
        r115 = r60;
        r116 = r61;
        r117 = r62;
        r118 = r63;
        r119 = r64;
        r120 = r65;
        r211 = r66;
        r212 = r67;
        r29 = r68;
        goto L290
    L285:
        r67 = r88;
        goto L286
    L281:
        r66 = r87;
        goto L283
    L275:
        r65 = r86;
        goto L276
    L272:
        r64 = r85;
        goto L273
    L269:
        r34 = r29;
        r35 = r84;
        goto L270
    L265:
        r63 = r83;
        goto L267
    L262:
        r62 = r82;
        goto L263
    L259:
        r61 = r81;
        goto L260
    L256:
        r60 = r80;
        goto L257
    L253:
        r59 = r79;
        goto L254
    L250:
        r58 = r13;
        goto L251
    L247:
        r57 = r10;
        goto L248
    L243:
        r55 = r9;
        goto L244
    L239:
        r54 = r6;
        goto L241
    L236:
        r53 = r5;
        goto L237
    L233:
        r31 = r14;
        goto L234
    L216:
        if (r3.getDefaultsInvalid() == true) goto L231;
        r3.skipToGroupEnd();
        if ((r93 & 32) == 0) goto L222;
        r7 = r7 & (-458753);
    L222:
        if ((r93 & 8192) == 0) goto L225;
        r29 = r29 & (-7169);
    L225:
        if ((r93 & 131072) == 0) goto L228;
        r29 = r29 & (-29360129);
    L228:
        if ((262144 & r93) == 0) goto L230;
        r29 = r29 & (-234881025);
    L230:
        r114 = r79;
        r117 = r82;
        r118 = r83;
        r112 = r84;
        r119 = r85;
        r120 = r86;
        r211 = r87;
        r212 = r88;
        r210 = r89;
        r47 = r3;
        r39 = r6;
        r40 = r7;
        r113 = r13;
        r37 = r14;
        r115 = r80;
        r116 = r81;
        r38 = r5;
        goto L290
    L297:
        r47 = r3;
        r47.skipToGroupEnd();
        r122 = r81;
        r123 = r82;
        r126 = r85;
        r127 = r86;
        r128 = r87;
        r129 = r88;
        r130 = r89;
        r44 = r5;
        r45 = r6;
        r46 = r9;
        r48 = r10;
        r49 = r13;
        r43 = r14;
        r50 = r79;
        r121 = r80;
        r124 = r83;
        r125 = r84;
        goto L298
    L207:
        if ((38347923 & r29) != 38347922) goto L210;
        r30 = false;
        goto L212
    L178:
        if ((r92 & 1572864) != 0) goto L185;
        if (r3.changed(r87) == false) goto L182;
        int r214 = 1048576;
    L183:
        r110 = r110 | r214;
        goto L185
    L182:
        r214 = 524288;
        goto L183
    L168:
        if ((r92 & 196608) != 0) goto L174;
        if (r3.changed(r86) == false) goto L172;
        int r215 = 131072;
    L173:
        r110 = r110 | r215;
        goto L174
    L172:
        r215 = 65536;
        goto L173
    L156:
        r110 = r20;
        if ((r92 & 24576) != 0) goto L164;
        if (r3.changed(r85) == true) goto L162;
        r19 = 8192;
    L162:
        r110 = r110 | r19;
        goto L164
    L134:
        r22 = r8;
        if ((r92 & 384) != 0) goto L143;
        if (r3.changed(r83) == false) goto L139;
        int r216 = 256;
    L140:
        r22 = r22 | r216;
        goto L143
    L139:
        r216 = 128;
        goto L140
    L124:
        if ((r92 & 48) != 0) goto L131;
        if (r3.changed(r82) == false) goto L128;
        int r217 = 32;
    L129:
        r21 = r21 | r217;
        goto L131
    L128:
        r217 = 16;
        goto L129
    L113:
        if ((r92 & 6) == 0) goto L115;
        r21 = r92;
        goto L120
    L115:
        if (r3.changed(r81) == false) goto L117;
        int r218 = 4;
    L118:
        r21 = r92 | r218;
        goto L120
    L117:
        r218 = 2;
        goto L118
    L102:
        if ((r91 & 805306368) != 0) goto L109;
        if (r3.changedInstance(r80) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r91 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r79) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r13 = r78;
        if ((r91 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r13) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r77;
        if ((r91 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r219 = 1048576;
    L76:
        r7 = r7 | r219;
        goto L77
    L75:
        r219 = 524288;
        goto L76
    L62:
        if (r3.changed(r9) == false) goto L64;
        r26 = 131072;
        goto L65
    L66:
        r9 = r76;
        goto L67
    L50:
        if ((r91 & 24576) != 0) goto L56;
        r6 = r75;
        if (r3.changed(r6) == false) goto L54;
        int r220 = 16384;
    L55:
        r7 = r7 | r220;
        goto L58
    L54:
        r220 = 8192;
        goto L55
    L39:
        if ((r91 & 3072) != 0) goto L45;
        r5 = r74;
        if (r3.changed(r5) == false) goto L43;
        int r131 = 2048;
    L44:
        r7 = r7 | r131;
        goto L46
    L43:
        r131 = 1024;
        goto L44
    L28:
        if ((r91 & 384) != 0) goto L34;
        r14 = r73;
        if (r3.changed(r14) == false) goto L32;
        int r132 = 256;
    L33:
        r7 = r7 | r132;
        goto L35
    L32:
        r132 = 128;
        goto L33
    L17:
        if ((r91 & 48) != 0) goto L24;
        if (r3.changedInstance(r72) == false) goto L21;
        int r133 = 32;
    L22:
        r7 = r7 | r133;
        goto L24
    L21:
        r133 = 16;
        goto L22
    L6:
        if ((r91 & 6) == 0) goto L8;
        r7 = r91;
        goto L14
    L8:
        if (r3.changed(r71) == false) goto L10;
        int r52 = 4;
    L11:
        r7 = r52 | r91;
        goto L14
    L10:
        r52 = 2;
        goto L11
    }

    public static final void TextFieldLayout(final Modifier r26, Function2<? super Composer, ? super Integer, Unit> r27, final Function2<? super Composer, ? super Integer, Unit> r28, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> r29, final Function2<? super Composer, ? super Integer, Unit> r30, final Function2<? super Composer, ? super Integer, Unit> r31, final boolean r32, final float r33, final PaddingValues r34, Composer r35, final int r36) {
        final Function2<? super Composer, ? super Integer, Unit> r2 = r27;
        Composer r11 = r35.startRestartGroup(-1595074580);
        ComposerKt.sourceInformation(r11, "C(TextFieldLayout)N(modifier,textField,label,placeholder,leading,trailing,singleLine,animationProgress,paddingValues)652@32043L147,655@32238L7,656@32250L1959:TextField.kt#jmzs0o");
        if ((r36 & 6) == 0) goto L5;
        int r12 = r36;
    L11:
        if ((r36 & 48) != 0) goto L18;
        if (r11.changedInstance(r2) == false) goto L15;
        int r13 = 32;
    L16:
        r12 = r12 | r13;
        goto L18
    L15:
        r13 = 16;
    L18:
        if ((r36 & 384) != 0) goto L25;
        if (r11.changedInstance(r28) == false) goto L22;
        int r14 = 256;
    L23:
        r12 = r12 | r14;
        goto L25
    L22:
        r14 = 128;
    L25:
        if ((r36 & 3072) != 0) goto L32;
        if (r11.changedInstance(r29) == false) goto L29;
        int r15 = 2048;
    L30:
        r12 = r12 | r15;
        goto L32
    L29:
        r15 = 1024;
    L32:
        if ((r36 & 24576) != 0) goto L39;
        if (r11.changedInstance(r30) == false) goto L36;
        int r16 = 16384;
    L37:
        r12 = r12 | r16;
        goto L39
    L36:
        r16 = 8192;
    L39:
        if ((196608 & r36) != 0) goto L46;
        if (r11.changedInstance(r31) == false) goto L43;
        int r17 = 131072;
    L44:
        r12 = r12 | r17;
        goto L46
    L43:
        r17 = 65536;
    L46:
        if ((1572864 & r36) != 0) goto L53;
        if (r11.changed(r32) == false) goto L50;
        int r18 = 1048576;
    L51:
        r12 = r12 | r18;
        goto L53
    L50:
        r18 = 524288;
    L53:
        if ((12582912 & r36) != 0) goto L60;
        if (r11.changed(r33) == false) goto L57;
        int r19 = 8388608;
    L58:
        r12 = r12 | r19;
        goto L60
    L57:
        r19 = 4194304;
    L60:
        if ((100663296 & r36) != 0) goto L67;
        if (r11.changed(r34) == false) goto L64;
        int r110 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L65:
        r12 = r12 | r110;
        goto L67
    L64:
        r110 = 33554432;
    L67:
        if ((38347923 & r12) == 38347922) goto L69;
        boolean r111 = true;
    L71:
        if (r11.shouldExecute(r111, r12 & 1) == true) goto L73;
        r11.skipToGroupEnd();
    L177:
        ScopeUpdateScope r112 = r11.endRestartGroup();
        if (r112 == null) goto L181;
        r112.updateScope(new TextFieldKt$$ExternalSyntheticLambda6(r26, r2, r28, r29, r30, r31, r32, r33, r34, r36));
        return;
    L181:
        return;
    L73:
        if (ComposerKt.isTraceInProgress() == false) goto L75;
        ComposerKt.traceEventStart(-1595074580, r12, -1, "androidx.compose.material.TextFieldLayout (TextField.kt:650)");
    L75:
        ComposerKt.sourceInformationMarkerStart(r11, 436666271, "CC(remember):TextField.kt#9igjgp");
        if ((3670016 & r12) != 1048576) goto L78;
        boolean r0 = true;
    L80:
        if ((29360128 & r12) != 8388608) goto L82;
        boolean r113 = true;
    L83:
        boolean r1 = r0 | r113;
        if ((234881024 & r12) != 67108864) goto L86;
        boolean r114 = true;
    L87:
        boolean r3 = r1 | r114;
        Object r115 = r11.rememberedValue();
        if (r3 == false) goto L90;
    L91:
        r115 = new TextFieldMeasurePolicy(r32, r33, r34);
        r11.updateRememberedValue(r115);
    L92:
        TextFieldMeasurePolicy r116 = (TextFieldMeasurePolicy) r115;
        ComposerKt.sourceInformationMarkerEnd(r11);
        CompositionLocal r4 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r11, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r11.consume(r4);
        ComposerKt.sourceInformationMarkerEnd(r11);
        LayoutDirection r6 = (LayoutDirection) r5;
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r117 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r118 = r11.getCurrentCompositionLocalMap();
        Modifier r7 = ComposedModifierKt.materializeModifier(r11, r26);
        Function0 r8 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L95;
        ComposablesKt.invalidApplier();
    L95:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L98;
        r11.createNode(r8);
    L99:
        Composer r9 = Updater.constructor-impl(r11);
        Updater.set-impl(r9, r116, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r9, r118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r9.getInserting() == false) goto L102;
    L103:
        r9.updateRememberedValue(Integer.valueOf(r117));
        r9.apply(Integer.valueOf(r117), r10);
    L104:
        Updater.set-impl(r9, r7, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r11, -1444583530, "C699@33970L183:TextField.kt#jmzs0o");
        if (r30 == null) goto L119;
        r11.startReplaceGroup(-1444611617);
        ComposerKt.sourceInformation(r11, "660@32358L224");
        Modifier r20 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.LeadingId));
        Alignment r119 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r11, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r120 = BoxKt.maybeCachedBoxMeasurePolicy(r119, false);
        int r121 = r12;
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r122 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r123 = r11.getCurrentCompositionLocalMap();
        Modifier r21 = ComposedModifierKt.materializeModifier(r11, r20);
        Function0 r124 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L109;
        ComposablesKt.invalidApplier();
    L109:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L112;
        r11.createNode(r124);
    L113:
        Composer r22 = Updater.constructor-impl(r11);
        Updater.set-impl(r22, r120, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r22, r123, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r125 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r22.getInserting() == false) goto L116;
    L117:
        r22.updateRememberedValue(Integer.valueOf(r122));
        r22.apply(Integer.valueOf(r122), r125);
    L118:
        Updater.set-impl(r22, r21, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r11, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r23 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r11, -1684668010, "C664@32555L9:TextField.kt#jmzs0o");
        r30.invoke(r11, Integer.valueOf((r121 >> 12) & 14));
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endReplaceGroup();
    L120:
        if (r31 == null) goto L134;
        r11.startReplaceGroup(-1444322883);
        ComposerKt.sourceInformation(r11, "668@32649L226");
        Modifier r24 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.TrailingId));
        Alignment r25 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r11, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r37 = BoxKt.maybeCachedBoxMeasurePolicy(r25, false);
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r126 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r127 = r11.getCurrentCompositionLocalMap();
        Modifier r38 = ComposedModifierKt.materializeModifier(r11, r24);
        Function0 r128 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L124;
        ComposablesKt.invalidApplier();
    L124:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L127;
        r11.createNode(r128);
    L128:
        Composer r39 = Updater.constructor-impl(r11);
        Updater.set-impl(r39, r37, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r39, r127, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r40 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r39.getInserting() == false) goto L131;
    L132:
        r39.updateRememberedValue(Integer.valueOf(r126));
        r39.apply(Integer.valueOf(r126), r40);
    L133:
        Updater.set-impl(r39, r38, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r11, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r41 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r11, -1222956578, "C672@32847L10:TextField.kt#jmzs0o");
        r31.invoke(r11, Integer.valueOf((r121 >> 15) & 14));
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endReplaceGroup();
    L135:
        float r42 = PaddingKt.calculateStartPadding(r34, r6);
        float r43 = PaddingKt.calculateEndPadding(r34, r6);
        Modifier r129 = Modifier.Companion;
        if (r30 == null) goto L138;
        int r130 = 0;
        r42 = Dp.constructor-impl(RangesKt.coerceAtLeast(Dp.constructor-impl(r42 - TextFieldImplKt.getHorizontalIconPadding()), Dp.constructor-impl(0)));
    L139:
        float r210 = r42;
        if (r31 == null) goto L142;
        r43 = Dp.constructor-impl(RangesKt.coerceAtLeast(Dp.constructor-impl(r43 - TextFieldImplKt.getHorizontalIconPadding()), Dp.constructor-impl(r130)));
    L142:
        Modifier r44 = PaddingKt.m1028paddingqDBjuR0$default(r129, r210, 0.0f, r43, 0.0f, 10, null);
        if (r29 == null) goto L145;
        r11.startReplaceGroup(-1443222972);
        ComposerKt.sourceInformation(r11, "694@33763L59");
        r29.invoke(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.PlaceholderId).then(r44), r11, Integer.valueOf((r121 >> 6) & 112));
        r11.endReplaceGroup();
    L146:
        if (r28 == null) goto L160;
        r11.startReplaceGroup(-1443101018);
        ComposerKt.sourceInformation(r11, "697@33886L57");
        Modifier r45 = LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.LabelId).then(r44);
        ComposerKt.sourceInformationMarkerStart(r11, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r46 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r47 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r131 = r11.getCurrentCompositionLocalMap();
        Modifier r48 = ComposedModifierKt.materializeModifier(r11, r45);
        Function0 r132 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L150;
        ComposablesKt.invalidApplier();
    L150:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L153;
        r11.createNode(r132);
    L154:
        Composer r133 = Updater.constructor-impl(r11);
        Updater.set-impl(r133, r46, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r133, r131, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r49 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r133.getInserting() == false) goto L157;
    L158:
        r133.updateRememberedValue(Integer.valueOf(r47));
        r133.apply(Integer.valueOf(r47), r49);
    L159:
        Updater.set-impl(r133, r48, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r11, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r50 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r11, -674436289, "C697@33934L7:TextField.kt#jmzs0o");
        r28.invoke(r11, Integer.valueOf((r121 >> 6) & 14));
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endReplaceGroup();
    L161:
        Modifier r51 = LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.TextFieldId).then(r44);
        ComposerKt.sourceInformationMarkerStart(r11, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r52 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r53 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r54 = r11.getCurrentCompositionLocalMap();
        Modifier r55 = ComposedModifierKt.materializeModifier(r11, r51);
        Function0 r56 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L164;
        ComposablesKt.invalidApplier();
    L164:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L167;
        r11.createNode(r56);
    L168:
        Composer r57 = Updater.constructor-impl(r11);
        Updater.set-impl(r57, r52, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r57, r54, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r58 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r57.getInserting() == false) goto L171;
    L172:
        r57.updateRememberedValue(Integer.valueOf(r53));
        r57.apply(Integer.valueOf(r53), r58);
    L173:
        Updater.set-impl(r57, r55, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r11, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r59 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r11, 1270525839, "C703@34128L11:TextField.kt#jmzs0o");
        r2 = r27;
        r2.invoke(r11, Integer.valueOf((r121 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        if (ComposerKt.isTraceInProgress() == false) goto L177;
        ComposerKt.traceEventEnd();
        goto L177
    L171:
        if (Intrinsics.areEqual(r57.rememberedValue(), Integer.valueOf(r53)) == true) goto L173;
    L167:
        r11.useNode();
        goto L168
    L157:
        if (Intrinsics.areEqual(r133.rememberedValue(), Integer.valueOf(r47)) == true) goto L159;
    L153:
        r11.useNode();
        goto L154
    L160:
        r11.startReplaceGroup(-1443015489);
        r11.endReplaceGroup();
        goto L161
    L145:
        r11.startReplaceGroup(-1443135521);
        r11.endReplaceGroup();
        goto L146
    L138:
        r130 = 0;
        goto L139
    L131:
        if (Intrinsics.areEqual(r39.rememberedValue(), Integer.valueOf(r126)) == true) goto L133;
    L127:
        r11.useNode();
        goto L128
    L134:
        r11.startReplaceGroup(-1444074945);
        r11.endReplaceGroup();
        goto L135
    L116:
        if (Intrinsics.areEqual(r22.rememberedValue(), Integer.valueOf(r122)) == true) goto L118;
    L112:
        r11.useNode();
        goto L113
    L119:
        r121 = r12;
        r11.startReplaceGroup(-1444365601);
        r11.endReplaceGroup();
        goto L120
    L102:
        if (Intrinsics.areEqual(r9.rememberedValue(), Integer.valueOf(r117)) == true) goto L104;
    L98:
        r11.useNode();
        goto L99
    L90:
        if (r115 != Composer.Companion.getEmpty()) goto L92;
    L86:
        r114 = false;
        goto L87
    L82:
        r113 = false;
        goto L83
    L78:
        r0 = false;
        goto L80
    L69:
        r111 = false;
        goto L71
    L5:
        if (r11.changed(r26) == false) goto L7;
        int r134 = 4;
    L8:
        r12 = r134 | r36;
        goto L11
    L7:
        r134 = 2;
        goto L8
    }

    /* JADX INFO: renamed from: calculateWidth-VsPV1Ek, reason: not valid java name */
    private static final int m2582calculateWidthVsPV1Ek(int r0, int r1, int r2, int r3, int r4, long r5) {
        return ConstraintsKt.constrainWidth-K40F9xA(r5, (r0 + Math.max(r2, Math.max(r3, r4))) + r1);
    }

    /* JADX INFO: renamed from: calculateHeight-O3s9Psw, reason: not valid java name */
    private static final int m2581calculateHeightO3s9Psw(int r2, boolean r3, int r4, int r5, int r6, int r7, long r8, float r10, PaddingValues r11) {
        float r0 = TextFieldTopPadding * r10;
        float r1 = r11.mo959calculateTopPaddingD9Ej5fM() * r10;
        float r12 = r11.mo956calculateBottomPaddingD9Ej5fM() * r10;
        int r9 = Math.max(r2, r7);
        if (r3 == false) goto L5;
        float r13 = ((r4 + r0) + r9) + r12;
    L7:
        return ConstraintsKt.constrainHeight-K40F9xA(r8, Math.max(MathKt.roundToInt(r13), Math.max(r5, r6)));
    L5:
        r13 = (r1 + r9) + r12;
        goto L7
    }

    private static final void placeWithLabel(Placeable.PlacementScope r17, int r18, int r19, Placeable r20, Placeable r21, Placeable r22, Placeable r23, Placeable r24, boolean r25, int r26, int r27, float r28, float r29) {
        if (r23 == null) goto L5;
        Placeable.PlacementScope.placeRelative$default(r17, r23, 0, Alignment.Companion.getCenterVertically().align(r23.getHeight(), r19), 0.0f, 4, null);
    L5:
        if (r24 == null) goto L7;
        Placeable.PlacementScope.placeRelative$default(r17, r24, r18 - r24.getWidth(), Alignment.Companion.getCenterVertically().align(r24.getHeight(), r19), 0.0f, 4, null);
    L7:
        if (r21 == null) goto L12;
        if (r25 == false) goto L10;
        int r0 = Alignment.Companion.getCenterVertically().align(r21.getHeight(), r19);
    L11:
        Placeable.PlacementScope.placeRelative$default(r17, r21, TextFieldImplKt.widthOrZero(r23), r0 - MathKt.roundToInt((r0 - r26) * r28), 0.0f, 4, null);
        goto L12
    L10:
        r0 = MathKt.roundToInt(TextFieldImplKt.getTextFieldPadding() * r29);
    L12:
        Placeable.PlacementScope.placeRelative$default(r17, r20, TextFieldImplKt.widthOrZero(r23), r27, 0.0f, 4, null);
        if (r22 == null) goto L16;
        Placeable.PlacementScope.placeRelative$default(r17, r22, TextFieldImplKt.widthOrZero(r23), r27, 0.0f, 4, null);
        return;
    }

    private static final void placeWithoutLabel(Placeable.PlacementScope r18, int r19, int r20, Placeable r21, Placeable r22, Placeable r23, Placeable r24, boolean r25, float r26, PaddingValues r27) {
        int r1 = MathKt.roundToInt(r27.mo959calculateTopPaddingD9Ej5fM() * r26);
        if (r23 == null) goto L5;
        Placeable.PlacementScope.placeRelative$default(r18, r23, 0, Alignment.Companion.getCenterVertically().align(r23.getHeight(), r20), 0.0f, 4, null);
    L5:
        if (r24 == null) goto L7;
        Placeable.PlacementScope.placeRelative$default(r18, r24, r19 - r24.getWidth(), Alignment.Companion.getCenterVertically().align(r24.getHeight(), r20), 0.0f, 4, null);
    L7:
        if (r25 == false) goto L9;
        int r14 = Alignment.Companion.getCenterVertically().align(r21.getHeight(), r20);
    L10:
        Placeable.PlacementScope.placeRelative$default(r18, r21, TextFieldImplKt.widthOrZero(r23), r14, 0.0f, 4, null);
        if (r22 == null) goto L16;
        if (r25 == false) goto L14;
        r1 = Alignment.Companion.getCenterVertically().align(r22.getHeight(), r20);
    L14:
        int r13 = TextFieldImplKt.widthOrZero(r23);
        Placeable.PlacementScope.placeRelative$default(r18, r22, r13, r1, 0.0f, 4, null);
        return;
    L16:
        return;
    L9:
        r14 = r1;
        goto L10
    }

    public static final Modifier drawIndicatorLine(Modifier r2, final BorderStroke r3) {
        final float r0 = r3.m379getWidthD9Ej5fM();
        return DrawModifierKt.drawWithContent(r2, new TextFieldKt$$ExternalSyntheticLambda0(r0, r3));
    }

    private static final Unit drawIndicatorLine$lambda$22(float r18, BorderStroke r19, ContentDrawScope r20) {
        r20.drawContent();
        if (Dp.equals-impl0(r18, Dp.Companion.getHairline-D9Ej5fM()) == true) goto L5;
        float r8 = r18 * r20.getDensity();
        float r0 = Float.intBitsToFloat((int) (r20.getSize-NH-jbRc() & 4294967295L)) - (r8 / 2);
        Brush r1 = r19.getBrush();
        long r5 = Offset.constructor-impl((Float.floatToRawIntBits(0.0f) << 32) | (((long) Float.floatToRawIntBits(r0)) & 4294967295L));
        long r9 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (r20.getSize-NH-jbRc() >> 32)));
        DrawScope.drawLine-1RTmtNc$default((DrawScope) r20, r1, r5, Offset.constructor-impl((4294967295L & ((long) Float.floatToRawIntBits(r0))) | (r9 << 32)), r8, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    L5:
        return Unit.INSTANCE;
    }

    public static final float getFirstBaselineOffset() {
        return FirstBaselineOffset;
    }

    public static final float getTextFieldBottomPadding() {
        return TextFieldBottomPadding;
    }

    public static final float getTextFieldTopPadding() {
        return TextFieldTopPadding;
    }

    static {
        FirstBaselineOffset = Dp.constructor-impl(20);
        TextFieldBottomPadding = Dp.constructor-impl(10);
        TextFieldTopPadding = Dp.constructor-impl(2);
    }
}
