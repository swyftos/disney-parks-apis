package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2302a extends Q implements FragmentManager.o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f18841t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f18842u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f18843v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f18844w;

    C2302a(FragmentManager fragmentManager) {
        super(fragmentManager.z0(), fragmentManager.C0() != null ? fragmentManager.C0().getContext().getClassLoader() : null);
        this.f18843v = -1;
        this.f18844w = false;
        this.f18841t = fragmentManager;
    }

    void A() {
        int size = this.f18743c.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q.a aVar = this.f18743c.get(i10);
            Fragment fragment = aVar.f18761b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f18844w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f18748h);
                fragment.setSharedElementNames(this.f18756p, this.f18757q);
            }
            switch (aVar.f18760a) {
                case 1:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, false);
                    this.f18841t.l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f18760a);
                case 3:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.l1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.M0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, false);
                    this.f18841t.D1(fragment);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.B(fragment);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, false);
                    this.f18841t.q(fragment);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f18841t.B1(fragment);
                    break;
                case 9:
                    this.f18841t.B1(null);
                    break;
                case 10:
                    aVar.f18767h = fragment.mMaxState;
                    this.f18841t.A1(fragment, aVar.f18768i);
                    break;
            }
        }
    }

    void B() {
        for (int size = this.f18743c.size() - 1; size >= 0; size--) {
            Q.a aVar = this.f18743c.get(size);
            Fragment fragment = aVar.f18761b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f18844w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.s1(this.f18748h));
                fragment.setSharedElementNames(this.f18757q, this.f18756p);
            }
            switch (aVar.f18760a) {
                case 1:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, true);
                    this.f18841t.l1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f18760a);
                case 3:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.l(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.D1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, true);
                    this.f18841t.M0(fragment);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.q(fragment);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fragment.setAnimations(aVar.f18763d, aVar.f18764e, aVar.f18765f, aVar.f18766g);
                    this.f18841t.x1(fragment, true);
                    this.f18841t.B(fragment);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f18841t.B1(null);
                    break;
                case 9:
                    this.f18841t.B1(fragment);
                    break;
                case 10:
                    aVar.f18768i = fragment.mMaxState;
                    this.f18841t.A1(fragment, aVar.f18767h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment C(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f18743c.size()) {
            Q.a aVar = this.f18743c.get(i10);
            int i11 = aVar.f18760a;
            if (i11 == 1) {
                arrayList.add(aVar.f18761b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f18761b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f18743c.add(i10, new Q.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            Q.a aVar2 = new Q.a(3, fragment4, true);
                            aVar2.f18763d = aVar.f18763d;
                            aVar2.f18765f = aVar.f18765f;
                            aVar2.f18764e = aVar.f18764e;
                            aVar2.f18766g = aVar.f18766g;
                            this.f18743c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f18743c.remove(i10);
                    i10--;
                } else {
                    aVar.f18760a = 1;
                    aVar.f18762c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f18761b);
                Fragment fragment5 = aVar.f18761b;
                if (fragment5 == fragment2) {
                    this.f18743c.add(i10, new Q.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f18761b);
            } else if (i11 == 8) {
                this.f18743c.add(i10, new Q.a(9, fragment2, true));
                aVar.f18762c = true;
                i10++;
                fragment2 = aVar.f18761b;
            }
            i10++;
        }
        return fragment2;
    }

    public String D() {
        return this.f18751k;
    }

    public void E() {
        if (this.f18759s != null) {
            for (int i10 = 0; i10 < this.f18759s.size(); i10++) {
                this.f18759s.get(i10).run();
            }
            this.f18759s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment F(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f18743c.size() - 1; size >= 0; size--) {
            Q.a aVar = this.f18743c.get(size);
            int i10 = aVar.f18760a;
            if (i10 == 1) {
                arrayList.remove(aVar.f18761b);
            } else if (i10 != 3) {
                switch (i10) {
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        arrayList.add(aVar.f18761b);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        arrayList.remove(aVar.f18761b);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f18761b;
                        break;
                    case 10:
                        aVar.f18768i = aVar.f18767h;
                        break;
                }
            } else {
                arrayList.add(aVar.f18761b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.o
    public boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f18749i) {
            return true;
        }
        this.f18841t.k(this);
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
        this.f18841t.g0(this, false);
    }

    @Override // androidx.fragment.app.Q
    public void l() {
        m();
        this.f18841t.g0(this, true);
    }

    @Override // androidx.fragment.app.Q
    void n(int i10, Fragment fragment, String str, int i11) {
        super.n(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f18841t;
    }

    @Override // androidx.fragment.app.Q
    public Q o(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f18841t) {
            return super.o(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.Q
    public Q t(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f18841t) {
            return super.t(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f18843v >= 0) {
            sb2.append(" #");
            sb2.append(this.f18843v);
        }
        if (this.f18751k != null) {
            sb2.append(" ");
            sb2.append(this.f18751k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    void v(int i10) {
        if (this.f18749i) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f18743c.size();
            for (int i11 = 0; i11 < size; i11++) {
                Q.a aVar = this.f18743c.get(i11);
                Fragment fragment = aVar.f18761b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f18761b + " to " + aVar.f18761b.mBackStackNesting);
                    }
                }
            }
        }
    }

    void w() {
        int size = this.f18743c.size() - 1;
        while (size >= 0) {
            Q.a aVar = this.f18743c.get(size);
            if (aVar.f18762c) {
                if (aVar.f18760a == 8) {
                    aVar.f18762c = false;
                    this.f18743c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f18761b.mContainerId;
                    aVar.f18760a = 2;
                    aVar.f18762c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        Q.a aVar2 = this.f18743c.get(i11);
                        if (aVar2.f18762c && aVar2.f18761b.mContainerId == i10) {
                            this.f18743c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int x(boolean z10, boolean z11) {
        if (this.f18842u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
            y("  ", printWriter);
            printWriter.close();
        }
        this.f18842u = true;
        if (this.f18749i) {
            this.f18843v = this.f18841t.o();
        } else {
            this.f18843v = -1;
        }
        if (z11) {
            this.f18841t.d0(this, z10);
        }
        return this.f18843v;
    }

    public void y(String str, PrintWriter printWriter) {
        z(str, printWriter, true);
    }

    public void z(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f18751k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f18843v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f18842u);
            if (this.f18748h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f18748h));
            }
            if (this.f18744d != 0 || this.f18745e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f18744d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f18745e));
            }
            if (this.f18746f != 0 || this.f18747g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f18746f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f18747g));
            }
            if (this.f18752l != 0 || this.f18753m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f18752l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f18753m);
            }
            if (this.f18754n != 0 || this.f18755o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f18754n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f18755o);
            }
        }
        if (this.f18743c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f18743c.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q.a aVar = this.f18743c.get(i10);
            switch (aVar.f18760a) {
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
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "DETACH";
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "ATTACH";
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f18760a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f18761b);
            if (z10) {
                if (aVar.f18763d != 0 || aVar.f18764e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f18763d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f18764e));
                }
                if (aVar.f18765f != 0 || aVar.f18766g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f18765f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f18766g));
                }
            }
        }
    }

    C2302a(C2302a c2302a) {
        super(c2302a.f18841t.z0(), c2302a.f18841t.C0() != null ? c2302a.f18841t.C0().getContext().getClassLoader() : null, c2302a);
        this.f18843v = -1;
        this.f18844w = false;
        this.f18841t = c2302a.f18841t;
        this.f18842u = c2302a.f18842u;
        this.f18843v = c2302a.f18843v;
        this.f18844w = c2302a.f18844w;
    }
}
