package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class K extends androidx.p005lifecycle.I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final androidx.lifecycle.K.b f9354k = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9358g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, Fragment> f9355d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, K> f9356e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, androidx.p005lifecycle.M> f9357f = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9359h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9360i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9361j = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements androidx.lifecycle.K.b {
        a() {
        }

        @Override // androidx.lifecycle.K.b
        public <T extends androidx.p005lifecycle.I> T a(Class<T> cls) {
            return new K(true);
        }
    }

    K(boolean z4) {
        this.f9358g = z4;
    }

    static K C(androidx.p005lifecycle.M m5) {
        return (K) new androidx.p005lifecycle.K(m5, f9354k).a(K.class);
    }

    private void z(String str, boolean z4) {
        K k5 = this.f9356e.get(str);
        if (k5 != null) {
            if (z4) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(k5.f9356e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    k5.y((String) it.next(), true);
                }
            }
            k5.u();
            this.f9356e.remove(str);
        }
        androidx.p005lifecycle.M m5 = this.f9357f.get(str);
        if (m5 != null) {
            m5.a();
            this.f9357f.remove(str);
        }
    }

    Fragment A(String str) {
        return this.f9355d.get(str);
    }

    K B(Fragment fragment) {
        K k5 = this.f9356e.get(fragment.mWho);
        if (k5 != null) {
            return k5;
        }
        K k6 = new K(this.f9358g);
        this.f9356e.put(fragment.mWho, k6);
        return k6;
    }

    Collection<Fragment> D() {
        return new ArrayList(this.f9355d.values());
    }

    androidx.p005lifecycle.M E(Fragment fragment) {
        androidx.p005lifecycle.M m5 = this.f9357f.get(fragment.mWho);
        if (m5 != null) {
            return m5;
        }
        androidx.p005lifecycle.M m6 = new androidx.p005lifecycle.M();
        this.f9357f.put(fragment.mWho, m6);
        return m6;
    }

    boolean F() {
        return this.f9359h;
    }

    void G(Fragment fragment) {
        if (this.f9361j) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f9355d.remove(fragment.mWho) == null || !FragmentManager.P0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void H(boolean z4) {
        this.f9361j = z4;
    }

    boolean I(Fragment fragment) {
        if (this.f9355d.containsKey(fragment.mWho)) {
            return this.f9358g ? this.f9359h : !this.f9360i;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k5 = (K) obj;
            if (this.f9355d.equals(k5.f9355d) && this.f9356e.equals(k5.f9356e) && this.f9357f.equals(k5.f9357f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f9355d.hashCode() * 31) + this.f9356e.hashCode()) * 31) + this.f9357f.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f9355d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f9356e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f9357f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.p005lifecycle.I
    protected void u() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f9359h = true;
    }

    void w(Fragment fragment) {
        if (this.f9361j) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f9355d.containsKey(fragment.mWho)) {
                return;
            }
            this.f9355d.put(fragment.mWho, fragment);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void x(Fragment fragment, boolean z4) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        z(fragment.mWho, z4);
    }

    void y(String str, boolean z4) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        z(str, z4);
    }
}
