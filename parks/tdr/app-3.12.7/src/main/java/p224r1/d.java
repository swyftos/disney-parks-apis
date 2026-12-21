package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ChapterTocFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f50957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f50958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f50959f;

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
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f50955b = str;
        this.f50956c = z10;
        this.f50957d = z11;
        this.f50958e = strArr;
        this.f50959f = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f50956c == dVar.f50956c && this.f50957d == dVar.f50957d && G.c(this.f50955b, dVar.f50955b) && Arrays.equals(this.f50958e, dVar.f50958e) && Arrays.equals(this.f50959f, dVar.f50959f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.f50956c ? 1 : 0)) * 31) + (this.f50957d ? 1 : 0)) * 31;
        String str = this.f50955b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50955b);
        parcel.writeByte(this.f50956c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f50957d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f50958e);
        parcel.writeInt(this.f50959f.length);
        for (i iVar : this.f50959f) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    d(Parcel parcel) {
        super("CTOC");
        this.f50955b = (String) G.h(parcel.readString());
        this.f50956c = parcel.readByte() != 0;
        this.f50957d = parcel.readByte() != 0;
        this.f50958e = (String[]) G.h(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.f50959f = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f50959f[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
