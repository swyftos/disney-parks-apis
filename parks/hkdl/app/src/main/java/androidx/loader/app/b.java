package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.collection.m1;
import androidx.p001lifecycle.e0;
import androidx.p001lifecycle.r0;
import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.s0;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.w1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f8628c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f8629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f8630b;

    public static class a<D> extends r0<D> implements androidx.loader.content.b.InterfaceC0121b<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f8632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.loader.content.b<D> f8633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e0 f8634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C0119b<D> f8635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.loader.content.b<D> f8636f;

        a(int i6, Bundle bundle, androidx.loader.content.b<D> bVar, androidx.loader.content.b<D> bVar2) {
            this.f8631a = i6;
            this.f8632b = bundle;
            this.f8633c = bVar;
            this.f8636f = bVar2;
            bVar.registerListener(i6, this);
        }

        @Override // androidx.loader.content.b.InterfaceC0121b
        public void a(androidx.loader.content.b<D> bVar, D d7) {
            if (b.f8628c) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d7);
            } else {
                boolean z6 = b.f8628c;
                postValue(d7);
            }
        }

        androidx.loader.content.b<D> b(boolean z6) {
            if (b.f8628c) {
                toString();
            }
            this.f8633c.cancelLoad();
            this.f8633c.abandon();
            C0119b<D> c0119b = this.f8635e;
            if (c0119b != null) {
                removeObserver(c0119b);
                if (z6) {
                    c0119b.c();
                }
            }
            this.f8633c.unregisterListener(this);
            if ((c0119b == null || c0119b.b()) && !z6) {
                return this.f8633c;
            }
            this.f8633c.reset();
            return this.f8636f;
        }

        public void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f8631a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f8632b);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f8633c);
            this.f8633c.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f8635e != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f8635e);
                this.f8635e.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(d().dataToString(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }

        androidx.loader.content.b<D> d() {
            return this.f8633c;
        }

        void e() {
            e0 e0Var = this.f8634d;
            C0119b<D> c0119b = this.f8635e;
            if (e0Var == null || c0119b == null) {
                return;
            }
            super.removeObserver(c0119b);
            observe(e0Var, c0119b);
        }

        androidx.loader.content.b<D> f(e0 e0Var, androidx.loader.app.a.InterfaceC0118a<D> interfaceC0118a) {
            C0119b<D> c0119b = new C0119b<>(this.f8633c, interfaceC0118a);
            observe(e0Var, c0119b);
            C0119b<D> c0119b2 = this.f8635e;
            if (c0119b2 != null) {
                removeObserver(c0119b2);
            }
            this.f8634d = e0Var;
            this.f8635e = c0119b;
            return this.f8633c;
        }

        @Override // androidx.p001lifecycle.m0
        protected void onActive() {
            if (b.f8628c) {
                toString();
            }
            this.f8633c.startLoading();
        }

        @Override // androidx.p001lifecycle.m0
        protected void onInactive() {
            if (b.f8628c) {
                toString();
            }
            this.f8633c.stopLoading();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p001lifecycle.m0
        public void removeObserver(s0<? super D> s0Var) {
            super.removeObserver(s0Var);
            this.f8634d = null;
            this.f8635e = null;
        }

        @Override // androidx.p001lifecycle.r0, androidx.p001lifecycle.m0
        public void setValue(D d7) {
            super.setValue(d7);
            androidx.loader.content.b<D> bVar = this.f8636f;
            if (bVar != null) {
                bVar.reset();
                this.f8636f = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f8631a);
            sb.append(" : ");
            t4.c.a(this.f8633c, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0119b<D> implements s0<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.loader.content.b<D> f8637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.loader.app.a.InterfaceC0118a<D> f8638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8639c = false;

        C0119b(androidx.loader.content.b<D> bVar, androidx.loader.app.a.InterfaceC0118a<D> interfaceC0118a) {
            this.f8637a = bVar;
            this.f8638b = interfaceC0118a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f8639c);
        }

        boolean b() {
            return this.f8639c;
        }

        void c() {
            if (this.f8639c) {
                if (b.f8628c) {
                    Objects.toString(this.f8637a);
                }
                this.f8638b.onLoaderReset(this.f8637a);
            }
        }

        @Override // androidx.p001lifecycle.s0
        public void onChanged(D d7) {
            if (b.f8628c) {
                Objects.toString(this.f8637a);
                this.f8637a.dataToString(d7);
            }
            this.f8638b.onLoadFinished(this.f8637a, d7);
            this.f8639c = true;
        }

        public String toString() {
            return this.f8638b.toString();
        }
    }

    static class c extends r1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final u1.c f8640c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private m1<a> f8641a = new m1<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8642b = false;

        static class a implements u1.c {
            a() {
            }

            @Override // androidx.lifecycle.u1.c
            public <T extends r1> T create(Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        static c G(w1 w1Var) {
            return (c) new u1(w1Var, f8640c).a(c.class);
        }

        public void E(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f8641a.p() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i6 = 0; i6 < this.f8641a.p(); i6++) {
                    a aVarR = this.f8641a.r(i6);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f8641a.l(i6));
                    printWriter.print(": ");
                    printWriter.println(aVarR.toString());
                    aVarR.c(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void F() {
            this.f8642b = false;
        }

        <D> a<D> H(int i6) {
            return this.f8641a.e(i6);
        }

        boolean I() {
            return this.f8642b;
        }

        void J() {
            int iP = this.f8641a.p();
            for (int i6 = 0; i6 < iP; i6++) {
                this.f8641a.r(i6).e();
            }
        }

        void K(int i6, a aVar) {
            this.f8641a.m(i6, aVar);
        }

        void L() {
            this.f8642b = true;
        }

        @Override // androidx.p001lifecycle.r1
        protected void onCleared() {
            super.onCleared();
            int iP = this.f8641a.p();
            for (int i6 = 0; i6 < iP; i6++) {
                this.f8641a.r(i6).b(true);
            }
            this.f8641a.b();
        }
    }

    b(e0 e0Var, w1 w1Var) {
        this.f8629a = e0Var;
        this.f8630b = c.G(w1Var);
    }

    private <D> androidx.loader.content.b<D> e(int i6, Bundle bundle, androidx.loader.app.a.InterfaceC0118a<D> interfaceC0118a, androidx.loader.content.b<D> bVar) {
        try {
            this.f8630b.L();
            androidx.loader.content.b<D> bVarOnCreateLoader = interfaceC0118a.onCreateLoader(i6, bundle);
            if (bVarOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(bVarOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarOnCreateLoader);
            }
            a aVar = new a(i6, bundle, bVarOnCreateLoader, bVar);
            if (f8628c) {
                aVar.toString();
            }
            this.f8630b.K(i6, aVar);
            this.f8630b.F();
            return aVar.f(this.f8629a, interfaceC0118a);
        } catch (Throwable th) {
            this.f8630b.F();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f8630b.E(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public <D> androidx.loader.content.b<D> c(int i6, Bundle bundle, androidx.loader.app.a.InterfaceC0118a<D> interfaceC0118a) {
        if (this.f8630b.I()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarH = this.f8630b.H(i6);
        if (f8628c) {
            toString();
            Objects.toString(bundle);
        }
        if (aVarH == null) {
            return e(i6, bundle, interfaceC0118a, null);
        }
        if (f8628c) {
            aVarH.toString();
        }
        return aVarH.f(this.f8629a, interfaceC0118a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f8630b.J();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        t4.c.a(this.f8629a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
