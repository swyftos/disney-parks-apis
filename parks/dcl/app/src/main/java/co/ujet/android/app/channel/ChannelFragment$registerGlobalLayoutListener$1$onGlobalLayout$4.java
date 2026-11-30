package co.ujet.android.app.channel;

import android.widget.LinearLayout;
import android.widget.TextView;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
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
@DebugMetadata(c = "co.ujet.android.app.channel.ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4", f = "ChannelFragment.kt", i = {}, l = {382}, m = "invokeSuspend", n = {}, s = {})
final class ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ ChannelFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4(LinearLayout linearLayout, ChannelFragment channelFragment, Continuation continuation) {
        super(2, continuation);
        this.b = linearLayout;
        this.c = channelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return new ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4(this.b, this.c, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.a = 1;
            if (DelayKt.delay(5L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.b.setVisibility(0);
        TextView textView = this.c.f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        MarkdownTextView markdownTextView = this.c.g;
        if (markdownTextView != null) {
            markdownTextView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }
}
