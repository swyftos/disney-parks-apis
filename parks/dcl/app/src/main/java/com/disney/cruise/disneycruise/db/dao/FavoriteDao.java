package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.FavoriteLocal;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes3.dex */
public interface FavoriteDao {
    Flow<List<FavoriteLocal>> getFavoritesWithoutSync();
}
