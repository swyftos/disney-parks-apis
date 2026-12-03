package org.altbeacon.beacon;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class BeaconParser implements Serializable {
    protected String a;
    private Long b;
    protected Integer j;
    protected Integer k;
    protected Integer l;
    protected Integer m;
    protected Long n;
    protected Boolean p;
    protected Integer q;
    protected Integer r;
    protected Integer s;
    protected Integer t;
    protected String v;
    private static final Pattern y = Pattern.compile("i\\:(\\d+)\\-(\\d+)([blv]*)?");
    private static final Pattern z = Pattern.compile("m\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");
    private static final Pattern A = Pattern.compile("s\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f\\-]+)");
    private static final Pattern B = Pattern.compile("d\\:(\\d+)\\-(\\d+)([bl]*)?");
    private static final Pattern C = Pattern.compile("p\\:(\\d+)?\\-(\\d+)?\\:?([\\-\\d]+)?");
    private static final Pattern D = Pattern.compile("x");
    private static final char[] E = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    protected final List<Integer> c = new ArrayList();
    protected final List<Integer> d = new ArrayList();
    protected final List<Boolean> e = new ArrayList();
    protected final List<Integer> f = new ArrayList();
    protected final List<Integer> g = new ArrayList();
    protected final List<Boolean> h = new ArrayList();
    protected final List<Boolean> i = new ArrayList();
    protected byte[] o = new byte[0];
    protected Boolean u = Boolean.TRUE;
    protected int[] w = {76};
    protected List<BeaconParser> x = new ArrayList();

    public static class BeaconLayoutException extends RuntimeException {
        public BeaconLayoutException(String str) {
            super(str);
        }
    }

    private String a(byte[] bArr, int i, int i2, boolean z2) {
        int i3 = i2 - i;
        int i4 = i3 + 1;
        byte[] bArr2 = new byte[i4];
        if (z2) {
            for (int i5 = 0; i5 <= i3; i5++) {
                bArr2[i5] = bArr[((i + i4) - 1) - i5];
            }
        } else {
            for (int i6 = 0; i6 <= i3; i6++) {
                bArr2[i6] = bArr[i + i6];
            }
        }
        if (i4 < 5) {
            long jPow = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                jPow += ((long) (bArr2[(i4 - i7) - 1] & 255)) * ((long) Math.pow(256.0d, ((double) i7) * 1.0d));
            }
            return Long.toString(jPow);
        }
        String strD = d(bArr2);
        if (i4 != 16) {
            return "0x" + strD;
        }
        return strD.substring(0, 8) + "-" + strD.substring(8, 12) + "-" + strD.substring(12, 16) + "-" + strD.substring(16, 20) + "-" + strD.substring(20, 32);
    }

    private String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b)));
            sb2.append(" ");
        }
        return sb2.toString().trim();
    }

    private boolean c(byte[] bArr, int i, byte[] bArr2) {
        int length = bArr2.length;
        if (bArr.length - i < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    protected static String d(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = E;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    private int e() {
        List<Integer> list = this.d;
        int iIntValue = 0;
        if (list != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (iIntValue2 > iIntValue) {
                    iIntValue = iIntValue2;
                }
            }
        }
        List<Integer> list2 = this.g;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue3 = it2.next().intValue();
                if (iIntValue3 > iIntValue) {
                    iIntValue = iIntValue3;
                }
            }
        }
        Integer num = this.r;
        if (num != null && num.intValue() > iIntValue) {
            iIntValue = this.r.intValue();
        }
        Integer num2 = this.m;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.m.intValue();
        }
        return iIntValue + 1;
    }

    @TargetApi(9)
    private byte[] f(byte[] bArr, int i) {
        return bArr.length >= i ? bArr : Arrays.copyOf(bArr, i);
    }

    public static byte[] q(long j, int i) {
        return r(j, i, true);
    }

    public static byte[] r(long j, int i, boolean z2) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = ((i - (z2 ? i2 : (i - i2) - 1)) - 1) * 8;
            bArr[i2] = (byte) ((j & (255 << i3)) >> i3);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        String str;
        try {
            BeaconParser beaconParser = (BeaconParser) obj;
            String str2 = beaconParser.a;
            return str2 != null && str2.equals(this.a) && (str = beaconParser.v) != null && str.equals(this.v);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public c g(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return h(bArr, i, bluetoothDevice, j, new c());
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v71 */
    protected c h(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j, c cVar) {
        int i2;
        c cVar2;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterator it;
        byte[] bArrF;
        boolean z5;
        int i3;
        ?? r10;
        ?? name;
        byte[] bArr2 = bArr;
        Pb.a aVar = new Pb.a(bArr2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Pb.d dVar : aVar.a()) {
            if ((dVar.d() == 22 && this.n != null) || ((dVar.d() == 33 && this.o.length != 0) || dVar.d() == -1)) {
                arrayList.add(dVar);
                if (Jb.d.e()) {
                    Jb.d.a("BeaconParser", "Processing pdu type %02X: %s with startIndex: %d, endIndex: %d", Byte.valueOf(dVar.d()), d(bArr2), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.b()));
                }
            } else if (Jb.d.e()) {
                Jb.d.a("BeaconParser", "Ignoring pdu type %02X", Byte.valueOf(dVar.d()));
            }
        }
        int i4 = 0;
        int i5 = 0;
        if (arrayList.size() != 0) {
            Iterator it2 = arrayList.iterator();
            i2 = 0;
            int iIntValue = 0;
            boolean z6 = false;
            while (true) {
                if (!it2.hasNext()) {
                    cVar2 = null;
                    z2 = true;
                    i5 = iIntValue;
                    z3 = false;
                    break;
                }
                Pb.d dVar2 = (Pb.d) it2.next();
                cVar2 = null;
                byte[] bArrQ = new byte[i4];
                if (this.k == null || this.j.intValue() < 0) {
                    z2 = true;
                } else {
                    z2 = true;
                    bArrQ = q(l().longValue(), (this.k.intValue() - this.j.intValue()) + 1);
                }
                byte[] bArrP = p();
                if (o() != null) {
                    bArrP = r(o().longValue(), (this.m.intValue() - this.l.intValue()) + 1, i4);
                }
                int iC = dVar2.c();
                if (bArrP.length != 0) {
                    ?? r12 = (dVar2.d() == 33 && bArrP.length == 16) ? z2 : i4;
                    ?? r13 = r12;
                    if (dVar2.d() == 22 && bArrP.length == 2) {
                        r13 = r12;
                        r13 = z2;
                    }
                    if (r13 != 0 && c(bArr2, this.l.intValue() + iC, bArrP)) {
                        if (this.k == null) {
                            z4 = (dVar2.d() == 22 || dVar2.d() == 33) ? z2 : false;
                        } else if (c(bArr2, this.j.intValue() + iC, bArrQ)) {
                            z4 = z2;
                        }
                    }
                } else if (this.k != null && c(bArr2, this.j.intValue() + iC, bArrQ)) {
                    z4 = z2;
                }
                if (z4) {
                    it = it2;
                    if (Jb.d.e()) {
                        Jb.d.a("BeaconParser", "This is a recognized beacon advertisement -- %s seen", b(bArrQ));
                        Jb.d.a("BeaconParser", "Bytes are: %s", d(bArr2));
                    }
                } else {
                    if (o() == null && p().length == 0) {
                        if (Jb.d.e()) {
                            Jb.d.a("BeaconParser", "This is not a matching Beacon advertisement. (Was expecting %s.  The bytes I see are: %s", b(bArrQ), d(bArr2));
                        }
                    } else if (Jb.d.e()) {
                        Integer num = this.j;
                        it = it2;
                        Jb.d.a("BeaconParser", "This is not a matching Beacon advertisement. Was expecting %s at offset %d and %s at offset %d.  The bytes I see are: %s", b(bArrP), Integer.valueOf(this.l.intValue() + iC), b(bArrQ), Integer.valueOf((num != null ? num.intValue() : 0) + iC), d(bArr2));
                    }
                    it = it2;
                }
                if (z4) {
                    if (bArr2.length > this.t.intValue() + iC || !this.u.booleanValue()) {
                        bArrF = bArr2;
                    } else {
                        if (Jb.d.e()) {
                            Jb.d.a("BeaconParser", "Expanding buffer because it is too short to parse: " + bArr2.length + ", needed: " + (this.t.intValue() + iC), new Object[0]);
                        }
                        bArrF = f(bArr2, this.t.intValue() + iC);
                    }
                    for (int i6 = 0; i6 < this.d.size(); i6++) {
                        int iIntValue2 = this.d.get(i6).intValue() + iC;
                        if (iIntValue2 > dVar2.b() && this.i.get(i6).booleanValue()) {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Need to truncate identifier by " + (iIntValue2 - dVar2.b()), new Object[0]);
                            }
                            int iIntValue3 = this.c.get(i6).intValue() + iC;
                            int iB = dVar2.b() + 1;
                            if (iB <= iIntValue3) {
                                Jb.d.a("BeaconParser", "PDU is too short for identifer.  Packet is malformed", new Object[0]);
                                return null;
                            }
                            arrayList2.add(Gb.c.b(bArrF, iIntValue3, iB, this.e.get(i6).booleanValue()));
                        } else if (iIntValue2 <= dVar2.b() || this.u.booleanValue()) {
                            arrayList2.add(Gb.c.b(bArrF, this.c.get(i6).intValue() + iC, iIntValue2 + 1, this.e.get(i6).booleanValue()));
                        } else {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Cannot parse identifier " + i6 + " because PDU is too short.  endIndex: " + iIntValue2 + " PDU endIndex: " + dVar2.b(), new Object[0]);
                            }
                            z6 = z2;
                        }
                    }
                    for (int i7 = 0; i7 < this.g.size(); i7++) {
                        int iIntValue4 = this.g.get(i7).intValue() + iC;
                        if (iIntValue4 <= dVar2.b() || this.u.booleanValue()) {
                            arrayList3.add(Long.decode(a(bArrF, this.f.get(i7).intValue() + iC, iIntValue4, this.h.get(i7).booleanValue())));
                        } else {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Cannot parse data field " + i7 + " because PDU is too short.  endIndex: " + iIntValue4 + " PDU endIndex: " + dVar2.b() + ".  Setting value to 0", new Object[0]);
                            }
                            arrayList3.add(new Long(0L));
                        }
                    }
                    if (this.q != null) {
                        int iIntValue5 = this.r.intValue() + iC;
                        try {
                            if (iIntValue5 <= dVar2.b() || this.u.booleanValue()) {
                                int i8 = Integer.parseInt(a(bArrF, this.q.intValue() + iC, this.r.intValue() + iC, false)) + this.s.intValue();
                                if (i8 > 127) {
                                    i8 -= 256;
                                }
                                iIntValue = i8;
                            } else {
                                try {
                                    if (Jb.d.e()) {
                                        Jb.d.a("BeaconParser", "Cannot parse power field because PDU is too short.  endIndex: " + iIntValue5 + " PDU endIndex: " + dVar2.b(), new Object[0]);
                                    }
                                } catch (NullPointerException | NumberFormatException unused) {
                                }
                                z6 = z2;
                            }
                        } catch (NullPointerException | NumberFormatException unused2) {
                        }
                    } else {
                        Integer num2 = this.s;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                    }
                    bArr2 = bArrF;
                    if (!z6) {
                        i2 = iC;
                        i5 = iIntValue;
                        z3 = z2;
                        break;
                    }
                }
                i2 = iC;
                it2 = it;
                i4 = 0;
            }
        } else {
            if (Jb.d.e()) {
                Jb.d.a("BeaconParser", "No PDUs to process in this packet.", new Object[0]);
            }
            i2 = 0;
            z3 = false;
            cVar2 = null;
            z2 = true;
        }
        if (!z3) {
            return cVar2;
        }
        if (this.k != null) {
            z5 = false;
            i3 = Integer.parseInt(a(bArr2, this.j.intValue() + i2, this.k.intValue() + i2, false));
        } else {
            z5 = false;
            i3 = -1;
        }
        boolean z7 = z2;
        int i10 = Integer.parseInt(a(bArr2, i2, i2 + 1, z7));
        if (bluetoothDevice != null) {
            String address = bluetoothDevice.getAddress();
            try {
                r10 = address;
                name = bluetoothDevice.getName();
            } catch (SecurityException unused3) {
                Log.d("BeaconParser", "Cannot read device name without Manifest.permission.BLUETOOTH_CONNECT");
                r10 = address;
                name = cVar2;
            }
        } else {
            c cVar3 = cVar2;
            r10 = cVar3;
            name = cVar3;
        }
        cVar.a = arrayList2;
        cVar.b = arrayList3;
        cVar.e = i;
        cVar.k = i3;
        Long l = this.n;
        if (l != null) {
            cVar.m = (int) l.longValue();
        } else {
            cVar.m = -1;
        }
        cVar.g = r10;
        cVar.o = name;
        cVar.l = i10;
        cVar.p = this.v;
        cVar.q = (this.x.size() > 0 || this.p.booleanValue()) ? z7 : z5;
        cVar.r = j;
        cVar.s = j;
        cVar.f = i5;
        return cVar;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x});
    }

    public List<BeaconParser> i() {
        return new ArrayList(this.x);
    }

    public int[] j() {
        return this.w;
    }

    public String k() {
        return this.a;
    }

    public Long l() {
        Long l = this.b;
        if (l == null) {
            return -1L;
        }
        return l;
    }

    public int m() {
        Integer num = this.k;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int n() {
        Integer num = this.j;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Long o() {
        return this.n;
    }

    public byte[] p() {
        return this.o;
    }

    public BeaconParser s(String str) {
        int i;
        int i2;
        int i3;
        this.a = str;
        Log.d("BeaconParser", "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(",");
        this.p = Boolean.FALSE;
        for (String str2 : strArrSplit) {
            Matcher matcher = y.matcher(str2);
            boolean z2 = false;
            while (true) {
                i = 3;
                i2 = 2;
                i3 = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    int i4 = Integer.parseInt(matcher.group(1));
                    int i5 = Integer.parseInt(matcher.group(2));
                    this.e.add(Boolean.valueOf(matcher.group(3).contains("l")));
                    this.i.add(Boolean.valueOf(matcher.group(3).contains("v")));
                    this.c.add(Integer.valueOf(i4));
                    this.d.add(Integer.valueOf(i5));
                    z2 = true;
                } catch (NumberFormatException unused) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher2 = B.matcher(str2);
            while (matcher2.find()) {
                try {
                    int i6 = Integer.parseInt(matcher2.group(1));
                    int i7 = Integer.parseInt(matcher2.group(2));
                    this.h.add(Boolean.valueOf(matcher2.group(3).contains("l")));
                    this.f.add(Integer.valueOf(i6));
                    this.g.add(Integer.valueOf(i7));
                    z2 = true;
                } catch (NumberFormatException unused2) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher3 = C.matcher(str2);
            while (matcher3.find()) {
                try {
                    if (matcher3.group(1) != null && matcher3.group(2) != null) {
                        int i8 = Integer.parseInt(matcher3.group(1));
                        int i10 = Integer.parseInt(matcher3.group(2));
                        this.q = Integer.valueOf(i8);
                        this.r = Integer.valueOf(i10);
                    }
                    this.s = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    z2 = true;
                } catch (NumberFormatException unused3) {
                    throw new BeaconLayoutException("Cannot parse integer power byte offset (none) in term: " + str2);
                }
            }
            Matcher matcher4 = z.matcher(str2);
            while (matcher4.find()) {
                try {
                    int i11 = Integer.parseInt(matcher4.group(1));
                    int i12 = Integer.parseInt(matcher4.group(2));
                    this.j = Integer.valueOf(i11);
                    this.k = Integer.valueOf(i12);
                    String strGroup = matcher4.group(3);
                    try {
                        this.b = Long.decode("0x" + strGroup);
                        z2 = true;
                    } catch (NumberFormatException unused4) {
                        throw new BeaconLayoutException("Cannot parse beacon type code: " + strGroup + " in term: " + str2);
                    }
                } catch (NumberFormatException unused5) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher5 = A.matcher(str2);
            while (matcher5.find()) {
                try {
                    int i13 = Integer.parseInt(matcher5.group(i3));
                    int i14 = Integer.parseInt(matcher5.group(i2));
                    this.l = Integer.valueOf(i13);
                    this.m = Integer.valueOf(i14);
                    String strGroup2 = matcher5.group(i);
                    if ((this.m.intValue() - this.l.intValue()) + i3 == i2) {
                        try {
                            this.n = Long.decode("0x" + strGroup2);
                        } catch (NumberFormatException unused6) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str2);
                        }
                    } else {
                        if ((this.m.intValue() - this.l.intValue()) + i3 != 16) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid -- it must be 2 bytes or 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        String strReplace = strGroup2.replace("-", "");
                        if (strReplace.length() != 32) {
                            throw new BeaconLayoutException("128-bit ServiceUuid must be 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        this.o = new byte[16];
                        for (int i15 = 0; i15 < 16; i15++) {
                            int i16 = i15 * 2;
                            String strSubstring = strReplace.substring(i16, i16 + 2);
                            try {
                                this.o[15 - i15] = (byte) Integer.parseInt(strSubstring, 16);
                            } catch (NumberFormatException unused7) {
                                throw new BeaconLayoutException("Cannot parse serviceUuid byte " + strSubstring + " in term: " + str2);
                            }
                        }
                    }
                    z2 = true;
                    i = 3;
                    i2 = 2;
                    i3 = 1;
                } catch (NumberFormatException unused8) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher6 = D.matcher(str2);
            while (matcher6.find()) {
                this.p = Boolean.TRUE;
                z2 = true;
            }
            if (!z2) {
                Jb.d.a("BeaconParser", "cannot parse term %s", str2);
                throw new BeaconLayoutException("Cannot parse beacon layout term: " + str2);
            }
        }
        this.t = Integer.valueOf(e());
        return this;
    }
}
