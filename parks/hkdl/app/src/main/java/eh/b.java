package eh;

import ph.k;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements v<byte[]> {
    private final byte[] a;

    public b(byte[] bArr) {
        this.a = (byte[]) k.e(bArr);
    }

    @Override // wg.v
    public void a() {
    }

    @Override // wg.v
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // wg.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.a;
    }

    @Override // wg.v
    public int getSize() {
        return this.a.length;
    }
}
