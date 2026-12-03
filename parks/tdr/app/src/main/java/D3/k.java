package D3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<j>> f713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f714d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<j>> f716e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f717a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<j>> f718b = f716e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f719c = true;

        static {
            String strG = g();
            f715d = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f716e = Collections.unmodifiableMap(map);
        }

        private Map<String, List<j>> d() {
            HashMap map = new HashMap(this.f718b.size());
            for (Map.Entry<String, List<j>> entry : this.f718b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f717a) {
                this.f717a = false;
                this.f718b = d();
            }
        }

        private List<j> f(String str) {
            List<j> list = this.f718b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f718b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = property.charAt(i5);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public a a(String str, j jVar) {
            if (this.f719c && "User-Agent".equalsIgnoreCase(str)) {
                return h(str, jVar);
            }
            e();
            f(str).add(jVar);
            return this;
        }

        public a b(String str, String str2) {
            return a(str, new b(str2));
        }

        public k c() {
            this.f717a = true;
            return new k(this.f718b);
        }

        public a h(String str, j jVar) {
            e();
            if (jVar == null) {
                this.f718b.remove(str);
            } else {
                List<j> listF = f(str);
                listF.clear();
                listF.add(jVar);
            }
            if (this.f719c && "User-Agent".equalsIgnoreCase(str)) {
                this.f719c = false;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f720a;

        b(String str) {
            this.f720a = str;
        }

        @Override // D3.j
        public String a() {
            return this.f720a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f720a.equals(((b) obj).f720a);
            }
            return false;
        }

        public int hashCode() {
            return this.f720a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f720a + "'}";
        }
    }

    k(Map<String, List<j>> map) {
        this.f713c = Collections.unmodifiableMap(map);
    }

    private String b(List<j> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            String strA = list.get(i5).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i5 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<j>> entry : this.f713c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // D3.i
    public Map<String, String> a() {
        if (this.f714d == null) {
            synchronized (this) {
                try {
                    if (this.f714d == null) {
                        this.f714d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f714d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f713c.equals(((k) obj).f713c);
        }
        return false;
    }

    public int hashCode() {
        return this.f713c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f713c + '}';
    }
}
