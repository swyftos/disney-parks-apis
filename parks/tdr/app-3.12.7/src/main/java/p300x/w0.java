package p300x;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w0 f60094b = new w0(new ArrayMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Object> f60095a;

    protected w0(Map<String, Object> map) {
        this.f60095a = map;
    }

    public static w0 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new w0(arrayMap);
    }

    public static w0 b() {
        return f60094b;
    }

    public static w0 c(w0 w0Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : w0Var.e()) {
            arrayMap.put(str, w0Var.d(str));
        }
        return new w0(arrayMap);
    }

    public Object d(String str) {
        return this.f60095a.get(str);
    }

    public Set<String> e() {
        return this.f60095a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
