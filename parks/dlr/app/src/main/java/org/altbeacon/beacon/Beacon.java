package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import pn0.e;
import rn0.c;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Beacon implements Parcelable, Serializable {
    protected List<e> a;
    protected List<Long> b;
    protected List<Long> c;
    protected Double d;
    protected int e;
    protected int f;
    protected String g;
    private int h;
    private int i;
    private Double j;
    protected int k;
    protected int l;
    protected int m;
    protected byte[] n;
    protected String o;
    protected String p;
    protected boolean q;
    protected long r;
    protected long s;
    protected byte[] t;
    private static final List<Long> u = Collections.unmodifiableList(new ArrayList());
    private static final List<e> v = Collections.unmodifiableList(new ArrayList());
    protected static boolean w = false;
    protected static c x = null;
    protected static qn0.a y = new qn0.b();

    @Deprecated
    public static final Parcelable.Creator<Beacon> CREATOR = new a();

    class a implements Parcelable.Creator<Beacon> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Beacon createFromParcel(Parcel parcel) {
            return new Beacon(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Beacon[] newArray(int i) {
            return new Beacon[i];
        }
    }

    public static class b {
        protected final Beacon a = new Beacon();
        private e b;
        private e c;
        private e d;

        public Beacon a() {
            e eVar = this.b;
            if (eVar != null) {
                this.a.a.add(eVar);
                e eVar2 = this.c;
                if (eVar2 != null) {
                    this.a.a.add(eVar2);
                    e eVar3 = this.d;
                    if (eVar3 != null) {
                        this.a.a.add(eVar3);
                    }
                }
            }
            return this.a;
        }

        public b b(String str) {
            this.b = e.h(str);
            return this;
        }

        public b c(String str) {
            this.c = e.h(str);
            return this;
        }

        public b d(int i) {
            this.a.l = i;
            return this;
        }

        public b e(int i) {
            this.a.f = i;
            return this;
        }
    }

    @Deprecated
    protected Beacon(Parcel parcel) {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.n = new byte[0];
        this.q = false;
        this.r = 0L;
        this.s = 0L;
        this.t = new byte[0];
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(e.h(parcel.readString()));
        }
        this.d = Double.valueOf(parcel.readDouble());
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.k = parcel.readInt();
        this.m = parcel.readInt();
        if (parcel.readBoolean()) {
            this.n = new byte[16];
            for (int i3 = 0; i3 < 16; i3++) {
                this.n[i3] = parcel.readByte();
            }
        }
        int i4 = parcel.readInt();
        this.b = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            this.b.add(Long.valueOf(parcel.readLong()));
        }
        int i6 = parcel.readInt();
        this.c = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            this.c.add(Long.valueOf(parcel.readLong()));
        }
        this.l = parcel.readInt();
        this.o = parcel.readString();
        this.p = parcel.readString();
        this.q = parcel.readByte() != 0;
        this.j = (Double) parcel.readValue(null);
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.r = parcel.readLong();
        this.s = parcel.readLong();
        pn0.c.g0(true);
        byte[] bArr = new byte[62];
        try {
            parcel.readByteArray(bArr);
        } catch (RuntimeException unused) {
            for (int i8 = 0; i8 < 62; i8++) {
                try {
                    byte b2 = parcel.readByte();
                    bArr[b2] = b2;
                } catch (RuntimeException unused2) {
                }
            }
        }
        this.t = bArr;
    }

    private StringBuilder G() {
        StringBuilder sb = new StringBuilder();
        Iterator<e> it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            e next = it.next();
            if (i > 1) {
                sb.append(" ");
            }
            sb.append("id");
            sb.append(i);
            sb.append(": ");
            sb.append(next == null ? CommonNewRelicUtils.NULL_STRING : next.toString());
            i++;
        }
        if (this.p != null) {
            sb.append(" type " + this.p);
        }
        return sb;
    }

    protected static Double a(int i, double d) {
        if (e() != null) {
            return Double.valueOf(e().a(i, d));
        }
        sn0.e.b("Beacon", "Distance calculator not set.  Distance will bet set to -1", new Object[0]);
        return Double.valueOf(-1.0d);
    }

    public static c e() {
        return x;
    }

    public static boolean h() {
        return w;
    }

    public static void w(c cVar) {
        x = cVar;
    }

    public static void z(boolean z) {
        w = z;
    }

    public void A(long j) {
        this.s = j;
    }

    public void B(int i) {
        this.i = i;
    }

    public void C(int i) {
        this.e = i;
    }

    public void E(int i) {
        this.h = i;
    }

    public void F(double d) {
        this.j = Double.valueOf(d);
        this.d = null;
    }

    public String b() {
        return this.g;
    }

    public List<Long> c() {
        return this.b.getClass().isInstance(u) ? this.b : Collections.unmodifiableList(this.b);
    }

    public double d() {
        if (this.d == null) {
            double dDoubleValue = this.e;
            Double d = this.j;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                sn0.e.a("Beacon", "Not using running average RSSI because it is null", new Object[0]);
            }
            this.d = a(this.f, dDoubleValue);
        }
        return this.d.doubleValue();
    }

    @Override // android.os.Parcelable
    @Deprecated
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Beacon)) {
            return false;
        }
        Beacon beacon = (Beacon) obj;
        if (!this.a.equals(beacon.a)) {
            return false;
        }
        if (w) {
            return b().equals(beacon.b());
        }
        return true;
    }

    public List<Long> f() {
        return this.c.getClass().isInstance(u) ? this.c : Collections.unmodifiableList(this.c);
    }

    public long g() {
        return this.r;
    }

    public int hashCode() {
        StringBuilder sbG = G();
        if (w) {
            sbG.append(this.g);
        }
        return sbG.toString().hashCode();
    }

    public e i() {
        return this.a.get(0);
    }

    public e j() {
        return this.a.get(1);
    }

    public e k() {
        return this.a.get(2);
    }

    public e l(int i) {
        return this.a.get(i);
    }

    public List<e> m() {
        return this.a.getClass().isInstance(v) ? this.a : Collections.unmodifiableList(this.a);
    }

    public long n() {
        return this.s;
    }

    public int o() {
        return this.l;
    }

    public int p() {
        return this.e;
    }

    public int r() {
        return this.m;
    }

    public int s() {
        return this.f;
    }

    public boolean t() {
        return this.a.size() == 0 && this.b.size() != 0;
    }

    public String toString() {
        return G().toString();
    }

    public boolean v() {
        return this.q;
    }

    @Override // android.os.Parcelable
    @Deprecated
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.size());
        Iterator<e> it = this.a.iterator();
        while (it.hasNext()) {
            e next = it.next();
            parcel.writeString(next == null ? null : next.toString());
        }
        parcel.writeDouble(d());
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.k);
        parcel.writeInt(this.m);
        parcel.writeBoolean(this.n.length != 0);
        if (this.n.length != 0) {
            for (int i2 = 0; i2 < 16; i2++) {
                parcel.writeByte(this.n[i2]);
            }
        }
        parcel.writeInt(this.b.size());
        Iterator<Long> it2 = this.b.iterator();
        while (it2.hasNext()) {
            parcel.writeLong(it2.next().longValue());
        }
        parcel.writeInt(this.c.size());
        Iterator<Long> it3 = this.c.iterator();
        while (it3.hasNext()) {
            parcel.writeLong(it3.next().longValue());
        }
        parcel.writeInt(this.l);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.j);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeLong(this.r);
        parcel.writeLong(this.s);
        byte[] bArr = this.t;
        int length = bArr.length;
        if (length > 62) {
            length = 62;
        }
        parcel.writeByteArray(bArr, 0, length);
        while (length < 62) {
            parcel.writeByte((byte) 0);
            length++;
        }
    }

    public void x(List<Long> list) {
        this.c = list;
    }

    public void y(long j) {
        this.r = j;
    }

    protected Beacon() {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.n = new byte[0];
        this.q = false;
        this.r = 0L;
        this.s = 0L;
        this.t = new byte[0];
        this.a = new ArrayList(1);
        this.b = new ArrayList(1);
        this.c = new ArrayList(1);
    }
}
