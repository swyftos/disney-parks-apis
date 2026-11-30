package com.baidu.platform.a.d;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c extends com.baidu.platform.base.c {
    public c(String str) {
        b(str);
    }

    private void b(String str) {
        this.d.a("qt", "ext");
        this.d.a("num", "1000");
        this.d.a("l", "10");
        this.d.a("ie", "utf-8");
        this.d.a("oue", "1");
        this.d.a("res", "api");
        this.d.a("fromproduct", "android_map_sdk");
        this.d.a("uid", str);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.g();
    }
}
