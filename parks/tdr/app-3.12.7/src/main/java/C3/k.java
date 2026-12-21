package C3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<j>> f932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f933d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<j>> f935e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f936a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<j>> f937b = f935e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f938c = true;

        static {
            String strG = g();
            f934d = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f935e = Collections.unmodifiableMap(map);
        }

        private Map<String, List<j>> d() {
            HashMap map = new HashMap(this.f937b.size());
            for (Map.Entry<String, List<j>> entry : this.f937b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f936a) {
                this.f936a = false;
                this.f937b = d();
            }
        }

        private List<j> f(String str) {
            List<j> list = this.f937b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f937b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public a a(String str, j jVar) {
            if (this.f938c && "User-Agent".equalsIgnoreCase(str)) {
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
            this.f936a = true;
            return new k(this.f937b);
        }

        public a h(String str, j jVar) {
            e();
            if (jVar == null) {
                this.f937b.remove(str);
            } else {
                List<j> listF = f(str);
                listF.clear();
                listF.add(jVar);
            }
            if (this.f938c && "User-Agent".equalsIgnoreCase(str)) {
                this.f938c = false;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f939a;

        b(String str) {
            this.f939a = str;
        }

        @Override // C3.j
        public String a() {
            return this.f939a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f939a.equals(((b) obj).f939a);
            }
            return false;
        }

        public int hashCode() {
            return this.f939a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f939a + "'}";
        }
    }

    k(Map<String, List<j>> map) {
        this.f932c = Collections.unmodifiableMap(map);
    }

    private String b(List<j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = list.get(i10).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<j>> entry : this.f932c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // C3.i
    public Map<String, String> a() {
        if (this.f933d == null) {
            synchronized (this) {
                try {
                    if (this.f933d == null) {
                        this.f933d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f933d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f932c.equals(((k) obj).f932c);
        }
        return false;
    }

    public int hashCode() {
        return this.f932c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f932c + '}';
    }
}
