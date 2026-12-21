package p313y;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f60733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f60734b;

    b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f60733a = outputStream;
        this.f60734b = byteOrder;
    }

    public void D(int i10) throws IOException {
        i((short) i10);
    }

    public void a(ByteOrder byteOrder) {
        this.f60734b = byteOrder;
    }

    public void c(int i10) throws IOException {
        this.f60733a.write(i10);
    }

    public void h(int i10) throws IOException {
        ByteOrder byteOrder = this.f60734b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f60733a.write(i10 & 255);
            this.f60733a.write((i10 >>> 8) & 255);
            this.f60733a.write((i10 >>> 16) & 255);
            this.f60733a.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f60733a.write((i10 >>> 24) & 255);
            this.f60733a.write((i10 >>> 16) & 255);
            this.f60733a.write((i10 >>> 8) & 255);
            this.f60733a.write(i10 & 255);
        }
    }

    public void i(short s10) throws IOException {
        ByteOrder byteOrder = this.f60734b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f60733a.write(s10 & 255);
            this.f60733a.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f60733a.write((s10 >>> 8) & 255);
            this.f60733a.write(s10 & 255);
        }
    }

    public void k(long j10) throws IOException {
        h((int) j10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f60733a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f60733a.write(bArr, i10, i11);
    }
}
