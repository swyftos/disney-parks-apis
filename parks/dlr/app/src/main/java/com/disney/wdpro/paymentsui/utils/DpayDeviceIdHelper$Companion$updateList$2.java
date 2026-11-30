package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 1, 1, 1}, l = {98, 101}, m = "updateList", n = {"$this$updateList", "serverUrl", "$this$updateList", "serverUrl", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
final class DpayDeviceIdHelper$Companion$updateList$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DpayDeviceIdHelper.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpayDeviceIdHelper$Companion$updateList$2(DpayDeviceIdHelper.Companion companion, Continuation<? super DpayDeviceIdHelper$Companion$updateList$2> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateList((DpayDeviceIdHelper) null, (String) null, (Continuation<? super Unit>) this);
    }
}
