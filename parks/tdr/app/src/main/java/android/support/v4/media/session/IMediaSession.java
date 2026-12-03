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
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
        public static <T extends Parcelable> void e(Parcel parcel, List<T> list, int i5) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i6 = 0; i6 < size; i6++) {
                f(parcel, list.get(i6), i5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void f(Parcel parcel, T t5, int i5) {
            if (t5 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t5.writeToParcel(parcel, i5);
            }
        }
    }

    void B2(int i5, int i6, String str) throws RemoteException;

    int D1() throws RemoteException;

    void F1(int i5) throws RemoteException;

    boolean H1() throws RemoteException;

    void J3(int i5, int i6, String str) throws RemoteException;

    void K0(String str, Bundle bundle) throws RemoteException;

    void L(long j5) throws RemoteException;

    Bundle M0() throws RemoteException;

    void M2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    void N(float f5) throws RemoteException;

    void N1(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper) throws RemoteException;

    boolean N2() throws RemoteException;

    void O2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    void O3(boolean z4) throws RemoteException;

    void P0(String str, Bundle bundle) throws RemoteException;

    PlaybackStateCompat Q() throws RemoteException;

    void Q0(String str, Bundle bundle) throws RemoteException;

    void Q1() throws RemoteException;

    void S2(String str, Bundle bundle) throws RemoteException;

    void T(int i5) throws RemoteException;

    void T0(Uri uri, Bundle bundle) throws RemoteException;

    long U() throws RemoteException;

    int W() throws RemoteException;

    void Z1(long j5) throws RemoteException;

    List<MediaSessionCompat.QueueItem> Z3() throws RemoteException;

    void b0(String str, Bundle bundle) throws RemoteException;

    void b2(boolean z4) throws RemoteException;

    void g2(int i5) throws RemoteException;

    ParcelableVolumeInfo g4() throws RemoteException;

    Bundle getExtras() throws RemoteException;

    boolean h0() throws RemoteException;

    boolean i1(KeyEvent keyEvent) throws RemoteException;

    String i2() throws RemoteException;

    CharSequence i3() throws RemoteException;

    void j0(Uri uri, Bundle bundle) throws RemoteException;

    void m() throws RemoteException;

    void next() throws RemoteException;

    void p1(RatingCompat ratingCompat, Bundle bundle) throws RemoteException;

    MediaMetadataCompat p3() throws RemoteException;

    void previous() throws RemoteException;

    void q3(IMediaControllerCallback iMediaControllerCallback) throws RemoteException;

    void r1(MediaDescriptionCompat mediaDescriptionCompat, int i5) throws RemoteException;

    String s() throws RemoteException;

    PendingIntent s0() throws RemoteException;

    void stop() throws RemoteException;

    void t() throws RemoteException;

    void t2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException;

    int v0() throws RemoteException;

    void v3() throws RemoteException;

    void x2(RatingCompat ratingCompat) throws RemoteException;

    void y() throws RemoteException;

    public static abstract class Stub extends Binder implements IMediaSession {

        private static class Proxy implements IMediaSession {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private IBinder f5688f;

            Proxy(IBinder iBinder) {
                this.f5688f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5688f;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void t2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaControllerCallback);
                    this.f5688f.transact(3, parcelObtain, parcelObtain2, 0);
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
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            }
            if (i5 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i5) {
                case 1:
                    N1(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR), (MediaSessionCompat.ResultReceiverWrapper) a.d(parcel, MediaSessionCompat.ResultReceiverWrapper.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    boolean zI1 = i1((KeyEvent) a.d(parcel, KeyEvent.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zI1 ? 1 : 0);
                    return true;
                case 3:
                    t2(IMediaControllerCallback.Stub.G(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    q3(IMediaControllerCallback.Stub.G(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    boolean zN2 = N2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zN2 ? 1 : 0);
                    return true;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    String strI2 = i2();
                    parcel2.writeNoException();
                    parcel2.writeString(strI2);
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
                    ParcelableVolumeInfo parcelableVolumeInfoG4 = g4();
                    parcel2.writeNoException();
                    a.f(parcel2, parcelableVolumeInfoG4, 1);
                    return true;
                case 11:
                    J3(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    B2(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    y();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    P0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    Q0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    T0((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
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
                    v3();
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
                    x2((RatingCompat) a.d(parcel, RatingCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    b0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    MediaMetadataCompat mediaMetadataCompatP3 = p3();
                    parcel2.writeNoException();
                    a.f(parcel2, mediaMetadataCompatP3, 1);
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
                    CharSequence charSequenceI3 = i3();
                    parcel2.writeNoException();
                    if (charSequenceI3 != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(charSequenceI3, parcel2, 1);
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
                    K0(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 35:
                    S2(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 36:
                    j0((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 37:
                    int iW = W();
                    parcel2.writeNoException();
                    parcel2.writeInt(iW);
                    return true;
                case 38:
                    boolean zH0 = h0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zH0 ? 1 : 0);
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
                    O2((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 42:
                    r1((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    M2((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 44:
                    F1(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    boolean zH1 = H1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zH1 ? 1 : 0);
                    return true;
                case 46:
                    O3(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    int iD1 = D1();
                    parcel2.writeNoException();
                    parcel2.writeInt(iD1);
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
                    Bundle bundleM0 = M0();
                    parcel2.writeNoException();
                    a.f(parcel2, bundleM0, 1);
                    return true;
                case 51:
                    p1((RatingCompat) a.d(parcel, RatingCompat.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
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

    public static class Default implements IMediaSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.media.session.IMediaSession
        public void t2(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
        }
    }
}
