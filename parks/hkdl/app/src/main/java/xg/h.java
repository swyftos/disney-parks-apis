package xg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h implements a<int[]> {
    @Override // xg.a
    public int b() {
        return 4;
    }

    @Override // xg.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // xg.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i) {
        return new int[i];
    }

    @Override // xg.a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
