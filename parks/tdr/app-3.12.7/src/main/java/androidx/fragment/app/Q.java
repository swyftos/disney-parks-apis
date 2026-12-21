package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.p013lifecycle.AbstractC2335h;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2325y f18741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f18742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f18743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f18745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f18746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f18747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f18748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f18749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f18750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f18751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f18752l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f18753m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f18754n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f18755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f18756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f18757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f18758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f18759s;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f18761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f18762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18763d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f18764e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f18765f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f18766g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        AbstractC2335h.b f18767h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        AbstractC2335h.b f18768i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f18760a = i10;
            this.f18761b = fragment;
            this.f18762c = false;
            AbstractC2335h.b bVar = AbstractC2335h.b.RESUMED;
            this.f18767h = bVar;
            this.f18768i = bVar;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f18760a = i10;
            this.f18761b = fragment;
            this.f18762c = z10;
            AbstractC2335h.b bVar = AbstractC2335h.b.RESUMED;
            this.f18767h = bVar;
            this.f18768i = bVar;
        }

        a(a aVar) {
            this.f18760a = aVar.f18760a;
            this.f18761b = aVar.f18761b;
            this.f18762c = aVar.f18762c;
            this.f18763d = aVar.f18763d;
            this.f18764e = aVar.f18764e;
            this.f18765f = aVar.f18765f;
            this.f18766g = aVar.f18766g;
            this.f18767h = aVar.f18767h;
            this.f18768i = aVar.f18768i;
        }
    }

    Q(C2325y c2325y, ClassLoader classLoader) {
        this.f18743c = new ArrayList<>();
        this.f18750j = true;
        this.f18758r = false;
        this.f18741a = c2325y;
        this.f18742b = classLoader;
    }

    public Q b(int i10, Fragment fragment) {
        n(i10, fragment, null, 1);
        return this;
    }

    public Q c(int i10, Fragment fragment, String str) {
        n(i10, fragment, str, 1);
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
        this.f18743c.add(aVar);
        aVar.f18763d = this.f18744d;
        aVar.f18764e = this.f18745e;
        aVar.f18765f = this.f18746f;
        aVar.f18766g = this.f18747g;
    }

    public Q g(View view, String str) {
        if (!S.f()) {
            return this;
        }
        String strG = p159m0.Q.G(view);
        if (strG == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f18756p == null) {
            this.f18756p = new ArrayList<>();
            this.f18757q = new ArrayList<>();
        } else {
            if (this.f18757q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.f18756p.contains(strG)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strG + "' has already been added to the transaction.");
            }
        }
        this.f18756p.add(strG);
        this.f18757q.add(str);
        return this;
    }

    public Q h(String str) {
        if (!this.f18750j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f18749i = true;
        this.f18751k = str;
        return this;
    }

    public abstract int i();

    public abstract int j();

    public abstract void k();

    public abstract void l();

    public Q m() {
        if (this.f18749i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f18750j = false;
        return this;
    }

    void n(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            D0.b.f(fragment, str2);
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
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        f(new a(i11, fragment));
    }

    public Q o(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public Q p(int i10, Fragment fragment) {
        return q(i10, fragment, null);
    }

    public Q q(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        n(i10, fragment, str, 2);
        return this;
    }

    Q r(boolean z10, Runnable runnable) {
        if (!z10) {
            m();
        }
        if (this.f18759s == null) {
            this.f18759s = new ArrayList<>();
        }
        this.f18759s.add(runnable);
        return this;
    }

    public Q s(int i10, int i11, int i12, int i13) {
        this.f18744d = i10;
        this.f18745e = i11;
        this.f18746f = i12;
        this.f18747g = i13;
        return this;
    }

    public Q t(Fragment fragment) {
        f(new a(8, fragment));
        return this;
    }

    public Q u(boolean z10) {
        this.f18758r = z10;
        return this;
    }

    Q(C2325y c2325y, ClassLoader classLoader, Q q10) {
        this(c2325y, classLoader);
        Iterator<a> it = q10.f18743c.iterator();
        while (it.hasNext()) {
            this.f18743c.add(new a(it.next()));
        }
        this.f18744d = q10.f18744d;
        this.f18745e = q10.f18745e;
        this.f18746f = q10.f18746f;
        this.f18747g = q10.f18747g;
        this.f18748h = q10.f18748h;
        this.f18749i = q10.f18749i;
        this.f18750j = q10.f18750j;
        this.f18751k = q10.f18751k;
        this.f18754n = q10.f18754n;
        this.f18755o = q10.f18755o;
        this.f18752l = q10.f18752l;
        this.f18753m = q10.f18753m;
        if (q10.f18756p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f18756p = arrayList;
            arrayList.addAll(q10.f18756p);
        }
        if (q10.f18757q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f18757q = arrayList2;
            arrayList2.addAll(q10.f18757q);
        }
        this.f18758r = q10.f18758r;
    }
}
