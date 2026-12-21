package co.ujet.android.service;

import android.media.AudioManager;
import co.ujet.android.common.util.CoroutineUtilKt;
import co.ujet.android.common.util.CoroutineUtilKt$launchMain$$inlined$CoroutineExceptionHandler$1;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.service.UjetCallService$checkForCommunication$1", f = "UjetCallService.kt", i = {}, l = {1033}, m = "invokeSuspend", n = {}, s = {})
final class UjetCallService$checkForCommunication$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ UjetCallService b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjetCallService$checkForCommunication$1(UjetCallService ujetCallService, Continuation continuation) {
        super(2, continuation);
        this.b = ujetCallService;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new UjetCallService$checkForCommunication$1(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new UjetCallService$checkForCommunication$1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.a = 1;
            if (DelayKt.delay(ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AudioManager audioManager = this.b.l;
        if (audioManager == null || audioManager.getMode() != 2) {
            UjetCallService ujetCallService = this.b;
            ujetCallService.getClass();
            UjetCallService$checkForCommunication$1 ujetCallService$checkForCommunication$1 = new UjetCallService$checkForCommunication$1(ujetCallService, null);
            CoroutineScope coroutineScope = CoroutineUtilKt.a;
            Intrinsics.checkNotNullParameter(ujetCallService$checkForCommunication$1, "block");
            ujetCallService.y = BuildersKt.launch$default(CoroutineUtilKt.a, new CoroutineUtilKt$launchMain$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), (CoroutineStart) null, ujetCallService$checkForCommunication$1, 2, (Object) null);
        } else {
            UjetCallService.a(this.b);
        }
        return Unit.INSTANCE;
    }
}
