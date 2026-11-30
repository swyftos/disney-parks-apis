package com.disney.wdpro.support.video;

import android.view.View;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: VideoPlayerActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Landroid/view/View;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onClickEvents$1", f = "VideoPlayerActivity.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
final class VideoPlayerActivity$onClickEvents$1 extends SuspendLambda implements Function2<ProducerScope<? super View>, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_onClickEvents;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VideoPlayerActivity$onClickEvents$1(View view, Continuation<? super VideoPlayerActivity$onClickEvents$1> continuation) {
        super(2, continuation);
        this.$this_onClickEvents = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoPlayerActivity$onClickEvents$1 videoPlayerActivity$onClickEvents$1 = new VideoPlayerActivity$onClickEvents$1(this.$this_onClickEvents, continuation);
        videoPlayerActivity$onClickEvents$1.L$0 = obj;
        return videoPlayerActivity$onClickEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super View> producerScope, Continuation<? super Unit> continuation) {
        return ((VideoPlayerActivity$onClickEvents$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$onClickEvents$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayerActivity$onClickEvents$1.invokeSuspend$lambda$0(producerScope, view);
                }
            };
            View view = this.$this_onClickEvents;
            if (view != null) {
                view.setOnClickListener(onClickListener);
            }
            final View view2 = this.$this_onClickEvents;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$onClickEvents$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    View view3 = view2;
                    if (view3 != null) {
                        view3.setOnClickListener(null);
                    }
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(ProducerScope producerScope, View it) {
        Intrinsics.checkNotNullExpressionValue(it, "it");
        producerScope.mo8921trySendJP2dKIU(it);
    }
}
