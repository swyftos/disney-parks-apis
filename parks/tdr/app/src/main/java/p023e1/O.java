package p023e1;

import K0.InterfaceC0402i;
import K0.r;
import N0.v;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface O {

    /* JADX INFO: compiled from: TrackOutput.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f17012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17014d;

        public a(int i5, byte[] bArr, int i6, int i7) {
            this.f17011a = i5;
            this.f17012b = bArr;
            this.f17013c = i6;
            this.f17014d = i7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f17011a == aVar.f17011a && this.f17013c == aVar.f17013c && this.f17014d == aVar.f17014d && Arrays.equals(this.f17012b, aVar.f17012b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f17011a * 31) + Arrays.hashCode(this.f17012b)) * 31) + this.f17013c) * 31) + this.f17014d;
        }
    }

    void a(r rVar);

    void b(long j5, int i5, int i6, int i7, a aVar);

    void c(v vVar, int i5, int i6);

    int d(InterfaceC0402i interfaceC0402i, int i5, boolean z4, int i6) throws IOException;

    default void e(v vVar, int i5) {
        c(vVar, i5, 0);
    }

    default int f(InterfaceC0402i interfaceC0402i, int i5, boolean z4) throws IOException {
        return d(interfaceC0402i, i5, z4, 0);
    }
}
