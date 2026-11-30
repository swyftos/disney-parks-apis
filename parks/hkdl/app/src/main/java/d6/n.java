package d6;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f11978a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f11979b = new ArrayList();

    private n a(String str, Object obj) {
        this.f11978a.put((String) com.google.common.base.p.s(str), com.google.common.base.p.s(obj));
        this.f11979b.remove(str);
        return this;
    }

    public static n g(n nVar, long j6) {
        return nVar.e("exo_len", j6);
    }

    public static n h(n nVar, Uri uri) {
        return uri == null ? nVar.d("exo_redir") : nVar.f("exo_redir", uri.toString());
    }

    public Map<String, Object> b() {
        HashMap map = new HashMap(this.f11978a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> c() {
        return Collections.unmodifiableList(new ArrayList(this.f11979b));
    }

    public n d(String str) {
        this.f11979b.add(str);
        this.f11978a.remove(str);
        return this;
    }

    public n e(String str, long j6) {
        return a(str, Long.valueOf(j6));
    }

    public n f(String str, String str2) {
        return a(str, str2);
    }
}
