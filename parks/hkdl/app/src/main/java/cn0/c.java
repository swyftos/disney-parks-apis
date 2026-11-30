package cn0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c {
    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
