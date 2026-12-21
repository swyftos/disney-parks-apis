package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: CommentFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50962d;

    /* JADX INFO: compiled from: CommentFrame.java */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f50960b = str;
        this.f50961c = str2;
        this.f50962d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (G.c(this.f50961c, eVar.f50961c) && G.c(this.f50960b, eVar.f50960b) && G.c(this.f50962d, eVar.f50962d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f50960b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50961c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f50962d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": language=" + this.f50960b + ", description=" + this.f50961c + ", text=" + this.f50962d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50972a);
        parcel.writeString(this.f50960b);
        parcel.writeString(this.f50962d);
    }

    e(Parcel parcel) {
        super("COMM");
        this.f50960b = (String) G.h(parcel.readString());
        this.f50961c = (String) G.h(parcel.readString());
        this.f50962d = (String) G.h(parcel.readString());
    }
}
