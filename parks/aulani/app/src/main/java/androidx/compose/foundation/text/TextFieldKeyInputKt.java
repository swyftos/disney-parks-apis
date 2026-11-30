package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldKeyInput.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"textFieldKeyInput", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "", "editable", "", "singleLine", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "textFieldKeyInput-2WJ9YEU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/UndoManager;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldKeyInputKt {
    /* JADX INFO: renamed from: $r8$lambda$wgw-d-bn630zj2s0eON0RY6CQKc, reason: not valid java name */
    public static /* synthetic */ Unit m1628$r8$lambda$wgwdbn630zj2s0eON0RY6CQKc(TextFieldValue r0) {
        return textFieldKeyInput_2WJ9YEU$lambda$0(r0);
    }

    /* JADX INFO: renamed from: textFieldKeyInput-2WJ9YEU$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1630textFieldKeyInput2WJ9YEU$default(Modifier r10, LegacyTextFieldState r11, TextFieldSelectionManager r12, TextFieldValue r13, Function1 r14, boolean r15, boolean r16, OffsetMapping r17, UndoManager r18, int r19, int r20, Object r21) {
        if ((r20 & 8) == 0) goto L6;
        r14 = new TextFieldKeyInputKt$$ExternalSyntheticLambda0();
    L6:
        return m1629textFieldKeyInput2WJ9YEU(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    private static final Unit textFieldKeyInput_2WJ9YEU$lambda$0(TextFieldValue r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: textFieldKeyInput-2WJ9YEU, reason: not valid java name */
    public static final Modifier m1629textFieldKeyInput2WJ9YEU(Modifier r10, final LegacyTextFieldState r11, final TextFieldSelectionManager r12, final TextFieldValue r13, final Function1<? super TextFieldValue, Unit> r14, final boolean r15, final boolean r16, final OffsetMapping r17, final UndoManager r18, final int r19) {
        return ComposedModifierKt.composed$default(r10, null, new TextFieldKeyInputKt$textFieldKeyInput$2(r11, r12, r13, r15, r16, r17, r18, r14, r19), 1, null);
    }
}
