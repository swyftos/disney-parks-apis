package com.baidu.platform.comapi.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class b implements ThreadFactory {
    private String a;

    public b(String str) {
        this.a = "BaiduMapSDK-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.a);
    }
}
