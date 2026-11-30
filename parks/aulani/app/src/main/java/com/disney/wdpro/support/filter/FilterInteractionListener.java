package com.disney.wdpro.support.filter;

import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface FilterInteractionListener {
    void onToggleFilterVisibility(boolean visible);

    void setFilterGroups(ArrayList<FilterGroup> filterGroups);
}
