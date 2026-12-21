package p237s1;

import J0.x;
import M0.C1466a;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p254t5.k;
import p267u5.AbstractC5167m;

/* JADX INFO: compiled from: SlowMotionData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C0488b> f51288a;

    /* JADX INFO: compiled from: SlowMotionData.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C0488b.class.getClassLoader());
            return new b(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: s1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SlowMotionData.java */
    public static final class C0488b implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f51290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f51291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator<C0488b> f51289d = new Comparator() { // from class: s1.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                b.C0488b c0488b = (b.C0488b) obj;
                b.C0488b c0488b2 = (b.C0488b) obj2;
                return AbstractC5167m.j().e(c0488b.f51290a, c0488b2.f51290a).e(c0488b.f51291b, c0488b2.f51291b).d(c0488b.f51292c, c0488b2.f51292c).i();
            }
        };
        public static final Parcelable.Creator<C0488b> CREATOR = new a();

        /* JADX INFO: renamed from: s1.b$b$a */
        /* JADX INFO: compiled from: SlowMotionData.java */
        class a implements Parcelable.Creator<C0488b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0488b createFromParcel(Parcel parcel) {
                return new C0488b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0488b[] newArray(int i10) {
                return new C0488b[i10];
            }
        }

        public C0488b(long j10, long j11, int i10) {
            C1466a.a(j10 < j11);
            this.f51290a = j10;
            this.f51291b = j11;
            this.f51292c = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0488b.class == obj.getClass()) {
                C0488b c0488b = (C0488b) obj;
                if (this.f51290a == c0488b.f51290a && this.f51291b == c0488b.f51291b && this.f51292c == c0488b.f51292c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return k.b(Long.valueOf(this.f51290a), Long.valueOf(this.f51291b), Integer.valueOf(this.f51292c));
        }

        public String toString() {
            return G.F("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f51290a), Long.valueOf(this.f51291b), Integer.valueOf(this.f51292c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f51290a);
            parcel.writeLong(this.f51291b);
            parcel.writeInt(this.f51292c);
        }
    }

    public b(List<C0488b> list) {
        this.f51288a = list;
        C1466a.a(!a(list));
    }

    private static boolean a(List<C0488b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = list.get(0).f51291b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).f51290a < j10) {
                return true;
            }
            j10 = list.get(i10).f51291b;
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
        return this.f51288a.equals(((b) obj).f51288a);
    }

    public int hashCode() {
        return this.f51288a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f51288a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f51288a);
    }
}
