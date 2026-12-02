package com.disney.wdpro.support.filter;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface FilterGroup extends Serializable {
    String getGroupTitle();

    default List<String> getVisibleSubCategories() {
        return Lists.newArrayList();
    }
}
