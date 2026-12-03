package p117y;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f21403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f21404b;

    b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f21403a = outputStream;
        this.f21404b = byteOrder;
    }

    public void E(int i5) throws IOException {
        i((short) i5);
    }

    public void a(ByteOrder byteOrder) {
        this.f21404b = byteOrder;
    }

    public void c(int i5) throws IOException {
        this.f21403a.write(i5);
    }

    public void h(int i5) throws IOException {
        ByteOrder byteOrder = this.f21404b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f21403a.write(i5 & 255);
            this.f21403a.write((i5 >>> 8) & 255);
            this.f21403a.write((i5 >>> 16) & 255);
            this.f21403a.write((i5 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f21403a.write((i5 >>> 24) & 255);
            this.f21403a.write((i5 >>> 16) & 255);
            this.f21403a.write((i5 >>> 8) & 255);
            this.f21403a.write(i5 & 255);
        }
    }

    public void i(short s5) throws IOException {
        ByteOrder byteOrder = this.f21404b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f21403a.write(s5 & 255);
            this.f21403a.write((s5 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f21403a.write((s5 >>> 8) & 255);
            this.f21403a.write(s5 & 255);
        }
    }

    public void k(long j5) throws IOException {
        h((int) j5);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f21403a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i5, int i6) throws IOException {
        this.f21403a.write(bArr, i5, i6);
    }
}
