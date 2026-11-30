package androidx.compose.material;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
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

/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0085\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0002\u0010$\u001a\u0093\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00101\u001a\u0087\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00102\u001a\u0093\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u0002032\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00104\u001a\u0087\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010%\u001a\u0002032\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u00105\u001aÁ\u0001\u00106\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u00107\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\r2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010(¢\u0006\u0002\b\r2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0013\u00108\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0013\u00109\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\r2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010:\u001a\u00020;2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00010(2\u0011\u0010>\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\r2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\u0010A\u001aW\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020;2\u0006\u0010?\u001a\u00020@H\u0002¢\u0006\u0004\bK\u0010L\u001aW\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020/2\u0006\u0010R\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020;2\u0006\u0010?\u001a\u00020@H\u0002¢\u0006\u0004\bS\u0010L\u001a|\u0010T\u001a\u00020\u0001*\u00020U2\u0006\u0010V\u001a\u00020/2\u0006\u0010W\u001a\u00020/2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020Y2\b\u0010\\\u001a\u0004\u0018\u00010Y2\b\u0010]\u001a\u0004\u0018\u00010Y2\u0006\u0010^\u001a\u00020Y2\u0006\u0010:\u001a\u00020;2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010J\u001a\u00020;2\u0006\u0010_\u001a\u00020`2\u0006\u0010?\u001a\u00020@H\u0002\u001a#\u0010a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010b\u001a\u00020=2\u0006\u0010?\u001a\u00020@H\u0000¢\u0006\u0004\bc\u0010d\"\u0010\u0010e\u001a\u00020fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010g\"\u0016\u0010h\u001a\u00020iX\u0080\u0004¢\u0006\n\n\u0002\u0010l\u001a\u0004\bj\u0010k\"\u000e\u0010m\u001a\u00020&X\u0080T¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"OutlinedTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "isError", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "value", "", "onValueChange", "Lkotlin/Function1;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "minLines", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "OutlinedTextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "onLabelMeasured", "Landroidx/compose/ui/geometry/Size;", OutlinedTextFieldKt.BorderId, "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "calculateWidth", "leadingPlaceableWidth", "trailingPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateWidth-O3s9Psw", "(IIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I", "calculateHeight", "leadingPlaceableHeight", "trailingPlaceableHeight", "textFieldPlaceableHeight", "labelPlaceableHeight", "placeholderPlaceableHeight", "calculateHeight-O3s9Psw", "place", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "height", "width", "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "borderPlaceable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "outlineCutout", "labelSize", "outlineCutout-12SF9DM", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/ui/Modifier;", "OutlinedTextFieldInnerPadding", "Landroidx/compose/ui/unit/Dp;", "F", "OutlinedTextFieldTopPadding", "Landroidx/compose/ui/unit/TextUnit;", "getOutlinedTextFieldTopPadding", "()J", "J", "BorderId", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OutlinedTextFieldKt {
    public static final String BorderId = "border";
    private static final float OutlinedTextFieldInnerPadding = 0.0f;
    private static final long OutlinedTextFieldTopPadding = 0;

    /* JADX INFO: renamed from: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$3, reason: invalid class name */
    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements TextFieldDecorator {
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

        public static /* synthetic */ Unit $r8$lambda$u5Qa4edscl1s1NsliTwRVitBVVo(AnonymousClass3 r0, Function2 r1, int r2, Composer r3, int r4) {
            return Decoration$lambda$2(r0, r1, r2, r3, r4);
        }

        AnonymousClass3(OutputTransformation r1, TextFieldState r2, TextFieldLineLimits r3, boolean r4, MutableInteractionSource r5, boolean r6, Function2<? super Composer, ? super Integer, Unit> r7, Function2<? super Composer, ? super Integer, Unit> r8, Function2<? super Composer, ? super Integer, Unit> r9, Function2<? super Composer, ? super Integer, Unit> r10, Shape r11, TextFieldColors r12) {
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

        private static final Unit Decoration$lambda$2(AnonymousClass3 r0, Function2 r1, int r2, Composer r3, int r4) {
            r0.Decoration(r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.text.input.TextFieldDecorator
        public final void Decoration(Function2<? super Composer, ? super Integer, Unit> r26, Composer r27, final int r28) {
            final Function2<? super Composer, ? super Integer, Unit> r3 = r26;
            Composer r2 = r27.startRestartGroup(1251830469);
            ComposerKt.sourceInformation(r2, "C(Decoration)N(innerTextField)246@13183L119,232@12557L760:OutlinedTextField.kt#jmzs0o");
            if ((r28 & 6) == 0) goto L5;
            int r4 = r28;
        L11:
            if ((r28 & 48) != 0) goto L18;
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
            Composer r17 = r2;
            r17.skipToGroupEnd();
        L43:
            ScopeUpdateScope r1 = r17.endRestartGroup();
            if (r1 == null) goto L49;
            r1.updateScope(new OutlinedTextFieldKt$OutlinedTextField$3$$ExternalSyntheticLambda0(this, r3, r28));
            return;
        L49:
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L27;
            ComposerKt.traceEventStart(1251830469, r4, -1, "androidx.compose.material.OutlinedTextField.<no name provided>.Decoration (OutlinedTextField.kt:219)");
        L27:
            if (this.$outputTransformation != null) goto L29;
            String r7 = this.$state.getText().toString();
        L36:
            TextFieldDefaults r8 = TextFieldDefaults.INSTANCE;
            VisualTransformation r9 = VisualTransformation.Companion.getNone();
            boolean r10 = Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE);
            int r11 = r4;
            boolean r12 = this.$enabled;
            MutableInteractionSource r13 = this.$interactionSource;
            String r14 = r7;
            boolean r15 = this.$isError;
            Function2<Composer, Integer, Unit> r16 = this.$label;
            Function2<Composer, Integer, Unit> r18 = this.$placeholder;
            Function2<Composer, Integer, Unit> r19 = this.$leadingIcon;
            Function2<Composer, Integer, Unit> r110 = this.$trailingIcon;
            Shape r111 = this.$shape;
            TextFieldColors r112 = this.$colors;
            final boolean r20 = this.$enabled;
            final boolean r21 = this.$isError;
            final MutableInteractionSource r22 = this.$interactionSource;
            final TextFieldColors r23 = this.$colors;
            final Shape r24 = this.$shape;
            int r25 = ((r11 << 3) & 112) | 24576;
            r17 = r2;
            r3 = r26;
            r8.OutlinedTextFieldDecorationBox(r14, r3, r12, r10, r9, r13, r15, r16, r18, r19, r110, r111, r112, null, (Function2) ComposableLambdaKt.rememberComposableLambda(413830957, true, new OutlinedTextFieldKt$OutlinedTextField$3$Decoration$1(r20, r21, r22, r23, r24), r2, 54), r17, r25, 221184, 8192);
            if (ComposerKt.isTraceInProgress() == false) goto L43;
            ComposerKt.traceEventEnd();
            goto L43
        L29:
            TextFieldState r29 = this.$state;
            TextFieldBuffer r30 = r29.startEdit();
            r29.commitEdit(r30);     // Catch: Throwable -> L39
            r29.finishEditing();
            OutputTransformation r31 = this.$outputTransformation;
            if (r30 != null) goto L34;
            Intrinsics.throwUninitializedPropertyAccessException("buffer");
            TextFieldBuffer r32 = null;
        L35:
            r31.transformOutput(r32);
            r7 = r30.asCharSequence().toString();
            goto L36
        L34:
            r32 = r30;
        L39:
            th = move-exception;
            r29.finishEditing();
            throw th;
        L20:
            r6 = false;
            goto L22
        L5:
            if (r2.changedInstance(r3) == false) goto L7;
            int r33 = 4;
        L8:
            r4 = r28 | r33;
            goto L11
        L7:
            r33 = 2;
            goto L8
        }
    }

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[LayoutDirection.values().length];
            r0[LayoutDirection.Rtl.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$2G9ktCFsyzgQbJzJCv5NaFbP1tE(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, int r16, MutableInteractionSource r17, Shape r18, TextFieldColors r19, int r20, int r21, int r22, Composer r23, int r24) {
        return OutlinedTextField$lambda$11(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    /* JADX INFO: renamed from: $r8$lambda$GVf0w1t2MYqCEo3-EdLmjK71jDQ, reason: not valid java name */
    public static /* synthetic */ Unit m2422$r8$lambda$GVf0w1t2MYqCEo3EdLmjK71jDQ(SemanticsPropertyReceiver r0) {
        return OutlinedTextField$lambda$9$lambda$8(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$H2n33I2hgOCFws2wMRFIbnq2AIU(long r0, PaddingValues r2, ContentDrawScope r3) {
        return outlineCutout_12SF9DM$lambda$32(r0, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$KFxJBm-CDiwWW2dVvEkoGnEsINk, reason: not valid java name */
    public static /* synthetic */ Unit m2423$r8$lambda$KFxJBmCDiwWW2dVvEkoGnEsINk(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, MutableInteractionSource r16, Shape r17, TextFieldColors r18, int r19, int r20, int r21, Composer r22, int r23) {
        return OutlinedTextField$lambda$21(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    /* JADX INFO: renamed from: $r8$lambda$WH0cY3k8aaz7_Lkq-iqjnu_qXxY, reason: not valid java name */
    public static /* synthetic */ Unit m2424$r8$lambda$WH0cY3k8aaz7_Lkqiqjnu_qXxY(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, int r16, MutableInteractionSource r17, Shape r18, TextFieldColors r19, int r20, int r21, int r22, Composer r23, int r24) {
        return OutlinedTextField$lambda$19(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    /* JADX INFO: renamed from: $r8$lambda$ZqYq8BR-a42fg0V4zTM_XGL5ka4, reason: not valid java name */
    public static /* synthetic */ Unit m2425$r8$lambda$ZqYq8BRa42fg0V4zTM_XGL5ka4(SemanticsPropertyReceiver r0) {
        return OutlinedTextField$lambda$17$lambda$16(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$dBPwwygHkZ7uQbPk-t3iCu82szk, reason: not valid java name */
    public static /* synthetic */ Unit m2426$r8$lambda$dBPwwygHkZ7uQbPkt3iCu82szk(Modifier r0, Function2 r1, Function3 r2, Function2 r3, Function2 r4, Function2 r5, boolean r6, float r7, Function1 r8, Function2 r9, PaddingValues r10, int r11, int r12, Composer r13, int r14) {
        return OutlinedTextFieldLayout$lambda$28(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    /* JADX INFO: renamed from: $r8$lambda$ftZN9PkOWbWP0jhsZ-BFOBi1aMA, reason: not valid java name */
    public static /* synthetic */ Unit m2427$r8$lambda$ftZN9PkOWbWP0jhsZBFOBi1aMA(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, Function2 r6, Function2 r7, Function2 r8, Function2 r9, boolean r10, VisualTransformation r11, KeyboardOptions r12, KeyboardActions r13, boolean r14, int r15, MutableInteractionSource r16, Shape r17, TextFieldColors r18, int r19, int r20, int r21, Composer r22, int r23) {
        return OutlinedTextField$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    public static /* synthetic */ Unit $r8$lambda$oWxQ7GF8r9mRzmLi8Z6fBrklhJM(TextFieldState r0, Modifier r1, boolean r2, boolean r3, TextStyle r4, Function2 r5, Function2 r6, Function2 r7, Function2 r8, boolean r9, InputTransformation r10, OutputTransformation r11, KeyboardOptions r12, KeyboardActionHandler r13, TextFieldLineLimits r14, ScrollState r15, Shape r16, TextFieldColors r17, MutableInteractionSource r18, int r19, int r20, int r21, Composer r22, int r23) {
        return OutlinedTextField$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    }

    public static /* synthetic */ Unit $r8$lambda$viSvwSqyn9eGtvefkWzi_84mVrY(SemanticsPropertyReceiver r0) {
        return OutlinedTextField$lambda$3$lambda$2(r0);
    }

    private static final Unit OutlinedTextField$lambda$11(String r25, Function1 r26, Modifier r27, boolean r28, boolean r29, TextStyle r30, Function2 r31, Function2 r32, Function2 r33, Function2 r34, boolean r35, VisualTransformation r36, KeyboardOptions r37, KeyboardActions r38, boolean r39, int r40, int r41, MutableInteractionSource r42, Shape r43, TextFieldColors r44, int r45, int r46, int r47, Composer r48, int r49) {
        OutlinedTextField(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextField$lambda$13(String r24, Function1 r25, Modifier r26, boolean r27, boolean r28, TextStyle r29, Function2 r30, Function2 r31, Function2 r32, Function2 r33, boolean r34, VisualTransformation r35, KeyboardOptions r36, KeyboardActions r37, boolean r38, int r39, MutableInteractionSource r40, Shape r41, TextFieldColors r42, int r43, int r44, int r45, Composer r46, int r47) {
        OutlinedTextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextField$lambda$19(TextFieldValue r25, Function1 r26, Modifier r27, boolean r28, boolean r29, TextStyle r30, Function2 r31, Function2 r32, Function2 r33, Function2 r34, boolean r35, VisualTransformation r36, KeyboardOptions r37, KeyboardActions r38, boolean r39, int r40, int r41, MutableInteractionSource r42, Shape r43, TextFieldColors r44, int r45, int r46, int r47, Composer r48, int r49) {
        OutlinedTextField(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextField$lambda$21(TextFieldValue r24, Function1 r25, Modifier r26, boolean r27, boolean r28, TextStyle r29, Function2 r30, Function2 r31, Function2 r32, Function2 r33, boolean r34, VisualTransformation r35, KeyboardOptions r36, KeyboardActions r37, boolean r38, int r39, MutableInteractionSource r40, Shape r41, TextFieldColors r42, int r43, int r44, int r45, Composer r46, int r47) {
        OutlinedTextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextField$lambda$5(TextFieldState r24, Modifier r25, boolean r26, boolean r27, TextStyle r28, Function2 r29, Function2 r30, Function2 r31, Function2 r32, boolean r33, InputTransformation r34, OutputTransformation r35, KeyboardOptions r36, KeyboardActionHandler r37, TextFieldLineLimits r38, ScrollState r39, Shape r40, TextFieldColors r41, MutableInteractionSource r42, int r43, int r44, int r45, Composer r46, int r47) {
        OutlinedTextField(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r46, RecomposeScopeImplKt.updateChangedFlags(r43 | 1), RecomposeScopeImplKt.updateChangedFlags(r44), r45);
        return Unit.INSTANCE;
    }

    private static final Unit OutlinedTextFieldLayout$lambda$28(Modifier r15, Function2 r16, Function3 r17, Function2 r18, Function2 r19, Function2 r20, boolean r21, float r22, Function1 r23, Function2 r24, PaddingValues r25, int r26, int r27, Composer r28, int r29) {
        OutlinedTextFieldLayout(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), RecomposeScopeImplKt.updateChangedFlags(r27));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$calculateHeight-O3s9Psw, reason: not valid java name */
    public static final /* synthetic */ int m2428access$calculateHeightO3s9Psw(int r0, int r1, int r2, int r3, int r4, float r5, long r6, float r8, PaddingValues r9) {
        return m2430calculateHeightO3s9Psw(r0, r1, r2, r3, r4, r5, r6, r8, r9);
    }

    /* JADX INFO: renamed from: access$calculateWidth-O3s9Psw, reason: not valid java name */
    public static final /* synthetic */ int m2429access$calculateWidthO3s9Psw(int r0, int r1, int r2, int r3, int r4, float r5, long r6, float r8, PaddingValues r9) {
        return m2431calculateWidthO3s9Psw(r0, r1, r2, r3, r4, r5, r6, r8, r9);
    }

    public static final /* synthetic */ void access$place(Placeable.PlacementScope r0, int r1, int r2, Placeable r3, Placeable r4, Placeable r5, Placeable r6, Placeable r7, Placeable r8, float r9, boolean r10, float r11, LayoutDirection r12, PaddingValues r13) {
        place(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static final void OutlinedTextField(final TextFieldState r73, Modifier r74, boolean r75, boolean r76, TextStyle r77, Function2<? super Composer, ? super Integer, Unit> r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, Function2<? super Composer, ? super Integer, Unit> r81, boolean r82, InputTransformation r83, OutputTransformation r84, KeyboardOptions r85, KeyboardActionHandler r86, TextFieldLineLimits r87, ScrollState r88, Shape r89, TextFieldColors r90, MutableInteractionSource r91, Composer r92, final int r93, final int r94, final int r95) {
        Composer r3 = r92.startRestartGroup(1708163690);
        ComposerKt.sourceInformation(r3, "C(OutlinedTextField)N(state,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,inputTransformation,outputTransformation,keyboardOptions,onKeyboardAction,lineLimits,scrollState,shape,colors,interactionSource)185@10504L7,202@11180L38,210@11525L20,187@10517L2817:OutlinedTextField.kt#jmzs0o");
        if ((r95 & 1) == 0) goto L6;
        int r7 = r93 | 6;
    L13:
        int r8 = r95 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L23:
        Modifier r11 = r74;
    L24:
        int r12 = r95 & 4;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        boolean r15 = r75;
    L35:
        int r16 = r95 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r7 = r7 | 3072;
    L46:
        int r20 = 8192;
        if ((r93 & 24576) != 0) goto L57;
        if ((r95 & 16) != 0) goto L54;
        if (r3.changed(r77) == false) goto L54;
        int r22 = 16384;
    L55:
        r7 = r7 | r22;
    L54:
        r22 = 8192;
    L57:
        int r23 = r95 & 32;
        if (r23 == 0) goto L60;
        r7 = r7 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r9 = r78;
    L67:
        int r27 = r95 & 64;
        if (r27 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r79;
    L77:
        int r13 = r95 & 128;
        if (r13 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r14 = r80;
    L87:
        int r0 = r95 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r95 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r95 & 1024;
        if (r2 == 0) goto L113;
        int r19 = r94 | 6;
    L120:
        int r4 = r95 & 2048;
        if (r4 == 0) goto L124;
        r19 = r19 | 48;
    L131:
        int r5 = r19;
        int r6 = r95 & 4096;
        if (r6 == 0) goto L134;
        int r18 = r5 | 384;
    L143:
        int r21 = r95 & 8192;
        if (r21 == 0) goto L146;
        int r26 = r18 | 3072;
    L155:
        if ((r94 & 24576) != 0) goto L165;
        if ((r95 & 16384) != 0) goto L162;
        if (r3.changed(r87) == false) goto L162;
        r20 = 16384;
    L162:
        r26 = r26 | r20;
    L165:
        if ((r94 & 196608) != 0) goto L175;
        if ((r95 & 32768) == 0) goto L169;
    L171:
        int r110 = 65536;
    L172:
        r26 = r26 | r110;
        goto L175
    L169:
        if (r3.changed(r88) == false) goto L171;
        r110 = 131072;
    L175:
        if ((r94 & 1572864) != 0) goto L185;
        if ((r95 & 65536) == 0) goto L179;
    L181:
        int r111 = 524288;
    L182:
        r26 = r26 | r111;
        goto L185
    L179:
        if (r3.changed(r89) == false) goto L181;
        r111 = 1048576;
    L185:
        if ((r94 & 12582912) != 0) goto L194;
        if ((r95 & 131072) == 0) goto L189;
    L191:
        int r112 = 4194304;
    L192:
        r26 = r26 | r112;
        goto L194
    L189:
        if (r3.changed(r90) == false) goto L191;
        r112 = 8388608;
    L194:
        int r52 = r95 & 262144;
        if (r52 == 0) goto L198;
        r26 = r26 | 100663296;
    L205:
        if ((r7 & 306783379) == 306783378) goto L207;
    L210:
        boolean r24 = true;
    L212:
        if (r3.shouldExecute(r24, r7 & 1) == false) goto L318;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "163@9330L7,174@9893L21,175@9953L22,176@10025L25");
        if ((r93 & 1) != 0) goto L216;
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
        if ((r95 & 16) == 0) goto L246;
        CompositionLocal r28 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r29 = r3.consume(r28);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-57345);
        TextStyle r55 = (TextStyle) r29;
    L247:
        int r56 = r7;
        if (r23 == 0) goto L250;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L251:
        if (r27 == 0) goto L253;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L254:
        if (r13 == 0) goto L256;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L257:
        if (r0 == 0) goto L259;
        Function2<? super Composer, ? super Integer, Unit> r60 = null;
    L260:
        if (r1 == 0) goto L262;
        boolean r61 = false;
    L263:
        if (r2 == 0) goto L265;
        InputTransformation r62 = null;
    L266:
        if (r4 == 0) goto L268;
        OutputTransformation r63 = null;
    L269:
        if (r6 == 0) goto L271;
        KeyboardOptions r64 = KeyboardOptions.Companion.getDefault();
    L272:
        if (r21 == 0) goto L274;
        KeyboardActionHandler r65 = null;
    L276:
        if ((r95 & 16384) == 0) goto L278;
        r26 = r26 & (-57345);
        TextFieldLineLimits r66 = TextFieldLineLimits.Companion.getDefault();
    L280:
        if ((32768 & r95) == 0) goto L282;
        r26 = r26 & (-458753);
        ScrollState r67 = ScrollKt.rememberScrollState(0, r3, 0, 1);
    L284:
        if ((r95 & 65536) == 0) goto L286;
        r26 = r26 & (-3670017);
        Shape r68 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
    L287:
        int r69 = r26;
        if ((r95 & 131072) == 0) goto L290;
        TextFieldColors r30 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r31 = r3;
        int r210 = r69 & (-29360129);
    L291:
        if (r52 == 0) goto L293;
        r11 = r25;
        TextFieldColors r32 = r30;
        int r113 = r210;
        r15 = r53;
        TextStyle r33 = r55;
        int r34 = r56;
        r9 = r57;
        r10 = r58;
        boolean r35 = r61;
        MutableInteractionSource r36 = null;
    L294:
        r31.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L297;
        ComposerKt.traceEventStart(1708163690, r34, r113, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:178)");
    L297:
        if (r36 != null) goto L302;
        r31.startReplaceGroup(1133021489);
        ComposerKt.sourceInformation(r31, "180@10194L39");
        ComposerKt.sourceInformationMarkerStart(r31, 867833073, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r114 = r31.rememberedValue();
        if (r114 != Composer.Companion.getEmpty()) goto L301;
        r114 = InteractionSourceKt.MutableInteractionSource();
        r31.updateRememberedValue(r114);
    L301:
        MutableInteractionSource r115 = (MutableInteractionSource) r114;
        ComposerKt.sourceInformationMarkerEnd(r31);
        r31.endReplaceGroup();
    L303:
        r31.startReplaceGroup(867838168);
        ComposerKt.sourceInformation(r31, "*182@10373L18");
        long r116 = r33.getColor-0d7_KjU();
        if (r116 != 16) goto L307;
        r116 = ((Color) r32.textColor(r15, r31, ((r34 >> 6) & 14) | ((r113 >> 18) & 112)).getValue()).unbox-impl();
    L307:
        r31.endReplaceGroup();
        TextStyle r117 = r33.merge(new TextStyle(r116, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        CompositionLocal r37 = CompositionLocalsKt.getLocalDensity();
        TextStyle r118 = r33;
        ComposerKt.sourceInformationMarkerStart(r31, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r38 = r31.consume(r37);
        ComposerKt.sourceInformationMarkerEnd(r31);
        Density r39 = (Density) r38;
        if (r9 == null) goto L313;
        r31.startReplaceGroup(1133492751);
        ComposerKt.sourceInformation(r31, "196@10930L2");
        Modifier r40 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r31, 867856588, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r41 = r31.rememberedValue();
        if (r41 != Composer.Companion.getEmpty()) goto L312;
        r41 = new OutlinedTextFieldKt$$ExternalSyntheticLambda2();
        r31.updateRememberedValue(r41);
    L312:
        ComposerKt.sourceInformationMarkerEnd(r31);
        Modifier r42 = PaddingKt.m1028paddingqDBjuR0$default(SemanticsModifierKt.semantics(r40, true, (Function1) r41), 0.0f, r39.toDp-GaN1DYA(OutlinedTextFieldTopPadding), 0.0f, 0.0f, 13, null);
        r31.endReplaceGroup();
    L314:
        Modifier r43 = SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(r11.then(r42), r35, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r31, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM());
        boolean r810 = r35;
        TextFieldColors r811 = r32;
        boolean r710 = r15;
        OutputTransformation r711 = r63;
        TextFieldLineLimits r712 = r66;
        Brush r44 = new SolidColor(((Color) r32.cursorColor(r35, r31, ((r34 >> 27) & 14) | ((r113 >> 18) & 112)).getValue()).unbox-impl(), null);
        int r45 = r113 << 12;
        Composer r812 = r31;
        MutableInteractionSource r813 = r115;
        boolean r713 = r15;
        boolean r714 = r54;
        InputTransformation r715 = r62;
        OutputTransformation r814 = r63;
        KeyboardOptions r815 = r64;
        KeyboardActionHandler r816 = r65;
        TextFieldLineLimits r817 = r66;
        ScrollState r818 = r67;
        BasicTextFieldKt.BasicTextField(r73, r43, r713, r714, r715, r117, r815, r816, r817, null, r813, r44, r814, new AnonymousClass3(r711, r73, r712, r710, r115, r810, r9, r10, r59, r60, r68, r811), r818, r812, ((((r34 & 8078) | (57344 & r45)) | (3670016 & r45)) | (29360128 & r45)) | (r45 & 234881024), ((r113 << 3) & 896) | ((r113 >> 3) & 57344), 512);
        Composer r47 = r812;
        if (ComposerKt.isTraceInProgress() == false) goto L317;
        ComposerKt.traceEventEnd();
    L317:
        final TextFieldColors r119 = r811;
        final MutableInteractionSource r120 = r36;
        final Function2<? super Composer, ? super Integer, Unit> r46 = r9;
        final Function2<? super Composer, ? super Integer, Unit> r48 = r10;
        final Modifier r49 = r11;
        final boolean r50 = r15;
        final TextStyle r51 = r118;
        final boolean r70 = r54;
        final Function2<? super Composer, ? super Integer, Unit> r71 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r72 = r60;
        final boolean r121 = r810;
        final InputTransformation r122 = r62;
        final OutputTransformation r123 = r63;
        final KeyboardOptions r124 = r64;
        final KeyboardActionHandler r125 = r65;
        final TextFieldLineLimits r126 = r66;
        final ScrollState r127 = r67;
        final Shape r128 = r68;
    L319:
        ScopeUpdateScope r96 = r47.endRestartGroup();
        if (r96 == null) goto L323;
        r96.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda3(r73, r49, r50, r70, r51, r46, r48, r71, r72, r121, r122, r123, r124, r125, r126, r127, r128, r119, r120, r93, r94, r95));
        return;
    L323:
        return;
    L313:
        r31.startReplaceGroup(1133878112);
        r31.endReplaceGroup();
        r42 = Modifier.Companion;
        goto L314
    L302:
        r31.startReplaceGroup(867832422);
        r31.endReplaceGroup();
        r115 = r36;
        goto L303
    L293:
        r36 = r91;
        r11 = r25;
        r32 = r30;
        r113 = r210;
        r15 = r53;
        r33 = r55;
        r34 = r56;
        r9 = r57;
        r10 = r58;
        r35 = r61;
        goto L294
    L290:
        r31 = r3;
        r30 = r90;
        r210 = r69;
        goto L291
    L286:
        r68 = r89;
        goto L287
    L282:
        r67 = r88;
        goto L284
    L278:
        r66 = r87;
        goto L280
    L274:
        r65 = r86;
        goto L276
    L271:
        r64 = r85;
        goto L272
    L268:
        r63 = r84;
        goto L269
    L265:
        r62 = r83;
        goto L266
    L262:
        r61 = r82;
        goto L263
    L259:
        r60 = r81;
        goto L260
    L256:
        r59 = r14;
        goto L257
    L253:
        r58 = r10;
        goto L254
    L250:
        r57 = r9;
        goto L251
    L246:
        r55 = r77;
        goto L247
    L242:
        r54 = r76;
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
        if ((r95 & 16) == 0) goto L222;
        r7 = r7 & (-57345);
    L222:
        if ((r95 & 16384) == 0) goto L225;
        r26 = r26 & (-57345);
    L225:
        if ((32768 & r95) == 0) goto L228;
        r26 = r26 & (-458753);
    L228:
        if ((r95 & 65536) == 0) goto L231;
        r26 = r26 & (-3670017);
    L231:
        if ((r95 & 131072) == 0) goto L233;
        r26 = r26 & (-29360129);
    L233:
        r31 = r3;
        r54 = r76;
        r33 = r77;
        r60 = r81;
        r35 = r82;
        r62 = r83;
        r63 = r84;
        r64 = r85;
        r65 = r86;
        r66 = r87;
        r67 = r88;
        r68 = r89;
        r32 = r90;
        r34 = r7;
        r59 = r14;
        r113 = r26;
        r36 = r91;
        goto L294
    L318:
        r47 = r3;
        r47.skipToGroupEnd();
        r70 = r76;
        r51 = r77;
        r123 = r84;
        r124 = r85;
        r127 = r88;
        r128 = r89;
        r119 = r90;
        r120 = r91;
        r46 = r9;
        r48 = r10;
        r49 = r11;
        r71 = r14;
        r50 = r15;
        r72 = r81;
        r121 = r82;
        r122 = r83;
        r125 = r86;
        r126 = r87;
        goto L319
    L207:
        if ((r26 & 38347923) != 38347922) goto L210;
        r24 = false;
        goto L212
    L198:
        if ((r94 & 100663296) != 0) goto L205;
        if (r3.changed(r91) == false) goto L202;
        int r129 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L203:
        r26 = r26 | r129;
        goto L205
    L202:
        r129 = 33554432;
        goto L203
    L146:
        r26 = r18;
        if ((r94 & 3072) != 0) goto L155;
        if (r3.changed(r86) == true) goto L152;
        r17 = 1024;
    L152:
        r26 = r26 | r17;
        goto L155
    L134:
        int r130 = r5;
        if ((r94 & 384) != 0) goto L142;
        if (r3.changed(r85) == false) goto L139;
        int r211 = 256;
    L140:
        r130 = r130 | r211;
        goto L142
    L139:
        r211 = 128;
    L142:
        r18 = r130;
        goto L143
    L124:
        if ((r94 & 48) != 0) goto L131;
        if (r3.changed(r84) == false) goto L128;
        int r212 = 32;
    L129:
        r19 = r19 | r212;
        goto L131
    L128:
        r212 = 16;
        goto L129
    L113:
        if ((r94 & 6) == 0) goto L115;
        r19 = r94;
        goto L120
    L115:
        if (r3.changed(r83) == false) goto L117;
        int r131 = 4;
    L118:
        r19 = r94 | r131;
        goto L120
    L117:
        r131 = 2;
        goto L118
    L102:
        if ((r93 & 805306368) != 0) goto L109;
        if (r3.changed(r82) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r93 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r81) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r80;
        if ((r93 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r14) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r79;
        if ((r93 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r213 = 1048576;
    L76:
        r7 = r7 | r213;
        goto L77
    L75:
        r213 = 524288;
        goto L76
    L60:
        r9 = r78;
        if ((r93 & 196608) != 0) goto L67;
        if (r3.changedInstance(r9) == false) goto L65;
        int r214 = 131072;
    L66:
        r7 = r7 | r214;
        goto L67
    L65:
        r214 = 65536;
        goto L66
    L39:
        if ((r93 & 3072) != 0) goto L46;
        if (r3.changed(r76) == false) goto L43;
        int r132 = 2048;
    L44:
        r7 = r7 | r132;
        goto L46
    L43:
        r132 = 1024;
        goto L44
    L28:
        if ((r93 & 384) != 0) goto L34;
        r15 = r75;
        if (r3.changed(r15) == false) goto L32;
        int r133 = 256;
    L33:
        r7 = r7 | r133;
        goto L35
    L32:
        r133 = 128;
        goto L33
    L17:
        if ((r93 & 48) != 0) goto L23;
        r11 = r74;
        if (r3.changed(r11) == false) goto L21;
        int r134 = 32;
    L22:
        r7 = r7 | r134;
        goto L24
    L21:
        r134 = 16;
        goto L22
    L6:
        if ((r93 & 6) == 0) goto L8;
        r7 = r93;
        goto L13
    L8:
        if (r3.changed(r73) == false) goto L10;
        int r97 = 4;
    L11:
        r7 = r97 | r93;
        goto L13
    L10:
        r97 = 2;
        goto L11
    }

    private static final Unit OutlinedTextField$lambda$3$lambda$2(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    public static final void OutlinedTextField(final String r73, final Function1<? super String, Unit> r74, Modifier r75, boolean r76, boolean r77, TextStyle r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, Function2<? super Composer, ? super Integer, Unit> r81, Function2<? super Composer, ? super Integer, Unit> r82, boolean r83, VisualTransformation r84, KeyboardOptions r85, KeyboardActions r86, boolean r87, int r88, int r89, MutableInteractionSource r90, Shape r91, TextFieldColors r92, Composer r93, final int r94, final int r95, final int r96) {
        Composer r3 = r93.startRestartGroup(801000036);
        ComposerKt.sourceInformation(r3, "C(OutlinedTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,interactionSource,shape,colors)346@19208L7,363@19884L38,372@20268L20,381@20622L1027,348@19221L2435:OutlinedTextField.kt#jmzs0o");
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
        int r17 = r5 | 384;
    L143:
        int r21 = r96 & 8192;
        if (r21 == 0) goto L146;
        int r24 = r17 | 3072;
    L154:
        int r25 = r96 & 16384;
        if (r25 == 0) goto L157;
        int r110 = r24 | 24576;
    L165:
        if ((r95 & 196608) != 0) goto L174;
        if ((r96 & 32768) == 0) goto L169;
    L171:
        int r111 = 65536;
    L172:
        r110 = r110 | r111;
        goto L174
    L169:
        if (r3.changed(r88) == false) goto L171;
        r111 = 131072;
    L174:
        int r112 = r96 & 65536;
        if (r112 == 0) goto L178;
        r110 = r110 | 1572864;
    L184:
        int r26 = r96 & 131072;
        if (r26 == 0) goto L188;
        r110 = r110 | 12582912;
    L195:
        if ((r95 & 100663296) != 0) goto L205;
        if ((r96 & 262144) == 0) goto L199;
    L201:
        int r27 = 33554432;
    L202:
        r110 = r110 | r27;
        goto L205
    L199:
        if (r3.changed(r91) == false) goto L201;
        r27 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L205:
        if ((r95 & 805306368) != 0) goto L215;
        if ((r96 & 524288) == 0) goto L209;
    L211:
        int r28 = 268435456;
    L212:
        r110 = r110 | r28;
        goto L215
    L209:
        if (r3.changed(r92) == false) goto L211;
        r28 = 536870912;
    L215:
        if ((r7 & 306783379) == 306783378) goto L217;
    L220:
        boolean r29 = true;
    L222:
        if (r3.shouldExecute(r29, r7 & 1) == false) goto L328;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "324@18064L7,337@18714L22,338@18786L25");
        if ((r94 & 1) != 0) goto L226;
    L241:
        if (r11 == 0) goto L243;
        Modifier r30 = (Modifier) Modifier.Companion;
    L244:
        if (r15 == 0) goto L246;
        boolean r53 = true;
    L247:
        if (r18 == 0) goto L249;
        boolean r54 = false;
    L251:
        if ((r96 & 32) == 0) goto L253;
        CompositionLocal r31 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r32 = r3.consume(r31);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r55 = (TextStyle) r32;
    L254:
        int r56 = r7;
        if (r23 == 0) goto L257;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L258:
        if (r12 == 0) goto L260;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L261:
        if (r0 == 0) goto L263;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L264:
        if (r1 == 0) goto L266;
        Function2<? super Composer, ? super Integer, Unit> r60 = null;
    L267:
        if (r2 == 0) goto L269;
        boolean r61 = false;
    L270:
        if (r4 == 0) goto L272;
        VisualTransformation r62 = VisualTransformation.Companion.getNone();
    L273:
        if (r8 == 0) goto L275;
        KeyboardOptions r63 = KeyboardOptions.Companion.getDefault();
    L276:
        if (r21 == 0) goto L278;
        KeyboardActions r64 = KeyboardActions.Companion.getDefault();
    L279:
        if (r25 == 0) goto L281;
        boolean r65 = false;
    L283:
        if ((32768 & r96) == 0) goto L288;
        if (r65 == false) goto L286;
        int r33 = 1;
    L287:
        r110 = r110 & (-458753);
        int r66 = r33;
    L289:
        if (r112 == 0) goto L291;
        int r67 = 1;
    L292:
        if (r26 == 0) goto L294;
        MutableInteractionSource r68 = null;
    L296:
        if ((262144 & r96) == 0) goto L298;
        Shape r69 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
        int r70 = r110 & (-234881025);
    L300:
        if ((r96 & 524288) == 0) goto L302;
        Composer r34 = r3;
        TextFieldColors r35 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        int r36 = r70 & (-1879048193);
        boolean r37 = r53;
        boolean r38 = r54;
        TextStyle r39 = r55;
        int r40 = r56;
        r10 = r57;
        boolean r41 = r61;
        VisualTransformation r113 = r62;
        KeyboardActions r114 = r64;
        boolean r115 = r65;
        int r116 = r66;
        int r117 = r67;
    L303:
        r34.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L307;
        ComposerKt.traceEventStart(801000036, r40, r36, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:339)");
    L307:
        if (r68 != null) goto L312;
        r34.startReplaceGroup(-245169385);
        ComposerKt.sourceInformation(r34, "341@18898L39");
        ComposerKt.sourceInformationMarkerStart(r34, 961922635, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r42 = r34.rememberedValue();
        if (r42 != Composer.Companion.getEmpty()) goto L311;
        r42 = InteractionSourceKt.MutableInteractionSource();
        r34.updateRememberedValue(r42);
    L311:
        MutableInteractionSource r43 = (MutableInteractionSource) r42;
        ComposerKt.sourceInformationMarkerEnd(r34);
        r34.endReplaceGroup();
    L313:
        r34.startReplaceGroup(961927730);
        ComposerKt.sourceInformation(r34, "*343@19077L18");
        long r118 = r39.getColor-0d7_KjU();
        if (r118 != 16) goto L317;
        r118 = ((Color) r35.textColor(r37, r34, ((r40 >> 9) & 14) | ((r36 >> 24) & 112)).getValue()).unbox-impl();
    L317:
        r34.endReplaceGroup();
        TextStyle r44 = r39.merge(new TextStyle(r118, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        int r119 = r40;
        CompositionLocal r45 = CompositionLocalsKt.getLocalDensity();
        final MutableInteractionSource r810 = r43;
        int r120 = r36;
        ComposerKt.sourceInformationMarkerStart(r34, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r46 = r34.consume(r45);
        ComposerKt.sourceInformationMarkerEnd(r34);
        Density r47 = (Density) r46;
        if (r10 == null) goto L323;
        r34.startReplaceGroup(-244698123);
        ComposerKt.sourceInformation(r34, "357@19634L2");
        Modifier r48 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r34, 961946150, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r49 = r34.rememberedValue();
        if (r49 != Composer.Companion.getEmpty()) goto L322;
        r49 = new OutlinedTextFieldKt$$ExternalSyntheticLambda4();
        r34.updateRememberedValue(r49);
    L322:
        ComposerKt.sourceInformationMarkerEnd(r34);
        Modifier r50 = PaddingKt.m1028paddingqDBjuR0$default(SemanticsModifierKt.semantics(r48, true, (Function1) r49), 0.0f, r47.toDp-GaN1DYA(OutlinedTextFieldTopPadding), 0.0f, 0.0f, 13, null);
        r34.endReplaceGroup();
    L324:
        Modifier r210 = r30;
        final boolean r811 = r41;
        final boolean r710 = r37;
        final TextFieldColors r812 = r35;
        final Function2<? super Composer, ? super Integer, Unit> r813 = r10;
        final boolean r711 = r115;
        final VisualTransformation r712 = r113;
        final Function2<? super Composer, ? super Integer, Unit> r814 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r815 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r816 = r60;
        final Shape r817 = r69;
        int r51 = r120 << 12;
        TextStyle r510 = r39;
        Composer r211 = r34;
        KeyboardOptions r121 = r63;
        boolean r52 = r38;
        BasicTextFieldKt.BasicTextField(r73, r74, SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(r30.then(r50), r41, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r34, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM()), r37, r52, r44, r121, r114, r115, r116, r117, r113, null, r810, new SolidColor(((Color) r35.cursorColor(r41, r34, (r120 & 14) | ((r120 >> 24) & 112)).getValue()).unbox-impl(), null), ComposableLambdaKt.rememberComposableLambda(-591103097, true, new AnonymousClass7(r73, r710, r711, r712, r810, r811, r813, r814, r815, r816, r817, r812), r34, 54), r211, ((((r119 & 64638) | (3670016 & r51)) | (29360128 & r51)) | (234881024 & r51)) | (r51 & 1879048192), (((r120 >> 18) & 14) | 196608) | (r120 & 112), 4096);
        Composer r410 = r211;
        if (ComposerKt.isTraceInProgress() == false) goto L327;
        ComposerKt.traceEventEnd();
    L327:
        VisualTransformation r71 = r113;
        final boolean r122 = r115;
        final VisualTransformation r123 = r71;
        final TextFieldColors r212 = r812;
        final boolean r72 = r37;
        final boolean r97 = r52;
        final int r124 = r116;
        final int r125 = r117;
        final Modifier r98 = r210;
        final TextStyle r99 = r510;
        final Function2<? super Composer, ? super Integer, Unit> r100 = r813;
        final Function2<? super Composer, ? super Integer, Unit> r101 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r102 = r59;
        final MutableInteractionSource r126 = r68;
        final Shape r127 = r69;
        final KeyboardOptions r128 = r121;
        final KeyboardActions r129 = r114;
        final Function2<? super Composer, ? super Integer, Unit> r130 = r60;
        final boolean r131 = r811;
    L329:
        ScopeUpdateScope r103 = r410.endRestartGroup();
        if (r103 == null) goto L333;
        r103.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda5(r73, r74, r98, r72, r97, r99, r100, r101, r102, r130, r131, r123, r128, r129, r122, r124, r125, r126, r127, r212, r94, r95, r96));
        return;
    L333:
        return;
    L323:
        r34.startReplaceGroup(-244312762);
        r34.endReplaceGroup();
        r50 = Modifier.Companion;
        goto L324
    L312:
        r34.startReplaceGroup(961921984);
        r34.endReplaceGroup();
        r43 = r68;
        goto L313
    L302:
        r34 = r3;
        r35 = r92;
        r37 = r53;
        r38 = r54;
        r39 = r55;
        r40 = r56;
        r10 = r57;
        r41 = r61;
        r113 = r62;
        r114 = r64;
        r115 = r65;
        r116 = r66;
        r117 = r67;
        r36 = r70;
        goto L303
    L298:
        r69 = r91;
        r70 = r110;
        goto L300
    L294:
        r68 = r90;
        goto L296
    L291:
        r67 = r89;
        goto L292
    L286:
        r33 = Integer.MAX_VALUE;
        goto L287
    L288:
        r66 = r88;
        goto L289
    L281:
        r65 = r87;
        goto L283
    L278:
        r64 = r86;
        goto L279
    L275:
        r63 = r85;
        goto L276
    L272:
        r62 = r84;
        goto L273
    L269:
        r61 = r83;
        goto L270
    L266:
        r60 = r82;
        goto L267
    L263:
        r59 = r81;
        goto L264
    L260:
        r58 = r13;
        goto L261
    L257:
        r57 = r10;
        goto L258
    L253:
        r55 = r9;
        goto L254
    L249:
        r54 = r6;
        goto L251
    L246:
        r53 = r76;
        goto L247
    L243:
        r30 = r14;
        goto L244
    L226:
        if (r3.getDefaultsInvalid() == true) goto L241;
        r3.skipToGroupEnd();
        if ((r96 & 32) == 0) goto L232;
        r7 = r7 & (-458753);
    L232:
        if ((32768 & r96) == 0) goto L235;
        r110 = r110 & (-458753);
    L235:
        if ((262144 & r96) == 0) goto L238;
        r110 = r110 & (-234881025);
    L238:
        if ((r96 & 524288) == 0) goto L240;
        r110 = r110 & (-1879048193);
    L240:
        r59 = r81;
        r60 = r82;
        r113 = r84;
        r63 = r85;
        r114 = r86;
        r115 = r87;
        r68 = r90;
        r69 = r91;
        r34 = r3;
        r38 = r6;
        r40 = r7;
        r39 = r9;
        r58 = r13;
        r30 = r14;
        r36 = r110;
        r37 = r76;
        r41 = r83;
        r116 = r88;
        r117 = r89;
        r35 = r92;
        goto L303
    L328:
        r410 = r3;
        r410.skipToGroupEnd();
        r72 = r76;
        r131 = r83;
        r123 = r84;
        r122 = r87;
        r124 = r88;
        r125 = r89;
        r126 = r90;
        r127 = r91;
        r212 = r92;
        r97 = r6;
        r99 = r9;
        r100 = r10;
        r101 = r13;
        r98 = r14;
        r102 = r81;
        r130 = r82;
        r128 = r85;
        r129 = r86;
        goto L329
    L217:
        if ((r110 & 306783379) != 306783378) goto L220;
        r29 = false;
        goto L222
    L188:
        if ((r95 & 12582912) != 0) goto L195;
        if (r3.changed(r90) == false) goto L192;
        int r213 = 8388608;
    L193:
        r110 = r110 | r213;
        goto L195
    L192:
        r213 = 4194304;
        goto L193
    L178:
        if ((r95 & 1572864) != 0) goto L184;
        if (r3.changed(r89) == false) goto L182;
        int r214 = 1048576;
    L183:
        r110 = r110 | r214;
        goto L184
    L182:
        r214 = 524288;
        goto L183
    L157:
        r110 = r24;
        if ((r95 & 24576) != 0) goto L165;
        if (r3.changed(r87) == false) goto L162;
        r19 = 16384;
    L162:
        r110 = r110 | r19;
        goto L165
    L146:
        int r215 = r17;
        if ((r95 & 3072) == 0) goto L149;
        r24 = r215;
        goto L154
    L149:
        if (r3.changed(r86) == true) goto L152;
        r16 = 1024;
    L152:
        r24 = r215 | r16;
        goto L154
    L134:
        int r216 = r5;
        if ((r95 & 384) != 0) goto L142;
        if (r3.changed(r85) == false) goto L139;
        int r217 = 256;
    L140:
        r216 = r216 | r217;
        goto L142
    L139:
        r217 = 128;
    L142:
        r17 = r216;
        goto L143
    L124:
        if ((r95 & 48) != 0) goto L131;
        if (r3.changed(r84) == false) goto L128;
        int r218 = 32;
    L129:
        r20 = r20 | r218;
        goto L131
    L128:
        r218 = 16;
        goto L129
    L113:
        if ((r95 & 6) == 0) goto L115;
        r20 = r95;
        goto L120
    L115:
        if (r3.changed(r83) == false) goto L117;
        int r219 = 4;
    L118:
        r20 = r95 | r219;
        goto L120
    L117:
        r219 = 2;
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
        int r220 = 8388608;
    L86:
        r7 = r7 | r220;
        goto L87
    L85:
        r220 = 4194304;
        goto L86
    L70:
        r10 = r79;
        if ((r94 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r221 = 1048576;
    L76:
        r7 = r7 | r221;
        goto L77
    L75:
        r221 = 524288;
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
        int r222 = 16384;
    L55:
        r7 = r7 | r222;
        goto L58
    L54:
        r222 = 8192;
        goto L55
    L39:
        if ((r94 & 3072) != 0) goto L46;
        if (r3.changed(r76) == false) goto L43;
        int r132 = 2048;
    L44:
        r7 = r7 | r132;
        goto L46
    L43:
        r132 = 1024;
        goto L44
    L28:
        if ((r94 & 384) != 0) goto L34;
        r14 = r75;
        if (r3.changed(r14) == false) goto L32;
        int r133 = 256;
    L33:
        r7 = r7 | r133;
        goto L35
    L32:
        r133 = 128;
        goto L33
    L17:
        if ((r94 & 48) != 0) goto L24;
        if (r3.changedInstance(r74) == false) goto L21;
        int r134 = 32;
    L22:
        r7 = r7 | r134;
        goto L24
    L21:
        r134 = 16;
        goto L22
    L6:
        if ((r94 & 6) == 0) goto L8;
        r7 = r94;
        goto L14
    L8:
        if (r3.changed(r73) == false) goto L10;
        int r104 = 4;
    L11:
        r7 = r104 | r94;
        goto L14
    L10:
        r104 = 2;
        goto L11
    }

    private static final Unit OutlinedTextField$lambda$9$lambda$8(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    public static final /* synthetic */ void OutlinedTextField(final String r70, final Function1 r71, Modifier r72, boolean r73, boolean r74, TextStyle r75, Function2 r76, Function2 r77, Function2 r78, Function2 r79, boolean r80, VisualTransformation r81, KeyboardOptions r82, KeyboardActions r83, boolean r84, int r85, MutableInteractionSource r86, Shape r87, TextFieldColors r88, Composer r89, final int r90, final int r91, final int r92) {
        Composer r3 = r89.startRestartGroup(1453565505);
        ComposerKt.sourceInformation(r3, "C(OutlinedTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,interactionSource,shape,colors)436@22763L417:OutlinedTextField.kt#jmzs0o");
        if ((r92 & 1) == 0) goto L6;
        int r7 = r90 | 6;
    L14:
        if ((r92 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L24:
        int r11 = r92 & 4;
        if (r11 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Modifier r14 = r72;
    L35:
        int r15 = r92 & 8;
        int r16 = 2048;
        if (r15 == 0) goto L39;
        r7 = r7 | 3072;
    L45:
        boolean r5 = r73;
    L46:
        int r18 = r92 & 16;
        int r19 = 16384;
        if (r18 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        boolean r6 = r74;
    L58:
        if ((r90 & 196608) != 0) goto L66;
        TextStyle r9 = r75;
        if ((r92 & 32) == 0) goto L62;
    L64:
        int r26 = 65536;
    L65:
        r7 = r7 | r26;
    L67:
        int r27 = r92 & 64;
        if (r27 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2 r10 = r76;
    L77:
        int r12 = r92 & 128;
        if (r12 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2 r13 = r77;
    L87:
        int r0 = r92 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r92 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L109:
        int r2 = r92 & 1024;
        if (r2 == 0) goto L113;
        int r21 = r91 | 6;
    L120:
        int r4 = r92 & 2048;
        if (r4 == 0) goto L124;
        r21 = r21 | 48;
    L131:
        int r8 = r21;
        int r17 = r92 & 4096;
        if (r17 == 0) goto L134;
        int r20 = r8 | 384;
    L143:
        int r22 = r92 & 8192;
        if (r22 == 0) goto L146;
        int r23 = r20 | 3072;
    L154:
        int r24 = r92 & 16384;
        if (r24 == 0) goto L157;
        int r110 = r23 | 24576;
    L165:
        int r111 = r92 & 32768;
        if (r111 == 0) goto L169;
        r110 = r110 | 196608;
    L175:
        int r25 = r92 & 65536;
        if (r25 == 0) goto L179;
        r110 = r110 | 1572864;
    L186:
        if ((r91 & 12582912) != 0) goto L196;
        if ((r92 & 131072) == 0) goto L190;
    L192:
        int r28 = 4194304;
    L193:
        r110 = r110 | r28;
        goto L196
    L190:
        if (r3.changed(r87) == false) goto L192;
        r28 = 8388608;
    L196:
        if ((r91 & 100663296) != 0) goto L206;
        if ((r92 & 262144) == 0) goto L200;
    L202:
        int r29 = 33554432;
    L203:
        r110 = r110 | r29;
        goto L206
    L200:
        if (r3.changed(r88) == false) goto L202;
        r29 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L206:
        if ((r7 & 306783379) == 306783378) goto L208;
    L211:
        boolean r30 = true;
    L213:
        if (r3.shouldExecute(r30, r7 & 1) == false) goto L294;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "421@22018L7,432@22578L39,433@22656L22,434@22728L25");
        if ((r90 & 1) != 0) goto L217;
    L229:
        if (r11 == 0) goto L231;
        Modifier r31 = (Modifier) Modifier.Companion;
    L232:
        if (r15 == 0) goto L234;
        boolean r32 = true;
    L235:
        if (r18 == 0) goto L237;
        boolean r53 = false;
    L239:
        if ((r92 & 32) == 0) goto L241;
        CompositionLocal r33 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r34 = r3.consume(r33);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-458753);
        TextStyle r54 = (TextStyle) r34;
    L242:
        int r55 = r7;
        if (r27 == 0) goto L245;
        Function2 r56 = null;
    L246:
        if (r12 == 0) goto L248;
        Function2 r57 = null;
    L249:
        if (r0 == 0) goto L251;
        Function2 r58 = null;
    L252:
        if (r1 == 0) goto L254;
        Function2 r59 = null;
    L255:
        if (r2 == 0) goto L257;
        boolean r60 = false;
    L258:
        if (r4 == 0) goto L260;
        VisualTransformation r61 = VisualTransformation.Companion.getNone();
    L261:
        if (r17 == 0) goto L263;
        KeyboardOptions r62 = KeyboardOptions.Companion.getDefault();
    L264:
        if (r22 == 0) goto L266;
        KeyboardActions r63 = KeyboardActions.Companion.getDefault();
    L267:
        if (r24 == 0) goto L269;
        boolean r64 = false;
    L270:
        if (r111 == 0) goto L272;
        int r65 = Integer.MAX_VALUE;
    L273:
        if (r25 == 0) goto L278;
        ComposerKt.sourceInformationMarkerStart(r3, 1012108520, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r35 = r3.rememberedValue();
        if (r35 != Composer.Companion.getEmpty()) goto L277;
        r35 = InteractionSourceKt.MutableInteractionSource();
        r3.updateRememberedValue(r35);
    L277:
        ComposerKt.sourceInformationMarkerEnd(r3);
        MutableInteractionSource r66 = (MutableInteractionSource) r35;
    L280:
        if ((r92 & 131072) == 0) goto L282;
        r110 = r110 & (-29360129);
        Shape r67 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
    L283:
        int r68 = r110;
        if ((262144 & r92) == 0) goto L286;
        Composer r47 = r3;
        Modifier r36 = r31;
        boolean r37 = r32;
        TextFieldColors r210 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r47, 0, 0, 48, 2097151);
        int r38 = r68 & (-234881025);
        boolean r39 = r53;
        r9 = r54;
        int r40 = r55;
        r10 = r56;
        Function2 r112 = r57;
        Function2 r113 = r58;
        Function2 r114 = r59;
        boolean r115 = r60;
        VisualTransformation r116 = r61;
        KeyboardOptions r117 = r62;
        KeyboardActions r118 = r63;
        boolean r119 = r64;
        int r120 = r65;
        MutableInteractionSource r211 = r66;
        Shape r212 = r67;
    L287:
        r47.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L290;
        ComposerKt.traceEventStart(1453565505, r40, r38, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:435)");
    L290:
        int r213 = r40 & 2147483646;
        int r41 = ((((((r38 & 14) | 1572864) | (r38 & 112)) | (r38 & 896)) | (r38 & 7168)) | (57344 & r38)) | (458752 & r38);
        int r42 = r38 << 3;
        OutlinedTextField(r70, r71, r36, r37, r39, r9, r10, r112, r113, r114, r115, r116, r117, r118, r119, r120, 1, r211, r212, r210, r47, r213, ((r41 | (29360128 & r42)) | (234881024 & r42)) | (r42 & 1879048192), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L293;
        ComposerKt.traceEventEnd();
    L293:
        final Modifier r43 = r36;
        final boolean r44 = r37;
        final boolean r45 = r39;
        final TextStyle r46 = r9;
        final Function2 r48 = r10;
        final Function2 r49 = r112;
        final Function2 r50 = r113;
        final Function2 r121 = r114;
        final boolean r122 = r115;
        final VisualTransformation r123 = r116;
        final KeyboardOptions r124 = r117;
        final KeyboardActions r125 = r118;
        final boolean r126 = r119;
        final int r127 = r120;
        final MutableInteractionSource r128 = r211;
        final Shape r129 = r212;
        final TextFieldColors r130 = r210;
    L295:
        ScopeUpdateScope r51 = r47.endRestartGroup();
        if (r51 == null) goto L299;
        r51.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda1(r70, r71, r43, r44, r45, r46, r48, r49, r50, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r90, r91, r92));
        return;
    L299:
        return;
    L286:
        r47 = r3;
        r210 = r88;
        r36 = r31;
        r37 = r32;
        r39 = r53;
        r9 = r54;
        r40 = r55;
        r10 = r56;
        r112 = r57;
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
        r38 = r68;
        goto L287
    L282:
        r67 = r87;
        goto L283
    L278:
        r66 = r86;
        goto L280
    L272:
        r65 = r85;
        goto L273
    L269:
        r64 = r84;
        goto L270
    L266:
        r63 = r83;
        goto L267
    L263:
        r62 = r82;
        goto L264
    L260:
        r61 = r81;
        goto L261
    L257:
        r60 = r80;
        goto L258
    L254:
        r59 = r79;
        goto L255
    L251:
        r58 = r78;
        goto L252
    L248:
        r57 = r13;
        goto L249
    L245:
        r56 = r10;
        goto L246
    L241:
        r54 = r9;
        goto L242
    L237:
        r53 = r6;
        goto L239
    L234:
        r32 = r5;
        goto L235
    L231:
        r31 = r14;
        goto L232
    L217:
        if (r3.getDefaultsInvalid() == true) goto L229;
        r3.skipToGroupEnd();
        if ((r92 & 32) == 0) goto L223;
        r7 = r7 & (-458753);
    L223:
        if ((r92 & 131072) == 0) goto L226;
        r110 = r110 & (-29360129);
    L226:
        if ((262144 & r92) == 0) goto L228;
        r110 = r110 & (-234881025);
    L228:
        r113 = r78;
        r116 = r81;
        r117 = r82;
        r119 = r84;
        r120 = r85;
        r211 = r86;
        r212 = r87;
        r210 = r88;
        r47 = r3;
        r39 = r6;
        r40 = r7;
        r112 = r13;
        r36 = r14;
        r38 = r110;
        r114 = r79;
        r115 = r80;
        r118 = r83;
        r37 = r5;
        goto L287
    L294:
        r47 = r3;
        r47.skipToGroupEnd();
        r122 = r80;
        r123 = r81;
        r126 = r84;
        r127 = r85;
        r128 = r86;
        r129 = r87;
        r130 = r88;
        r44 = r5;
        r45 = r6;
        r46 = r9;
        r48 = r10;
        r49 = r13;
        r43 = r14;
        r50 = r78;
        r121 = r79;
        r124 = r82;
        r125 = r83;
        goto L295
    L208:
        if ((r110 & 38347923) != 38347922) goto L211;
        r30 = false;
        goto L213
    L179:
        if ((r91 & 1572864) != 0) goto L186;
        if (r3.changed(r86) == false) goto L183;
        int r214 = 1048576;
    L184:
        r110 = r110 | r214;
        goto L186
    L183:
        r214 = 524288;
        goto L184
    L169:
        if ((r91 & 196608) != 0) goto L175;
        if (r3.changed(r85) == false) goto L173;
        int r215 = 131072;
    L174:
        r110 = r110 | r215;
        goto L175
    L173:
        r215 = 65536;
        goto L174
    L157:
        r110 = r23;
        if ((r91 & 24576) != 0) goto L165;
        if (r3.changed(r84) == true) goto L163;
        r19 = 8192;
    L163:
        r110 = r110 | r19;
        goto L165
    L146:
        int r216 = r20;
        if ((r91 & 3072) == 0) goto L149;
        r23 = r216;
        goto L154
    L149:
        if (r3.changed(r83) == true) goto L152;
        r16 = 1024;
    L152:
        r23 = r216 | r16;
        goto L154
    L134:
        int r217 = r8;
        if ((r91 & 384) != 0) goto L142;
        if (r3.changed(r82) == false) goto L139;
        int r218 = 256;
    L140:
        r217 = r217 | r218;
        goto L142
    L139:
        r218 = 128;
    L142:
        r20 = r217;
        goto L143
    L124:
        if ((r91 & 48) != 0) goto L131;
        if (r3.changed(r81) == false) goto L128;
        int r219 = 32;
    L129:
        r21 = r21 | r219;
        goto L131
    L128:
        r219 = 16;
        goto L129
    L113:
        if ((r91 & 6) == 0) goto L115;
        r21 = r91;
        goto L120
    L115:
        if (r3.changed(r80) == false) goto L117;
        int r220 = 4;
    L118:
        r21 = r91 | r220;
        goto L120
    L117:
        r220 = 2;
        goto L118
    L102:
        if ((r90 & 805306368) != 0) goto L109;
        if (r3.changedInstance(r79) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L109
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r90 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r78) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r13 = r77;
        if ((r90 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r13) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r76;
        if ((r90 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r221 = 1048576;
    L76:
        r7 = r7 | r221;
        goto L77
    L75:
        r221 = 524288;
        goto L76
    L62:
        if (r3.changed(r9) == false) goto L64;
        r26 = 131072;
        goto L65
    L66:
        r9 = r75;
        goto L67
    L50:
        if ((r90 & 24576) != 0) goto L56;
        r6 = r74;
        if (r3.changed(r6) == false) goto L54;
        int r222 = 16384;
    L55:
        r7 = r7 | r222;
        goto L58
    L54:
        r222 = 8192;
        goto L55
    L39:
        if ((r90 & 3072) != 0) goto L45;
        r5 = r73;
        if (r3.changed(r5) == false) goto L43;
        int r131 = 2048;
    L44:
        r7 = r7 | r131;
        goto L46
    L43:
        r131 = 1024;
        goto L44
    L28:
        if ((r90 & 384) != 0) goto L34;
        r14 = r72;
        if (r3.changed(r14) == false) goto L32;
        int r132 = 256;
    L33:
        r7 = r7 | r132;
        goto L35
    L32:
        r132 = 128;
        goto L33
    L17:
        if ((r90 & 48) != 0) goto L24;
        if (r3.changedInstance(r71) == false) goto L21;
        int r133 = 32;
    L22:
        r7 = r7 | r133;
        goto L24
    L21:
        r133 = 16;
        goto L22
    L6:
        if ((r90 & 6) == 0) goto L8;
        r7 = r90;
        goto L14
    L8:
        if (r3.changed(r70) == false) goto L10;
        int r52 = 4;
    L11:
        r7 = r52 | r90;
        goto L14
    L10:
        r52 = 2;
        goto L11
    }

    public static final void OutlinedTextField(final TextFieldValue r73, final Function1<? super TextFieldValue, Unit> r74, Modifier r75, boolean r76, boolean r77, TextStyle r78, Function2<? super Composer, ? super Integer, Unit> r79, Function2<? super Composer, ? super Integer, Unit> r80, Function2<? super Composer, ? super Integer, Unit> r81, Function2<? super Composer, ? super Integer, Unit> r82, boolean r83, VisualTransformation r84, KeyboardOptions r85, KeyboardActions r86, boolean r87, int r88, int r89, MutableInteractionSource r90, Shape r91, TextFieldColors r92, Composer r93, final int r94, final int r95, final int r96) {
        Composer r3 = r93.startRestartGroup(-365650761);
        ComposerKt.sourceInformation(r3, "C(OutlinedTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,interactionSource,shape,colors)553@29149L7,570@29825L38,579@30209L20,588@30563L1032,555@29162L2440:OutlinedTextField.kt#jmzs0o");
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
        if (r3.shouldExecute(r29, r7 & 1) == false) goto L331;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "531@28011L7,544@28655L22,545@28727L25");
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
        Shape r68 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
    L302:
        int r69 = r33;
        if ((r96 & 524288) == 0) goto L305;
        TextFieldColors r36 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r37 = r3;
        KeyboardActions r113 = r34;
        int r38 = r69 & (-1879048193);
        boolean r39 = r53;
        boolean r40 = r54;
        TextStyle r41 = r55;
        int r42 = r56;
        VisualTransformation r114 = r62;
        KeyboardOptions r115 = r63;
        boolean r116 = r64;
        int r117 = r65;
        int r118 = r66;
        TextFieldColors r43 = r36;
        boolean r44 = r61;
    L306:
        r37.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L310;
        ComposerKt.traceEventStart(-365650761, r42, r38, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:546)");
    L310:
        if (r67 != null) goto L315;
        r37.startReplaceGroup(-1063693660);
        ComposerKt.sourceInformation(r37, "548@28839L39");
        ComposerKt.sourceInformationMarkerStart(r37, 796971294, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r45 = r37.rememberedValue();
        if (r45 != Composer.Companion.getEmpty()) goto L314;
        r45 = InteractionSourceKt.MutableInteractionSource();
        r37.updateRememberedValue(r45);
    L314:
        ComposerKt.sourceInformationMarkerEnd(r37);
        r37.endReplaceGroup();
        MutableInteractionSource r119 = (MutableInteractionSource) r45;
    L316:
        r37.startReplaceGroup(796976389);
        ComposerKt.sourceInformation(r37, "*550@29018L18");
        long r120 = r41.getColor-0d7_KjU();
        if (r120 != 16) goto L320;
        r120 = ((Color) r43.textColor(r39, r37, ((r42 >> 9) & 14) | ((r38 >> 24) & 112)).getValue()).unbox-impl();
    L320:
        r37.endReplaceGroup();
        TextStyle r46 = r41.merge(new TextStyle(r120, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        CompositionLocal r47 = CompositionLocalsKt.getLocalDensity();
        TextStyle r810 = r41;
        ComposerKt.sourceInformationMarkerStart(r37, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r48 = r37.consume(r47);
        ComposerKt.sourceInformationMarkerEnd(r37);
        Density r49 = (Density) r48;
        if (r57 == null) goto L326;
        r37.startReplaceGroup(-1063222398);
        ComposerKt.sourceInformation(r37, "564@29575L2");
        Modifier r50 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r37, 796994809, "CC(remember):OutlinedTextField.kt#9igjgp");
        Object r51 = r37.rememberedValue();
        if (r51 != Composer.Companion.getEmpty()) goto L325;
        r51 = new OutlinedTextFieldKt$$ExternalSyntheticLambda8();
        r37.updateRememberedValue(r51);
    L325:
        ComposerKt.sourceInformationMarkerEnd(r37);
        Modifier r52 = PaddingKt.m1028paddingqDBjuR0$default(SemanticsModifierKt.semantics(r50, true, (Function1) r51), 0.0f, r49.toDp-GaN1DYA(OutlinedTextFieldTopPadding), 0.0f, 0.0f, 13, null);
        r37.endReplaceGroup();
    L327:
        Modifier r210 = r30;
        final boolean r811 = r44;
        final TextFieldColors r812 = r43;
        final boolean r710 = r39;
        final boolean r711 = r116;
        final VisualTransformation r712 = r114;
        final MutableInteractionSource r813 = r119;
        final Function2<? super Composer, ? super Integer, Unit> r814 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r815 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r816 = r59;
        final Function2<? super Composer, ? super Integer, Unit> r817 = r60;
        final Shape r818 = r68;
        int r70 = r38 << 12;
        boolean r71 = r40;
        Composer r211 = r37;
        BasicTextFieldKt.BasicTextField(r73, r74, SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(r30.then(r52), r44, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r37, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM()), r39, r71, r46, r115, r113, r116, r117, r118, r114, null, r119, new SolidColor(((Color) r43.cursorColor(r44, r37, (r38 & 14) | ((r38 >> 24) & 112)).getValue()).unbox-impl(), null), ComposableLambdaKt.rememberComposableLambda(-1881867558, true, new AnonymousClass13(r73, r710, r711, r712, r813, r811, r814, r815, r816, r817, r818, r812), r37, 54), r211, ((((r42 & 64638) | (3670016 & r70)) | (29360128 & r70)) | (234881024 & r70)) | (r70 & 1879048192), (((r38 >> 18) & 14) | 196608) | (r38 & 112), 4096);
        Composer r410 = r211;
        if (ComposerKt.isTraceInProgress() == false) goto L330;
        ComposerKt.traceEventEnd();
    L330:
        VisualTransformation r72 = r114;
        final boolean r121 = r116;
        final VisualTransformation r122 = r72;
        final TextStyle r97 = r810;
        final TextFieldColors r212 = r812;
        final boolean r98 = r39;
        final boolean r99 = r71;
        final int r123 = r117;
        final int r124 = r118;
        final Modifier r100 = r210;
        final Function2<? super Composer, ? super Integer, Unit> r101 = r57;
        final Function2<? super Composer, ? super Integer, Unit> r102 = r58;
        final Function2<? super Composer, ? super Integer, Unit> r103 = r59;
        final MutableInteractionSource r125 = r67;
        final Shape r126 = r68;
        final KeyboardOptions r127 = r115;
        final KeyboardActions r128 = r113;
        final Function2<? super Composer, ? super Integer, Unit> r129 = r60;
        final boolean r130 = r811;
    L332:
        ScopeUpdateScope r104 = r410.endRestartGroup();
        if (r104 == null) goto L336;
        r104.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda9(r73, r74, r100, r98, r99, r97, r101, r102, r103, r129, r130, r122, r127, r128, r121, r123, r124, r125, r126, r212, r94, r95, r96));
        return;
    L336:
        return;
    L326:
        r37.startReplaceGroup(-1062837037);
        r37.endReplaceGroup();
        r52 = Modifier.Companion;
        goto L327
    L315:
        r37.startReplaceGroup(796970643);
        r37.endReplaceGroup();
        r119 = r67;
        goto L316
    L305:
        r37 = r3;
        r43 = r92;
        r113 = r34;
        r39 = r53;
        r40 = r54;
        r41 = r55;
        r42 = r56;
        r44 = r61;
        r114 = r62;
        r115 = r63;
        r116 = r64;
        r117 = r65;
        r118 = r66;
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
        TextStyle r105 = r9;
        r38 = r28;
        r41 = r105;
        r59 = r81;
        r60 = r82;
        r44 = r83;
        r114 = r84;
        r113 = r86;
        r116 = r87;
        r67 = r90;
        r68 = r91;
        r37 = r3;
        r40 = r6;
        r42 = r7;
        r57 = r10;
        r58 = r13;
        r30 = r14;
        r39 = r76;
        r115 = r85;
        r117 = r88;
        r118 = r89;
        r43 = r92;
        goto L306
    L331:
        r410 = r3;
        r410.skipToGroupEnd();
        r98 = r76;
        r130 = r83;
        r122 = r84;
        r121 = r87;
        r123 = r88;
        r124 = r89;
        r125 = r90;
        r126 = r91;
        r212 = r92;
        r99 = r6;
        r97 = r9;
        r101 = r10;
        r102 = r13;
        r100 = r14;
        r103 = r81;
        r129 = r82;
        r127 = r85;
        r128 = r86;
        goto L332
    L216:
        if ((306783379 & r28) != 306783378) goto L219;
        r29 = false;
        goto L221
    L187:
        if ((r95 & 12582912) != 0) goto L194;
        if (r3.changed(r90) == false) goto L191;
        int r213 = 8388608;
    L192:
        r110 = r110 | r213;
        goto L194
    L191:
        r213 = 4194304;
        goto L192
    L177:
        if ((r95 & 1572864) != 0) goto L183;
        if (r3.changed(r89) == false) goto L181;
        int r214 = 1048576;
    L182:
        r110 = r110 | r214;
        goto L183
    L181:
        r214 = 524288;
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
        int r215 = 256;
    L140:
        r21 = r21 | r215;
        goto L143
    L139:
        r215 = 128;
        goto L140
    L124:
        if ((r95 & 48) != 0) goto L131;
        if (r3.changed(r84) == false) goto L128;
        int r216 = 32;
    L129:
        r20 = r20 | r216;
        goto L131
    L128:
        r216 = 16;
        goto L129
    L113:
        if ((r95 & 6) == 0) goto L115;
        r20 = r95;
        goto L120
    L115:
        if (r3.changed(r83) == false) goto L117;
        int r217 = 4;
    L118:
        r20 = r95 | r217;
        goto L120
    L117:
        r217 = 2;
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
        int r218 = 8388608;
    L86:
        r7 = r7 | r218;
        goto L87
    L85:
        r218 = 4194304;
        goto L86
    L70:
        r10 = r79;
        if ((r94 & 1572864) != 0) goto L77;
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
        r22 = 131072;
        goto L65
    L66:
        r9 = r78;
        goto L67
    L50:
        if ((r94 & 24576) != 0) goto L56;
        r6 = r77;
        if (r3.changed(r6) == false) goto L54;
        int r220 = 16384;
    L55:
        r7 = r7 | r220;
        goto L58
    L54:
        r220 = 8192;
        goto L55
    L39:
        if ((r94 & 3072) != 0) goto L46;
        if (r3.changed(r76) == false) goto L43;
        int r131 = 2048;
    L44:
        r7 = r7 | r131;
        goto L46
    L43:
        r131 = 1024;
        goto L44
    L28:
        if ((r94 & 384) != 0) goto L34;
        r14 = r75;
        if (r3.changed(r14) == false) goto L32;
        int r132 = 256;
    L33:
        r7 = r7 | r132;
        goto L35
    L32:
        r132 = 128;
        goto L33
    L17:
        if ((r94 & 48) != 0) goto L24;
        if (r3.changedInstance(r74) == false) goto L21;
        int r133 = 32;
    L22:
        r7 = r7 | r133;
        goto L24
    L21:
        r133 = 16;
        goto L22
    L6:
        if ((r94 & 6) == 0) goto L8;
        r7 = r94;
        goto L14
    L8:
        if (r3.changed(r73) == false) goto L10;
        int r106 = 4;
    L11:
        r7 = r106 | r94;
        goto L14
    L10:
        r106 = 2;
        goto L11
    }

    private static final Unit OutlinedTextField$lambda$17$lambda$16(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    public static final /* synthetic */ void OutlinedTextField(final TextFieldValue r71, final Function1 r72, Modifier r73, boolean r74, boolean r75, TextStyle r76, Function2 r77, Function2 r78, Function2 r79, Function2 r80, boolean r81, VisualTransformation r82, KeyboardOptions r83, KeyboardActions r84, boolean r85, int r86, MutableInteractionSource r87, Shape r88, TextFieldColors r89, Composer r90, final int r91, final int r92, final int r93) {
        Composer r3 = r90.startRestartGroup(1710103060);
        ComposerKt.sourceInformation(r3, "C(OutlinedTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,visualTransformation,keyboardOptions,keyboardActions,singleLine,maxLines,interactionSource,shape,colors)643@32719L417:OutlinedTextField.kt#jmzs0o");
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
        ComposerKt.sourceInformation(r3, "628@31980L7,639@32534L39,640@32612L22,641@32684L25");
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
        ComposerKt.sourceInformationMarkerStart(r3, -1563403973, "CC(remember):OutlinedTextField.kt#9igjgp");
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
        Shape r67 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
    L286:
        int r68 = r34;
        if ((262144 & r93) == 0) goto L289;
        Composer r47 = r3;
        KeyboardActions r112 = r35;
        Modifier r37 = r31;
        TextFieldColors r210 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r47, 0, 0, 48, 2097151);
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
        ComposerKt.traceEventStart(1710103060, r40, r29, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:642)");
    L293:
        int r213 = r40 & 2147483646;
        int r41 = ((((((r29 & 14) | 1572864) | (r29 & 112)) | (r29 & 896)) | (r29 & 7168)) | (57344 & r29)) | (458752 & r29);
        int r42 = r29 << 3;
        OutlinedTextField(r71, r72, r37, r38, r39, r9, r10, r113, r114, r115, r116, r117, r118, r112, r119, r120, 1, r211, r212, r210, r47, r213, ((r41 | (29360128 & r42)) | (234881024 & r42)) | (r42 & 1879048192), 0);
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
        r51.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda7(r71, r72, r43, r44, r45, r46, r48, r49, r50, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r91, r92, r93));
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

    public static final void OutlinedTextFieldLayout(final Modifier r29, final Function2<? super Composer, ? super Integer, Unit> r30, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> r31, Function2<? super Composer, ? super Integer, Unit> r32, final Function2<? super Composer, ? super Integer, Unit> r33, final Function2<? super Composer, ? super Integer, Unit> r34, final boolean r35, final float r36, final Function1<? super Size, Unit> r37, final Function2<? super Composer, ? super Integer, Unit> r38, final PaddingValues r39, Composer r40, final int r41, final int r42) {
        Composer r13 = r40.startRestartGroup(36320288);
        ComposerKt.sourceInformation(r13, "C(OutlinedTextFieldLayout)N(modifier,textField,placeholder,label,leading,trailing,singleLine,animationProgress,onLabelMeasured,border,paddingValues)687@33864L268,695@34180L7,696@34192L2415:OutlinedTextField.kt#jmzs0o");
        if ((r41 & 6) == 0) goto L5;
        int r14 = r41;
    L11:
        if ((r41 & 48) != 0) goto L18;
        if (r13.changedInstance(r30) == false) goto L15;
        int r16 = 32;
    L16:
        r14 = r14 | r16;
        goto L18
    L15:
        r16 = 16;
    L18:
        if ((r41 & 384) != 0) goto L25;
        if (r13.changedInstance(r31) == false) goto L22;
        int r0 = 256;
    L23:
        r14 = r14 | r0;
        goto L25
    L22:
        r0 = 128;
    L25:
        if ((r41 & 3072) != 0) goto L32;
        if (r13.changedInstance(r32) == false) goto L29;
        int r1 = 2048;
    L30:
        r14 = r14 | r1;
        goto L32
    L29:
        r1 = 1024;
    L32:
        if ((r41 & 24576) != 0) goto L39;
        if (r13.changedInstance(r33) == false) goto L36;
        int r2 = 16384;
    L37:
        r14 = r14 | r2;
        goto L39
    L36:
        r2 = 8192;
    L39:
        if ((196608 & r41) != 0) goto L46;
        if (r13.changedInstance(r34) == false) goto L43;
        int r3 = 131072;
    L44:
        r14 = r14 | r3;
        goto L46
    L43:
        r3 = 65536;
    L46:
        if ((1572864 & r41) != 0) goto L53;
        if (r13.changed(r35) == false) goto L50;
        int r4 = 1048576;
    L51:
        r14 = r14 | r4;
        goto L53
    L50:
        r4 = 524288;
    L53:
        if ((12582912 & r41) != 0) goto L60;
        if (r13.changed(r36) == false) goto L57;
        int r5 = 8388608;
    L58:
        r14 = r14 | r5;
        goto L60
    L57:
        r5 = 4194304;
    L60:
        if ((100663296 & r41) != 0) goto L67;
        if (r13.changedInstance(r37) == false) goto L64;
        int r6 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L65:
        r14 = r14 | r6;
        goto L67
    L64:
        r6 = 33554432;
    L67:
        if ((805306368 & r41) != 0) goto L74;
        if (r13.changedInstance(r38) == false) goto L71;
        int r7 = 536870912;
    L72:
        r14 = r14 | r7;
        goto L74
    L71:
        r7 = 268435456;
    L74:
        if ((r42 & 6) == 0) goto L76;
        int r8 = r42;
    L82:
        if ((r14 & 306783379) == 306783378) goto L84;
    L87:
        boolean r12 = true;
    L89:
        if (r13.shouldExecute(r12, r14 & 1) == true) goto L91;
        final Function2<? super Composer, ? super Integer, Unit> r9 = r32;
        r13.skipToGroupEnd();
    L200:
        ScopeUpdateScope r15 = r13.endRestartGroup();
        if (r15 == null) goto L204;
        r15.updateScope(new OutlinedTextFieldKt$$ExternalSyntheticLambda6(r29, r30, r31, r9, r33, r34, r35, r36, r37, r38, r39, r41, r42));
        return;
    L204:
        return;
    L91:
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(36320288, r14, r8, "androidx.compose.material.OutlinedTextFieldLayout (OutlinedTextField.kt:685)");
    L93:
        ComposerKt.sourceInformationMarkerStart(r13, 544074092, "CC(remember):OutlinedTextField.kt#9igjgp");
        if ((234881024 & r14) != 67108864) goto L96;
        boolean r17 = true;
    L98:
        if ((3670016 & r14) != 1048576) goto L100;
        boolean r10 = true;
    L101:
        boolean r11 = r10 | r17;
        if ((29360128 & r14) != 8388608) goto L104;
        boolean r18 = true;
    L105:
        boolean r19 = r11 | r18;
        if ((r8 & 14) != 4) goto L108;
        boolean r20 = true;
    L109:
        boolean r21 = r20 | r19;
        Object r22 = r13.rememberedValue();
        if (r21 == false) goto L112;
    L113:
        r22 = new OutlinedTextFieldMeasurePolicy(r37, r35, r36, r39);
        r13.updateRememberedValue(r22);
    L114:
        OutlinedTextFieldMeasurePolicy r23 = (OutlinedTextFieldMeasurePolicy) r22;
        ComposerKt.sourceInformationMarkerEnd(r13);
        CompositionLocal r24 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r25 = r13.consume(r24);
        ComposerKt.sourceInformationMarkerEnd(r13);
        LayoutDirection r26 = (LayoutDirection) r25;
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r110 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r111 = r13.getCurrentCompositionLocalMap();
        Modifier r27 = ComposedModifierKt.materializeModifier(r13, r29);
        Function0 r28 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L117;
        ComposablesKt.invalidApplier();
    L117:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L120;
        r13.createNode(r28);
    L121:
        Composer r43 = Updater.constructor-impl(r13);
        Updater.set-impl(r43, r23, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r43, r111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r44 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r43.getInserting() == false) goto L124;
    L125:
        r43.updateRememberedValue(Integer.valueOf(r110));
        r43.apply(Integer.valueOf(r110), r44);
    L126:
        Updater.set-impl(r43, r27, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, 1336985421, "C704@34696L8,744@36249L183:OutlinedTextField.kt#jmzs0o");
        r38.invoke(r13, Integer.valueOf((r14 >> 27) & 14));
        if (r33 == null) goto L141;
        r13.startReplaceGroup(1336978507);
        ComposerKt.sourceInformation(r13, "707@34757L224");
        Modifier r45 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.LeadingId));
        Alignment r112 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r13, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r113 = BoxKt.maybeCachedBoxMeasurePolicy(r112, false);
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r114 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r46 = r13.getCurrentCompositionLocalMap();
        Modifier r47 = ComposedModifierKt.materializeModifier(r13, r45);
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        int r210 = r14;
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L131;
        ComposablesKt.invalidApplier();
    L131:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L134;
        r13.createNode(r115);
    L135:
        Composer r116 = Updater.constructor-impl(r13);
        Updater.set-impl(r116, r113, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r116, r46, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r48 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r116.getInserting() == false) goto L138;
    L139:
        r116.updateRememberedValue(Integer.valueOf(r114));
        r116.apply(Integer.valueOf(r114), r48);
    L140:
        Updater.set-impl(r116, r47, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r49 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, 2068226786, "C711@34954L9:OutlinedTextField.kt#jmzs0o");
        r33.invoke(r13, Integer.valueOf((r210 >> 12) & 14));
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endReplaceGroup();
    L142:
        if (r34 == null) goto L156;
        r13.startReplaceGroup(1337267241);
        ComposerKt.sourceInformation(r13, "715@35048L226");
        Modifier r50 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.TrailingId));
        Alignment r51 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r13, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r52 = BoxKt.maybeCachedBoxMeasurePolicy(r51, false);
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r117 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r118 = r13.getCurrentCompositionLocalMap();
        Modifier r53 = ComposedModifierKt.materializeModifier(r13, r50);
        Function0 r119 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L146;
        ComposablesKt.invalidApplier();
    L146:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L149;
        r13.createNode(r119);
    L150:
        Composer r54 = Updater.constructor-impl(r13);
        Updater.set-impl(r54, r52, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r54, r118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r55 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r54.getInserting() == false) goto L153;
    L154:
        r54.updateRememberedValue(Integer.valueOf(r117));
        r54.apply(Integer.valueOf(r117), r55);
    L155:
        Updater.set-impl(r54, r53, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r56 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, 479587178, "C719@35246L10:OutlinedTextField.kt#jmzs0o");
        r34.invoke(r13, Integer.valueOf((r210 >> 15) & 14));
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endReplaceGroup();
    L157:
        float r57 = PaddingKt.calculateStartPadding(r39, r26);
        float r58 = PaddingKt.calculateEndPadding(r39, r26);
        Modifier r211 = Modifier.Companion;
        if (r33 == null) goto L160;
        int r120 = 0;
        r57 = Dp.constructor-impl(RangesKt.coerceAtLeast(Dp.constructor-impl(r57 - TextFieldImplKt.getHorizontalIconPadding()), Dp.constructor-impl(0)));
    L161:
        float r212 = r57;
        if (r34 == null) goto L164;
        r58 = Dp.constructor-impl(RangesKt.coerceAtLeast(Dp.constructor-impl(r58 - TextFieldImplKt.getHorizontalIconPadding()), Dp.constructor-impl(r120)));
    L164:
        Modifier r59 = PaddingKt.m1028paddingqDBjuR0$default(r211, r212, 0.0f, r58, 0.0f, 10, null);
        if (r31 == null) goto L167;
        r13.startReplaceGroup(1338367152);
        ComposerKt.sourceInformation(r13, "741@36162L59");
        r31.invoke(LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.PlaceholderId).then(r59), r13, Integer.valueOf((r210 >> 3) & 112));
        r13.endReplaceGroup();
    L168:
        Modifier r60 = LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.TextFieldId).then(r59);
        ComposerKt.sourceInformationMarkerStart(r13, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r61 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r62 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r63 = r13.getCurrentCompositionLocalMap();
        Modifier r64 = ComposedModifierKt.materializeModifier(r13, r60);
        Function0 r121 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L171;
        ComposablesKt.invalidApplier();
    L171:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L174;
        r13.createNode(r121);
    L175:
        Composer r122 = Updater.constructor-impl(r13);
        Updater.set-impl(r122, r61, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r122, r63, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r65 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r122.getInserting() == false) goto L178;
    L179:
        r122.updateRememberedValue(Integer.valueOf(r62));
        r122.apply(Integer.valueOf(r62), r65);
    L180:
        Updater.set-impl(r122, r64, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r66 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, -842047077, "C748@36407L11:OutlinedTextField.kt#jmzs0o");
        r30.invoke(r13, Integer.valueOf((r210 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (r32 == null) goto L195;
        r13.startReplaceGroup(1338685429);
        ComposerKt.sourceInformation(r13, "752@36483L54");
        Modifier r67 = LayoutIdKt.layoutId(Modifier.Companion, TextFieldImplKt.LabelId);
        ComposerKt.sourceInformationMarkerStart(r13, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r68 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r69 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r70 = r13.getCurrentCompositionLocalMap();
        Modifier r71 = ComposedModifierKt.materializeModifier(r13, r67);
        Function0 r72 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L185;
        ComposablesKt.invalidApplier();
    L185:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L188;
        r13.createNode(r72);
    L189:
        Composer r73 = Updater.constructor-impl(r13);
        Updater.set-impl(r73, r68, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r73, r70, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r74 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r73.getInserting() == false) goto L192;
    L193:
        r73.updateRememberedValue(Integer.valueOf(r69));
        r73.apply(Integer.valueOf(r69), r74);
    L194:
        Updater.set-impl(r73, r71, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r75 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, 1905963083, "C752@36528L7:OutlinedTextField.kt#jmzs0o");
        r9 = r32;
        r9.invoke(r13, Integer.valueOf((r210 >> 9) & 14));
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endReplaceGroup();
    L196:
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (ComposerKt.isTraceInProgress() == false) goto L200;
        ComposerKt.traceEventEnd();
        goto L200
    L192:
        if (Intrinsics.areEqual(r73.rememberedValue(), Integer.valueOf(r69)) == true) goto L194;
    L188:
        r13.useNode();
        goto L189
    L195:
        r9 = r32;
        r13.startReplaceGroup(1338768075);
        r13.endReplaceGroup();
        goto L196
    L178:
        if (Intrinsics.areEqual(r122.rememberedValue(), Integer.valueOf(r62)) == true) goto L180;
    L174:
        r13.useNode();
        goto L175
    L167:
        r13.startReplaceGroup(1338454603);
        r13.endReplaceGroup();
        goto L168
    L160:
        r120 = 0;
        goto L161
    L153:
        if (Intrinsics.areEqual(r54.rememberedValue(), Integer.valueOf(r117)) == true) goto L155;
    L149:
        r13.useNode();
        goto L150
    L156:
        r13.startReplaceGroup(1337515179);
        r13.endReplaceGroup();
        goto L157
    L138:
        if (Intrinsics.areEqual(r116.rememberedValue(), Integer.valueOf(r114)) == true) goto L140;
    L134:
        r13.useNode();
        goto L135
    L141:
        r210 = r14;
        r13.startReplaceGroup(1337224523);
        r13.endReplaceGroup();
        goto L142
    L124:
        if (Intrinsics.areEqual(r43.rememberedValue(), Integer.valueOf(r110)) == true) goto L126;
    L120:
        r13.useNode();
        goto L121
    L112:
        if (r22 != Composer.Companion.getEmpty()) goto L114;
    L108:
        r20 = false;
        goto L109
    L104:
        r18 = false;
        goto L105
    L100:
        r10 = false;
        goto L101
    L96:
        r17 = false;
        goto L98
    L84:
        if ((r8 & 3) != 2) goto L87;
        r12 = false;
        goto L89
    L76:
        if (r13.changed(r39) == false) goto L78;
        int r76 = 4;
    L79:
        r8 = r42 | r76;
        goto L82
    L78:
        r76 = 2;
        goto L79
    L5:
        if (r13.changed(r29) == false) goto L7;
        int r123 = 4;
    L8:
        r14 = r123 | r41;
        goto L11
    L7:
        r123 = 2;
        goto L8
    }

    /* JADX INFO: renamed from: calculateWidth-O3s9Psw, reason: not valid java name */
    private static final int m2431calculateWidthO3s9Psw(int r1, int r2, int r3, int r4, int r5, float r6, long r7, float r9, PaddingValues r10) {
        return ConstraintsKt.constrainWidth-K40F9xA(r7, Math.max((r1 + Math.max(r3, Math.max(MathHelpersKt.lerp(r4, 0, r6), r5))) + r2, MathKt.roundToInt((r4 + (Dp.constructor-impl(r10.mo957calculateLeftPaddingu2uoSUM(LayoutDirection.Ltr) + r10.mo958calculateRightPaddingu2uoSUM(LayoutDirection.Ltr)) * r9)) * r6)));
    }

    /* JADX INFO: renamed from: calculateHeight-O3s9Psw, reason: not valid java name */
    private static final int m2430calculateHeightO3s9Psw(int r1, int r2, int r3, int r4, int r5, float r6, long r7, float r9, PaddingValues r10) {
        int r8 = Math.max(r3, Math.max(r5, MathHelpersKt.lerp(r4, 0, r6)));
        float r11 = r10.mo959calculateTopPaddingD9Ej5fM() * r9;
        return ConstraintsKt.constrainHeight-K40F9xA(r7, Math.max(r1, Math.max(r2, MathKt.roundToInt((MathHelpersKt.lerp(r11, Math.max(r11, r4 / 2.0f), r6) + r8) + (r10.mo956calculateBottomPaddingD9Ej5fM() * r9)))));
    }

    private static final void place(Placeable.PlacementScope r21, int r22, int r23, Placeable r24, Placeable r25, Placeable r26, Placeable r27, Placeable r28, Placeable r29, float r30, boolean r31, float r32, LayoutDirection r33, PaddingValues r34) {
        int r2 = MathKt.roundToInt(r34.mo959calculateTopPaddingD9Ej5fM() * r32);
        int r3 = MathKt.roundToInt(PaddingKt.calculateStartPadding(r34, r33) * r32);
        float r4 = TextFieldImplKt.getHorizontalIconPadding() * r32;
        if (r24 == null) goto L5;
        Placeable.PlacementScope.placeRelative$default(r21, r24, 0, Alignment.Companion.getCenterVertically().align(r24.getHeight(), r22), 0.0f, 4, null);
    L5:
        if (r25 == null) goto L7;
        Placeable.PlacementScope.placeRelative$default(r21, r25, r23 - r25.getWidth(), Alignment.Companion.getCenterVertically().align(r25.getHeight(), r22), 0.0f, 4, null);
    L7:
        if (r27 == null) goto L16;
        if (r31 == false) goto L10;
        int r5 = Alignment.Companion.getCenterVertically().align(r27.getHeight(), r22);
    L11:
        int r17 = MathHelpersKt.lerp(r5, -(r27.getHeight() / 2), r30);
        if (r24 != null) goto L14;
        float r1 = 0.0f;
    L15:
        Placeable.PlacementScope.placeRelative$default(r21, r27, MathKt.roundToInt(r1) + r3, r17, 0.0f, 4, null);
        goto L16
    L14:
        r1 = (TextFieldImplKt.widthOrZero(r24) - r4) * (1 - r30);
        goto L15
    L10:
        r5 = r2;
    L16:
        if (r31 == false) goto L18;
        int r6 = Alignment.Companion.getCenterVertically().align(r26.getHeight(), r22);
    L19:
        Placeable.PlacementScope.placeRelative$default(r21, r26, TextFieldImplKt.widthOrZero(r24), Math.max(r6, TextFieldImplKt.heightOrZero(r27) / 2), 0.0f, 4, null);
        if (r28 == null) goto L24;
        if (r31 == false) goto L23;
        r2 = Alignment.Companion.getCenterVertically().align(r28.getHeight(), r22);
    L23:
        Placeable.PlacementScope.placeRelative$default(r21, r28, TextFieldImplKt.widthOrZero(r24), Math.max(r2, TextFieldImplKt.heightOrZero(r27) / 2), 0.0f, 4, null);
    L24:
        Placeable.PlacementScope.place-70tqf50$default(r21, r29, IntOffset.Companion.getZero-nOcc-ac(), 0.0f, 2, null);
        return;
    L18:
        r6 = r2;
        goto L19
    }

    /* JADX INFO: renamed from: outlineCutout-12SF9DM, reason: not valid java name */
    public static final Modifier m2432outlineCutout12SF9DM(Modifier r1, final long r2, final PaddingValues r4) {
        return DrawModifierKt.drawWithContent(r1, new OutlinedTextFieldKt$$ExternalSyntheticLambda0(r2, r4));
    }

    public static final long getOutlinedTextFieldTopPadding() {
        return OutlinedTextFieldTopPadding;
    }

    private static final Unit outlineCutout_12SF9DM$lambda$32(long r12, PaddingValues r14, ContentDrawScope r15) {
        float r1 = Float.intBitsToFloat((int) (r12 >> 32));
        if (r1 <= 0.0f) goto L17;
        float r3 = r15.toPx-0680j_4(OutlinedTextFieldInnerPadding);
        float r16 = r15.toPx-0680j_4(r14.mo957calculateLeftPaddingu2uoSUM(r15.getLayoutDirection())) - r3;
        float r4 = 2;
        float r2 = (r1 + r16) + (r3 * r4);
        if (WhenMappings.$EnumSwitchMapping$0[r15.getLayoutDirection().ordinal()] != 1) goto L7;
        float r5 = Float.intBitsToFloat((int) (r15.getSize-NH-jbRc() >> 32)) - r2;
    L8:
        float r7 = r5;
        if (WhenMappings.$EnumSwitchMapping$0[r15.getLayoutDirection().ordinal()] != 1) goto L11;
        r2 = Float.intBitsToFloat((int) (r15.getSize-NH-jbRc() >> 32)) - RangesKt.coerceAtLeast(r16, 0.0f);
    L11:
        float r9 = r2;
        float r13 = Float.intBitsToFloat((int) (r12 & 4294967295L));
        float r8 = (-r13) / r4;
        float r10 = r13 / r4;
        int r11 = ClipOp.Companion.getDifference-rtfAjoo();
        DrawContext r17 = ((DrawScope) r15).getDrawContext();
        long r18 = r17.getSize-NH-jbRc();
        r17.getCanvas().save();
        r17.getTransform().clipRect-N_I0leg(r7, r8, r9, r10, r11);     // Catch: Throwable -> L14
        r15.drawContent();     // Catch: Throwable -> L14
        r17.getCanvas().restore();
        r17.setSize-uvyYCjk(r18);
    L19:
        return Unit.INSTANCE;
    L14:
        th = move-exception;
        r17.getCanvas().restore();
        r17.setSize-uvyYCjk(r18);
        throw th;
    L7:
        r5 = RangesKt.coerceAtLeast(r16, 0.0f);
        goto L8
    L17:
        r15.drawContent();
        goto L19
    }

    static {
        OutlinedTextFieldInnerPadding = Dp.constructor-impl(4);
        OutlinedTextFieldTopPadding = TextUnitKt.getSp(8);
    }
}
