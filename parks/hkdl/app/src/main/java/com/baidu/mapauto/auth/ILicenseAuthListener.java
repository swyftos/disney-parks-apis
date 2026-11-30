package com.baidu.mapauto.auth;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface ILicenseAuthListener {
    void onError(int i, String str, Exception exc);

    void onSuccess(Map<String, Integer> map);
}
