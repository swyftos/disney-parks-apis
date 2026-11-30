package a6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f600a;

    public static final class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<c> f602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<b> f603d;

        public b(int i6, long j6) {
            super(i6);
            this.f601b = j6;
            this.f602c = new ArrayList();
            this.f603d = new ArrayList();
        }

        public void b(b bVar) {
            this.f603d.add(bVar);
        }

        public void c(c cVar) {
            this.f602c.add(cVar);
        }

        public b d(int i6) {
            int size = this.f603d.size();
            for (int i7 = 0; i7 < size; i7++) {
                b bVar = this.f603d.get(i7);
                if (bVar.f600a == i6) {
                    return bVar;
                }
            }
            return null;
        }

        public c e(int i6) {
            int size = this.f602c.size();
            for (int i7 = 0; i7 < size; i7++) {
                c cVar = this.f602c.get(i7);
                if (cVar.f600a == i6) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // a6.d
        public String toString() {
            return d.a(this.f600a) + " leaves: " + Arrays.toString(this.f602c.toArray()) + " containers: " + Arrays.toString(this.f603d.toArray());
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e0 f604b;

        public c(int i6, e0 e0Var) {
            super(i6);
            this.f604b = e0Var;
        }
    }

    public static String a(int i6) {
        return "" + ((char) ((i6 >> 24) & 255)) + ((char) ((i6 >> 16) & 255)) + ((char) ((i6 >> 8) & 255)) + ((char) (i6 & 255));
    }

    public String toString() {
        return a(this.f600a);
    }

    private d(int i6) {
        this.f600a = i6;
    }
}
