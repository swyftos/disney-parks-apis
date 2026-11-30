package org.altbeacon.beacon;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtilsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sn0.e;
import zn0.d;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public class b implements Serializable {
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
    protected List<b> x = new ArrayList();

    public static class a extends RuntimeException {
        public a(String str) {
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
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
            sb.append(" ");
        }
        return sb.toString().trim();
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

    public static byte[] t(long j, int i) {
        return v(j, i, true);
    }

    public static byte[] v(long j, int i, boolean z2) {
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
            b bVar = (b) obj;
            String str2 = bVar.a;
            return str2 != null && str2.equals(this.a) && (str = bVar.v) != null && str.equals(this.v);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public Beacon g(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return h(bArr, i, bluetoothDevice, j, new Beacon());
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0143  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v27 */
    protected Beacon h(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j, Beacon beacon) {
        String str;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterator it;
        byte[] bArrF;
        boolean z5;
        String address;
        String name;
        byte[] bArr2 = bArr;
        zn0.a aVar = new zn0.a(bArr2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<d> it2 = aVar.a().iterator();
        while (true) {
            str = "BeaconParser";
            if (!it2.hasNext()) {
                break;
            }
            d next = it2.next();
            if ((next.d() == 22 && this.n != null) || ((next.d() == 33 && this.o.length != 0) || ((next.d() == 7 && this.o.length != 0) || next.d() == -1))) {
                arrayList.add(next);
                if (e.e()) {
                    e.a("BeaconParser", "Processing pdu type %02X: %s with startIndex: %d, endIndex: %d", Byte.valueOf(next.d()), d(bArr2), Integer.valueOf(next.c()), Integer.valueOf(next.b()));
                }
            } else if (e.e()) {
                e.a("BeaconParser", "Ignoring pdu type %02X", Byte.valueOf(next.d()));
            }
        }
        int i3 = 0;
        int i4 = 0;
        if (arrayList.size() != 0) {
            Iterator it3 = arrayList.iterator();
            i2 = 0;
            int iIntValue = 0;
            boolean z6 = false;
            while (true) {
                if (!it3.hasNext()) {
                    str = str;
                    z2 = true;
                    i4 = iIntValue;
                    z3 = false;
                    break;
                }
                d dVar = (d) it3.next();
                byte[] bArrT = new byte[i3];
                z2 = true;
                if (this.k != null && this.j.intValue() >= 0) {
                    bArrT = t(o().longValue(), (this.k.intValue() - this.j.intValue()) + 1);
                }
                byte[] bArrS = s();
                if (r() != null) {
                    bArrS = v(r().longValue(), (this.m.intValue() - this.l.intValue()) + 1, i3);
                }
                int iC = dVar.c();
                if (bArrS.length != 0) {
                    boolean z7 = dVar.d() == 33 && bArrS.length == 16;
                    if (dVar.d() == 7 && bArrS.length == 16) {
                        z7 = true;
                    }
                    if (dVar.d() == 22 && bArrS.length == 2) {
                        z7 = true;
                    }
                    if (z7 && c(bArr2, this.l.intValue() + iC, bArrS)) {
                        if (this.k == null) {
                            z4 = dVar.d() == 22 || dVar.d() == 33;
                        } else if (c(bArr2, this.j.intValue() + iC, bArrT)) {
                            z4 = true;
                        }
                    }
                } else if (this.k != null && c(bArr2, this.j.intValue() + iC, bArrT)) {
                    z4 = true;
                }
                if (z4) {
                    it = it3;
                    if (e.e()) {
                        e.a(str, "This is a recognized beacon advertisement -- %s seen", b(bArrT));
                        e.a(str, "Bytes are: %s", d(bArr2));
                    }
                } else {
                    if (r() == null && s().length == 0) {
                        if (e.e()) {
                            e.a(str, "This is not a matching Beacon advertisement. (Was expecting %s.  The bytes I see are: %s", b(bArrT), d(bArr2));
                        }
                    } else if (e.e()) {
                        Integer num = this.j;
                        it = it3;
                        e.a(str, "This is not a matching Beacon advertisement. Was expecting %s at offset %d and %s at offset %d.  The bytes I see are: %s", b(bArrS), Integer.valueOf(this.l.intValue() + iC), b(bArrT), Integer.valueOf((num != null ? num.intValue() : 0) + iC), d(bArr2));
                    }
                    it = it3;
                }
                if (z4) {
                    if (bArr2.length > this.t.intValue() + iC || !this.u.booleanValue()) {
                        bArrF = bArr2;
                    } else {
                        if (e.e()) {
                            e.a(str, "Expanding buffer because it is too short to parse: " + bArr2.length + ", needed: " + (this.t.intValue() + iC), new Object[0]);
                        }
                        bArrF = f(bArr2, this.t.intValue() + iC);
                    }
                    int i5 = 0;
                    z6 = z6;
                    while (i5 < this.d.size()) {
                        int iIntValue2 = this.d.get(i5).intValue() + iC;
                        if (iIntValue2 > dVar.b() && this.i.get(i5).booleanValue()) {
                            if (e.e()) {
                                e.a(str, "Need to truncate identifier by " + (iIntValue2 - dVar.b()), new Object[0]);
                            }
                            int iIntValue3 = this.c.get(i5).intValue() + iC;
                            int iB = dVar.b() + 1;
                            if (iB <= iIntValue3) {
                                e.a(str, "PDU is too short for identifer.  Packet is malformed", new Object[0]);
                                return null;
                            }
                            arrayList2.add(pn0.e.c(bArrF, iIntValue3, iB, this.e.get(i5).booleanValue()));
                        } else if (iIntValue2 <= dVar.b() || this.u.booleanValue()) {
                            arrayList2.add(pn0.e.c(bArrF, this.c.get(i5).intValue() + iC, iIntValue2 + 1, this.e.get(i5).booleanValue()));
                        } else {
                            if (e.e()) {
                                e.a(str, "Cannot parse identifier " + i5 + " because PDU is too short.  endIndex: " + iIntValue2 + " PDU endIndex: " + dVar.b(), new Object[0]);
                            }
                            z6 = true;
                        }
                        i5++;
                        z6 = z6;
                    }
                    for (int i6 = 0; i6 < this.g.size(); i6++) {
                        int iIntValue4 = this.g.get(i6).intValue() + iC;
                        if (iIntValue4 <= dVar.b() || this.u.booleanValue()) {
                            arrayList3.add(Long.decode(a(bArrF, this.f.get(i6).intValue() + iC, iIntValue4, this.h.get(i6).booleanValue())));
                        } else {
                            if (e.e()) {
                                e.a(str, "Cannot parse data field " + i6 + " because PDU is too short.  endIndex: " + iIntValue4 + " PDU endIndex: " + dVar.b() + ".  Setting value to 0", new Object[0]);
                            }
                            arrayList3.add(new Long(0L));
                        }
                    }
                    if (this.q != null) {
                        int iIntValue5 = this.r.intValue() + iC;
                        try {
                            if (iIntValue5 <= dVar.b() || this.u.booleanValue()) {
                                int i7 = Integer.parseInt(a(bArrF, this.q.intValue() + iC, this.r.intValue() + iC, false)) + this.s.intValue();
                                if (i7 > 127) {
                                    i7 -= 256;
                                }
                                iIntValue = i7;
                            } else {
                                try {
                                    if (e.e()) {
                                        e.a(str, "Cannot parse power field because PDU is too short.  endIndex: " + iIntValue5 + " PDU endIndex: " + dVar.b(), new Object[0]);
                                    }
                                } catch (NullPointerException | NumberFormatException unused) {
                                }
                                z6 = true;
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
                        i4 = iIntValue;
                        z3 = true;
                        break;
                    }
                }
                i2 = iC;
                str = str;
                it3 = it;
                i3 = 0;
                z6 = z6;
            }
        } else {
            if (e.e()) {
                e.a("BeaconParser", "No PDUs to process in this packet.", new Object[0]);
            }
            z3 = false;
            i2 = 0;
            str = "BeaconParser";
            z2 = true;
        }
        if (!z3) {
            return null;
        }
        int i8 = this.k != null ? Integer.parseInt(a(bArr2, this.j.intValue() + i2, this.k.intValue() + i2, false)) : -1;
        boolean z8 = z2;
        int i9 = Integer.parseInt(a(bArr2, i2, i2 + 1, z8));
        if (bluetoothDevice != null) {
            address = bluetoothDevice.getAddress();
            try {
                name = bluetoothDevice.getName();
                z5 = false;
            } catch (SecurityException unused3) {
                z5 = false;
                e.a(str, "Cannot read device name without Manifest.permission.BLUETOOTH_CONNECT", new Object[0]);
                name = null;
            }
        } else {
            z5 = false;
            address = null;
            name = null;
        }
        beacon.a = arrayList2;
        beacon.b = arrayList3;
        beacon.e = i;
        beacon.k = i8;
        Long l = this.n;
        if (l != null) {
            beacon.m = (int) l.longValue();
        } else {
            beacon.m = -1;
        }
        beacon.g = address;
        beacon.o = name;
        beacon.l = i9;
        beacon.p = this.v;
        beacon.q = (this.x.size() > 0 || this.p.booleanValue()) ? z8 : z5;
        beacon.r = j;
        beacon.s = j;
        beacon.t = bArr2;
        beacon.f = i4;
        return beacon;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x});
    }

    @TargetApi(9)
    public byte[] i(Beacon beacon) {
        if (beacon.m().size() != m()) {
            throw new IllegalArgumentException("Beacon has " + beacon.m().size() + " identifiers but format requires " + m());
        }
        Integer num = this.k;
        int iIntValue = (num == null || num.intValue() <= -1) ? -1 : this.k.intValue();
        Integer num2 = this.r;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.r.intValue();
        }
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i) != null && this.d.get(i).intValue() > iIntValue) {
                iIntValue = this.d.get(i).intValue();
            }
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            if (this.g.get(i2) != null && this.g.get(i2).intValue() > iIntValue) {
                iIntValue = this.g.get(i2).intValue();
            }
        }
        int iG = 0;
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            if (this.i.get(i3).booleanValue()) {
                iG = (iG + beacon.l(i3).g()) - ((this.d.get(i3).intValue() - this.c.get(i3).intValue()) + 1);
            }
        }
        byte[] bArr = new byte[(iIntValue + iG) - 1];
        if (this.k != null) {
            o().getClass();
            for (int iIntValue2 = this.j.intValue(); iIntValue2 <= this.k.intValue(); iIntValue2++) {
                bArr[iIntValue2 - 2] = (byte) ((o().longValue() >> ((this.k.intValue() - iIntValue2) * 8)) & 255);
            }
        }
        for (int i4 = 0; i4 < this.c.size(); i4++) {
            byte[] bArrO = beacon.l(i4).o(!this.e.get(i4).booleanValue());
            if (bArrO.length < l(i4)) {
                if (!this.i.get(i4).booleanValue()) {
                    if (this.e.get(i4).booleanValue()) {
                        bArrO = Arrays.copyOf(bArrO, l(i4));
                    } else {
                        byte[] bArr2 = new byte[l(i4)];
                        System.arraycopy(bArrO, 0, bArr2, l(i4) - bArrO.length, bArrO.length);
                        bArrO = bArr2;
                    }
                }
                e.a("BeaconParser", "Expanded identifier because it is too short.  It is now: " + b(bArrO), new Object[0]);
            } else if (bArrO.length > l(i4)) {
                bArrO = this.e.get(i4).booleanValue() ? Arrays.copyOfRange(bArrO, l(i4) - bArrO.length, l(i4)) : Arrays.copyOf(bArrO, l(i4));
                e.a("BeaconParser", "Truncated identifier because it is too long.  It is now: " + b(bArrO), new Object[0]);
            } else {
                e.a("BeaconParser", "Identifier size is just right: " + b(bArrO), new Object[0]);
            }
            for (int iIntValue3 = this.c.get(i4).intValue(); iIntValue3 <= (this.c.get(i4).intValue() + bArrO.length) - 1; iIntValue3++) {
                bArr[iIntValue3 - 2] = bArrO[iIntValue3 - this.c.get(i4).intValue()];
            }
        }
        Integer num3 = this.q;
        if (num3 != null && this.r != null && num3.intValue() >= 2) {
            for (int iIntValue4 = this.q.intValue(); iIntValue4 <= this.r.intValue(); iIntValue4++) {
                bArr[iIntValue4 - 2] = (byte) ((beacon.s() >> ((iIntValue4 - this.q.intValue()) * 8)) & 255);
            }
        }
        for (int i5 = 0; i5 < this.f.size(); i5++) {
            long jLongValue = beacon.c().get(i5).longValue();
            int iIntValue5 = this.g.get(i5).intValue() - this.f.get(i5).intValue();
            for (int i6 = 0; i6 <= iIntValue5; i6++) {
                bArr[(this.f.get(i5).intValue() - 2) + (!this.h.get(i5).booleanValue() ? iIntValue5 - i6 : i6)] = (byte) ((jLongValue >> (i6 * 8)) & 255);
            }
        }
        return bArr;
    }

    public List<b> j() {
        return new ArrayList(this.x);
    }

    public int[] k() {
        return this.w;
    }

    public int l(int i) {
        return (this.d.get(i).intValue() - this.c.get(i).intValue()) + 1;
    }

    public int m() {
        return this.c.size();
    }

    public String n() {
        return this.a;
    }

    public Long o() {
        Long l = this.b;
        if (l == null) {
            return -1L;
        }
        return l;
    }

    public int p() {
        Integer num = this.k;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int q() {
        Integer num = this.j;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Long r() {
        return this.n;
    }

    public byte[] s() {
        return this.o;
    }

    public b w(String str) {
        int i;
        int i2;
        int i3;
        boolean z2 = false;
        e.a("BeaconParser", "API setBeaconLayout " + str, new Object[0]);
        this.a = str;
        LogInstrumentation.d("BeaconParser", "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(KeyAnalyticsUtilsKt.AFFILIATIONS_SEPARATOR);
        this.p = Boolean.FALSE;
        int length = strArrSplit.length;
        int i4 = 0;
        while (i4 < length) {
            String str2 = strArrSplit[i4];
            Matcher matcher = y.matcher(str2);
            boolean z3 = z2;
            while (true) {
                i = 3;
                i2 = 2;
                i3 = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    int i5 = Integer.parseInt(matcher.group(1));
                    int i6 = Integer.parseInt(matcher.group(2));
                    this.e.add(Boolean.valueOf(matcher.group(3).contains("l")));
                    this.i.add(Boolean.valueOf(matcher.group(3).contains("v")));
                    this.c.add(Integer.valueOf(i5));
                    this.d.add(Integer.valueOf(i6));
                    z3 = true;
                } catch (NumberFormatException unused) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher2 = B.matcher(str2);
            while (matcher2.find()) {
                try {
                    int i7 = Integer.parseInt(matcher2.group(1));
                    int i8 = Integer.parseInt(matcher2.group(2));
                    this.h.add(Boolean.valueOf(matcher2.group(3).contains("l")));
                    this.f.add(Integer.valueOf(i7));
                    this.g.add(Integer.valueOf(i8));
                    z3 = true;
                } catch (NumberFormatException unused2) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher3 = C.matcher(str2);
            while (matcher3.find()) {
                try {
                    if (matcher3.group(1) != null && matcher3.group(2) != null) {
                        int i9 = Integer.parseInt(matcher3.group(1));
                        int i10 = Integer.parseInt(matcher3.group(2));
                        this.q = Integer.valueOf(i9);
                        this.r = Integer.valueOf(i10);
                    }
                    this.s = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    z3 = true;
                } catch (NumberFormatException unused3) {
                    throw new a("Cannot parse integer power byte offset (none) in term: " + str2);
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
                        z3 = true;
                    } catch (NumberFormatException unused4) {
                        throw new a("Cannot parse beacon type code: " + strGroup + " in term: " + str2);
                    }
                } catch (NumberFormatException unused5) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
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
                            throw new a("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str2);
                        }
                    } else {
                        if ((this.m.intValue() - this.l.intValue()) + i3 != 16) {
                            throw new a("Cannot parse serviceUuid -- it must be 2 bytes or 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        String strReplace = strGroup2.replace("-", "");
                        if (strReplace.length() != 32) {
                            throw new a("128-bit ServiceUuid must be 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        this.o = new byte[16];
                        for (int i15 = 0; i15 < 16; i15++) {
                            int i16 = i15 * 2;
                            String strSubstring = strReplace.substring(i16, i16 + 2);
                            try {
                                this.o[15 - i15] = (byte) Integer.parseInt(strSubstring, 16);
                            } catch (NumberFormatException unused7) {
                                throw new a("Cannot parse serviceUuid byte " + strSubstring + " in term: " + str2);
                            }
                        }
                    }
                    z3 = true;
                    i = 3;
                    i2 = 2;
                    i3 = 1;
                } catch (NumberFormatException unused8) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher6 = D.matcher(str2);
            while (matcher6.find()) {
                this.p = Boolean.TRUE;
                z3 = true;
            }
            if (!z3) {
                e.a("BeaconParser", "cannot parse term %s", str2);
                throw new a("Cannot parse beacon layout term: " + str2);
            }
            i4++;
            z2 = false;
        }
        this.t = Integer.valueOf(e());
        return this;
    }
}
