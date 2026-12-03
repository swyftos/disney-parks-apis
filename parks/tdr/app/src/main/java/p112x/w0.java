package p112x;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w0 f21299b = new w0(new ArrayMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Object> f21300a;

    protected w0(Map<String, Object> map) {
        this.f21300a = map;
    }

    public static w0 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new w0(arrayMap);
    }

    public static w0 b() {
        return f21299b;
    }

    public static w0 c(w0 w0Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : w0Var.e()) {
            arrayMap.put(str, w0Var.d(str));
        }
        return new w0(arrayMap);
    }

    public Object d(String str) {
        return this.f21300a.get(str);
    }

    public Set<String> e() {
        return this.f21300a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
