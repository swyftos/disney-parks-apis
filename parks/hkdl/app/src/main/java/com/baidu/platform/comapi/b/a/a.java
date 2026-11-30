package com.baidu.platform.comapi.b.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a {
    private final c a;
    private final String b;

    public a(b bVar, String str) {
        this.a = c.a(bVar);
        this.b = str;
    }

    public int a(int i) {
        a();
        return this.a.a(this.b, i);
    }

    public void b(int i) {
        a();
        this.a.b(this.b, i);
    }

    private void a() {
        if (TextUtils.isEmpty(this.b)) {
            throw new IllegalArgumentException();
        }
    }

    public void b() {
        a();
        this.a.a(this.b);
    }
}
