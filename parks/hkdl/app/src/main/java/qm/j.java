package qm;

import android.app.Application;
import android.location.Location;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface j {
    void a(Application application);

    void b(String str, Map<String, String> map);

    default void c(String str, Map<String, Object> map) {
    }

    void d(String str, String str2, Map<String, String> map);

    void e(String str, Map.Entry<String, String>... entryArr);

    void f(Application application);

    void g(String str, String str2, Map.Entry<String, String>... entryArr);

    void h(String str, String str2);

    void i();

    default void j(Boolean bool) {
    }

    void k(String str, Map.Entry<String, String>... entryArr);

    void l(Location location, Map<String, String> map);

    void m(l lVar);

    void n();

    Map<String, String> o();

    default void trackTimedActionEnd(String str) {
    }

    default void trackTimedActionStart(String str, Map<String, Object> map) {
    }
}
