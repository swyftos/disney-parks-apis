package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0829a extends Q implements FragmentManager.o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f9489t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f9490u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f9491v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f9492w;

    C0829a(FragmentManager fragmentManager) {
        super(fragmentManager.z0(), fragmentManager.C0() != null ? fragmentManager.C0().getContext().getClassLoader() : null);
        this.f9491v = -1;
        this.f9492w = false;
        this.f9489t = fragmentManager;
    }

    void A() {
        int size = this.f9391c.size();
        for (int i5 = 0; i5 < size; i5++) {
            Q.a aVar = this.f9391c.get(i5);
            Fragment fragment = aVar.f9409b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f9492w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f9396h);
                fragment.setSharedElementNames(this.f9404p, this.f9405q);
            }
            switch (aVar.f9408a) {
                case 1:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, false);
                    this.f9489t.l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f9408a);
                case 3:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.l1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.M0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, false);
                    this.f9489t.D1(fragment);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.B(fragment);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, false);
                    this.f9489t.q(fragment);
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f9489t.B1(fragment);
                    break;
                case 9:
                    this.f9489t.B1(null);
                    break;
                case 10:
                    aVar.f9415h = fragment.mMaxState;
                    this.f9489t.A1(fragment, aVar.f9416i);
                    break;
            }
        }
    }

    void B() {
        for (int size = this.f9391c.size() - 1; size >= 0; size--) {
            Q.a aVar = this.f9391c.get(size);
            Fragment fragment = aVar.f9409b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f9492w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.s1(this.f9396h));
                fragment.setSharedElementNames(this.f9405q, this.f9404p);
            }
            switch (aVar.f9408a) {
                case 1:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, true);
                    this.f9489t.l1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f9408a);
                case 3:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.l(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.D1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, true);
                    this.f9489t.M0(fragment);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.q(fragment);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fragment.setAnimations(aVar.f9411d, aVar.f9412e, aVar.f9413f, aVar.f9414g);
                    this.f9489t.x1(fragment, true);
                    this.f9489t.B(fragment);
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f9489t.B1(null);
                    break;
                case 9:
                    this.f9489t.B1(fragment);
                    break;
                case 10:
                    aVar.f9416i = fragment.mMaxState;
                    this.f9489t.A1(fragment, aVar.f9415h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment C(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i5 = 0;
        while (i5 < this.f9391c.size()) {
            Q.a aVar = this.f9391c.get(i5);
            int i6 = aVar.f9408a;
            if (i6 == 1) {
                arrayList.add(aVar.f9409b);
            } else if (i6 == 2) {
                Fragment fragment3 = aVar.f9409b;
                int i7 = fragment3.mContainerId;
                boolean z4 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i7) {
                        if (fragment4 == fragment3) {
                            z4 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f9391c.add(i5, new Q.a(9, fragment4, true));
                                i5++;
                                fragment2 = null;
                            }
                            Q.a aVar2 = new Q.a(3, fragment4, true);
                            aVar2.f9411d = aVar.f9411d;
                            aVar2.f9413f = aVar.f9413f;
                            aVar2.f9412e = aVar.f9412e;
                            aVar2.f9414g = aVar.f9414g;
                            this.f9391c.add(i5, aVar2);
                            arrayList.remove(fragment4);
                            i5++;
                        }
                    }
                }
                if (z4) {
                    this.f9391c.remove(i5);
                    i5--;
                } else {
                    aVar.f9408a = 1;
                    aVar.f9410c = true;
                    arrayList.add(fragment3);
                }
            } else if (i6 == 3 || i6 == 6) {
                arrayList.remove(aVar.f9409b);
                Fragment fragment5 = aVar.f9409b;
                if (fragment5 == fragment2) {
                    this.f9391c.add(i5, new Q.a(9, fragment5));
                    i5++;
                    fragment2 = null;
                }
            } else if (i6 == 7) {
                arrayList.add(aVar.f9409b);
            } else if (i6 == 8) {
                this.f9391c.add(i5, new Q.a(9, fragment2, true));
                aVar.f9410c = true;
                i5++;
                fragment2 = aVar.f9409b;
            }
            i5++;
        }
        return fragment2;
    }

    public String D() {
        return this.f9399k;
    }

    public void E() {
        if (this.f9407s != null) {
            for (int i5 = 0; i5 < this.f9407s.size(); i5++) {
                this.f9407s.get(i5).run();
            }
            this.f9407s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment F(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f9391c.size() - 1; size >= 0; size--) {
            Q.a aVar = this.f9391c.get(size);
            int i5 = aVar.f9408a;
            if (i5 == 1) {
                arrayList.remove(aVar.f9409b);
            } else if (i5 != 3) {
                switch (i5) {
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        arrayList.add(aVar.f9409b);
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        arrayList.remove(aVar.f9409b);
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f9409b;
                        break;
                    case 10:
                        aVar.f9416i = aVar.f9415h;
                        break;
                }
            } else {
                arrayList.add(aVar.f9409b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.o
    public boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f9397i) {
            return true;
        }
        this.f9489t.k(this);
        return true;
    }

    @Override // androidx.fragment.app.Q
    public int i() {
        return x(false, true);
    }

    @Override // androidx.fragment.app.Q
    public int j() {
        return x(true, true);
    }

    @Override // androidx.fragment.app.Q
    public void k() {
        m();
        this.f9489t.g0(this, false);
    }

    @Override // androidx.fragment.app.Q
    public void l() {
        m();
        this.f9489t.g0(this, true);
    }

    @Override // androidx.fragment.app.Q
    void n(int i5, Fragment fragment, String str, int i6) {
        super.n(i5, fragment, str, i6);
        fragment.mFragmentManager = this.f9489t;
    }

    @Override // androidx.fragment.app.Q
    public Q o(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f9489t) {
            return super.o(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.Q
    public Q t(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f9489t) {
            return super.t(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f9491v >= 0) {
            sb.append(" #");
            sb.append(this.f9491v);
        }
        if (this.f9399k != null) {
            sb.append(" ");
            sb.append(this.f9399k);
        }
        sb.append("}");
        return sb.toString();
    }

    void v(int i5) {
        if (this.f9397i) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i5);
            }
            int size = this.f9391c.size();
            for (int i6 = 0; i6 < size; i6++) {
                Q.a aVar = this.f9391c.get(i6);
                Fragment fragment = aVar.f9409b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i5;
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f9409b + " to " + aVar.f9409b.mBackStackNesting);
                    }
                }
            }
        }
    }

    void w() {
        int size = this.f9391c.size() - 1;
        while (size >= 0) {
            Q.a aVar = this.f9391c.get(size);
            if (aVar.f9410c) {
                if (aVar.f9408a == 8) {
                    aVar.f9410c = false;
                    this.f9391c.remove(size - 1);
                    size--;
                } else {
                    int i5 = aVar.f9409b.mContainerId;
                    aVar.f9408a = 2;
                    aVar.f9410c = false;
                    for (int i6 = size - 1; i6 >= 0; i6--) {
                        Q.a aVar2 = this.f9391c.get(i6);
                        if (aVar2.f9410c && aVar2.f9409b.mContainerId == i5) {
                            this.f9391c.remove(i6);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int x(boolean z4, boolean z5) {
        if (this.f9490u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
            y("  ", printWriter);
            printWriter.close();
        }
        this.f9490u = true;
        if (this.f9397i) {
            this.f9491v = this.f9489t.o();
        } else {
            this.f9491v = -1;
        }
        if (z5) {
            this.f9489t.d0(this, z4);
        }
        return this.f9491v;
    }

    public void y(String str, PrintWriter printWriter) {
        z(str, printWriter, true);
    }

    public void z(String str, PrintWriter printWriter, boolean z4) {
        String str2;
        if (z4) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f9399k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f9491v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f9490u);
            if (this.f9396h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f9396h));
            }
            if (this.f9392d != 0 || this.f9393e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f9392d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f9393e));
            }
            if (this.f9394f != 0 || this.f9395g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f9394f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f9395g));
            }
            if (this.f9400l != 0 || this.f9401m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f9400l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f9401m);
            }
            if (this.f9402n != 0 || this.f9403o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f9402n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f9403o);
            }
        }
        if (this.f9391c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f9391c.size();
        for (int i5 = 0; i5 < size; i5++) {
            Q.a aVar = this.f9391c.get(i5);
            switch (aVar.f9408a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "DETACH";
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "ATTACH";
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f9408a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i5);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f9409b);
            if (z4) {
                if (aVar.f9411d != 0 || aVar.f9412e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f9411d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f9412e));
                }
                if (aVar.f9413f != 0 || aVar.f9414g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f9413f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f9414g));
                }
            }
        }
    }

    C0829a(C0829a c0829a) {
        super(c0829a.f9489t.z0(), c0829a.f9489t.C0() != null ? c0829a.f9489t.C0().getContext().getClassLoader() : null, c0829a);
        this.f9491v = -1;
        this.f9492w = false;
        this.f9489t = c0829a.f9489t;
        this.f9490u = c0829a.f9490u;
        this.f9491v = c0829a.f9491v;
        this.f9492w = c0829a.f9492w;
    }
}
