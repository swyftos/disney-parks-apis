package ah;

/* JADX INFO: loaded from: classes13.dex */
public final class h implements a<int[]> {
    @Override // ah.a
    public int b() {
        return 4;
    }

    @Override // ah.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // ah.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i) {
        return new int[i];
    }

    @Override // ah.a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
