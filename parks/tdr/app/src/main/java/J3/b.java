package J3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements p111w3.a.InterfaceC0228a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.d f1429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.b f1430b;

    public b(A3.d dVar, A3.b bVar) {
        this.f1429a = dVar;
        this.f1430b = bVar;
    }

    @Override // p111w3.a.InterfaceC0228a
    public void a(Bitmap bitmap) {
        this.f1429a.c(bitmap);
    }

    @Override // p111w3.a.InterfaceC0228a
    public byte[] b(int i5) {
        A3.b bVar = this.f1430b;
        return bVar == null ? new byte[i5] : (byte[]) bVar.c(i5, byte[].class);
    }

    @Override // p111w3.a.InterfaceC0228a
    public Bitmap c(int i5, int i6, Bitmap.Config config) {
        return this.f1429a.e(i5, i6, config);
    }

    @Override // p111w3.a.InterfaceC0228a
    public int[] d(int i5) {
        A3.b bVar = this.f1430b;
        return bVar == null ? new int[i5] : (int[]) bVar.c(i5, int[].class);
    }

    @Override // p111w3.a.InterfaceC0228a
    public void e(byte[] bArr) {
        A3.b bVar = this.f1430b;
        if (bVar == null) {
            return;
        }
        bVar.e(bArr);
    }

    @Override // p111w3.a.InterfaceC0228a
    public void f(int[] iArr) {
        A3.b bVar = this.f1430b;
        if (bVar == null) {
            return;
        }
        bVar.e(iArr);
    }
}
