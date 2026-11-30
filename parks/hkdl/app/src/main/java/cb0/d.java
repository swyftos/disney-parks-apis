package cb0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // cb0.f
    public final void e(String str, Bundle bundle, h hVar) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        c.c(parcelY, bundle);
        c.d(parcelY, hVar);
        Z(2, parcelY);
    }
}
