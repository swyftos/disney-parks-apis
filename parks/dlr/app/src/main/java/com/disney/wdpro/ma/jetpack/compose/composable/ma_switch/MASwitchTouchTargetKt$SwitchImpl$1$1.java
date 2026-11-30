package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import f0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import org.bouncycastle.asn1.BERTags;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$SwitchImpl$1$1", f = "MASwitchTouchTarget.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {}, v = BERTags.BOOLEAN)
final class MASwitchTouchTargetKt$SwitchImpl$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ f0.k $interactionSource;
    final /* synthetic */ SnapshotStateList<f0.j> $interactions;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MASwitchTouchTargetKt$SwitchImpl$1$1(f0.k kVar, SnapshotStateList<f0.j> snapshotStateList, Continuation<? super MASwitchTouchTargetKt$SwitchImpl$1$1> continuation) {
        super(2, continuation);
        this.$interactionSource = kVar;
        this.$interactions = snapshotStateList;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MASwitchTouchTargetKt$SwitchImpl$1$1(this.$interactionSource, this.$interactions, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zm0.i iVarC = this.$interactionSource.c();
            final SnapshotStateList<f0.j> snapshotStateList = this.$interactions;
            zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$SwitchImpl$1$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((f0.j) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(f0.j jVar2, Continuation<? super Unit> continuation) {
                    if (jVar2 instanceof o.b) {
                        snapshotStateList.add(jVar2);
                    } else if (jVar2 instanceof o.c) {
                        snapshotStateList.remove(((o.c) jVar2).a());
                    } else if (jVar2 instanceof o.a) {
                        snapshotStateList.remove(((o.a) jVar2).a());
                    } else if (jVar2 instanceof f0.b) {
                        snapshotStateList.add(jVar2);
                    } else if (jVar2 instanceof f0.c) {
                        snapshotStateList.remove(((f0.c) jVar2).a());
                    } else if (jVar2 instanceof f0.a) {
                        snapshotStateList.remove(((f0.a) jVar2).a());
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (iVarC.collect(jVar, this) == coroutine_suspended) {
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

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
