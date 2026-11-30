package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import com.tencent.mm.opensdk.modelbase.BaseResp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/WeChatCallbackManager;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/tencent/mm/opensdk/modelbase/BaseResp;", "", "listener", "setCallback", "(Lkotlin/jvm/functions/Function1;)V", "baseResp", "onResult", "(Lcom/tencent/mm/opensdk/modelbase/BaseResp;)V", "callback", "Lkotlin/jvm/functions/Function1;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeChatCallbackManager {
    public static final WeChatCallbackManager INSTANCE = new WeChatCallbackManager();
    private static Function1 callback;

    private WeChatCallbackManager() {
    }

    public final void onResult(BaseResp baseResp) {
        Intrinsics.checkNotNullParameter(baseResp, "baseResp");
        Function1 function1 = callback;
        if (function1 != null) {
            function1.invoke(baseResp);
        }
        callback = null;
    }

    public final void setCallback(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        callback = listener;
    }
}
