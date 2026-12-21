package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.cloudmessaging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2562a extends p305x4.a {
    public static final Parcelable.Creator<C2562a> CREATOR = new C2565d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Intent f26288a;

    public C2562a(Intent intent) {
        this.f26288a = intent;
    }

    public String X() {
        String stringExtra = this.f26288a.getStringExtra("google.message_id");
        return stringExtra == null ? this.f26288a.getStringExtra("message_id") : stringExtra;
    }

    final Integer Y() {
        if (this.f26288a.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f26288a.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    public Intent h() {
        return this.f26288a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, this.f26288a, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
