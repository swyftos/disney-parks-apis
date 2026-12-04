package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f9385a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, O> f9386b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f9387c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private K f9388d;

    P() {
    }

    void A(K k5) {
        this.f9388d = k5;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.f9387c.put(str, bundle) : this.f9387c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f9385a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f9385a) {
            this.f9385a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f9386b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f9386b.get(str) != null;
    }

    void d(int i5) {
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                o5.s(i5);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f9386b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (O o5 : this.f9386b.values()) {
                printWriter.print(str);
                if (o5 != null) {
                    Fragment fragmentK = o5.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f9385a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i5 = 0; i5 < size; i5++) {
                Fragment fragment = this.f9385a.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        O o5 = this.f9386b.get(str);
        if (o5 != null) {
            return o5.k();
        }
        return null;
    }

    Fragment g(int i5) {
        for (int size = this.f9385a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f9385a.get(size);
            if (fragment != null && fragment.mFragmentId == i5) {
                return fragment;
            }
        }
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                Fragment fragmentK = o5.k();
                if (fragmentK.mFragmentId == i5) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f9385a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f9385a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                Fragment fragmentK = o5.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (O o5 : this.f9386b.values()) {
            if (o5 != null && (fragmentFindFragmentByWho = o5.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f9385a.indexOf(fragment);
        for (int i5 = iIndexOf - 1; i5 >= 0; i5--) {
            Fragment fragment2 = this.f9385a.get(i5);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f9385a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f9385a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<O> k() {
        ArrayList arrayList = new ArrayList();
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                arrayList.add(o5);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                arrayList.add(o5.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.f9387c;
    }

    O n(String str) {
        return this.f9386b.get(str);
    }

    List<Fragment> o() {
        ArrayList arrayList;
        if (this.f9385a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f9385a) {
            arrayList = new ArrayList(this.f9385a);
        }
        return arrayList;
    }

    K p() {
        return this.f9388d;
    }

    Bundle q(String str) {
        return this.f9387c.get(str);
    }

    void r(O o5) {
        Fragment fragmentK = o5.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f9386b.put(fragmentK.mWho, o5);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f9388d.w(fragmentK);
            } else {
                this.f9388d.G(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(O o5) {
        Fragment fragmentK = o5.k();
        if (fragmentK.mRetainInstance) {
            this.f9388d.G(fragmentK);
        }
        if (this.f9386b.get(fragmentK.mWho) == o5 && this.f9386b.put(fragmentK.mWho, null) != null && FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        Iterator<Fragment> it = this.f9385a.iterator();
        while (it.hasNext()) {
            O o5 = this.f9386b.get(it.next().mWho);
            if (o5 != null) {
                o5.m();
            }
        }
        for (O o6 : this.f9386b.values()) {
            if (o6 != null) {
                o6.m();
                Fragment fragmentK = o6.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f9387c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, o6.q());
                    }
                    s(o6);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f9385a) {
            this.f9385a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f9386b.clear();
    }

    void w(List<String> list) {
        this.f9385a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    void x(HashMap<String, Bundle> map) {
        this.f9387c.clear();
        this.f9387c.putAll(map);
    }

    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f9386b.size());
        for (O o5 : this.f9386b.values()) {
            if (o5 != null) {
                Fragment fragmentK = o5.k();
                B(fragmentK.mWho, o5.q());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> z() {
        synchronized (this.f9385a) {
            try {
                if (this.f9385a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f9385a.size());
                for (Fragment fragment : this.f9385a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
