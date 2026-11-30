package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface ICustomTabsService extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements ICustomTabsService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String r1, Bundle r2) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback r1, Uri r2, Bundle r3, List<Bundle> r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newAuthTabSession(IAuthTabCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback r1) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback r1, String r2, Bundle r3) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetch(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetchWithMultipleUrls(ICustomTabsCallback r1, List<Uri> r2, Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback r1, Uri r2, int r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback r1, Uri r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback r1, IBinder r2, Bundle r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback r1, int r2, Uri r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long r1) throws RemoteException {
            return false;
        }

        public Default() {
        }
    }

    public static abstract class Stub extends Binder implements ICustomTabsService {
        static final int TRANSACTION_extraCommand = 5;
        static final int TRANSACTION_isEngagementSignalsApiAvailable = 13;
        static final int TRANSACTION_mayLaunchUrl = 4;
        static final int TRANSACTION_newAuthTabSession = 18;
        static final int TRANSACTION_newSession = 3;
        static final int TRANSACTION_newSessionWithExtras = 10;
        static final int TRANSACTION_postMessage = 8;
        static final int TRANSACTION_prefetch = 15;
        static final int TRANSACTION_prefetchWithMultipleUrls = 16;
        static final int TRANSACTION_receiveFile = 12;
        static final int TRANSACTION_requestPostMessageChannel = 7;
        static final int TRANSACTION_requestPostMessageChannelWithExtras = 11;
        static final int TRANSACTION_setEngagementSignalsCallback = 14;
        static final int TRANSACTION_updateVisuals = 6;
        static final int TRANSACTION_validateRelationship = 9;
        static final int TRANSACTION_warmup = 2;

        private static class Proxy implements ICustomTabsService {
            private IBinder mRemote;

            Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean warmup(long r4) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeLong(r4);     // Catch: Throwable -> L8
                boolean r5 = false;
                this.mRemote.transact(2, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r5 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r5;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newSession(ICustomTabsCallback r4) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r2 = false;
                this.mRemote.transact(3, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r2 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r2;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newSessionWithExtras(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(10, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean mayLaunchUrl(ICustomTabsCallback r4, Uri r5, Bundle r6, List<Bundle> r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r8 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L8
                _Parcel.access$200(r0, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(4, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r8;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public void prefetch(ICustomTabsCallback r4, Uri r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(15, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public void prefetchWithMultipleUrls(ICustomTabsCallback r4, List<Uri> r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L6
                _Parcel.access$200(r0, r5, 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(16, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public Bundle extraCommand(String r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                Bundle r3 = (Bundle) _Parcel.access$000(r1, Bundle.CREATOR);     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r3;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean updateVisuals(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(6, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean requestPostMessageChannel(ICustomTabsCallback r4, Uri r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(7, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r4, Uri r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(11, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r7;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public int postMessage(ICustomTabsCallback r4, String r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(8, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                int r3 = r1.readInt();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r3;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean validateRelationship(ICustomTabsCallback r4, int r5, Uri r6, Bundle r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r0.writeInt(r5);     // Catch: Throwable -> L8
                boolean r8 = false;
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r0, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(9, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r8;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean receiveFile(ICustomTabsCallback r4, Uri r5, int r6, Bundle r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r8 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                r0.writeInt(r6);     // Catch: Throwable -> L8
                _Parcel.access$100(r0, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(12, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r8;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(13, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean setEngagementSignalsCallback(ICustomTabsCallback r4, IBinder r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r0.writeStrongBinder(r5);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r0, r6, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(14, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r7;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newAuthTabSession(IAuthTabCallback r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(DESCRIPTOR);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                _Parcel.access$100(r0, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(18, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICustomTabsService asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface(DESCRIPTOR);
            if (r0 == null) goto L12;
            if ((r0 instanceof ICustomTabsService) == false) goto L12;
            return (ICustomTabsService) r0;
        L12:
            return new Proxy(r2);
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r0);
            return true;
        L11:
            switch(r4) {
                case 2: goto L29;
                case 3: goto L28;
                case 4: goto L27;
                case 5: goto L26;
                case 6: goto L25;
                case 7: goto L24;
                case 8: goto L23;
                case 9: goto L22;
                case 10: goto L21;
                case 11: goto L20;
                case 12: goto L19;
                case 13: goto L18;
                case 14: goto L17;
                case 15: goto L16;
                case 16: goto L15;
                case 17: goto L13;
                case 18: goto L14;
                default: goto L13;
            };
        L14:
            boolean r3 = newAuthTabSession(IAuthTabCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r3 ? 1 : 0);
        L30:
            return true;
        L15:
            prefetchWithMultipleUrls(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.createTypedArrayList(Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L30
        L16:
            prefetch(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L30
        L17:
            boolean r8 = setEngagementSignalsCallback(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readStrongBinder(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r8 ? 1 : 0);
            goto L30
        L18:
            boolean r9 = isEngagementSignalsApiAvailable(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r9 ? 1 : 0);
            goto L30
        L19:
            boolean r10 = receiveFile(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), r5.readInt(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r10 ? 1 : 0);
            goto L30
        L20:
            boolean r11 = requestPostMessageChannelWithExtras(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r11 ? 1 : 0);
            goto L30
        L21:
            boolean r12 = newSessionWithExtras(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r12 ? 1 : 0);
            goto L30
        L22:
            boolean r13 = validateRelationship(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readInt(), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r13 ? 1 : 0);
            goto L30
        L23:
            int r14 = postMessage(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r14);
            goto L30
        L24:
            boolean r15 = requestPostMessageChannel(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR));
            r6.writeNoException();
            r6.writeInt(r15 ? 1 : 0);
            goto L30
        L25:
            boolean r16 = updateVisuals(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r16 ? 1 : 0);
            goto L30
        L26:
            Bundle r17 = extraCommand(r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            _Parcel.access$100(r6, r17, 1);
            goto L30
        L27:
            boolean r18 = mayLaunchUrl(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR), r5.createTypedArrayList(Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r18 ? 1 : 0);
            goto L30
        L28:
            boolean r19 = newSession(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            r6.writeInt(r19 ? 1 : 0);
            goto L30
        L29:
            boolean r20 = warmup(r5.readLong());
            r6.writeNoException();
            r6.writeInt(r20 ? 1 : 0);
            goto L30
        L13:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    public static class _Parcel {
        public _Parcel() {
        }

        static /* synthetic */ Object access$000(Parcel r0, Parcelable.Creator r1) {
            return readTypedObject(r0, r1);
        }

        static /* synthetic */ void access$100(Parcel r0, Parcelable r1, int r2) {
            writeTypedObject(r0, r1, r2);
        }

        static /* synthetic */ void access$200(Parcel r0, List r1, int r2) {
            writeTypedList(r0, r1, r2);
        }

        private static <T> T readTypedObject(Parcel r1, Parcelable.Creator<T> r2) {
            if (r1.readInt() != 0) goto L5;
            return null;
        L5:
            return r2.createFromParcel(r1);
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel r1, T r2, int r3) {
            if (r2 == null) goto L5;
            r1.writeInt(1);
            r2.writeToParcel(r1, r3);
            return;
        L5:
            r1.writeInt(0);
        }

        private static <T extends Parcelable> void writeTypedList(Parcel r3, List<T> r4, int r5) {
            if (r4 != null) goto L5;
            r3.writeInt(-1);
            return;
        L5:
            int r0 = r4.size();
            r3.writeInt(r0);
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L8;
            writeTypedObject(r3, r4.get(r1), r5);
            r1 = r1 + 1;
            goto L6
        }
    }

    Bundle extraCommand(String r1, Bundle r2) throws RemoteException;

    boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r1, Bundle r2) throws RemoteException;

    boolean mayLaunchUrl(ICustomTabsCallback r1, Uri r2, Bundle r3, List<Bundle> r4) throws RemoteException;

    boolean newAuthTabSession(IAuthTabCallback r1, Bundle r2) throws RemoteException;

    boolean newSession(ICustomTabsCallback r1) throws RemoteException;

    boolean newSessionWithExtras(ICustomTabsCallback r1, Bundle r2) throws RemoteException;

    int postMessage(ICustomTabsCallback r1, String r2, Bundle r3) throws RemoteException;

    void prefetch(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException;

    void prefetchWithMultipleUrls(ICustomTabsCallback r1, List<Uri> r2, Bundle r3) throws RemoteException;

    boolean receiveFile(ICustomTabsCallback r1, Uri r2, int r3, Bundle r4) throws RemoteException;

    boolean requestPostMessageChannel(ICustomTabsCallback r1, Uri r2) throws RemoteException;

    boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException;

    boolean setEngagementSignalsCallback(ICustomTabsCallback r1, IBinder r2, Bundle r3) throws RemoteException;

    boolean updateVisuals(ICustomTabsCallback r1, Bundle r2) throws RemoteException;

    boolean validateRelationship(ICustomTabsCallback r1, int r2, Uri r3, Bundle r4) throws RemoteException;

    boolean warmup(long r1) throws RemoteException;

    static {
        DESCRIPTOR = "android$support$customtabs$ICustomTabsService".replace('$', '.');
    }
}
