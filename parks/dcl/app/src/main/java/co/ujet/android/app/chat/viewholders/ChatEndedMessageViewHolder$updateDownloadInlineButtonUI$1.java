package co.ujet.android.app.chat.viewholders;

import android.widget.ImageView;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1", f = "ChatEndedMessageViewHolder.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
final class ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ ChatEndedMessageViewHolder b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1(ChatEndedMessageViewHolder chatEndedMessageViewHolder, Continuation continuation) {
        super(2, continuation);
        this.b = chatEndedMessageViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return new ChatEndedMessageViewHolder$updateDownloadInlineButtonUI$1(this.b, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.a = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ImageView imageView = this.b.g;
        if (imageView != null) {
            ViewExtensionsKt.setVisibility(imageView, false, 0, 8);
        }
        MaterialButton materialButton = this.b.h;
        if (materialButton != null) {
            materialButton.setEnabled(true);
        }
        return Unit.INSTANCE;
    }
}
