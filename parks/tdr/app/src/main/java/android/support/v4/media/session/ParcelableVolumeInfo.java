package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5744e;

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
        public ParcelableVolumeInfo[] newArray(int i5) {
            return new ParcelableVolumeInfo[i5];
        }
    }

    public ParcelableVolumeInfo(int i5, int i6, int i7, int i8, int i9) {
        this.f5740a = i5;
        this.f5741b = i6;
        this.f5742c = i7;
        this.f5743d = i8;
        this.f5744e = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5740a);
        parcel.writeInt(this.f5742c);
        parcel.writeInt(this.f5743d);
        parcel.writeInt(this.f5744e);
        parcel.writeInt(this.f5741b);
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f5740a = parcel.readInt();
        this.f5742c = parcel.readInt();
        this.f5743d = parcel.readInt();
        this.f5744e = parcel.readInt();
        this.f5741b = parcel.readInt();
    }
}
