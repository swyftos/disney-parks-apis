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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class BeaconParser implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f49679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f49680b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Integer f49688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Integer f49689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Integer f49690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected Integer f49691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Long f49692n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Boolean f49694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Integer f49695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Integer f49696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Integer f49697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected Integer f49698t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected String f49700v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f49677y = Pattern.compile("i\\:(\\d+)\\-(\\d+)([blv]*)?");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f49678z = Pattern.compile("m\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f49672A = Pattern.compile("s\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f\\-]+)");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Pattern f49673B = Pattern.compile("d\\:(\\d+)\\-(\\d+)([bl]*)?");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Pattern f49674C = Pattern.compile("p\\:(\\d+)?\\-(\\d+)?\\:?([\\-\\d]+)?");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Pattern f49675D = Pattern.compile("x");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final char[] f49676E = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List<Integer> f49681c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List<Integer> f49682d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final List<Boolean> f49683e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final List<Integer> f49684f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final List<Integer> f49685g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final List<Boolean> f49686h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final List<Boolean> f49687i = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected byte[] f49693o = new byte[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected Boolean f49699u = Boolean.TRUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int[] f49701w = {76};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected List<BeaconParser> f49702x = new ArrayList();

    public static class BeaconLayoutException extends RuntimeException {
        public BeaconLayoutException(String str) {
            super(str);
        }
    }

    private String a(byte[] bArr, int i10, int i11, boolean z10) {
        int i12 = i11 - i10;
        int i13 = i12 + 1;
        byte[] bArr2 = new byte[i13];
        if (z10) {
            for (int i14 = 0; i14 <= i12; i14++) {
                bArr2[i14] = bArr[((i10 + i13) - 1) - i14];
            }
        } else {
            for (int i15 = 0; i15 <= i12; i15++) {
                bArr2[i15] = bArr[i10 + i15];
            }
        }
        if (i13 < 5) {
            long jPow = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                jPow += ((long) (bArr2[(i13 - i16) - 1] & 255)) * ((long) Math.pow(256.0d, ((double) i16) * 1.0d));
            }
            return Long.toString(jPow);
        }
        String strD = d(bArr2);
        if (i13 != 16) {
            return "0x" + strD;
        }
        return strD.substring(0, 8) + "-" + strD.substring(8, 12) + "-" + strD.substring(12, 16) + "-" + strD.substring(16, 20) + "-" + strD.substring(20, 32);
    }

    private String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b10)));
            sb2.append(" ");
        }
        return sb2.toString().trim();
    }

    private boolean c(byte[] bArr, int i10, byte[] bArr2) {
        int length = bArr2.length;
        if (bArr.length - i10 < length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (bArr[i10 + i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    protected static String d(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            char[] cArr2 = f49676E;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    private int e() {
        List<Integer> list = this.f49682d;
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
        List<Integer> list2 = this.f49685g;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue3 = it2.next().intValue();
                if (iIntValue3 > iIntValue) {
                    iIntValue = iIntValue3;
                }
            }
        }
        Integer num = this.f49696r;
        if (num != null && num.intValue() > iIntValue) {
            iIntValue = this.f49696r.intValue();
        }
        Integer num2 = this.f49691m;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.f49691m.intValue();
        }
        return iIntValue + 1;
    }

    @TargetApi(9)
    private byte[] f(byte[] bArr, int i10) {
        return bArr.length >= i10 ? bArr : Arrays.copyOf(bArr, i10);
    }

    public static byte[] q(long j10, int i10) {
        return r(j10, i10, true);
    }

    public static byte[] r(long j10, int i10, boolean z10) {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = ((i10 - (z10 ? i11 : (i10 - i11) - 1)) - 1) * 8;
            bArr[i11] = (byte) ((j10 & (255 << i12)) >> i12);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        String str;
        try {
            BeaconParser beaconParser = (BeaconParser) obj;
            String str2 = beaconParser.f49679a;
            return str2 != null && str2.equals(this.f49679a) && (str = beaconParser.f49700v) != null && str.equals(this.f49700v);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public c g(byte[] bArr, int i10, BluetoothDevice bluetoothDevice, long j10) {
        return h(bArr, i10, bluetoothDevice, j10, new c());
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
    protected c h(byte[] bArr, int i10, BluetoothDevice bluetoothDevice, long j10, c cVar) {
        int i11;
        c cVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        Iterator it;
        byte[] bArrF;
        boolean z13;
        int i12;
        ?? r10;
        ?? name;
        byte[] bArr2 = bArr;
        Pb.a aVar = new Pb.a(bArr2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Pb.d dVar : aVar.a()) {
            if ((dVar.d() == 22 && this.f49692n != null) || ((dVar.d() == 33 && this.f49693o.length != 0) || dVar.d() == -1)) {
                arrayList.add(dVar);
                if (Jb.d.e()) {
                    Jb.d.a("BeaconParser", "Processing pdu type %02X: %s with startIndex: %d, endIndex: %d", Byte.valueOf(dVar.d()), d(bArr2), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.b()));
                }
            } else if (Jb.d.e()) {
                Jb.d.a("BeaconParser", "Ignoring pdu type %02X", Byte.valueOf(dVar.d()));
            }
        }
        int i13 = 0;
        int i14 = 0;
        if (arrayList.size() != 0) {
            Iterator it2 = arrayList.iterator();
            i11 = 0;
            int iIntValue = 0;
            boolean z14 = false;
            while (true) {
                if (!it2.hasNext()) {
                    cVar2 = null;
                    z10 = true;
                    i14 = iIntValue;
                    z11 = false;
                    break;
                }
                Pb.d dVar2 = (Pb.d) it2.next();
                cVar2 = null;
                byte[] bArrQ = new byte[i13];
                if (this.f49689k == null || this.f49688j.intValue() < 0) {
                    z10 = true;
                } else {
                    z10 = true;
                    bArrQ = q(l().longValue(), (this.f49689k.intValue() - this.f49688j.intValue()) + 1);
                }
                byte[] bArrP = p();
                if (o() != null) {
                    bArrP = r(o().longValue(), (this.f49691m.intValue() - this.f49690l.intValue()) + 1, i13);
                }
                int iC = dVar2.c();
                if (bArrP.length != 0) {
                    ?? r12 = (dVar2.d() == 33 && bArrP.length == 16) ? z10 : i13;
                    ?? r13 = r12;
                    if (dVar2.d() == 22 && bArrP.length == 2) {
                        r13 = r12;
                        r13 = z10;
                    }
                    if (r13 != 0 && c(bArr2, this.f49690l.intValue() + iC, bArrP)) {
                        if (this.f49689k == null) {
                            z12 = (dVar2.d() == 22 || dVar2.d() == 33) ? z10 : false;
                        } else if (c(bArr2, this.f49688j.intValue() + iC, bArrQ)) {
                            z12 = z10;
                        }
                    }
                } else if (this.f49689k != null && c(bArr2, this.f49688j.intValue() + iC, bArrQ)) {
                    z12 = z10;
                }
                if (z12) {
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
                        Integer num = this.f49688j;
                        it = it2;
                        Jb.d.a("BeaconParser", "This is not a matching Beacon advertisement. Was expecting %s at offset %d and %s at offset %d.  The bytes I see are: %s", b(bArrP), Integer.valueOf(this.f49690l.intValue() + iC), b(bArrQ), Integer.valueOf((num != null ? num.intValue() : 0) + iC), d(bArr2));
                    }
                    it = it2;
                }
                if (z12) {
                    if (bArr2.length > this.f49698t.intValue() + iC || !this.f49699u.booleanValue()) {
                        bArrF = bArr2;
                    } else {
                        if (Jb.d.e()) {
                            Jb.d.a("BeaconParser", "Expanding buffer because it is too short to parse: " + bArr2.length + ", needed: " + (this.f49698t.intValue() + iC), new Object[0]);
                        }
                        bArrF = f(bArr2, this.f49698t.intValue() + iC);
                    }
                    for (int i15 = 0; i15 < this.f49682d.size(); i15++) {
                        int iIntValue2 = this.f49682d.get(i15).intValue() + iC;
                        if (iIntValue2 > dVar2.b() && this.f49687i.get(i15).booleanValue()) {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Need to truncate identifier by " + (iIntValue2 - dVar2.b()), new Object[0]);
                            }
                            int iIntValue3 = this.f49681c.get(i15).intValue() + iC;
                            int iB = dVar2.b() + 1;
                            if (iB <= iIntValue3) {
                                Jb.d.a("BeaconParser", "PDU is too short for identifer.  Packet is malformed", new Object[0]);
                                return null;
                            }
                            arrayList2.add(Gb.c.b(bArrF, iIntValue3, iB, this.f49683e.get(i15).booleanValue()));
                        } else if (iIntValue2 <= dVar2.b() || this.f49699u.booleanValue()) {
                            arrayList2.add(Gb.c.b(bArrF, this.f49681c.get(i15).intValue() + iC, iIntValue2 + 1, this.f49683e.get(i15).booleanValue()));
                        } else {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Cannot parse identifier " + i15 + " because PDU is too short.  endIndex: " + iIntValue2 + " PDU endIndex: " + dVar2.b(), new Object[0]);
                            }
                            z14 = z10;
                        }
                    }
                    for (int i16 = 0; i16 < this.f49685g.size(); i16++) {
                        int iIntValue4 = this.f49685g.get(i16).intValue() + iC;
                        if (iIntValue4 <= dVar2.b() || this.f49699u.booleanValue()) {
                            arrayList3.add(Long.decode(a(bArrF, this.f49684f.get(i16).intValue() + iC, iIntValue4, this.f49686h.get(i16).booleanValue())));
                        } else {
                            if (Jb.d.e()) {
                                Jb.d.a("BeaconParser", "Cannot parse data field " + i16 + " because PDU is too short.  endIndex: " + iIntValue4 + " PDU endIndex: " + dVar2.b() + ".  Setting value to 0", new Object[0]);
                            }
                            arrayList3.add(new Long(0L));
                        }
                    }
                    if (this.f49695q != null) {
                        int iIntValue5 = this.f49696r.intValue() + iC;
                        try {
                            if (iIntValue5 <= dVar2.b() || this.f49699u.booleanValue()) {
                                int i17 = Integer.parseInt(a(bArrF, this.f49695q.intValue() + iC, this.f49696r.intValue() + iC, false)) + this.f49697s.intValue();
                                if (i17 > 127) {
                                    i17 -= 256;
                                }
                                iIntValue = i17;
                            } else {
                                try {
                                    if (Jb.d.e()) {
                                        Jb.d.a("BeaconParser", "Cannot parse power field because PDU is too short.  endIndex: " + iIntValue5 + " PDU endIndex: " + dVar2.b(), new Object[0]);
                                    }
                                } catch (NullPointerException | NumberFormatException unused) {
                                }
                                z14 = z10;
                            }
                        } catch (NullPointerException | NumberFormatException unused2) {
                        }
                    } else {
                        Integer num2 = this.f49697s;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                    }
                    bArr2 = bArrF;
                    if (!z14) {
                        i11 = iC;
                        i14 = iIntValue;
                        z11 = z10;
                        break;
                    }
                }
                i11 = iC;
                it2 = it;
                i13 = 0;
            }
        } else {
            if (Jb.d.e()) {
                Jb.d.a("BeaconParser", "No PDUs to process in this packet.", new Object[0]);
            }
            i11 = 0;
            z11 = false;
            cVar2 = null;
            z10 = true;
        }
        if (!z11) {
            return cVar2;
        }
        if (this.f49689k != null) {
            z13 = false;
            i12 = Integer.parseInt(a(bArr2, this.f49688j.intValue() + i11, this.f49689k.intValue() + i11, false));
        } else {
            z13 = false;
            i12 = -1;
        }
        boolean z15 = z10;
        int i18 = Integer.parseInt(a(bArr2, i11, i11 + 1, z15));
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
        cVar.f49708a = arrayList2;
        cVar.f49709b = arrayList3;
        cVar.f49712e = i10;
        cVar.f49718k = i12;
        Long l10 = this.f49692n;
        if (l10 != null) {
            cVar.f49720m = (int) l10.longValue();
        } else {
            cVar.f49720m = -1;
        }
        cVar.f49714g = r10;
        cVar.f49722o = name;
        cVar.f49719l = i18;
        cVar.f49723p = this.f49700v;
        cVar.f49724q = (this.f49702x.size() > 0 || this.f49694p.booleanValue()) ? z15 : z13;
        cVar.f49725r = j10;
        cVar.f49726s = j10;
        cVar.f49713f = i14;
        return cVar;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49680b, this.f49681c, this.f49682d, this.f49683e, this.f49684f, this.f49685g, this.f49686h, this.f49687i, this.f49688j, this.f49689k, this.f49690l, this.f49691m, this.f49692n, this.f49693o, this.f49694p, this.f49695q, this.f49696r, this.f49697s, this.f49698t, this.f49699u, this.f49700v, this.f49701w, this.f49702x});
    }

    public List<BeaconParser> i() {
        return new ArrayList(this.f49702x);
    }

    public int[] j() {
        return this.f49701w;
    }

    public String k() {
        return this.f49679a;
    }

    public Long l() {
        Long l10 = this.f49680b;
        if (l10 == null) {
            return -1L;
        }
        return l10;
    }

    public int m() {
        Integer num = this.f49689k;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int n() {
        Integer num = this.f49688j;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Long o() {
        return this.f49692n;
    }

    public byte[] p() {
        return this.f49693o;
    }

    public BeaconParser s(String str) {
        int i10;
        int i11;
        int i12;
        this.f49679a = str;
        Log.d("BeaconParser", "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(",");
        this.f49694p = Boolean.FALSE;
        for (String str2 : strArrSplit) {
            Matcher matcher = f49677y.matcher(str2);
            boolean z10 = false;
            while (true) {
                i10 = 3;
                i11 = 2;
                i12 = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    int i13 = Integer.parseInt(matcher.group(1));
                    int i14 = Integer.parseInt(matcher.group(2));
                    this.f49683e.add(Boolean.valueOf(matcher.group(3).contains("l")));
                    this.f49687i.add(Boolean.valueOf(matcher.group(3).contains("v")));
                    this.f49681c.add(Integer.valueOf(i13));
                    this.f49682d.add(Integer.valueOf(i14));
                    z10 = true;
                } catch (NumberFormatException unused) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher2 = f49673B.matcher(str2);
            while (matcher2.find()) {
                try {
                    int i15 = Integer.parseInt(matcher2.group(1));
                    int i16 = Integer.parseInt(matcher2.group(2));
                    this.f49686h.add(Boolean.valueOf(matcher2.group(3).contains("l")));
                    this.f49684f.add(Integer.valueOf(i15));
                    this.f49685g.add(Integer.valueOf(i16));
                    z10 = true;
                } catch (NumberFormatException unused2) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher3 = f49674C.matcher(str2);
            while (matcher3.find()) {
                try {
                    if (matcher3.group(1) != null && matcher3.group(2) != null) {
                        int i17 = Integer.parseInt(matcher3.group(1));
                        int i18 = Integer.parseInt(matcher3.group(2));
                        this.f49695q = Integer.valueOf(i17);
                        this.f49696r = Integer.valueOf(i18);
                    }
                    this.f49697s = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    z10 = true;
                } catch (NumberFormatException unused3) {
                    throw new BeaconLayoutException("Cannot parse integer power byte offset (none) in term: " + str2);
                }
            }
            Matcher matcher4 = f49678z.matcher(str2);
            while (matcher4.find()) {
                try {
                    int i19 = Integer.parseInt(matcher4.group(1));
                    int i20 = Integer.parseInt(matcher4.group(2));
                    this.f49688j = Integer.valueOf(i19);
                    this.f49689k = Integer.valueOf(i20);
                    String strGroup = matcher4.group(3);
                    try {
                        this.f49680b = Long.decode("0x" + strGroup);
                        z10 = true;
                    } catch (NumberFormatException unused4) {
                        throw new BeaconLayoutException("Cannot parse beacon type code: " + strGroup + " in term: " + str2);
                    }
                } catch (NumberFormatException unused5) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher5 = f49672A.matcher(str2);
            while (matcher5.find()) {
                try {
                    int i21 = Integer.parseInt(matcher5.group(i12));
                    int i22 = Integer.parseInt(matcher5.group(i11));
                    this.f49690l = Integer.valueOf(i21);
                    this.f49691m = Integer.valueOf(i22);
                    String strGroup2 = matcher5.group(i10);
                    if ((this.f49691m.intValue() - this.f49690l.intValue()) + i12 == i11) {
                        try {
                            this.f49692n = Long.decode("0x" + strGroup2);
                        } catch (NumberFormatException unused6) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str2);
                        }
                    } else {
                        if ((this.f49691m.intValue() - this.f49690l.intValue()) + i12 != 16) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid -- it must be 2 bytes or 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        String strReplace = strGroup2.replace("-", "");
                        if (strReplace.length() != 32) {
                            throw new BeaconLayoutException("128-bit ServiceUuid must be 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        this.f49693o = new byte[16];
                        for (int i23 = 0; i23 < 16; i23++) {
                            int i24 = i23 * 2;
                            String strSubstring = strReplace.substring(i24, i24 + 2);
                            try {
                                this.f49693o[15 - i23] = (byte) Integer.parseInt(strSubstring, 16);
                            } catch (NumberFormatException unused7) {
                                throw new BeaconLayoutException("Cannot parse serviceUuid byte " + strSubstring + " in term: " + str2);
                            }
                        }
                    }
                    z10 = true;
                    i10 = 3;
                    i11 = 2;
                    i12 = 1;
                } catch (NumberFormatException unused8) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher6 = f49675D.matcher(str2);
            while (matcher6.find()) {
                this.f49694p = Boolean.TRUE;
                z10 = true;
            }
            if (!z10) {
                Jb.d.a("BeaconParser", "cannot parse term %s", str2);
                throw new BeaconLayoutException("Cannot parse beacon layout term: " + str2);
            }
        }
        this.f49698t = Integer.valueOf(e());
        return this;
    }
}
