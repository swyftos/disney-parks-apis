package ua0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.playcore_age_signals.zza;
import com.google.android.gms.internal.playcore_age_signals.zzb;
import com.google.android.gms.internal.playcore_age_signals.zzc;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: ua0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0003a extends zzb implements a {

        /* JADX INFO: renamed from: ua0.a$a$a, reason: collision with other inner class name */
        public static class C0004a extends zza implements a {
            C0004a(IBinder iBinder) {
                super(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
            }

            @Override // ua0.a
            public void r(String str, Bundle bundle, b bVar) throws RemoteException {
                Parcel parcelZza = zza();
                parcelZza.writeString(str);
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, bVar);
                zzb(1, parcelZza);
            }
        }

        public static a Y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0004a(iBinder);
        }
    }

    void r(String str, Bundle bundle, b bVar) throws RemoteException;
}
