package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U extends p305x4.a {
    public static final Parcelable.Creator<U> CREATOR = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f31980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f31981b;

    public U(Bundle bundle) {
        this.f31980a = bundle;
    }

    @Deprecated
    public String X() {
        return this.f31980a.getString("google.to");
    }

    void Y(Intent intent) {
        intent.putExtras(this.f31980a);
    }

    public Map<String, String> h() {
        if (this.f31981b == null) {
            this.f31981b = C3240d.a.a(this.f31980a);
        }
        return this.f31981b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        V.c(this, parcel, i10);
    }
}
