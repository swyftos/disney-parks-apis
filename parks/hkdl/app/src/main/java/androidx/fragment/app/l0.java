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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f8249a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, j0> f8250b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f8251c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g0 f8252d;

    l0() {
    }

    void A(g0 g0Var) {
        this.f8252d = g0Var;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.f8251c.put(str, bundle) : this.f8251c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f8249a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f8249a) {
            this.f8249a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f8250b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f8250b.get(str) != null;
    }

    void d(int i6) {
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                j0Var.t(i6);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f8250b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (j0 j0Var : this.f8250b.values()) {
                printWriter.print(str);
                if (j0Var != null) {
                    Fragment fragmentK = j0Var.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f8249a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = this.f8249a.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        j0 j0Var = this.f8250b.get(str);
        if (j0Var != null) {
            return j0Var.k();
        }
        return null;
    }

    Fragment g(int i6) {
        for (int size = this.f8249a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f8249a.get(size);
            if (fragment != null && fragment.mFragmentId == i6) {
                return fragment;
            }
        }
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                Fragment fragmentK = j0Var.k();
                if (fragmentK.mFragmentId == i6) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f8249a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f8249a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                Fragment fragmentK = j0Var.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null && (fragmentFindFragmentByWho = j0Var.k().findFragmentByWho(str)) != null) {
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
        int iIndexOf = this.f8249a.indexOf(fragment);
        for (int i6 = iIndexOf - 1; i6 >= 0; i6--) {
            Fragment fragment2 = this.f8249a.get(i6);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f8249a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f8249a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<j0> k() {
        ArrayList arrayList = new ArrayList();
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                arrayList.add(j0Var);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                arrayList.add(j0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.f8251c;
    }

    j0 n(String str) {
        return this.f8250b.get(str);
    }

    List<Fragment> o() {
        ArrayList arrayList;
        if (this.f8249a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f8249a) {
            arrayList = new ArrayList(this.f8249a);
        }
        return arrayList;
    }

    g0 p() {
        return this.f8252d;
    }

    Bundle q(String str) {
        return this.f8251c.get(str);
    }

    void r(j0 j0Var) {
        Fragment fragmentK = j0Var.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f8250b.put(fragmentK.mWho, j0Var);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f8252d.E(fragmentK);
            } else {
                this.f8252d.O(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.S0(2)) {
            fragmentK.toString();
        }
    }

    void s(j0 j0Var) {
        Fragment fragmentK = j0Var.k();
        if (fragmentK.mRetainInstance) {
            this.f8252d.O(fragmentK);
        }
        if (this.f8250b.get(fragmentK.mWho) == j0Var && this.f8250b.put(fragmentK.mWho, null) != null && FragmentManager.S0(2)) {
            fragmentK.toString();
        }
    }

    void t() {
        Iterator<Fragment> it = this.f8249a.iterator();
        while (it.hasNext()) {
            j0 j0Var = this.f8250b.get(it.next().mWho);
            if (j0Var != null) {
                j0Var.m();
            }
        }
        for (j0 j0Var2 : this.f8250b.values()) {
            if (j0Var2 != null) {
                j0Var2.m();
                Fragment fragmentK = j0Var2.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f8251c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, j0Var2.r());
                    }
                    s(j0Var2);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f8249a) {
            this.f8249a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f8250b.clear();
    }

    void w(List<String> list) {
        this.f8249a.clear();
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
        this.f8251c.clear();
        this.f8251c.putAll(map);
    }

    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f8250b.size());
        for (j0 j0Var : this.f8250b.values()) {
            if (j0Var != null) {
                Fragment fragmentK = j0Var.k();
                B(fragmentK.mWho, j0Var.r());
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
        synchronized (this.f8249a) {
            try {
                if (this.f8249a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f8249a.size());
                for (Fragment fragment : this.f8249a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.S0(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
