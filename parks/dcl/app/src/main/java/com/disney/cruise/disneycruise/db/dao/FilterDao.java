package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.SelectedFilter;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface FilterDao extends BaseDao<Filter> {
    LiveData<List<SelectedFilter>> getAuthenticatedFilters();

    List<Filter> getFilterTabs();

    LiveData<List<SelectedFilter>> getNotAuthenticatedFilters();
}
