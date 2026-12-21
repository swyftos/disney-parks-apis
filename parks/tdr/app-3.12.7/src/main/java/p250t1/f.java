package p250t1;

import M0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceScheduleCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends p250t1.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f51782a;

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f51784b;

        /* synthetic */ b(int i10, long j10, a aVar) {
            this(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f51783a);
            parcel.writeLong(this.f51784b);
        }

        private b(int i10, long j10) {
            this.f51783a = i10;
            this.f51784b = j10;
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    static f a(v vVar) {
        int iH = vVar.H();
        ArrayList arrayList = new ArrayList(iH);
        for (int i10 = 0; i10 < iH; i10++) {
            arrayList.add(c.e(vVar));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f51782a.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f51782a.get(i11).f(parcel);
        }
    }

    private f(List<c> list) {
        this.f51782a = Collections.unmodifiableList(list);
    }

    private f(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(c.d(parcel));
        }
        this.f51782a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f51785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f51786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f51787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f51788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f51789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f51790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f51791g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f51792h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f51793i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f51794j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f51795k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List<b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f51785a = j10;
            this.f51786b = z10;
            this.f51787c = z11;
            this.f51788d = z12;
            this.f51790f = Collections.unmodifiableList(list);
            this.f51789e = j11;
            this.f51791g = z13;
            this.f51792h = j12;
            this.f51793i = i10;
            this.f51794j = i11;
            this.f51795k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(v vVar) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iH;
            boolean z13;
            long J10;
            long J11 = vVar.J();
            boolean z14 = true;
            if ((vVar.H() & 128) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iH = 0;
            } else {
                int iH2 = vVar.H();
                boolean z15 = (iH2 & 128) != 0;
                boolean z16 = (iH2 & 64) != 0 ? z14 : false;
                boolean z17 = (iH2 & 32) != 0 ? z14 : false;
                long J12 = z16 ? vVar.J() : -9223372036854775807L;
                if (!z16) {
                    int iH3 = vVar.H();
                    ArrayList arrayList3 = new ArrayList(iH3);
                    int i12 = 0;
                    while (i12 < iH3) {
                        arrayList3.add(new b(vVar.H(), vVar.J(), null));
                        i12++;
                        iH3 = iH3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jH = vVar.H();
                    boolean z18 = (128 & jH) != 0;
                    J10 = ((((jH & 1) << 32) | vVar.J()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    J10 = -9223372036854775807L;
                }
                int iN = vVar.N();
                int iH4 = vVar.H();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iH = vVar.H();
                long j12 = J12;
                i10 = iN;
                i11 = iH4;
                long j13 = J10;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new c(J11, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f51785a);
            parcel.writeByte(this.f51786b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f51787c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f51788d ? (byte) 1 : (byte) 0);
            int size = this.f51790f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                this.f51790f.get(i10).d(parcel);
            }
            parcel.writeLong(this.f51789e);
            parcel.writeByte(this.f51791g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f51792h);
            parcel.writeInt(this.f51793i);
            parcel.writeInt(this.f51794j);
            parcel.writeInt(this.f51795k);
        }

        private c(Parcel parcel) {
            this.f51785a = parcel.readLong();
            this.f51786b = parcel.readByte() == 1;
            this.f51787c = parcel.readByte() == 1;
            this.f51788d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(b.c(parcel));
            }
            this.f51790f = Collections.unmodifiableList(arrayList);
            this.f51789e = parcel.readLong();
            this.f51791g = parcel.readByte() == 1;
            this.f51792h = parcel.readLong();
            this.f51793i = parcel.readInt();
            this.f51794j = parcel.readInt();
            this.f51795k = parcel.readInt();
        }
    }
}
