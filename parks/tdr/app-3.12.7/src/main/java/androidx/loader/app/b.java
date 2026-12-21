package androidx.loader.app;

import S.l;
import android.os.Bundle;
import android.util.Log;
import androidx.p013lifecycle.I;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.M;
import androidx.p013lifecycle.t;
import androidx.p013lifecycle.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f19154c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2340m f19155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0227b f19156b;

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0227b extends I {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final K.b f19160f = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l<a> f19161d = new l<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f19162e = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$b$a */
        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements K.b {
            a() {
            }

            @Override // androidx.lifecycle.K.b
            public <T extends I> T b(Class<T> cls) {
                return new C0227b();
            }
        }

        C0227b() {
        }

        static C0227b x(M m10) {
            return (C0227b) new K(m10, f19160f).a(C0227b.class);
        }

        @Override // androidx.p013lifecycle.I
        protected void u() {
            super.u();
            int iR = this.f19161d.r();
            for (int i10 = 0; i10 < iR; i10++) {
                this.f19161d.s(i10).q(true);
            }
            this.f19161d.d();
        }

        public void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f19161d.r() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f19161d.r(); i10++) {
                    a aVarS = this.f19161d.s(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f19161d.n(i10));
                    printWriter.print(": ");
                    printWriter.println(aVarS.toString());
                    aVarS.r(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void y() {
            int iR = this.f19161d.r();
            for (int i10 = 0; i10 < iR; i10++) {
                this.f19161d.s(i10).s();
            }
        }
    }

    b(InterfaceC2340m interfaceC2340m, M m10) {
        this.f19155a = interfaceC2340m;
        this.f19156b = C0227b.x(m10);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f19156b.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f19156b.y();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        p146l0.b.a(this.f19155a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends t<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f19157l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f19158m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private InterfaceC2340m f19159n;

        @Override // androidx.p013lifecycle.LiveData
        protected void k() {
            if (b.f19154c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.p013lifecycle.LiveData
        protected void l() {
            if (b.f19154c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p013lifecycle.LiveData
        public void n(u<? super D> uVar) {
            super.n(uVar);
            this.f19159n = null;
        }

        @Override // androidx.p013lifecycle.t, androidx.p013lifecycle.LiveData
        public void p(D d10) {
            super.p(d10);
        }

        H0.a<D> q(boolean z10) {
            if (b.f19154c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f19157l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f19158m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("  ");
            throw null;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f19157l);
            sb2.append(" : ");
            p146l0.b.a(null, sb2);
            sb2.append("}}");
            return sb2.toString();
        }

        void s() {
        }
    }
}
