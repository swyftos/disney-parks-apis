package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Beacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c implements Parcelable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<Gb.c> f49708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<Long> f49709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<Long> f49710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Double f49711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f49712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f49713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f49714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f49715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f49716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Double f49717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f49718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f49719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f49720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected byte[] f49721n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f49722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f49723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f49724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected long f49725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected long f49726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final List<Long> f49703t = Collections.unmodifiableList(new ArrayList());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final List<Gb.c> f49704u = Collections.unmodifiableList(new ArrayList());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected static boolean f49705v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected static Ib.c f49706w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected static Hb.a f49707x = new Hb.b();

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
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    @Deprecated
    protected c(Parcel parcel) {
        this.f49715h = 0;
        this.f49716i = 0;
        this.f49717j = null;
        this.f49720m = -1;
        this.f49721n = new byte[0];
        this.f49724q = false;
        this.f49725r = 0L;
        this.f49726s = 0L;
        int i10 = parcel.readInt();
        this.f49708a = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f49708a.add(Gb.c.j(parcel.readString()));
        }
        this.f49711d = Double.valueOf(parcel.readDouble());
        this.f49712e = parcel.readInt();
        this.f49713f = parcel.readInt();
        this.f49714g = parcel.readString();
        this.f49718k = parcel.readInt();
        this.f49720m = parcel.readInt();
        if (parcel.readBoolean()) {
            this.f49721n = new byte[16];
            for (int i12 = 0; i12 < 16; i12++) {
                this.f49721n[i12] = parcel.readByte();
            }
        }
        int i13 = parcel.readInt();
        this.f49709b = new ArrayList(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            this.f49709b.add(Long.valueOf(parcel.readLong()));
        }
        int i15 = parcel.readInt();
        this.f49710c = new ArrayList(i15);
        for (int i16 = 0; i16 < i15; i16++) {
            this.f49710c.add(Long.valueOf(parcel.readLong()));
        }
        this.f49719l = parcel.readInt();
        this.f49722o = parcel.readString();
        this.f49723p = parcel.readString();
        this.f49724q = parcel.readByte() != 0;
        this.f49717j = (Double) parcel.readValue(null);
        this.f49715h = parcel.readInt();
        this.f49716i = parcel.readInt();
        this.f49725r = parcel.readLong();
        this.f49726s = parcel.readLong();
    }

    public static void L(Ib.c cVar) {
        f49706w = cVar;
    }

    public static void X(boolean z10) {
        f49705v = z10;
    }

    protected static Double a(int i10, double d10) {
        if (e() != null) {
            return Double.valueOf(e().a(i10, d10));
        }
        Jb.d.b("Beacon", "Distance calculator not set.  Distance will bet set to -1", new Object[0]);
        return Double.valueOf(-1.0d);
    }

    private StringBuilder d0() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Gb.c> it = this.f49708a.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            Gb.c next = it.next();
            if (i10 > 1) {
                sb2.append(" ");
            }
            sb2.append("id");
            sb2.append(i10);
            sb2.append(": ");
            sb2.append(next == null ? "null" : next.toString());
            i10++;
        }
        if (this.f49723p != null) {
            sb2.append(" type " + this.f49723p);
        }
        return sb2;
    }

    public static Ib.c e() {
        return f49706w;
    }

    public static boolean l() {
        return f49705v;
    }

    public int A() {
        return this.f49712e;
    }

    public int E() {
        return this.f49720m;
    }

    public boolean F() {
        return this.f49708a.size() == 0 && this.f49709b.size() != 0;
    }

    public boolean G() {
        return this.f49724q;
    }

    public void N(List<Long> list) {
        this.f49710c = list;
    }

    public void U(long j10) {
        this.f49725r = j10;
    }

    public void Y(long j10) {
        this.f49726s = j10;
    }

    public void Z(int i10) {
        this.f49716i = i10;
    }

    public void a0(int i10) {
        this.f49712e = i10;
    }

    public String b() {
        return this.f49714g;
    }

    public void b0(int i10) {
        this.f49715h = i10;
    }

    public List<Long> c() {
        return this.f49709b.getClass().isInstance(f49703t) ? this.f49709b : Collections.unmodifiableList(this.f49709b);
    }

    public void c0(double d10) {
        this.f49717j = Double.valueOf(d10);
        this.f49711d = null;
    }

    public double d() {
        if (this.f49711d == null) {
            double dDoubleValue = this.f49712e;
            Double d10 = this.f49717j;
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            } else {
                Jb.d.a("Beacon", "Not using running average RSSI because it is null", new Object[0]);
            }
            this.f49711d = a(this.f49713f, dDoubleValue);
        }
        return this.f49711d.doubleValue();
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
        if (!this.f49708a.equals(cVar.f49708a)) {
            return false;
        }
        if (f49705v) {
            return b().equals(cVar.b());
        }
        return true;
    }

    public List<Long> f() {
        return this.f49710c.getClass().isInstance(f49703t) ? this.f49710c : Collections.unmodifiableList(this.f49710c);
    }

    public long h() {
        return this.f49725r;
    }

    public int hashCode() {
        StringBuilder sbD0 = d0();
        if (f49705v) {
            sbD0.append(this.f49714g);
        }
        return sbD0.toString().hashCode();
    }

    public Gb.c m() {
        return this.f49708a.get(0);
    }

    public Gb.c o() {
        return this.f49708a.get(1);
    }

    public Gb.c p() {
        return this.f49708a.get(2);
    }

    public Gb.c q(int i10) {
        return this.f49708a.get(i10);
    }

    public String toString() {
        return d0().toString();
    }

    @Override // android.os.Parcelable
    @Deprecated
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f49708a.size());
        Iterator<Gb.c> it = this.f49708a.iterator();
        while (it.hasNext()) {
            Gb.c next = it.next();
            parcel.writeString(next == null ? null : next.toString());
        }
        parcel.writeDouble(d());
        parcel.writeInt(this.f49712e);
        parcel.writeInt(this.f49713f);
        parcel.writeString(this.f49714g);
        parcel.writeInt(this.f49718k);
        parcel.writeInt(this.f49720m);
        parcel.writeBoolean(this.f49721n.length != 0);
        if (this.f49721n.length != 0) {
            for (int i11 = 0; i11 < 16; i11++) {
                parcel.writeByte(this.f49721n[i11]);
            }
        }
        parcel.writeInt(this.f49709b.size());
        Iterator<Long> it2 = this.f49709b.iterator();
        while (it2.hasNext()) {
            parcel.writeLong(it2.next().longValue());
        }
        parcel.writeInt(this.f49710c.size());
        Iterator<Long> it3 = this.f49710c.iterator();
        while (it3.hasNext()) {
            parcel.writeLong(it3.next().longValue());
        }
        parcel.writeInt(this.f49719l);
        parcel.writeString(this.f49722o);
        parcel.writeString(this.f49723p);
        parcel.writeByte(this.f49724q ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.f49717j);
        parcel.writeInt(this.f49715h);
        parcel.writeInt(this.f49716i);
        parcel.writeLong(this.f49725r);
        parcel.writeLong(this.f49726s);
    }

    public long z() {
        return this.f49726s;
    }

    protected c() {
        this.f49715h = 0;
        this.f49716i = 0;
        this.f49717j = null;
        this.f49720m = -1;
        this.f49721n = new byte[0];
        this.f49724q = false;
        this.f49725r = 0L;
        this.f49726s = 0L;
        this.f49708a = new ArrayList(1);
        this.f49709b = new ArrayList(1);
        this.f49710c = new ArrayList(1);
    }
}
