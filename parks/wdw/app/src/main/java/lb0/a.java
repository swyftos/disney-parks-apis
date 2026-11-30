package lb0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.playcore_age_signals.zza;
import com.google.android.gms.internal.playcore_age_signals.zzb;
import com.google.android.gms.internal.playcore_age_signals.zzc;

/* JADX INFO: loaded from: classes30.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: lb0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0040a extends zzb implements a {

        /* JADX INFO: renamed from: lb0.a$a$a, reason: collision with other inner class name */
        public static class C0041a extends zza implements a {
            C0041a(IBinder iBinder) {
                super(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
            }

            @Override // lb0.a
            public void y(String str, Bundle bundle, b bVar) throws RemoteException {
                Parcel parcelZza = zza();
                parcelZza.writeString(str);
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, bVar);
                zzb(1, parcelZza);
            }
        }

        public static a B(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0041a(iBinder);
        }
    }

    void y(String str, Bundle bundle, b bVar) throws RemoteException;
}
