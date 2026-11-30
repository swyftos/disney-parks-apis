package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.db.entities.FilterCategory;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface FilterCategoryDao extends BaseDao<FilterCategory> {
    LiveData<List<String>> getCategories(List<String> subfilters);
}
