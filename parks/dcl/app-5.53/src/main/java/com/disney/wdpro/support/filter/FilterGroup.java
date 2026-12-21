package com.disney.wdpro.support.filter;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface FilterGroup extends Serializable {
    String getGroupTitle();

    default List<String> getVisibleSubCategories() {
        return Lists.newArrayList();
    }
}
