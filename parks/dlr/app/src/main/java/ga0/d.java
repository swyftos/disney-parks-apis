package ga0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // ga0.f
    public final void u(String str, Bundle bundle, h hVar) throws RemoteException {
        Parcel parcelB = B();
        parcelB.writeString(str);
        c.c(parcelB, bundle);
        c.d(parcelB, hVar);
        C(2, parcelB);
    }
}
