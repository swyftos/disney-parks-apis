package com.disney.wdpro.tangram.core.service;

import com.disney.wdpro.tangram.config.model.PageBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/PageDataManager;", "Lcom/disney/wdpro/tangram/core/service/BaseDataManager;", "addNewData", "", "newData", "", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageBean", "category", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PageDataManager extends BaseDataManager {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CoroutineScope getWorkerScope(PageDataManager pageDataManager) {
            return BaseDataManager.DefaultImpls.getWorkerScope(pageDataManager);
        }
    }

    void addNewData(List<PageBean> newData);

    PageBean getPageBean(String category);

    Object loadFromCache(Continuation continuation);
}
