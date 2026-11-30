package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract /* synthetic */ class q {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8};

    public static /* synthetic */ int[] a(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ int b(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }
}
