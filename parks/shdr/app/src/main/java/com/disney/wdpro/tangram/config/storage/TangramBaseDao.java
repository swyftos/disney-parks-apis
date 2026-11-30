package com.disney.wdpro.tangram.config.storage;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0000H§@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/TangramBaseDao;", "T", "", "insertList", "", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertEntity", "data", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TangramBaseDao<T> {
    Object insertEntity(T t, Continuation continuation);

    Object insertList(List<? extends T> list, Continuation continuation);
}
