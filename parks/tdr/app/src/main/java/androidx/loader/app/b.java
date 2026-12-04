package androidx.loader.app;

import S.l;
import android.os.Bundle;
import android.util.Log;
import androidx.p005lifecycle.I;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.K;
import androidx.p005lifecycle.M;
import androidx.p005lifecycle.t;
import androidx.p005lifecycle.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f9802c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0867m f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0111b f9804b;

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0111b extends I {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final K.b f9808f = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l<a> f9809d = new l<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9810e = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$b$a */
        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements K.b {
            a() {
            }

            @Override // androidx.lifecycle.K.b
            public <T extends I> T a(Class<T> cls) {
                return new C0111b();
            }
        }

        C0111b() {
        }

        static C0111b x(M m5) {
            return (C0111b) new K(m5, f9808f).a(C0111b.class);
        }

        @Override // androidx.p005lifecycle.I
        protected void u() {
            super.u();
            int iR = this.f9809d.r();
            for (int i5 = 0; i5 < iR; i5++) {
                this.f9809d.s(i5).q(true);
            }
            this.f9809d.d();
        }

        public void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f9809d.r() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i5 = 0; i5 < this.f9809d.r(); i5++) {
                    a aVarS = this.f9809d.s(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f9809d.n(i5));
                    printWriter.print(": ");
                    printWriter.println(aVarS.toString());
                    aVarS.r(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void y() {
            int iR = this.f9809d.r();
            for (int i5 = 0; i5 < iR; i5++) {
                this.f9809d.s(i5).s();
            }
        }
    }

    b(InterfaceC0867m interfaceC0867m, M m5) {
        this.f9803a = interfaceC0867m;
        this.f9804b = C0111b.x(m5);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f9804b.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f9804b.y();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        p062m0.b.a(this.f9803a, sb);
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends t<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f9805l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f9806m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private InterfaceC0867m f9807n;

        @Override // androidx.p005lifecycle.LiveData
        protected void k() {
            if (b.f9802c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.p005lifecycle.LiveData
        protected void l() {
            if (b.f9802c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p005lifecycle.LiveData
        public void n(u<? super D> uVar) {
            super.n(uVar);
            this.f9807n = null;
        }

        @Override // androidx.p005lifecycle.t, androidx.p005lifecycle.LiveData
        public void p(D d5) {
            super.p(d5);
        }

        I0.a<D> q(boolean z4) {
            if (b.f9802c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f9805l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f9806m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f9805l);
            sb.append(" : ");
            p062m0.b.a(null, sb);
            sb.append("}}");
            return sb.toString();
        }

        void s() {
        }
    }
}
