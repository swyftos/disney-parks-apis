package W5;

import java.io.OutputStream;

/* JADX INFO: compiled from: LengthCountingOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f12723a = 0;

    b() {
    }

    long a() {
        return this.f12723a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f12723a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f12723a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
            this.f12723a += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
