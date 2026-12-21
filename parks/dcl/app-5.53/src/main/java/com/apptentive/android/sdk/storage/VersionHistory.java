package com.apptentive.android.sdk.storage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class VersionHistory implements Serializable {
    private static final long serialVersionUID = 1;
    private List<VersionHistoryItem> versionHistoryItems = new ArrayList();

    public void setVersionHistoryItems(List<VersionHistoryItem> list) {
        this.versionHistoryItems = list;
    }

    public List<VersionHistoryItem> getVersionHistoryItems() {
        return this.versionHistoryItems;
    }
}
