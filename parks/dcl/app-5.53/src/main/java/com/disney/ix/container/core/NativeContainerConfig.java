package com.disney.ix.container.core;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeContainerConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/ix/container/core/NativeContainerConfig;", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "D", "Lcom/disney/ix/container/core/ContainerConfig;", "handlerContext", Guest.DATA, "(Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Ljava/lang/Object;)V", "getHandlerContext", "()Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "ix-container-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class NativeContainerConfig<HC extends HandlerContext, D> extends ContainerConfig<D> {
    private final HC handlerContext;

    public final HC getHandlerContext() {
        return this.handlerContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeContainerConfig(HC hc, D d) {
        super(d);
        Intrinsics.checkNotNullParameter(hc, "handlerContext");
        this.handlerContext = hc;
    }
}
