package com.disney.cruise.disneycruise.cache;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.support.filter.FilterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FilterSession {
    private static volatile FilterSession instance;
    private final MutableLiveData<List<FilterItem>> selectedFilters = new MutableLiveData<>();

    public static FilterSession getInstance() {
        if (instance == null) {
            synchronized (FilterSession.class) {
                try {
                    if (instance == null) {
                        instance = new FilterSession();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private FilterSession() {
        clearActiveFilters();
    }

    public void clearActiveFilters() {
        this.selectedFilters.setValue(new ArrayList());
    }

    public LiveData<List<FilterItem>> getSelectedFilters() {
        return this.selectedFilters;
    }

    public List<FilterItem> getSelectedFiltersList() {
        return this.selectedFilters.getValue();
    }

    public void addFilter(FilterItem filterItem) {
        List<FilterItem> value = this.selectedFilters.getValue();
        value.add(filterItem);
        this.selectedFilters.setValue(value);
    }

    public void removeFilter(FilterItem filterItem) {
        List<FilterItem> value = this.selectedFilters.getValue();
        value.remove(filterItem);
        this.selectedFilters.setValue(value);
    }

    public List<String> getSelectedFilterIds() {
        ArrayList arrayList = new ArrayList();
        if (this.selectedFilters.getValue() != null) {
            Iterator<FilterItem> it = this.selectedFilters.getValue().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
        }
        return arrayList;
    }

    public boolean isFilterActive() {
        return this.selectedFilters.getValue() != null && this.selectedFilters.getValue().size() > 0;
    }
}
