package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Beacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c implements Parcelable, Serializable {
    protected List<Gb.c> a;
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
    private static final List<Long> t = Collections.unmodifiableList(new ArrayList());
    private static final List<Gb.c> u = Collections.unmodifiableList(new ArrayList());
    protected static boolean v = false;
    protected static Ib.c w = null;
    protected static Hb.a x = new Hb.b();

    @Deprecated
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: compiled from: Beacon.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    }

    @Deprecated
    protected c(Parcel parcel) {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.n = new byte[0];
        this.q = false;
        this.r = 0L;
        this.s = 0L;
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(Gb.c.j(parcel.readString()));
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
    }

    public static void M(Ib.c cVar) {
        w = cVar;
    }

    public static void X(boolean z) {
        v = z;
    }

    protected static Double a(int i, double d) {
        if (e() != null) {
            return Double.valueOf(e().a(i, d));
        }
        Jb.d.b("Beacon", "Distance calculator not set.  Distance will bet set to -1", new Object[0]);
        return Double.valueOf(-1.0d);
    }

    private StringBuilder d0() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Gb.c> it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            Gb.c next = it.next();
            if (i > 1) {
                sb2.append(" ");
            }
            sb2.append("id");
            sb2.append(i);
            sb2.append(": ");
            sb2.append(next == null ? "null" : next.toString());
            i++;
        }
        if (this.p != null) {
            sb2.append(" type " + this.p);
        }
        return sb2;
    }

    public static Ib.c e() {
        return w;
    }

    public static boolean l() {
        return v;
    }

    public long A() {
        return this.s;
    }

    public int B() {
        return this.e;
    }

    public int F() {
        return this.m;
    }

    public boolean H() {
        return this.a.size() == 0 && this.b.size() != 0;
    }

    public boolean I() {
        return this.q;
    }

    public void S(List<Long> list) {
        this.c = list;
    }

    public void U(long j) {
        this.r = j;
    }

    public void Y(long j) {
        this.s = j;
    }

    public void Z(int i) {
        this.i = i;
    }

    public void a0(int i) {
        this.e = i;
    }

    public String b() {
        return this.g;
    }

    public void b0(int i) {
        this.h = i;
    }

    public List<Long> c() {
        return this.b.getClass().isInstance(t) ? this.b : Collections.unmodifiableList(this.b);
    }

    public void c0(double d) {
        this.j = Double.valueOf(d);
        this.d = null;
    }

    public double d() {
        if (this.d == null) {
            double dDoubleValue = this.e;
            Double d = this.j;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                Jb.d.a("Beacon", "Not using running average RSSI because it is null", new Object[0]);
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
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.a.equals(cVar.a)) {
            return false;
        }
        if (v) {
            return b().equals(cVar.b());
        }
        return true;
    }

    public List<Long> f() {
        return this.c.getClass().isInstance(t) ? this.c : Collections.unmodifiableList(this.c);
    }

    public long h() {
        return this.r;
    }

    public int hashCode() {
        StringBuilder sbD0 = d0();
        if (v) {
            sbD0.append(this.g);
        }
        return sbD0.toString().hashCode();
    }

    public Gb.c m() {
        return this.a.get(0);
    }

    public Gb.c o() {
        return this.a.get(1);
    }

    public Gb.c p() {
        return this.a.get(2);
    }

    public Gb.c q(int i) {
        return this.a.get(i);
    }

    public String toString() {
        return d0().toString();
    }

    @Override // android.os.Parcelable
    @Deprecated
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.size());
        Iterator<Gb.c> it = this.a.iterator();
        while (it.hasNext()) {
            Gb.c next = it.next();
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
    }

    protected c() {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.n = new byte[0];
        this.q = false;
        this.r = 0L;
        this.s = 0L;
        this.a = new ArrayList(1);
        this.b = new ArrayList(1);
        this.c = new ArrayList(1);
    }
}
