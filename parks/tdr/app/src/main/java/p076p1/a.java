package p076p1;

import K0.r;
import K0.x;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: EventMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements x.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f19282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r f19276g = new r.b().o0("application/id3").K();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final r f19277h = new r.b().o0("application/x-scte35").K();
    public static final Parcelable.Creator<a> CREATOR = new C0200a();

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventMessage.java */
    class C0200a implements Parcelable.Creator<a> {
        C0200a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i5) {
            return new a[i5];
        }
    }

    public a(String str, String str2, long j5, long j6, byte[] bArr) {
        this.f19278a = str;
        this.f19279b = str2;
        this.f19280c = j5;
        this.f19281d = j6;
        this.f19282e = bArr;
    }

    @Override // K0.x.b
    public byte[] V() {
        if (n() != null) {
            return this.f19282e;
        }
        return null;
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
            if (this.f19280c == aVar.f19280c && this.f19281d == aVar.f19281d && G.c(this.f19278a, aVar.f19278a) && G.c(this.f19279b, aVar.f19279b) && Arrays.equals(this.f19282e, aVar.f19282e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f19283f == 0) {
            String str = this.f19278a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f19279b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j5 = this.f19280c;
            int i5 = (((iHashCode + iHashCode2) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f19281d;
            this.f19283f = ((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + Arrays.hashCode(this.f19282e);
        }
        return this.f19283f;
    }

    @Override // K0.x.b
    public r n() {
        String str = this.f19278a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f19277h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f19276g;
            default:
                return null;
        }
    }

    public String toString() {
        return "EMSG: scheme=" + this.f19278a + ", id=" + this.f19281d + ", durationMs=" + this.f19280c + ", value=" + this.f19279b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19278a);
        parcel.writeString(this.f19279b);
        parcel.writeLong(this.f19280c);
        parcel.writeLong(this.f19281d);
        parcel.writeByteArray(this.f19282e);
    }

    a(Parcel parcel) {
        this.f19278a = (String) G.h(parcel.readString());
        this.f19279b = (String) G.h(parcel.readString());
        this.f19280c = parcel.readLong();
        this.f19281d = parcel.readLong();
        this.f19282e = (byte[]) G.h(parcel.createByteArray());
    }
}
