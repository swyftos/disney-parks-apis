package a6;

import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x5.u;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b implements u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f598d;

    public b(String str, byte[] bArr, int i6, int i7) {
        f(str, bArr, i7);
        this.f595a = str;
        this.f596b = bArr;
        this.f597c = i6;
        this.f598d = i7;
    }

    private static String e(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("track types = ");
        com.google.common.base.i.h(',').c(sb, list);
        return sb.toString();
    }

    private static void f(String str, byte[] bArr, int i6) {
        byte b7;
        str.getClass();
        boolean z6 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i6 == 23 && bArr.length == 4) {
                    z6 = true;
                }
                p.d(z6);
                break;
            case "auxiliary.tracks.interleaved":
                if (i6 == 75 && bArr.length == 1 && ((b7 = bArr[0]) == 0 || b7 == 1)) {
                    z6 = true;
                }
                p.d(z6);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i6 == 78 && bArr.length == 8) {
                    z6 = true;
                }
                p.d(z6);
                break;
            case "auxiliary.tracks.map":
                p.d(i6 == 0);
                break;
        }
    }

    public List<Integer> d() {
        p.z(this.f595a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b7 = this.f596b[1];
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < b7; i6++) {
            arrayList.add(Integer.valueOf(this.f596b[i6 + 2]));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f595a.equals(bVar.f595a) && Arrays.equals(this.f596b, bVar.f596b) && this.f597c == bVar.f597c && this.f598d == bVar.f598d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f595a.hashCode()) * 31) + Arrays.hashCode(this.f596b)) * 31) + this.f597c) * 31) + this.f598d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strE;
        int i6 = this.f598d;
        if (i6 != 0) {
            if (i6 == 1) {
                strE = t0.H(this.f596b);
            } else if (i6 == 23) {
                strE = String.valueOf(Float.intBitsToFloat(com.google.common.primitives.g.i(this.f596b)));
            } else if (i6 == 67) {
                strE = String.valueOf(com.google.common.primitives.g.i(this.f596b));
            } else if (i6 == 75) {
                strE = String.valueOf(Byte.toUnsignedInt(this.f596b[0]));
            } else if (i6 != 78) {
                strE = t0.B1(this.f596b);
            } else {
                strE = String.valueOf(new e0(this.f596b).X());
            }
        } else if (this.f595a.equals("auxiliary.tracks.map")) {
            strE = e(d());
        } else {
            strE = t0.B1(this.f596b);
        }
        return "mdta: key=" + this.f595a + ", value=" + strE;
    }
}
