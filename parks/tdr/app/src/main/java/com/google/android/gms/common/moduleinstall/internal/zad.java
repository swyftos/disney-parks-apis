package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean r4(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            Status status = (Status) H4.a.a(parcel, Status.CREATOR);
            p078z4.b bVar = (p078z4.b) H4.a.a(parcel, p078z4.b.CREATOR);
            H4.a.b(parcel);
            l0(status, bVar);
        } else if (i == 2) {
            Status status2 = (Status) H4.a.a(parcel, Status.CREATOR);
            p078z4.g gVar = (p078z4.g) H4.a.a(parcel, p078z4.g.CREATOR);
            H4.a.b(parcel);
            B3(status2, gVar);
        } else if (i == 3) {
            Status status3 = (Status) H4.a.a(parcel, Status.CREATOR);
            p078z4.e eVar = (p078z4.e) H4.a.a(parcel, p078z4.e.CREATOR);
            H4.a.b(parcel);
            W3(status3, eVar);
        } else {
            if (i != 4) {
                return false;
            }
            Status status4 = (Status) H4.a.a(parcel, Status.CREATOR);
            H4.a.b(parcel);
            e4(status4);
        }
        return true;
    }
}
