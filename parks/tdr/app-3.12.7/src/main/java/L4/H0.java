package L4;

import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class H0 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5573a = 0;

    H0() {
    }

    final long a() {
        return this.f5573a;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f5573a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f5573a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.f5573a += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
