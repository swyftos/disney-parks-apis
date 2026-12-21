package p313y;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import p146l0.h;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f60778g = "Exif\u0000\u0000".getBytes(g.f60745e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f60779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f60780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f60781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60784f;

    /* JADX INFO: compiled from: ExifOutputStream.java */
    static final class a {
        public static boolean a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public i(OutputStream outputStream, h hVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f60780b = new byte[1];
        this.f60781c = ByteBuffer.allocate(4);
        this.f60782d = 0;
        this.f60779a = hVar;
    }

    private int a(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f60781c.position());
        this.f60781c.put(bArr, i11, iMin);
        return iMin;
    }

    private void c(b bVar) throws IOException {
        j[][] jVarArr = h.f60759i;
        int[] iArr = new int[jVarArr.length];
        int[] iArr2 = new int[jVarArr.length];
        for (j jVar : h.f60757g) {
            for (int i10 = 0; i10 < h.f60759i.length; i10++) {
                this.f60779a.c(i10).remove(jVar.f60786b);
            }
        }
        if (!this.f60779a.c(1).isEmpty()) {
            this.f60779a.c(0).put(h.f60757g[1].f60786b, g.f(0L, this.f60779a.d()));
        }
        if (!this.f60779a.c(2).isEmpty()) {
            this.f60779a.c(0).put(h.f60757g[2].f60786b, g.f(0L, this.f60779a.d()));
        }
        if (!this.f60779a.c(3).isEmpty()) {
            this.f60779a.c(1).put(h.f60757g[3].f60786b, g.f(0L, this.f60779a.d()));
        }
        for (int i11 = 0; i11 < h.f60759i.length; i11++) {
            Iterator<Map.Entry<String, g>> it = this.f60779a.c(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iJ = it.next().getValue().j();
                if (iJ > 4) {
                    i12 += iJ;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < h.f60759i.length; i13++) {
            if (!this.f60779a.c(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.f60779a.c(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size + 8;
        if (!this.f60779a.c(1).isEmpty()) {
            this.f60779a.c(0).put(h.f60757g[1].f60786b, g.f(iArr[1], this.f60779a.d()));
        }
        if (!this.f60779a.c(2).isEmpty()) {
            this.f60779a.c(0).put(h.f60757g[2].f60786b, g.f(iArr[2], this.f60779a.d()));
        }
        if (!this.f60779a.c(3).isEmpty()) {
            this.f60779a.c(1).put(h.f60757g[3].f60786b, g.f(iArr[3], this.f60779a.d()));
        }
        bVar.D(i14);
        bVar.write(f60778g);
        bVar.i(this.f60779a.d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.a(this.f60779a.d());
        bVar.D(42);
        bVar.k(8L);
        for (int i15 = 0; i15 < h.f60759i.length; i15++) {
            if (!this.f60779a.c(i15).isEmpty()) {
                bVar.D(this.f60779a.c(i15).size());
                int size2 = iArr[i15] + 2 + (this.f60779a.c(i15).size() * 12) + 4;
                for (Map.Entry<String, g> entry : this.f60779a.c(i15).entrySet()) {
                    int i16 = ((j) h.h(h.b.f60767f.get(i15).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f60785a;
                    g value = entry.getValue();
                    int iJ2 = value.j();
                    bVar.D(i16);
                    bVar.D(value.f60749a);
                    bVar.h(value.f60750b);
                    if (iJ2 > 4) {
                        bVar.k(size2);
                        size2 += iJ2;
                    } else {
                        bVar.write(value.f60752d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                bVar.c(0);
                                iJ2++;
                            }
                        }
                    }
                }
                bVar.k(0L);
                Iterator<Map.Entry<String, g>> it2 = this.f60779a.c(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f60752d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f60783e;
            if ((i12 <= 0 && this.f60784f <= 0 && this.f60782d == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.f60783e -= iMin;
                i10 += iMin;
            }
            int i13 = this.f60784f;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.f60784f -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.f60782d;
            if (i14 == 0) {
                int iA = a(2, bArr, i10, i11);
                i10 += iA;
                i11 -= iA;
                if (this.f60781c.position() < 2) {
                    return;
                }
                this.f60781c.rewind();
                if (this.f60781c.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.f60781c.array(), 0, 2);
                this.f60782d = 1;
                this.f60781c.rewind();
                b bVar = new b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                bVar.i((short) -31);
                c(bVar);
            } else if (i14 != 1) {
                continue;
            } else {
                int iA2 = a(4, bArr, i10, i11);
                i10 += iA2;
                i11 -= iA2;
                if (this.f60781c.position() == 2 && this.f60781c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f60781c.array(), 0, 2);
                    this.f60781c.rewind();
                }
                if (this.f60781c.position() < 4) {
                    return;
                }
                this.f60781c.rewind();
                short s10 = this.f60781c.getShort();
                if (s10 == -31) {
                    this.f60783e = (this.f60781c.getShort() & 65535) - 2;
                    this.f60782d = 2;
                } else if (a.a(s10)) {
                    ((FilterOutputStream) this).out.write(this.f60781c.array(), 0, 4);
                    this.f60782d = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.f60781c.array(), 0, 4);
                    this.f60784f = (this.f60781c.getShort() & 65535) - 2;
                }
                this.f60781c.rewind();
            }
        }
        if (i11 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f60780b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
