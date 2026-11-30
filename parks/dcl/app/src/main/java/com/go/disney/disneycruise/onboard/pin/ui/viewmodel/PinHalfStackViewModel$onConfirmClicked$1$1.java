package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.model.PinHalfStackErrorState;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinError;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinSuccess;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PinHalfStackViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinHalfStackViewModel$onConfirmClicked$1$1", f = "PinHalfStackViewModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
final class PinHalfStackViewModel$onConfirmClicked$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    int label;
    final /* synthetic */ PinHalfStackViewModel this$0;

    /* JADX INFO: compiled from: PinHalfStackViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PinHalfStackViewModel$onConfirmClicked$1$1(PinHalfStackViewModel pinHalfStackViewModel, String str, Continuation<? super PinHalfStackViewModel$onConfirmClicked$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pinHalfStackViewModel;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PinHalfStackViewModel$onConfirmClicked$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PinHalfStackViewModel$onConfirmClicked$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PinRepository pinRepository = this.this$0.pinRepository;
            String str = this.$it;
            this.label = 1;
            obj = pinRepository.validatePin(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Resource resource = (Resource) obj;
        int i2 = WhenMappings.$EnumSwitchMapping$0[resource.status.ordinal()];
        if (i2 == 1) {
            this.this$0._pinViewState.setValue(new PinSuccess(this.$it));
        } else if (i2 == 2) {
            T t = resource.data;
            if (t instanceof PinHalfStackErrorState) {
                this.this$0._pinViewState.setValue(new PinError((PinHalfStackErrorState) t));
            }
        }
        return Unit.INSTANCE;
    }
}
