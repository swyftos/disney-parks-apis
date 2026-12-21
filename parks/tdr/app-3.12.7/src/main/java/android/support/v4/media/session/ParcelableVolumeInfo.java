package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15096e;

    class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(int i10, int i11, int i12, int i13, int i14) {
        this.f15092a = i10;
        this.f15093b = i11;
        this.f15094c = i12;
        this.f15095d = i13;
        this.f15096e = i14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15092a);
        parcel.writeInt(this.f15094c);
        parcel.writeInt(this.f15095d);
        parcel.writeInt(this.f15096e);
        parcel.writeInt(this.f15093b);
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f15092a = parcel.readInt();
        this.f15094c = parcel.readInt();
        this.f15095d = parcel.readInt();
        this.f15096e = parcel.readInt();
        this.f15093b = parcel.readInt();
    }
}
