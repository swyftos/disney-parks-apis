package C5;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface a {

    /* JADX INFO: renamed from: C5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public interface InterfaceC0002a {
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public interface b {
        void a(int i, Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public static class c {
        public String a;
        public String b;
        public Object c;
        public String d;
        public long e;
        public String f;
        public Bundle g;
        public String h;
        public Bundle i;
        public long j;
        public String k;
        public Bundle l;
        public long m;
        public boolean n;
        public long o;
    }

    void a(String str, String str2, Bundle bundle);

    void b(String str, String str2, Object obj);

    InterfaceC0002a c(String str, b bVar);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    Map<String, Object> d(boolean z);

    void e(c cVar);

    int f(String str);

    List<c> g(String str, String str2);
}
