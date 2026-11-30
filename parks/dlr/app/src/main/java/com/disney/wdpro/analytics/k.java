package com.disney.wdpro.analytics;

import android.app.Application;
import android.location.Location;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface k {
    public static final String IGNORE = "ignore";

    void a(Application application);

    void b(String str, Map<String, String> map);

    default void c(String str, Map<String, Object> map) {
    }

    void d(String str, String str2, Map<String, String> map);

    void e(String str, Map.Entry<String, String>... entryArr);

    void f(String str, String str2, String str3);

    void g(Application application);

    void h(String str, String str2, Map<String, String> map);

    void i(String str, String str2, Map.Entry<String, String>... entryArr);

    void j(String str, String str2);

    void k();

    void l(m mVar);

    default void m(Boolean bool) {
    }

    void n(String str, String str2, String str3, String str4, String str5);

    void o(String str, Map.Entry<String, String>... entryArr);

    void p(Location location, Map<String, String> map);

    void q();

    Map<String, String> r();

    default void trackTimedActionEnd(String str) {
    }

    default void trackTimedActionStart(String str, Map<String, Object> map) {
    }
}
