package p042d1;

import J0.InterfaceC0890i;
import J0.r;
import M0.v;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface O {

    /* JADX INFO: compiled from: TrackOutput.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f32519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32521d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f32518a = i10;
            this.f32519b = bArr;
            this.f32520c = i11;
            this.f32521d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f32518a == aVar.f32518a && this.f32520c == aVar.f32520c && this.f32521d == aVar.f32521d && Arrays.equals(this.f32519b, aVar.f32519b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f32518a * 31) + Arrays.hashCode(this.f32519b)) * 31) + this.f32520c) * 31) + this.f32521d;
        }
    }

    void a(v vVar, int i10, int i11);

    int b(InterfaceC0890i interfaceC0890i, int i10, boolean z10, int i11) throws IOException;

    void c(long j10, int i10, int i11, int i12, a aVar);

    default void d(v vVar, int i10) {
        a(vVar, i10, 0);
    }

    default int e(InterfaceC0890i interfaceC0890i, int i10, boolean z10) throws IOException {
        return b(interfaceC0890i, i10, z10, 0);
    }

    void f(r rVar);
}
