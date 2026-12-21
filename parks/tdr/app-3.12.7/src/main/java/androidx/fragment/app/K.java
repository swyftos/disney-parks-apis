package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class K extends androidx.p013lifecycle.I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final androidx.lifecycle.K.b f18706k = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f18710g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, Fragment> f18707d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, K> f18708e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, androidx.p013lifecycle.M> f18709f = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18711h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18712i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18713j = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements androidx.lifecycle.K.b {
        a() {
        }

        @Override // androidx.lifecycle.K.b
        public <T extends androidx.p013lifecycle.I> T b(Class<T> cls) {
            return new K(true);
        }
    }

    K(boolean z10) {
        this.f18710g = z10;
    }

    static K C(androidx.p013lifecycle.M m10) {
        return (K) new androidx.p013lifecycle.K(m10, f18706k).a(K.class);
    }

    private void z(String str, boolean z10) {
        K k10 = this.f18708e.get(str);
        if (k10 != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(k10.f18708e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    k10.y((String) it.next(), true);
                }
            }
            k10.u();
            this.f18708e.remove(str);
        }
        androidx.p013lifecycle.M m10 = this.f18709f.get(str);
        if (m10 != null) {
            m10.a();
            this.f18709f.remove(str);
        }
    }

    Fragment A(String str) {
        return this.f18707d.get(str);
    }

    K B(Fragment fragment) {
        K k10 = this.f18708e.get(fragment.mWho);
        if (k10 != null) {
            return k10;
        }
        K k11 = new K(this.f18710g);
        this.f18708e.put(fragment.mWho, k11);
        return k11;
    }

    Collection<Fragment> D() {
        return new ArrayList(this.f18707d.values());
    }

    androidx.p013lifecycle.M E(Fragment fragment) {
        androidx.p013lifecycle.M m10 = this.f18709f.get(fragment.mWho);
        if (m10 != null) {
            return m10;
        }
        androidx.p013lifecycle.M m11 = new androidx.p013lifecycle.M();
        this.f18709f.put(fragment.mWho, m11);
        return m11;
    }

    boolean F() {
        return this.f18711h;
    }

    void G(Fragment fragment) {
        if (this.f18713j) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f18707d.remove(fragment.mWho) == null || !FragmentManager.P0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void H(boolean z10) {
        this.f18713j = z10;
    }

    boolean I(Fragment fragment) {
        if (this.f18707d.containsKey(fragment.mWho)) {
            return this.f18710g ? this.f18711h : !this.f18712i;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k10 = (K) obj;
            if (this.f18707d.equals(k10.f18707d) && this.f18708e.equals(k10.f18708e) && this.f18709f.equals(k10.f18709f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f18707d.hashCode() * 31) + this.f18708e.hashCode()) * 31) + this.f18709f.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f18707d.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f18708e.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f18709f.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // androidx.p013lifecycle.I
    protected void u() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f18711h = true;
    }

    void w(Fragment fragment) {
        if (this.f18713j) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f18707d.containsKey(fragment.mWho)) {
                return;
            }
            this.f18707d.put(fragment.mWho, fragment);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void x(Fragment fragment, boolean z10) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        z(fragment.mWho, z10);
    }

    void y(String str, boolean z10) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        z(str, z10);
    }
}
