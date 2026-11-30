package androidx.fragment.app;

import com.baidu.location.LocationClient;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class a extends m0 implements FragmentManager.k, FragmentManager.p {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f8153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f8154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f8155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f8156w;

    a(FragmentManager fragmentManager) {
        super(fragmentManager.C0(), fragmentManager.F0() != null ? fragmentManager.F0().getContext().getClassLoader() : null);
        this.f8155v = -1;
        this.f8156w = false;
        this.f8153t = fragmentManager;
    }

    @Override // androidx.fragment.app.m0
    public m0 B(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f8153t) {
            return super.B(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void C(int i6) {
        if (this.f8262i) {
            if (FragmentManager.S0(2)) {
                toString();
            }
            int size = this.f8256c.size();
            for (int i7 = 0; i7 < size; i7++) {
                m0.a aVar = this.f8256c.get(i7);
                Fragment fragment = aVar.f8274b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i6;
                    if (FragmentManager.S0(2)) {
                        Objects.toString(aVar.f8274b);
                        int i8 = aVar.f8274b.mBackStackNesting;
                    }
                }
            }
        }
    }

    void D() {
        int size = this.f8256c.size() - 1;
        while (size >= 0) {
            m0.a aVar = this.f8256c.get(size);
            if (aVar.f8275c) {
                if (aVar.f8273a == 8) {
                    aVar.f8275c = false;
                    this.f8256c.remove(size - 1);
                    size--;
                } else {
                    int i6 = aVar.f8274b.mContainerId;
                    aVar.f8273a = 2;
                    aVar.f8275c = false;
                    for (int i7 = size - 1; i7 >= 0; i7--) {
                        m0.a aVar2 = this.f8256c.get(i7);
                        if (aVar2.f8275c && aVar2.f8274b.mContainerId == i6) {
                            this.f8256c.remove(i7);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int E(boolean z6) {
        if (this.f8154u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.S0(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new s0("FragmentManager"));
            F("  ", printWriter);
            printWriter.close();
        }
        this.f8154u = true;
        if (this.f8262i) {
            this.f8155v = this.f8153t.o();
        } else {
            this.f8155v = -1;
        }
        this.f8153t.e0(this, z6);
        return this.f8155v;
    }

    public void F(String str, PrintWriter printWriter) {
        G(str, printWriter, true);
    }

    public void G(String str, PrintWriter printWriter, boolean z6) {
        String str2;
        if (z6) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f8264k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f8155v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f8154u);
            if (this.f8261h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f8261h));
            }
            if (this.f8257d != 0 || this.f8258e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8257d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8258e));
            }
            if (this.f8259f != 0 || this.f8260g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8259f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8260g));
            }
            if (this.f8265l != 0 || this.f8266m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8265l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f8266m);
            }
            if (this.f8267n != 0 || this.f8268o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8267n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f8268o);
            }
        }
        if (this.f8256c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f8256c.size();
        for (int i6 = 0; i6 < size; i6++) {
            m0.a aVar = this.f8256c.get(i6);
            switch (aVar.f8273a) {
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
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f8273a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i6);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f8274b);
            if (z6) {
                if (aVar.f8276d != 0 || aVar.f8277e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f8276d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f8277e));
                }
                if (aVar.f8278f != 0 || aVar.f8279g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f8278f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f8279g));
                }
            }
        }
    }

    void H() {
        int size = this.f8256c.size();
        for (int i6 = 0; i6 < size; i6++) {
            m0.a aVar = this.f8256c.get(i6);
            Fragment fragment = aVar.f8274b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f8156w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f8261h);
                fragment.setSharedElementNames(this.f8269p, this.f8270q);
            }
            switch (aVar.f8273a) {
                case 1:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, false);
                    this.f8153t.k(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f8273a);
                case 3:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.u1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.P0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, false);
                    this.f8153t.O1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.C(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, false);
                    this.f8153t.q(fragment);
                    break;
                case 8:
                    this.f8153t.M1(fragment);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    this.f8153t.M1(null);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    this.f8153t.L1(fragment, aVar.f8281i);
                    break;
            }
        }
    }

    void I() {
        for (int size = this.f8256c.size() - 1; size >= 0; size--) {
            m0.a aVar = this.f8256c.get(size);
            Fragment fragment = aVar.f8274b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f8156w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.C1(this.f8261h));
                fragment.setSharedElementNames(this.f8270q, this.f8269p);
            }
            switch (aVar.f8273a) {
                case 1:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, true);
                    this.f8153t.u1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f8273a);
                case 3:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.k(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.O1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, true);
                    this.f8153t.P0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.q(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f8276d, aVar.f8277e, aVar.f8278f, aVar.f8279g);
                    this.f8153t.I1(fragment, true);
                    this.f8153t.C(fragment);
                    break;
                case 8:
                    this.f8153t.M1(null);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    this.f8153t.M1(fragment);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    this.f8153t.L1(fragment, aVar.f8280h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment J(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i6 = 0;
        while (i6 < this.f8256c.size()) {
            m0.a aVar = this.f8256c.get(i6);
            int i7 = aVar.f8273a;
            if (i7 == 1) {
                arrayList.add(aVar.f8274b);
            } else if (i7 == 2) {
                Fragment fragment3 = aVar.f8274b;
                int i8 = fragment3.mContainerId;
                boolean z6 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i8) {
                        if (fragment4 == fragment3) {
                            z6 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f8256c.add(i6, new m0.a(9, fragment4, true));
                                i6++;
                                fragment2 = null;
                            }
                            m0.a aVar2 = new m0.a(3, fragment4, true);
                            aVar2.f8276d = aVar.f8276d;
                            aVar2.f8278f = aVar.f8278f;
                            aVar2.f8277e = aVar.f8277e;
                            aVar2.f8279g = aVar.f8279g;
                            this.f8256c.add(i6, aVar2);
                            arrayList.remove(fragment4);
                            i6++;
                        }
                    }
                }
                if (z6) {
                    this.f8256c.remove(i6);
                    i6--;
                } else {
                    aVar.f8273a = 1;
                    aVar.f8275c = true;
                    arrayList.add(fragment3);
                }
            } else if (i7 == 3 || i7 == 6) {
                arrayList.remove(aVar.f8274b);
                Fragment fragment5 = aVar.f8274b;
                if (fragment5 == fragment2) {
                    this.f8256c.add(i6, new m0.a(9, fragment5));
                    i6++;
                    fragment2 = null;
                }
            } else if (i7 == 7) {
                arrayList.add(aVar.f8274b);
            } else if (i7 == 8) {
                this.f8256c.add(i6, new m0.a(9, fragment2, true));
                aVar.f8275c = true;
                i6++;
                fragment2 = aVar.f8274b;
            }
            i6++;
        }
        return fragment2;
    }

    public String K() {
        return this.f8264k;
    }

    public void L() {
        if (this.f8272s != null) {
            for (int i6 = 0; i6 < this.f8272s.size(); i6++) {
                this.f8272s.get(i6).run();
            }
            this.f8272s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment M(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f8256c.size() - 1; size >= 0; size--) {
            m0.a aVar = this.f8256c.get(size);
            int i6 = aVar.f8273a;
            if (i6 == 1) {
                arrayList.remove(aVar.f8274b);
            } else if (i6 != 3) {
                switch (i6) {
                    case 6:
                        arrayList.add(aVar.f8274b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f8274b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        fragment = aVar.f8274b;
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        aVar.f8281i = aVar.f8280h;
                        break;
                }
            } else {
                arrayList.add(aVar.f8274b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.p
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.S0(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f8262i) {
            return true;
        }
        this.f8153t.j(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public int getId() {
        return this.f8155v;
    }

    @Override // androidx.fragment.app.m0
    public int k() {
        return E(false);
    }

    @Override // androidx.fragment.app.m0
    public int l() {
        return E(true);
    }

    @Override // androidx.fragment.app.m0
    public void m() {
        q();
        this.f8153t.h0(this, false);
    }

    @Override // androidx.fragment.app.m0
    public void n() {
        q();
        this.f8153t.h0(this, true);
    }

    @Override // androidx.fragment.app.m0
    public m0 p(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f8153t) {
            return super.p(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m0
    void r(int i6, Fragment fragment, String str, int i7) {
        super.r(i6, fragment, str, i7);
        fragment.mFragmentManager = this.f8153t;
    }

    @Override // androidx.fragment.app.m0
    public m0 s(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f8153t) {
            return super.s(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m0
    public boolean t() {
        return this.f8256c.isEmpty();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f8155v >= 0) {
            sb.append(" #");
            sb.append(this.f8155v);
        }
        if (this.f8264k != null) {
            sb.append(" ");
            sb.append(this.f8264k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.m0
    public m0 u(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f8153t) {
            return super.u(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.m0
    public m0 y(Fragment fragment, androidx.lifecycle.u.b bVar) {
        if (fragment.mFragmentManager != this.f8153t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f8153t);
        }
        if (bVar == androidx.lifecycle.u.b.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != androidx.lifecycle.u.b.DESTROYED) {
            return super.y(fragment, bVar);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.m0
    public m0 z(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f8153t) {
            return super.z(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    a(a aVar) {
        super(aVar.f8153t.C0(), aVar.f8153t.F0() != null ? aVar.f8153t.F0().getContext().getClassLoader() : null, aVar);
        this.f8155v = -1;
        this.f8156w = false;
        this.f8153t = aVar.f8153t;
        this.f8154u = aVar.f8154u;
        this.f8155v = aVar.f8155v;
        this.f8156w = aVar.f8156w;
    }
}
