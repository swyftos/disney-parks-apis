package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f694e;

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
        this.f690a = parcel.readInt();
        this.f692c = parcel.readInt();
        this.f693d = parcel.readInt();
        this.f694e = parcel.readInt();
        this.f691b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f690a);
        parcel.writeInt(this.f692c);
        parcel.writeInt(this.f693d);
        parcel.writeInt(this.f694e);
        parcel.writeInt(this.f691b);
    }
}
