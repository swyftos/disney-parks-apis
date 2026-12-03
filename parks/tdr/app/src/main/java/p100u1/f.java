package p100u1;

import N0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceScheduleCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends p100u1.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f20230a;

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
        public f[] newArray(int i5) {
            return new f[i5];
        }
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20232b;

        /* synthetic */ b(int i5, long j5, a aVar) {
            this(i5, j5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f20231a);
            parcel.writeLong(this.f20232b);
        }

        private b(int i5, long j5) {
            this.f20231a = i5;
            this.f20232b = j5;
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    static f a(v vVar) {
        int iH = vVar.H();
        ArrayList arrayList = new ArrayList(iH);
        for (int i5 = 0; i5 < iH; i5++) {
            arrayList.add(c.e(vVar));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int size = this.f20230a.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            this.f20230a.get(i6).f(parcel);
        }
    }

    private f(List<c> list) {
        this.f20230a = Collections.unmodifiableList(list);
    }

    private f(Parcel parcel) {
        int i5 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            arrayList.add(c.d(parcel));
        }
        this.f20230a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f20234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f20235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f20236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f20237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f20238f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f20239g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f20240h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f20241i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f20242j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f20243k;

        private c(long j5, boolean z4, boolean z5, boolean z6, List<b> list, long j6, boolean z7, long j7, int i5, int i6, int i7) {
            this.f20233a = j5;
            this.f20234b = z4;
            this.f20235c = z5;
            this.f20236d = z6;
            this.f20238f = Collections.unmodifiableList(list);
            this.f20237e = j6;
            this.f20239g = z7;
            this.f20240h = j7;
            this.f20241i = i5;
            this.f20242j = i6;
            this.f20243k = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(v vVar) {
            ArrayList arrayList;
            boolean z4;
            boolean z5;
            long j5;
            boolean z6;
            long j6;
            int i5;
            int i6;
            int iH;
            boolean z7;
            long J4;
            long J5 = vVar.J();
            boolean z8 = true;
            if ((vVar.H() & 128) == 0) {
                z8 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z8) {
                arrayList = arrayList2;
                z4 = false;
                z5 = false;
                j5 = -9223372036854775807L;
                z6 = false;
                j6 = -9223372036854775807L;
                i5 = 0;
                i6 = 0;
                iH = 0;
            } else {
                int iH2 = vVar.H();
                boolean z9 = (iH2 & 128) != 0;
                boolean z10 = (iH2 & 64) != 0 ? z8 : false;
                boolean z11 = (iH2 & 32) != 0 ? z8 : false;
                long J6 = z10 ? vVar.J() : -9223372036854775807L;
                if (!z10) {
                    int iH3 = vVar.H();
                    ArrayList arrayList3 = new ArrayList(iH3);
                    int i7 = 0;
                    while (i7 < iH3) {
                        arrayList3.add(new b(vVar.H(), vVar.J(), null));
                        i7++;
                        iH3 = iH3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z11) {
                    long jH = vVar.H();
                    boolean z12 = (128 & jH) != 0;
                    J4 = ((((jH & 1) << 32) | vVar.J()) * 1000) / 90;
                    z7 = z12;
                } else {
                    z7 = false;
                    J4 = -9223372036854775807L;
                }
                int iN = vVar.N();
                int iH4 = vVar.H();
                boolean z13 = z9;
                z6 = z7;
                z4 = z13;
                iH = vVar.H();
                long j7 = J6;
                i5 = iN;
                i6 = iH4;
                long j8 = J4;
                arrayList = arrayList2;
                z5 = z10;
                j5 = j7;
                j6 = j8;
            }
            return new c(J5, z8, z4, z5, arrayList, j5, z6, j6, i5, i6, iH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f20233a);
            parcel.writeByte(this.f20234b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f20235c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f20236d ? (byte) 1 : (byte) 0);
            int size = this.f20238f.size();
            parcel.writeInt(size);
            for (int i5 = 0; i5 < size; i5++) {
                this.f20238f.get(i5).d(parcel);
            }
            parcel.writeLong(this.f20237e);
            parcel.writeByte(this.f20239g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f20240h);
            parcel.writeInt(this.f20241i);
            parcel.writeInt(this.f20242j);
            parcel.writeInt(this.f20243k);
        }

        private c(Parcel parcel) {
            this.f20233a = parcel.readLong();
            this.f20234b = parcel.readByte() == 1;
            this.f20235c = parcel.readByte() == 1;
            this.f20236d = parcel.readByte() == 1;
            int i5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.add(b.c(parcel));
            }
            this.f20238f = Collections.unmodifiableList(arrayList);
            this.f20237e = parcel.readLong();
            this.f20239g = parcel.readByte() == 1;
            this.f20240h = parcel.readLong();
            this.f20241i = parcel.readInt();
            this.f20242j = parcel.readInt();
            this.f20243k = parcel.readInt();
        }
    }
}
