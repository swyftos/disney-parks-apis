package xg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements a<byte[]> {
    @Override // xg.a
    public int b() {
        return 1;
    }

    @Override // xg.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // xg.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }

    @Override // xg.a
    public String getTag() {
        return "ByteArrayPool";
    }
}
