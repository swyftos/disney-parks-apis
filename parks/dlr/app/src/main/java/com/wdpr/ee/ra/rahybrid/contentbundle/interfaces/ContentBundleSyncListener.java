package com.wdpr.ee.ra.rahybrid.contentbundle.interfaces;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface ContentBundleSyncListener {
    void onFailure(List<String> list);

    void onNoChange(String str);

    void onSuccess(String str, String str2);
}
