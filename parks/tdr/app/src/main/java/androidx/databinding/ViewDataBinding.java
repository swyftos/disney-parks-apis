package androidx.databinding;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.library.R$id;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.v;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a implements p003a2.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f8635n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f8644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.databinding.g[] f8647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f8648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Choreographer f8650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Choreographer.FrameCallback f8651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f8652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final androidx.databinding.e f8653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewDataBinding f8654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC0867m f8655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static int f8634m = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f8636o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final androidx.databinding.c f8637p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final androidx.databinding.c f8638q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final androidx.databinding.c f8639r = new c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final androidx.databinding.c f8640s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final androidx.databinding.b<Object, ViewDataBinding, Void> f8641t = new e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ReferenceQueue<ViewDataBinding> f8642u = new ReferenceQueue<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final View.OnAttachStateChangeListener f8643v = new f();

    static class OnStartListener implements InterfaceC0866l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<ViewDataBinding> f8656a;

        @v(AbstractC0862h.a.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f8656a.get();
            if (viewDataBinding != null) {
                viewDataBinding.k();
            }
        }
    }

    class a implements androidx.databinding.c {
        a() {
        }
    }

    class b implements androidx.databinding.c {
        b() {
        }
    }

    class c implements androidx.databinding.c {
        c() {
        }
    }

    class d implements androidx.databinding.c {
        d() {
        }
    }

    class e extends androidx.databinding.b<Object, ViewDataBinding, Void> {
        e() {
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                ViewDataBinding.this.f8645b = false;
            }
            ViewDataBinding.x();
            if (ViewDataBinding.this.f8648e.isAttachedToWindow()) {
                ViewDataBinding.this.k();
            } else {
                ViewDataBinding.this.f8648e.removeOnAttachStateChangeListener(ViewDataBinding.f8643v);
                ViewDataBinding.this.f8648e.addOnAttachStateChangeListener(ViewDataBinding.f8643v);
            }
        }
    }

    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j5) {
            ViewDataBinding.this.f8644a.run();
        }
    }

    protected static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f8659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f8660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f8661c;

        public i(int i5) {
            this.f8659a = new String[i5][];
            this.f8660b = new int[i5][];
            this.f8661c = new int[i5][];
        }

        public void a(int i5, String[] strArr, int[] iArr, int[] iArr2) {
            this.f8659a[i5] = strArr;
            this.f8660b[i5] = iArr;
            this.f8661c[i5] = iArr2;
        }
    }

    protected ViewDataBinding(androidx.databinding.e eVar, View view, int i5) {
        this.f8644a = new g();
        this.f8645b = false;
        this.f8646c = false;
        this.f8653j = eVar;
        this.f8647d = new androidx.databinding.g[i5];
        this.f8648e = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f8636o) {
            this.f8650g = Choreographer.getInstance();
            this.f8651h = new h();
        } else {
            this.f8651h = null;
            this.f8652i = new Handler(Looper.myLooper());
        }
    }

    private static androidx.databinding.e g(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof androidx.databinding.e) {
            return (androidx.databinding.e) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void i() {
        if (this.f8649f) {
            y();
        } else if (p()) {
            this.f8649f = true;
            this.f8646c = false;
            h();
            this.f8649f = false;
        }
    }

    protected static void j(ViewDataBinding viewDataBinding) {
        viewDataBinding.i();
    }

    private static int l(String str, int i5, i iVar, int i6) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = iVar.f8659a[i6];
        int length = strArr.length;
        while (i5 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i5])) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    private static int m(ViewGroup viewGroup, int i5) {
        String str = (String) viewGroup.getChildAt(i5).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i6 = i5 + 1; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    break;
                }
                if (s(str2, length)) {
                    i5 = i6;
                }
            }
        }
        return i5;
    }

    static ViewDataBinding n(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R$id.dataBinding);
        }
        return null;
    }

    protected static <T extends ViewDataBinding> T q(LayoutInflater layoutInflater, int i5, ViewGroup viewGroup, boolean z4, Object obj) {
        return (T) androidx.databinding.f.f(layoutInflater, i5, viewGroup, z4, g(obj));
    }

    private static boolean s(String str, int i5) {
        int length = str.length();
        if (length == i5) {
            return false;
        }
        while (i5 < length) {
            if (!Character.isDigit(str.charAt(i5))) {
                return false;
            }
            i5++;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    private static void t(androidx.databinding.e eVar, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z4) {
        int i5;
        boolean z5;
        boolean z6;
        int i6;
        int i7;
        boolean z7;
        int iL;
        int id;
        int i8;
        int iW;
        boolean z8;
        i iVar2 = iVar;
        SparseIntArray sparseIntArray2 = sparseIntArray;
        if (n(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z9 = true;
        if (z4 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0) {
                int i9 = iLastIndexOf + 1;
                if (s(str, i9)) {
                    iW = w(str, i9);
                    if (objArr[iW] == null) {
                        objArr[iW] = view;
                    }
                    if (iVar2 == null) {
                        iW = -1;
                    }
                    z8 = true;
                } else {
                    iW = -1;
                    z8 = false;
                }
            } else {
                iW = -1;
                z8 = false;
            }
            boolean z10 = z8;
            i5 = iW;
            z5 = z10;
        } else if (str == null || !str.startsWith("binding_")) {
            i5 = -1;
            z5 = false;
        } else {
            int iW2 = w(str, f8635n);
            if (objArr[iW2] == null) {
                objArr[iW2] = view;
            }
            if (iVar2 == null) {
                iW2 = -1;
            }
            i5 = iW2;
            z5 = true;
        }
        if (!z5 && (id = view.getId()) > 0 && sparseIntArray2 != null && (i8 = sparseIntArray2.get(id, -1)) >= 0 && objArr[i8] == null) {
            objArr[i8] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i10 = 0;
            int i11 = 0;
            while (i10 < childCount) {
                View childAt = viewGroup.getChildAt(i10);
                if (i5 < 0 || !(childAt.getTag() instanceof String)) {
                    z6 = z9;
                    i6 = i10;
                    i7 = i11;
                    z7 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (!str2.endsWith("_0") || !str2.startsWith("layout") || str2.indexOf(47) <= 0 || (iL = l(str2, i11, iVar2, i5)) < 0) {
                        z6 = z9;
                        i6 = i10;
                        i7 = i11;
                        z7 = false;
                    } else {
                        int i12 = iL + 1;
                        int i13 = iVar2.f8660b[i5][iL];
                        int i14 = iVar2.f8661c[i5][iL];
                        int iM = m(viewGroup, i10);
                        if (iM == i10) {
                            objArr[i13] = androidx.databinding.f.a(eVar, childAt, i14);
                            i6 = i10;
                            z7 = z9;
                            z6 = z7;
                            i7 = i12;
                        } else {
                            int i15 = iM - i10;
                            int i16 = i15 + 1;
                            View[] viewArr = new View[i16];
                            z6 = z9;
                            int i17 = 0;
                            while (i17 < i16) {
                                int i18 = i10;
                                viewArr[i17] = viewGroup.getChildAt(i18 + i17);
                                i17++;
                                i10 = i18;
                            }
                            objArr[i13] = androidx.databinding.f.b(eVar, viewArr, i14);
                            i6 = i10 + i15;
                            i7 = i12;
                            z7 = z6;
                        }
                    }
                }
                if (!z7) {
                    t(eVar, childAt, objArr, iVar2, sparseIntArray2, false);
                }
                i10 = i6 + 1;
                iVar2 = iVar;
                sparseIntArray2 = sparseIntArray;
                i11 = i7;
                z9 = z6;
            }
        }
    }

    protected static Object[] u(androidx.databinding.e eVar, View view, int i5, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i5];
        t(eVar, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    protected static Object[] v(androidx.databinding.e eVar, View[] viewArr, int i5, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i5];
        for (View view : viewArr) {
            t(eVar, view, objArr, iVar, sparseIntArray, true);
        }
        return objArr;
    }

    private static int w(String str, int i5) {
        int length = str.length();
        int iCharAt = 0;
        while (i5 < length) {
            iCharAt = (iCharAt * 10) + (str.charAt(i5) - '0');
            i5++;
        }
        return iCharAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x() {
        while (true) {
            Reference<? extends ViewDataBinding> referencePoll = f8642u.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof androidx.databinding.g) {
                ((androidx.databinding.g) referencePoll).a();
            }
        }
    }

    protected static boolean z(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    protected void A(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.f8654k = this;
        }
    }

    protected void B(View view) {
        view.setTag(R$id.dataBinding, this);
    }

    protected void C(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R$id.dataBinding, this);
        }
    }

    protected abstract void h();

    public void k() {
        ViewDataBinding viewDataBinding = this.f8654k;
        if (viewDataBinding == null) {
            i();
        } else {
            viewDataBinding.k();
        }
    }

    public View o() {
        return this.f8648e;
    }

    public abstract boolean p();

    public abstract void r();

    protected void y() {
        ViewDataBinding viewDataBinding = this.f8654k;
        if (viewDataBinding != null) {
            viewDataBinding.y();
            return;
        }
        InterfaceC0867m interfaceC0867m = this.f8655l;
        if (interfaceC0867m == null || interfaceC0867m.getLifecycle().getState().b(AbstractC0862h.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f8645b) {
                        return;
                    }
                    this.f8645b = true;
                    if (f8636o) {
                        this.f8650g.postFrameCallback(this.f8651h);
                    } else {
                        this.f8652i.post(this.f8644a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected ViewDataBinding(Object obj, View view, int i5) {
        this(g(obj), view, i5);
    }

    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.n(view).f8644a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
