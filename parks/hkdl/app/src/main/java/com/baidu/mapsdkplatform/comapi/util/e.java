package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e {
    private final boolean a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;

    e(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            this.b = context.getFilesDir().getPath();
        } else {
            this.b = externalFilesDir.getPath();
        }
        this.a = false;
        this.c = this.b + File.separator + "BaiduMapSDKNew";
        this.d = context.getCacheDir().getAbsolutePath();
        this.e = "";
        this.f = "";
    }

    public String a() {
        return this.b + File.separator + "BaiduMapSDKNew";
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !e.class.isInstance(obj)) {
            return false;
        }
        return this.b.equals(((e) obj).b);
    }
}
