package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p070x4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Status extends p074y4.a implements f, ReflectedParcelable {
    private final int a;
    private final String b;
    private final PendingIntent c;
    private final com.google.android.gms.common.b d;
    public static final Status e = new Status(-1);
    public static final Status f = new Status(0);
    public static final Status g = new Status(14);
    public static final Status h = new Status(8);
    public static final Status i = new Status(15);
    public static final Status j = new Status(16);
    public static final Status l = new Status(17);
    public static final Status k = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new e();

    Status(int i2, String str, PendingIntent pendingIntent, com.google.android.gms.common.b bVar) {
        this.a = i2;
        this.b = str;
        this.c = pendingIntent;
        this.d = bVar;
    }

    public PendingIntent X() {
        return this.c;
    }

    @ResultIgnorabilityUnspecified
    public int Y() {
        return this.a;
    }

    public String Z() {
        return this.b;
    }

    public boolean a0() {
        return this.c != null;
    }

    public boolean b0() {
        return this.a <= 0;
    }

    public void c0(Activity activity, int i2) throws IntentSender.SendIntentException {
        if (a0()) {
            PendingIntent pendingIntent = this.c;
            C0819m.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i2, null, 0, 0, 0);
        }
    }

    public final String d0() {
        String str = this.b;
        return str != null ? str : p070x4.a.a(this.a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && C0818l.a(this.b, status.b) && C0818l.a(this.c, status.c) && C0818l.a(this.d, status.d);
    }

    public com.google.android.gms.common.b h() {
        return this.d;
    }

    public int hashCode() {
        return C0818l.b(Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public String toString() {
        C0818l.a aVarC = C0818l.c(this);
        aVarC.a("statusCode", d0());
        aVarC.a("resolution", this.c);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, Y());
        p074y4.b.u(parcel, 2, Z(), false);
        p074y4.b.s(parcel, 3, this.c, i2, false);
        p074y4.b.s(parcel, 4, h(), i2, false);
        p074y4.b.b(parcel, iA);
    }

    public Status(int i2) {
        this(i2, (String) null);
    }

    public Status(com.google.android.gms.common.b bVar, String str) {
        this(bVar, str, 17);
    }

    public Status(int i2, String str) {
        this(i2, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(com.google.android.gms.common.b bVar, String str, int i2) {
        this(i2, str, bVar.Y(), bVar);
    }

    public Status(int i2, String str, PendingIntent pendingIntent) {
        this(i2, str, pendingIntent, null);
    }

    @Override // p070x4.f
    public Status a() {
        return this;
    }
}
