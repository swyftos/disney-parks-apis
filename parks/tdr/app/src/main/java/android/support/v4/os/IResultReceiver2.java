package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IResultReceiver2 extends IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5780b = "android$support$v4$os$IResultReceiver2".replace('$', '.');

    public static class Default implements IResultReceiver2 {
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

    public static abstract class Stub extends Binder implements IResultReceiver2 {

        private static class Proxy implements IResultReceiver2 {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f5781f;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5781f;
            }
        }

        public Stub() {
            attachInterface(this, IResultReceiver2.f5780b);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            String str = IResultReceiver2.f5780b;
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
