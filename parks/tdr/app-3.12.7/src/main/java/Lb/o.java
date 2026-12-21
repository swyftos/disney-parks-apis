package Lb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: StartRMData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class o implements Serializable, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.altbeacon.beacon.e f7371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7375e;

    /* JADX INFO: compiled from: StartRMData.java */
    class a implements Parcelable.Creator<o> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o createFromParcel(Parcel parcel) {
            return new o(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o[] newArray(int i10) {
            return new o[i10];
        }
    }

    /* synthetic */ o(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static o a(Bundle bundle) {
        boolean z10;
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        o oVar = new o();
        boolean z11 = true;
        if (bundle.containsKey("region")) {
            oVar.f7371a = (org.altbeacon.beacon.e) bundle.getSerializable("region");
            z10 = true;
        } else {
            z10 = false;
        }
        if (bundle.containsKey("scanPeriod")) {
            oVar.f7372b = ((Long) bundle.get("scanPeriod")).longValue();
        } else {
            z11 = z10;
        }
        if (bundle.containsKey("betweenScanPeriod")) {
            oVar.f7373c = ((Long) bundle.get("betweenScanPeriod")).longValue();
        }
        if (bundle.containsKey("backgroundFlag")) {
            oVar.f7374d = ((Boolean) bundle.get("backgroundFlag")).booleanValue();
        }
        if (bundle.containsKey("callbackPackageName")) {
            oVar.f7375e = (String) bundle.get("callbackPackageName");
        }
        if (z11) {
            return oVar;
        }
        return null;
    }

    public boolean b() {
        return this.f7374d;
    }

    public long c() {
        return this.f7373c;
    }

    public String d() {
        return this.f7375e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public org.altbeacon.beacon.e e() {
        return this.f7371a;
    }

    public long f() {
        return this.f7372b;
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putLong("scanPeriod", this.f7372b);
        bundle.putLong("betweenScanPeriod", this.f7373c);
        bundle.putBoolean("backgroundFlag", this.f7374d);
        bundle.putString("callbackPackageName", this.f7375e);
        org.altbeacon.beacon.e eVar = this.f7371a;
        if (eVar != null) {
            bundle.putSerializable("region", eVar);
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f7371a, i10);
        parcel.writeString(this.f7375e);
        parcel.writeLong(this.f7372b);
        parcel.writeLong(this.f7373c);
        parcel.writeByte(this.f7374d ? (byte) 1 : (byte) 0);
    }

    private o() {
    }

    public o(long j10, long j11, boolean z10) {
        this.f7372b = j10;
        this.f7373c = j11;
        this.f7374d = z10;
    }

    public o(org.altbeacon.beacon.e eVar, String str, long j10, long j11, boolean z10) {
        this.f7372b = j10;
        this.f7373c = j11;
        this.f7371a = eVar;
        this.f7375e = str;
        this.f7374d = z10;
    }

    private o(Parcel parcel) {
        this.f7371a = (org.altbeacon.beacon.e) parcel.readParcelable(o.class.getClassLoader());
        this.f7375e = parcel.readString();
        this.f7372b = parcel.readLong();
        this.f7373c = parcel.readLong();
        this.f7374d = parcel.readByte() != 0;
    }
}
