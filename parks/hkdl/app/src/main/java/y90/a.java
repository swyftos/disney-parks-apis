package y90;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import j90.b;
import j90.c;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: y90.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0076a extends b implements a {

        /* JADX INFO: renamed from: y90.a$a$a, reason: collision with other inner class name */
        public static class C0077a extends j90.a implements a {
            C0077a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // y90.a
            public final Bundle c(Bundle bundle) throws RemoteException {
                Parcel parcelY = Y();
                c.b(parcelY, bundle);
                Parcel parcelZ = Z(parcelY);
                Bundle bundle2 = (Bundle) c.a(parcelZ, Bundle.CREATOR);
                parcelZ.recycle();
                return bundle2;
            }
        }

        public static a Y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0077a(iBinder);
        }
    }

    Bundle c(Bundle bundle) throws RemoteException;
}
