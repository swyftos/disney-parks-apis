package androidx.fragment.app;

import androidx.view.r1;
import androidx.view.u1;
import androidx.view.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g0 extends r1 {
    private static final u1.c h = new a();
    private final boolean d;
    private final HashMap<String, Fragment> a = new HashMap<>();
    private final HashMap<String, g0> b = new HashMap<>();
    private final HashMap<String, w1> c = new HashMap<>();
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;

    class a implements u1.c {
        a() {
        }

        @Override // androidx.lifecycle.u1.c
        public <T extends r1> T create(Class<T> cls) {
            return new g0(true);
        }
    }

    g0(boolean z) {
        this.d = z;
    }

    private void u(String str, boolean z) {
        g0 g0Var = this.b.get(str);
        if (g0Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(g0Var.b.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g0Var.t((String) it.next(), true);
                }
            }
            g0Var.onCleared();
            this.b.remove(str);
        }
        w1 w1Var = this.c.get(str);
        if (w1Var != null) {
            w1Var.a();
            this.c.remove(str);
        }
    }

    static g0 x(w1 w1Var) {
        return (g0) new u1(w1Var, h).a(g0.class);
    }

    boolean A() {
        return this.e;
    }

    void B(Fragment fragment) {
        if (this.g) {
            FragmentManager.S0(2);
        } else {
            if (this.a.remove(fragment.mWho) == null || !FragmentManager.S0(2)) {
                return;
            }
            fragment.toString();
        }
    }

    void C(boolean z) {
        this.g = z;
    }

    boolean D(Fragment fragment) {
        if (this.a.containsKey(fragment.mWho)) {
            return this.d ? this.e : !this.f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g0.class == obj.getClass()) {
            g0 g0Var = (g0) obj;
            if (this.a.equals(g0Var.a) && this.b.equals(g0Var.b) && this.c.equals(g0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @Override // androidx.view.r1
    protected void onCleared() {
        if (FragmentManager.S0(3)) {
            toString();
        }
        this.e = true;
    }

    void r(Fragment fragment) {
        if (this.g) {
            FragmentManager.S0(2);
        } else {
            if (this.a.containsKey(fragment.mWho)) {
                return;
            }
            this.a.put(fragment.mWho, fragment);
            if (FragmentManager.S0(2)) {
                fragment.toString();
            }
        }
    }

    void s(Fragment fragment, boolean z) {
        if (FragmentManager.S0(3)) {
            Objects.toString(fragment);
        }
        u(fragment.mWho, z);
    }

    void t(String str, boolean z) {
        FragmentManager.S0(3);
        u(str, z);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    Fragment v(String str) {
        return this.a.get(str);
    }

    g0 w(Fragment fragment) {
        g0 g0Var = this.b.get(fragment.mWho);
        if (g0Var != null) {
            return g0Var;
        }
        g0 g0Var2 = new g0(this.d);
        this.b.put(fragment.mWho, g0Var2);
        return g0Var2;
    }

    Collection<Fragment> y() {
        return new ArrayList(this.a.values());
    }

    w1 z(Fragment fragment) {
        w1 w1Var = this.c.get(fragment.mWho);
        if (w1Var != null) {
            return w1Var;
        }
        w1 w1Var2 = new w1();
        this.c.put(fragment.mWho, w1Var2);
        return w1Var2;
    }
}
