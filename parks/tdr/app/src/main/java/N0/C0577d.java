package N0;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: N0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodecSpecificDataUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0577d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f3070a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f3071b = {"", "A", "B", "C"};

    public static String a(int i5, int i6, int i7) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    public static List<byte[]> b(boolean z4) {
        return Collections.singletonList(z4 ? new byte[]{1} : new byte[]{0});
    }

    public static String c(int i5, boolean z4, int i6, int i7, int[] iArr, int i8) {
        StringBuilder sb = new StringBuilder(G.F("hvc1.%s%d.%X.%c%d", f3071b[i5], Integer.valueOf(i6), Integer.valueOf(i7), Character.valueOf(z4 ? 'H' : 'L'), Integer.valueOf(i8)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i9])));
        }
        return sb.toString();
    }

    public static byte[] d(byte[] bArr, int i5, int i6) {
        byte[] bArr2 = f3070a;
        byte[] bArr3 = new byte[bArr2.length + i6];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i5, bArr3, bArr2.length, i6);
        return bArr3;
    }

    public static Pair<Integer, Integer> e(byte[] bArr) {
        v vVar = new v(bArr);
        vVar.U(9);
        int iH = vVar.H();
        vVar.U(20);
        return Pair.create(Integer.valueOf(vVar.L()), Integer.valueOf(iH));
    }

    public static boolean f(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }
}
