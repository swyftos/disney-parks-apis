package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f8681d = t0.F0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8682e = t0.F0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f8683f = t0.F0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8686c;

    class a implements Parcelable.Creator<StreamKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i6) {
            return new StreamKey[i6];
        }
    }

    public StreamKey(int i6, int i7) {
        this(0, i6, i7);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i6 = this.f8684a - streamKey.f8684a;
        return (i6 == 0 && (i6 = this.f8685b - streamKey.f8685b) == 0) ? this.f8686c - streamKey.f8686c : i6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f8684a == streamKey.f8684a && this.f8685b == streamKey.f8685b && this.f8686c == streamKey.f8686c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f8684a * 31) + this.f8685b) * 31) + this.f8686c;
    }

    public String toString() {
        return this.f8684a + "." + this.f8685b + "." + this.f8686c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f8684a);
        parcel.writeInt(this.f8685b);
        parcel.writeInt(this.f8686c);
    }

    public StreamKey(int i6, int i7, int i8) {
        this.f8684a = i6;
        this.f8685b = i7;
        this.f8686c = i8;
    }

    StreamKey(Parcel parcel) {
        this.f8684a = parcel.readInt();
        this.f8685b = parcel.readInt();
        this.f8686c = parcel.readInt();
    }
}
