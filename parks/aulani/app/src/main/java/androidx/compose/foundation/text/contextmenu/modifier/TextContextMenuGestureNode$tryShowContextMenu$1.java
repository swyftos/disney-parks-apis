package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", i = {}, l = {106, 107}, m = "invokeSuspend", n = {}, s = {})
final class TextContextMenuGestureNode$tryShowContextMenu$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextContextMenuGestureNode.ClickTextContextMenuDataProvider $dataProvider;
    final /* synthetic */ TextContextMenuProvider $provider;
    int label;
    final /* synthetic */ TextContextMenuGestureNode this$0;

    TextContextMenuGestureNode$tryShowContextMenu$1(TextContextMenuGestureNode r1, TextContextMenuProvider r2, TextContextMenuGestureNode.ClickTextContextMenuDataProvider r3, Continuation<? super TextContextMenuGestureNode$tryShowContextMenu$1> r4) {
        this.this$0 = r1;
        this.$provider = r2;
        this.$dataProvider = r3;
        super(2, r4);
    }

    public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
        return new TextContextMenuGestureNode$tryShowContextMenu$1(this.this$0, this.$provider, this.$dataProvider, r4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r5) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        ResultKt.throwOnFailure(r5);
    L19:
        return Unit.INSTANCE;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        ResultKt.throwOnFailure(r5);
    L15:
        this.label = 2;
        if (this.$provider.showTextContextMenu(this.$dataProvider, (Continuation) this) != r0) goto L19;
    L17:
        return r0;
    L10:
        ResultKt.throwOnFailure(r5);
        Function1 r6 = TextContextMenuGestureNode.access$getOnPreShowContextMenu$p(this.this$0);
        if (r6 == null) goto L15;
        this.label = 1;
        if (r6.invoke(this) != r0) goto L15;
        goto L15
    }
}
