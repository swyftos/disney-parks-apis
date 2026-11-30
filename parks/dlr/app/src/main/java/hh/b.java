package hh;

import sh.k;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b implements v<byte[]> {
    private final byte[] a;

    public b(byte[] bArr) {
        this.a = (byte[]) k.d(bArr);
    }

    @Override // zg.v
    public Class<byte[]> a() {
        return byte[].class;
    }

    @Override // zg.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.a;
    }

    @Override // zg.v
    public void c() {
    }

    @Override // zg.v
    public int getSize() {
        return this.a.length;
    }
}
