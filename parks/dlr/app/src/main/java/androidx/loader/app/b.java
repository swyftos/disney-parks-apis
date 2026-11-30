package androidx.loader.app;

import android.os.Bundle;
import androidx.collection.m1;
import androidx.view.e0;
import androidx.view.r0;
import androidx.view.r1;
import androidx.view.s0;
import androidx.view.u1;
import androidx.view.w1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import x4.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class b extends androidx.loader.app.a {
    static boolean c = false;
    private final e0 a;
    private final C0028b b;

    public static class a<D> extends r0<D> {
        private final int a;
        private final Bundle b;
        private e0 c;

        c6.a<D> a(boolean z) {
            if (b.c) {
                toString();
            }
            throw null;
        }

        public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.a);
            printWriter.print(" mArgs=");
            printWriter.println(this.b);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        void c() {
        }

        @Override // androidx.view.m0
        protected void onActive() {
            if (b.c) {
                toString();
            }
            throw null;
        }

        @Override // androidx.view.m0
        protected void onInactive() {
            if (b.c) {
                toString();
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.m0
        public void removeObserver(s0<? super D> s0Var) {
            super.removeObserver(s0Var);
            this.c = null;
        }

        @Override // androidx.view.r0, androidx.view.m0
        public void setValue(D d) {
            super.setValue(d);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.a);
            sb.append(" : ");
            c.a((Object) null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0028b extends r1 {
        private static final u1.c c = new a();
        private m1<a> a = new m1<>();
        private boolean b = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$b$a */
        static class a implements u1.c {
            a() {
            }

            @Override // androidx.lifecycle.u1.c
            public <T extends r1> T create(Class<T> cls) {
                return new C0028b();
            }
        }

        C0028b() {
        }

        static C0028b s(w1 w1Var) {
            return (C0028b) new u1(w1Var, c).a(C0028b.class);
        }

        @Override // androidx.view.r1
        protected void onCleared() {
            super.onCleared();
            int iO = this.a.o();
            for (int i = 0; i < iO; i++) {
                ((a) this.a.p(i)).a(true);
            }
            this.a.b();
        }

        public void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.a.o() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.a.o(); i++) {
                    a aVar = (a) this.a.p(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.a.j(i));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.b(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void t() {
            int iO = this.a.o();
            for (int i = 0; i < iO; i++) {
                ((a) this.a.p(i)).c();
            }
        }
    }

    b(e0 e0Var, w1 w1Var) {
        this.a = e0Var;
        this.b = C0028b.s(w1Var);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.r(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.b.t();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        c.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
