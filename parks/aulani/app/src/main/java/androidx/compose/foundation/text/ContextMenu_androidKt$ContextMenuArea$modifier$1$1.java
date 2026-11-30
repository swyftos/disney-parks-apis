package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ContextMenu.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$modifier$1$1", f = "ContextMenu.android.kt", i = {}, l = {88, 89}, m = "invokeSuspend", n = {}, s = {})
final class ContextMenu_androidKt$ContextMenuArea$modifier$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TextFieldSelectionState $selectionState;
    int label;

    ContextMenu_androidKt$ContextMenuArea$modifier$1$1(TextFieldSelectionState r1, Continuation<? super ContextMenu_androidKt$ContextMenuArea$modifier$1$1> r2) {
        this.$selectionState = r1;
        super(1, r2);
    }

    public final Continuation<Unit> create(Continuation<?> r2) {
        return new ContextMenu_androidKt$ContextMenuArea$modifier$1$1(this.$selectionState, r2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1) {
        return invoke((Continuation) r1);
    }

    public final Object invoke(Continuation<? super Unit> r1) {
        return create(r1).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r7) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        ResultKt.throwOnFailure(r7);
    L19:
        return Unit.INSTANCE;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        ResultKt.throwOnFailure(r7);
    L13:
        PlatformSelectionBehaviors r8 = this.$selectionState.getPlatformSelectionBehaviors$foundation_release();
        if (r8 == null) goto L19;
        this.label = 2;
        if (r8.mo2047onShowContextMenuSbBc2M(this.$selectionState.getTextFieldState$foundation_release().getVisualText().getText(), this.$selectionState.getTextFieldState$foundation_release().getVisualText().m1720getSelectiond9O1mEE(), (Continuation) this) != r0) goto L19;
    L17:
        return r0;
    L10:
        ResultKt.throwOnFailure(r7);
        this.label = 1;
        if (this.$selectionState.updateClipboardEntry((Continuation) this) != r0) goto L13;
        goto L13
    }
}
