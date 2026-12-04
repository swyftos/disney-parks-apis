package com.urbanairship.android.layout.model;

import com.urbanairship.android.layout.environment.State;
import com.urbanairship.android.layout.info.CheckboxToggleLayoutInfo;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class CheckboxToggleLayoutModel$onViewAttached$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ CheckboxToggleLayoutModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckboxToggleLayoutModel$onViewAttached$1(CheckboxToggleLayoutModel checkboxToggleLayoutModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = checkboxToggleLayoutModel;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new CheckboxToggleLayoutModel$onViewAttached$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow changes = this.this$0.checkboxState.getChanges();
            final CheckboxToggleLayoutModel checkboxToggleLayoutModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.CheckboxToggleLayoutModel$onViewAttached$1.1
                /* JADX WARN: Multi-variable type inference failed */
                public final Object emit(State.Checkbox checkbox, Continuation continuation) {
                    boolean zIsSelected$default = State.Checkbox.isSelected$default(checkbox, ((CheckboxToggleLayoutInfo) checkboxToggleLayoutModel.getViewInfo()).getIdentifier(), null, 2, null);
                    checkboxToggleLayoutModel.setChecked(zIsSelected$default);
                    BaseModel.Listener listener = checkboxToggleLayoutModel.getListener();
                    if (listener != null) {
                        listener.setEnabled(checkbox.isEnabled() && (checkbox.getSelectedItems().size() < checkbox.getMaxSelection() || zIsSelected$default));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (changes.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
