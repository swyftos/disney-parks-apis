package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarHandler;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"androidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1", "Landroidx/compose/foundation/text/input/internal/selection/TextToolbarHandler;", "showTextToolbar", "", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "rect", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hideTextToolbar", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1 implements TextToolbarHandler {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ TextToolbar $currentTextToolbar;

    BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1(TextToolbar r1, CoroutineScope r2) {
        this.$currentTextToolbar = r1;
        this.$coroutineScope = r2;
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextToolbarHandler
    public Object showTextToolbar(final TextFieldSelectionState r8, Rect r9, Continuation<? super Unit> r10) {
        if ((r10 instanceof BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$1) == false) goto L7;
        BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$1 r0 = (BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$1) r10;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r8 = (TextFieldSelectionState) r0.L$3;
        final CoroutineScope r7 = (CoroutineScope) r0.L$2;
        TextToolbar r12 = (TextToolbar) r0.L$1;
        Rect r3 = (Rect) r0.L$0;
        ResultKt.throwOnFailure(r11);
        Rect r4 = r3;
        TextToolbar r5 = r12;
    L18:
        boolean r13 = r8.canCopy();
        final TextToolbarState r14 = TextToolbarState.None;
        Function0<Unit> r6 = null;
        if (r13 == true) goto L21;
        Function0<Unit> r15 = null;
    L22:
        boolean r16 = r8.canPaste();
        final TextToolbarState r17 = TextToolbarState.None;
        if (r16 == true) goto L25;
        Function0<Unit> r18 = null;
    L26:
        boolean r19 = r8.canCut();
        final TextToolbarState r20 = TextToolbarState.None;
        if (r19 == true) goto L29;
        Function0<Unit> r21 = null;
    L30:
        boolean r22 = r8.canSelectAll();
        final TextToolbarState r110 = TextToolbarState.Selection;
        if (r22 == true) goto L33;
        Function0<Unit> r23 = null;
    L34:
        boolean r24 = r8.canAutofill();
        final TextToolbarState r111 = TextToolbarState.None;
        if (r24 == false) goto L38;
        r6 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$5$$inlined$menuItem$5(r8, r111, r8);
    L38:
        r5.showMenu(r4, r15, r18, r21, r23, r6);
        return Unit.INSTANCE;
    L33:
        r23 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$5$$inlined$menuItem$4(r8, r110, r8);
        goto L34
    L29:
        r21 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$5$$inlined$menuItem$3(r8, r20, r7, r8);
        goto L30
    L25:
        r18 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$5$$inlined$menuItem$2(r8, r17, r7, r8);
        goto L26
    L21:
        r15 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$5$$inlined$menuItem$1(r8, r14, r7, r8);
        goto L22
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r11);
        TextToolbar r112 = this.$currentTextToolbar;
        r7 = this.$coroutineScope;
        r0.L$0 = r9;
        r0.L$1 = r112;
        r0.L$2 = r7;
        r0.L$3 = r8;
        r0.label = 1;
        if (r8.updateClipboardEntry(r0) != r1) goto L17;
        return r1;
    L17:
        r4 = r9;
        r5 = r112;
    L7:
        r0 = new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$1(this, r10);
        goto L8
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextToolbarHandler
    public void hideTextToolbar() {
        if (this.$currentTextToolbar.getStatus() != TextToolbarStatus.Shown) goto L6;
        this.$currentTextToolbar.hide();
        return;
    }
}
