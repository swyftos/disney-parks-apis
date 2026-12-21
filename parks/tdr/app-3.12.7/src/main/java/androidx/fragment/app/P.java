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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f18737a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, O> f18738b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f18739c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private K f18740d;

    P() {
    }

    void A(K k10) {
        this.f18740d = k10;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.f18739c.put(str, bundle) : this.f18739c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f18737a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f18737a) {
            this.f18737a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f18738b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f18738b.get(str) != null;
    }

    void d(int i10) {
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                o10.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f18738b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (O o10 : this.f18738b.values()) {
                printWriter.print(str);
                if (o10 != null) {
                    Fragment fragmentK = o10.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f18737a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f18737a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        O o10 = this.f18738b.get(str);
        if (o10 != null) {
            return o10.k();
        }
        return null;
    }

    Fragment g(int i10) {
        for (int size = this.f18737a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f18737a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (fragmentK.mFragmentId == i10) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f18737a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f18737a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (O o10 : this.f18738b.values()) {
            if (o10 != null && (fragmentFindFragmentByWho = o10.k().findFragmentByWho(str)) != null) {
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
        int iIndexOf = this.f18737a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f18737a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f18737a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f18737a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<O> k() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                arrayList.add(o10);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                arrayList.add(o10.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.f18739c;
    }

    O n(String str) {
        return this.f18738b.get(str);
    }

    List<Fragment> o() {
        ArrayList arrayList;
        if (this.f18737a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f18737a) {
            arrayList = new ArrayList(this.f18737a);
        }
        return arrayList;
    }

    K p() {
        return this.f18740d;
    }

    Bundle q(String str) {
        return this.f18739c.get(str);
    }

    void r(O o10) {
        Fragment fragmentK = o10.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f18738b.put(fragmentK.mWho, o10);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f18740d.w(fragmentK);
            } else {
                this.f18740d.G(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(O o10) {
        Fragment fragmentK = o10.k();
        if (fragmentK.mRetainInstance) {
            this.f18740d.G(fragmentK);
        }
        if (this.f18738b.get(fragmentK.mWho) == o10 && this.f18738b.put(fragmentK.mWho, null) != null && FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        Iterator<Fragment> it = this.f18737a.iterator();
        while (it.hasNext()) {
            O o10 = this.f18738b.get(it.next().mWho);
            if (o10 != null) {
                o10.m();
            }
        }
        for (O o11 : this.f18738b.values()) {
            if (o11 != null) {
                o11.m();
                Fragment fragmentK = o11.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f18739c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, o11.q());
                    }
                    s(o11);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f18737a) {
            this.f18737a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f18738b.clear();
    }

    void w(List<String> list) {
        this.f18737a.clear();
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
        this.f18739c.clear();
        this.f18739c.putAll(map);
    }

    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f18738b.size());
        for (O o10 : this.f18738b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                B(fragmentK.mWho, o10.q());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> z() {
        synchronized (this.f18737a) {
            try {
                if (this.f18737a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f18737a.size());
                for (Fragment fragment : this.f18737a) {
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
