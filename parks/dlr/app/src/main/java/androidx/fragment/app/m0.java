package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class m0 {
    private final ArrayList<Fragment> a = new ArrayList<>();
    private final HashMap<String, k0> b = new HashMap<>();
    private final HashMap<String, Bundle> c = new HashMap<>();
    private g0 d;

    m0() {
    }

    void A(g0 g0Var) {
        this.d = g0Var;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.c.put(str, bundle) : this.c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.b.get(str) != null;
    }

    void d(int i) {
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                k0Var.t(i);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (k0 k0Var : this.b.values()) {
                printWriter.print(str);
                if (k0Var != null) {
                    Fragment fragmentK = k0Var.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = this.a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        k0 k0Var = this.b.get(str);
        if (k0Var != null) {
            return k0Var.k();
        }
        return null;
    }

    Fragment g(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.a.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                Fragment fragmentK = k0Var.k();
                if (fragmentK.mFragmentId == i) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                Fragment fragmentK = k0Var.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null && (fragmentFindFragmentByWho = k0Var.k().findFragmentByWho(str)) != null) {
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
        int iIndexOf = this.a.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.a.get(i);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.a.size()) {
                return -1;
            }
            Fragment fragment3 = this.a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<k0> k() {
        ArrayList arrayList = new ArrayList();
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                arrayList.add(k0Var);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                arrayList.add(k0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.c;
    }

    k0 n(String str) {
        return this.b.get(str);
    }

    List<Fragment> o() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    g0 p() {
        return this.d;
    }

    Bundle q(String str) {
        return this.c.get(str);
    }

    void r(k0 k0Var) {
        Fragment fragmentK = k0Var.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.b.put(fragmentK.mWho, k0Var);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.d.r(fragmentK);
            } else {
                this.d.B(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.S0(2)) {
            fragmentK.toString();
        }
    }

    void s(k0 k0Var) {
        Fragment fragmentK = k0Var.k();
        if (fragmentK.mRetainInstance) {
            this.d.B(fragmentK);
        }
        if (this.b.get(fragmentK.mWho) == k0Var && this.b.put(fragmentK.mWho, null) != null && FragmentManager.S0(2)) {
            fragmentK.toString();
        }
    }

    void t() {
        Iterator<Fragment> it = this.a.iterator();
        while (it.hasNext()) {
            k0 k0Var = this.b.get(it.next().mWho);
            if (k0Var != null) {
                k0Var.m();
            }
        }
        for (k0 k0Var2 : this.b.values()) {
            if (k0Var2 != null) {
                k0Var2.m();
                Fragment fragmentK = k0Var2.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, k0Var2.r());
                    }
                    s(k0Var2);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.a) {
            this.a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.b.clear();
    }

    void w(List<String> list) {
        this.a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.S0(2)) {
                    fragmentF.toString();
                }
                a(fragmentF);
            }
        }
    }

    void x(HashMap<String, Bundle> map) {
        this.c.clear();
        this.c.putAll(map);
    }

    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.b.size());
        for (k0 k0Var : this.b.values()) {
            if (k0Var != null) {
                Fragment fragmentK = k0Var.k();
                B(fragmentK.mWho, k0Var.r());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.S0(2)) {
                    fragmentK.toString();
                    Objects.toString(fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> z() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.a.size());
                for (Fragment fragment : this.a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.S0(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
