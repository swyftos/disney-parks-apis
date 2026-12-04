package p096t1;

import K0.x;
import android.os.Parcel;
import android.os.Parcelable;
import y5.h;

/* JADX INFO: compiled from: MotionPhotoMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0209a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19846e;

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MotionPhotoMetadata.java */
    class C0209a implements Parcelable.Creator<a> {
        C0209a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i5) {
            return new a[i5];
        }
    }

    /* synthetic */ a(Parcel parcel, C0209a c0209a) {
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
            if (this.f19842a == aVar.f19842a && this.f19843b == aVar.f19843b && this.f19844c == aVar.f19844c && this.f19845d == aVar.f19845d && this.f19846e == aVar.f19846e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + h.b(this.f19842a)) * 31) + h.b(this.f19843b)) * 31) + h.b(this.f19844c)) * 31) + h.b(this.f19845d)) * 31) + h.b(this.f19846e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f19842a + ", photoSize=" + this.f19843b + ", photoPresentationTimestampUs=" + this.f19844c + ", videoStartPosition=" + this.f19845d + ", videoSize=" + this.f19846e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f19842a);
        parcel.writeLong(this.f19843b);
        parcel.writeLong(this.f19844c);
        parcel.writeLong(this.f19845d);
        parcel.writeLong(this.f19846e);
    }

    public a(long j5, long j6, long j7, long j8, long j9) {
        this.f19842a = j5;
        this.f19843b = j6;
        this.f19844c = j7;
        this.f19845d = j8;
        this.f19846e = j9;
    }

    private a(Parcel parcel) {
        this.f19842a = parcel.readLong();
        this.f19843b = parcel.readLong();
        this.f19844c = parcel.readLong();
        this.f19845d = parcel.readLong();
        this.f19846e = parcel.readLong();
    }
}
