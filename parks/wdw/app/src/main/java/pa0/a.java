package pa0;

import aa0.b;
import aa0.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes30.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: pa0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0042a extends b implements a {

        /* JADX INFO: renamed from: pa0.a$a$a, reason: collision with other inner class name */
        public static class C0043a extends aa0.a implements a {
            C0043a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // pa0.a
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
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0043a(iBinder);
        }
    }

    Bundle c(Bundle bundle) throws RemoteException;
}
