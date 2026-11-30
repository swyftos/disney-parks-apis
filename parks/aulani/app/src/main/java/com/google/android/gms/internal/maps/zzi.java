package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class zzi extends zzb implements zzh {
    public static zzh zzc(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
        if (iInterfaceQueryLocalInterface instanceof zzh) {
            return (zzh) iInterfaceQueryLocalInterface;
        }
        return new zzj(iBinder);
    }
}
