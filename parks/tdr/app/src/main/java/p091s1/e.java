package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: CommentFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19773d;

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
        public e[] newArray(int i5) {
            return new e[i5];
        }
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f19771b = str;
        this.f19772c = str2;
        this.f19773d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (G.c(this.f19772c, eVar.f19772c) && G.c(this.f19771b, eVar.f19771b) && G.c(this.f19773d, eVar.f19773d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f19771b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19772c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19773d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": language=" + this.f19771b + ", description=" + this.f19772c + ", text=" + this.f19773d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19783a);
        parcel.writeString(this.f19771b);
        parcel.writeString(this.f19773d);
    }

    e(Parcel parcel) {
        super("COMM");
        this.f19771b = (String) G.h(parcel.readString());
        this.f19772c = (String) G.h(parcel.readString());
        this.f19773d = (String) G.h(parcel.readString());
    }
}
