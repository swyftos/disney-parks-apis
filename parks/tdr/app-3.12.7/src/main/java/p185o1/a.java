package p185o1;

import J0.r;
import J0.x;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: EventMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements x.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f49220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f49221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f49222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r f49215g = new r.b().o0("application/id3").K();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final r f49216h = new r.b().o0("application/x-scte35").K();
    public static final Parcelable.Creator<a> CREATOR = new C0456a();

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventMessage.java */
    class C0456a implements Parcelable.Creator<a> {
        C0456a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f49217a = str;
        this.f49218b = str2;
        this.f49219c = j10;
        this.f49220d = j11;
        this.f49221e = bArr;
    }

    @Override // J0.x.b
    public byte[] V() {
        if (n() != null) {
            return this.f49221e;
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
            if (this.f49219c == aVar.f49219c && this.f49220d == aVar.f49220d && G.c(this.f49217a, aVar.f49217a) && G.c(this.f49218b, aVar.f49218b) && Arrays.equals(this.f49221e, aVar.f49221e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f49222f == 0) {
            String str = this.f49217a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f49218b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f49219c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f49220d;
            this.f49222f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f49221e);
        }
        return this.f49222f;
    }

    @Override // J0.x.b
    public r n() {
        String str = this.f49217a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f49216h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f49215g;
            default:
                return null;
        }
    }

    public String toString() {
        return "EMSG: scheme=" + this.f49217a + ", id=" + this.f49220d + ", durationMs=" + this.f49219c + ", value=" + this.f49218b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f49217a);
        parcel.writeString(this.f49218b);
        parcel.writeLong(this.f49219c);
        parcel.writeLong(this.f49220d);
        parcel.writeByteArray(this.f49221e);
    }

    a(Parcel parcel) {
        this.f49217a = (String) G.h(parcel.readString());
        this.f49218b = (String) G.h(parcel.readString());
        this.f49219c = parcel.readLong();
        this.f49220d = parcel.readLong();
        this.f49221e = (byte[]) G.h(parcel.createByteArray());
    }
}
