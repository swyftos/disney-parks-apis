package androidx.compose.foundation.text;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.handwriting.StylusHandwritingKt;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifier;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNodeKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aú\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001323\b\u0002\u0010\u001d\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0002\u0010%\u001a0\u0010&\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0002\u0010*\u001a\u001c\u0010+\u001a\u00020\u0007*\u00020\u00072\u0006\u0010,\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002\u001a \u0010.\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0013H\u0000\u001a0\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u0002042\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00105\u001a\u000206H\u0002\u001a\u0010\u00107\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-H\u0002\u001a2\u00108\u001a\u00020\u0001*\u0002092\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\r2\u0006\u00105\u001a\u000206H\u0080@¢\u0006\u0002\u0010=\u001a\u001d\u0010>\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\u0006\u0010?\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010@\u001a\u0015\u0010A\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\u0010B\u001a \u0010C\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00105\u001a\u000206H\u0002\u001a\u001c\u0010D\u001a\u00020\u0007*\u00020\u00072\u0006\u0010E\u001a\u00020(2\u0006\u0010F\u001a\u00020GH\u0002¨\u0006H²\u0006\n\u0010I\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "", "maxLines", "", "minLines", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "innerTextField", "textScrollerPosition", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZIILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/runtime/Composer;III)V", "CoreTextFieldRootBox", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "content", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "previewKeyEventToDeselectOnBack", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "startInputSession", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "endInputSession", "bringSelectionEndIntoView", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "textLayoutResult", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SelectionToolbarAndHandles", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "notifyFocusedRect", "addContextMenuComponents", "textFieldSelectionManager", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "foundation_release", "writeable"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CoreTextFieldKt {
    /* JADX INFO: renamed from: $r8$lambda$5JrBRwvdqxfo-sCKcajKv-LJl08, reason: not valid java name */
    public static /* synthetic */ Unit m1508$r8$lambda$5JrBRwvdqxfosCKcajKvLJl08(TextFieldSelectionManager r0, boolean r1, int r2, Composer r3, int r4) {
        return SelectionToolbarAndHandles$lambda$49(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$Eyn9-N5TgBHZGDzWPQDVKsFnScc, reason: not valid java name */
    public static /* synthetic */ Unit m1509$r8$lambda$Eyn9N5TgBHZGDzWPQDVKsFnScc(LegacyTextFieldState r0, TextFieldValue r1, OffsetMapping r2, DrawScope r3) {
        return CoreTextField$lambda$26$lambda$25(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$H9swH29LX3IQEwDPn30W1OU0s5I(LegacyTextFieldState r0, boolean r1, WindowInfo r2, TextFieldSelectionManager r3, TextFieldValue r4, OffsetMapping r5, LayoutCoordinates r6) {
        return CoreTextField$lambda$30$lambda$29(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$J4F2eNwFfvQnblGwKJ9PekKT-UM, reason: not valid java name */
    public static /* synthetic */ Unit m1510$r8$lambda$J4F2eNwFfvQnblGwKJ9PekKTUM(TextFieldSelectionManager r0, int r1, Composer r2, int r3) {
        return TextFieldCursorHandle$lambda$55(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$L2PJ-XQ6HlCY7fzINSWcMntEpOk, reason: not valid java name */
    public static /* synthetic */ Unit m1511$r8$lambda$L2PJXQ6HlCY7fzINSWcMntEpOk(LegacyTextFieldState r0, FocusRequester r1, boolean r2, boolean r3, TextFieldSelectionManager r4, OffsetMapping r5, Offset r6) {
        return CoreTextField$lambda$22$lambda$21(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$QQwLh1-9aBX6gMZfx3GYQZGZttU, reason: not valid java name */
    public static /* synthetic */ Unit m1512$r8$lambda$QQwLh19aBX6gMZfx3GYQZGZttU(LegacyTextFieldState r0, boolean r1, boolean r2, TextInputService r3, TextFieldValue r4, ImeOptions r5, OffsetMapping r6, TextFieldSelectionManager r7, CoroutineScope r8, BringIntoViewRequester r9, FocusState r10) {
        return CoreTextField$lambda$15$lambda$14(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$aYjuUt0IYcgZeF90F37NtGF3fac(Modifier r0, TextFieldSelectionManager r1, Function2 r2, int r3, Composer r4, int r5) {
        return CoreTextFieldRootBox$lambda$43(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ TextFieldScrollerPosition $r8$lambda$eLkOTj12NCEvahNvRp484htzk90(Orientation r0) {
        return CoreTextField$lambda$6$lambda$5(r0);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$sdnqqgdAo5eJThazXUowd7FaQSs(LegacyTextFieldState r0, TextInputService r1, TextFieldValue r2, ImeOptions r3, DisposableEffectScope r4) {
        return CoreTextField$lambda$36$lambda$35(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$urPOCnFvO_5yz5H-ohbktNKKFAM, reason: not valid java name */
    public static /* synthetic */ Unit m1513$r8$lambda$urPOCnFvO_5yz5HohbktNKKFAM(TextFieldValue r0, Function1 r1, Modifier r2, TextStyle r3, VisualTransformation r4, Function1 r5, MutableInteractionSource r6, Brush r7, boolean r8, int r9, int r10, ImeOptions r11, KeyboardActions r12, boolean r13, boolean r14, Function3 r15, TextFieldScrollerPosition r16, int r17, int r18, int r19, Composer r20, int r21) {
        return CoreTextField$lambda$41(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public static /* synthetic */ Unit $r8$lambda$v7SAVIqwo9oxQgukNmLxaHBu71s(long r0, SemanticsPropertyReceiver r2) {
        return TextFieldCursorHandle$lambda$54$lambda$53(r0, r2);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$vDY4xYZgzSyNKIztvV8q3CxXnQE(TextFieldSelectionManager r0, DisposableEffectScope r1) {
        return CoreTextField$lambda$33$lambda$32(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$wEUrIkBq3BQbkSSPm0ELP_cLwS0(LegacyTextFieldState r0, long r1, DrawScope r3) {
        return CoreTextField$lambda$40$lambda$39(r0, r1, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$xAGtI3LnWCVLIdgTAcz39e4QVmU(LegacyTextFieldState r0, boolean r1) {
        return CoreTextField$lambda$19$lambda$18(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$y2PATwnnuoY-lRffOx0pNsqOdDY, reason: not valid java name */
    public static /* synthetic */ Unit m1514$r8$lambda$y2PATwnnuoYlRffOx0pNsqOdDY(boolean r0, LegacyPlatformTextInputServiceAdapter r1) {
        return CoreTextField$lambda$38$lambda$37(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$yKlEt9-8wIJk3dI1kksZR0L34s4, reason: not valid java name */
    public static /* synthetic */ Unit m1515$r8$lambda$yKlEt98wIJk3dI1kksZR0L34s4(TextLayoutResult r0) {
        return CoreTextField$lambda$1$lambda$0(r0);
    }

    private static final Unit CoreTextField$lambda$41(TextFieldValue r22, Function1 r23, Modifier r24, TextStyle r25, VisualTransformation r26, Function1 r27, MutableInteractionSource r28, Brush r29, boolean r30, int r31, int r32, ImeOptions r33, KeyboardActions r34, boolean r35, boolean r36, Function3 r37, TextFieldScrollerPosition r38, int r39, int r40, int r41, Composer r42, int r43) {
        CoreTextField(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r42, RecomposeScopeImplKt.updateChangedFlags(r39 | 1), RecomposeScopeImplKt.updateChangedFlags(r40), r41);
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextFieldRootBox$lambda$43(Modifier r0, TextFieldSelectionManager r1, Function2 r2, int r3, Composer r4, int r5) {
        CoreTextFieldRootBox(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SelectionToolbarAndHandles$lambda$49(TextFieldSelectionManager r0, boolean r1, int r2, Composer r3, int r4) {
        SelectionToolbarAndHandles(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TextFieldCursorHandle$lambda$55(TextFieldSelectionManager r0, int r1, Composer r2, int r3) {
        TextFieldCursorHandle(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$CoreTextField$lambda$16(State r0) {
        return CoreTextField$lambda$16(r0);
    }

    public static final /* synthetic */ void access$SelectionToolbarAndHandles(TextFieldSelectionManager r0, boolean r1, Composer r2, int r3) {
        SelectionToolbarAndHandles(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void access$endInputSession(LegacyTextFieldState r0) {
        endInputSession(r0);
    }

    public static final /* synthetic */ void access$notifyFocusedRect(LegacyTextFieldState r0, TextFieldValue r1, OffsetMapping r2) {
        notifyFocusedRect(r0, r1, r2);
    }

    public static final /* synthetic */ void access$startInputSession(TextInputService r0, LegacyTextFieldState r1, TextFieldValue r2, ImeOptions r3, OffsetMapping r4) {
        startInputSession(r0, r1, r2, r3, r4);
    }

    private static final Unit CoreTextField$lambda$1$lambda$0(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    public static final void CoreTextField(final TextFieldValue r49, final Function1<? super TextFieldValue, Unit> r50, Modifier r51, TextStyle r52, VisualTransformation r53, Function1<? super TextLayoutResult, Unit> r54, MutableInteractionSource r55, Brush r56, boolean r57, int r58, int r59, ImeOptions r60, KeyboardActions r61, boolean r62, boolean r63, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r64, TextFieldScrollerPosition r65, Composer r66, final int r67, final int r68, final int r69) {
        Composer r4 = r66.startRestartGroup(31062401);
        ComposerKt.sourceInformation(r4, "C(CoreTextField)N(value,onValueChange,modifier,textStyle,visualTransformation,onTextLayout,interactionSource,cursorBrush,softWrap,maxLines,minLines,imeOptions,keyboardActions,enabled,readOnly,decorationBox,textScrollerPosition)212@12013L29,213@12083L58,214@12187L72,219@12317L7,220@12378L7,221@12446L7,222@12511L7,223@12556L7,224@12625L7,245@13467L277,257@14049L21,259@14095L453,288@14948L26,291@15041L24,292@15099L37,294@15156L51,300@15445L7,302@15540L7,303@15597L7,319@16182L1514,354@17803L42,355@17871L971,355@17850L992,381@18912L28,382@19008L992,411@20291L577,429@20939L1606,482@23157L48,482@23131L74,484@23240L503,484@23211L532,516@24417L987,533@25467L7,535@25536L151,567@26896L5409,567@26843L5462:CoreTextField.kt#423gt5");
        if ((r69 & 1) == 0) goto L6;
        int r5 = r67 | 6;
    L14:
        if ((r69 & 2) == 0) goto L17;
        r5 = r5 | 48;
    L24:
        int r11 = r69 & 4;
        if (r11 == 0) goto L28;
        r5 = r5 | 384;
    L34:
        Modifier r14 = r51;
    L35:
        int r15 = r69 & 8;
        int r16 = 1024;
        if (r15 == 0) goto L39;
        r5 = r5 | 3072;
    L45:
        TextStyle r12 = r52;
    L46:
        int r18 = r69 & 16;
        if (r18 == 0) goto L50;
        r5 = r5 | 24576;
    L57:
        int r21 = r69 & 32;
        if (r21 == 0) goto L60;
        r5 = r5 | 196608;
        Function1<? super TextLayoutResult, Unit> r10 = r54;
    L67:
        int r24 = r69 & 64;
        if (r24 == 0) goto L70;
        r5 = r5 | 1572864;
        MutableInteractionSource r9 = r55;
    L77:
        int r13 = r69 & 128;
        if (r13 == 0) goto L80;
        r5 = r5 | 12582912;
        Brush r7 = r56;
    L87:
        int r0 = r69 & 256;
        if (r0 == 0) goto L91;
        r5 = r5 | 100663296;
    L98:
        int r1 = r69 & 512;
        if (r1 == 0) goto L102;
        r5 = r5 | 805306368;
    L109:
        int r2 = r69 & 1024;
        if (r2 == 0) goto L113;
        int r32 = r68 | 6;
    L121:
        if ((r68 & 48) != 0) goto L131;
        if ((r69 & 2048) != 0) goto L128;
        if (r4.changed(r60) == false) goto L128;
        int r33 = 32;
    L129:
        r32 = r32 | r33;
    L128:
        r33 = 16;
    L131:
        int r3 = r32;
        int r6 = r69 & 4096;
        if (r6 == 0) goto L135;
        int r8 = r3 | 384;
    L142:
        int r17 = r69 & 8192;
        if (r17 == 0) goto L145;
        int r19 = r8 | 3072;
    L152:
        int r20 = r69 & 16384;
        if (r20 == 0) goto L155;
        int r110 = r19 | 24576;
    L163:
        int r34 = r69 & 32768;
        if (r34 == 0) goto L167;
        r110 = r110 | 196608;
    L173:
        int r22 = r69 & 65536;
        if (r22 == 0) goto L177;
        r110 = r110 | 1572864;
    L184:
        if ((r5 & 306783379) == 306783378) goto L186;
    L189:
        boolean r23 = true;
    L191:
        if (r4.shouldExecute(r23, r5 & 1) == false) goto L503;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "197@11338L2");
        if ((r67 & 1) != 0) goto L195;
    L201:
        if (r11 == 0) goto L203;
        r14 = (Modifier) Modifier.Companion;
    L203:
        if (r15 == 0) goto L205;
        r12 = TextStyle.Companion.getDefault();
    L205:
        if (r18 == 0) goto L207;
        VisualTransformation r25 = VisualTransformation.Companion.getNone();
    L208:
        if (r21 == 0) goto L213;
        ComposerKt.sourceInformationMarkerStart(r4, -213793597, "CC(remember):CoreTextField.kt#9igjgp");
        Object r111 = r4.rememberedValue();
        if (r111 != Composer.Companion.getEmpty()) goto L212;
        r111 = new CoreTextFieldKt$$ExternalSyntheticLambda7();
        r4.updateRememberedValue(r111);
    L212:
        r10 = (Function1) r111;
        ComposerKt.sourceInformationMarkerEnd(r4);
    L213:
        if (r24 == 0) goto L215;
        r9 = null;
    L215:
        if (r13 == 0) goto L218;
        r7 = (Brush) new SolidColor(Color.Companion.getUnspecified-0d7_KjU(), null);
    L218:
        if (r0 == 0) goto L220;
        boolean r26 = true;
    L221:
        if (r1 == 0) goto L223;
        int r27 = Integer.MAX_VALUE;
    L224:
        if (r2 == 0) goto L226;
        int r112 = 1;
    L228:
        if ((r69 & 2048) == 0) goto L230;
        ImeOptions r113 = ImeOptions.Companion.getDefault();
        r110 = r110 & (-113);
    L231:
        if (r6 == 0) goto L233;
        KeyboardActions r114 = KeyboardActions.Companion.getDefault();
    L234:
        if (r17 == 0) goto L236;
        boolean r115 = true;
    L237:
        if (r20 == 0) goto L239;
        boolean r116 = false;
    L240:
        if (r34 == 0) goto L242;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r117 = ComposableSingletons$CoreTextFieldKt.INSTANCE.getLambda$559628295$foundation_release();
    L243:
        if (r22 == 0) goto L245;
        TextFieldScrollerPosition r28 = null;
    L246:
        boolean r35 = r115;
        boolean r118 = r116;
        int r29 = r110;
        final Function1<? super TextLayoutResult, Unit> r119 = r10;
        boolean r120 = r26;
        VisualTransformation r30 = r25;
        Modifier r31 = r14;
        ImeOptions r121 = r113;
        int r122 = r112;
        int r123 = r27;
        Brush r36 = r7;
        MutableInteractionSource r37 = r9;
    L247:
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L251;
        ComposerKt.traceEventStart(31062401, r5, r29, "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:211)");
    L251:
        ComposerKt.sourceInformationMarkerStart(r4, -213771970, "CC(remember):CoreTextField.kt#9igjgp");
        Object r38 = r4.rememberedValue();
        if (r38 != Composer.Companion.getEmpty()) goto L254;
        r38 = new FocusRequester();
        r4.updateRememberedValue(r38);
    L254:
        final FocusRequester r39 = (FocusRequester) r38;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -213769701, "CC(remember):CoreTextField.kt#9igjgp");
        Object r40 = r4.rememberedValue();
        int r210 = r5;
        if (r40 != Composer.Companion.getEmpty()) goto L257;
        r40 = LegacyPlatformTextInputServiceAdapter_androidKt.createLegacyPlatformTextInputServiceAdapter();
        r4.updateRememberedValue(r40);
    L257:
        final LegacyPlatformTextInputServiceAdapter r41 = (LegacyPlatformTextInputServiceAdapter) r40;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -213766359, "CC(remember):CoreTextField.kt#9igjgp");
        Object r42 = r4.rememberedValue();
        boolean r510 = r120;
        if (r42 != Composer.Companion.getEmpty()) goto L260;
        r42 = new TextInputService(r41);
        r4.updateRememberedValue(r42);
    L260:
        final TextInputService r43 = (TextInputService) r42;
        ComposerKt.sourceInformationMarkerEnd(r4);
        CompositionLocal r124 = CompositionLocalsKt.getLocalDensity();
        final TextStyle r511 = r12;
        final int r610 = r122;
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r125 = r4.consume(r124);
        ComposerKt.sourceInformationMarkerEnd(r4);
        final Density r126 = (Density) r125;
        CompositionLocal r127 = CompositionLocalsKt.getLocalFontFamilyResolver();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r128 = r4.consume(r127);
        ComposerKt.sourceInformationMarkerEnd(r4);
        FontFamily.Resolver r129 = (FontFamily.Resolver) r128;
        CompositionLocal r130 = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r131 = r4.consume(r130);
        ComposerKt.sourceInformationMarkerEnd(r4);
        long r211 = ((TextSelectionColors) r131).m2154getBackgroundColor0d7_KjU();
        CompositionLocal r132 = CompositionLocalsKt.getLocalFocusManager();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r133 = r4.consume(r132);
        ComposerKt.sourceInformationMarkerEnd(r4);
        FocusManager r134 = (FocusManager) r133;
        CompositionLocal r135 = CompositionLocalsKt.getLocalWindowInfo();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r136 = r4.consume(r135);
        ComposerKt.sourceInformationMarkerEnd(r4);
        WindowInfo r137 = (WindowInfo) r136;
        KeyboardActions r212 = r114;
        CompositionLocal r138 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r139 = r4.consume(r138);
        ComposerKt.sourceInformationMarkerEnd(r4);
        SoftwareKeyboardController r140 = (SoftwareKeyboardController) r139;
        if (r123 != 1) goto L266;
        if (r510 == true) goto L266;
        if (r121.getSingleLine() == false) goto L266;
        final Orientation r141 = Orientation.Horizontal;
    L267:
        Modifier r310 = r31;
        if (r28 != null) goto L277;
        r4.startReplaceGroup(-213743954);
        ComposerKt.sourceInformation(r4, "231@12956L70,231@12885L141");
        Object[] r44 = {r141};
        Saver<TextFieldScrollerPosition, Object> r45 = TextFieldScrollerPosition.Companion.getSaver();
        ComposerKt.sourceInformationMarkerStart(r4, -213741753, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r142 = r4.changed(r141.ordinal());
        Object r143 = r4.rememberedValue();
        if (r142 == true) goto L274;
        WindowInfo r311 = r137;
        if (r143 == Composer.Companion.getEmpty()) goto L275;
    L276:
        ComposerKt.sourceInformationMarkerEnd(r4);
        TextFieldScrollerPosition r46 = (TextFieldScrollerPosition) RememberSaveableKt.rememberSaveable(r44, r45, (Function0) r143, r4, 0);
        r4.endReplaceGroup();
    L279:
        if (r46.getOrientation() != r141) goto L281;
        ComposerKt.sourceInformationMarkerStart(r4, -213725194, "CC(remember):CoreTextField.kt#9igjgp");
        int r47 = r210 & 14;
        if (r47 != 4) goto L289;
        boolean r144 = true;
    L291:
        if ((r210 & 57344) != 16384) goto L293;
        boolean r145 = true;
    L294:
        boolean r146 = r144 | r145;
        Object r147 = r4.rememberedValue();
        if (r146 == false) goto L297;
    L300:
        TransformedText r148 = ValidatingOffsetMappingKt.filterWithValidation(r30, r49.getAnnotatedString());
        TextRange r149 = r49.getComposition-MzsxiRA();
        if (r149 == null) goto L306;
        TextFieldScrollerPosition r213 = r46;
        TransformedText r48 = TextFieldDelegate.Companion.m1614applyCompositionDecoration72CqOWE(r149.unbox-impl(), r148);
        if (r48 == null) goto L307;
        r147 = r48;
    L308:
        r4.updateRememberedValue(r147);
    L309:
        TransformedText r150 = (TransformedText) r147;
        ComposerKt.sourceInformationMarkerEnd(r4);
        AnnotatedString r70 = r150.getText();
        final OffsetMapping r151 = r150.getOffsetMapping();
        RecomposeScope r71 = ComposablesKt.getCurrentRecomposeScope(r4, 0);
        ComposerKt.sourceInformationMarkerStart(r4, -213704922, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r152 = r4.changed(r140);
        Object r153 = r4.rememberedValue();
        if (r152 == false) goto L312;
    L315:
        r153 = new LegacyTextFieldState(new TextDelegate(r70, r511, 0, 0, r510, 0, r126, r129, null, AnimationConstants.DefaultDurationMillis, null), r71, r140);
        r4.updateRememberedValue(r153);
    L316:
        LegacyTextFieldState r154 = (LegacyTextFieldState) r153;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r154.m1549updatefnh65Uc(r49.getAnnotatedString(), r70, r511, r510, r126, r129, r50, r212, r134, r211);
        r154.getProcessor().reset(r49, r154.getInputSession());
        ComposerKt.sourceInformationMarkerStart(r4, -213678053, "CC(remember):CoreTextField.kt#9igjgp");
        Object r72 = r4.rememberedValue();
        if (r72 != Composer.Companion.getEmpty()) goto L320;
        r72 = new UndoManager(0, 1, null);
        r4.updateRememberedValue(r72);
    L320:
        UndoManager r73 = (UndoManager) r72;
        ComposerKt.sourceInformationMarkerEnd(r4);
        UndoManager.snapshotIfNeeded$default(r73, r49, 0, 2, null);
        ComposerKt.sourceInformationMarkerStart(r4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r4, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r155 = r4.rememberedValue();
        if (r155 != Composer.Companion.getEmpty()) goto L323;
        r155 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r4);
        r4.updateRememberedValue(r155);
    L323:
        final CoroutineScope r156 = (CoroutineScope) r155;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -213673210, "CC(remember):CoreTextField.kt#9igjgp");
        Object r157 = r4.rememberedValue();
        MutableInteractionSource r312 = r37;
        if (r157 != Composer.Companion.getEmpty()) goto L326;
        r157 = BringIntoViewRequesterKt.BringIntoViewRequester();
        r4.updateRememberedValue(r157);
    L326:
        final BringIntoViewRequester r158 = (BringIntoViewRequester) r157;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -213671372, "CC(remember):CoreTextField.kt#9igjgp");
        Object r74 = r4.rememberedValue();
        if (r74 != Composer.Companion.getEmpty()) goto L329;
        r74 = new TextFieldSelectionManager(r73);
        r4.updateRememberedValue(r74);
    L329:
        TextFieldSelectionManager r75 = (TextFieldSelectionManager) r74;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r75.setOffsetMapping$foundation_release(r151);
        r75.setVisualTransformation$foundation_release(r30);
        r75.setOnValueChange$foundation_release(r154.getOnValueChange());
        r75.setState$foundation_release(r154);
        r75.setValue$foundation_release(r49);
        CompositionLocal r159 = CompositionLocalsKt.getLocalClipboard();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r160 = r4.consume(r159);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r75.setClipboard$foundation_release((Clipboard) r160);
        r75.setCoroutineScope$foundation_release(r156);
        CompositionLocal r161 = CompositionLocalsKt.getLocalTextToolbar();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r162 = r4.consume(r161);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r75.setTextToolbar((TextToolbar) r162);
        CompositionLocal r163 = CompositionLocalsKt.getLocalHapticFeedback();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r76 = r4.consume(r163);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r75.setHapticFeedBack((HapticFeedback) r76);
        r75.setFocusRequester(r39);
        r75.setEditable(!r118);
        final boolean r77 = r35;
        r75.setEnabled(r77);
        if (ComposeFoundationFlags.isSmartSelectionEnabled == false) goto L332;
        r4.startReplaceGroup(1966776937);
        ComposerKt.sourceInformation(r4, "310@15872L87");
        r75.setPlatformSelectionBehaviors$foundation_release(PlatformSelectionBehaviors_androidKt.rememberPlatformSelectionBehaviors(SelectedTextType.EditableText, r511.getLocaleList(), r4, 6));
        r4.endReplaceGroup();
    L333:
        Modifier r78 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r4, -213637077, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r164 = r4.changedInstance(r154);
        int r79 = r29 & 7168;
        int r313 = r29;
        if (r79 != 2048) goto L336;
        boolean r80 = true;
    L337:
        boolean r81 = r80 | r164;
        int r165 = r313 & 57344;
        if (r165 != 16384) goto L340;
        boolean r82 = true;
    L341:
        boolean r83 = (r81 | r82) | r4.changedInstance(r43);
        if (r47 != 4) goto L344;
        boolean r84 = true;
    L345:
        boolean r85 = r83 | r84;
        int r86 = (r313 & 112) ^ 48;
        if (r86 > 32) goto L348;
    L351:
        final LegacyTextFieldState r512 = r154;
        if ((r313 & 48) != 32) goto L354;
    L353:
        boolean r87 = true;
    L355:
        boolean r88 = ((((r85 | r87) | r4.changedInstance(r151)) | r4.changedInstance(r156)) | r4.changedInstance(r158)) | r4.changedInstance(r75);
        Object r89 = r4.rememberedValue();
        if (r88 == true) goto L361;
        final TextFieldSelectionManager r513 = r75;
        if (r89 == Composer.Companion.getEmpty()) goto L362;
        CoroutineScope r410 = r156;
        ImeOptions r166 = r121;
        boolean r411 = r118;
        final TextFieldSelectionManager r167 = r513;
        BringIntoViewRequester r168 = r158;
        final OffsetMapping r169 = r151;
    L363:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r90 = TextFieldGestureModifiersKt.textFieldFocusModifier(r78, r53, r39, r312, (Function1) r89);
        if (r53 == 0) goto L367;
        if (r411 == true) goto L367;
        boolean r91 = true;
    L368:
        State r92 = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(r91), r4, 0);
        Unit r93 = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, -213583572, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r94 = ((r4.changed(r92) | r4.changedInstance(r512)) | r4.changedInstance(r55)) | r4.changedInstance(r167);
        if (r86 > 32) goto L371;
    L374:
        boolean r514 = r94;
        if ((r313 & 48) != 32) goto L377;
    L376:
        boolean r95 = true;
    L378:
        boolean r96 = r514 | r95;
        CoreTextFieldKt$CoreTextField$2$1 r97 = r4.rememberedValue();
        if (r96 == false) goto L381;
    L384:
        LegacyTextFieldState r515 = r512;
        r97 = new CoreTextFieldKt$CoreTextField$2$1(r515, r92, r55, r167, r166, null);
        r4.updateRememberedValue(r97);
    L385:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.LaunchedEffect(r93, (Function2) r97, r4, 6);
        Modifier r98 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r4, -213551203, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r99 = r4.changedInstance(r512);
        Object r100 = r4.rememberedValue();
        if (r99 == false) goto L388;
    L389:
        r100 = new CoreTextFieldKt$$ExternalSyntheticLambda12(r512);
        r4.updateRememberedValue(r100);
    L390:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r101 = SelectionGesturesKt.updateSelectionTouchMode(r98, (Function1) r100);
        ComposerKt.sourceInformationMarkerStart(r4, -213547167, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r102 = r4.changedInstance(r512);
        if (r165 != 16384) goto L393;
        boolean r103 = true;
    L394:
        boolean r104 = r102 | r103;
        if (r79 != 2048) goto L397;
        boolean r105 = true;
    L398:
        boolean r106 = ((r104 | r105) | r4.changedInstance(r169)) | r4.changedInstance(r167);
        Object r107 = r4.rememberedValue();
        if (r106 == false) goto L401;
    L404:
        final OffsetMapping r516 = r169;
        final TextFieldSelectionManager r517 = r167;
        final LegacyTextFieldState r518 = r512;
        final boolean r519 = r411;
        r107 = new CoreTextFieldKt$$ExternalSyntheticLambda13(r518, r39, r519, r77, r517, r516);
        FocusRequester r108 = r39;
        boolean r170 = r77;
        r4.updateRememberedValue(r107);
    L405:
        ComposerKt.sourceInformationMarkerEnd(r4);
        FocusRequester r611 = r108;
        final ImeOptions r612 = r166;
        final boolean r520 = r170;
        Modifier r109 = PointerIconKt.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(r101, r312, r170, (Function1) r107), r167.getMouseSelectionObserver$foundation_release(), r167.getTouchSelectionObserver$foundation_release()), PointerIcon.Companion.getText(), false, 2, null);
        Modifier r171 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r4, -213506526, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r172 = r4.changedInstance(r512);
        if (r47 != 4) goto L408;
        boolean r173 = true;
    L409:
        boolean r174 = (r172 | r173) | r4.changedInstance(r169);
        Object r175 = r4.rememberedValue();
        if (r174 == false) goto L412;
    L415:
        final TextFieldValue r176 = r49;
        r175 = new CoreTextFieldKt$$ExternalSyntheticLambda14(r512, r176, r169);
        r4.updateRememberedValue(r175);
    L416:
        ComposerKt.sourceInformationMarkerEnd(r4);
        final Modifier r177 = DrawModifierKt.drawBehind(r171, (Function1) r175);
        Modifier r178 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r4, -213484761, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r179 = r4.changedInstance(r512);
        if (r79 != 2048) goto L419;
        boolean r180 = true;
    L420:
        final WindowInfo r181 = r311;
        boolean r182 = ((r180 | r179) | r4.changed(r181)) | r4.changedInstance(r167);
        if (r47 != 4) goto L423;
        boolean r183 = true;
    L424:
        boolean r184 = (r182 | r183) | r4.changedInstance(r169);
        Object r185 = r4.rememberedValue();
        if (r184 == false) goto L427;
    L430:
        final TextFieldValue r521 = r176;
        final OffsetMapping r522 = r169;
        final TextFieldSelectionManager r523 = r167;
        final LegacyTextFieldState r524 = r512;
        r185 = new CoreTextFieldKt$$ExternalSyntheticLambda15(r524, r520, r181, r523, r521, r522);
        WindowInfo r314 = r181;
        r4.updateRememberedValue(r185);
    L431:
        ComposerKt.sourceInformationMarkerEnd(r4);
        final Modifier r186 = OnGloballyPositionedModifierKt.onGloballyPositioned(r178, (Function1) r185);
        final VisualTransformation r187 = r30;
        Modifier r188 = new CoreTextFieldSemanticsModifier(r150, r49, r512, r411, r520, r187 instanceof PasswordVisualTransformation, r169, r167, r612, r611);
        if (r520 == false) goto L439;
        if (r411 == true) goto L439;
        if (r314.isWindowFocused() == false) goto L439;
        if (r512.hasHighlight() == true) goto L439;
        boolean r214 = true;
    L440:
        Brush r525 = r36;
        final OffsetMapping r526 = r169;
        final LegacyTextFieldState r527 = r512;
        Modifier r189 = TextFieldCursorKt.cursor(Modifier.Companion, r527, r49, r526, r525, r214);
        ComposerKt.sourceInformationMarkerStart(r4, -213415343, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r190 = r4.changedInstance(r167);
        Object r191 = r4.rememberedValue();
        if (r190 == true) goto L445;
        Modifier r613 = r189;
        if (r191 == Composer.Companion.getEmpty()) goto L446;
    L447:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r167, (Function1) r191, r4, 0);
        ComposerKt.sourceInformationMarkerStart(r4, -213412232, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r192 = r4.changedInstance(r527) | r4.changedInstance(r55);
        if (r47 != 4) goto L450;
        boolean r193 = true;
    L451:
        boolean r194 = r192 | r193;
        if (r86 <= 32) goto L456;
        if (r4.changed(r612) == false) goto L456;
    L457:
        boolean r195 = true;
    L459:
        boolean r196 = r194 | r195;
        Object r197 = r4.rememberedValue();
        if (r196 == false) goto L462;
    L463:
        r197 = new CoreTextFieldKt$$ExternalSyntheticLambda2(r527, r43, r49, r612);
        r4.updateRememberedValue(r197);
    L464:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r612, (Function1) r197, r4, (r313 >> 3) & 14);
        Modifier r198 = Modifier.Companion;
        Function1<TextFieldValue, Unit> r199 = r527.getOnValueChange();
        boolean r1100 = !r411;
        int r1101 = r123;
        if (r1101 != 1) goto L467;
        boolean r215 = true;
    L468:
        Modifier r200 = TextFieldKeyInputKt.m1629textFieldKeyInput2WJ9YEU(r198, r527, r167, r49, r199, r1100, r215, r526, r73, r612.getImeAction-eUduSuo());
        if (KeyboardType.equals-impl0(r612.getKeyboardType-PjHm6EE(), KeyboardType.Companion.getPassword-PjHm6EE()) == false) goto L471;
    L473:
        final boolean r201 = false;
    L474:
        Modifier r202 = Modifier.Companion;
        boolean r1102 = CoreTextField$lambda$16(r92);
        ComposerKt.sourceInformationMarkerStart(r4, -213374084, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r1103 = r4.changed(r201) | r4.changedInstance(r41);
        Object r1104 = r4.rememberedValue();
        if (r1103 == true) goto L479;
        int r315 = r1101;
        if (r1104 == Composer.Companion.getEmpty()) goto L480;
    L481:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r203 = StylusHandwritingKt.stylusHandwriting(r202, r1102, r201, (Function0) r1104);
        CompositionLocal r204 = AutofillHighlightKt.getLocalAutofillHighlightColor();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r205 = r4.consume(r204);
        ComposerKt.sourceInformationMarkerEnd(r4);
        final long r206 = ((Color) r205).unbox-impl();
        Modifier r1105 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r4, -213339112, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r207 = r4.changedInstance(r527) | r4.changed(r206);
        Object r1106 = r4.rememberedValue();
        if (r207 == false) goto L484;
    L485:
        r1106 = new CoreTextFieldKt$$ExternalSyntheticLambda8(r527, r206);
        r4.updateRememberedValue(r1106);
    L486:
        ComposerKt.sourceInformationMarkerEnd(r4);
        final TextFieldScrollerPosition r208 = r213;
        Modifier r209 = addContextMenuComponents(OnGloballyPositionedModifierKt.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(previewKeyEventToDeselectOnBack(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(LegacyAdaptingPlatformTextInputModifierNodeKt.legacyTextInputAdapter(r310.then(DrawModifierKt.drawBehind(r1105, (Function1) r1106)), r41, r527, r167).then(r203).then(r90), r527, r134), r527, r167).then(r200), r208, r312, r520).then(r109).then(r188), new CoreTextFieldKt$CoreTextField$decorationBoxModifier$1(r527)), r167, r410);
        if (r520 == true) goto L489;
    L495:
        final boolean r1107 = false;
    L496:
        if (r1107 == false) goto L498;
        Modifier r216 = TextFieldSelectionManager_androidKt.textFieldMagnifier(Modifier.Companion, r167);
    L499:
        final Modifier r1108 = r216;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r217 = r117;
        final int r218 = r315;
        final Modifier r219 = r613;
        final TextFieldSelectionManager r1109 = r167;
        final BringIntoViewRequester r1110 = r168;
        final boolean r1111 = r411;
        CoreTextFieldRootBox(r209, r1109, ComposableLambdaKt.rememberComposableLambda(-814563849, true, new AnonymousClass5(r217, r527, r511, r610, r218, r208, r49, r187, r219, r177, r186, r1108, r1110, r1109, r1107, r1111, r119, r526, r126), r4, 54), r4, 384);
        if (ComposerKt.isTraceInProgress() == false) goto L502;
        ComposerKt.traceEventEnd();
    L502:
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> r1112 = r217;
        final int r1113 = r610;
        Composer r412 = r4;
        final Function1<? super TextLayoutResult, Unit> r220 = r119;
        final ImeOptions r1114 = r612;
        final TextFieldScrollerPosition r1115 = r28;
        final MutableInteractionSource r221 = r312;
        final KeyboardActions r1116 = r212;
        final Brush r222 = r525;
        final boolean r1117 = r520;
        final Modifier r223 = r310;
        final int r1118 = r315;
        final boolean r224 = r510;
        final TextStyle r225 = r511;
        final boolean r1119 = r411;
        final VisualTransformation r226 = r187;
    L504:
        ScopeUpdateScope r227 = r412.endRestartGroup();
        if (r227 == null) goto L508;
        r227.updateScope(new CoreTextFieldKt$$ExternalSyntheticLambda9(r49, r50, r223, r225, r226, r220, r221, r222, r224, r1118, r1113, r1114, r1116, r1117, r1119, r1112, r1115, r67, r68, r69));
        return;
    L508:
        return;
    L498:
        r216 = Modifier.Companion;
        goto L499
    L489:
        if (r527.getHasFocus() == false) goto L495;
        if (r527.isInTouchMode() == false) goto L495;
        if (r314.isWindowFocused() == false) goto L495;
        r1107 = true;
        goto L496
    L484:
        if (r1106 != Composer.Companion.getEmpty()) goto L486;
    L480:
        r1104 = new CoreTextFieldKt$$ExternalSyntheticLambda3(r201, r41);
        r4.updateRememberedValue(r1104);
        goto L481
    L479:
        r315 = r1101;
        goto L480
    L471:
        if (KeyboardType.equals-impl0(r612.getKeyboardType-PjHm6EE(), KeyboardType.Companion.getNumberPassword-PjHm6EE()) == true) goto L473;
        r201 = true;
        goto L474
    L467:
        r215 = false;
        goto L468
    L462:
        if (r197 != Composer.Companion.getEmpty()) goto L464;
    L456:
        if ((r313 & 48) == 32) goto L457;
        r195 = false;
        goto L459
    L450:
        r193 = false;
    L446:
        r191 = new CoreTextFieldKt$$ExternalSyntheticLambda1(r167);
        r4.updateRememberedValue(r191);
        goto L447
    L445:
        r613 = r189;
    L439:
        r214 = false;
        goto L440
    L427:
        if (r185 == Composer.Companion.getEmpty()) goto L430;
        r314 = r181;
        goto L431
    L423:
        r183 = false;
        goto L424
    L419:
        r180 = false;
        goto L420
    L412:
        if (r175 == Composer.Companion.getEmpty()) goto L415;
        r176 = r49;
        goto L416
    L408:
        r173 = false;
        goto L409
    L401:
        if (r107 == Composer.Companion.getEmpty()) goto L404;
        r108 = r39;
        r170 = r77;
        goto L405
    L397:
        r105 = false;
        goto L398
    L393:
        r103 = false;
        goto L394
    L388:
        if (r100 != Composer.Companion.getEmpty()) goto L390;
    L381:
        if (r97 != Composer.Companion.getEmpty()) goto L385;
    L377:
        r95 = false;
        goto L378
    L371:
        if (r4.changed(r166) == false) goto L374;
        r514 = r94;
    L367:
        r91 = false;
    L362:
        final ImeOptions r528 = r121;
        final boolean r529 = r118;
        r89 = new CoreTextFieldKt$$ExternalSyntheticLambda11(r512, r77, r529, r43, r49, r528, r151, r513, r156, r158);
        r411 = r529;
        r166 = r528;
        r169 = r151;
        r410 = r156;
        r168 = r158;
        r167 = r513;
        r4.updateRememberedValue(r89);
        goto L363
    L361:
        r513 = r75;
        goto L362
    L354:
        r87 = false;
        goto L355
    L348:
        if (r4.changed(r121) == false) goto L351;
        r512 = r154;
        goto L353
    L344:
        r84 = false;
        goto L345
    L340:
        r82 = false;
        goto L341
    L336:
        r80 = false;
        goto L337
    L332:
        r4.startReplaceGroup(1966923009);
        r4.endReplaceGroup();
        goto L333
    L312:
        if (r153 != Composer.Companion.getEmpty()) goto L316;
    L307:
        r147 = r148;
        goto L308
    L306:
        r213 = r46;
        goto L307
    L297:
        if (r147 == Composer.Companion.getEmpty()) goto L300;
        r213 = r46;
        goto L309
    L293:
        r145 = false;
        goto L294
    L289:
        r144 = false;
        goto L291
    L281:
        if (r141 != Orientation.Vertical) goto L283;
        String r228 = "only single-line, non-wrap text fields can scroll horizontally";
    L285:
        throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(r228));
    L283:
        r228 = "single-line, non-wrap text fields can only scroll horizontally";
    L275:
        r143 = new CoreTextFieldKt$$ExternalSyntheticLambda10(r141);
        r4.updateRememberedValue(r143);
        goto L276
    L274:
        r311 = r137;
        goto L275
    L277:
        r311 = r137;
        r4.startReplaceGroup(-213745070);
        r4.endReplaceGroup();
        r46 = r28;
    L266:
        r141 = Orientation.Vertical;
        goto L267
    L245:
        r28 = r65;
        goto L246
    L242:
        r117 = r64;
        goto L243
    L239:
        r116 = r63;
        goto L240
    L236:
        r115 = r62;
        goto L237
    L233:
        r114 = r61;
        goto L234
    L230:
        r113 = r60;
        goto L231
    L226:
        r112 = r59;
        goto L228
    L223:
        r27 = r58;
        goto L224
    L220:
        r26 = r57;
        goto L221
    L207:
        r25 = r53;
        goto L208
    L195:
        if (r4.getDefaultsInvalid() == true) goto L201;
        r4.skipToGroupEnd();
        if ((r69 & 2048) == 0) goto L200;
        r110 = r110 & (-113);
    L200:
        MutableInteractionSource r229 = r9;
        r36 = r7;
        r37 = r229;
        r30 = r53;
        r123 = r58;
        r122 = r59;
        r114 = r61;
        r35 = r62;
        r118 = r63;
        r117 = r64;
        r28 = r65;
        r119 = r10;
        r31 = r14;
        r29 = r110;
        r120 = r57;
        r121 = r60;
        goto L247
    L503:
        r4.skipToGroupEnd();
        r1113 = r59;
        r1116 = r61;
        r1119 = r63;
        r1112 = r64;
        r1115 = r65;
        r412 = r4;
        r222 = r7;
        r221 = r9;
        r220 = r10;
        r225 = r12;
        r223 = r14;
        r226 = r53;
        r224 = r57;
        r1118 = r58;
        r1114 = r60;
        r1117 = r62;
        goto L504
    L186:
        if ((r110 & 599187) != 599186) goto L189;
        r23 = false;
        goto L191
    L177:
        if ((r68 & 1572864) != 0) goto L184;
        if (r4.changed(r65) == false) goto L181;
        int r230 = 1048576;
    L182:
        r110 = r110 | r230;
        goto L184
    L181:
        r230 = 524288;
        goto L182
    L167:
        if ((r68 & 196608) != 0) goto L173;
        if (r4.changedInstance(r64) == false) goto L171;
        int r231 = 131072;
    L172:
        r110 = r110 | r231;
        goto L173
    L171:
        r231 = 65536;
        goto L172
    L155:
        r110 = r19;
        if ((r68 & 24576) != 0) goto L163;
        if (r4.changed(r63) == false) goto L160;
        int r316 = 16384;
    L161:
        r110 = r110 | r316;
        goto L163
    L160:
        r316 = 8192;
        goto L161
    L145:
        int r1120 = r8;
        if ((r68 & 3072) == 0) goto L148;
        r19 = r1120;
        goto L152
    L148:
        if (r4.changed(r62) == false) goto L150;
        r16 = 2048;
    L150:
        r19 = r1120 | r16;
        goto L152
    L135:
        if ((r68 & 384) == 0) goto L137;
        r8 = r3;
        goto L142
    L137:
        if (r4.changed(r61) == false) goto L139;
        int r1121 = 256;
    L140:
        r8 = r3 | r1121;
        goto L142
    L139:
        r1121 = 128;
        goto L140
    L113:
        if ((r68 & 6) == 0) goto L115;
        r32 = r68;
        goto L121
    L115:
        if (r4.changed(r59) == false) goto L117;
        int r317 = 4;
    L118:
        r32 = r68 | r317;
        goto L121
    L117:
        r317 = 2;
        goto L118
    L102:
        if ((r67 & 805306368) != 0) goto L109;
        if (r4.changed(r58) == false) goto L106;
        int r318 = 536870912;
    L107:
        r5 = r5 | r318;
        goto L109
    L106:
        r318 = 268435456;
        goto L107
    L91:
        if ((r67 & 100663296) != 0) goto L98;
        if (r4.changed(r57) == false) goto L95;
        int r319 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r5 = r5 | r319;
        goto L98
    L95:
        r319 = 33554432;
        goto L96
    L80:
        r7 = r56;
        if ((r67 & 12582912) != 0) goto L87;
        if (r4.changed(r7) == false) goto L85;
        int r232 = 8388608;
    L86:
        r5 = r5 | r232;
        goto L87
    L85:
        r232 = 4194304;
        goto L86
    L70:
        r9 = r55;
        if ((r67 & 1572864) != 0) goto L77;
        if (r4.changed(r9) == false) goto L75;
        int r233 = 1048576;
    L76:
        r5 = r5 | r233;
        goto L77
    L75:
        r233 = 524288;
        goto L76
    L60:
        r10 = r54;
        if ((r67 & 196608) != 0) goto L67;
        if (r4.changedInstance(r10) == false) goto L65;
        int r234 = 131072;
    L66:
        r5 = r5 | r234;
        goto L67
    L65:
        r234 = 65536;
        goto L66
    L50:
        if ((r67 & 24576) != 0) goto L57;
        if (r4.changed(r53) == false) goto L54;
        int r235 = 16384;
    L55:
        r5 = r5 | r235;
        goto L57
    L54:
        r235 = 8192;
        goto L55
    L39:
        if ((r67 & 3072) != 0) goto L45;
        r12 = r52;
        if (r4.changed(r12) == false) goto L43;
        int r1122 = 2048;
    L44:
        r5 = r5 | r1122;
        goto L46
    L43:
        r1122 = 1024;
        goto L44
    L28:
        if ((r67 & 384) != 0) goto L34;
        r14 = r51;
        if (r4.changed(r14) == false) goto L32;
        int r1123 = 256;
    L33:
        r5 = r5 | r1123;
        goto L35
    L32:
        r1123 = 128;
        goto L33
    L17:
        if ((r67 & 48) != 0) goto L24;
        if (r4.changedInstance(r50) == false) goto L21;
        int r1124 = 32;
    L22:
        r5 = r5 | r1124;
        goto L24
    L21:
        r1124 = 16;
        goto L22
    L6:
        if ((r67 & 6) == 0) goto L8;
        r5 = r67;
        goto L14
    L8:
        if (r4.changed(r49) == false) goto L10;
        int r236 = 4;
    L11:
        r5 = r236 | r67;
        goto L14
    L10:
        r236 = 2;
        goto L11
    }

    private static final TextFieldScrollerPosition CoreTextField$lambda$6$lambda$5(Orientation r4) {
        return new TextFieldScrollerPosition(r4, 0.0f, 2, null);
    }

    private static final Unit CoreTextField$lambda$15$lambda$14(LegacyTextFieldState r7, boolean r8, boolean r9, TextInputService r10, TextFieldValue r11, ImeOptions r12, OffsetMapping r13, TextFieldSelectionManager r14, CoroutineScope r15, BringIntoViewRequester r16, FocusState r17) {
        if (r7.getHasFocus() == r17.isFocused()) goto L5;
        r7.setHasFocus(r17.isFocused());
        if (r7.getHasFocus() == false) goto L11;
        if (r8 == false) goto L11;
        if (r9 == true) goto L11;
        startInputSession(r10, r7, r11, r12, r13);
    L13:
        if (r17.isFocused() == false) goto L18;
        TextLayoutResultProxy r4 = r7.getLayoutResult();
        if (r4 == null) goto L18;
        BuildersKt.launch$default(r15, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(r16, r11, r7, r4, r13, null), 3, null);
    L18:
        if (r17.isFocused() == true) goto L21;
        TextFieldSelectionManager.m2131deselect_kEHs6E$foundation_release$default(r14, null, 1, null);
    L21:
        return Unit.INSTANCE;
    L11:
        endInputSession(r7);
        goto L13
    L5:
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextField$lambda$19$lambda$18(LegacyTextFieldState r0, boolean r1) {
        r0.setInTouchMode(r1);
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextField$lambda$22$lambda$21(LegacyTextFieldState r7, FocusRequester r8, boolean r9, boolean r10, TextFieldSelectionManager r11, OffsetMapping r12, Offset r13) {
        tapToFocus(r7, r8, !r9);
        if (r7.getHasFocus() == false) goto L14;
        if (r10 == false) goto L14;
        if (r7.getHandleState() == HandleState.Selection) goto L12;
        TextLayoutResultProxy r3 = r7.getLayoutResult();
        if (r3 == null) goto L14;
        TextFieldDelegate.Companion.m1617setCursorOffsetULxng0E$foundation_release(r13.unbox-impl(), r3, r7.getProcessor(), r12, r7.getOnValueChange());
        if (r7.getTextDelegate().getText().length() <= 0) goto L14;
        r7.setHandleState(HandleState.Cursor);
        goto L14
    L12:
        r11.m2135deselect_kEHs6E$foundation_release(r13);
    L14:
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextField$lambda$26$lambda$25(LegacyTextFieldState r14, TextFieldValue r15, OffsetMapping r16, DrawScope r17) {
        TextLayoutResultProxy r0 = r14.getLayoutResult();
        if (r0 == null) goto L6;
        Canvas r3 = r17.getDrawContext().getCanvas();
        TextFieldDelegate.Companion.m1615drawQ1vqE60$foundation_release(r3, r15, r14.m1544getSelectionPreviewHighlightRanged9O1mEE(), r14.m1541getDeletionPreviewHighlightRanged9O1mEE(), r16, r0.getValue(), r14.getHighlightPaint(), r14.m1543getSelectionBackgroundColor0d7_KjU());
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextField$lambda$30$lambda$29(LegacyTextFieldState r1, boolean r2, WindowInfo r3, TextFieldSelectionManager r4, TextFieldValue r5, OffsetMapping r6, LayoutCoordinates r7) {
        r1.setLayoutCoordinates(r7);
        TextLayoutResultProxy r0 = r1.getLayoutResult();
        if (r0 == null) goto L5;
        r0.setInnerTextFieldCoordinates(r7);
    L5:
        if (r2 == false) goto L26;
        if (r1.getHandleState() != HandleState.Selection) goto L16;
        if (r1.getShowFloatingToolbar() == true) goto L11;
    L13:
        r4.hideSelectionToolbar$foundation_release();
    L14:
        r1.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r4, true));
        r1.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r4, false));
        r1.setShowCursorHandle(TextRange.getCollapsed-impl(r5.getSelection-d9O1mEE()));
    L18:
        notifyFocusedRect(r1, r5, r6);
        TextLayoutResultProxy r8 = r1.getLayoutResult();
        if (r8 == null) goto L26;
        TextInputSession r9 = r1.getInputSession();
        if (r9 == null) goto L26;
        if (r1.getHasFocus() == false) goto L26;
        TextFieldDelegate.Companion.updateTextLayoutResult$foundation_release(r9, r5, r6, r8);
        goto L26
    L11:
        if (r3.isWindowFocused() == false) goto L13;
        r4.showSelectionToolbar$foundation_release();
        goto L14
    L16:
        if (r1.getHandleState() != HandleState.Cursor) goto L18;
        r1.setShowCursorHandle(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r4, true));
    L26:
        return Unit.INSTANCE;
    }

    private static final DisposableEffectResult CoreTextField$lambda$36$lambda$35(LegacyTextFieldState r7, TextInputService r8, TextFieldValue r9, ImeOptions r10, DisposableEffectScope r11) {
        if (r7.getHasFocus() == false) goto L6;
        r7.setInputSession(TextFieldDelegate.Companion.restartInput$foundation_release(r8, r9, r7.getProcessor(), r10, r7.getOnValueChange(), r7.getOnImeActionPerformed()));
    L6:
        return new CoreTextFieldKt$CoreTextField$lambda$36$lambda$35$$inlined$onDispose$1();
    }

    private static final Unit CoreTextField$lambda$38$lambda$37(boolean r0, LegacyPlatformTextInputServiceAdapter r1) {
        if (r0 == false) goto L5;
        r1.startStylusHandwriting();
    L5:
        return Unit.INSTANCE;
    }

    private static final Unit CoreTextField$lambda$40$lambda$39(LegacyTextFieldState r13, long r14, DrawScope r16) {
        if (r13.getAutofillHighlightOn() == false) goto L5;
    L6:
        DrawScope.drawRect-n-J9OG0$default(r16, r14, 0, 0, 0.0f, null, null, 0, 126, null);
    L8:
        return Unit.INSTANCE;
    L5:
        if (r13.getJustAutofilled() == false) goto L8;
        goto L6
    }

    private static final void CoreTextFieldRootBox(final Modifier r8, final TextFieldSelectionManager r9, final Function2<? super Composer, ? super Integer, Unit> r10, Composer r11, final int r12) {
        Composer r13 = r11.startRestartGroup(2036174316);
        ComposerKt.sourceInformation(r13, "C(CoreTextFieldRootBox)N(modifier,manager,content)682@32464L83:CoreTextField.kt#423gt5");
        if ((r12 & 6) == 0) goto L5;
        int r1 = r12;
    L11:
        if ((r12 & 48) != 0) goto L18;
        if (r13.changedInstance(r9) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r12 & 384) != 0) goto L25;
        if (r13.changedInstance(r10) == false) goto L22;
        int r3 = 256;
    L23:
        r1 = r1 | r3;
        goto L25
    L22:
        r3 = 128;
    L25:
        if ((r1 & 147) == 146) goto L27;
        boolean r4 = true;
    L29:
        if (r13.shouldExecute(r4, r1 & 1) == true) goto L31;
        r13.skipToGroupEnd();
    L49:
        ScopeUpdateScope r14 = r13.endRestartGroup();
        if (r14 == null) goto L53;
        r14.updateScope(new CoreTextFieldKt$$ExternalSyntheticLambda0(r8, r9, r10, r12));
        return;
    L53:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(2036174316, r1, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:681)");
    L33:
        ComposerKt.sourceInformationMarkerStart(r13, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r0 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r13, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r13, 0));
        CompositionLocalMap r6 = r13.getCurrentCompositionLocalMap();
        Modifier r7 = ComposedModifierKt.materializeModifier(r13, r8);
        Function0 r15 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L36;
        ComposablesKt.invalidApplier();
    L36:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L39;
        r13.createNode(r15);
    L40:
        Composer r16 = Updater.constructor-impl(r13);
        Updater.set-impl(r16, r0, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r16, r6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r16.getInserting() == false) goto L43;
    L44:
        r16.updateRememberedValue(Integer.valueOf(r5));
        r16.apply(Integer.valueOf(r5), r17);
    L45:
        Updater.set-impl(r16, r7, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r18 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, 1799443472, "C682@32512L33:CoreTextField.kt#423gt5");
        ContextMenu_androidKt.ContextMenuArea(r9, r10, r13, (r1 >> 3) & 126);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventEnd();
        goto L49
    L43:
        if (Intrinsics.areEqual(r16.rememberedValue(), Integer.valueOf(r5)) == true) goto L45;
    L39:
        r13.useNode();
        goto L40
    L27:
        r4 = false;
        goto L29
    L5:
        if (r13.changed(r8) == false) goto L7;
        int r19 = 4;
    L8:
        r1 = r19 | r12;
        goto L11
    L7:
        r19 = 2;
        goto L8
    }

    private static final Modifier previewKeyEventToDeselectOnBack(Modifier r1, final LegacyTextFieldState r2, final TextFieldSelectionManager r3) {
        return KeyInputModifierKt.onPreviewKeyEvent(r1, new AnonymousClass1(r2, r3));
    }

    public static final void tapToFocus(LegacyTextFieldState r1, FocusRequester r2, boolean r3) {
        if (r1.getHasFocus() == true) goto L6;
        FocusRequester.requestFocus-3ESFkO8$default(r2, 0, 1, null);
        return;
    L6:
        if (r3 == false) goto L11;
        SoftwareKeyboardController r4 = r1.getKeyboardController();
        if (r4 == null) goto L12;
        r4.show();
        return;
    L12:
        return;
    }

    private static final void startInputSession(TextInputService r7, LegacyTextFieldState r8, TextFieldValue r9, ImeOptions r10, OffsetMapping r11) {
        r8.setInputSession(TextFieldDelegate.Companion.onFocus$foundation_release(r7, r9, r8.getProcessor(), r10, r8.getOnValueChange(), r8.getOnImeActionPerformed()));
        notifyFocusedRect(r8, r9, r11);
    }

    private static final void endInputSession(LegacyTextFieldState r4) {
        TextInputSession r0 = r4.getInputSession();
        if (r0 == null) goto L5;
        TextFieldDelegate.Companion.onBlur$foundation_release(r0, r4.getProcessor(), r4.getOnValueChange());
    L5:
        r4.setInputSession(null);
    }

    public static final Object bringSelectionEndIntoView(BringIntoViewRequester r7, TextFieldValue r8, TextDelegate r9, TextLayoutResult r10, OffsetMapping r11, Continuation<? super Unit> r12) {
        int r13 = r11.originalToTransformed(TextRange.getMax-impl(r8.getSelection-d9O1mEE()));
        if (r13 >= r10.getLayoutInput().getText().length()) goto L5;
        Rect r14 = r10.getBoundingBox(r13);
    L8:
        Object r15 = r7.bringIntoView(r14, r12);
        if (r15 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L12;
        return r15;
    L12:
        return Unit.INSTANCE;
    L5:
        if (r13 == 0) goto L7;
        r14 = r10.getBoundingBox(r13 - 1);
        goto L8
    L7:
        r14 = new Rect(0.0f, 0.0f, 1.0f, (int) (TextFieldDelegateKt.computeSizeForDefaultText$default(r9.getStyle(), r9.getDensity(), r9.getFontFamilyResolver(), null, 0, 24, null) & 4294967295L));
        goto L8
    }

    private static final void SelectionToolbarAndHandles(final TextFieldSelectionManager r8, final boolean r9, Composer r10, final int r11) {
        Composer r12 = r10.startRestartGroup(626339208);
        ComposerKt.sourceInformation(r12, "C(SelectionToolbarAndHandles)N(manager,show):CoreTextField.kt#423gt5");
        if ((r11 & 6) == 0) goto L5;
        int r1 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r12.changed(r9) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r1 & 19) == 18) goto L20;
        boolean r3 = true;
    L22:
        if (r12.shouldExecute(r3, r1 & 1) == true) goto L24;
        r12.skipToGroupEnd();
    L76:
        ScopeUpdateScope r13 = r12.endRestartGroup();
        if (r13 == null) goto L80;
        r13.updateScope(new CoreTextFieldKt$$ExternalSyntheticLambda6(r8, r9, r11));
        return;
    L80:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(626339208, r1, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1034)");
    L26:
        if (r9 == false) goto L71;
        r12.startReplaceGroup(1529773841);
        ComposerKt.sourceInformation(r12, "");
        LegacyTextFieldState r4 = r8.getState$foundation_release();
        TextLayoutResult r5 = null;
        if (r4 == null) goto L39;
        TextLayoutResultProxy r6 = r4.getLayoutResult();
        if (r6 == null) goto L39;
        TextLayoutResult r7 = r6.getValue();
        if (r7 == null) goto L39;
        LegacyTextFieldState r14 = r8.getState$foundation_release();
        if (r14 == null) goto L36;
        boolean r15 = r14.isLayoutResultStale();
    L37:
        if (r15 == true) goto L39;
        r5 = r7;
        goto L39
    L36:
        r15 = true;
    L39:
        if (r5 != null) goto L42;
        r12.startReplaceGroup(1530097387);
    L41:
        r12.endReplaceGroup();
        r12.endReplaceGroup();
    L73:
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventEnd();
        goto L76
    L42:
        r12.startReplaceGroup(1530097388);
        ComposerKt.sourceInformation(r12, "");
        if (TextRange.getCollapsed-impl(r8.getValue$foundation_release().getSelection-d9O1mEE()) == true) goto L57;
        r12.startReplaceGroup(2109807302);
        ComposerKt.sourceInformation(r12, "");
        int r0 = r8.getOffsetMapping$foundation_release().originalToTransformed(TextRange.getStart-impl(r8.getValue$foundation_release().getSelection-d9O1mEE()));
        int r16 = r8.getOffsetMapping$foundation_release().originalToTransformed(TextRange.getEnd-impl(r8.getValue$foundation_release().getSelection-d9O1mEE()));
        ResolvedTextDirection r17 = r5.getBidiRunDirection(r0);
        ResolvedTextDirection r18 = r5.getBidiRunDirection(Math.max(r16 - 1, 0));
        LegacyTextFieldState r19 = r8.getState$foundation_release();
        if (r19 != null) goto L47;
    L49:
        r12.startReplaceGroup(2110490542);
        r12.endReplaceGroup();
    L50:
        LegacyTextFieldState r20 = r8.getState$foundation_release();
        if (r20 != null) goto L53;
    L55:
        r12.startReplaceGroup(2110838734);
        r12.endReplaceGroup();
    L56:
        r12.endReplaceGroup();
    L58:
        LegacyTextFieldState r21 = r8.getState$foundation_release();
        if (r21 == null) goto L41;
        if (r8.isTextChanged$foundation_release() == false) goto L64;
        r21.setShowFloatingToolbar(false);
    L64:
        if (r21.getHasFocus() == true) goto L66;
    L69:
        Unit r22 = Unit.INSTANCE;
        goto L41
    L66:
        if (r21.getShowFloatingToolbar() == false) goto L68;
        r8.showSelectionToolbar$foundation_release();
        goto L69
    L68:
        r8.hideSelectionToolbar$foundation_release();
        goto L69
    L53:
        if (r20.getShowSelectionHandleEnd() != true) goto L55;
        r12.startReplaceGroup(2110574459);
        ComposerKt.sourceInformation(r12, "1057@48111L219");
        TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, r18, r8, r12, ((r1 << 6) & 896) | 6);
        r12.endReplaceGroup();
        goto L56
    L47:
        if (r19.getShowSelectionHandleStart() != true) goto L49;
        r12.startReplaceGroup(2110225306);
        ComposerKt.sourceInformation(r12, "1050@47759L220");
        TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, r17, r8, r12, ((r1 << 6) & 896) | 6);
        r12.endReplaceGroup();
        goto L50
    L57:
        r12.startReplaceGroup(2110860558);
        r12.endReplaceGroup();
        goto L58
    L71:
        r12.startReplaceGroup(1989076778);
        r12.endReplaceGroup();
        r8.hideSelectionToolbar$foundation_release();
        goto L73
    L20:
        r3 = false;
        goto L22
    L5:
        if (r12.changedInstance(r8) == false) goto L7;
        int r23 = 4;
    L8:
        r1 = r23 | r11;
        goto L11
    L7:
        r23 = 2;
        goto L8
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionManager r10, Composer r11, final int r12) {
        Composer r5 = r11.startRestartGroup(-1436003720);
        ComposerKt.sourceInformation(r5, "C(TextFieldCursorHandle)N(manager):CoreTextField.kt#423gt5");
        if ((r12 & 6) == 0) goto L5;
        int r13 = r12;
    L11:
        if ((r13 & 3) == 2) goto L13;
        boolean r1 = true;
    L15:
        if (r5.shouldExecute(r1, r13 & 1) == true) goto L17;
        r5.skipToGroupEnd();
    L53:
        ScopeUpdateScope r14 = r5.endRestartGroup();
        if (r14 == null) goto L57;
        r14.updateScope(new CoreTextFieldKt$$ExternalSyntheticLambda5(r10, r12));
        return;
    L57:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-1436003720, r13, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1081)");
    L19:
        LegacyTextFieldState r15 = r10.getState$foundation_release();
        if (r15 != null) goto L22;
    L48:
        r5.startReplaceGroup(-2111021718);
        r5.endReplaceGroup();
    L50:
        if (ComposerKt.isTraceInProgress() == false) goto L53;
        ComposerKt.traceEventEnd();
        goto L53
    L22:
        if (r15.getShowCursorHandle() != true) goto L48;
        CharSequence r16 = r10.getTransformedText$foundation_release();
        if (r16 == null) goto L48;
        if (r16.length() <= 0) goto L48;
        r5.startReplaceGroup(-2112330600);
        ComposerKt.sourceInformation(r5, "1083@49274L50,1084@49387L7,1086@49447L12,1088@49532L645,1100@50209L385,1085@49404L1201");
        ComposerKt.sourceInformationMarkerStart(r5, -1315066198, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r17 = r5.changed(r10);
        Object r2 = r5.rememberedValue();
        if (r17 == false) goto L30;
    L31:
        r2 = r10.cursorDragObserver$foundation_release();
        r5.updateRememberedValue(r2);
    L32:
        final TextDragObserver r3 = (TextDragObserver) r2;
        ComposerKt.sourceInformationMarkerEnd(r5);
        CompositionLocal r18 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r19 = r5.consume(r18);
        ComposerKt.sourceInformationMarkerEnd(r5);
        final long r6 = r10.m2137getCursorPositiontuRUvjQ$foundation_release((Density) r19);
        ComposerKt.sourceInformationMarkerStart(r5, -1315060700, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r110 = r5.changed(r6);
        OffsetProvider r4 = r5.rememberedValue();
        if (r110 == false) goto L35;
    L36:
        r4 = new CoreTextFieldKt$TextFieldCursorHandle$1$1(r6);
        r5.updateRememberedValue(r4);
    L37:
        OffsetProvider r7 = (OffsetProvider) r4;
        ComposerKt.sourceInformationMarkerEnd(r5);
        Modifier r111 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r5, -1315057347, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r8 = r5.changedInstance(r3) | r5.changedInstance(r10);
        PointerInputEventHandler r9 = r5.rememberedValue();
        if (r8 == false) goto L40;
    L41:
        r9 = new CoreTextFieldKt$TextFieldCursorHandle$2$1(r3, r10);
        r5.updateRememberedValue(r9);
    L42:
        ComposerKt.sourceInformationMarkerEnd(r5);
        Modifier r112 = SuspendingPointerInputFilterKt.pointerInput(r111, r3, (PointerInputEventHandler) r9);
        ComposerKt.sourceInformationMarkerStart(r5, -1315035943, "CC(remember):CoreTextField.kt#9igjgp");
        boolean r0 = r5.changed(r6);
        Object r20 = r5.rememberedValue();
        if (r0 == false) goto L45;
    L46:
        r20 = new CoreTextFieldKt$$ExternalSyntheticLambda4(r6);
        r5.updateRememberedValue(r20);
    L47:
        ComposerKt.sourceInformationMarkerEnd(r5);
        AndroidCursorHandle_androidKt.m1456CursorHandleUSBMPiE(r7, SemanticsModifierKt.semantics$default(r112, false, (Function1) r20, 1, null), 0, r5, 0, 4);
        r5.endReplaceGroup();
        goto L50
    L45:
        if (r20 != Composer.Companion.getEmpty()) goto L47;
    L40:
        if (r9 != Composer.Companion.getEmpty()) goto L42;
    L35:
        if (r4 != Composer.Companion.getEmpty()) goto L37;
    L30:
        if (r2 != Composer.Companion.getEmpty()) goto L32;
    L13:
        r1 = false;
        goto L15
    L5:
        if (r5.changedInstance(r10) == false) goto L7;
        int r113 = 4;
    L8:
        r13 = r113 | r12;
        goto L11
    L7:
        r113 = 2;
        goto L8
    }

    private static final Unit TextFieldCursorHandle$lambda$54$lambda$53(long r8, SemanticsPropertyReceiver r10) {
        r10.set(SelectionHandlesKt.getSelectionHandleInfoKey(), new SelectionHandleInfo(Handle.Cursor, r8, SelectionHandleAnchor.Middle, true, null));
        return Unit.INSTANCE;
    }

    private static final void notifyFocusedRect(LegacyTextFieldState r13, TextFieldValue r14, OffsetMapping r15) {
        Snapshot.Companion r1 = Snapshot.Companion;
        Snapshot r2 = r1.getCurrentThreadSnapshot();
        if (r2 == null) goto L5;
        Function1 r0 = r2.getReadObserver();
    L6:
        Function1 r3 = r0;
        Snapshot r4 = r1.makeCurrentNonObservable(r2);
        TextLayoutResultProxy r5 = r13.getLayoutResult();     // Catch: Throwable -> L22
        if (r5 != null) goto L11;
        r1.restoreNonObservable(r2, r4, r3);
        return;
    L11:
        TextInputSession r10 = r13.getInputSession();     // Catch: Throwable -> L22
        if (r10 != null) goto L15;
        r1.restoreNonObservable(r2, r4, r3);
        return;
    L15:
        LayoutCoordinates r9 = r13.getLayoutCoordinates();     // Catch: Throwable -> L22
        if (r9 != null) goto L19;
        r1.restoreNonObservable(r2, r4, r3);
        return;
    L19:
        TextFieldDelegate.Companion.notifyFocusedRect$foundation_release(r14, r13.getTextDelegate(), r5.getValue(), r9, r10, r13.getHasFocus(), r15);     // Catch: Throwable -> L22
        Unit r16 = Unit.INSTANCE;     // Catch: Throwable -> L22
        r1.restoreNonObservable(r2, r4, r3);
        return;
    L22:
        th = move-exception;
        r1.restoreNonObservable(r2, r4, r3);
        throw th;
    L5:
        r0 = null;
        goto L6
    }

    private static final Modifier addContextMenuComponents(Modifier r1, TextFieldSelectionManager r2, CoroutineScope r3) {
        if (ComposeFoundationFlags.isNewContextMenuEnabled == true) goto L5;
        return r1;
    L5:
        return TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents(r1, r2, r3);
    }

    private static final boolean CoreTextField$lambda$16(State<Boolean> r0) {
        return ((Boolean) r0.getValue()).booleanValue();
    }

    private static final DisposableEffectResult CoreTextField$lambda$33$lambda$32(final TextFieldSelectionManager r0, DisposableEffectScope r1) {
        return new CoreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1(r0);
    }
}
