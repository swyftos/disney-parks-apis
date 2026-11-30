package org.chromium.base;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class e implements d.a {
    e() {
    }

    public static d.a d() {
        return new e();
    }

    @Override // org.chromium.base.d.a
    public void a(String str, String str2) {
        tm0.a.c(str, str2);
    }

    @Override // org.chromium.base.d.a
    public String b(String str) {
        return (String) tm0.a.d(str);
    }

    @Override // org.chromium.base.d.a
    public boolean c(String str) {
        return tm0.a.e(str);
    }

    @Override // org.chromium.base.d.a
    public void init(List list) {
        tm0.a.f(list);
    }
}
