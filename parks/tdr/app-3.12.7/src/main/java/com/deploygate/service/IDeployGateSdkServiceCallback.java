package com.deploygate.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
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
            private IBinder f25625f;

            Proxy(IBinder iBinder) {
                this.f25625f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25625f;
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
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface("com.deploygate.service.IDeployGateSdkServiceCallback");
                z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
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
