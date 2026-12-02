package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.FavoriteLocal;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface FavoriteDao {
    Flow<List<FavoriteLocal>> getFavoritesWithoutSync();
}
