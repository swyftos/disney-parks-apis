package c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f8325j = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0109a extends Binder implements a {

        /* JADX INFO: renamed from: c.a$a$a, reason: collision with other inner class name */
        private static class C0110a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f8326a;

            C0110a(IBinder iBinder) {
                this.f8326a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8326a;
            }

            @Override // c.a
            public void n(String str, int i6, String str2, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f8325j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i6);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeTypedObject(notification, 0);
                    this.f8326a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static a B(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f8325j);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0110a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }

    void n(String str, int i6, String str2, Notification notification) throws RemoteException;
}
