package A3;

/* JADX INFO: compiled from: IntegerArrayAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements a<int[]> {
    @Override // A3.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int u(int[] iArr) {
        return iArr.length;
    }

    @Override // A3.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i5) {
        return new int[i5];
    }

    @Override // A3.a
    public String s() {
        return "IntegerArrayPool";
    }

    @Override // A3.a
    public int t() {
        return 4;
    }
}
