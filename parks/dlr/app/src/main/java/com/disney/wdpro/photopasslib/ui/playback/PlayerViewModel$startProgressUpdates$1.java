package com.disney.wdpro.photopasslib.ui.playback;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;
import zm0.d0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$startProgressUpdates$1", f = "PlayerViewModel.kt", i = {0, 0, 0, 0}, l = {188}, m = "invokeSuspend", n = {"$this$launch", "duration", "position", "bufferedPercentage"}, s = {"L$0", "J$0", "J$1", "I$0"}, v = 1)
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel$startProgressUpdates$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,279:1\n230#2,5:280\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel$startProgressUpdates$1\n*L\n181#1:280,5\n*E\n"})
final class PlayerViewModel$startProgressUpdates$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PlayerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerViewModel$startProgressUpdates$1(PlayerViewModel playerViewModel, Continuation<? super PlayerViewModel$startProgressUpdates$1> continuation) {
        super(2, continuation);
        this.this$0 = playerViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$startProgressUpdates$1 playerViewModel$startProgressUpdates$1 = new PlayerViewModel$startProgressUpdates$1(this.this$0, continuation);
        playerViewModel$startProgressUpdates$1.L$0 = obj;
        return playerViewModel$startProgressUpdates$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object value;
        PlayerUiState playerUiState;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (q0.i(p0Var)) {
            long duration = this.this$0.getPlayer().getDuration();
            long currentPosition = this.this$0.getPlayer().getCurrentPosition();
            int bufferedPercentage = this.this$0.getPlayer().getBufferedPercentage();
            d0 d0Var = this.this$0._uiState;
            do {
                value = d0Var.getValue();
                playerUiState = (PlayerUiState) value;
            } while (!d0Var.b(value, PlayerUiState.copy$default(playerUiState, 0, false, false, currentPosition, bufferedPercentage, duration > 0 ? duration : playerUiState.getDuration(), 0.0d, null, 199, null)));
            this.L$0 = p0Var;
            this.J$0 = duration;
            this.J$1 = currentPosition;
            this.I$0 = bufferedPercentage;
            this.label = 1;
            if (z0.b(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
