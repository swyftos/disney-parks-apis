package ie;

import androidx.collection.d0;
import be.j;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class g {
    private static final g b = new g();
    private final d0<String, j> a = new d0<>(20);

    g() {
    }

    public static g c() {
        return b;
    }

    public void a() {
        this.a.evictAll();
    }

    public j b(String str) {
        if (str == null) {
            return null;
        }
        return (j) this.a.get(str);
    }

    public void d(String str, j jVar) {
        if (str == null) {
            return;
        }
        this.a.put(str, jVar);
    }
}
