package com.disney.wdpro.tangram.config.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0007H'J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/DataSourceDao;", "Lcom/disney/wdpro/tangram/config/storage/TangramBaseDao;", "Lcom/disney/wdpro/tangram/config/storage/DataSourceEntity;", "getDataSourceEntityList", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSourceEntitiesFlow", "Lkotlinx/coroutines/flow/Flow;", "getDataSourceEntityById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DataSourceDao extends TangramBaseDao<DataSourceEntity> {
    Flow getDataSourceEntitiesFlow();

    Object getDataSourceEntityById(String str, Continuation continuation);

    Object getDataSourceEntityList(Continuation continuation);
}
