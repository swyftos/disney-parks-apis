package ah;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements a<byte[]> {
    @Override // ah.a
    public int b() {
        return 1;
    }

    @Override // ah.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // ah.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }

    @Override // ah.a
    public String getTag() {
        return "ByteArrayPool";
    }
}
