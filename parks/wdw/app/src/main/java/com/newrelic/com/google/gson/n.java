package com.newrelic.com.google.gson;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends k {
    private final di0.h<String, k> a = new di0.h<>();

    public Set<Map.Entry<String, k>> entrySet() {
        return this.a.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof n) && ((n) obj).a.equals(this.a);
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void q(String str, k kVar) {
        di0.h<String, k> hVar = this.a;
        if (kVar == null) {
            kVar = m.a;
        }
        hVar.put(str, kVar);
    }

    public void r(String str, Boolean bool) {
        q(str, bool == null ? m.a : new q(bool));
    }

    public void s(String str, Number number) {
        q(str, number == null ? m.a : new q(number));
    }

    public int size() {
        return this.a.size();
    }

    public void t(String str, String str2) {
        q(str, str2 == null ? m.a : new q(str2));
    }

    public k u(String str) {
        return this.a.get(str);
    }

    public boolean v(String str) {
        return this.a.containsKey(str);
    }
}
