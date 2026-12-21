package M4;

import java.io.OutputStream;

/* JADX INFO: renamed from: M4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1516g extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8255a = 0;

    C1516g() {
    }

    final long a() {
        return this.f8255a;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f8255a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f8255a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.f8255a += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
