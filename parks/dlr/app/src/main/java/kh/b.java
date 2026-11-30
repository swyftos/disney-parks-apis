package kh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements vg.a.InterfaceC0324a {
    private final ah.d a;
    private final ah.b b;

    public b(ah.d dVar, ah.b bVar) {
        this.a = dVar;
        this.b = bVar;
    }

    @Override // vg.a.InterfaceC0324a
    public byte[] a(int i) {
        ah.b bVar = this.b;
        return bVar == null ? new byte[i] : (byte[]) bVar.c(i, byte[].class);
    }

    @Override // vg.a.InterfaceC0324a
    public Bitmap b(int i, int i2, Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // vg.a.InterfaceC0324a
    public void c(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // vg.a.InterfaceC0324a
    public int[] d(int i) {
        ah.b bVar = this.b;
        return bVar == null ? new int[i] : (int[]) bVar.c(i, int[].class);
    }

    @Override // vg.a.InterfaceC0324a
    public void e(byte[] bArr) {
        ah.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // vg.a.InterfaceC0324a
    public void f(int[] iArr) {
        ah.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
