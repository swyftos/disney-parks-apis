package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p292w4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Status extends p305x4.a implements f, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f26360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.b f26361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f26350e = new Status(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f26351f = new Status(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f26352g = new Status(14);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f26353h = new Status(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f26354i = new Status(15);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Status f26355j = new Status(16);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Status f26357l = new Status(17);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Status f26356k = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new e();

    Status(int i10, String str, PendingIntent pendingIntent, com.google.android.gms.common.b bVar) {
        this.f26358a = i10;
        this.f26359b = str;
        this.f26360c = pendingIntent;
        this.f26361d = bVar;
    }

    public PendingIntent X() {
        return this.f26360c;
    }

    @ResultIgnorabilityUnspecified
    public int Y() {
        return this.f26358a;
    }

    public String Z() {
        return this.f26359b;
    }

    public boolean a0() {
        return this.f26360c != null;
    }

    public boolean b0() {
        return this.f26358a <= 0;
    }

    public void c0(Activity activity, int i10) throws IntentSender.SendIntentException {
        if (a0()) {
            PendingIntent pendingIntent = this.f26360c;
            C2608m.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0);
        }
    }

    public final String d0() {
        String str = this.f26359b;
        return str != null ? str : p292w4.a.a(this.f26358a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f26358a == status.f26358a && C2607l.a(this.f26359b, status.f26359b) && C2607l.a(this.f26360c, status.f26360c) && C2607l.a(this.f26361d, status.f26361d);
    }

    public com.google.android.gms.common.b h() {
        return this.f26361d;
    }

    public int hashCode() {
        return C2607l.b(Integer.valueOf(this.f26358a), this.f26359b, this.f26360c, this.f26361d);
    }

    public String toString() {
        C2607l.a aVarC = C2607l.c(this);
        aVarC.a("statusCode", d0());
        aVarC.a("resolution", this.f26360c);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, Y());
        p305x4.b.u(parcel, 2, Z(), false);
        p305x4.b.s(parcel, 3, this.f26360c, i10, false);
        p305x4.b.s(parcel, 4, h(), i10, false);
        p305x4.b.b(parcel, iA);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(com.google.android.gms.common.b bVar, String str) {
        this(bVar, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(com.google.android.gms.common.b bVar, String str, int i10) {
        this(i10, str, bVar.Y(), bVar);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    @Override // p292w4.f
    public Status a() {
        return this;
    }
}
