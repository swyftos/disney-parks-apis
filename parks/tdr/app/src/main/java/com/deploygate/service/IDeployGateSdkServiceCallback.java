package com.deploygate.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface IDeployGateSdkServiceCallback extends IInterface {

    public static class Default implements IDeployGateSdkServiceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void z(String str, Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IDeployGateSdkServiceCallback {

        private static class Proxy implements IDeployGateSdkServiceCallback {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f16147f;

            Proxy(IBinder iBinder) {
                this.f16147f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16147f;
            }
        }

        public Stub() {
            attachInterface(this, "com.deploygate.service.IDeployGateSdkServiceCallback");
        }

        public static IDeployGateSdkServiceCallback G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.deploygate.service.IDeployGateSdkServiceCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeployGateSdkServiceCallback)) ? new Proxy(iBinder) : (IDeployGateSdkServiceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i5 == 1) {
                parcel.enforceInterface("com.deploygate.service.IDeployGateSdkServiceCallback");
                z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i5 != 1598968902) {
                return super.onTransact(i5, parcel, parcel2, i6);
            }
            parcel2.writeString("com.deploygate.service.IDeployGateSdkServiceCallback");
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
