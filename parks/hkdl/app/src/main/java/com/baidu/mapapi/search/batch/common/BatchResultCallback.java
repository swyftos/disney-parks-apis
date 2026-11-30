package com.baidu.mapapi.search.batch.common;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface BatchResultCallback<T> {
    void onFailed(int i, String str);

    void onSuccess(List<T> list);
}
