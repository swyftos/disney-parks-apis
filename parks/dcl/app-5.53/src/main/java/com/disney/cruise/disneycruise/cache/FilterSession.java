package com.disney.cruise.disneycruise.cache;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.support.filter.FilterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
        return (List) this.selectedFilters.getValue();
    }

    public void addFilter(FilterItem filterItem) {
        List list = (List) this.selectedFilters.getValue();
        list.add(filterItem);
        this.selectedFilters.setValue(list);
    }

    public void removeFilter(FilterItem filterItem) {
        List list = (List) this.selectedFilters.getValue();
        list.remove(filterItem);
        this.selectedFilters.setValue(list);
    }

    public List<String> getSelectedFilterIds() {
        ArrayList arrayList = new ArrayList();
        if (this.selectedFilters.getValue() != null) {
            Iterator it = ((List) this.selectedFilters.getValue()).iterator();
            while (it.hasNext()) {
                arrayList.add(((FilterItem) it.next()).getId());
            }
        }
        return arrayList;
    }

    public boolean isFilterActive() {
        return this.selectedFilters.getValue() != null && ((List) this.selectedFilters.getValue()).size() > 0;
    }
}
