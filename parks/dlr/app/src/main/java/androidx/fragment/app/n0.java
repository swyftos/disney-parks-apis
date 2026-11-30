package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class n0 {
    private final v a;
    private final ClassLoader b;
    ArrayList<a> c;
    int d;
    int e;
    int f;
    int g;
    int h;
    boolean i;
    boolean j;
    String k;
    int l;
    CharSequence m;
    int n;
    CharSequence o;
    ArrayList<String> p;
    ArrayList<String> q;
    boolean r;
    ArrayList<Runnable> s;

    static final class a {
        int a;
        Fragment b;
        boolean c;
        int d;
        int e;
        int f;
        int g;
        androidx.lifecycle.u.b h;
        androidx.lifecycle.u.b i;

        a() {
        }

        a(int i, Fragment fragment) {
            this.a = i;
            this.b = fragment;
            this.c = false;
            androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
            this.h = bVar;
            this.i = bVar;
        }

        a(int i, Fragment fragment, boolean z) {
            this.a = i;
            this.b = fragment;
            this.c = z;
            androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
            this.h = bVar;
            this.i = bVar;
        }

        a(int i, Fragment fragment, androidx.lifecycle.u.b bVar) {
            this.a = i;
            this.b = fragment;
            this.c = false;
            this.h = fragment.mMaxState;
            this.i = bVar;
        }

        a(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
        }
    }

    n0(v vVar, ClassLoader classLoader) {
        this.c = new ArrayList<>();
        this.j = true;
        this.r = false;
        this.a = vVar;
        this.b = classLoader;
    }

    private Fragment o(Class<? extends Fragment> cls, Bundle bundle) {
        v vVar = this.a;
        if (vVar == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = this.b;
        if (classLoader == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentA = vVar.a(classLoader, cls.getName());
        if (bundle != null) {
            fragmentA.setArguments(bundle);
        }
        return fragmentA;
    }

    public n0 A(Fragment fragment) {
        g(new a(8, fragment));
        return this;
    }

    public n0 B(boolean z) {
        this.r = z;
        return this;
    }

    public n0 C(Fragment fragment) {
        g(new a(5, fragment));
        return this;
    }

    public n0 b(int i, Fragment fragment) {
        r(i, fragment, null, 1);
        return this;
    }

    public n0 c(int i, Fragment fragment, String str) {
        r(i, fragment, str, 1);
        return this;
    }

    public final n0 d(int i, Class<? extends Fragment> cls, Bundle bundle, String str) {
        return c(i, o(cls, bundle), str);
    }

    n0 e(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    public n0 f(Fragment fragment, String str) {
        r(0, fragment, str, 1);
        return this;
    }

    void g(a aVar) {
        this.c.add(aVar);
        aVar.d = this.d;
        aVar.e = this.e;
        aVar.f = this.f;
        aVar.g = this.g;
    }

    public n0 h(View view, String str) {
        if (!o0.f()) {
            return this;
        }
        String strI = androidx.core.view.r0.I(view);
        if (strI == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.p == null) {
            this.p = new ArrayList<>();
            this.q = new ArrayList<>();
        } else {
            if (this.q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.p.contains(strI)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strI + "' has already been added to the transaction.");
            }
        }
        this.p.add(strI);
        this.q.add(str);
        return this;
    }

    public n0 i(String str) {
        if (!this.j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.i = true;
        this.k = str;
        return this;
    }

    public n0 j(Fragment fragment) {
        g(new a(7, fragment));
        return this;
    }

    public abstract int k();

    public abstract int l();

    public abstract void m();

    public abstract void n();

    public n0 p(Fragment fragment) {
        g(new a(6, fragment));
        return this;
    }

    public n0 q() {
        if (this.i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.j = false;
        return this;
    }

    void r(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            s5.c.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        g(new a(i2, fragment));
    }

    public n0 s(Fragment fragment) {
        g(new a(4, fragment));
        return this;
    }

    public abstract boolean t();

    public n0 u(Fragment fragment) {
        g(new a(3, fragment));
        return this;
    }

    public n0 v(int i, Fragment fragment) {
        return w(i, fragment, null);
    }

    public n0 w(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        r(i, fragment, str, 2);
        return this;
    }

    public n0 x(Runnable runnable) {
        q();
        if (this.s == null) {
            this.s = new ArrayList<>();
        }
        this.s.add(runnable);
        return this;
    }

    public n0 y(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        return this;
    }

    public n0 z(Fragment fragment, androidx.lifecycle.u.b bVar) {
        g(new a(10, fragment, bVar));
        return this;
    }

    n0(v vVar, ClassLoader classLoader, n0 n0Var) {
        this(vVar, classLoader);
        Iterator<a> it = n0Var.c.iterator();
        while (it.hasNext()) {
            this.c.add(new a(it.next()));
        }
        this.d = n0Var.d;
        this.e = n0Var.e;
        this.f = n0Var.f;
        this.g = n0Var.g;
        this.h = n0Var.h;
        this.i = n0Var.i;
        this.j = n0Var.j;
        this.k = n0Var.k;
        this.n = n0Var.n;
        this.o = n0Var.o;
        this.l = n0Var.l;
        this.m = n0Var.m;
        if (n0Var.p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.p = arrayList;
            arrayList.addAll(n0Var.p);
        }
        if (n0Var.q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.q = arrayList2;
            arrayList2.addAll(n0Var.q);
        }
        this.r = n0Var.r;
    }
}
