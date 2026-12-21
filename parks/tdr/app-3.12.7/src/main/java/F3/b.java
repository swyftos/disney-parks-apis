package F3;

import Q3.k;
import p317y3.c;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements c<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f1996a;

    public b(byte[] bArr) {
        this.f1996a = (byte[]) k.d(bArr);
    }

    @Override // p317y3.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f1996a;
    }

    @Override // p317y3.c
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // p317y3.c
    public int d() {
        return this.f1996a.length;
    }

    @Override // p317y3.c
    public void b() {
    }
}
