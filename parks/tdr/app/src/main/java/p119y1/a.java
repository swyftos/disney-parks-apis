package p119y1;

import N0.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Atom.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21481a;

    /* JADX INFO: renamed from: y1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Atom.java */
    static final class C0232a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f21483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C0232a> f21484d;

        public C0232a(int i5, long j5) {
            super(i5);
            this.f21482b = j5;
            this.f21483c = new ArrayList();
            this.f21484d = new ArrayList();
        }

        public void d(C0232a c0232a) {
            this.f21484d.add(c0232a);
        }

        public void e(b bVar) {
            this.f21483c.add(bVar);
        }

        public C0232a f(int i5) {
            int size = this.f21484d.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0232a c0232a = this.f21484d.get(i6);
                if (c0232a.f21481a == i5) {
                    return c0232a;
                }
            }
            return null;
        }

        public b g(int i5) {
            int size = this.f21483c.size();
            for (int i6 = 0; i6 < size; i6++) {
                b bVar = this.f21483c.get(i6);
                if (bVar.f21481a == i5) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p119y1.a
        public String toString() {
            return a.a(this.f21481a) + " leaves: " + Arrays.toString(this.f21483c.toArray()) + " containers: " + Arrays.toString(this.f21484d.toArray());
        }
    }

    /* JADX INFO: compiled from: Atom.java */
    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f21485b;

        public b(int i5, v vVar) {
            super(i5);
            this.f21485b = vVar;
        }
    }

    public a(int i5) {
        this.f21481a = i5;
    }

    public static String a(int i5) {
        return "" + ((char) ((i5 >> 24) & 255)) + ((char) ((i5 >> 16) & 255)) + ((char) ((i5 >> 8) & 255)) + ((char) (i5 & 255));
    }

    public static int b(int i5) {
        return i5 & 16777215;
    }

    public static int c(int i5) {
        return (i5 >> 24) & 255;
    }

    public String toString() {
        return a(this.f21481a);
    }
}
