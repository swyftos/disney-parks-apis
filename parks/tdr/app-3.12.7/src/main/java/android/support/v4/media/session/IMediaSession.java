package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface IMediaSession extends IInterface {

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T d(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void e(Parcel parcel, List<T> list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                f(parcel, list.get(i11), i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void f(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    int C1() throws RemoteException;

    void D2(int i10, int i11, String str) throws RemoteException;

    void E1(int i10) throws RemoteException;

    boolean G1() throws RemoteException;

    void I3(int i10, int i11, String str) throws RemoteException;

    void J0(String str, Bundle bundle) throws RemoteException;

    void L(long j10) throws RemoteException;

    Bundle L0() throws RemoteException;

    void N(float f10) throws RemoteException;

    void N1(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper) throws RemoteException;

    void N2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    void O0(String str, Bundle bundle) throws RemoteException;

    boolean O2() throws RemoteException;

    void P0(String str, Bundle bundle) throws RemoteException;

    void P2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    void P3(boolean z10) throws RemoteException;

    PlaybackStateCompat Q() throws RemoteException;

    void Q1() throws RemoteException;

    void S0(Uri uri, Bundle bundle) throws RemoteException;

    void T(int i10) throws RemoteException;

    void T2(String str, Bundle bundle) throws RemoteException;

    long U() throws RemoteException;

    int W() throws RemoteException;

    void Z1(long j10) throws RemoteException;

    List<MediaSessionCompat.QueueItem> Z3() throws RemoteException;

    void b0(String str, Bundle bundle) throws RemoteException;

    void b2(boolean z10) throws RemoteException;

    ParcelableVolumeInfo f4() throws RemoteException;

    void g2(int i10) throws RemoteException;

    Bundle getExtras() throws RemoteException;

    boolean h1(KeyEvent keyEvent) throws RemoteException;

    CharSequence h3() throws RemoteException;

    boolean i0() throws RemoteException;

    String j2() throws RemoteException;

    void k0(Uri uri, Bundle bundle) throws RemoteException;

    void m() throws RemoteException;

    void next() throws RemoteException;

    void o1(RatingCompat ratingCompat, Bundle bundle) throws RemoteException;

    MediaMetadataCompat o3() throws RemoteException;

    void p3(IMediaControllerCallback iMediaControllerCallback) throws RemoteException;

    void previous() throws RemoteException;

    void q1(MediaDescriptionCompat mediaDescriptionCompat, int i10) throws RemoteException;

    String s() throws RemoteException;

    PendingIntent s0() throws RemoteException;

    void stop() throws RemoteException;

    void t() throws RemoteException;

    void u3() throws RemoteException;

    int v0() throws RemoteException;

    void v2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException;

    void y() throws RemoteException;

    void z2(RatingCompat ratingCompat) throws RemoteException;

    public static abstract class Stub extends Binder implements IMediaSession {

        private static class Proxy implements IMediaSession {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f15040f;

            Proxy(IBinder iBinder) {
                this.f15040f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15040f;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void v2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaControllerCallback);
                    this.f15040f.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        public static IMediaSession G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new Proxy(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    N1(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR), (MediaSessionCompat.ResultReceiverWrapper) a.d(parcel, MediaSessionCompat.ResultReceiverWrapper.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    boolean zH1 = h1((KeyEvent) a.d(parcel, KeyEvent.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zH1 ? 1 : 0);
                    return true;
                case 3:
                    v2(IMediaControllerCallback.Stub.G(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    p3(IMediaControllerCallback.Stub.G(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    boolean zO2 = O2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zO2 ? 1 : 0);
                    return true;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    String strJ2 = j2();
                    parcel2.writeNoException();
                    parcel2.writeString(strJ2);
                    return true;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    String strS = s();
                    parcel2.writeNoException();
                    parcel2.writeString(strS);
                    return true;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    PendingIntent pendingIntentS0 = s0();
                    parcel2.writeNoException();
                    a.f(parcel2, pendingIntentS0, 1);
                    return true;
                case 9:
                    long jU = U();
                    parcel2.writeNoException();
                    parcel2.writeLong(jU);
                    return true;
                case 10:
                    ParcelableVolumeInfo parcelableVolumeInfoF4 = f4();
                    parcel2.writeNoException();
                    a.f(parcel2, parcelableVolumeInfoF4, 1);
                    return true;
                case 11:
                    I3(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    D2(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    y();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    O0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    P0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    S0((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    Z1(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    m();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    stop();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    next();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    previous();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    u3();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    Q1();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    L(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    z2((RatingCompat) a.d(parcel, RatingCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    b0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    MediaMetadataCompat mediaMetadataCompatO3 = o3();
                    parcel2.writeNoException();
                    a.f(parcel2, mediaMetadataCompatO3, 1);
                    return true;
                case 28:
                    PlaybackStateCompat playbackStateCompatQ = Q();
                    parcel2.writeNoException();
                    a.f(parcel2, playbackStateCompatQ, 1);
                    return true;
                case 29:
                    List<MediaSessionCompat.QueueItem> listZ3 = Z3();
                    parcel2.writeNoException();
                    a.e(parcel2, listZ3, 1);
                    return true;
                case 30:
                    CharSequence charSequenceH3 = h3();
                    parcel2.writeNoException();
                    if (charSequenceH3 != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(charSequenceH3, parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 31:
                    Bundle extras = getExtras();
                    parcel2.writeNoException();
                    a.f(parcel2, extras, 1);
                    return true;
                case 32:
                    int iV0 = v0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iV0);
                    return true;
                case 33:
                    t();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    J0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 35:
                    T2(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 36:
                    k0((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 37:
                    int iW = W();
                    parcel2.writeNoException();
                    parcel2.writeInt(iW);
                    return true;
                case 38:
                    boolean zI0 = i0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zI0 ? 1 : 0);
                    return true;
                case 39:
                    T(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    b2(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 41:
                    P2((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 42:
                    q1((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    N2((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 44:
                    E1(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    boolean zG1 = G1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zG1 ? 1 : 0);
                    return true;
                case 46:
                    P3(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    int iC1 = C1();
                    parcel2.writeNoException();
                    parcel2.writeInt(iC1);
                    return true;
                case 48:
                    g2(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 49:
                    N(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    Bundle bundleL0 = L0();
                    parcel2.writeNoException();
                    a.f(parcel2, bundleL0, 1);
                    return true;
                case 51:
                    o1((RatingCompat) a.d(parcel, RatingCompat.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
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

    public static class Default implements IMediaSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.media.session.IMediaSession
        public void v2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
        }
    }
}
