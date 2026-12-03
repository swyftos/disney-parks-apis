package com.deploygate.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IDeployGateSdkService extends IInterface {
    void U0(IDeployGateSdkServiceCallback iDeployGateSdkServiceCallback, String str, Bundle bundle) throws RemoteException;

    void n2(String str, String str2, Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IDeployGateSdkService {

        private static class Proxy implements IDeployGateSdkService {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static IDeployGateSdkService f16145g;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f16146f;

            Proxy(IBinder iBinder) {
                this.f16146f = iBinder;
            }

            @Override // com.deploygate.service.IDeployGateSdkService
            public void U0(IDeployGateSdkServiceCallback iDeployGateSdkServiceCallback, String str, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.deploygate.service.IDeployGateSdkService");
                    parcelObtain.writeStrongBinder(iDeployGateSdkServiceCallback != null ? iDeployGateSdkServiceCallback.asBinder() : null);
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f16146f.transact(1, parcelObtain, parcelObtain2, 0) || Stub.S() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.S().U0(iDeployGateSdkServiceCallback, str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16146f;
            }

            @Override // com.deploygate.service.IDeployGateSdkService
            public void n2(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.deploygate.service.IDeployGateSdkService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f16146f.transact(2, parcelObtain, parcelObtain2, 0) || Stub.S() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.S().n2(str, str2, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.deploygate.service.IDeployGateSdkService");
        }

        public static IDeployGateSdkService G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.deploygate.service.IDeployGateSdkService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeployGateSdkService)) ? new Proxy(iBinder) : (IDeployGateSdkService) iInterfaceQueryLocalInterface;
        }

        public static IDeployGateSdkService S() {
            return Proxy.f16145g;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i5 == 1) {
                parcel.enforceInterface("com.deploygate.service.IDeployGateSdkService");
                U0(IDeployGateSdkServiceCallback.Stub.G(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i5 != 2) {
                if (i5 != 1598968902) {
                    return super.onTransact(i5, parcel, parcel2, i6);
                }
                parcel2.writeString("com.deploygate.service.IDeployGateSdkService");
                return true;
            }
            parcel.enforceInterface("com.deploygate.service.IDeployGateSdkService");
            n2(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    public static class Default implements IDeployGateSdkService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.deploygate.service.IDeployGateSdkService
        public void U0(IDeployGateSdkServiceCallback iDeployGateSdkServiceCallback, String str, Bundle bundle) throws RemoteException {
        }

        @Override // com.deploygate.service.IDeployGateSdkService
        public void n2(String str, String str2, Bundle bundle) throws RemoteException {
        }
    }
}
