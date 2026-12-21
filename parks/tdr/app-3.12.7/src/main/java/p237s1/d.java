package p237s1;

import J0.x;
import android.os.Parcel;
import android.os.Parcelable;
import p306x5.c;

/* JADX INFO: compiled from: SmtaMetadataEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements x.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f51293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f51294b;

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
        public d[] newArray(int i10) {
            return new d[i10];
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
            if (this.f51293a == dVar.f51293a && this.f51294b == dVar.f51294b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + c.a(this.f51293a)) * 31) + this.f51294b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f51293a + ", svcTemporalLayerCount=" + this.f51294b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f51293a);
        parcel.writeInt(this.f51294b);
    }

    public d(float f10, int i10) {
        this.f51293a = f10;
        this.f51294b = i10;
    }

    private d(Parcel parcel) {
        this.f51293a = parcel.readFloat();
        this.f51294b = parcel.readInt();
    }
}
