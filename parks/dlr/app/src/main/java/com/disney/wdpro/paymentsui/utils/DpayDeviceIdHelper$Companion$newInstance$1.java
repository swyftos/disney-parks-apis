package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {127, 136, PhotoPassPlusActivityWDW.MEMORYMAKER_PENDED_ORDER}, m = "newInstance", n = {"context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2", "context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2", "context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0"}, v = 1)
final class DpayDeviceIdHelper$Companion$newInstance$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DpayDeviceIdHelper.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpayDeviceIdHelper$Companion$newInstance$1(DpayDeviceIdHelper.Companion companion, Continuation<? super DpayDeviceIdHelper$Companion$newInstance$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.newInstance(null, null, this);
    }
}
