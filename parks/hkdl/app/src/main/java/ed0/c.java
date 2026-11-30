package ed0;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c {
    private a<String, Pattern> a;

    private static class a<K, V> {
        private LinkedHashMap<K, V> a;
        private int b;

        /* JADX INFO: renamed from: ed0.c$a$a, reason: collision with other inner class name */
        class C0041a extends LinkedHashMap<K, V> {
            C0041a(int i, float f, boolean z) {
                super(i, f, z);
            }

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
                return size() > a.this.b;
            }
        }

        public a(int i) {
            this.b = i;
            this.a = new C0041a(((i * 4) / 3) + 1, 0.75f, true);
        }

        public synchronized V b(K k) {
            return this.a.get(k);
        }

        public synchronized void c(K k, V v) {
            this.a.put(k, v);
        }
    }

    public c(int i) {
        this.a = new a<>(i);
    }

    public Pattern a(String str) {
        Pattern patternB = this.a.b(str);
        if (patternB != null) {
            return patternB;
        }
        Pattern patternCompile = Pattern.compile(str);
        this.a.c(str, patternCompile);
        return patternCompile;
    }
}
