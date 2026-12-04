package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U extends p074y4.a {
    public static final Parcelable.Creator<U> CREATOR = new V();
    Bundle a;
    private Map<String, String> b;

    public U(Bundle bundle) {
        this.a = bundle;
    }

    @Deprecated
    public String X() {
        return this.a.getString("google.to");
    }

    void Y(Intent intent) {
        intent.putExtras(this.a);
    }

    public Map<String, String> h() {
        if (this.b == null) {
            this.b = C1451d.a.a(this.a);
        }
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        V.c(this, parcel, i);
    }
}
