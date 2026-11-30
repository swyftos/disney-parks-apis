package xa0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class d0 extends a implements IInterface {
    d0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
    }

    public final void c(Bundle bundle) throws RemoteException {
        Parcel parcelY = Y();
        v.c(parcelY, bundle);
        Z(4, parcelY);
    }

    public final void d(Bundle bundle) throws RemoteException {
        Parcel parcelY = Y();
        v.c(parcelY, bundle);
        Z(3, parcelY);
    }

    public final void y(Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelY = Y();
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        Z(2, parcelY);
    }
}
