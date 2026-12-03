package p096t1;

import K0.x;
import N0.C0574a;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import u5.k;
import v5.m;

/* JADX INFO: compiled from: SlowMotionData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C0210b> f19847a;

    /* JADX INFO: compiled from: SlowMotionData.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C0210b.class.getClassLoader());
            return new b(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i5) {
            return new b[i5];
        }
    }

    /* JADX INFO: renamed from: t1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SlowMotionData.java */
    public static final class C0210b implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f19850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator<C0210b> f19848d = new Comparator() { // from class: t1.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                b.C0210b c0210b = (b.C0210b) obj;
                b.C0210b c0210b2 = (b.C0210b) obj2;
                return m.j().e(c0210b.f19849a, c0210b2.f19849a).e(c0210b.f19850b, c0210b2.f19850b).d(c0210b.f19851c, c0210b2.f19851c).i();
            }
        };
        public static final Parcelable.Creator<C0210b> CREATOR = new a();

        /* JADX INFO: renamed from: t1.b$b$a */
        /* JADX INFO: compiled from: SlowMotionData.java */
        class a implements Parcelable.Creator<C0210b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0210b createFromParcel(Parcel parcel) {
                return new C0210b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0210b[] newArray(int i5) {
                return new C0210b[i5];
            }
        }

        public C0210b(long j5, long j6, int i5) {
            C0574a.a(j5 < j6);
            this.f19849a = j5;
            this.f19850b = j6;
            this.f19851c = i5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0210b.class == obj.getClass()) {
                C0210b c0210b = (C0210b) obj;
                if (this.f19849a == c0210b.f19849a && this.f19850b == c0210b.f19850b && this.f19851c == c0210b.f19851c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return k.b(new Object[]{Long.valueOf(this.f19849a), Long.valueOf(this.f19850b), Integer.valueOf(this.f19851c)});
        }

        public String toString() {
            return G.F("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f19849a), Long.valueOf(this.f19850b), Integer.valueOf(this.f19851c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeLong(this.f19849a);
            parcel.writeLong(this.f19850b);
            parcel.writeInt(this.f19851c);
        }
    }

    public b(List<C0210b> list) {
        this.f19847a = list;
        C0574a.a(!a(list));
    }

    private static boolean a(List<C0210b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j5 = list.get(0).f19850b;
        for (int i5 = 1; i5 < list.size(); i5++) {
            if (list.get(i5).f19849a < j5) {
                return true;
            }
            j5 = list.get(i5).f19850b;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f19847a.equals(((b) obj).f19847a);
    }

    public int hashCode() {
        return this.f19847a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f19847a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeList(this.f19847a);
    }
}
