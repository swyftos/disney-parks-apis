package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
@Instrumented
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new t0();

    @SafeParcelable.Field(id = 2)
    Bundle a;
    private Map<String, String> b;

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.a = bundle;
    }

    void b(Intent intent) {
        intent.putExtras(this.a);
    }

    public Map<String, String> getData() {
        if (this.b == null) {
            this.b = d.a.a(this.a);
        }
        return this.b;
    }

    public String getFrom() {
        return this.a.getString("from");
    }

    public String getMessageId() {
        String string = this.a.getString("google.message_id");
        return string == null ? this.a.getString("message_id") : string;
    }

    @Deprecated
    public String getTo() {
        return this.a.getString("google.to");
    }

    @KeepForSdk
    public Intent l() {
        Intent intent = new Intent();
        intent.putExtras(this.a);
        return intent;
    }

    public void writeToParcel(Parcel parcel, int i) {
        t0.c(this, parcel, i);
    }
}
