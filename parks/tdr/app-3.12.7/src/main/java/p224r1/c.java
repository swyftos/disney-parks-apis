package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ChapterFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f50952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f50953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f50954g;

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
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f50949b = str;
        this.f50950c = i10;
        this.f50951d = i11;
        this.f50952e = j10;
        this.f50953f = j11;
        this.f50954g = iVarArr;
    }

    @Override // p224r1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f50950c == cVar.f50950c && this.f50951d == cVar.f50951d && this.f50952e == cVar.f50952e && this.f50953f == cVar.f50953f && G.c(this.f50949b, cVar.f50949b) && Arrays.equals(this.f50954g, cVar.f50954g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f50950c) * 31) + this.f50951d) * 31) + ((int) this.f50952e)) * 31) + ((int) this.f50953f)) * 31;
        String str = this.f50949b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50949b);
        parcel.writeInt(this.f50950c);
        parcel.writeInt(this.f50951d);
        parcel.writeLong(this.f50952e);
        parcel.writeLong(this.f50953f);
        parcel.writeInt(this.f50954g.length);
        for (i iVar : this.f50954g) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    c(Parcel parcel) {
        super("CHAP");
        this.f50949b = (String) G.h(parcel.readString());
        this.f50950c = parcel.readInt();
        this.f50951d = parcel.readInt();
        this.f50952e = parcel.readLong();
        this.f50953f = parcel.readLong();
        int i10 = parcel.readInt();
        this.f50954g = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f50954g[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
