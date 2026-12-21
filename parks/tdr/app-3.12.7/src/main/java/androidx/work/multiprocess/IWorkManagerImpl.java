package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface IWorkManagerImpl extends IInterface {

    public static class Default implements IWorkManagerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void C3(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void j4(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void m0(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void m2(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void r2(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void t0(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void x0(IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void x1(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    public static abstract class Stub extends Binder implements IWorkManagerImpl {

        private static class Proxy implements IWorkManagerImpl {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f22444f;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f22444f;
            }
        }

        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IWorkManagerImpl");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.work.multiprocess.IWorkManagerImpl");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    t0(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 2:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    r2(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    x1(parcel.readString(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 4:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    j4(parcel.readString(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 5:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m0(parcel.readString(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    x0(IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    C3(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m2(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
