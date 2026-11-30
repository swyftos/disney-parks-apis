package com.disney.wdpro.tangram.core.service;

import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/BaseDataManager;", "", "workerScope", "Lkotlinx/coroutines/CoroutineScope;", "getWorkerScope", "()Lkotlinx/coroutines/CoroutineScope;", "dataStatus", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/tangram/core/service/DataStatus;", "getDataStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaseDataManager {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CoroutineScope getWorkerScope(BaseDataManager baseDataManager) {
            return HelperKt.getTangramGlobalScope();
        }
    }

    StateFlow getDataStatus();

    CoroutineDispatcher getWorkerDispatcher();

    CoroutineScope getWorkerScope();

    void setWorkerDispatcher(CoroutineDispatcher coroutineDispatcher);
}
