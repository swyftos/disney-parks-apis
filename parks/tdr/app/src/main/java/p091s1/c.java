package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ChapterFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f19765g;

    /* JADX INFO: compiled from: ChapterFrame.java */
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
        public c[] newArray(int i5) {
            return new c[i5];
        }
    }

    public c(String str, int i5, int i6, long j5, long j6, i[] iVarArr) {
        super("CHAP");
        this.f19760b = str;
        this.f19761c = i5;
        this.f19762d = i6;
        this.f19763e = j5;
        this.f19764f = j6;
        this.f19765g = iVarArr;
    }

    @Override // p091s1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f19761c == cVar.f19761c && this.f19762d == cVar.f19762d && this.f19763e == cVar.f19763e && this.f19764f == cVar.f19764f && G.c(this.f19760b, cVar.f19760b) && Arrays.equals(this.f19765g, cVar.f19765g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = (((((((527 + this.f19761c) * 31) + this.f19762d) * 31) + ((int) this.f19763e)) * 31) + ((int) this.f19764f)) * 31;
        String str = this.f19760b;
        return i5 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19760b);
        parcel.writeInt(this.f19761c);
        parcel.writeInt(this.f19762d);
        parcel.writeLong(this.f19763e);
        parcel.writeLong(this.f19764f);
        parcel.writeInt(this.f19765g.length);
        for (i iVar : this.f19765g) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    c(Parcel parcel) {
        super("CHAP");
        this.f19760b = (String) G.h(parcel.readString());
        this.f19761c = parcel.readInt();
        this.f19762d = parcel.readInt();
        this.f19763e = parcel.readLong();
        this.f19764f = parcel.readLong();
        int i5 = parcel.readInt();
        this.f19765g = new i[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f19765g[i6] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
