package A3;

/* JADX INFO: compiled from: ByteArrayAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements a<byte[]> {
    @Override // A3.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int u(byte[] bArr) {
        return bArr.length;
    }

    @Override // A3.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i5) {
        return new byte[i5];
    }

    @Override // A3.a
    public String s() {
        return "ByteArrayPool";
    }

    @Override // A3.a
    public int t() {
        return 1;
    }
}
