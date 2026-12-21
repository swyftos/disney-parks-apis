package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean r4(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            Status status = (Status) G4.a.a(parcel, Status.CREATOR);
            p318y4.b bVar = (p318y4.b) G4.a.a(parcel, p318y4.b.CREATOR);
            G4.a.b(parcel);
            l2(status, bVar);
        } else if (i10 == 2) {
            Status status2 = (Status) G4.a.a(parcel, Status.CREATOR);
            p318y4.g gVar = (p318y4.g) G4.a.a(parcel, p318y4.g.CREATOR);
            G4.a.b(parcel);
            h2(status2, gVar);
        } else if (i10 == 3) {
            Status status3 = (Status) G4.a.a(parcel, Status.CREATOR);
            p318y4.e eVar = (p318y4.e) G4.a.a(parcel, p318y4.e.CREATOR);
            G4.a.b(parcel);
            m4(status3, eVar);
        } else {
            if (i10 != 4) {
                return false;
            }
            Status status4 = (Status) G4.a.a(parcel, Status.CREATOR);
            G4.a.b(parcel);
            d4(status4);
        }
        return true;
    }
}
