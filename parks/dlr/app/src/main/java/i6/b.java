package i6;

import com.google.common.base.l;
import com.google.common.base.s;
import e6.u;
import h6.c0;
import h6.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements u.a {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public b(String str, byte[] bArr, int i, int i2) {
        d(str, bArr, i2);
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    private static String c(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("track types = ");
        l.j(',').c(sb, list);
        return sb.toString();
    }

    private static void d(String str, byte[] bArr, int i) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i == 23 && bArr.length == 4) {
                    z = true;
                }
                s.d(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                s.d(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i == 78 && bArr.length == 8) {
                    z = true;
                }
                s.d(z);
                break;
            case "auxiliary.tracks.map":
                s.d(i == 0);
                break;
        }
    }

    public List<Integer> b() {
        s.z(this.a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b = this.b[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(this.b[i + 2]));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && Arrays.equals(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strC;
        int i = this.d;
        if (i != 0) {
            if (i == 1) {
                strC = q0.H(this.b);
            } else if (i == 23) {
                strC = String.valueOf(Float.intBitsToFloat(com.google.common.primitives.g.i(this.b)));
            } else if (i == 67) {
                strC = String.valueOf(com.google.common.primitives.g.i(this.b));
            } else if (i == 75) {
                strC = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i != 78) {
                strC = q0.x1(this.b);
            } else {
                strC = String.valueOf(new c0(this.b).X());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            strC = c(b());
        } else {
            strC = q0.x1(this.b);
        }
        return "mdta: key=" + this.a + ", value=" + strC;
    }
}
