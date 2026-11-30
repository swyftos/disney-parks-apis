package com.disney.wdpro.tangram.config.storage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0014\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0004H'J\u000e\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0097@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/LoadedVersionDao;", "Lcom/disney/wdpro/tangram/config/storage/TangramBaseDao;", "Lcom/disney/wdpro/tangram/config/storage/LoadedVersionEntity;", "getLoadedVersionEntitiesFlow", "Lkotlinx/coroutines/flow/Flow;", "", "deletedAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdate", "", "loadedVersion", "(Lcom/disney/wdpro/tangram/config/storage/LoadedVersionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface LoadedVersionDao extends TangramBaseDao<LoadedVersionEntity> {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object insertOrUpdate(LoadedVersionDao loadedVersionDao, LoadedVersionEntity loadedVersionEntity, Continuation continuation) {
            Object objInsertEntity = loadedVersionDao.insertEntity(loadedVersionEntity, continuation);
            return objInsertEntity == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertEntity : Unit.INSTANCE;
        }
    }

    Object deletedAll(Continuation continuation);

    Flow getLoadedVersionEntitiesFlow();

    Object insertOrUpdate(LoadedVersionEntity loadedVersionEntity, Continuation continuation);
}
