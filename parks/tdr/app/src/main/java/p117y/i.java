package p117y;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import p062m0.h;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f21448g = "Exif\u0000\u0000".getBytes(g.f21415e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f21449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f21450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f21451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21454f;

    /* JADX INFO: compiled from: ExifOutputStream.java */
    static final class a {
        public static boolean a(short s5) {
            return (s5 < -64 || s5 > -49 || s5 == -60 || s5 == -56 || s5 == -52) ? false : true;
        }
    }

    public i(OutputStream outputStream, h hVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f21450b = new byte[1];
        this.f21451c = ByteBuffer.allocate(4);
        this.f21452d = 0;
        this.f21449a = hVar;
    }

    private int a(int i5, byte[] bArr, int i6, int i7) {
        int iMin = Math.min(i7, i5 - this.f21451c.position());
        this.f21451c.put(bArr, i6, iMin);
        return iMin;
    }

    private void c(b bVar) throws IOException {
        j[][] jVarArr = h.f21429i;
        int[] iArr = new int[jVarArr.length];
        int[] iArr2 = new int[jVarArr.length];
        for (j jVar : h.f21427g) {
            for (int i5 = 0; i5 < h.f21429i.length; i5++) {
                this.f21449a.c(i5).remove(jVar.f21456b);
            }
        }
        if (!this.f21449a.c(1).isEmpty()) {
            this.f21449a.c(0).put(h.f21427g[1].f21456b, g.f(0L, this.f21449a.d()));
        }
        if (!this.f21449a.c(2).isEmpty()) {
            this.f21449a.c(0).put(h.f21427g[2].f21456b, g.f(0L, this.f21449a.d()));
        }
        if (!this.f21449a.c(3).isEmpty()) {
            this.f21449a.c(1).put(h.f21427g[3].f21456b, g.f(0L, this.f21449a.d()));
        }
        for (int i6 = 0; i6 < h.f21429i.length; i6++) {
            Iterator<Map.Entry<String, g>> it = this.f21449a.c(i6).entrySet().iterator();
            int i7 = 0;
            while (it.hasNext()) {
                int iJ = it.next().getValue().j();
                if (iJ > 4) {
                    i7 += iJ;
                }
            }
            iArr2[i6] = iArr2[i6] + i7;
        }
        int size = 8;
        for (int i8 = 0; i8 < h.f21429i.length; i8++) {
            if (!this.f21449a.c(i8).isEmpty()) {
                iArr[i8] = size;
                size += (this.f21449a.c(i8).size() * 12) + 6 + iArr2[i8];
            }
        }
        int i9 = size + 8;
        if (!this.f21449a.c(1).isEmpty()) {
            this.f21449a.c(0).put(h.f21427g[1].f21456b, g.f(iArr[1], this.f21449a.d()));
        }
        if (!this.f21449a.c(2).isEmpty()) {
            this.f21449a.c(0).put(h.f21427g[2].f21456b, g.f(iArr[2], this.f21449a.d()));
        }
        if (!this.f21449a.c(3).isEmpty()) {
            this.f21449a.c(1).put(h.f21427g[3].f21456b, g.f(iArr[3], this.f21449a.d()));
        }
        bVar.E(i9);
        bVar.write(f21448g);
        bVar.i(this.f21449a.d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.a(this.f21449a.d());
        bVar.E(42);
        bVar.k(8L);
        for (int i10 = 0; i10 < h.f21429i.length; i10++) {
            if (!this.f21449a.c(i10).isEmpty()) {
                bVar.E(this.f21449a.c(i10).size());
                int size2 = iArr[i10] + 2 + (this.f21449a.c(i10).size() * 12) + 4;
                for (Map.Entry<String, g> entry : this.f21449a.c(i10).entrySet()) {
                    int i11 = ((j) h.h(h.b.f21437f.get(i10).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f21455a;
                    g value = entry.getValue();
                    int iJ2 = value.j();
                    bVar.E(i11);
                    bVar.E(value.f21419a);
                    bVar.h(value.f21420b);
                    if (iJ2 > 4) {
                        bVar.k(size2);
                        size2 += iJ2;
                    } else {
                        bVar.write(value.f21422d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                bVar.c(0);
                                iJ2++;
                            }
                        }
                    }
                }
                bVar.k(0L);
                Iterator<Map.Entry<String, g>> it2 = this.f21449a.c(i10).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f21422d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i5, int i6) throws IOException {
        while (true) {
            int i7 = this.f21453e;
            if ((i7 <= 0 && this.f21454f <= 0 && this.f21452d == 2) || i6 <= 0) {
                break;
            }
            if (i7 > 0) {
                int iMin = Math.min(i6, i7);
                i6 -= iMin;
                this.f21453e -= iMin;
                i5 += iMin;
            }
            int i8 = this.f21454f;
            if (i8 > 0) {
                int iMin2 = Math.min(i6, i8);
                ((FilterOutputStream) this).out.write(bArr, i5, iMin2);
                i6 -= iMin2;
                this.f21454f -= iMin2;
                i5 += iMin2;
            }
            if (i6 == 0) {
                return;
            }
            int i9 = this.f21452d;
            if (i9 == 0) {
                int iA = a(2, bArr, i5, i6);
                i5 += iA;
                i6 -= iA;
                if (this.f21451c.position() < 2) {
                    return;
                }
                this.f21451c.rewind();
                if (this.f21451c.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.f21451c.array(), 0, 2);
                this.f21452d = 1;
                this.f21451c.rewind();
                b bVar = new b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                bVar.i((short) -31);
                c(bVar);
            } else if (i9 != 1) {
                continue;
            } else {
                int iA2 = a(4, bArr, i5, i6);
                i5 += iA2;
                i6 -= iA2;
                if (this.f21451c.position() == 2 && this.f21451c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f21451c.array(), 0, 2);
                    this.f21451c.rewind();
                }
                if (this.f21451c.position() < 4) {
                    return;
                }
                this.f21451c.rewind();
                short s5 = this.f21451c.getShort();
                if (s5 == -31) {
                    this.f21453e = (this.f21451c.getShort() & 65535) - 2;
                    this.f21452d = 2;
                } else if (a.a(s5)) {
                    ((FilterOutputStream) this).out.write(this.f21451c.array(), 0, 4);
                    this.f21452d = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.f21451c.array(), 0, 4);
                    this.f21454f = (this.f21451c.getShort() & 65535) - 2;
                }
                this.f21451c.rewind();
            }
        }
        if (i6 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i5, i6);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i5) throws IOException {
        byte[] bArr = this.f21450b;
        bArr[0] = (byte) (i5 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
