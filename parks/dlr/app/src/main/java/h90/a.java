package h90;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import s80.b;
import s80.c;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: h90.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0026a extends b implements a {

        /* JADX INFO: renamed from: h90.a$a$a, reason: collision with other inner class name */
        public static class C0027a extends s80.a implements a {
            C0027a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // h90.a
            public final Bundle c(Bundle bundle) throws RemoteException {
                Parcel parcelB = B();
                c.b(parcelB, bundle);
                Parcel parcelC = C(parcelB);
                Bundle bundle2 = (Bundle) c.a(parcelC, Bundle.CREATOR);
                parcelC.recycle();
                return bundle2;
            }
        }

        public static a B(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0027a(iBinder);
        }
    }

    Bundle c(Bundle bundle) throws RemoteException;
}
