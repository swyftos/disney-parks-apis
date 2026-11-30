package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f695e;

    static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i6) {
            return new ParcelableVolumeInfo[i6];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f691a = parcel.readInt();
        this.f693c = parcel.readInt();
        this.f694d = parcel.readInt();
        this.f695e = parcel.readInt();
        this.f692b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f691a);
        parcel.writeInt(this.f693c);
        parcel.writeInt(this.f694d);
        parcel.writeInt(this.f695e);
        parcel.writeInt(this.f692b);
    }
}
