package xa0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class w extends a implements y {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void G(String str, List list, Bundle bundle, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        parcelY.writeTypedList(list);
        v.c(parcelY, bundle);
        parcelY.writeStrongBinder(a0Var);
        Z(14, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void O(String str, Bundle bundle, Bundle bundle2, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        parcelY.writeStrongBinder(a0Var);
        Z(11, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void P(String str, Bundle bundle, Bundle bundle2, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        parcelY.writeStrongBinder(a0Var);
        Z(6, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void T(String str, Bundle bundle, Bundle bundle2, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        parcelY.writeStrongBinder(a0Var);
        Z(9, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void U(String str, Bundle bundle, Bundle bundle2, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        parcelY.writeStrongBinder(a0Var);
        Z(7, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void V(String str, Bundle bundle, Bundle bundle2, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        v.c(parcelY, bundle2);
        parcelY.writeStrongBinder(a0Var);
        Z(13, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void m(String str, Bundle bundle, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        parcelY.writeStrongBinder(a0Var);
        Z(5, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void o(String str, Bundle bundle, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        v.c(parcelY, bundle);
        parcelY.writeStrongBinder(a0Var);
        Z(10, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void q(String str, List list, Bundle bundle, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        parcelY.writeTypedList(list);
        v.c(parcelY, bundle);
        parcelY.writeStrongBinder(a0Var);
        Z(2, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa0.y
    public final void t(String str, List list, Bundle bundle, a0 a0Var) throws RemoteException {
        Parcel parcelY = Y();
        parcelY.writeString(str);
        parcelY.writeTypedList(list);
        v.c(parcelY, bundle);
        parcelY.writeStrongBinder(a0Var);
        Z(12, parcelY);
    }
}
