package G3;

import R3.k;
import p126z3.c;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements c<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f1116a;

    public b(byte[] bArr) {
        this.f1116a = (byte[]) k.d(bArr);
    }

    @Override // p126z3.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f1116a;
    }

    @Override // p126z3.c
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // p126z3.c
    public int d() {
        return this.f1116a.length;
    }

    @Override // p126z3.c
    public void b() {
    }
}
