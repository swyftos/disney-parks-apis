package hh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements qg.a.InterfaceC0236a {
    private final xg.d a;
    private final xg.b b;

    public b(xg.d dVar, xg.b bVar) {
        this.a = dVar;
        this.b = bVar;
    }

    @Override // qg.a.InterfaceC0236a
    public byte[] a(int i) {
        xg.b bVar = this.b;
        return bVar == null ? new byte[i] : (byte[]) bVar.c(i, byte[].class);
    }

    @Override // qg.a.InterfaceC0236a
    public Bitmap b(int i, int i2, Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // qg.a.InterfaceC0236a
    public void c(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // qg.a.InterfaceC0236a
    public int[] d(int i) {
        xg.b bVar = this.b;
        return bVar == null ? new int[i] : (int[]) bVar.c(i, int[].class);
    }

    @Override // qg.a.InterfaceC0236a
    public void e(byte[] bArr) {
        xg.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // qg.a.InterfaceC0236a
    public void f(int[] iArr) {
        xg.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
