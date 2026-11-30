package androidx.compose.foundation.text;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.handwriting.StylusHandwritingKt;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation;
import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÛ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u001228\b\u0002\u0010\u0013\u001a2\u0012\u0004\u0012\u00020\u0015\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014¢\u0006\u0002\b\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%H\u0007¢\u0006\u0002\u0010&\u001añ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u001228\b\u0002\u0010\u0013\u001a2\u0012\u0004\u0012\u00020\u0015\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014¢\u0006\u0002\b\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010*\u001a\u001c\u0010+\u001a\u00020\u0005*\u00020\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002\u001a\u0015\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020-H\u0001¢\u0006\u0002\u00102\u001a\u0015\u00103\u001a\u00020\u00012\u0006\u00101\u001a\u00020-H\u0001¢\u0006\u0002\u00102\u001aî\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u00108\u001a\u0002092\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020C2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010;2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f23\b\u0002\u0010D\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\bE¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00010;¢\u0006\u0002\bEH\u0007¢\u0006\u0002\u0010G\u001aî\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u00108\u001a\u00020H2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020C2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010;2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f23\b\u0002\u0010D\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\bE¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00010;¢\u0006\u0002\bEH\u0007¢\u0006\u0002\u0010I\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u00108\u001a\u0002092\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020C2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f23\b\u0002\u0010D\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\bE¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00010;¢\u0006\u0002\bEH\u0007¢\u0006\u0002\u0010J\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u00108\u001a\u00020H2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020C2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010;2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f23\b\u0002\u0010D\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\bE¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00010;¢\u0006\u0002\bEH\u0007¢\u0006\u0002\u0010K\"\u000e\u00104\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0004\n\u0002\u00107¨\u0006L²\u0006\n\u0010M\u001a\u00020NX\u008a\u0084\u0002²\u0006\n\u0010O\u001a\u00020NX\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020NX\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020HX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u000209X\u008a\u008e\u0002"}, d2 = {"BasicTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "decorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "isPassword", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/runtime/Composer;III)V", "addContextMenuComponents", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "TextFieldCursorHandle", "selectionState", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/runtime/Composer;I)V", "TextFieldSelectionHandles", "DefaultTextFieldDecorator", "MinTouchTargetSizeForHandles", "Landroidx/compose/ui/unit/DpSize;", "J", "value", "", "onValueChange", "Lkotlin/Function1;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "minLines", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "decorationBox", "Landroidx/compose/runtime/Composable;", "innerTextField", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "foundation_release", "cursorHandleState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicTextFieldKt {
    private static final TextFieldDecorator DefaultTextFieldDecorator = null;
    private static final long MinTouchTargetSizeForHandles = 0;

    public static /* synthetic */ TextFieldHandleState $r8$lambda$94kn8AITCLO2JgoglZACrhAHC14(TextFieldSelectionState r0) {
        return TextFieldSelectionHandles$lambda$30$lambda$29(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$Bgh-eOesGJvLJKMvu0N1cNulcK4, reason: not valid java name */
    public static /* synthetic */ Unit m1466$r8$lambda$BgheOesGJvLJKMvu0N1cNulcK4(Function1 r0, MutableState r1, MutableState r2, TextFieldValue r3) {
        return BasicTextField$lambda$46$lambda$45(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$E22NTbqNCsvqD45VvbmHjuNL7ZQ(TransformedTextFieldState r0, InputTransformation r1, TextFieldSelectionState r2, HapticFeedback r3, Clipboard r4, BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 r5, Density r6, boolean r7, boolean r8, boolean r9) {
        return BasicTextField$lambda$10$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ TextFieldHandleState $r8$lambda$Fqsujan_bIOfaFJquYkRvqIH2Gc(TextFieldSelectionState r0) {
        return TextFieldCursorHandle$lambda$19$lambda$18(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$GiMWbP_YmHaX__ARgB86BatDLpI(TextLayoutResult r0) {
        return BasicTextField$lambda$58$lambda$57(r0);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$JFpVrVhbyaaGeBorlC1bBqJw2OE(TextFieldSelectionState r0, DisposableEffectScope r1) {
        return BasicTextField$lambda$13$lambda$12(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$LoD6q_KUo-HNj3fUz0CdQo88dD4, reason: not valid java name */
    public static /* synthetic */ TextFieldHandleState m1467$r8$lambda$LoD6q_KUoHNj3fUz0CdQo88dD4(TextFieldSelectionState r0) {
        return TextFieldSelectionHandles$lambda$25$lambda$24(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$TWBj6BN8Mu4mkkZaMQgHnSuZBes(TextLayoutResult r0) {
        return BasicTextField$lambda$36$lambda$35(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$XwCTPbjh1_fQnJB-10ltkp11BOM, reason: not valid java name */
    public static /* synthetic */ Unit m1468$r8$lambda$XwCTPbjh1_fQnJB10ltkp11BOM(TextFieldSelectionState r0, int r1, Composer r2, int r3) {
        return TextFieldCursorHandle$lambda$23(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$_Vpri9myo_1-xjCndjLYZe7srLQ, reason: not valid java name */
    public static /* synthetic */ Unit m1469$r8$lambda$_Vpri9myo_1xjCndjLYZe7srLQ(TextFieldSelectionState r0, int r1, Composer r2, int r3) {
        return TextFieldSelectionHandles$lambda$34(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$c06kHdEI1RWm5o6w3z_RXZYn4nA(boolean r0, MutableSharedFlow r1) {
        return BasicTextField$lambda$15$lambda$14(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$dSb-A2l68q7vF2kDmp2vMAHVAlI, reason: not valid java name */
    public static /* synthetic */ Unit m1470$r8$lambda$dSbA2l68q7vF2kDmp2vMAHVAlI(TextFieldValue r0, Function1 r1, TextFieldValue r2) {
        return BasicTextField$lambda$51$lambda$50(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$fThfha8M1RTnB0AJR6fbJlL7_vo(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, KeyboardOptions r6, KeyboardActions r7, boolean r8, int r9, int r10, VisualTransformation r11, Function1 r12, MutableInteractionSource r13, Brush r14, Function3 r15, int r16, int r17, int r18, Composer r19, int r20) {
        return BasicTextField$lambda$47(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    /* JADX INFO: renamed from: $r8$lambda$j0yPcFft5lH6NuZH-McCCdWRS0g, reason: not valid java name */
    public static /* synthetic */ Unit m1471$r8$lambda$j0yPcFft5lH6NuZHMcCCdWRS0g(TextFieldState r0, Modifier r1, boolean r2, boolean r3, InputTransformation r4, TextStyle r5, KeyboardOptions r6, KeyboardActionHandler r7, TextFieldLineLimits r8, Function2 r9, MutableInteractionSource r10, Brush r11, CodepointTransformation r12, OutputTransformation r13, TextFieldDecorator r14, ScrollState r15, boolean r16, int r17, int r18, int r19, Composer r20, int r21) {
        return BasicTextField$lambda$17(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public static /* synthetic */ Unit $r8$lambda$j1E8RzXgL_qaqRDGXdVMYduv5Xk(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, KeyboardOptions r6, KeyboardActions r7, boolean r8, int r9, int r10, VisualTransformation r11, Function1 r12, MutableInteractionSource r13, Brush r14, Function3 r15, int r16, int r17, int r18, Composer r19, int r20) {
        return BasicTextField$lambda$52(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    /* JADX INFO: renamed from: $r8$lambda$oDG76x-VlR-Oc9EG7e3EUUXdIqI, reason: not valid java name */
    public static /* synthetic */ Unit m1472$r8$lambda$oDG76xVlROc9EG7e3EUUXdIqI(TextLayoutResult r0) {
        return BasicTextField$lambda$54$lambda$53(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$p2vle6r65y9s4yBfPKzr9EiCkCA(TextLayoutResult r0) {
        return BasicTextField$lambda$49$lambda$48(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$pAjD8poknuqNuw--slKmtXOr3Qg, reason: not valid java name */
    public static /* synthetic */ Unit m1473$r8$lambda$pAjD8poknuqNuwslKmtXOr3Qg(TextFieldValue r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, KeyboardOptions r6, KeyboardActions r7, boolean r8, int r9, VisualTransformation r10, Function1 r11, MutableInteractionSource r12, Brush r13, Function3 r14, int r15, int r16, int r17, Composer r18, int r19) {
        return BasicTextField$lambda$60(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$qC5cJ8WkhBKFhZginZnXkVxlOIg(TextFieldState r0, Modifier r1, boolean r2, boolean r3, InputTransformation r4, TextStyle r5, KeyboardOptions r6, KeyboardActionHandler r7, TextFieldLineLimits r8, Function2 r9, MutableInteractionSource r10, Brush r11, OutputTransformation r12, TextFieldDecorator r13, ScrollState r14, int r15, int r16, int r17, Composer r18, int r19) {
        return BasicTextField$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    /* JADX INFO: renamed from: $r8$lambda$wH6EPWa-2wutQImeNf6tboiRiT4, reason: not valid java name */
    public static /* synthetic */ Unit m1474$r8$lambda$wH6EPWa2wutQImeNf6tboiRiT4(String r0, Function1 r1, Modifier r2, boolean r3, boolean r4, TextStyle r5, KeyboardOptions r6, KeyboardActions r7, boolean r8, int r9, VisualTransformation r10, Function1 r11, MutableInteractionSource r12, Brush r13, Function3 r14, int r15, int r16, int r17, Composer r18, int r19) {
        return BasicTextField$lambda$56(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$zijVpKU5WV8b2h3hxwmG6U1W2EY(TextFieldValue r0, MutableState r1) {
        return BasicTextField$lambda$41$lambda$40(r0, r1);
    }

    private static final Unit BasicTextField$lambda$0(TextFieldState r20, Modifier r21, boolean r22, boolean r23, InputTransformation r24, TextStyle r25, KeyboardOptions r26, KeyboardActionHandler r27, TextFieldLineLimits r28, Function2 r29, MutableInteractionSource r30, Brush r31, OutputTransformation r32, TextFieldDecorator r33, ScrollState r34, int r35, int r36, int r37, Composer r38, int r39) {
        BasicTextField(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$17(TextFieldState r22, Modifier r23, boolean r24, boolean r25, InputTransformation r26, TextStyle r27, KeyboardOptions r28, KeyboardActionHandler r29, TextFieldLineLimits r30, Function2 r31, MutableInteractionSource r32, Brush r33, CodepointTransformation r34, OutputTransformation r35, TextFieldDecorator r36, ScrollState r37, boolean r38, int r39, int r40, int r41, Composer r42, int r43) {
        BasicTextField(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r42, RecomposeScopeImplKt.updateChangedFlags(r39 | 1), RecomposeScopeImplKt.updateChangedFlags(r40), r41);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$47(String r21, Function1 r22, Modifier r23, boolean r24, boolean r25, TextStyle r26, KeyboardOptions r27, KeyboardActions r28, boolean r29, int r30, int r31, VisualTransformation r32, Function1 r33, MutableInteractionSource r34, Brush r35, Function3 r36, int r37, int r38, int r39, Composer r40, int r41) {
        BasicTextField(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r40, RecomposeScopeImplKt.updateChangedFlags(r37 | 1), RecomposeScopeImplKt.updateChangedFlags(r38), r39);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$52(TextFieldValue r21, Function1 r22, Modifier r23, boolean r24, boolean r25, TextStyle r26, KeyboardOptions r27, KeyboardActions r28, boolean r29, int r30, int r31, VisualTransformation r32, Function1 r33, MutableInteractionSource r34, Brush r35, Function3 r36, int r37, int r38, int r39, Composer r40, int r41) {
        BasicTextField(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r40, RecomposeScopeImplKt.updateChangedFlags(r37 | 1), RecomposeScopeImplKt.updateChangedFlags(r38), r39);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$56(String r20, Function1 r21, Modifier r22, boolean r23, boolean r24, TextStyle r25, KeyboardOptions r26, KeyboardActions r27, boolean r28, int r29, VisualTransformation r30, Function1 r31, MutableInteractionSource r32, Brush r33, Function3 r34, int r35, int r36, int r37, Composer r38, int r39) {
        BasicTextField(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$60(TextFieldValue r20, Function1 r21, Modifier r22, boolean r23, boolean r24, TextStyle r25, KeyboardOptions r26, KeyboardActions r27, boolean r28, int r29, VisualTransformation r30, Function1 r31, MutableInteractionSource r32, Brush r33, Function3 r34, int r35, int r36, int r37, Composer r38, int r39) {
        BasicTextField(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldCursorHandle$lambda$23(TextFieldSelectionState r0, int r1, Composer r2, int r3) {
        TextFieldCursorHandle(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldSelectionHandles$lambda$34(TextFieldSelectionState r0, int r1, Composer r2, int r3) {
        TextFieldSelectionHandles(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ TextFieldDecorator access$getDefaultTextFieldDecorator$p() {
        return DefaultTextFieldDecorator;
    }

    public static final void BasicTextField(final TextFieldState r36, Modifier r37, boolean r38, boolean r39, InputTransformation r40, TextStyle r41, KeyboardOptions r42, KeyboardActionHandler r43, TextFieldLineLimits r44, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r45, MutableInteractionSource r46, Brush r47, OutputTransformation r48, TextFieldDecorator r49, ScrollState r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r5 = r51.startRestartGroup(469439921);
        ComposerKt.sourceInformation(r5, "C(BasicTextField)N(state,modifier,enabled,readOnly,inputTransformation,textStyle,keyboardOptions,onKeyboardAction,lineLimits,onTextLayout,interactionSource,cursorBrush,outputTransformation,decorator,scrollState)202@12315L610:BasicTextField.kt#423gt5");
        if ((r54 & 1) == 0) goto L6;
        int r9 = r52 | 6;
        TextFieldState r6 = r36;
    L13:
        int r10 = r54 & 2;
        if (r10 == 0) goto L17;
        r9 = r9 | 48;
    L23:
        Modifier r13 = r37;
    L24:
        int r14 = r54 & 4;
        int r16 = 128;
        if (r14 == 0) goto L28;
        r9 = r9 | 384;
    L34:
        boolean r7 = r38;
    L35:
        int r17 = r54 & 8;
        int r18 = 2048;
        if (r17 == 0) goto L39;
        r9 = r9 | 3072;
    L45:
        boolean r8 = r39;
    L46:
        int r21 = r54 & 16;
        int r22 = 8192;
        if (r21 == 0) goto L50;
        r9 = r9 | 24576;
    L56:
        InputTransformation r11 = r40;
    L57:
        int r25 = r54 & 32;
        if (r25 == 0) goto L60;
        r9 = r9 | 196608;
        TextStyle r12 = r41;
    L67:
        int r27 = r54 & 64;
        if (r27 == 0) goto L70;
        r9 = r9 | 1572864;
        KeyboardOptions r15 = r42;
    L77:
        int r4 = r54 & 128;
        if (r4 == 0) goto L81;
        r9 = r9 | 12582912;
    L87:
        int r1 = r54 & 256;
        if (r1 == 0) goto L91;
        r9 = r9 | 100663296;
    L98:
        int r2 = r54 & 512;
        if (r2 == 0) goto L102;
        r9 = r9 | 805306368;
    L109:
        int r3 = r54 & 1024;
        if (r3 == 0) goto L113;
        int r20 = r53 | 6;
    L120:
        int r19 = r54 & 2048;
        if (r19 == 0) goto L124;
        r20 = r20 | 48;
    L131:
        int r23 = r20;
        int r24 = r54 & 4096;
        if (r24 == 0) goto L135;
        int r26 = r23 | 384;
    L141:
        int r28 = r54 & 8192;
        if (r28 == 0) goto L144;
        int r29 = r26 | 3072;
    L156:
        if ((r53 & 24576) != 0) goto L166;
        if ((r54 & 16384) != 0) goto L163;
        if (r5.changed(r50) == false) goto L163;
        r22 = 16384;
    L163:
        r29 = r29 | r22;
    L166:
        if ((r9 & 306783379) == 306783378) goto L168;
    L171:
        boolean r0 = true;
    L173:
        if (r5.shouldExecute(r0, r9 & 1) == false) goto L230;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "198@12169L21");
        if ((r52 & 1) != 0) goto L177;
    L183:
        if (r10 == 0) goto L185;
        r13 = (Modifier) Modifier.Companion;
    L185:
        if (r14 == 0) goto L187;
        r7 = true;
    L187:
        if (r17 == 0) goto L189;
        r8 = false;
    L189:
        TextFieldDecorator r30 = null;
        if (r21 == 0) goto L192;
        r11 = null;
    L192:
        if (r25 == 0) goto L194;
        TextStyle r31 = TextStyle.Companion.getDefault();
    L195:
        if (r27 == 0) goto L197;
        r15 = KeyboardOptions.Companion.getDefault();
    L197:
        if (r4 == 0) goto L199;
        KeyboardActionHandler r110 = null;
    L200:
        if (r1 == 0) goto L202;
        TextFieldLineLimits r111 = TextFieldLineLimits.Companion.getDefault();
    L203:
        if (r2 == 0) goto L205;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r112 = null;
    L206:
        if (r3 == 0) goto L208;
        MutableInteractionSource r113 = null;
    L209:
        if (r19 == 0) goto L211;
        Brush r114 = (Brush) BasicTextFieldDefaults.INSTANCE.getCursorBrush();
    L212:
        if (r24 == 0) goto L214;
        OutputTransformation r115 = null;
    L215:
        if (r28 != 0) goto L218;
        r30 = r49;
    L218:
        TextFieldDecorator r310 = r30;
        if ((r54 & 16384) == 0) goto L221;
        r29 = r29 & (-57345);
        ScrollState r210 = ScrollKt.rememberScrollState(0, r5, 0, 1);
    L222:
        TextFieldLineLimits r32 = r111;
        OutputTransformation r116 = r115;
        Brush r117 = r114;
        TextFieldDecorator r118 = r310;
        KeyboardActionHandler r119 = r110;
        TextStyle r120 = r31;
    L223:
        r5.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L226;
        ComposerKt.traceEventStart(469439921, r9, r29, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:201)");
    L226:
        int r33 = ((r29 & 14) | 384) | (r29 & 112);
        int r34 = r29 << 3;
        InputTransformation r35 = r11;
        KeyboardOptions r121 = r15;
        MutableInteractionSource r122 = r113;
        Composer r211 = r5;
        TextFieldState r55 = r6;
        Modifier r56 = r13;
        TextFieldLineLimits r123 = r32;
        BasicTextField(r55, r56, r7, r8, r35, r120, r121, r119, r123, r112, r122, r117, null, r116, r118, r210, false, r211, r9 & 2147483646, ((r33 | (r34 & 7168)) | (57344 & r34)) | (r34 & 458752), 65536);
        if (ComposerKt.isTraceInProgress() == false) goto L229;
        ComposerKt.traceEventEnd();
    L229:
        final Modifier r57 = r56;
        final boolean r58 = r7;
        final boolean r59 = r8;
        final InputTransformation r60 = r35;
        final TextStyle r61 = r120;
        final KeyboardOptions r62 = r121;
        final KeyboardActionHandler r63 = r119;
        final TextFieldLineLimits r64 = r123;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r124 = r112;
        final MutableInteractionSource r125 = r122;
        final Brush r126 = r117;
        final OutputTransformation r127 = r116;
        final TextFieldDecorator r128 = r118;
        final ScrollState r129 = r210;
    L231:
        ScopeUpdateScope r65 = r211.endRestartGroup();
        if (r65 == null) goto L235;
        r65.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda0(r36, r57, r58, r59, r60, r61, r62, r63, r64, r124, r125, r126, r127, r128, r129, r52, r53, r54));
        return;
    L235:
        return;
    L221:
        r210 = r50;
        goto L222
    L214:
        r115 = r48;
        goto L215
    L211:
        r114 = r47;
        goto L212
    L208:
        r113 = r46;
        goto L209
    L205:
        r112 = r45;
        goto L206
    L202:
        r111 = r44;
        goto L203
    L199:
        r110 = r43;
        goto L200
    L194:
        r31 = r12;
        goto L195
    L177:
        if (r5.getDefaultsInvalid() == true) goto L183;
        r5.skipToGroupEnd();
        if ((r54 & 16384) == 0) goto L182;
        r29 = r29 & (-57345);
    L182:
        r32 = r44;
        r112 = r45;
        r113 = r46;
        r117 = r47;
        r116 = r48;
        r118 = r49;
        r210 = r50;
        r120 = r12;
        r119 = r43;
        goto L223
    L230:
        r211 = r5;
        r211.skipToGroupEnd();
        r64 = r44;
        r124 = r45;
        r128 = r49;
        r58 = r7;
        r59 = r8;
        r60 = r11;
        r61 = r12;
        r57 = r13;
        r62 = r15;
        r63 = r43;
        r125 = r46;
        r126 = r47;
        r127 = r48;
        r129 = r50;
        goto L231
    L168:
        if ((r29 & 9363) != 9362) goto L171;
        r0 = false;
        goto L173
    L144:
        int r212 = r26;
        if ((r53 & 3072) == 0) goto L147;
        r29 = r212;
        goto L156
    L147:
        if ((r53 & 4096) != 0) goto L149;
        boolean r66 = r5.changed(r49);
    L150:
        if (r66 == true) goto L153;
        r18 = 1024;
    L153:
        r29 = r212 | r18;
        goto L156
    L149:
        r66 = r5.changedInstance(r49);
        goto L150
    L135:
        if ((r53 & 384) == 0) goto L137;
        r26 = r23;
        goto L141
    L137:
        if (r5.changed(r48) == false) goto L139;
        r16 = 256;
    L139:
        r26 = r23 | r16;
        goto L141
    L124:
        if ((r53 & 48) != 0) goto L131;
        if (r5.changed(r47) == false) goto L128;
        int r213 = 32;
    L129:
        r20 = r20 | r213;
        goto L131
    L128:
        r213 = 16;
        goto L129
    L113:
        if ((r53 & 6) == 0) goto L115;
        r20 = r53;
        goto L120
    L115:
        if (r5.changed(r46) == false) goto L117;
        int r214 = 4;
    L118:
        r20 = r53 | r214;
        goto L120
    L117:
        r214 = 2;
        goto L118
    L102:
        if ((r52 & 805306368) != 0) goto L109;
        if (r5.changedInstance(r45) == false) goto L106;
        int r311 = 536870912;
    L107:
        r9 = r9 | r311;
        goto L109
    L106:
        r311 = 268435456;
        goto L107
    L91:
        if ((r52 & 100663296) != 0) goto L98;
        if (r5.changed(r44) == false) goto L95;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r9 = r9 | r312;
        goto L98
    L95:
        r312 = 33554432;
        goto L96
    L81:
        if ((r52 & 12582912) != 0) goto L87;
        if (r5.changed(r43) == false) goto L85;
        int r313 = 8388608;
    L86:
        r9 = r9 | r313;
        goto L87
    L85:
        r313 = 4194304;
        goto L86
    L70:
        r15 = r42;
        if ((r52 & 1572864) != 0) goto L77;
        if (r5.changed(r15) == false) goto L75;
        int r215 = 1048576;
    L76:
        r9 = r9 | r215;
        goto L77
    L75:
        r215 = 524288;
        goto L76
    L60:
        r12 = r41;
        if ((r52 & 196608) != 0) goto L67;
        if (r5.changed(r12) == false) goto L65;
        int r216 = 131072;
    L66:
        r9 = r9 | r216;
        goto L67
    L65:
        r216 = 65536;
        goto L66
    L50:
        if ((r52 & 24576) != 0) goto L56;
        r11 = r40;
        if (r5.changed(r11) == false) goto L54;
        int r217 = 16384;
    L55:
        r9 = r9 | r217;
        goto L57
    L54:
        r217 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L45;
        r8 = r39;
        if (r5.changed(r8) == false) goto L43;
        int r218 = 2048;
    L44:
        r9 = r9 | r218;
        goto L46
    L43:
        r218 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L34;
        r7 = r38;
        if (r5.changed(r7) == false) goto L32;
        int r130 = 256;
    L33:
        r9 = r9 | r130;
        goto L35
    L32:
        r130 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L23;
        r13 = r37;
        if (r5.changed(r13) == false) goto L21;
        int r131 = 32;
    L22:
        r9 = r9 | r131;
        goto L24
    L21:
        r131 = 16;
        goto L22
    L6:
        if ((r52 & 6) != 0) goto L12;
        r6 = r36;
        if (r5.changed(r6) == false) goto L10;
        int r67 = 4;
    L11:
        r9 = r67 | r52;
        goto L13
    L10:
        r67 = 2;
        goto L11
    L12:
        r6 = r36;
        r9 = r52;
        goto L13
    }

    public static final void BasicTextField(final TextFieldState r55, Modifier r56, boolean r57, boolean r58, InputTransformation r59, TextStyle r60, KeyboardOptions r61, KeyboardActionHandler r62, TextFieldLineLimits r63, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r64, MutableInteractionSource r65, Brush r66, CodepointTransformation r67, OutputTransformation r68, TextFieldDecorator r69, ScrollState r70, boolean r71, Composer r72, final int r73, final int r74, final int r75) {
        Composer r5 = r72.startRestartGroup(965149429);
        ComposerKt.sourceInformation(r5, "C(BasicTextField)N(state,modifier,enabled,readOnly,inputTransformation,textStyle,keyboardOptions,onKeyboardAction,lineLimits,onTextLayout,interactionSource,cursorBrush,codepointTransformation,outputTransformation,decorator,scrollState,isPassword)252@14291L7,253@14346L7,259@14716L25,260@14790L25,264@15134L107,269@15278L846,287@16322L48,294@16698L24,303@17116L35,304@17194L7,306@17244L617,321@17914L7,322@17968L7,325@18014L2132,370@20163L510,370@20152L521,386@20721L51,386@20679L93,394@21074L1339,450@24077L3165:BasicTextField.kt#423gt5");
        if ((r75 & 1) == 0) goto L6;
        int r6 = r73 | 6;
    L13:
        int r9 = r75 & 2;
        if (r9 == 0) goto L17;
        r6 = r6 | 48;
    L23:
        Modifier r12 = r56;
    L24:
        int r13 = r75 & 4;
        if (r13 == 0) goto L28;
        r6 = r6 | 384;
    L34:
        boolean r10 = r57;
    L35:
        int r16 = r75 & 8;
        int r17 = 1024;
        if (r16 == 0) goto L39;
        r6 = r6 | 3072;
    L45:
        boolean r14 = r58;
    L46:
        int r20 = r75 & 16;
        if (r20 == 0) goto L50;
        r6 = r6 | 24576;
    L56:
        InputTransformation r11 = r59;
    L57:
        int r21 = r75 & 32;
        if (r21 == 0) goto L60;
        r6 = r6 | 196608;
        TextStyle r15 = r60;
    L67:
        int r23 = r75 & 64;
        if (r23 == 0) goto L71;
        r6 = r6 | 1572864;
    L77:
        int r8 = r75 & 128;
        if (r8 == 0) goto L81;
        r6 = r6 | 12582912;
    L87:
        int r2 = r75 & 256;
        if (r2 == 0) goto L91;
        r6 = r6 | 100663296;
    L98:
        int r3 = r75 & 512;
        if (r3 == 0) goto L102;
        r6 = r6 | 805306368;
    L109:
        int r4 = r75 & 1024;
        if (r4 == 0) goto L113;
        int r30 = r74 | 6;
    L120:
        int r7 = r75 & 2048;
        if (r7 == 0) goto L124;
        r30 = r30 | 48;
    L131:
        int r18 = r30;
        int r19 = r75 & 4096;
        if (r19 == 0) goto L134;
        int r22 = r18 | 384;
    L143:
        int r24 = r75 & 8192;
        if (r24 == 0) goto L146;
        int r25 = r22 | 3072;
    L153:
        int r26 = r75 & 16384;
        if (r26 == 0) goto L156;
        int r27 = r25 | 24576;
    L168:
        if ((r74 & 196608) != 0) goto L177;
        if ((r75 & 32768) == 0) goto L172;
    L174:
        int r31 = 65536;
    L175:
        r27 = r27 | r31;
        goto L177
    L172:
        if (r5.changed(r70) == false) goto L174;
        r31 = 131072;
    L177:
        int r32 = r75 & 65536;
        if (r32 == 0) goto L181;
        r27 = r27 | 1572864;
    L187:
        int r76 = r27;
        if ((r6 & 306783379) == 306783378) goto L190;
    L193:
        boolean r0 = true;
    L195:
        if (r5.shouldExecute(r0, r6 & 1) == false) goto L393;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "247@14085L21");
        if ((r73 & 1) != 0) goto L199;
    L205:
        if (r9 == 0) goto L207;
        r12 = (Modifier) Modifier.Companion;
    L207:
        if (r13 == 0) goto L209;
        r10 = true;
    L209:
        if (r16 == 0) goto L211;
        r14 = false;
    L211:
        if (r20 == 0) goto L213;
        r11 = null;
    L213:
        if (r21 == 0) goto L215;
        r15 = TextStyle.Companion.getDefault();
    L215:
        if (r23 == 0) goto L217;
        KeyboardOptions r1 = KeyboardOptions.Companion.getDefault();
    L218:
        if (r8 == 0) goto L220;
        KeyboardActionHandler r28 = null;
    L221:
        if (r2 == 0) goto L223;
        final TextFieldLineLimits r29 = TextFieldLineLimits.Companion.getDefault();
    L224:
        if (r3 == 0) goto L226;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r110 = null;
    L227:
        if (r4 == 0) goto L229;
        MutableInteractionSource r111 = null;
    L230:
        if (r7 == 0) goto L232;
        Brush r210 = (Brush) BasicTextFieldDefaults.INSTANCE.getCursorBrush();
    L233:
        if (r19 == 0) goto L235;
        CodepointTransformation r112 = null;
    L236:
        if (r24 == 0) goto L238;
        OutputTransformation r113 = null;
    L239:
        if (r26 == 0) goto L241;
        TextFieldDecorator r33 = null;
    L243:
        if ((r75 & 32768) == 0) goto L245;
        ScrollState r211 = ScrollKt.rememberScrollState(0, r5, 0, 1);
        int r34 = r76 & (-458753);
    L246:
        final TextFieldDecorator r212 = r33;
        boolean r37 = r10;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r44 = r110;
        final boolean r38 = r14;
        final TextStyle r35 = r15;
        final Brush r36 = r210;
        final ScrollState r39 = r211;
        if (r32 == 0) goto L249;
        boolean r40 = false;
    L250:
        int r114 = r34;
        OutputTransformation r41 = r113;
    L251:
        r5.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L254;
        ComposerKt.traceEventStart(965149429, r6, r114, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:251)");
    L254:
        CompositionLocal r115 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r116 = r5.consume(r115);
        ComposerKt.sourceInformationMarkerEnd(r5);
        final Density r117 = (Density) r116;
        CompositionLocal r42 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r43 = r5.consume(r42);
        ComposerKt.sourceInformationMarkerEnd(r5);
        LayoutDirection r45 = (LayoutDirection) r43;
        final boolean r46 = Intrinsics.areEqual(r29, TextFieldLineLimits.SingleLine.INSTANCE);
        if (r111 != null) goto L260;
        r5.startReplaceGroup(-2038064986);
        ComposerKt.sourceInformation(r5, "257@14551L39");
        ComposerKt.sourceInformationMarkerStart(r5, -204291364, "CC(remember):BasicTextField.kt#9igjgp");
        Object r47 = r5.rememberedValue();
        if (r47 != Composer.Companion.getEmpty()) goto L259;
        r47 = InteractionSourceKt.MutableInteractionSource();
        r5.updateRememberedValue(r47);
    L259:
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endReplaceGroup();
        MutableInteractionSource r51 = (MutableInteractionSource) r47;
    L261:
        if (r46 == false) goto L263;
        Orientation r48 = Orientation.Horizontal;
    L264:
        MutableInteractionSource r49 = r51;
        KeyboardActionHandler r610 = r28;
        boolean r118 = ((Boolean) FocusInteractionKt.collectIsFocusedAsState(r49, r5, 0).getValue()).booleanValue();
        final boolean r310 = ((Boolean) HoverInteractionKt.collectIsHoveredAsState(r49, r5, 0).getValue()).booleanValue();
        if (r118 == false) goto L267;
        r5.startReplaceGroup(-204274364);
        ComposerKt.sourceInformation(r5, "263@15075L7");
        CompositionLocal r50 = CompositionLocalsKt.getLocalWindowInfo();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r52 = r5.consume(r50);
        ComposerKt.sourceInformationMarkerEnd(r5);
        boolean r53 = ((WindowInfo) r52).isWindowFocused();
        r5.endReplaceGroup();
        final boolean r311 = r53;
    L268:
        ComposerKt.sourceInformationMarkerStart(r5, -204272640, "CC(remember):BasicTextField.kt#9igjgp");
        Object r54 = r5.rememberedValue();
        if (r54 != Composer.Companion.getEmpty()) goto L272;
        r54 = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2, null);
        r5.updateRememberedValue(r54);
    L272:
        final MutableSharedFlow r77 = (MutableSharedFlow) r54;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -204267293, "CC(remember):BasicTextField.kt#9igjgp");
        if ((r6 & 14) != 4) goto L275;
        boolean r78 = true;
    L277:
        if ((r114 & 896) != 256) goto L279;
        boolean r79 = true;
    L280:
        boolean r80 = r78 | r79;
        if ((r114 & 7168) != 2048) goto L283;
        boolean r81 = true;
    L284:
        boolean r82 = r80 | r81;
        Object r83 = r5.rememberedValue();
        if (r82 == false) goto L287;
    L288:
        if (r112 != null) goto L294;
        SingleLineCodepointTransformation r84 = SingleLineCodepointTransformation.INSTANCE;
        if (r46 == true) goto L293;
        r84 = null;
    L293:
        SingleLineCodepointTransformation r85 = r84;
    L295:
        r83 = new TransformedTextFieldState(r55, r11, r85, r41);
        r5.updateRememberedValue(r83);
    L296:
        final TransformedTextFieldState r86 = (TransformedTextFieldState) r83;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -204234683, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r87 = r5.changed(r86);
        Object r88 = r5.rememberedValue();
        if (r87 == false) goto L299;
    L300:
        r88 = new TextLayoutState();
        r5.updateRememberedValue(r88);
    L301:
        final TextLayoutState r312 = (TextLayoutState) r88;
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (r11 == null) goto L304;
        KeyboardOptions r89 = r11.getKeyboardOptions();
    L305:
        final KeyboardOptions r410 = r1.fillUnspecifiedValuesWith$foundation_release(r89);
        ComposerKt.sourceInformationMarkerStart(r5, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r5, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r90 = r5.rememberedValue();
        if (r90 != Composer.Companion.getEmpty()) goto L308;
        r90 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r5);
        r5.updateRememberedValue(r90);
    L308:
        CoroutineScope r91 = (CoroutineScope) r90;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposeFoundationFlags.isSmartSelectionEnabled == false) goto L314;
        r5.startReplaceGroup(-2035764848);
        ComposerKt.sourceInformation(r5, "299@16959L85");
        LocaleList r92 = r35.getLocaleList();
        if (r92 != null) goto L313;
        r92 = LocaleList.Companion.getCurrent();
    L313:
        PlatformSelectionBehaviors r93 = PlatformSelectionBehaviors_androidKt.rememberPlatformSelectionBehaviors(SelectedTextType.EditableText, r92, r5, 6);
        r5.endReplaceGroup();
        final PlatformSelectionBehaviors r411 = r93;
    L315:
        ComposerKt.sourceInformationMarkerStart(r5, -204209288, "CC(remember):BasicTextField.kt#9igjgp");
        Object r94 = r5.rememberedValue();
        if (r94 != Composer.Companion.getEmpty()) goto L318;
        r94 = new ToolbarRequesterImpl();
        r5.updateRememberedValue(r94);
    L318:
        final ToolbarRequesterImpl r412 = (ToolbarRequesterImpl) r94;
        ComposerKt.sourceInformationMarkerEnd(r5);
        CompositionLocal r95 = CompositionLocalsKt.getLocalClipboard();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r96 = r5.consume(r95);
        ComposerKt.sourceInformationMarkerEnd(r5);
        Clipboard r97 = (Clipboard) r96;
        ComposerKt.sourceInformationMarkerStart(r5, -204204610, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r98 = r5.changed(r86);
        Object r119 = r5.rememberedValue();
        if (r98 == false) goto L321;
    L324:
        boolean r611 = r37;
        boolean r612 = r38;
        r119 = new TextFieldSelectionState(r86, r312, r117, r611, r612, r311, r40, r412, r91, r411, r97);
        Clipboard r99 = r97;
        r5.updateRememberedValue(r119);
    L325:
        final TextFieldSelectionState r120 = (TextFieldSelectionState) r119;
        ComposerKt.sourceInformationMarkerEnd(r5);
        CompositionLocal r100 = CompositionLocalsKt.getLocalHapticFeedback();
        OutputTransformation r213 = r41;
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r101 = r5.consume(r100);
        ComposerKt.sourceInformationMarkerEnd(r5);
        final HapticFeedback r102 = (HapticFeedback) r101;
        int r214 = r114;
        CompositionLocal r121 = CompositionLocalsKt.getLocalTextToolbar();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r103 = r5.consume(r121);
        ComposerKt.sourceInformationMarkerEnd(r5);
        TextToolbar r104 = (TextToolbar) r103;
        ComposerKt.sourceInformationMarkerStart(r5, -204178455, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r122 = r5.changed(r91) | r5.changed(r104);
        Object r123 = r5.rememberedValue();
        if (r122 == false) goto L328;
    L329:
        r123 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1(r104, r91);
        r5.updateRememberedValue(r123);
    L330:
        final BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 r124 = (BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1) r123;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -204111309, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r105 = r5.changed(r86);
        if ((57344 & r6) != 16384) goto L333;
        boolean r106 = true;
    L334:
        boolean r107 = (((((r105 | r106) | r5.changedInstance(r120)) | r5.changedInstance(r102)) | r5.changedInstance(r99)) | r5.changed(r124)) | r5.changed(r117);
        if ((r6 & 896) != 256) goto L337;
        boolean r108 = true;
    L338:
        boolean r109 = r108 | r107;
        if ((r6 & 7168) != 2048) goto L341;
        boolean r125 = true;
    L342:
        boolean r126 = r109 | r125;
        if ((r214 & 3670016) != 1048576) goto L345;
        boolean r127 = true;
    L346:
        boolean r128 = r126 | r127;
        Object r129 = r5.rememberedValue();
        if (r128 == false) goto L349;
    L352:
        final Clipboard r613 = r99;
        final InputTransformation r510 = r11;
        final boolean r614 = r40;
        final boolean r615 = r37;
        final boolean r616 = r38;
        r129 = new BasicTextFieldKt$$ExternalSyntheticLambda6(r86, r510, r120, r102, r613, r124, r117, r615, r616, r614);
        final TransformedTextFieldState r313 = r86;
        boolean r130 = r615;
        r5.updateRememberedValue(r129);
    L353:
        ComposerKt.sourceInformationMarkerEnd(r5);
        EffectsKt.SideEffect((Function0) r129, r5, 0);
        ComposerKt.sourceInformationMarkerStart(r5, -204093912, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r131 = r5.changedInstance(r120);
        Object r132 = r5.rememberedValue();
        if (r131 == false) goto L356;
    L357:
        r132 = new BasicTextFieldKt$$ExternalSyntheticLambda7(r120);
        r5.updateRememberedValue(r132);
    L358:
        ComposerKt.sourceInformationMarkerEnd(r5);
        EffectsKt.DisposableEffect(r120, (Function1) r132, r5, 0);
        if (r40 == 0) goto L361;
    L365:
        final boolean r133 = false;
    L366:
        ComposerKt.sourceInformationMarkerStart(r5, -204081328, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r134 = r5.changed(r133) | r5.changedInstance(r77);
        Object r135 = r5.rememberedValue();
        if (r134 == false) goto L369;
    L370:
        r135 = new BasicTextFieldKt$$ExternalSyntheticLambda8(r133, r77);
        r5.updateRememberedValue(r135);
    L371:
        ComposerKt.sourceInformationMarkerEnd(r5);
        final boolean r617 = r130;
        final KeyboardActionHandler r136 = r610;
        Modifier r413 = StylusHandwritingKt.stylusHandwriting(r12, r130, r133, (Function0) r135).then(new TextFieldDecoratorModifier(r313, r312, r120, r11, r617, r38, r410, r610, r46, r51, r40, r77));
        ScrollState r414 = r39;
        if (r617 == true) goto L374;
    L376:
        boolean r415 = false;
    L377:
        final Orientation r416 = r48;
        Modifier r137 = addContextMenuComponents(PointerIconKt.pointerHoverIcon$default(ScrollableKt.scrollable$default(r413, r414, r416, r415, ScrollableDefaults.INSTANCE.reverseDirection(r45, r48, false), null, r51, 16, null), PointerIcon.Companion.getText(), false, 2, null), r120, r91);
        ComposerKt.sourceInformationMarkerStart(r5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r138 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r139 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r5, 0));
        CompositionLocalMap r140 = r5.getCurrentCompositionLocalMap();
        Modifier r141 = ComposedModifierKt.materializeModifier(r5, r137);
        Function0 r142 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L380;
        ComposablesKt.invalidApplier();
    L380:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L383;
        r5.createNode(r142);
    L384:
        Composer r143 = Updater.constructor-impl(r5);
        Updater.set-impl(r143, r138, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r143, r140, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r144 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r143.getInserting() == false) goto L387;
    L388:
        r143.updateRememberedValue(Integer.valueOf(r139));
        r143.apply(Integer.valueOf(r139), r144);
    L389:
        Updater.set-impl(r143, r141, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r145 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -1520421984, "C451@24194L3042,451@24144L3092:BasicTextField.kt#423gt5");
        ContextMenu_androidKt.ContextMenuArea(r120, r617, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new BasicTextFieldKt$BasicTextField$4$1(r212, r29, r312, r35, r311, r310, r313, r120, r36, r617, r38, r39, r416, r412, r411, r46, r44, r410), r5, 54), r5, ((r6 >> 3) & 112) | 384);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposerKt.isTraceInProgress() == false) goto L392;
        ComposerKt.traceEventEnd();
    L392:
        final boolean r146 = r617;
        final InputTransformation r147 = r11;
        final Modifier r148 = r12;
        final MutableInteractionSource r149 = r111;
        final KeyboardOptions r150 = r1;
        final CodepointTransformation r151 = r112;
        final boolean r152 = r40;
        final OutputTransformation r153 = r213;
        final TextFieldDecorator r154 = r212;
        final TextFieldLineLimits r155 = r29;
        final TextStyle r156 = r35;
        final Brush r157 = r36;
        final boolean r158 = r38;
        final ScrollState r159 = r39;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r160 = r44;
    L394:
        ScopeUpdateScope r161 = r5.endRestartGroup();
        if (r161 == null) goto L398;
        r161.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda9(r55, r148, r146, r158, r147, r156, r150, r136, r155, r160, r149, r157, r151, r153, r154, r159, r152, r73, r74, r75));
        return;
    L398:
        return;
    L387:
        if (Intrinsics.areEqual(r143.rememberedValue(), Integer.valueOf(r139)) == true) goto L389;
    L383:
        r5.useNode();
        goto L384
    L374:
        if (r120.getDirectDragGestureInitiator() != TextFieldSelectionState.InputType.None) goto L376;
        r415 = true;
        goto L377
    L369:
        if (r135 != Composer.Companion.getEmpty()) goto L371;
    L361:
        if (KeyboardType.equals-impl0(r1.m1540getKeyboardTypePjHm6EE(), KeyboardType.Companion.getPassword-PjHm6EE()) == true) goto L365;
        if (KeyboardType.equals-impl0(r1.m1540getKeyboardTypePjHm6EE(), KeyboardType.Companion.getNumberPassword-PjHm6EE()) == true) goto L365;
        r133 = true;
        goto L366
    L356:
        if (r132 != Composer.Companion.getEmpty()) goto L358;
    L349:
        if (r129 == Composer.Companion.getEmpty()) goto L352;
        r313 = r86;
        r130 = r37;
        goto L353
    L345:
        r127 = false;
        goto L346
    L341:
        r125 = false;
        goto L342
    L337:
        r108 = false;
        goto L338
    L333:
        r106 = false;
        goto L334
    L328:
        if (r123 != Composer.Companion.getEmpty()) goto L330;
    L321:
        if (r119 == Composer.Companion.getEmpty()) goto L324;
        r99 = r97;
        goto L325
    L314:
        r5.startReplaceGroup(-2035576399);
        r5.endReplaceGroup();
        r411 = null;
        goto L315
    L304:
        r89 = null;
        goto L305
    L299:
        if (r88 != Composer.Companion.getEmpty()) goto L301;
    L294:
        r85 = r112;
        goto L295
    L287:
        if (r83 != Composer.Companion.getEmpty()) goto L296;
    L283:
        r81 = false;
        goto L284
    L279:
        r79 = false;
        goto L280
    L275:
        r78 = false;
        goto L277
    L267:
        r5.startReplaceGroup(-2037536751);
        r5.endReplaceGroup();
        r311 = false;
        goto L268
    L263:
        r48 = Orientation.Vertical;
        goto L264
    L260:
        r5.startReplaceGroup(-204292015);
        r5.endReplaceGroup();
        r51 = r111;
        goto L261
    L249:
        r40 = r71;
        goto L250
    L245:
        r211 = r70;
        r34 = r76;
        goto L246
    L241:
        r33 = r69;
        goto L243
    L238:
        r113 = r68;
        goto L239
    L235:
        r112 = r67;
        goto L236
    L232:
        r210 = r66;
        goto L233
    L229:
        r111 = r65;
        goto L230
    L226:
        r110 = r64;
        goto L227
    L223:
        r29 = r63;
        goto L224
    L220:
        r28 = r62;
        goto L221
    L217:
        r1 = r61;
        goto L218
    L199:
        if (r5.getDefaultsInvalid() == true) goto L205;
        r5.skipToGroupEnd();
        if ((r75 & 32768) == 0) goto L204;
        r28 = r62;
        r29 = r63;
        r44 = r64;
        r111 = r65;
        r36 = r66;
        r112 = r67;
        r41 = r68;
        r212 = r69;
        r39 = r70;
        r40 = r71;
        r37 = r10;
        r38 = r14;
        r35 = r15;
        r114 = r76 & (-458753);
        r1 = r61;
        goto L251
    L204:
        r1 = r61;
        r28 = r62;
        r29 = r63;
        r44 = r64;
        r111 = r65;
        r36 = r66;
        r112 = r67;
        r41 = r68;
        r212 = r69;
        r39 = r70;
        r40 = r71;
        r37 = r10;
        r38 = r14;
        r35 = r15;
        r114 = r76;
        goto L251
    L393:
        r5.skipToGroupEnd();
        r150 = r61;
        r136 = r62;
        r155 = r63;
        r151 = r67;
        r159 = r70;
        r152 = r71;
        r146 = r10;
        r147 = r11;
        r148 = r12;
        r158 = r14;
        r156 = r15;
        r160 = r64;
        r149 = r65;
        r157 = r66;
        r153 = r68;
        r154 = r69;
        goto L394
    L190:
        if ((r76 & 599187) != 599186) goto L193;
        r0 = false;
        goto L195
    L181:
        if ((r74 & 1572864) != 0) goto L187;
        if (r5.changed(r71) == false) goto L185;
        int r215 = 1048576;
    L186:
        r27 = r27 | r215;
        goto L187
    L185:
        r215 = 524288;
        goto L186
    L156:
        int r314 = r25;
        if ((r74 & 24576) == 0) goto L159;
        r27 = r314;
        goto L168
    L159:
        if ((r74 & 32768) != 0) goto L161;
        boolean r162 = r5.changed(r69);
    L162:
        if (r162 == false) goto L164;
        int r163 = 16384;
    L165:
        r27 = r314 | r163;
        goto L168
    L164:
        r163 = 8192;
        goto L165
    L161:
        r162 = r5.changedInstance(r69);
        goto L162
    L146:
        int r164 = r22;
        if ((r74 & 3072) == 0) goto L149;
        r25 = r164;
        goto L153
    L149:
        if (r5.changed(r68) == false) goto L151;
        r17 = 2048;
    L151:
        r25 = r164 | r17;
        goto L153
    L134:
        int r165 = r18;
        if ((r74 & 384) != 0) goto L142;
        if (r5.changed(r67) == false) goto L139;
        int r166 = 256;
    L140:
        r165 = r165 | r166;
        goto L142
    L139:
        r166 = 128;
    L142:
        r22 = r165;
        goto L143
    L124:
        if ((r74 & 48) != 0) goto L131;
        if (r5.changed(r66) == false) goto L128;
        int r167 = 32;
    L129:
        r30 = r30 | r167;
        goto L131
    L128:
        r167 = 16;
        goto L129
    L113:
        if ((r74 & 6) == 0) goto L115;
        r30 = r74;
        goto L120
    L115:
        if (r5.changed(r65) == false) goto L117;
        int r315 = 4;
    L118:
        r30 = r74 | r315;
        goto L120
    L117:
        r315 = 2;
        goto L118
    L102:
        if ((r73 & 805306368) != 0) goto L109;
        if (r5.changedInstance(r64) == false) goto L106;
        int r216 = 536870912;
    L107:
        r6 = r6 | r216;
        goto L109
    L106:
        r216 = 268435456;
        goto L107
    L91:
        if ((r73 & 100663296) != 0) goto L98;
        if (r5.changed(r63) == false) goto L95;
        int r217 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r6 = r6 | r217;
        goto L98
    L95:
        r217 = 33554432;
        goto L96
    L81:
        if ((r73 & 12582912) != 0) goto L87;
        if (r5.changed(r62) == false) goto L85;
        int r218 = 8388608;
    L86:
        r6 = r6 | r218;
        goto L87
    L85:
        r218 = 4194304;
        goto L86
    L71:
        if ((r73 & 1572864) != 0) goto L77;
        if (r5.changed(r61) == false) goto L75;
        int r219 = 1048576;
    L76:
        r6 = r6 | r219;
        goto L77
    L75:
        r219 = 524288;
        goto L76
    L60:
        r15 = r60;
        if ((r73 & 196608) != 0) goto L67;
        if (r5.changed(r15) == false) goto L65;
        int r220 = 131072;
    L66:
        r6 = r6 | r220;
        goto L67
    L65:
        r220 = 65536;
        goto L66
    L50:
        if ((r73 & 24576) != 0) goto L56;
        r11 = r59;
        if (r5.changed(r11) == false) goto L54;
        int r221 = 16384;
    L55:
        r6 = r6 | r221;
        goto L57
    L54:
        r221 = 8192;
        goto L55
    L39:
        if ((r73 & 3072) != 0) goto L45;
        r14 = r58;
        if (r5.changed(r14) == false) goto L43;
        int r222 = 2048;
    L44:
        r6 = r6 | r222;
        goto L46
    L43:
        r222 = 1024;
        goto L44
    L28:
        if ((r73 & 384) != 0) goto L34;
        r10 = r57;
        if (r5.changed(r10) == false) goto L32;
        int r168 = 256;
    L33:
        r6 = r6 | r168;
        goto L35
    L32:
        r168 = 128;
        goto L33
    L17:
        if ((r73 & 48) != 0) goto L23;
        r12 = r56;
        if (r5.changed(r12) == false) goto L21;
        int r169 = 32;
    L22:
        r6 = r6 | r169;
        goto L24
    L21:
        r169 = 16;
        goto L22
    L6:
        if ((r73 & 6) == 0) goto L8;
        r6 = r73;
        goto L13
    L8:
        if (r5.changed(r55) == false) goto L10;
        int r170 = 4;
    L11:
        r6 = r170 | r73;
        goto L13
    L10:
        r170 = 2;
        goto L11
    }

    private static final Unit BasicTextField$lambda$10$lambda$9(TransformedTextFieldState r0, InputTransformation r1, TextFieldSelectionState r2, HapticFeedback r3, Clipboard r4, BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 r5, Density r6, boolean r7, boolean r8, boolean r9) {
        r0.update(r1);
        r2.update(r3, r4, r5, r6, r7, r8, r9);
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$15$lambda$14(boolean r0, MutableSharedFlow r1) {
        if (r0 == false) goto L5;
        r1.tryEmit(Unit.INSTANCE);
    L5:
        return Unit.INSTANCE;
    }

    private static final Modifier addContextMenuComponents(Modifier r1, TextFieldSelectionState r2, CoroutineScope r3) {
        if (ComposeFoundationFlags.isNewContextMenuEnabled == true) goto L5;
        return r1;
    L5:
        return TextFieldSelectionState_androidKt.addBasicTextFieldTextContextMenuComponents(r1, r2, r3);
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionState r8, Composer r9, final int r10) {
        Composer r5 = r9.startRestartGroup(1991581797);
        ComposerKt.sourceInformation(r5, "C(TextFieldCursorHandle)N(selectionState)532@27794L128:BasicTextField.kt#423gt5");
        if ((r10 & 6) == 0) goto L5;
        int r11 = r10;
    L11:
        if ((r11 & 3) == 2) goto L13;
        boolean r1 = true;
    L15:
        if (r5.shouldExecute(r1, r11 & 1) == true) goto L17;
        r5.skipToGroupEnd();
    L42:
        ScopeUpdateScope r12 = r5.endRestartGroup();
        if (r12 == null) goto L46;
        r12.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda12(r8, r10));
        return;
    L46:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(1991581797, r11, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:529)");
    L19:
        ComposerKt.sourceInformationMarkerStart(r5, -1645300795, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r13 = r5.changed(r8);
        Object r2 = r5.rememberedValue();
        if (r13 == false) goto L22;
    L23:
        r2 = SnapshotStateKt.derivedStateOf(new BasicTextFieldKt$$ExternalSyntheticLambda10(r8));
        r5.updateRememberedValue(r2);
    L24:
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (TextFieldCursorHandle$lambda$20((State) r2).getVisible() == false) goto L37;
        r5.startReplaceGroup(535453998);
        ComposerKt.sourceInformation(r5, "537@28011L100,541@28190L87,536@27968L383");
        ComposerKt.sourceInformationMarkerStart(r5, -1645293879, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r14 = r5.changedInstance(r8);
        OffsetProvider r3 = r5.rememberedValue();
        if (r14 == false) goto L29;
    L30:
        r3 = new BasicTextFieldKt$TextFieldCursorHandle$1$1(r8);
        r5.updateRememberedValue(r3);
    L31:
        OffsetProvider r4 = (OffsetProvider) r3;
        ComposerKt.sourceInformationMarkerEnd(r5);
        Modifier r15 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r5, -1645288164, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r0 = r5.changedInstance(r8);
        PointerInputEventHandler r6 = r5.rememberedValue();
        if (r0 == false) goto L34;
    L35:
        r6 = new BasicTextFieldKt$TextFieldCursorHandle$2$1(r8);
        r5.updateRememberedValue(r6);
    L36:
        ComposerKt.sourceInformationMarkerEnd(r5);
        AndroidCursorHandle_androidKt.m1456CursorHandleUSBMPiE(r4, SuspendingPointerInputFilterKt.pointerInput(r15, r8, (PointerInputEventHandler) r6), MinTouchTargetSizeForHandles, r5, 384, 0);
        r5.endReplaceGroup();
    L39:
        if (ComposerKt.isTraceInProgress() == false) goto L42;
        ComposerKt.traceEventEnd();
        goto L42
    L34:
        if (r6 != Composer.Companion.getEmpty()) goto L36;
    L29:
        if (r3 != Composer.Companion.getEmpty()) goto L31;
    L37:
        r5.startReplaceGroup(535837437);
        r5.endReplaceGroup();
        goto L39
    L22:
        if (r2 != Composer.Companion.getEmpty()) goto L24;
    L13:
        r1 = false;
        goto L15
    L5:
        if (r5.changedInstance(r8) == false) goto L7;
        int r16 = 4;
    L8:
        r11 = r16 | r10;
        goto L11
    L7:
        r16 = 2;
        goto L8
    }

    private static final TextFieldHandleState TextFieldCursorHandle$lambda$19$lambda$18(TextFieldSelectionState r1) {
        return r1.getCursorHandleState$foundation_release(false);
    }

    public static final void TextFieldSelectionHandles(final TextFieldSelectionState r12, Composer r13, final int r14) {
        Composer r9 = r13.startRestartGroup(2025287684);
        ComposerKt.sourceInformation(r9, "C(TextFieldSelectionHandles)N(selectionState)553@28557L240,582@29612L241:BasicTextField.kt#423gt5");
        if ((r14 & 6) == 0) goto L5;
        int r15 = r14;
    L11:
        if ((r15 & 3) == 2) goto L13;
        boolean r1 = true;
    L15:
        if (r9.shouldExecute(r1, r15 & 1) == true) goto L17;
        r9.skipToGroupEnd();
    L61:
        ScopeUpdateScope r16 = r9.endRestartGroup();
        if (r16 == null) goto L65;
        r16.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda19(r12, r14));
        return;
    L65:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(2025287684, r15, -1, "androidx.compose.foundation.text.TextFieldSelectionHandles (BasicTextField.kt:550)");
    L19:
        ComposerKt.sourceInformationMarkerStart(r9, 681285748, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r17 = r9.changed(r12);
        Object r2 = r9.rememberedValue();
        if (r17 == false) goto L22;
    L23:
        r2 = SnapshotStateKt.derivedStateOf(new BasicTextFieldKt$$ExternalSyntheticLambda17(r12));
        r9.updateRememberedValue(r2);
    L24:
        State r3 = (State) r2;
        ComposerKt.sourceInformationMarkerEnd(r9);
        if (TextFieldSelectionHandles$lambda$26(r3).getVisible() == false) goto L37;
        r9.startReplaceGroup(-354691912);
        ComposerKt.sourceInformation(r9, "563@28888L167,572@29282L94,562@28842L662");
        ComposerKt.sourceInformationMarkerStart(r9, 681296267, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r18 = r9.changedInstance(r12);
        OffsetProvider r4 = r9.rememberedValue();
        if (r18 == false) goto L29;
    L30:
        r4 = new BasicTextFieldKt$TextFieldSelectionHandles$1$1(r12);
        r9.updateRememberedValue(r4);
    L31:
        OffsetProvider r5 = (OffsetProvider) r4;
        ComposerKt.sourceInformationMarkerEnd(r9);
        ResolvedTextDirection r6 = TextFieldSelectionHandles$lambda$26(r3).getDirection();
        boolean r7 = TextFieldSelectionHandles$lambda$26(r3).getHandlesCrossed();
        Modifier r19 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r9, 681308802, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r8 = r9.changedInstance(r12);
        PointerInputEventHandler r10 = r9.rememberedValue();
        if (r8 == false) goto L34;
    L35:
        r10 = new BasicTextFieldKt$TextFieldSelectionHandles$2$1(r12);
        r9.updateRememberedValue(r10);
    L36:
        ComposerKt.sourceInformationMarkerEnd(r9);
        Modifier r11 = SuspendingPointerInputFilterKt.pointerInput(r19, r12, (PointerInputEventHandler) r10);
        AndroidSelectionHandles_androidKt.m2032SelectionHandlewLIcFTc(r5, true, r6, r7, MinTouchTargetSizeForHandles, TextFieldSelectionHandles$lambda$26(r3).getLineHeight(), r11, r9, 24624, 0);
        r9.endReplaceGroup();
    L38:
        ComposerKt.sourceInformationMarkerStart(r9, 681319509, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r110 = r9.changed(r12);
        Object r20 = r9.rememberedValue();
        if (r110 == false) goto L41;
    L42:
        r20 = SnapshotStateKt.derivedStateOf(new BasicTextFieldKt$$ExternalSyntheticLambda18(r12));
        r9.updateRememberedValue(r20);
    L43:
        State r21 = (State) r20;
        ComposerKt.sourceInformationMarkerEnd(r9);
        if (TextFieldSelectionHandles$lambda$31(r21).getVisible() == false) goto L56;
        r9.startReplaceGroup(-353646437);
        ComposerKt.sourceInformation(r9, "592@29942L168,601@30334L95,591@29896L659");
        ComposerKt.sourceInformationMarkerStart(r9, 681329996, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r111 = r9.changedInstance(r12);
        OffsetProvider r22 = r9.rememberedValue();
        if (r111 == false) goto L48;
    L49:
        r22 = new BasicTextFieldKt$TextFieldSelectionHandles$3$1(r12);
        r9.updateRememberedValue(r22);
    L50:
        OffsetProvider r23 = (OffsetProvider) r22;
        ComposerKt.sourceInformationMarkerEnd(r9);
        ResolvedTextDirection r24 = TextFieldSelectionHandles$lambda$31(r21).getDirection();
        boolean r25 = TextFieldSelectionHandles$lambda$31(r21).getHandlesCrossed();
        Modifier r112 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r9, 681342467, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r0 = r9.changedInstance(r12);
        PointerInputEventHandler r26 = r9.rememberedValue();
        if (r0 == false) goto L53;
    L54:
        r26 = new BasicTextFieldKt$TextFieldSelectionHandles$4$1(r12);
        r9.updateRememberedValue(r26);
    L55:
        ComposerKt.sourceInformationMarkerEnd(r9);
        Modifier r27 = SuspendingPointerInputFilterKt.pointerInput(r112, r12, (PointerInputEventHandler) r26);
        AndroidSelectionHandles_androidKt.m2032SelectionHandlewLIcFTc(r23, false, r24, r25, MinTouchTargetSizeForHandles, TextFieldSelectionHandles$lambda$31(r21).getLineHeight(), r27, r9, 24624, 0);
        r9.endReplaceGroup();
    L58:
        if (ComposerKt.isTraceInProgress() == false) goto L61;
        ComposerKt.traceEventEnd();
        goto L61
    L53:
        if (r26 != Composer.Companion.getEmpty()) goto L55;
    L48:
        if (r22 != Composer.Companion.getEmpty()) goto L50;
    L56:
        r9.startReplaceGroup(-352997762);
        r9.endReplaceGroup();
        goto L58
    L41:
        if (r20 != Composer.Companion.getEmpty()) goto L43;
    L34:
        if (r10 != Composer.Companion.getEmpty()) goto L36;
    L29:
        if (r4 != Composer.Companion.getEmpty()) goto L31;
    L37:
        r9.startReplaceGroup(-354040354);
        r9.endReplaceGroup();
        goto L38
    L22:
        if (r2 != Composer.Companion.getEmpty()) goto L24;
    L13:
        r1 = false;
        goto L15
    L5:
        if (r9.changedInstance(r12) == false) goto L7;
        int r113 = 4;
    L8:
        r15 = r113 | r14;
        goto L11
    L7:
        r113 = 2;
        goto L8
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$25$lambda$24(TextFieldSelectionState r2) {
        return r2.getSelectionHandleState$foundation_release(true, false);
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$30$lambda$29(TextFieldSelectionState r1) {
        return r1.getSelectionHandleState$foundation_release(false, false);
    }

    static {
        DefaultTextFieldDecorator = BasicTextFieldKt$DefaultTextFieldDecorator$1.INSTANCE;
        float r0 = 40;
        MinTouchTargetSizeForHandles = DpKt.DpSize-YgX7TsA(Dp.constructor-impl(r0), Dp.constructor-impl(r0));
    }

    private static final Unit BasicTextField$lambda$36$lambda$35(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    public static final void BasicTextField(final String r36, final Function1<? super String, Unit> r37, Modifier r38, boolean r39, boolean r40, TextStyle r41, KeyboardOptions r42, KeyboardActions r43, boolean r44, int r45, int r46, VisualTransformation r47, Function1<? super TextLayoutResult, Unit> r48, MutableInteractionSource r49, Brush r50, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r51, Composer r52, final int r53, final int r54, final int r55) {
        Composer r6 = r52.startRestartGroup(2026950908);
        ComposerKt.sourceInformation(r6, "C(BasicTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,visualTransformation,onTextLayout,interactionSource,cursorBrush,decorationBox)740@38542L57,746@38895L242,746@38884L253,757@39458L41,761@39576L373,759@39505L1033:BasicTextField.kt#423gt5");
        if ((r55 & 1) == 0) goto L6;
        int r7 = r53 | 6;
    L14:
        if ((r55 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L23:
        int r10 = r55 & 4;
        if (r10 == 0) goto L27;
        r7 = r7 | 384;
    L33:
        Modifier r15 = r38;
    L34:
        int r16 = r55 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L38;
        r7 = r7 | 3072;
    L44:
        boolean r11 = r39;
    L45:
        int r19 = r55 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L49;
        r7 = r7 | 24576;
    L55:
        boolean r13 = r40;
    L56:
        int r23 = r55 & 32;
        if (r23 == 0) goto L59;
        r7 = r7 | 196608;
        TextStyle r14 = r41;
    L66:
        int r26 = r55 & 64;
        if (r26 == 0) goto L69;
        r7 = r7 | 1572864;
        KeyboardOptions r12 = r42;
    L76:
        int r8 = r55 & 128;
        if (r8 == 0) goto L79;
        r7 = r7 | 12582912;
        KeyboardActions r9 = r43;
    L86:
        int r5 = r55 & 256;
        if (r5 == 0) goto L90;
        r7 = r7 | 100663296;
    L97:
        if ((r53 & 805306368) != 0) goto L107;
        if ((r55 & 512) != 0) goto L104;
        if (r6.changed(r45) == false) goto L104;
        int r31 = 536870912;
    L105:
        r7 = r7 | r31;
    L104:
        r31 = 268435456;
    L107:
        int r0 = r55 & 1024;
        if (r0 == 0) goto L111;
        int r32 = r54 | 6;
    L118:
        int r1 = r55 & 2048;
        if (r1 == 0) goto L122;
        r32 = r32 | 48;
    L129:
        int r2 = r32;
        int r3 = r55 & 4096;
        if (r3 == 0) goto L133;
        int r4 = r2 | 384;
    L140:
        int r18 = r55 & 8192;
        if (r18 == 0) goto L143;
        int r21 = r4 | 3072;
    L151:
        int r22 = r55 & 16384;
        if (r22 == 0) goto L154;
        int r110 = r21 | 24576;
    L162:
        int r24 = r55 & 32768;
        if (r24 == 0) goto L166;
        r110 = r110 | 196608;
    L172:
        int r25 = r110;
        boolean r27 = true;
        if ((r7 & 306783379) == 306783378) goto L175;
    L178:
        boolean r28 = true;
    L180:
        if (r6.shouldExecute(r28, r7 & 1) == false) goto L279;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "732@38127L2");
        if ((r53 & 1) != 0) goto L184;
    L190:
        if (r10 == 0) goto L192;
        r15 = (Modifier) Modifier.Companion;
    L192:
        if (r16 == 0) goto L194;
        r11 = true;
    L194:
        if (r19 == 0) goto L196;
        r13 = false;
    L196:
        if (r23 == 0) goto L198;
        r14 = TextStyle.Companion.getDefault();
    L198:
        if (r26 == 0) goto L200;
        r12 = KeyboardOptions.Companion.getDefault();
    L200:
        if (r8 == 0) goto L202;
        KeyboardActions r29 = KeyboardActions.Companion.getDefault();
    L203:
        if (r5 == 0) goto L205;
        boolean r30 = false;
    L207:
        if ((r55 & 512) == 0) goto L212;
        if (r30 == false) goto L210;
        int r33 = 1;
    L211:
        r7 = r7 & (-1879048193);
    L213:
        if (r0 == 0) goto L215;
        int r111 = 1;
    L216:
        if (r1 == 0) goto L218;
        VisualTransformation r112 = VisualTransformation.Companion.getNone();
    L219:
        if (r3 == 0) goto L224;
        ComposerKt.sourceInformationMarkerStart(r6, -2015310786, "CC(remember):BasicTextField.kt#9igjgp");
        Object r34 = r6.rememberedValue();
        if (r34 != Composer.Companion.getEmpty()) goto L223;
        r34 = new BasicTextFieldKt$$ExternalSyntheticLambda2();
        r6.updateRememberedValue(r34);
    L223:
        Function1<? super TextLayoutResult, Unit> r35 = (Function1) r34;
        ComposerKt.sourceInformationMarkerEnd(r6);
    L225:
        if (r18 == 0) goto L227;
        MutableInteractionSource r56 = null;
    L228:
        Function1<? super TextLayoutResult, Unit> r310 = r35;
        if (r22 == 0) goto L231;
        Brush r57 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
    L232:
        if (r24 == 0) goto L234;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r210 = ComposableSingletons$BasicTextFieldKt.INSTANCE.getLambda$759698998$foundation_release();
    L235:
        Function1<? super TextLayoutResult, Unit> r113 = r310;
        Brush r114 = r57;
        KeyboardOptions r58 = r12;
        MutableInteractionSource r115 = r56;
    L236:
        r6.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L239;
        ComposerKt.traceEventStart(2026950908, r7, r25, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
    L239:
        ComposerKt.sourceInformationMarkerStart(r6, -2015297451, "CC(remember):BasicTextField.kt#9igjgp");
        Object r116 = r6.rememberedValue();
        if (r116 != Composer.Companion.getEmpty()) goto L243;
        r116 = SnapshotStateKt.mutableStateOf$default(new TextFieldValue(r36, 0, null, 6, null), null, 2, null);
        r6.updateRememberedValue(r116);
    L243:
        final MutableState r117 = (MutableState) r116;
        ComposerKt.sourceInformationMarkerEnd(r6);
        final TextFieldValue r59 = TextFieldValue.copy-3r_uNRQ$default(BasicTextField$lambda$38(r117), r36, 0, null, 6, null);
        KeyboardActions r311 = r29;
        ComposerKt.sourceInformationMarkerStart(r6, -2015285970, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r60 = r6.changed(r59);
        Object r61 = r6.rememberedValue();
        if (r60 == true) goto L248;
        Modifier r312 = r15;
        if (r61 == Composer.Companion.getEmpty()) goto L249;
    L250:
        ComposerKt.sourceInformationMarkerEnd(r6);
        EffectsKt.SideEffect((Function0) r61, r6, 0);
        ComposerKt.sourceInformationMarkerStart(r6, -2015268155, "CC(remember):BasicTextField.kt#9igjgp");
        if ((r7 & 14) != 4) goto L253;
        boolean r62 = true;
    L254:
        Object r63 = r6.rememberedValue();
        if (r62 == false) goto L257;
    L258:
        r63 = SnapshotStateKt.mutableStateOf$default(r36, null, 2, null);
        r6.updateRememberedValue(r63);
    L259:
        final MutableState r64 = (MutableState) r63;
        ComposerKt.sourceInformationMarkerEnd(r6);
        ImeOptions r118 = r58.toImeOptions$foundation_release(r30);
        boolean r65 = !r30;
        if (r30 == false) goto L262;
        int r119 = 1;
    L263:
        if (r30 == false) goto L265;
        int r120 = 1;
    L266:
        ComposerKt.sourceInformationMarkerStart(r6, -2015264047, "CC(remember):BasicTextField.kt#9igjgp");
        boolean r66 = r6.changed(r64);
        if ((r7 & 112) == 32) goto L270;
        r27 = false;
    L270:
        boolean r67 = r66 | r27;
        Object r68 = r6.rememberedValue();
        if (r67 == false) goto L273;
    L274:
        r68 = new BasicTextFieldKt$$ExternalSyntheticLambda4(r37, r117, r64);
        r6.updateRememberedValue(r68);
    L275:
        ComposerKt.sourceInformationMarkerEnd(r6);
        int r69 = r25 << 9;
        Modifier r70 = r312;
        Composer r211 = r6;
        CoreTextFieldKt.CoreTextField(r59, (Function1) r68, r70, r14, r112, r113, r115, r114, r65, r120, r119, r118, r311, r11, r13, r210, null, r211, (((((r7 & 896) | ((r7 >> 6) & 7168)) | (57344 & r69)) | (458752 & r69)) | (3670016 & r69)) | (r69 & 29360128), ((((r7 >> 15) & 896) | (r7 & 7168)) | (r7 & 57344)) | (r25 & 458752), 65536);
        if (ComposerKt.isTraceInProgress() == false) goto L278;
        ComposerKt.traceEventEnd();
    L278:
        final KeyboardOptions r71 = r58;
        final Modifier r72 = r70;
        final TextStyle r73 = r14;
        final MutableInteractionSource r121 = r115;
        final Brush r122 = r114;
        final KeyboardActions r74 = r311;
        final boolean r75 = r11;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r123 = r210;
        final boolean r76 = r30;
        final VisualTransformation r124 = r112;
        final Function1<? super TextLayoutResult, Unit> r125 = r113;
        final boolean r77 = r13;
        final int r126 = r33;
        final int r127 = r111;
    L280:
        ScopeUpdateScope r78 = r211.endRestartGroup();
        if (r78 == null) goto L284;
        r78.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda5(r36, r37, r72, r75, r77, r73, r71, r74, r76, r126, r127, r124, r125, r121, r122, r123, r53, r54, r55));
        return;
    L284:
        return;
    L273:
        if (r68 != Composer.Companion.getEmpty()) goto L275;
    L265:
        r120 = r33;
        goto L266
    L262:
        r119 = r111;
        goto L263
    L257:
        if (r63 != Composer.Companion.getEmpty()) goto L259;
    L253:
        r62 = false;
    L249:
        r61 = new BasicTextFieldKt$$ExternalSyntheticLambda3(r59, r117);
        r6.updateRememberedValue(r61);
        goto L250
    L248:
        r312 = r15;
        goto L249
    L234:
        r210 = r51;
        goto L235
    L231:
        r57 = r50;
        goto L232
    L227:
        r56 = r49;
        goto L228
    L224:
        r35 = r48;
        goto L225
    L218:
        r112 = r47;
        goto L219
    L215:
        r111 = r46;
        goto L216
    L210:
        r33 = Integer.MAX_VALUE;
        goto L211
    L212:
        r33 = r45;
        goto L213
    L205:
        r30 = r44;
        goto L207
    L202:
        r29 = r9;
        goto L203
    L184:
        if (r6.getDefaultsInvalid() == true) goto L190;
        r6.skipToGroupEnd();
        if ((r55 & 512) == 0) goto L189;
        r7 = r7 & (-1879048193);
    L189:
        r30 = r44;
        r33 = r45;
        r111 = r46;
        r112 = r47;
        r210 = r51;
        r29 = r9;
        r11 = r11;
        r58 = r12;
        r13 = r13;
        r14 = r14;
        r15 = r15;
        r113 = r48;
        r115 = r49;
        r114 = r50;
        goto L236
    L279:
        r211 = r6;
        r211.skipToGroupEnd();
        r126 = r45;
        r123 = r51;
        r74 = r9;
        r75 = r11;
        r71 = r12;
        r77 = r13;
        r73 = r14;
        r72 = r15;
        r76 = r44;
        r127 = r46;
        r124 = r47;
        r125 = r48;
        r121 = r49;
        r122 = r50;
        goto L280
    L175:
        if ((74899 & r25) != 74898) goto L178;
        r28 = false;
        goto L180
    L166:
        if ((r54 & 196608) != 0) goto L172;
        if (r6.changedInstance(r51) == false) goto L170;
        int r212 = 131072;
    L171:
        r110 = r110 | r212;
        goto L172
    L170:
        r212 = 65536;
        goto L171
    L154:
        r110 = r21;
        if ((r54 & 24576) != 0) goto L162;
        if (r6.changed(r50) == true) goto L160;
        r20 = 8192;
    L160:
        r110 = r110 | r20;
        goto L162
    L143:
        int r213 = r4;
        if ((r54 & 3072) == 0) goto L146;
        r21 = r213;
        goto L151
    L146:
        if (r6.changed(r49) == true) goto L149;
        r17 = 1024;
    L149:
        r21 = r213 | r17;
        goto L151
    L133:
        if ((r54 & 384) == 0) goto L135;
        r4 = r2;
        goto L140
    L135:
        if (r6.changedInstance(r48) == false) goto L137;
        int r214 = 256;
    L138:
        r4 = r2 | r214;
        goto L140
    L137:
        r214 = 128;
        goto L138
    L122:
        if ((r54 & 48) != 0) goto L129;
        if (r6.changed(r47) == false) goto L126;
        int r313 = 32;
    L127:
        r32 = r32 | r313;
        goto L129
    L126:
        r313 = 16;
        goto L127
    L111:
        if ((r54 & 6) == 0) goto L113;
        r32 = r54;
        goto L118
    L113:
        if (r6.changed(r46) == false) goto L115;
        int r314 = 4;
    L116:
        r32 = r54 | r314;
        goto L118
    L115:
        r314 = 2;
        goto L116
    L90:
        if ((r53 & 100663296) != 0) goto L97;
        if (r6.changed(r44) == false) goto L94;
        int r315 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r7 = r7 | r315;
        goto L97
    L94:
        r315 = 33554432;
        goto L95
    L79:
        r9 = r43;
        if ((r53 & 12582912) != 0) goto L86;
        if (r6.changed(r9) == false) goto L84;
        int r316 = 8388608;
    L85:
        r7 = r7 | r316;
        goto L86
    L84:
        r316 = 4194304;
        goto L85
    L69:
        r12 = r42;
        if ((r53 & 1572864) != 0) goto L76;
        if (r6.changed(r12) == false) goto L74;
        int r215 = 1048576;
    L75:
        r7 = r7 | r215;
        goto L76
    L74:
        r215 = 524288;
        goto L75
    L59:
        r14 = r41;
        if ((r53 & 196608) != 0) goto L66;
        if (r6.changed(r14) == false) goto L64;
        int r216 = 131072;
    L65:
        r7 = r7 | r216;
        goto L66
    L64:
        r216 = 65536;
        goto L65
    L49:
        if ((r53 & 24576) != 0) goto L55;
        r13 = r40;
        if (r6.changed(r13) == false) goto L53;
        int r217 = 16384;
    L54:
        r7 = r7 | r217;
        goto L56
    L53:
        r217 = 8192;
        goto L54
    L38:
        if ((r53 & 3072) != 0) goto L44;
        r11 = r39;
        if (r6.changed(r11) == false) goto L42;
        int r128 = 2048;
    L43:
        r7 = r7 | r128;
        goto L45
    L42:
        r128 = 1024;
        goto L43
    L27:
        if ((r53 & 384) != 0) goto L33;
        r15 = r38;
        if (r6.changed(r15) == false) goto L31;
        int r129 = 256;
    L32:
        r7 = r7 | r129;
        goto L34
    L31:
        r129 = 128;
        goto L32
    L17:
        if ((r53 & 48) != 0) goto L23;
        if (r6.changedInstance(r37) == false) goto L21;
        int r130 = 32;
    L22:
        r7 = r7 | r130;
        goto L23
    L21:
        r130 = 16;
        goto L22
    L6:
        if ((r53 & 6) == 0) goto L8;
        r7 = r53;
        goto L14
    L8:
        if (r6.changed(r36) == false) goto L10;
        int r79 = 4;
    L11:
        r7 = r79 | r53;
        goto L14
    L10:
        r79 = 2;
        goto L11
    }

    private static final TextFieldValue BasicTextField$lambda$38(MutableState<TextFieldValue> r0) {
        return (TextFieldValue) ((State) r0).getValue();
    }

    private static final Unit BasicTextField$lambda$41$lambda$40(TextFieldValue r4, MutableState r5) {
        if (TextRange.equals-impl0(r4.getSelection-d9O1mEE(), BasicTextField$lambda$38(r5).getSelection-d9O1mEE()) == true) goto L5;
    L6:
        BasicTextField$lambda$39(r5, r4);
    L8:
        return Unit.INSTANCE;
    L5:
        if (Intrinsics.areEqual(r4.getComposition-MzsxiRA(), BasicTextField$lambda$38(r5).getComposition-MzsxiRA()) == true) goto L8;
        goto L6
    }

    private static final String BasicTextField$lambda$43(MutableState<String> r0) {
        return (String) ((State) r0).getValue();
    }

    private static final Unit BasicTextField$lambda$46$lambda$45(Function1 r1, MutableState r2, MutableState r3, TextFieldValue r4) {
        BasicTextField$lambda$39(r2, r4);
        boolean r5 = Intrinsics.areEqual(BasicTextField$lambda$43(r3), r4.getText());
        BasicTextField$lambda$44(r3, r4.getText());
        if (r5 == true) goto L6;
        r1.invoke(r4.getText());
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$49$lambda$48(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    public static final void BasicTextField(final TextFieldValue r37, final Function1<? super TextFieldValue, Unit> r38, Modifier r39, boolean r40, boolean r41, TextStyle r42, KeyboardOptions r43, KeyboardActions r44, boolean r45, int r46, int r47, VisualTransformation r48, Function1<? super TextLayoutResult, Unit> r49, MutableInteractionSource r50, Brush r51, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r52, Composer r53, final int r54, final int r55, final int r56) {
        Composer r6 = r53.startRestartGroup(-971111025);
        ComposerKt.sourceInformation(r6, "C(BasicTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,keyboardOptions,keyboardActions,singleLine,maxLines,minLines,visualTransformation,onTextLayout,interactionSource,cursorBrush,decorationBox)897@47431L90,895@47369L741:BasicTextField.kt#423gt5");
        if ((r56 & 1) == 0) goto L6;
        int r7 = r54 | 6;
    L14:
        if ((r56 & 2) == 0) goto L17;
        r7 = r7 | 48;
    L23:
        int r10 = r56 & 4;
        if (r10 == 0) goto L27;
        r7 = r7 | 384;
    L33:
        Modifier r15 = r39;
    L34:
        int r16 = r56 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L38;
        r7 = r7 | 3072;
    L44:
        boolean r8 = r40;
    L45:
        int r19 = r56 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L49;
        r7 = r7 | 24576;
    L55:
        boolean r11 = r41;
    L56:
        int r23 = r56 & 32;
        int r24 = 65536;
        if (r23 == 0) goto L59;
        r7 = r7 | 196608;
        TextStyle r13 = r42;
    L66:
        int r27 = r56 & 64;
        if (r27 == 0) goto L69;
        r7 = r7 | 1572864;
        KeyboardOptions r14 = r43;
    L76:
        int r12 = r56 & 128;
        if (r12 == 0) goto L79;
        r7 = r7 | 12582912;
        KeyboardActions r9 = r44;
    L86:
        int r5 = r56 & 256;
        if (r5 == 0) goto L90;
        r7 = r7 | 100663296;
    L97:
        if ((r54 & 805306368) != 0) goto L107;
        if ((r56 & 512) != 0) goto L104;
        if (r6.changed(r46) == false) goto L104;
        int r32 = 536870912;
    L105:
        r7 = r7 | r32;
    L104:
        r32 = 268435456;
    L107:
        int r2 = r56 & 1024;
        if (r2 == 0) goto L111;
        int r33 = r55 | 6;
    L118:
        int r3 = r56 & 2048;
        if (r3 == 0) goto L122;
        r33 = r33 | 48;
    L129:
        int r4 = r33;
        int r18 = r56 & 4096;
        if (r18 == 0) goto L133;
        int r21 = r4 | 384;
    L140:
        int r22 = r56 & 8192;
        if (r22 == 0) goto L143;
        int r25 = r21 | 3072;
    L151:
        int r26 = r56 & 16384;
        if (r26 == 0) goto L154;
        int r110 = r25 | 24576;
    L162:
        int r28 = r56 & 32768;
        if (r28 == 0) goto L166;
        r110 = r110 | 196608;
    L171:
        int r29 = r110;
        boolean r210 = false;
        if ((r7 & 306783379) == 306783378) goto L174;
    L177:
        boolean r30 = true;
    L179:
        if (r6.shouldExecute(r30, r7 & 1) == false) goto L264;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "889@47108L2");
        if ((r54 & 1) != 0) goto L183;
    L189:
        if (r10 == 0) goto L191;
        r15 = (Modifier) Modifier.Companion;
    L191:
        if (r16 == 0) goto L193;
        r8 = true;
    L193:
        if (r19 == 0) goto L195;
        r11 = false;
    L195:
        if (r23 == 0) goto L197;
        r13 = TextStyle.Companion.getDefault();
    L197:
        if (r27 == 0) goto L199;
        r14 = KeyboardOptions.Companion.getDefault();
    L199:
        if (r12 == 0) goto L201;
        KeyboardActions r31 = KeyboardActions.Companion.getDefault();
    L202:
        if (r5 == 0) goto L204;
        boolean r34 = false;
    L206:
        if ((r56 & 512) == 0) goto L211;
        if (r34 == false) goto L209;
        int r35 = 1;
    L210:
        r7 = r7 & (-1879048193);
    L212:
        if (r2 == 0) goto L214;
        int r111 = 1;
    L215:
        if (r3 == 0) goto L217;
        VisualTransformation r112 = VisualTransformation.Companion.getNone();
    L218:
        KeyboardActions r310 = r31;
        if (r18 == 0) goto L224;
        ComposerKt.sourceInformationMarkerStart(r6, -1229772271, "CC(remember):BasicTextField.kt#9igjgp");
        Object r36 = r6.rememberedValue();
        if (r36 != Composer.Companion.getEmpty()) goto L223;
        r36 = new BasicTextFieldKt$$ExternalSyntheticLambda11();
        r6.updateRememberedValue(r36);
    L223:
        Function1<? super TextLayoutResult, Unit> r57 = (Function1) r36;
        ComposerKt.sourceInformationMarkerEnd(r6);
    L225:
        if (r22 == 0) goto L227;
        MutableInteractionSource r58 = null;
    L228:
        Function1<? super TextLayoutResult, Unit> r410 = r57;
        if (r26 == 0) goto L231;
        Brush r59 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
    L232:
        if (r28 == 0) goto L234;
        boolean r60 = r11;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r113 = ComposableSingletons$BasicTextFieldKt.INSTANCE.getLambda$486633673$foundation_release();
        boolean r114 = r60;
    L235:
        boolean r115 = r8;
        Function1<? super TextLayoutResult, Unit> r61 = r410;
    L236:
        r6.endDefaults();
        VisualTransformation r411 = r112;
        if (ComposerKt.isTraceInProgress() == false) goto L240;
        ComposerKt.traceEventStart(-971111025, r7, r29, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
    L240:
        Modifier r62 = r15;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r116 = r113;
        ImeOptions r117 = r14.toImeOptions$foundation_release(r34);
        boolean r63 = !r34;
        Brush r64 = r59;
        if (r34 == false) goto L243;
        int r118 = 1;
    L244:
        MutableInteractionSource r119 = r58;
        if (r34 == false) goto L247;
        int r65 = 1;
    L248:
        KeyboardOptions r120 = r14;
        ComposerKt.sourceInformationMarkerStart(r6, -1229761847, "CC(remember):BasicTextField.kt#9igjgp");
        if ((r7 & 14) != 4) goto L251;
        boolean r66 = true;
    L252:
        boolean r412 = r66;
        if ((r7 & 112) != 32) goto L255;
        r210 = true;
    L255:
        boolean r67 = r412 | r210;
        Object r68 = r6.rememberedValue();
        if (r67 == false) goto L258;
    L259:
        r68 = new BasicTextFieldKt$$ExternalSyntheticLambda13(r37, r38);
        r6.updateRememberedValue(r68);
    L260:
        ComposerKt.sourceInformationMarkerEnd(r6);
        int r69 = r29 << 9;
        int r0 = ((((((r7 >> 6) & 7168) | (r7 & 910)) | (r69 & 57344)) | (r69 & 458752)) | (r69 & 3670016)) | (r69 & 29360128);
        int r121 = (((r7 & 7168) | ((r7 >> 15) & 896)) | (57344 & r7)) | (r29 & 458752);
        Composer r122 = r6;
        TextStyle r70 = r13;
        boolean r211 = r34;
        Function1<? super TextLayoutResult, Unit> r71 = r61;
        CoreTextFieldKt.CoreTextField(r37, (Function1) r68, r62, r70, r411, r71, r119, r64, r63, r65, r118, r117, r310, r115, r114, r116, null, r122, r0, r121, 65536);
        if (ComposerKt.isTraceInProgress() == false) goto L263;
        ComposerKt.traceEventEnd();
    L263:
        final KeyboardActions r72 = r310;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r123 = r116;
        final int r124 = r35;
        final int r125 = r111;
        final boolean r73 = r211;
        final VisualTransformation r126 = r411;
        final Brush r127 = r64;
        final boolean r74 = r115;
        final KeyboardOptions r75 = r120;
        final Function1<? super TextLayoutResult, Unit> r128 = r71;
        final boolean r76 = r114;
        final MutableInteractionSource r129 = r119;
        final TextStyle r77 = r70;
        final Modifier r78 = r62;
    L265:
        ScopeUpdateScope r1 = r122.endRestartGroup();
        if (r1 == null) goto L269;
        r1.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda14(r37, r38, r78, r74, r76, r77, r75, r72, r73, r124, r125, r126, r128, r129, r127, r123, r54, r55, r56));
        return;
    L269:
        return;
    L258:
        if (r68 != Composer.Companion.getEmpty()) goto L260;
    L251:
        r66 = false;
        goto L252
    L247:
        r65 = r35;
        goto L248
    L243:
        r118 = r111;
        goto L244
    L234:
        r114 = r11;
        r113 = r52;
        goto L235
    L231:
        r59 = r51;
        goto L232
    L227:
        r58 = r50;
        goto L228
    L224:
        r57 = r49;
        goto L225
    L217:
        r112 = r48;
        goto L218
    L214:
        r111 = r47;
        goto L215
    L209:
        r35 = Integer.MAX_VALUE;
        goto L210
    L211:
        r35 = r46;
        goto L212
    L204:
        r34 = r45;
        goto L206
    L201:
        r31 = r9;
        goto L202
    L183:
        if (r6.getDefaultsInvalid() == true) goto L189;
        r6.skipToGroupEnd();
        if ((r56 & 512) == 0) goto L188;
        r7 = r7 & (-1879048193);
    L188:
        r34 = r45;
        r35 = r46;
        r111 = r47;
        r59 = r51;
        r7 = r7;
        r310 = r9;
        r13 = r13;
        r14 = r14;
        r112 = r48;
        r58 = r50;
        r115 = r8;
        r114 = r11;
        r61 = r49;
        r113 = r52;
        goto L236
    L264:
        r122 = r6;
        r122.skipToGroupEnd();
        r124 = r46;
        r126 = r48;
        r123 = r52;
        r74 = r8;
        r72 = r9;
        r76 = r11;
        r77 = r13;
        r75 = r14;
        r78 = r15;
        r73 = r45;
        r125 = r47;
        r128 = r49;
        r129 = r50;
        r127 = r51;
        goto L265
    L174:
        if ((74899 & r29) != 74898) goto L177;
        r30 = false;
        goto L179
    L166:
        if ((r55 & 196608) != 0) goto L171;
        if (r6.changedInstance(r52) == false) goto L170;
        r24 = 131072;
    L170:
        r110 = r110 | r24;
        goto L171
    L154:
        r110 = r25;
        if ((r55 & 24576) != 0) goto L162;
        if (r6.changed(r51) == true) goto L160;
        r20 = 8192;
    L160:
        r110 = r110 | r20;
        goto L162
    L143:
        int r212 = r21;
        if ((r55 & 3072) == 0) goto L146;
        r25 = r212;
        goto L151
    L146:
        if (r6.changed(r50) == true) goto L149;
        r17 = 1024;
    L149:
        r25 = r212 | r17;
        goto L151
    L133:
        if ((r55 & 384) == 0) goto L135;
        r21 = r4;
        goto L140
    L135:
        if (r6.changedInstance(r49) == false) goto L137;
        int r213 = 256;
    L138:
        r21 = r4 | r213;
        goto L140
    L137:
        r213 = 128;
        goto L138
    L122:
        if ((r55 & 48) != 0) goto L129;
        if (r6.changed(r48) == false) goto L126;
        int r214 = 32;
    L127:
        r33 = r33 | r214;
        goto L129
    L126:
        r214 = 16;
        goto L127
    L111:
        if ((r55 & 6) == 0) goto L113;
        r33 = r55;
        goto L118
    L113:
        if (r6.changed(r47) == false) goto L115;
        int r311 = 4;
    L116:
        r33 = r55 | r311;
        goto L118
    L115:
        r311 = 2;
        goto L116
    L90:
        if ((r54 & 100663296) != 0) goto L97;
        if (r6.changed(r45) == false) goto L94;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r7 = r7 | r312;
        goto L97
    L94:
        r312 = 33554432;
        goto L95
    L79:
        r9 = r44;
        if ((r54 & 12582912) != 0) goto L86;
        if (r6.changed(r9) == false) goto L84;
        int r313 = 8388608;
    L85:
        r7 = r7 | r313;
        goto L86
    L84:
        r313 = 4194304;
        goto L85
    L69:
        r14 = r43;
        if ((r54 & 1572864) != 0) goto L76;
        if (r6.changed(r14) == false) goto L74;
        int r215 = 1048576;
    L75:
        r7 = r7 | r215;
        goto L76
    L74:
        r215 = 524288;
        goto L75
    L59:
        r13 = r42;
        if ((r54 & 196608) != 0) goto L66;
        if (r6.changed(r13) == false) goto L64;
        int r216 = 131072;
    L65:
        r7 = r7 | r216;
        goto L66
    L64:
        r216 = 65536;
        goto L65
    L49:
        if ((r54 & 24576) != 0) goto L55;
        r11 = r41;
        if (r6.changed(r11) == false) goto L53;
        int r217 = 16384;
    L54:
        r7 = r7 | r217;
        goto L56
    L53:
        r217 = 8192;
        goto L54
    L38:
        if ((r54 & 3072) != 0) goto L44;
        r8 = r40;
        if (r6.changed(r8) == false) goto L42;
        int r130 = 2048;
    L43:
        r7 = r7 | r130;
        goto L45
    L42:
        r130 = 1024;
        goto L43
    L27:
        if ((r54 & 384) != 0) goto L33;
        r15 = r39;
        if (r6.changed(r15) == false) goto L31;
        int r131 = 256;
    L32:
        r7 = r7 | r131;
        goto L34
    L31:
        r131 = 128;
        goto L32
    L17:
        if ((r54 & 48) != 0) goto L23;
        if (r6.changedInstance(r38) == false) goto L21;
        int r132 = 32;
    L22:
        r7 = r7 | r132;
        goto L23
    L21:
        r132 = 16;
        goto L22
    L6:
        if ((r54 & 6) == 0) goto L8;
        r7 = r54;
        goto L14
    L8:
        if (r6.changed(r37) == false) goto L10;
        int r79 = 4;
    L11:
        r7 = r79 | r54;
        goto L14
    L10:
        r79 = 2;
        goto L11
    }

    private static final Unit BasicTextField$lambda$51$lambda$50(TextFieldValue r0, Function1 r1, TextFieldValue r2) {
        if (Intrinsics.areEqual(r0, r2) == true) goto L6;
        r1.invoke(r2);
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit BasicTextField$lambda$54$lambda$53(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(final String r36, final Function1 r37, Modifier r38, boolean r39, boolean r40, TextStyle r41, KeyboardOptions r42, KeyboardActions r43, boolean r44, int r45, VisualTransformation r46, Function1 r47, MutableInteractionSource r48, Brush r49, Function3 r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r4 = r51.startRestartGroup(74291967);
        ComposerKt.sourceInformation(r4, "C(BasicTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,keyboardOptions,keyboardActions,singleLine,maxLines,visualTransformation,onTextLayout,interactionSource,cursorBrush,decorationBox)933@48746L2,934@48800L39,939@49041L580:BasicTextField.kt#423gt5");
        if ((r54 & 1) == 0) goto L6;
        int r8 = r52 | 6;
        String r5 = r36;
    L14:
        if ((r54 & 2) == 0) goto L17;
        r8 = r8 | 48;
    L24:
        int r12 = r54 & 4;
        if (r12 == 0) goto L28;
        r8 = r8 | 384;
    L34:
        Modifier r15 = r38;
    L35:
        int r16 = r54 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r8 = r8 | 3072;
    L46:
        int r19 = r54 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L50;
        r8 = r8 | 24576;
    L57:
        int r23 = r54 & 32;
        if (r23 == 0) goto L60;
        r8 = r8 | 196608;
        TextStyle r10 = r41;
    L67:
        int r25 = r54 & 64;
        if (r25 == 0) goto L70;
        r8 = r8 | 1572864;
        KeyboardOptions r11 = r42;
    L77:
        int r13 = r54 & 128;
        if (r13 == 0) goto L80;
        r8 = r8 | 12582912;
        KeyboardActions r14 = r43;
    L87:
        int r3 = r54 & 256;
        if (r3 == 0) goto L91;
        r8 = r8 | 100663296;
    L97:
        int r0 = r54 & 512;
        if (r0 == 0) goto L101;
        r8 = r8 | 805306368;
    L108:
        int r1 = r54 & 1024;
        if (r1 == 0) goto L112;
        int r22 = r53 | 6;
    L119:
        int r2 = r54 & 2048;
        if (r2 == 0) goto L123;
        r22 = r22 | 48;
    L130:
        int r6 = r22;
        int r7 = r54 & 4096;
        if (r7 == 0) goto L133;
        int r9 = r6 | 384;
    L142:
        int r18 = r54 & 8192;
        if (r18 == 0) goto L145;
        int r21 = r9 | 3072;
    L153:
        int r24 = r54 & 16384;
        if (r24 == 0) goto L156;
        int r26 = r21 | 24576;
    L166:
        if ((r8 & 306783379) == 306783378) goto L168;
    L171:
        boolean r27 = true;
    L173:
        if (r4.shouldExecute(r27, r8 & 1) == false) goto L226;
        if (r12 == 0) goto L176;
        Modifier r28 = (Modifier) Modifier.Companion;
    L177:
        if (r16 == 0) goto L179;
        boolean r29 = true;
    L180:
        if (r19 == 0) goto L182;
        boolean r30 = false;
    L183:
        if (r23 == 0) goto L185;
        TextStyle r31 = TextStyle.Companion.getDefault();
    L186:
        if (r25 == 0) goto L188;
        KeyboardOptions r110 = KeyboardOptions.Companion.getDefault();
    L189:
        if (r13 == 0) goto L191;
        KeyboardActions r111 = KeyboardActions.Companion.getDefault();
    L192:
        if (r3 == 0) goto L194;
        boolean r112 = false;
    L195:
        if (r0 == 0) goto L197;
        int r113 = Integer.MAX_VALUE;
    L198:
        if (r1 == 0) goto L200;
        VisualTransformation r114 = VisualTransformation.Companion.getNone();
    L201:
        if (r2 == 0) goto L206;
        ComposerKt.sourceInformationMarkerStart(r4, -1619843519, "CC(remember):BasicTextField.kt#9igjgp");
        Object r32 = r4.rememberedValue();
        if (r32 != Composer.Companion.getEmpty()) goto L205;
        r32 = new BasicTextFieldKt$$ExternalSyntheticLambda15();
        r4.updateRememberedValue(r32);
    L205:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Function1 r115 = (Function1) r32;
    L207:
        if (r7 == 0) goto L212;
        ComposerKt.sourceInformationMarkerStart(r4, -1619841754, "CC(remember):BasicTextField.kt#9igjgp");
        Object r33 = r4.rememberedValue();
        if (r33 != Composer.Companion.getEmpty()) goto L211;
        r33 = InteractionSourceKt.MutableInteractionSource();
        r4.updateRememberedValue(r33);
    L211:
        ComposerKt.sourceInformationMarkerEnd(r4);
        MutableInteractionSource r116 = (MutableInteractionSource) r33;
        int r34 = r18;
    L213:
        if (r34 == 0) goto L215;
        Brush r117 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r35 = r24;
    L216:
        if (r35 == 0) goto L218;
        Function3 r118 = ComposableSingletons$BasicTextFieldKt.INSTANCE.getLambda$444370233$foundation_release();
    L220:
        if (ComposerKt.isTraceInProgress() == false) goto L222;
        ComposerKt.traceEventStart(74291967, r8, r26, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:938)");
    L222:
        int r55 = r26 << 3;
        boolean r56 = r30;
        BasicTextField(r5, r37, r28, r29, r56, r31, r110, r111, r112, r113, 1, r114, r115, r116, r117, r118, r4, r8 & 2147483646, (((((r55 & 112) | 6) | (r55 & 896)) | (r55 & 7168)) | (57344 & r55)) | (r55 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L225;
        ComposerKt.traceEventEnd();
    L225:
        final Modifier r57 = r28;
        final boolean r58 = r29;
        final boolean r59 = r56;
        final TextStyle r60 = r31;
        final KeyboardOptions r61 = r110;
        final KeyboardActions r62 = r111;
        final boolean r63 = r112;
        final int r119 = r113;
        final VisualTransformation r120 = r114;
        final Function1 r121 = r115;
        final MutableInteractionSource r122 = r116;
        final Brush r123 = r117;
        final Function3 r124 = r118;
    L227:
        ScopeUpdateScope r64 = r4.endRestartGroup();
        if (r64 == null) goto L231;
        r64.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda16(r36, r37, r57, r58, r59, r60, r61, r62, r63, r119, r120, r121, r122, r123, r124, r52, r53, r54));
        return;
    L231:
        return;
    L218:
        r118 = r50;
        goto L220
    L215:
        r117 = r49;
        r35 = r24;
        goto L216
    L212:
        r34 = r18;
        r116 = r48;
        goto L213
    L206:
        r115 = r47;
        goto L207
    L200:
        r114 = r46;
        goto L201
    L197:
        r113 = r45;
        goto L198
    L194:
        r112 = r44;
        goto L195
    L191:
        r111 = r14;
        goto L192
    L188:
        r110 = r11;
        goto L189
    L185:
        r31 = r10;
        goto L186
    L182:
        r30 = r40;
        goto L183
    L179:
        r29 = r39;
        goto L180
    L176:
        r28 = r15;
        goto L177
    L226:
        r4 = r4;
        r4.skipToGroupEnd();
        r58 = r39;
        r59 = r40;
        r63 = r44;
        r121 = r47;
        r122 = r48;
        r60 = r10;
        r61 = r11;
        r62 = r14;
        r57 = r15;
        r119 = r45;
        r120 = r46;
        r123 = r49;
        r124 = r50;
        goto L227
    L168:
        if ((r26 & 9363) != 9362) goto L171;
        r27 = false;
        goto L173
    L156:
        int r125 = r21;
        if ((r53 & 24576) != 0) goto L164;
        if (r4.changedInstance(r50) == true) goto L162;
        r20 = 8192;
    L162:
        r125 = r125 | r20;
    L164:
        r26 = r125;
        goto L166
    L145:
        int r210 = r9;
        if ((r53 & 3072) == 0) goto L148;
        r21 = r210;
        goto L153
    L148:
        if (r4.changed(r49) == true) goto L151;
        r17 = 1024;
    L151:
        r21 = r210 | r17;
        goto L153
    L133:
        int r211 = r6;
        if ((r53 & 384) != 0) goto L141;
        if (r4.changed(r48) == false) goto L138;
        int r212 = 256;
    L139:
        r211 = r211 | r212;
        goto L141
    L138:
        r212 = 128;
    L141:
        r9 = r211;
        goto L142
    L123:
        if ((r53 & 48) != 0) goto L130;
        if (r4.changedInstance(r47) == false) goto L127;
        int r213 = 32;
    L128:
        r22 = r22 | r213;
        goto L130
    L127:
        r213 = 16;
        goto L128
    L112:
        if ((r53 & 6) == 0) goto L114;
        r22 = r53;
        goto L119
    L114:
        if (r4.changed(r46) == false) goto L116;
        int r214 = 4;
    L117:
        r22 = r53 | r214;
        goto L119
    L116:
        r214 = 2;
        goto L117
    L101:
        if ((r52 & 805306368) != 0) goto L108;
        if (r4.changed(r45) == false) goto L105;
        int r310 = 536870912;
    L106:
        r8 = r8 | r310;
        goto L108
    L105:
        r310 = 268435456;
        goto L106
    L91:
        if ((r52 & 100663296) != 0) goto L97;
        if (r4.changed(r44) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r8 = r8 | r311;
        goto L97
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r43;
        if ((r52 & 12582912) != 0) goto L87;
        if (r4.changed(r14) == false) goto L85;
        int r215 = 8388608;
    L86:
        r8 = r8 | r215;
        goto L87
    L85:
        r215 = 4194304;
        goto L86
    L70:
        r11 = r42;
        if ((r52 & 1572864) != 0) goto L77;
        if (r4.changed(r11) == false) goto L75;
        int r216 = 1048576;
    L76:
        r8 = r8 | r216;
        goto L77
    L75:
        r216 = 524288;
        goto L76
    L60:
        r10 = r41;
        if ((r52 & 196608) != 0) goto L67;
        if (r4.changed(r10) == false) goto L65;
        int r217 = 131072;
    L66:
        r8 = r8 | r217;
        goto L67
    L65:
        r217 = 65536;
        goto L66
    L50:
        if ((r52 & 24576) != 0) goto L57;
        if (r4.changed(r40) == false) goto L54;
        int r218 = 16384;
    L55:
        r8 = r8 | r218;
        goto L57
    L54:
        r218 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L46;
        if (r4.changed(r39) == false) goto L43;
        int r126 = 2048;
    L44:
        r8 = r8 | r126;
        goto L46
    L43:
        r126 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L34;
        r15 = r38;
        if (r4.changed(r15) == false) goto L32;
        int r127 = 256;
    L33:
        r8 = r8 | r127;
        goto L35
    L32:
        r127 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L24;
        if (r4.changedInstance(r37) == false) goto L21;
        int r128 = 32;
    L22:
        r8 = r8 | r128;
        goto L24
    L21:
        r128 = 16;
        goto L22
    L6:
        if ((r52 & 6) != 0) goto L12;
        r5 = r36;
        if (r4.changed(r5) == false) goto L10;
        int r65 = 4;
    L11:
        r8 = r65 | r52;
        goto L14
    L10:
        r65 = 2;
        goto L11
    L12:
        r5 = r36;
        r8 = r52;
        goto L14
    }

    private static final Unit BasicTextField$lambda$58$lambda$57(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(final TextFieldValue r36, final Function1 r37, Modifier r38, boolean r39, boolean r40, TextStyle r41, KeyboardOptions r42, KeyboardActions r43, boolean r44, int r45, VisualTransformation r46, Function1 r47, MutableInteractionSource r48, Brush r49, Function3 r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r4 = r51.startRestartGroup(1742344466);
        ComposerKt.sourceInformation(r4, "C(BasicTextField)N(value,onValueChange,modifier,enabled,readOnly,textStyle,keyboardOptions,keyboardActions,singleLine,maxLines,visualTransformation,onTextLayout,interactionSource,cursorBrush,decorationBox)973@50273L2,974@50327L39,979@50568L580:BasicTextField.kt#423gt5");
        if ((r54 & 1) == 0) goto L6;
        int r8 = r52 | 6;
        TextFieldValue r5 = r36;
    L14:
        if ((r54 & 2) == 0) goto L17;
        r8 = r8 | 48;
    L24:
        int r12 = r54 & 4;
        if (r12 == 0) goto L28;
        r8 = r8 | 384;
    L34:
        Modifier r15 = r38;
    L35:
        int r16 = r54 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r8 = r8 | 3072;
    L46:
        int r19 = r54 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L50;
        r8 = r8 | 24576;
    L57:
        int r23 = r54 & 32;
        if (r23 == 0) goto L60;
        r8 = r8 | 196608;
        TextStyle r10 = r41;
    L67:
        int r25 = r54 & 64;
        if (r25 == 0) goto L70;
        r8 = r8 | 1572864;
        KeyboardOptions r11 = r42;
    L77:
        int r13 = r54 & 128;
        if (r13 == 0) goto L80;
        r8 = r8 | 12582912;
        KeyboardActions r14 = r43;
    L87:
        int r3 = r54 & 256;
        if (r3 == 0) goto L91;
        r8 = r8 | 100663296;
    L97:
        int r0 = r54 & 512;
        if (r0 == 0) goto L101;
        r8 = r8 | 805306368;
    L108:
        int r1 = r54 & 1024;
        if (r1 == 0) goto L112;
        int r22 = r53 | 6;
    L119:
        int r2 = r54 & 2048;
        if (r2 == 0) goto L123;
        r22 = r22 | 48;
    L130:
        int r6 = r22;
        int r7 = r54 & 4096;
        if (r7 == 0) goto L133;
        int r9 = r6 | 384;
    L142:
        int r18 = r54 & 8192;
        if (r18 == 0) goto L145;
        int r21 = r9 | 3072;
    L153:
        int r24 = r54 & 16384;
        if (r24 == 0) goto L156;
        int r26 = r21 | 24576;
    L166:
        if ((r8 & 306783379) == 306783378) goto L168;
    L171:
        boolean r27 = true;
    L173:
        if (r4.shouldExecute(r27, r8 & 1) == false) goto L226;
        if (r12 == 0) goto L176;
        Modifier r28 = (Modifier) Modifier.Companion;
    L177:
        if (r16 == 0) goto L179;
        boolean r29 = true;
    L180:
        if (r19 == 0) goto L182;
        boolean r30 = false;
    L183:
        if (r23 == 0) goto L185;
        TextStyle r31 = TextStyle.Companion.getDefault();
    L186:
        if (r25 == 0) goto L188;
        KeyboardOptions r110 = KeyboardOptions.Companion.getDefault();
    L189:
        if (r13 == 0) goto L191;
        KeyboardActions r111 = KeyboardActions.Companion.getDefault();
    L192:
        if (r3 == 0) goto L194;
        boolean r112 = false;
    L195:
        if (r0 == 0) goto L197;
        int r113 = Integer.MAX_VALUE;
    L198:
        if (r1 == 0) goto L200;
        VisualTransformation r114 = VisualTransformation.Companion.getNone();
    L201:
        if (r2 == 0) goto L206;
        ComposerKt.sourceInformationMarkerStart(r4, -644192876, "CC(remember):BasicTextField.kt#9igjgp");
        Object r32 = r4.rememberedValue();
        if (r32 != Composer.Companion.getEmpty()) goto L205;
        r32 = new BasicTextFieldKt$$ExternalSyntheticLambda20();
        r4.updateRememberedValue(r32);
    L205:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Function1 r115 = (Function1) r32;
    L207:
        if (r7 == 0) goto L212;
        ComposerKt.sourceInformationMarkerStart(r4, -644191111, "CC(remember):BasicTextField.kt#9igjgp");
        Object r33 = r4.rememberedValue();
        if (r33 != Composer.Companion.getEmpty()) goto L211;
        r33 = InteractionSourceKt.MutableInteractionSource();
        r4.updateRememberedValue(r33);
    L211:
        ComposerKt.sourceInformationMarkerEnd(r4);
        MutableInteractionSource r116 = (MutableInteractionSource) r33;
        int r34 = r18;
    L213:
        if (r34 == 0) goto L215;
        Brush r117 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r35 = r24;
    L216:
        if (r35 == 0) goto L218;
        Function3 r118 = ComposableSingletons$BasicTextFieldKt.INSTANCE.m1503getLambda$665310900$foundation_release();
    L220:
        if (ComposerKt.isTraceInProgress() == false) goto L222;
        ComposerKt.traceEventStart(1742344466, r8, r26, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:978)");
    L222:
        int r55 = r26 << 3;
        boolean r56 = r30;
        BasicTextField(r5, r37, r28, r29, r56, r31, r110, r111, r112, r113, 1, r114, r115, r116, r117, r118, r4, r8 & 2147483646, (((((r55 & 112) | 6) | (r55 & 896)) | (r55 & 7168)) | (57344 & r55)) | (r55 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L225;
        ComposerKt.traceEventEnd();
    L225:
        final Modifier r57 = r28;
        final boolean r58 = r29;
        final boolean r59 = r56;
        final TextStyle r60 = r31;
        final KeyboardOptions r61 = r110;
        final KeyboardActions r62 = r111;
        final boolean r63 = r112;
        final int r119 = r113;
        final VisualTransformation r120 = r114;
        final Function1 r121 = r115;
        final MutableInteractionSource r122 = r116;
        final Brush r123 = r117;
        final Function3 r124 = r118;
    L227:
        ScopeUpdateScope r64 = r4.endRestartGroup();
        if (r64 == null) goto L231;
        r64.updateScope(new BasicTextFieldKt$$ExternalSyntheticLambda1(r36, r37, r57, r58, r59, r60, r61, r62, r63, r119, r120, r121, r122, r123, r124, r52, r53, r54));
        return;
    L231:
        return;
    L218:
        r118 = r50;
        goto L220
    L215:
        r117 = r49;
        r35 = r24;
        goto L216
    L212:
        r34 = r18;
        r116 = r48;
        goto L213
    L206:
        r115 = r47;
        goto L207
    L200:
        r114 = r46;
        goto L201
    L197:
        r113 = r45;
        goto L198
    L194:
        r112 = r44;
        goto L195
    L191:
        r111 = r14;
        goto L192
    L188:
        r110 = r11;
        goto L189
    L185:
        r31 = r10;
        goto L186
    L182:
        r30 = r40;
        goto L183
    L179:
        r29 = r39;
        goto L180
    L176:
        r28 = r15;
        goto L177
    L226:
        r4 = r4;
        r4.skipToGroupEnd();
        r58 = r39;
        r59 = r40;
        r63 = r44;
        r121 = r47;
        r122 = r48;
        r60 = r10;
        r61 = r11;
        r62 = r14;
        r57 = r15;
        r119 = r45;
        r120 = r46;
        r123 = r49;
        r124 = r50;
        goto L227
    L168:
        if ((r26 & 9363) != 9362) goto L171;
        r27 = false;
        goto L173
    L156:
        int r125 = r21;
        if ((r53 & 24576) != 0) goto L164;
        if (r4.changedInstance(r50) == true) goto L162;
        r20 = 8192;
    L162:
        r125 = r125 | r20;
    L164:
        r26 = r125;
        goto L166
    L145:
        int r210 = r9;
        if ((r53 & 3072) == 0) goto L148;
        r21 = r210;
        goto L153
    L148:
        if (r4.changed(r49) == true) goto L151;
        r17 = 1024;
    L151:
        r21 = r210 | r17;
        goto L153
    L133:
        int r211 = r6;
        if ((r53 & 384) != 0) goto L141;
        if (r4.changed(r48) == false) goto L138;
        int r212 = 256;
    L139:
        r211 = r211 | r212;
        goto L141
    L138:
        r212 = 128;
    L141:
        r9 = r211;
        goto L142
    L123:
        if ((r53 & 48) != 0) goto L130;
        if (r4.changedInstance(r47) == false) goto L127;
        int r213 = 32;
    L128:
        r22 = r22 | r213;
        goto L130
    L127:
        r213 = 16;
        goto L128
    L112:
        if ((r53 & 6) == 0) goto L114;
        r22 = r53;
        goto L119
    L114:
        if (r4.changed(r46) == false) goto L116;
        int r214 = 4;
    L117:
        r22 = r53 | r214;
        goto L119
    L116:
        r214 = 2;
        goto L117
    L101:
        if ((r52 & 805306368) != 0) goto L108;
        if (r4.changed(r45) == false) goto L105;
        int r310 = 536870912;
    L106:
        r8 = r8 | r310;
        goto L108
    L105:
        r310 = 268435456;
        goto L106
    L91:
        if ((r52 & 100663296) != 0) goto L97;
        if (r4.changed(r44) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r8 = r8 | r311;
        goto L97
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r43;
        if ((r52 & 12582912) != 0) goto L87;
        if (r4.changed(r14) == false) goto L85;
        int r215 = 8388608;
    L86:
        r8 = r8 | r215;
        goto L87
    L85:
        r215 = 4194304;
        goto L86
    L70:
        r11 = r42;
        if ((r52 & 1572864) != 0) goto L77;
        if (r4.changed(r11) == false) goto L75;
        int r216 = 1048576;
    L76:
        r8 = r8 | r216;
        goto L77
    L75:
        r216 = 524288;
        goto L76
    L60:
        r10 = r41;
        if ((r52 & 196608) != 0) goto L67;
        if (r4.changed(r10) == false) goto L65;
        int r217 = 131072;
    L66:
        r8 = r8 | r217;
        goto L67
    L65:
        r217 = 65536;
        goto L66
    L50:
        if ((r52 & 24576) != 0) goto L57;
        if (r4.changed(r40) == false) goto L54;
        int r218 = 16384;
    L55:
        r8 = r8 | r218;
        goto L57
    L54:
        r218 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L46;
        if (r4.changed(r39) == false) goto L43;
        int r126 = 2048;
    L44:
        r8 = r8 | r126;
        goto L46
    L43:
        r126 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L34;
        r15 = r38;
        if (r4.changed(r15) == false) goto L32;
        int r127 = 256;
    L33:
        r8 = r8 | r127;
        goto L35
    L32:
        r127 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L24;
        if (r4.changedInstance(r37) == false) goto L21;
        int r128 = 32;
    L22:
        r8 = r8 | r128;
        goto L24
    L21:
        r128 = 16;
        goto L22
    L6:
        if ((r52 & 6) != 0) goto L12;
        r5 = r36;
        if (r4.changed(r5) == false) goto L10;
        int r65 = 4;
    L11:
        r8 = r65 | r52;
        goto L14
    L10:
        r65 = 2;
        goto L11
    L12:
        r5 = r36;
        r8 = r52;
        goto L14
    }

    private static final DisposableEffectResult BasicTextField$lambda$13$lambda$12(final TextFieldSelectionState r0, DisposableEffectScope r1) {
        return new BasicTextFieldKt$BasicTextField$lambda$13$lambda$12$$inlined$onDispose$1(r0);
    }

    private static final TextFieldHandleState TextFieldCursorHandle$lambda$20(State<TextFieldHandleState> r0) {
        return (TextFieldHandleState) r0.getValue();
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$26(State<TextFieldHandleState> r0) {
        return (TextFieldHandleState) r0.getValue();
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$31(State<TextFieldHandleState> r0) {
        return (TextFieldHandleState) r0.getValue();
    }

    private static final void BasicTextField$lambda$39(MutableState<TextFieldValue> r0, TextFieldValue r1) {
        r0.setValue(r1);
    }

    private static final void BasicTextField$lambda$44(MutableState<String> r0, String r1) {
        r0.setValue(r1);
    }
}
