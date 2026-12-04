package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.p005lifecycle.AbstractC0862h;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0852y f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f9390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f9391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f9392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f9393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f9394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f9395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f9396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f9397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f9398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f9399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f9400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f9401m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f9402n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f9403o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f9404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f9405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f9406r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f9407s;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f9409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9413f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9414g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        AbstractC0862h.b f9415h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        AbstractC0862h.b f9416i;

        a() {
        }

        a(int i5, Fragment fragment) {
            this.f9408a = i5;
            this.f9409b = fragment;
            this.f9410c = false;
            AbstractC0862h.b bVar = AbstractC0862h.b.RESUMED;
            this.f9415h = bVar;
            this.f9416i = bVar;
        }

        a(int i5, Fragment fragment, boolean z4) {
            this.f9408a = i5;
            this.f9409b = fragment;
            this.f9410c = z4;
            AbstractC0862h.b bVar = AbstractC0862h.b.RESUMED;
            this.f9415h = bVar;
            this.f9416i = bVar;
        }

        a(a aVar) {
            this.f9408a = aVar.f9408a;
            this.f9409b = aVar.f9409b;
            this.f9410c = aVar.f9410c;
            this.f9411d = aVar.f9411d;
            this.f9412e = aVar.f9412e;
            this.f9413f = aVar.f9413f;
            this.f9414g = aVar.f9414g;
            this.f9415h = aVar.f9415h;
            this.f9416i = aVar.f9416i;
        }
    }

    Q(C0852y c0852y, ClassLoader classLoader) {
        this.f9391c = new ArrayList<>();
        this.f9398j = true;
        this.f9406r = false;
        this.f9389a = c0852y;
        this.f9390b = classLoader;
    }

    public Q b(int i5, Fragment fragment) {
        n(i5, fragment, null, 1);
        return this;
    }

    public Q c(int i5, Fragment fragment, String str) {
        n(i5, fragment, str, 1);
        return this;
    }

    public final Q d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return c(viewGroup.getId(), fragment, str);
    }

    public Q e(Fragment fragment, String str) {
        n(0, fragment, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f9391c.add(aVar);
        aVar.f9411d = this.f9392d;
        aVar.f9412e = this.f9393e;
        aVar.f9413f = this.f9394f;
        aVar.f9414g = this.f9395g;
    }

    public Q g(View view, String str) {
        if (!S.f()) {
            return this;
        }
        String strG = Ta.Q.G(view);
        if (strG == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f9404p == null) {
            this.f9404p = new ArrayList<>();
            this.f9405q = new ArrayList<>();
        } else {
            if (this.f9405q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.f9404p.contains(strG)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strG + "' has already been added to the transaction.");
            }
        }
        this.f9404p.add(strG);
        this.f9405q.add(str);
        return this;
    }

    public Q h(String str) {
        if (!this.f9398j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f9397i = true;
        this.f9399k = str;
        return this;
    }

    public abstract int i();

    public abstract int j();

    public abstract void k();

    public abstract void l();

    public Q m() {
        if (this.f9397i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f9398j = false;
        return this;
    }

    void n(int i5, Fragment fragment, String str, int i6) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            E0.b.f(fragment, str2);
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
        if (i5 != 0) {
            if (i5 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i7 = fragment.mFragmentId;
            if (i7 != 0 && i7 != i5) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i5);
            }
            fragment.mFragmentId = i5;
            fragment.mContainerId = i5;
        }
        f(new a(i6, fragment));
    }

    public Q o(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public Q p(int i5, Fragment fragment) {
        return q(i5, fragment, null);
    }

    public Q q(int i5, Fragment fragment, String str) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        n(i5, fragment, str, 2);
        return this;
    }

    Q r(boolean z4, Runnable runnable) {
        if (!z4) {
            m();
        }
        if (this.f9407s == null) {
            this.f9407s = new ArrayList<>();
        }
        this.f9407s.add(runnable);
        return this;
    }

    public Q s(int i5, int i6, int i7, int i8) {
        this.f9392d = i5;
        this.f9393e = i6;
        this.f9394f = i7;
        this.f9395g = i8;
        return this;
    }

    public Q t(Fragment fragment) {
        f(new a(8, fragment));
        return this;
    }

    public Q u(boolean z4) {
        this.f9406r = z4;
        return this;
    }

    Q(C0852y c0852y, ClassLoader classLoader, Q q5) {
        this(c0852y, classLoader);
        Iterator<a> it = q5.f9391c.iterator();
        while (it.hasNext()) {
            this.f9391c.add(new a(it.next()));
        }
        this.f9392d = q5.f9392d;
        this.f9393e = q5.f9393e;
        this.f9394f = q5.f9394f;
        this.f9395g = q5.f9395g;
        this.f9396h = q5.f9396h;
        this.f9397i = q5.f9397i;
        this.f9398j = q5.f9398j;
        this.f9399k = q5.f9399k;
        this.f9402n = q5.f9402n;
        this.f9403o = q5.f9403o;
        this.f9400l = q5.f9400l;
        this.f9401m = q5.f9401m;
        if (q5.f9404p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f9404p = arrayList;
            arrayList.addAll(q5.f9404p);
        }
        if (q5.f9405q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f9405q = arrayList2;
            arrayList2.addAll(q5.f9405q);
        }
        this.f9406r = q5.f9406r;
    }
}
