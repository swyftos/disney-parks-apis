package p112x;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b0 extends w0 {
    private b0(Map<String, Object> map) {
        super(map);
    }

    public static b0 g() {
        return new b0(new ArrayMap());
    }

    public static b0 h(w0 w0Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : w0Var.e()) {
            arrayMap.put(str, w0Var.d(str));
        }
        return new b0(arrayMap);
    }

    public void f(w0 w0Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f21300a;
        if (map2 == null || (map = w0Var.f21300a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void i(String str, Object obj) {
        this.f21300a.put(str, obj);
    }
}
