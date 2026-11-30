package ho0;

/* JADX INFO: loaded from: classes31.dex */
public final class d {
    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
