package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f8254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f8255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f8256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f8259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f8260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f8261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f8263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f8264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f8266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f8267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f8268o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f8269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f8270q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f8271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f8272s;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f8274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.lifecycle.u.b f8280h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.lifecycle.u.b f8281i;

        a() {
        }

        a(int i6, Fragment fragment) {
            this.f8273a = i6;
            this.f8274b = fragment;
            this.f8275c = false;
            androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
            this.f8280h = bVar;
            this.f8281i = bVar;
        }

        a(int i6, Fragment fragment, boolean z6) {
            this.f8273a = i6;
            this.f8274b = fragment;
            this.f8275c = z6;
            androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
            this.f8280h = bVar;
            this.f8281i = bVar;
        }

        a(int i6, Fragment fragment, androidx.lifecycle.u.b bVar) {
            this.f8273a = i6;
            this.f8274b = fragment;
            this.f8275c = false;
            this.f8280h = fragment.mMaxState;
            this.f8281i = bVar;
        }

        a(a aVar) {
            this.f8273a = aVar.f8273a;
            this.f8274b = aVar.f8274b;
            this.f8275c = aVar.f8275c;
            this.f8276d = aVar.f8276d;
            this.f8277e = aVar.f8277e;
            this.f8278f = aVar.f8278f;
            this.f8279g = aVar.f8279g;
            this.f8280h = aVar.f8280h;
            this.f8281i = aVar.f8281i;
        }
    }

    m0(v vVar, ClassLoader classLoader) {
        this.f8256c = new ArrayList<>();
        this.f8263j = true;
        this.f8271r = false;
        this.f8254a = vVar;
        this.f8255b = classLoader;
    }

    private Fragment o(Class<? extends Fragment> cls, Bundle bundle) {
        v vVar = this.f8254a;
        if (vVar == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = this.f8255b;
        if (classLoader == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentA = vVar.a(classLoader, cls.getName());
        if (bundle != null) {
            fragmentA.setArguments(bundle);
        }
        return fragmentA;
    }

    public m0 A(boolean z6) {
        this.f8271r = z6;
        return this;
    }

    public m0 B(Fragment fragment) {
        g(new a(5, fragment));
        return this;
    }

    public m0 b(int i6, Fragment fragment) {
        r(i6, fragment, null, 1);
        return this;
    }

    public m0 c(int i6, Fragment fragment, String str) {
        r(i6, fragment, str, 1);
        return this;
    }

    public final m0 d(int i6, Class<? extends Fragment> cls, Bundle bundle, String str) {
        return c(i6, o(cls, bundle), str);
    }

    m0 e(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    public m0 f(Fragment fragment, String str) {
        r(0, fragment, str, 1);
        return this;
    }

    void g(a aVar) {
        this.f8256c.add(aVar);
        aVar.f8276d = this.f8257d;
        aVar.f8277e = this.f8258e;
        aVar.f8278f = this.f8259f;
        aVar.f8279g = this.f8260g;
    }

    public m0 h(View view, String str) {
        if (!n0.f()) {
            return this;
        }
        String strG = androidx.core.view.q0.G(view);
        if (strG == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f8269p == null) {
            this.f8269p = new ArrayList<>();
            this.f8270q = new ArrayList<>();
        } else {
            if (this.f8270q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.f8269p.contains(strG)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strG + "' has already been added to the transaction.");
            }
        }
        this.f8269p.add(strG);
        this.f8270q.add(str);
        return this;
    }

    public m0 i(String str) {
        if (!this.f8263j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f8262i = true;
        this.f8264k = str;
        return this;
    }

    public m0 j(Fragment fragment) {
        g(new a(7, fragment));
        return this;
    }

    public abstract int k();

    public abstract int l();

    public abstract void m();

    public abstract void n();

    public m0 p(Fragment fragment) {
        g(new a(6, fragment));
        return this;
    }

    public m0 q() {
        if (this.f8262i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f8263j = false;
        return this;
    }

    void r(int i6, Fragment fragment, String str, int i7) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            m5.c.f(fragment, str2);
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
        if (i6 != 0) {
            if (i6 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i8 = fragment.mFragmentId;
            if (i8 != 0 && i8 != i6) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i6);
            }
            fragment.mFragmentId = i6;
            fragment.mContainerId = i6;
        }
        g(new a(i7, fragment));
    }

    public m0 s(Fragment fragment) {
        g(new a(4, fragment));
        return this;
    }

    public abstract boolean t();

    public m0 u(Fragment fragment) {
        g(new a(3, fragment));
        return this;
    }

    public m0 v(int i6, Fragment fragment) {
        return w(i6, fragment, null);
    }

    public m0 w(int i6, Fragment fragment, String str) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        r(i6, fragment, str, 2);
        return this;
    }

    public m0 x(int i6, int i7, int i8, int i9) {
        this.f8257d = i6;
        this.f8258e = i7;
        this.f8259f = i8;
        this.f8260g = i9;
        return this;
    }

    public m0 y(Fragment fragment, androidx.lifecycle.u.b bVar) {
        g(new a(10, fragment, bVar));
        return this;
    }

    public m0 z(Fragment fragment) {
        g(new a(8, fragment));
        return this;
    }

    m0(v vVar, ClassLoader classLoader, m0 m0Var) {
        this(vVar, classLoader);
        Iterator<a> it = m0Var.f8256c.iterator();
        while (it.hasNext()) {
            this.f8256c.add(new a(it.next()));
        }
        this.f8257d = m0Var.f8257d;
        this.f8258e = m0Var.f8258e;
        this.f8259f = m0Var.f8259f;
        this.f8260g = m0Var.f8260g;
        this.f8261h = m0Var.f8261h;
        this.f8262i = m0Var.f8262i;
        this.f8263j = m0Var.f8263j;
        this.f8264k = m0Var.f8264k;
        this.f8267n = m0Var.f8267n;
        this.f8268o = m0Var.f8268o;
        this.f8265l = m0Var.f8265l;
        this.f8266m = m0Var.f8266m;
        if (m0Var.f8269p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f8269p = arrayList;
            arrayList.addAll(m0Var.f8269p);
        }
        if (m0Var.f8270q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f8270q = arrayList2;
            arrayList2.addAll(m0Var.f8270q);
        }
        this.f8271r = m0Var.f8271r;
    }
}
