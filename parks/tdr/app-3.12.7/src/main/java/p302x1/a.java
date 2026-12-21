package p302x1;

import M0.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Atom.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60125a;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Atom.java */
    static final class C0566a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f60126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f60127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C0566a> f60128d;

        public C0566a(int i10, long j10) {
            super(i10);
            this.f60126b = j10;
            this.f60127c = new ArrayList();
            this.f60128d = new ArrayList();
        }

        public void d(C0566a c0566a) {
            this.f60128d.add(c0566a);
        }

        public void e(b bVar) {
            this.f60127c.add(bVar);
        }

        public C0566a f(int i10) {
            int size = this.f60128d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0566a c0566a = this.f60128d.get(i11);
                if (c0566a.f60125a == i10) {
                    return c0566a;
                }
            }
            return null;
        }

        public b g(int i10) {
            int size = this.f60127c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f60127c.get(i11);
                if (bVar.f60125a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p302x1.a
        public String toString() {
            return a.a(this.f60125a) + " leaves: " + Arrays.toString(this.f60127c.toArray()) + " containers: " + Arrays.toString(this.f60128d.toArray());
        }
    }

    /* JADX INFO: compiled from: Atom.java */
    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f60129b;

        public b(int i10, v vVar) {
            super(i10);
            this.f60129b = vVar;
        }
    }

    public a(int i10) {
        this.f60125a = i10;
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public static int b(int i10) {
        return i10 & 16777215;
    }

    public static int c(int i10) {
        return (i10 >> 24) & 255;
    }

    public String toString() {
        return a(this.f60125a);
    }
}
