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
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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

    void H3(boolean z4) throws RemoteException;

    void I3(CharSequence charSequence) throws RemoteException;

    void K1(int i5) throws RemoteException;

    void P(int i5) throws RemoteException;

    void X2(Bundle bundle) throws RemoteException;

    void o2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException;

    void p4(PlaybackStateCompat playbackStateCompat) throws RemoteException;

    void q1() throws RemoteException;

    void s1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException;

    void z(String str, Bundle bundle) throws RemoteException;

    void z3(boolean z4) throws RemoteException;

    public static class Default implements IMediaControllerCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void q1() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IMediaControllerCallback {

        private static class Proxy implements IMediaControllerCallback {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f5687f;

            Proxy(IBinder iBinder) {
                this.f5687f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5687f;
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void q1() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    this.f5687f.transact(2, parcelObtain, null, 1);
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
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            }
            if (i5 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i5) {
                case 1:
                    z(parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
                    return true;
                case 2:
                    q1();
                    return true;
                case 3:
                    p4((PlaybackStateCompat) a.b(parcel, PlaybackStateCompat.CREATOR));
                    return true;
                case 4:
                    s1((MediaMetadataCompat) a.b(parcel, MediaMetadataCompat.CREATOR));
                    return true;
                case 5:
                    F0(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    I3((CharSequence) a.b(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                    return true;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    X2((Bundle) a.b(parcel, Bundle.CREATOR));
                    return true;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    o2((ParcelableVolumeInfo) a.b(parcel, ParcelableVolumeInfo.CREATOR));
                    return true;
                case 9:
                    P(parcel.readInt());
                    return true;
                case 10:
                    H3(parcel.readInt() != 0);
                    return true;
                case 11:
                    z3(parcel.readInt() != 0);
                    return true;
                case 12:
                    K1(parcel.readInt());
                    return true;
                case 13:
                    B0();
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
