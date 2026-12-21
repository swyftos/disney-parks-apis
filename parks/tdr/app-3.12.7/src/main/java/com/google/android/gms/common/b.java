package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.densowave.qrdecodelib.BuildConfig;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b extends p305x4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f26572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f26569e = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new k();

    b(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f26570a = i10;
        this.f26571b = i11;
        this.f26572c = pendingIntent;
        this.f26573d = str;
    }

    static String b0(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i10 + ")";
                }
        }
    }

    public String X() {
        return this.f26573d;
    }

    public PendingIntent Y() {
        return this.f26572c;
    }

    public boolean Z() {
        return (this.f26571b == 0 || this.f26572c == null) ? false : true;
    }

    public boolean a0() {
        return this.f26571b == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f26571b == bVar.f26571b && C2607l.a(this.f26572c, bVar.f26572c) && C2607l.a(this.f26573d, bVar.f26573d);
    }

    public int h() {
        return this.f26571b;
    }

    public int hashCode() {
        return C2607l.b(Integer.valueOf(this.f26571b), this.f26572c, this.f26573d);
    }

    public String toString() {
        C2607l.a aVarC = C2607l.c(this);
        aVarC.a("statusCode", b0(this.f26571b));
        aVarC.a("resolution", this.f26572c);
        aVarC.a("message", this.f26573d);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26570a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, h());
        p305x4.b.s(parcel, 3, Y(), i10, false);
        p305x4.b.u(parcel, 4, X(), false);
        p305x4.b.b(parcel, iA);
    }

    public b(int i10) {
        this(i10, null, null);
    }

    public b(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str);
    }
}
