package com.disney.wdpro.tangram.core.service;

import com.disney.wdpro.tangram.config.model.TabBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/TabDataManager;", "Lcom/disney/wdpro/tangram/core/service/BaseDataManager;", "addNewData", "", "newData", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTab", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TabDataManager extends BaseDataManager {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CoroutineScope getWorkerScope(TabDataManager tabDataManager) {
            return BaseDataManager.DefaultImpls.getWorkerScope(tabDataManager);
        }
    }

    void addNewData(TabBean newData);

    TabBean getTab();

    Object loadFromCache(Continuation continuation);
}
