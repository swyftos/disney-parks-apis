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
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.v;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a implements Z1.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f17987n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f17996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.databinding.g[] f17999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f18000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Choreographer f18002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Choreographer.FrameCallback f18003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f18004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final androidx.databinding.e f18005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewDataBinding f18006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC2340m f18007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static int f17986m = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f17988o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final androidx.databinding.c f17989p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final androidx.databinding.c f17990q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final androidx.databinding.c f17991r = new c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final androidx.databinding.c f17992s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final androidx.databinding.b<Object, ViewDataBinding, Void> f17993t = new e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ReferenceQueue<ViewDataBinding> f17994u = new ReferenceQueue<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final View.OnAttachStateChangeListener f17995v = new f();

    static class OnStartListener implements InterfaceC2339l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<ViewDataBinding> f18008a;

        @v(AbstractC2335h.a.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f18008a.get();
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
                ViewDataBinding.this.f17997b = false;
            }
            ViewDataBinding.x();
            if (ViewDataBinding.this.f18000e.isAttachedToWindow()) {
                ViewDataBinding.this.k();
            } else {
                ViewDataBinding.this.f18000e.removeOnAttachStateChangeListener(ViewDataBinding.f17995v);
                ViewDataBinding.this.f18000e.addOnAttachStateChangeListener(ViewDataBinding.f17995v);
            }
        }
    }

    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            ViewDataBinding.this.f17996a.run();
        }
    }

    protected static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f18011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f18012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f18013c;

        public i(int i10) {
            this.f18011a = new String[i10][];
            this.f18012b = new int[i10][];
            this.f18013c = new int[i10][];
        }

        public void a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.f18011a[i10] = strArr;
            this.f18012b[i10] = iArr;
            this.f18013c[i10] = iArr2;
        }
    }

    protected ViewDataBinding(androidx.databinding.e eVar, View view, int i10) {
        this.f17996a = new g();
        this.f17997b = false;
        this.f17998c = false;
        this.f18005j = eVar;
        this.f17999d = new androidx.databinding.g[i10];
        this.f18000e = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f17988o) {
            this.f18002g = Choreographer.getInstance();
            this.f18003h = new h();
        } else {
            this.f18003h = null;
            this.f18004i = new Handler(Looper.myLooper());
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
        if (this.f18001f) {
            y();
        } else if (p()) {
            this.f18001f = true;
            this.f17998c = false;
            h();
            this.f18001f = false;
        }
    }

    protected static void j(ViewDataBinding viewDataBinding) {
        viewDataBinding.i();
    }

    private static int l(String str, int i10, i iVar, int i11) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = iVar.f18011a[i11];
        int length = strArr.length;
        while (i10 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private static int m(ViewGroup viewGroup, int i10) {
        String str = (String) viewGroup.getChildAt(i10).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i11 = i10 + 1; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    break;
                }
                if (s(str2, length)) {
                    i10 = i11;
                }
            }
        }
        return i10;
    }

    static ViewDataBinding n(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R$id.dataBinding);
        }
        return null;
    }

    protected static <T extends ViewDataBinding> T q(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        return (T) androidx.databinding.f.f(layoutInflater, i10, viewGroup, z10, g(obj));
    }

    private static boolean s(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return false;
        }
        while (i10 < length) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    private static void t(androidx.databinding.e eVar, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int iL;
        int id;
        int i13;
        int iW;
        boolean z14;
        i iVar2 = iVar;
        SparseIntArray sparseIntArray2 = sparseIntArray;
        if (n(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z15 = true;
        if (z10 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0) {
                int i14 = iLastIndexOf + 1;
                if (s(str, i14)) {
                    iW = w(str, i14);
                    if (objArr[iW] == null) {
                        objArr[iW] = view;
                    }
                    if (iVar2 == null) {
                        iW = -1;
                    }
                    z14 = true;
                } else {
                    iW = -1;
                    z14 = false;
                }
            } else {
                iW = -1;
                z14 = false;
            }
            boolean z16 = z14;
            i10 = iW;
            z11 = z16;
        } else if (str == null || !str.startsWith("binding_")) {
            i10 = -1;
            z11 = false;
        } else {
            int iW2 = w(str, f17987n);
            if (objArr[iW2] == null) {
                objArr[iW2] = view;
            }
            if (iVar2 == null) {
                iW2 = -1;
            }
            i10 = iW2;
            z11 = true;
        }
        if (!z11 && (id = view.getId()) > 0 && sparseIntArray2 != null && (i13 = sparseIntArray2.get(id, -1)) >= 0 && objArr[i13] == null) {
            objArr[i13] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i15 = 0;
            int i16 = 0;
            while (i15 < childCount) {
                View childAt = viewGroup.getChildAt(i15);
                if (i10 < 0 || !(childAt.getTag() instanceof String)) {
                    z12 = z15;
                    i11 = i15;
                    i12 = i16;
                    z13 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (!str2.endsWith("_0") || !str2.startsWith("layout") || str2.indexOf(47) <= 0 || (iL = l(str2, i16, iVar2, i10)) < 0) {
                        z12 = z15;
                        i11 = i15;
                        i12 = i16;
                        z13 = false;
                    } else {
                        int i17 = iL + 1;
                        int i18 = iVar2.f18012b[i10][iL];
                        int i19 = iVar2.f18013c[i10][iL];
                        int iM = m(viewGroup, i15);
                        if (iM == i15) {
                            objArr[i18] = androidx.databinding.f.a(eVar, childAt, i19);
                            i11 = i15;
                            z13 = z15;
                            z12 = z13;
                            i12 = i17;
                        } else {
                            int i20 = iM - i15;
                            int i21 = i20 + 1;
                            View[] viewArr = new View[i21];
                            z12 = z15;
                            int i22 = 0;
                            while (i22 < i21) {
                                int i23 = i15;
                                viewArr[i22] = viewGroup.getChildAt(i23 + i22);
                                i22++;
                                i15 = i23;
                            }
                            objArr[i18] = androidx.databinding.f.b(eVar, viewArr, i19);
                            i11 = i15 + i20;
                            i12 = i17;
                            z13 = z12;
                        }
                    }
                }
                if (!z13) {
                    t(eVar, childAt, objArr, iVar2, sparseIntArray2, false);
                }
                i15 = i11 + 1;
                iVar2 = iVar;
                sparseIntArray2 = sparseIntArray;
                i16 = i12;
                z15 = z12;
            }
        }
    }

    protected static Object[] u(androidx.databinding.e eVar, View view, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        t(eVar, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    protected static Object[] v(androidx.databinding.e eVar, View[] viewArr, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View view : viewArr) {
            t(eVar, view, objArr, iVar, sparseIntArray, true);
        }
        return objArr;
    }

    private static int w(String str, int i10) {
        int length = str.length();
        int iCharAt = 0;
        while (i10 < length) {
            iCharAt = (iCharAt * 10) + (str.charAt(i10) - '0');
            i10++;
        }
        return iCharAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x() {
        while (true) {
            Reference<? extends ViewDataBinding> referencePoll = f17994u.poll();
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
            viewDataBinding.f18006k = this;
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
        ViewDataBinding viewDataBinding = this.f18006k;
        if (viewDataBinding == null) {
            i();
        } else {
            viewDataBinding.k();
        }
    }

    public View o() {
        return this.f18000e;
    }

    public abstract boolean p();

    public abstract void r();

    protected void y() {
        ViewDataBinding viewDataBinding = this.f18006k;
        if (viewDataBinding != null) {
            viewDataBinding.y();
            return;
        }
        InterfaceC2340m interfaceC2340m = this.f18007l;
        if (interfaceC2340m == null || interfaceC2340m.getLifecycle().b().b(AbstractC2335h.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f17997b) {
                        return;
                    }
                    this.f17997b = true;
                    if (f17988o) {
                        this.f18002g.postFrameCallback(this.f18003h);
                    } else {
                        this.f18004i.post(this.f17996a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected ViewDataBinding(Object obj, View view, int i10) {
        this(g(obj), view, i10);
    }

    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.n(view).f17996a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
