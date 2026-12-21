package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Messenger f26309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IMessengerCompat f26310b;

    public l(IBinder iBinder) {
        this.f26309a = new Messenger(iBinder);
    }

    public final IBinder a() {
        Messenger messenger = this.f26309a;
        return messenger != null ? messenger.getBinder() : this.f26310b.asBinder();
    }

    public final void b(Message message) throws RemoteException {
        Messenger messenger = this.f26309a;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f26310b.R2(message);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return a().equals(((l) obj).a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Messenger messenger = this.f26309a;
        if (messenger != null) {
            parcel.writeStrongBinder(messenger.getBinder());
        } else {
            parcel.writeStrongBinder(this.f26310b.asBinder());
        }
    }
}
