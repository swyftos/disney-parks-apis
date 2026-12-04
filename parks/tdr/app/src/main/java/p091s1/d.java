package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ChapterTocFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f19769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f19770f;

    /* JADX INFO: compiled from: ChapterTocFrame.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i5) {
            return new d[i5];
        }
    }

    public d(String str, boolean z4, boolean z5, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f19766b = str;
        this.f19767c = z4;
        this.f19768d = z5;
        this.f19769e = strArr;
        this.f19770f = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f19767c == dVar.f19767c && this.f19768d == dVar.f19768d && G.c(this.f19766b, dVar.f19766b) && Arrays.equals(this.f19769e, dVar.f19769e) && Arrays.equals(this.f19770f, dVar.f19770f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = (((527 + (this.f19767c ? 1 : 0)) * 31) + (this.f19768d ? 1 : 0)) * 31;
        String str = this.f19766b;
        return i5 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19766b);
        parcel.writeByte(this.f19767c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f19768d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f19769e);
        parcel.writeInt(this.f19770f.length);
        for (i iVar : this.f19770f) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    d(Parcel parcel) {
        super("CTOC");
        this.f19766b = (String) G.h(parcel.readString());
        this.f19767c = parcel.readByte() != 0;
        this.f19768d = parcel.readByte() != 0;
        this.f19769e = (String[]) G.h(parcel.createStringArray());
        int i5 = parcel.readInt();
        this.f19770f = new i[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f19770f[i6] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
