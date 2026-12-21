package p250t1;

import M0.B;
import M0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceInsertCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends p250t1.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f51770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f51771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f51772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f51773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f51774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f51775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f51776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f51777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f51778m;

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f51780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f51781c;

        /* synthetic */ b(int i10, long j10, long j11, a aVar) {
            this(i10, j10, j11);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f51779a);
            parcel.writeLong(this.f51780b);
            parcel.writeLong(this.f51781c);
        }

        private b(int i10, long j10, long j11) {
            this.f51779a = i10;
            this.f51780b = j10;
            this.f51781c = j11;
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    static d a(v vVar, long j10, B b10) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iH;
        int iH2;
        boolean z14;
        long J10 = vVar.J();
        boolean z15 = (vVar.H() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long J11 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iH = 0;
            iH2 = 0;
        } else {
            int iH3 = vVar.H();
            boolean z16 = (iH3 & 128) != 0;
            boolean z17 = (iH3 & 64) != 0;
            boolean z18 = (iH3 & 32) != 0;
            boolean z19 = (iH3 & 16) != 0;
            long jB = (!z17 || z19) ? -9223372036854775807L : g.b(vVar, j10);
            if (!z17) {
                int iH4 = vVar.H();
                ArrayList arrayList = new ArrayList(iH4);
                int i11 = 0;
                while (i11 < iH4) {
                    int iH5 = vVar.H();
                    long jB2 = !z19 ? g.b(vVar, j10) : -9223372036854775807L;
                    arrayList.add(new b(iH5, jB2, b10.b(jB2), null));
                    i11++;
                    iH4 = iH4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jH = vVar.H();
                boolean z20 = (128 & jH) != 0;
                J11 = ((((jH & 1) << 32) | vVar.J()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iN = vVar.N();
            long j12 = jB;
            j11 = J11;
            J11 = j12;
            iH = vVar.H();
            iH2 = vVar.H();
            i10 = iN;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new d(J10, z15, z10, z11, z12, J11, b10.b(J11), list, z13, j11, i10, iH, iH2);
    }

    @Override // p250t1.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f51771f + ", programSplicePlaybackPositionUs= " + this.f51772g + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f51766a);
        parcel.writeByte(this.f51767b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f51768c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f51769d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f51770e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f51771f);
        parcel.writeLong(this.f51772g);
        int size = this.f51773h.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f51773h.get(i11).b(parcel);
        }
        parcel.writeByte(this.f51774i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f51775j);
        parcel.writeInt(this.f51776k);
        parcel.writeInt(this.f51777l);
        parcel.writeInt(this.f51778m);
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f51766a = j10;
        this.f51767b = z10;
        this.f51768c = z11;
        this.f51769d = z12;
        this.f51770e = z13;
        this.f51771f = j11;
        this.f51772g = j12;
        this.f51773h = Collections.unmodifiableList(list);
        this.f51774i = z14;
        this.f51775j = j13;
        this.f51776k = i10;
        this.f51777l = i11;
        this.f51778m = i12;
    }

    private d(Parcel parcel) {
        this.f51766a = parcel.readLong();
        this.f51767b = parcel.readByte() == 1;
        this.f51768c = parcel.readByte() == 1;
        this.f51769d = parcel.readByte() == 1;
        this.f51770e = parcel.readByte() == 1;
        this.f51771f = parcel.readLong();
        this.f51772g = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(b.a(parcel));
        }
        this.f51773h = Collections.unmodifiableList(arrayList);
        this.f51774i = parcel.readByte() == 1;
        this.f51775j = parcel.readLong();
        this.f51776k = parcel.readInt();
        this.f51777l = parcel.readInt();
        this.f51778m = parcel.readInt();
    }
}
