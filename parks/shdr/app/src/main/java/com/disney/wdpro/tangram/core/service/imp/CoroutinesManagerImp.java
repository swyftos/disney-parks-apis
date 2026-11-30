package com.disney.wdpro.tangram.core.service.imp;

import com.disney.wdpro.tangram.core.service.CoroutinesManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/CoroutinesManagerImp;", "Lcom/disney/wdpro/tangram/core/service/CoroutinesManager;", "mainCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "getMainCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "destroy", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutinesManagerImp implements CoroutinesManager {
    private final CoroutineScope mainCoroutineScope;

    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesManagerImp() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CoroutinesManagerImp(CoroutineScope mainCoroutineScope) {
        Intrinsics.checkNotNullParameter(mainCoroutineScope, "mainCoroutineScope");
        this.mainCoroutineScope = mainCoroutineScope;
    }

    public /* synthetic */ CoroutinesManagerImp(CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default(null, 1, null))) : coroutineScope);
    }

    @Override // com.disney.wdpro.tangram.core.service.CoroutinesManager
    public void destroy() {
        if (CoroutineScopeKt.isActive(getMainCoroutineScope())) {
            CoroutineScopeKt.cancel$default(getMainCoroutineScope(), null, 1, null);
        }
    }

    @Override // com.disney.wdpro.tangram.core.service.CoroutinesManager
    public CoroutineScope getMainCoroutineScope() {
        return this.mainCoroutineScope;
    }
}
