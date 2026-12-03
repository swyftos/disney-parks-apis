package p096t1;

import K0.x;
import android.os.Parcel;
import android.os.Parcelable;
import y5.c;

/* JADX INFO: compiled from: SmtaMetadataEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements x.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19853b;

    /* JADX INFO: compiled from: SmtaMetadataEntry.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i5) {
            return new d[i5];
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f19852a == dVar.f19852a && this.f19853b == dVar.f19853b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + c.a(this.f19852a)) * 31) + this.f19853b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f19852a + ", svcTemporalLayerCount=" + this.f19853b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeFloat(this.f19852a);
        parcel.writeInt(this.f19853b);
    }

    public d(float f5, int i5) {
        this.f19852a = f5;
        this.f19853b = i5;
    }

    private d(Parcel parcel) {
        this.f19852a = parcel.readFloat();
        this.f19853b = parcel.readInt();
    }
}
