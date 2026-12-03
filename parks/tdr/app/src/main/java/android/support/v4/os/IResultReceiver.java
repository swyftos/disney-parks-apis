package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IResultReceiver extends IInterface {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f5778c = "android$support$v4$os$IResultReceiver".replace('$', '.');

    public static class Default implements IResultReceiver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void H(int i5, Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IResultReceiver {

        private static class Proxy implements IResultReceiver {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f5779f;

            Proxy(IBinder iBinder) {
                this.f5779f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5779f;
            }
        }

        public Stub() {
            attachInterface(this, IResultReceiver.f5778c);
        }

        public static IResultReceiver G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IResultReceiver.f5778c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IResultReceiver)) ? new Proxy(iBinder) : (IResultReceiver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            String str = IResultReceiver.f5778c;
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i5 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i5 != 1) {
                return super.onTransact(i5, parcel, parcel2, i6);
            }
            H(parcel.readInt(), (Bundle) a.b(parcel, Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
