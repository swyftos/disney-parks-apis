package com.adobe.marketing.mobile;

import ae.m;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import ld.t;
import ld.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class EdgeProperties {
    private final String a = "EdgeProperties";
    private final v b;
    private String c;
    private Calendar d;

    EdgeProperties(v vVar) {
        this.b = vVar;
    }

    String a() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        Calendar calendar2 = this.d;
        if (calendar2 == null || !calendar2.after(calendar)) {
            return null;
        }
        return this.c;
    }

    void b() {
        v vVar = this.b;
        if (vVar == null) {
            t.f("Edge", "EdgeProperties", "Local Storage Service is null. Unable to load properties from persistence.", new Object[0]);
            return;
        }
        String string = vVar.getString("locationHint", null);
        long j = this.b.getLong("locationHintExpiryTimestamp", 0L);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        calendar.setTimeInMillis(j);
        this.c = string;
        this.d = calendar;
    }

    void c() {
        if (this.b == null) {
            t.f("Edge", "EdgeProperties", "Local Storage Service is null. Unable to save properties to persistence.", new Object[0]);
            return;
        }
        if (m.a(this.c)) {
            this.b.remove("locationHint");
        } else {
            this.b.setString("locationHint", this.c);
        }
        Calendar calendar = this.d;
        if (calendar == null) {
            this.b.remove("locationHintExpiryTimestamp");
        } else {
            this.b.setLong("locationHintExpiryTimestamp", calendar.getTimeInMillis());
        }
    }

    Boolean d(String str, int i) {
        String strA = a();
        Boolean boolValueOf = Boolean.valueOf((strA == null && !m.a(str)) || !(strA == null || strA.equals(str)));
        if (m.a(str)) {
            this.c = null;
            this.d = null;
        } else {
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
            calendar.add(13, Math.max(i, 0));
            this.c = str;
            this.d = calendar;
        }
        c();
        return boolValueOf;
    }

    Map<String, Object> e() {
        HashMap map = new HashMap();
        String strA = a();
        if (strA != null) {
            map.put("locationHint", strA);
        }
        return map;
    }
}
