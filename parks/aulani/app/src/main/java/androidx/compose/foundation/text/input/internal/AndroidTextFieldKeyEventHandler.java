package androidx.compose.foundation.text.input.internal;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.core.view.InputDeviceCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J]\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/input/internal/AndroidTextFieldKeyEventHandler;", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "<init>", "()V", "onPreKeyEvent", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "onPreKeyEvent-MyFupTE", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "onKeyEvent", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "clipboardKeyCommandsHandler", "Landroidx/compose/foundation/text/input/internal/ClipboardKeyCommandsHandler;", "editable", "singleLine", "onSubmit", "Lkotlin/Function0;", "onKeyEvent-8zsqlwg", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/SoftwareKeyboardController;ZZLkotlin/jvm/functions/Function0;)Z", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidTextFieldKeyEventHandler extends TextFieldKeyEventHandler {
    public static final int $stable = 8;

    static {
    }

    public AndroidTextFieldKeyEventHandler() {
    }

    @Override // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    /* JADX INFO: renamed from: onPreKeyEvent-MyFupTE, reason: not valid java name */
    public boolean mo1753onPreKeyEventMyFupTE(KeyEvent r2, TransformedTextFieldState r3, TextFieldSelectionState r4, FocusManager r5, SoftwareKeyboardController r6) {
        boolean r1 = super.mo1753onPreKeyEventMyFupTE(r2, r3, r4, r5, r6);
        if (ComposeFoundationFlags.isTextFieldDpadNavigationEnabled == false) goto L6;
        return r1;
    L6:
        if (r1 == false) goto L8;
        return true;
    L8:
        InputDevice r7 = r2.getDevice();
        if (r7 != null) goto L12;
        return false;
    L12:
        if (r7.supportsSource(InputDeviceCompat.SOURCE_DPAD) == true) goto L15;
        return false;
    L15:
        if (r7.isVirtual() == false) goto L18;
        return false;
    L18:
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r2), KeyEventType.Companion.getKeyDown-CS__XNY()) == true) goto L21;
        return false;
    L21:
        if (r2.getSource() != 257) goto L24;
        return false;
    L24:
        if (TextFieldKeyEventHandler_androidKt.m1858access$isKeyCodeYhN2O0w(r2, 19) == false) goto L28;
        return r5.moveFocus-3ESFkO8(FocusDirection.Companion.getUp-dhqQ-8s());
    L28:
        if (TextFieldKeyEventHandler_androidKt.m1858access$isKeyCodeYhN2O0w(r2, 20) == false) goto L32;
        return r5.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
    L32:
        if (TextFieldKeyEventHandler_androidKt.m1858access$isKeyCodeYhN2O0w(r2, 21) == false) goto L36;
        return r5.moveFocus-3ESFkO8(FocusDirection.Companion.getLeft-dhqQ-8s());
    L36:
        if (TextFieldKeyEventHandler_androidKt.m1858access$isKeyCodeYhN2O0w(r2, 22) == false) goto L40;
        return r5.moveFocus-3ESFkO8(FocusDirection.Companion.getRight-dhqQ-8s());
    L40:
        if (TextFieldKeyEventHandler_androidKt.m1858access$isKeyCodeYhN2O0w(r2, 23) == false) goto L43;
        r6.show();
        return true;
    L43:
        return false;
    }

    @Override // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    /* JADX INFO: renamed from: onKeyEvent-8zsqlwg, reason: not valid java name */
    public boolean mo1752onKeyEvent8zsqlwg(KeyEvent r3, TransformedTextFieldState r4, TextLayoutState r5, TextFieldSelectionState r6, Function1<? super KeyCommand, ? extends Unit> r7, SoftwareKeyboardController r8, boolean r9, boolean r10, Function0<Boolean> r11) {
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r3), KeyEventType.Companion.getKeyDown-CS__XNY()) == false) goto L10;
        if (r3.isFromSource(InputDeviceCompat.SOURCE_KEYBOARD) == false) goto L10;
        if (TextFieldKeyEventHandler_androidKt.m1859isFromSoftKeyboardZmokQxo(r3) == true) goto L10;
        r6.setInTouchMode(false);
    L10:
        return super.mo1752onKeyEvent8zsqlwg(r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }
}
