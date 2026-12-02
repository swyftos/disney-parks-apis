package com.disney.cruise.disneycruise.model;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class TabInfo {
    private Fragment tabFragment;
    private String tabTitle;

    public TabInfo(Fragment tabFragment, String tabTitle) {
        this.tabFragment = tabFragment;
        this.tabTitle = tabTitle;
    }

    public String getTabTitle() {
        return this.tabTitle;
    }

    public Fragment getTabFragment() {
        return this.tabFragment;
    }
}
