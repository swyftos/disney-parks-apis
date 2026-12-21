package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class zzj implements Parcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzi();
    private Messenger zza;

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
    @Instrumented
    public static final class zza extends ClassLoader {
        @Override // java.lang.ClassLoader
        protected final Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            if (!"com.google.android.gms.iid.MessengerCompat".equals(str)) {
                return super.loadClass(str, z);
            }
            if (!FirebaseInstanceId.zzd()) {
                return zzj.class;
            }
            LogInstrumentation.d("FirebaseInstanceId", "Using renamed FirebaseIidMessengerCompat class");
            return zzj.class;
        }
    }

    public zzj(IBinder iBinder) {
        this.zza = new Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void zza(Message message) throws RemoteException {
        Messenger messenger = this.zza;
        messenger.getClass();
        messenger.send(message);
    }

    private final IBinder zza() {
        Messenger messenger = this.zza;
        messenger.getClass();
        return messenger.getBinder();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return zza().equals(((zzj) obj).zza());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        return zza().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Messenger messenger = this.zza;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
