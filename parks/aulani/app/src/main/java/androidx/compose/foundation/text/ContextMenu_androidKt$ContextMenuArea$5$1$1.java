package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContextMenu.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$5$1$1", f = "ContextMenu.android.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class ContextMenu_androidKt$ContextMenuArea$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<MenuItemsAvailability> $menuItemsAvailability;
    final /* synthetic */ TextFieldSelectionState $selectionState;
    Object L$0;
    int label;

    ContextMenu_androidKt$ContextMenuArea$5$1$1(MutableState<MenuItemsAvailability> r1, TextFieldSelectionState r2, Continuation<? super ContextMenu_androidKt$ContextMenuArea$5$1$1> r3) {
        this.$menuItemsAvailability = r1;
        this.$selectionState = r2;
        super(2, r3);
    }

    public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
        return new ContextMenu_androidKt$ContextMenuArea$5$1$1(this.$menuItemsAvailability, this.$selectionState, r3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r6) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        MutableState<MenuItemsAvailability> r5 = (MutableState) this.L$0;
        ResultKt.throwOnFailure(r6);
    L12:
        r5.setValue(r6);
        return Unit.INSTANCE;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.throwOnFailure(r6);
        MutableState<MenuItemsAvailability> r7 = this.$menuItemsAvailability;
        this.L$0 = r7;
        this.label = 1;
        Object r8 = ContextMenu_androidKt.getContextMenuItemsAvailability(this.$selectionState, (Continuation) this);
        if (r8 != r0) goto L11;
        return r0;
    L11:
        r6 = r8;
        r5 = r7;
        goto L12
    }
}
