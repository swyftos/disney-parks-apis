package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IWorkManagerImpl extends IInterface {

    public static class Default implements IWorkManagerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void D3(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void k2(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void k4(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void m0(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void p2(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void t0(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void x0(IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    void y1(String str, IWorkManagerImplCallback iWorkManagerImplCallback) throws RemoteException;

    public static abstract class Stub extends Binder implements IWorkManagerImpl {

        private static class Proxy implements IWorkManagerImpl {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f13092f;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13092f;
            }
        }

        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IWorkManagerImpl");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i5 == 1598968902) {
                parcel2.writeString("androidx.work.multiprocess.IWorkManagerImpl");
                return true;
            }
            switch (i5) {
                case 1:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    t0(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 2:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    p2(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    y1(parcel.readString(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case 4:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    k4(parcel.readString(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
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
                    D3(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    k2(parcel.createByteArray(), IWorkManagerImplCallback.Stub.G(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i5, parcel, parcel2, i6);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
