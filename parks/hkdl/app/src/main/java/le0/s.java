package le0;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class s implements vd0.u {
    private static final Pattern a = Pattern.compile("[0-9]+");

    protected static int b(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    protected static void c(String str) {
        if (!a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    private static ce0.b h(boolean[] zArr, int i, int i2, int i3) {
        int length = zArr.length;
        int i4 = i3 + length;
        int iMax = Math.max(i, i4);
        int iMax2 = Math.max(1, i2);
        int i5 = iMax / i4;
        int i6 = (iMax - (length * i5)) / 2;
        ce0.b bVar = new ce0.b(iMax, iMax2);
        int i7 = 0;
        while (i7 < length) {
            if (zArr[i7]) {
                bVar.t(i6, 0, i5, iMax2);
            }
            i7++;
            i6 += i5;
        }
        return bVar;
    }

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<vd0.g, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        }
        Collection<vd0.a> collectionG = g();
        if (collectionG == null || collectionG.contains(aVar)) {
            int iF = f();
            if (map != null) {
                vd0.g gVar = vd0.g.MARGIN;
                if (map.containsKey(gVar)) {
                    iF = Integer.parseInt(map.get(gVar).toString());
                }
            }
            return h(e(str, map), i, i2, iF);
        }
        throw new IllegalArgumentException("Can only encode " + collectionG + ", but got " + aVar);
    }

    public abstract boolean[] d(String str);

    public boolean[] e(String str, Map<vd0.g, ?> map) {
        return d(str);
    }

    public int f() {
        return 10;
    }

    protected abstract Collection<vd0.a> g();
}
