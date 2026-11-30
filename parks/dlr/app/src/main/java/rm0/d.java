package rm0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d {
    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
