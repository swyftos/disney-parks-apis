package com.disney.cruise.disneycruise.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.dao.FavoriteDao;
import com.disney.cruise.disneycruise.model.FavoriteLocal;
import com.disney.cruise.disneycruise.utils.DatabaseFlowHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FavoriteWithoutSyncHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/FavoriteWithoutSyncHandler;", "Lcom/disney/cruise/disneycruise/utils/DatabaseFlowHandler;", "", "Lcom/disney/cruise/disneycruise/model/FavoriteLocal;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "favoriteDao", "Lcom/disney/cruise/disneycruise/db/dao/FavoriteDao;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/disney/cruise/disneycruise/db/dao/FavoriteDao;)V", "(Lcom/disney/cruise/disneycruise/db/dao/FavoriteDao;)V", "event", "Lkotlinx/coroutines/flow/Flow;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FavoriteWithoutSyncHandler extends DatabaseFlowHandler<List<FavoriteLocal>> {
    private final FavoriteDao favoriteDao;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteWithoutSyncHandler(CoroutineDispatcher coroutineDispatcher, FavoriteDao favoriteDao) {
        super(coroutineDispatcher);
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(favoriteDao, "favoriteDao");
        this.favoriteDao = favoriteDao;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FavoriteWithoutSyncHandler(FavoriteDao favoriteDao) {
        this(Dispatchers.getIO(), favoriteDao);
        Intrinsics.checkNotNullParameter(favoriteDao, "favoriteDao");
    }

    @Override // com.disney.cruise.disneycruise.utils.DatabaseFlowHandler
    protected Flow<List<FavoriteLocal>> event() {
        Flow<List<FavoriteLocal>> favoritesWithoutSync = this.favoriteDao.getFavoritesWithoutSync();
        Intrinsics.checkNotNullExpressionValue(favoritesWithoutSync, "getFavoritesWithoutSync(...)");
        return favoritesWithoutSync;
    }
}
