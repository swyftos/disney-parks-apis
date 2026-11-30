package com.adobe.marketing.mobile.lifecycle;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class y {
    private s a;
    private u b;
    private w c;
    private String d;
    private Date e;

    y() {
    }

    Map<String, Object> a() {
        Map<String, Object> mapA;
        Map<String, Object> mapA2;
        Map<String, Object> mapA3;
        HashMap map = new HashMap();
        s sVar = this.a;
        if (sVar != null && (mapA3 = sVar.a()) != null && !mapA3.isEmpty()) {
            map.put("application", mapA3);
        }
        u uVar = this.b;
        if (uVar != null && (mapA2 = uVar.a()) != null && !mapA2.isEmpty()) {
            map.put("device", mapA2);
        }
        w wVar = this.c;
        if (wVar != null && (mapA = wVar.a()) != null && !mapA.isEmpty()) {
            map.put("environment", mapA);
        }
        String str = this.d;
        if (str != null) {
            map.put("eventType", str);
        }
        Date date = this.e;
        if (date != null) {
            map.put("timestamp", h.a(date));
        }
        return map;
    }

    void b(s sVar) {
        this.a = sVar;
    }

    void c(u uVar) {
        this.b = uVar;
    }

    void d(w wVar) {
        this.c = wVar;
    }

    void e(String str) {
        this.d = str;
    }

    void f(Date date) {
        this.e = date;
    }
}
