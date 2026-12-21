package io.ktor.utils.io.jvm.javaio;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Blocking.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005"}, d2 = {"io/ktor/utils/io/jvm/javaio/InputAdapter$loop$1", "Lio/ktor/utils/io/jvm/javaio/BlockingAdapter;", "loop", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBlocking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blocking.kt\nio/ktor/utils/io/jvm/javaio/InputAdapter$loop$1\n+ 2 Blocking.kt\nio/ktor/utils/io/jvm/javaio/BlockingAdapter\n*L\n1#1,316:1\n275#2,4:317\n*S KotlinDebug\n*F\n+ 1 Blocking.kt\nio/ktor/utils/io/jvm/javaio/InputAdapter$loop$1\n*L\n37#1:317,4\n*E\n"})
public final class InputAdapter$loop$1 extends BlockingAdapter {
    final /* synthetic */ InputAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputAdapter$loop$1(Job job, InputAdapter inputAdapter) {
        super(job);
        this.this$0 = inputAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060 A[PHI: r8 r9
  0x0060: PHI (r8v1 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1) = 
  (r8v2 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1)
  (r8v8 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1)
 binds: [B:20:0x005d, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r9v3 java.lang.Object) = (r9v7 java.lang.Object), (r9v1 java.lang.Object) binds: [B:20:0x005d, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0081 -> B:25:0x0084). Please report as a decompilation issue!!! */
    @Override // io.ktor.utils.io.jvm.javaio.BlockingAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object loop(Continuation<? super Unit> continuation) {
        InputAdapter$loop$1$loop$1 inputAdapter$loop$1$loop$1;
        int iIntValue;
        if (continuation instanceof InputAdapter$loop$1$loop$1) {
            inputAdapter$loop$1$loop$1 = (InputAdapter$loop$1$loop$1) continuation;
            int i = inputAdapter$loop$1$loop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                inputAdapter$loop$1$loop$1.label = i - Integer.MIN_VALUE;
            } else {
                inputAdapter$loop$1$loop$1 = new InputAdapter$loop$1$loop$1(this, continuation);
            }
        } else {
            inputAdapter$loop$1$loop$1 = new InputAdapter$loop$1$loop$1(this, continuation);
        }
        Object available = inputAdapter$loop$1$loop$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = inputAdapter$loop$1$loop$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(available);
            iIntValue = 0;
            this.result = iIntValue;
            inputAdapter$loop$1$loop$1.L$0 = this;
            inputAdapter$loop$1$loop$1.L$1 = this;
            inputAdapter$loop$1$loop$1.label = 1;
            available = this.rendezvousBlock(inputAdapter$loop$1$loop$1);
            if (available == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(inputAdapter$loop$1$loop$1);
            }
            if (available != coroutine_suspended) {
                Intrinsics.checkNotNull(available, "null cannot be cast to non-null type kotlin.ByteArray");
                ByteReadChannel byteReadChannel = this.this$0.channel;
                int offset = this.getOffset();
                int length = this.getLength();
                inputAdapter$loop$1$loop$1.L$0 = this;
                inputAdapter$loop$1$loop$1.L$1 = null;
                inputAdapter$loop$1$loop$1.label = 2;
                available = byteReadChannel.readAvailable((byte[]) available, offset, length, inputAdapter$loop$1$loop$1);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (InputAdapter$loop$1) inputAdapter$loop$1$loop$1.L$0;
            ResultKt.throwOnFailure(available);
            Intrinsics.checkNotNull(available, "null cannot be cast to non-null type kotlin.ByteArray");
            ByteReadChannel byteReadChannel2 = this.this$0.channel;
            int offset2 = this.getOffset();
            int length2 = this.getLength();
            inputAdapter$loop$1$loop$1.L$0 = this;
            inputAdapter$loop$1$loop$1.L$1 = null;
            inputAdapter$loop$1$loop$1.label = 2;
            available = byteReadChannel2.readAvailable((byte[]) available, offset2, length2, inputAdapter$loop$1$loop$1);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (InputAdapter$loop$1) inputAdapter$loop$1$loop$1.L$0;
            ResultKt.throwOnFailure(available);
        }
        iIntValue = ((Number) available).intValue();
        if (iIntValue == -1) {
            this.this$0.context.complete();
            this.finish(iIntValue);
            return Unit.INSTANCE;
        }
        this.result = iIntValue;
        inputAdapter$loop$1$loop$1.L$0 = this;
        inputAdapter$loop$1$loop$1.L$1 = this;
        inputAdapter$loop$1$loop$1.label = 1;
        available = this.rendezvousBlock(inputAdapter$loop$1$loop$1);
        if (available == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(inputAdapter$loop$1$loop$1);
        }
        if (available != coroutine_suspended) {
            Intrinsics.checkNotNull(available, "null cannot be cast to non-null type kotlin.ByteArray");
            ByteReadChannel byteReadChannel3 = this.this$0.channel;
            int offset3 = this.getOffset();
            int length3 = this.getLength();
            inputAdapter$loop$1$loop$1.L$0 = this;
            inputAdapter$loop$1$loop$1.L$1 = null;
            inputAdapter$loop$1$loop$1.label = 2;
            available = byteReadChannel3.readAvailable((byte[]) available, offset3, length3, inputAdapter$loop$1$loop$1);
        }
        return coroutine_suspended;
    }
}
