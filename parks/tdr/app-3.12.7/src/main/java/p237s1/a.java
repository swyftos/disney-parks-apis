package p237s1;

import J0.x;
import android.os.Parcel;
import android.os.Parcelable;
import p306x5.h;

/* JADX INFO: compiled from: MotionPhotoMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0487a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51287e;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MotionPhotoMetadata.java */
    class C0487a implements Parcelable.Creator<a> {
        C0487a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, C0487a c0487a) {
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
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f51283a == aVar.f51283a && this.f51284b == aVar.f51284b && this.f51285c == aVar.f51285c && this.f51286d == aVar.f51286d && this.f51287e == aVar.f51287e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + h.b(this.f51283a)) * 31) + h.b(this.f51284b)) * 31) + h.b(this.f51285c)) * 31) + h.b(this.f51286d)) * 31) + h.b(this.f51287e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f51283a + ", photoSize=" + this.f51284b + ", photoPresentationTimestampUs=" + this.f51285c + ", videoStartPosition=" + this.f51286d + ", videoSize=" + this.f51287e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f51283a);
        parcel.writeLong(this.f51284b);
        parcel.writeLong(this.f51285c);
        parcel.writeLong(this.f51286d);
        parcel.writeLong(this.f51287e);
    }

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f51283a = j10;
        this.f51284b = j11;
        this.f51285c = j12;
        this.f51286d = j13;
        this.f51287e = j14;
    }

    private a(Parcel parcel) {
        this.f51283a = parcel.readLong();
        this.f51284b = parcel.readLong();
        this.f51285c = parcel.readLong();
        this.f51286d = parcel.readLong();
        this.f51287e = parcel.readLong();
    }
}
