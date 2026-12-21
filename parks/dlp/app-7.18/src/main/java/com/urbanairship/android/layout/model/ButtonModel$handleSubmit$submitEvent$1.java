package com.urbanairship.android.layout.model;

import android.content.Context;
import com.urbanairship.android.layout.info.Button;
import com.urbanairship.android.layout.property.ButtonClickBehaviorTypeKt;
import com.urbanairship.android.layout.property.EventHandler;
import com.urbanairship.android.layout.property.EventHandlerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class ButtonModel$handleSubmit$submitEvent$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ ButtonModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ButtonModel$handleSubmit$submitEvent$1(ButtonModel buttonModel, Context context, Continuation continuation) {
        super(1, continuation);
        this.this$0 = buttonModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ButtonModel$handleSubmit$submitEvent$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ButtonModel$handleSubmit$submitEvent$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ButtonModel buttonModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (EventHandlerKt.hasTapHandler(((Button) this.this$0.getViewInfo()).getEventHandlers())) {
                BaseModel.handleViewEvent$default(this.this$0, EventHandler.Type.TAP, null, 2, null);
            }
            if (ButtonClickBehaviorTypeKt.getHasCancelOrDismiss(((Button) this.this$0.getViewInfo()).getClickBehaviors())) {
                ButtonModel buttonModel2 = this.this$0;
                Context context = this.$context;
                boolean hasCancel = ButtonClickBehaviorTypeKt.getHasCancel(((Button) buttonModel2.getViewInfo()).getClickBehaviors());
                this.label = 1;
                if (buttonModel2.handleDismiss(context, hasCancel, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                if (ButtonClickBehaviorTypeKt.getHasPagerPrevious(((Button) this.this$0.getViewInfo()).getClickBehaviors())) {
                    buttonModel = this.this$0;
                    this.label = 3;
                    if (buttonModel.handlePagerPrevious(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        if (ButtonClickBehaviorTypeKt.getHasPagerNext(((Button) this.this$0.getViewInfo()).getClickBehaviors())) {
            ButtonModel buttonModel3 = this.this$0;
            this.label = 2;
            if (buttonModel3.handlePagerNext(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (ButtonClickBehaviorTypeKt.getHasPagerPrevious(((Button) this.this$0.getViewInfo()).getClickBehaviors())) {
            buttonModel = this.this$0;
            this.label = 3;
            if (buttonModel.handlePagerPrevious(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
