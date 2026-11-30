package ud;

import android.content.Context;
import android.graphics.Rect;
import androidx.collection.m1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class j {
    private Map<String, List<ee.e>> c;
    private Map<String, a0> d;
    private float e;
    private Map<String, be.c> f;
    private List<be.h> g;
    private m1<be.d> h;
    private androidx.collection.b0<ee.e> i;
    private List<ee.e> j;
    private Rect k;
    private float l;
    private float m;
    private float n;
    private boolean o;
    private int q;
    private int r;
    private final j0 a = new j0();
    private final HashSet<String> b = new HashSet<>();
    private int p = 0;

    @Deprecated
    public static class b {

        private static final class a implements b0<j>, ud.b {
            private final i0 a;
            private boolean b;

            @Override // ud.b0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(j jVar) {
                if (this.b) {
                    return;
                }
                this.a.a(jVar);
            }

            private a(i0 i0Var) {
                this.b = false;
                this.a = i0Var;
            }
        }

        @Deprecated
        public static ud.b a(Context context, String str, i0 i0Var) {
            a aVar = new a(i0Var);
            v.p(context, str).d(aVar);
            return aVar;
        }
    }

    public void a(String str) {
        ie.e.c(str);
        this.b.add(str);
    }

    public Rect b() {
        return this.k;
    }

    public m1<be.d> c() {
        return this.h;
    }

    public float d() {
        return (long) ((e() / this.n) * 1000.0f);
    }

    public float e() {
        return this.m - this.l;
    }

    public float f() {
        return this.m;
    }

    public Map<String, be.c> g() {
        return this.f;
    }

    public float h(float f) {
        return ie.j.i(this.l, this.m, f);
    }

    public float i() {
        return this.n;
    }

    public Map<String, a0> j() {
        float fE = ie.l.e();
        if (fE != this.e) {
            for (Map.Entry<String, a0> entry : this.d.entrySet()) {
                this.d.put(entry.getKey(), entry.getValue().a(this.e / fE));
            }
        }
        this.e = fE;
        return this.d;
    }

    public List<ee.e> k() {
        return this.j;
    }

    public be.h l(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            be.h hVar = this.g.get(i);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.p;
    }

    public j0 n() {
        return this.a;
    }

    public List<ee.e> o(String str) {
        return this.c.get(str);
    }

    public float p() {
        return this.l;
    }

    public ArrayList<String> q() {
        HashSet<String> hashSet = this.b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    public boolean r() {
        return this.o;
    }

    public boolean s() {
        return !this.d.isEmpty();
    }

    public void t(int i) {
        this.p += i;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<ee.e> it = this.j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().z("\t"));
        }
        return sb2.toString();
    }

    public void u(Rect rect, float f, float f2, float f3, List<ee.e> list, androidx.collection.b0<ee.e> b0Var, Map<String, List<ee.e>> map, Map<String, a0> map2, float f4, m1<be.d> m1Var, Map<String, be.c> map3, List<be.h> list2, int i, int i2) {
        this.k = rect;
        this.l = f;
        this.m = f2;
        this.n = f3;
        this.j = list;
        this.i = b0Var;
        this.c = map;
        this.d = map2;
        this.e = f4;
        this.h = m1Var;
        this.f = map3;
        this.g = list2;
        this.q = i;
        this.r = i2;
    }

    public ee.e v(long j) {
        return (ee.e) this.i.d(j);
    }

    public void w(boolean z) {
        this.o = z;
    }

    public void x(boolean z) {
        this.a.b(z);
    }
}
