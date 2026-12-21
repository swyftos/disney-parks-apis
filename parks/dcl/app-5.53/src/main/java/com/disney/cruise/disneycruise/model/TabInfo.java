package com.disney.cruise.disneycruise.model;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
