package I3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements p278v3.a.InterfaceC0540a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.d f2732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.b f2733b;

    public b(p330z3.d dVar, p330z3.b bVar) {
        this.f2732a = dVar;
        this.f2733b = bVar;
    }

    @Override // p278v3.a.InterfaceC0540a
    public void a(Bitmap bitmap) {
        this.f2732a.c(bitmap);
    }

    @Override // p278v3.a.InterfaceC0540a
    public byte[] b(int i10) {
        p330z3.b bVar = this.f2733b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // p278v3.a.InterfaceC0540a
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return this.f2732a.e(i10, i11, config);
    }

    @Override // p278v3.a.InterfaceC0540a
    public int[] d(int i10) {
        p330z3.b bVar = this.f2733b;
        return bVar == null ? new int[i10] : (int[]) bVar.c(i10, int[].class);
    }

    @Override // p278v3.a.InterfaceC0540a
    public void e(byte[] bArr) {
        p330z3.b bVar = this.f2733b;
        if (bVar == null) {
            return;
        }
        bVar.e(bArr);
    }

    @Override // p278v3.a.InterfaceC0540a
    public void f(int[] iArr) {
        p330z3.b bVar = this.f2733b;
        if (bVar == null) {
            return;
        }
        bVar.e(iArr);
    }
}
