package com.disney.wdpro.hawkeye.headless.agt.ota.firmware;

import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$execute$2$1", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {59, 60, 61, 62}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeFirmwareOTAOperationHandler$execute$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $otaFileData;
    final /* synthetic */ String $version;
    int label;
    final /* synthetic */ HawkeyeFirmwareOTAOperationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeFirmwareOTAOperationHandler$execute$2$1(HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler, byte[] bArr, String str, Continuation<? super HawkeyeFirmwareOTAOperationHandler$execute$2$1> continuation) {
        super(1, continuation);
        this.this$0 = hawkeyeFirmwareOTAOperationHandler;
        this.$otaFileData = bArr;
        this.$version = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HawkeyeFirmwareOTAOperationHandler$execute$2$1(this.this$0, this.$otaFileData, this.$version, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HawkeyeFirmwareOTAOperationHandler$execute$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[PHI: r8
  0x005c: PHI (r8v7 java.lang.Object) = (r8v6 java.lang.Object), (r8v0 java.lang.Object) binds: [B:21:0x0059, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r8.sendApplyFirmware(r1, r3, r7) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws HawkeyeFirmwareOTAOperationHandler.HawkeyeOTAUpdateFailedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler = this.this$0;
            byte[] bArr = this.$otaFileData;
            HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer = hawkeyeFirmwareOTAOperationHandler.controlBuffer;
            this.label = 1;
            if (hawkeyeFirmwareOTAOperationHandler.sendUpdateComponentSegmentCommand(bArr, hawkeyeAgtResponseBuffer, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler2 = this.this$0;
                this.label = 3;
                obj = hawkeyeFirmwareOTAOperationHandler2.didReceiveOTAData(this);
                if (obj != coroutine_suspended) {
                    if (!((Boolean) obj).booleanValue()) {
                        throw new HawkeyeFirmwareOTAOperationHandler.HawkeyeOTAUpdateFailedException();
                    }
                    HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler3 = this.this$0;
                    String str = this.$version;
                    HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer2 = hawkeyeFirmwareOTAOperationHandler3.controlBuffer;
                    this.label = 4;
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    throw new HawkeyeFirmwareOTAOperationHandler.HawkeyeOTAUpdateFailedException();
                }
                HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler4 = this.this$0;
                String str2 = this.$version;
                HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer3 = hawkeyeFirmwareOTAOperationHandler4.controlBuffer;
                this.label = 4;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        return Unit.INSTANCE;
        HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler5 = this.this$0;
        byte[] bArr2 = this.$otaFileData;
        HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer4 = hawkeyeFirmwareOTAOperationHandler5.otaBuffer;
        this.label = 2;
        if (hawkeyeFirmwareOTAOperationHandler5.sendOTAData(bArr2, hawkeyeAgtResponseBuffer4, this) != coroutine_suspended) {
            HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler6 = this.this$0;
            this.label = 3;
            obj = hawkeyeFirmwareOTAOperationHandler6.didReceiveOTAData(this);
            if (obj != coroutine_suspended) {
                if (!((Boolean) obj).booleanValue()) {
                    throw new HawkeyeFirmwareOTAOperationHandler.HawkeyeOTAUpdateFailedException();
                }
                HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler7 = this.this$0;
                String str3 = this.$version;
                HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer5 = hawkeyeFirmwareOTAOperationHandler7.controlBuffer;
                this.label = 4;
            }
        }
        return coroutine_suspended;
    }
}
