package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IUnusedAppRestrictionsBackportService extends IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f8543e = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace('$', '.');

    public static class Default implements IUnusedAppRestrictionsBackportService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void h3(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) throws RemoteException;

    public static abstract class Stub extends Binder implements IUnusedAppRestrictionsBackportService {

        private static class Proxy implements IUnusedAppRestrictionsBackportService {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f8544f;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8544f;
            }
        }

        public Stub() {
            attachInterface(this, IUnusedAppRestrictionsBackportService.f8543e);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            String str = IUnusedAppRestrictionsBackportService.f8543e;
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
            h3(IUnusedAppRestrictionsBackportCallback.Stub.G(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
