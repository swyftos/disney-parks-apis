package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.util.List;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface IMediaControllerCallback extends IInterface {

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void B0() throws RemoteException;

    void F0(List<MediaSessionCompat.QueueItem> list) throws RemoteException;

    void G3(boolean z10) throws RemoteException;

    void H3(CharSequence charSequence) throws RemoteException;

    void J1(int i10) throws RemoteException;

    void P(int i10) throws RemoteException;

    void Y2(Bundle bundle) throws RemoteException;

    void p1() throws RemoteException;

    void p4(PlaybackStateCompat playbackStateCompat) throws RemoteException;

    void q2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException;

    void r1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException;

    void z(String str, Bundle bundle) throws RemoteException;

    void z3(boolean z10) throws RemoteException;

    public static class Default implements IMediaControllerCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void p1() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IMediaControllerCallback {

        private static class Proxy implements IMediaControllerCallback {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f15039f;

            Proxy(IBinder iBinder) {
                this.f15039f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15039f;
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void p1() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    this.f15039f.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        public static IMediaControllerCallback G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaControllerCallback)) ? new Proxy(iBinder) : (IMediaControllerCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    z(parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
                    return true;
                case 2:
                    p1();
                    return true;
                case 3:
                    p4((PlaybackStateCompat) a.b(parcel, PlaybackStateCompat.CREATOR));
                    return true;
                case 4:
                    r1((MediaMetadataCompat) a.b(parcel, MediaMetadataCompat.CREATOR));
                    return true;
                case 5:
                    F0(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    H3((CharSequence) a.b(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                    return true;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    Y2((Bundle) a.b(parcel, Bundle.CREATOR));
                    return true;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    q2((ParcelableVolumeInfo) a.b(parcel, ParcelableVolumeInfo.CREATOR));
                    return true;
                case 9:
                    P(parcel.readInt());
                    return true;
                case 10:
                    G3(parcel.readInt() != 0);
                    return true;
                case 11:
                    z3(parcel.readInt() != 0);
                    return true;
                case 12:
                    J1(parcel.readInt());
                    return true;
                case 13:
                    B0();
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
