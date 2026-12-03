package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface INotificationSideChannel extends IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5658a = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t5, int i5) {
            if (t5 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t5.writeToParcel(parcel, i5);
            }
        }
    }

    void f3(String str) throws RemoteException;

    void m4(String str, int i5, String str2, Notification notification) throws RemoteException;

    void t1(String str, int i5, String str2) throws RemoteException;

    public static abstract class Stub extends Binder implements INotificationSideChannel {

        private static class Proxy implements INotificationSideChannel {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f5659f;

            Proxy(IBinder iBinder) {
                this.f5659f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5659f;
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void f3(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f5658a);
                    parcelObtain.writeString(str);
                    this.f5659f.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void m4(String str, int i5, String str2, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f5658a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeString(str2);
                    a.d(parcelObtain, notification, 0);
                    this.f5659f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void t1(String str, int i5, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f5658a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeString(str2);
                    this.f5659f.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, INotificationSideChannel.f5658a);
        }

        public static INotificationSideChannel G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INotificationSideChannel.f5658a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof INotificationSideChannel)) ? new Proxy(iBinder) : (INotificationSideChannel) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            String str = INotificationSideChannel.f5658a;
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i5 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i5 == 1) {
                m4(parcel.readString(), parcel.readInt(), parcel.readString(), (Notification) a.c(parcel, Notification.CREATOR));
            } else if (i5 == 2) {
                t1(parcel.readString(), parcel.readInt(), parcel.readString());
            } else {
                if (i5 != 3) {
                    return super.onTransact(i5, parcel, parcel2, i6);
                }
                f3(parcel.readString());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    public static class Default implements INotificationSideChannel {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void f3(String str) throws RemoteException {
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void t1(String str, int i5, String str2) throws RemoteException {
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void m4(String str, int i5, String str2, Notification notification) throws RemoteException {
        }
    }
}
