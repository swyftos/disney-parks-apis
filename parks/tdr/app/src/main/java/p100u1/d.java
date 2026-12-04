package p100u1;

import N0.B;
import N0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceInsertCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends p100u1.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f20221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f20223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f20224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f20225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20226m;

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
        public d[] newArray(int i5) {
            return new d[i5];
        }
    }

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f20229c;

        /* synthetic */ b(int i5, long j5, long j6, a aVar) {
            this(i5, j5, j6);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f20227a);
            parcel.writeLong(this.f20228b);
            parcel.writeLong(this.f20229c);
        }

        private b(int i5, long j5, long j6) {
            this.f20227a = i5;
            this.f20228b = j5;
            this.f20229c = j6;
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    static d a(v vVar, long j5, B b5) {
        List list;
        long j6;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5;
        int iH;
        int iH2;
        boolean z8;
        long J4 = vVar.J();
        boolean z9 = (vVar.H() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long J5 = -9223372036854775807L;
        if (z9) {
            list = list2;
            j6 = -9223372036854775807L;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            i5 = 0;
            iH = 0;
            iH2 = 0;
        } else {
            int iH3 = vVar.H();
            boolean z10 = (iH3 & 128) != 0;
            boolean z11 = (iH3 & 64) != 0;
            boolean z12 = (iH3 & 32) != 0;
            boolean z13 = (iH3 & 16) != 0;
            long jB = (!z11 || z13) ? -9223372036854775807L : g.b(vVar, j5);
            if (!z11) {
                int iH4 = vVar.H();
                ArrayList arrayList = new ArrayList(iH4);
                int i6 = 0;
                while (i6 < iH4) {
                    int iH5 = vVar.H();
                    long jB2 = !z13 ? g.b(vVar, j5) : -9223372036854775807L;
                    arrayList.add(new b(iH5, jB2, b5.b(jB2), null));
                    i6++;
                    iH4 = iH4;
                }
                list2 = arrayList;
            }
            if (z12) {
                long jH = vVar.H();
                boolean z14 = (128 & jH) != 0;
                J5 = ((((jH & 1) << 32) | vVar.J()) * 1000) / 90;
                z8 = z14;
            } else {
                z8 = false;
            }
            int iN = vVar.N();
            long j7 = jB;
            j6 = J5;
            J5 = j7;
            iH = vVar.H();
            iH2 = vVar.H();
            i5 = iN;
            z7 = z8;
            z4 = z10;
            z5 = z11;
            list = list2;
            z6 = z13;
        }
        return new d(J4, z9, z4, z5, z6, J5, b5.b(J5), list, z7, j6, i5, iH, iH2);
    }

    @Override // p100u1.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f20219f + ", programSplicePlaybackPositionUs= " + this.f20220g + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f20214a);
        parcel.writeByte(this.f20215b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f20216c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f20217d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f20218e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f20219f);
        parcel.writeLong(this.f20220g);
        int size = this.f20221h.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            this.f20221h.get(i6).b(parcel);
        }
        parcel.writeByte(this.f20222i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f20223j);
        parcel.writeInt(this.f20224k);
        parcel.writeInt(this.f20225l);
        parcel.writeInt(this.f20226m);
    }

    private d(long j5, boolean z4, boolean z5, boolean z6, boolean z7, long j6, long j7, List<b> list, boolean z8, long j8, int i5, int i6, int i7) {
        this.f20214a = j5;
        this.f20215b = z4;
        this.f20216c = z5;
        this.f20217d = z6;
        this.f20218e = z7;
        this.f20219f = j6;
        this.f20220g = j7;
        this.f20221h = Collections.unmodifiableList(list);
        this.f20222i = z8;
        this.f20223j = j8;
        this.f20224k = i5;
        this.f20225l = i6;
        this.f20226m = i7;
    }

    private d(Parcel parcel) {
        this.f20214a = parcel.readLong();
        this.f20215b = parcel.readByte() == 1;
        this.f20216c = parcel.readByte() == 1;
        this.f20217d = parcel.readByte() == 1;
        this.f20218e = parcel.readByte() == 1;
        this.f20219f = parcel.readLong();
        this.f20220g = parcel.readLong();
        int i5 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            arrayList.add(b.a(parcel));
        }
        this.f20221h = Collections.unmodifiableList(arrayList);
        this.f20222i = parcel.readByte() == 1;
        this.f20223j = parcel.readLong();
        this.f20224k = parcel.readInt();
        this.f20225l = parcel.readInt();
        this.f20226m = parcel.readInt();
    }
}
