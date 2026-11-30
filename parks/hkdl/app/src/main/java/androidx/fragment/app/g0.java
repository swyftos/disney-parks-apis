package androidx.fragment.app;

import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class g0 extends r1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final u1.c f8218h = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8222d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Fragment> f8219a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, g0> f8220b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, w1> f8221c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8223e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8224f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8225g = false;

    class a implements u1.c {
        a() {
        }

        @Override // androidx.lifecycle.u1.c
        public <T extends r1> T create(Class<T> cls) {
            return new g0(true);
        }
    }

    g0(boolean z6) {
        this.f8222d = z6;
    }

    private void H(String str, boolean z6) {
        g0 g0Var = this.f8220b.get(str);
        if (g0Var != null) {
            if (z6) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(g0Var.f8220b.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g0Var.G((String) it.next(), true);
                }
            }
            g0Var.onCleared();
            this.f8220b.remove(str);
        }
        w1 w1Var = this.f8221c.get(str);
        if (w1Var != null) {
            w1Var.a();
            this.f8221c.remove(str);
        }
    }

    static g0 K(w1 w1Var) {
        return (g0) new u1(w1Var, f8218h).a(g0.class);
    }

    void E(Fragment fragment) {
        if (this.f8225g) {
            FragmentManager.S0(2);
        } else {
            if (this.f8219a.containsKey(fragment.mWho)) {
                return;
            }
            this.f8219a.put(fragment.mWho, fragment);
            if (FragmentManager.S0(2)) {
                fragment.toString();
            }
        }
    }

    void F(Fragment fragment, boolean z6) {
        if (FragmentManager.S0(3)) {
            Objects.toString(fragment);
        }
        H(fragment.mWho, z6);
    }

    void G(String str, boolean z6) {
        FragmentManager.S0(3);
        H(str, z6);
    }

    Fragment I(String str) {
        return this.f8219a.get(str);
    }

    g0 J(Fragment fragment) {
        g0 g0Var = this.f8220b.get(fragment.mWho);
        if (g0Var != null) {
            return g0Var;
        }
        g0 g0Var2 = new g0(this.f8222d);
        this.f8220b.put(fragment.mWho, g0Var2);
        return g0Var2;
    }

    Collection<Fragment> L() {
        return new ArrayList(this.f8219a.values());
    }

    w1 M(Fragment fragment) {
        w1 w1Var = this.f8221c.get(fragment.mWho);
        if (w1Var != null) {
            return w1Var;
        }
        w1 w1Var2 = new w1();
        this.f8221c.put(fragment.mWho, w1Var2);
        return w1Var2;
    }

    boolean N() {
        return this.f8223e;
    }

    void O(Fragment fragment) {
        if (this.f8225g) {
            FragmentManager.S0(2);
        } else {
            if (this.f8219a.remove(fragment.mWho) == null || !FragmentManager.S0(2)) {
                return;
            }
            fragment.toString();
        }
    }

    void P(boolean z6) {
        this.f8225g = z6;
    }

    boolean Q(Fragment fragment) {
        if (this.f8219a.containsKey(fragment.mWho)) {
            return this.f8222d ? this.f8223e : !this.f8224f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g0.class == obj.getClass()) {
            g0 g0Var = (g0) obj;
            if (this.f8219a.equals(g0Var.f8219a) && this.f8220b.equals(g0Var.f8220b) && this.f8221c.equals(g0Var.f8221c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f8219a.hashCode() * 31) + this.f8220b.hashCode()) * 31) + this.f8221c.hashCode();
    }

    @Override // androidx.p001lifecycle.r1
    protected void onCleared() {
        if (FragmentManager.S0(3)) {
            toString();
        }
        this.f8223e = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f8219a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f8220b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f8221c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
