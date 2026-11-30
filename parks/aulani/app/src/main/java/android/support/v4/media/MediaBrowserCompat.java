package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class MediaBrowserCompat {
    public static final String CUSTOM_ACTION_DOWNLOAD = "android.support.v4.media.action.DOWNLOAD";
    public static final String CUSTOM_ACTION_REMOVE_DOWNLOADED_FILE = "android.support.v4.media.action.REMOVE_DOWNLOADED_FILE";
    static final boolean DEBUG = false;
    public static final String EXTRA_DOWNLOAD_PROGRESS = "android.media.browse.extra.DOWNLOAD_PROGRESS";
    public static final String EXTRA_MEDIA_ID = "android.media.browse.extra.MEDIA_ID";
    public static final String EXTRA_PAGE = "android.media.browse.extra.PAGE";
    public static final String EXTRA_PAGE_SIZE = "android.media.browse.extra.PAGE_SIZE";
    static final String TAG = "MediaBrowserCompat";
    private final MediaBrowserImpl mImpl;

    private static class Api21Impl {
        private Api21Impl() {
        }

        static MediaDescription getDescription(MediaBrowser.MediaItem r0) {
            return r0.getDescription();
        }

        static int getFlags(MediaBrowser.MediaItem r0) {
            return r0.getFlags();
        }
    }

    private static class CallbackHandler extends Handler {
        private final WeakReference<MediaBrowserServiceCallbackImpl> mCallbackImplRef;
        private WeakReference<Messenger> mCallbacksMessengerRef;

        CallbackHandler(MediaBrowserServiceCallbackImpl r2) {
            this.mCallbackImplRef = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r12) {
            WeakReference<Messenger> r3 = this.mCallbacksMessengerRef;
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.get() != null) goto L7;
            return;
        L7:
            if (this.mCallbackImplRef.get() == null) goto L33;
            Bundle r4 = r12.getData();
            MediaSessionCompat.ensureClassLoader(r4);
            MediaBrowserServiceCallbackImpl r5 = this.mCallbackImplRef.get();
            Messenger r6 = this.mCallbacksMessengerRef.get();
            int r7 = r12.what;     // Catch: BadParcelableException -> L25
            if (r7 != 1) goto L14;
            Bundle r1 = r4.getBundle("data_root_hints");     // Catch: BadParcelableException -> L25
            MediaSessionCompat.ensureClassLoader(r1);     // Catch: BadParcelableException -> L25
            r5.onServiceConnected(r6, r4.getString("data_media_item_id"), (MediaSessionCompat.Token) r4.getParcelable("data_media_session_token"), r1);     // Catch: BadParcelableException -> L25
            return;
        L14:
            if (r7 != 2) goto L16;
            r5.onConnectionFailed(r6);     // Catch: BadParcelableException -> L25
            return;
        L16:
            if (r7 == 3) goto L19;
            Log.w(MediaBrowserCompat.TAG, "Unhandled message: " + r12 + "\n  Client version: 1\n  Service version: " + r12.arg1);     // Catch: BadParcelableException -> L25
            return;
        L19:
            Bundle r9 = r4.getBundle("data_options");     // Catch: BadParcelableException -> L25
            MediaSessionCompat.ensureClassLoader(r9);     // Catch: BadParcelableException -> L25
            Bundle r10 = r4.getBundle("data_notify_children_changed_options");     // Catch: BadParcelableException -> L25
            MediaSessionCompat.ensureClassLoader(r10);     // Catch: BadParcelableException -> L25
            r5.onLoadChildren(r6, r4.getString("data_media_item_id"), r4.getParcelableArrayList("data_media_item_list"), r9, r10);     // Catch: BadParcelableException -> L25
            return;
        L25:
            Log.e(MediaBrowserCompat.TAG, "Could not unparcel the data.");
            if (r12.what != 1) goto L32;
            r5.onConnectionFailed(r6);
            return;
        L32:
            return;
        }

        void setCallbacksMessenger(Messenger r2) {
            this.mCallbacksMessengerRef = new WeakReference(r2);
        }
    }

    public static class ConnectionCallback {
        final MediaBrowser.ConnectionCallback mConnectionCallbackFwk;
        ConnectionCallbackInternal mConnectionCallbackInternal;

        private class ConnectionCallbackApi21 extends MediaBrowser.ConnectionCallback {
            final /* synthetic */ ConnectionCallback this$0;

            ConnectionCallbackApi21(ConnectionCallback r1) {
                this.this$0 = r1;
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                if (this.this$0.mConnectionCallbackInternal == null) goto L5;
                this.this$0.mConnectionCallbackInternal.onConnected();
            L5:
                this.this$0.onConnected();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                if (this.this$0.mConnectionCallbackInternal == null) goto L5;
                this.this$0.mConnectionCallbackInternal.onConnectionSuspended();
            L5:
                this.this$0.onConnectionSuspended();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                if (this.this$0.mConnectionCallbackInternal == null) goto L5;
                this.this$0.mConnectionCallbackInternal.onConnectionFailed();
            L5:
                this.this$0.onConnectionFailed();
            }
        }

        interface ConnectionCallbackInternal {
            void onConnected();

            void onConnectionFailed();

            void onConnectionSuspended();
        }

        public void onConnected() {
        }

        public void onConnectionFailed() {
        }

        public void onConnectionSuspended() {
        }

        public ConnectionCallback() {
            this.mConnectionCallbackFwk = new ConnectionCallbackApi21(this);
        }

        void setInternalConnectionCallback(ConnectionCallbackInternal r1) {
            this.mConnectionCallbackInternal = r1;
        }
    }

    public static abstract class CustomActionCallback {
        public void onError(String r1, Bundle r2, Bundle r3) {
        }

        public void onProgressUpdate(String r1, Bundle r2, Bundle r3) {
        }

        public void onResult(String r1, Bundle r2, Bundle r3) {
        }

        public CustomActionCallback() {
        }
    }

    private static class CustomActionResultReceiver extends ResultReceiver {
        private final String mAction;
        private final CustomActionCallback mCallback;
        private final Bundle mExtras;

        CustomActionResultReceiver(String r1, Bundle r2, CustomActionCallback r3, Handler r4) {
            super(r4);
            this.mAction = r1;
            this.mExtras = r2;
            this.mCallback = r3;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r3, Bundle r4) {
            if (this.mCallback != null) goto L5;
            return;
        L5:
            MediaSessionCompat.ensureClassLoader(r4);
            if (r3 == (-1)) goto L16;
            if (r3 != 0) goto L9;
            this.mCallback.onResult(this.mAction, this.mExtras, r4);
            return;
        L9:
            if (r3 == 1) goto L12;
            Log.w(MediaBrowserCompat.TAG, "Unknown result code: " + r3 + " (extras=" + this.mExtras + ", resultData=" + r4 + ")");
            return;
        L12:
            this.mCallback.onProgressUpdate(this.mAction, this.mExtras, r4);
            return;
        L16:
            this.mCallback.onError(this.mAction, this.mExtras, r4);
        }
    }

    public static abstract class ItemCallback {
        final MediaBrowser.ItemCallback mItemCallbackFwk;

        private class ItemCallbackApi23 extends MediaBrowser.ItemCallback {
            final /* synthetic */ ItemCallback this$0;

            ItemCallbackApi23(ItemCallback r1) {
                this.this$0 = r1;
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onItemLoaded(MediaBrowser.MediaItem r1) {
                this.this$0.onItemLoaded(MediaItem.fromMediaItem(r1));
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onError(String r1) {
                this.this$0.onError(r1);
            }
        }

        public void onError(String r1) {
        }

        public void onItemLoaded(MediaItem r1) {
        }

        public ItemCallback() {
            this.mItemCallbackFwk = new ItemCallbackApi23(this);
        }
    }

    private static class ItemReceiver extends ResultReceiver {
        private final ItemCallback mCallback;
        private final String mMediaId;

        ItemReceiver(String r1, ItemCallback r2, Handler r3) {
            super(r3);
            this.mMediaId = r1;
            this.mCallback = r2;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r2, Bundle r3) {
            if (r3 == null) goto L4;
            r3 = MediaSessionCompat.unparcelWithClassLoader(r3);
        L4:
            if (r2 != 0) goto L18;
            if (r3 == null) goto L18;
            if (r3.containsKey("media_item") == false) goto L18;
            Parcelable r4 = r3.getParcelable("media_item");
            if (r4 != null) goto L12;
        L16:
            this.mCallback.onItemLoaded((MediaItem) r4);
            return;
        L12:
            if ((r4 instanceof MediaItem) == true) goto L16;
            this.mCallback.onError(this.mMediaId);
            return;
        L18:
            this.mCallback.onError(this.mMediaId);
        }
    }

    interface MediaBrowserImpl {
        void connect();

        void disconnect();

        Bundle getExtras();

        void getItem(String r1, ItemCallback r2);

        Bundle getNotifyChildrenChangedOptions();

        String getRoot();

        ComponentName getServiceComponent();

        MediaSessionCompat.Token getSessionToken();

        boolean isConnected();

        void search(String r1, Bundle r2, SearchCallback r3);

        void sendCustomAction(String r1, Bundle r2, CustomActionCallback r3);

        void subscribe(String r1, Bundle r2, SubscriptionCallback r3);

        void unsubscribe(String r1, SubscriptionCallback r2);
    }

    static class MediaBrowserImplApi21 implements MediaBrowserImpl, MediaBrowserServiceCallbackImpl, ConnectionCallback.ConnectionCallbackInternal {
        protected final MediaBrowser mBrowserFwk;
        protected Messenger mCallbacksMessenger;
        final Context mContext;
        protected final CallbackHandler mHandler;
        private MediaSessionCompat.Token mMediaSessionToken;
        private Bundle mNotifyChildrenChangedOptions;
        protected final Bundle mRootHints;
        protected ServiceBinderWrapper mServiceBinderWrapper;
        protected int mServiceVersion;
        private final ArrayMap<String, Subscription> mSubscriptions;

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void onConnectionFailed() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onConnectionFailed(Messenger r1) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onServiceConnected(Messenger r1, String r2, MediaSessionCompat.Token r3, Bundle r4) {
        }

        MediaBrowserImplApi21(Context r3, ComponentName r4, ConnectionCallback r5, Bundle r6) {
            this.mHandler = new CallbackHandler(this);
            this.mSubscriptions = new ArrayMap();
            this.mContext = r3;
            if (r6 == null) goto L5;
            Bundle r0 = new Bundle(r6);
        L6:
            this.mRootHints = r0;
            r0.putInt("extra_client_version", 1);
            r0.putInt("extra_calling_pid", Process.myPid());
            r5.setInternalConnectionCallback(this);
            this.mBrowserFwk = new MediaBrowser(r3, r4, r5.mConnectionCallbackFwk, r0);
            return;
        L5:
            r0 = new Bundle();
            goto L6
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void connect() {
            this.mBrowserFwk.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void disconnect() {
            ServiceBinderWrapper r0 = this.mServiceBinderWrapper;
            if (r0 == null) goto L9;
            Messenger r1 = this.mCallbacksMessenger;
            if (r1 == null) goto L9;
            r0.unregisterCallbackMessenger(r1);     // Catch: RemoteException -> L8
        L8:
            Log.i(MediaBrowserCompat.TAG, "Remote error unregistering client messenger.");
        L9:
            this.mBrowserFwk.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public boolean isConnected() {
            return this.mBrowserFwk.isConnected();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public ComponentName getServiceComponent() {
            return this.mBrowserFwk.getServiceComponent();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public String getRoot() {
            return this.mBrowserFwk.getRoot();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getExtras() {
            return this.mBrowserFwk.getExtras();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public MediaSessionCompat.Token getSessionToken() {
            if (this.mMediaSessionToken != null) goto L6;
            this.mMediaSessionToken = MediaSessionCompat.Token.fromToken(this.mBrowserFwk.getSessionToken());
        L6:
            return this.mMediaSessionToken;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void subscribe(String r3, Bundle r4, SubscriptionCallback r5) {
            Subscription r0 = this.mSubscriptions.get(r3);
            if (r0 != null) goto L5;
            r0 = new Subscription();
            this.mSubscriptions.put(r3, r0);
        L5:
            r5.setSubscription(r0);
            if (r4 != null) goto L8;
            Bundle r6 = null;
        L9:
            r0.putCallback(r6, r5);
            ServiceBinderWrapper r1 = this.mServiceBinderWrapper;
            if (r1 != null) goto L17;
            this.mBrowserFwk.subscribe(r3, r5.mSubscriptionCallbackFwk);
            return;
        L17:
            r1.addSubscription(r3, r5.mToken, r6, this.mCallbacksMessenger);     // Catch: RemoteException -> L15
            return;
        L15:
            Log.i(MediaBrowserCompat.TAG, "Remote error subscribing media item: " + r3);
            return;
        L8:
            r6 = new Bundle(r4);
            goto L9
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void unsubscribe(String r8, SubscriptionCallback r9) {
            Subscription r0 = this.mSubscriptions.get(r8);
            if (r0 == null) goto L40;
            ServiceBinderWrapper r1 = this.mServiceBinderWrapper;
            if (r1 != null) goto L32;
            if (r9 != null) goto L9;
            this.mBrowserFwk.unsubscribe(r8);
        L28:
            if (r0.isEmpty() == true) goto L30;
            if (r9 == null) goto L30;
            return;
        L30:
            this.mSubscriptions.remove(r8);
            return;
        L9:
            List<SubscriptionCallback> r2 = r0.getCallbacks();
            List<Bundle> r3 = r0.getOptionsList();
            int r4 = r2.size() - 1;
        L10:
            if (r4 < 0) goto L16;
            if (r2.get(r4) != r9) goto L14;
            r2.remove(r4);
            r3.remove(r4);
        L14:
            r4 = r4 - 1;
            goto L10
        L16:
            if (r2.size() != 0) goto L28;
            this.mBrowserFwk.unsubscribe(r8);
            goto L28
        L32:
            if (r9 != null) goto L20;
            r1.removeSubscription(r8, null, this.mCallbacksMessenger);     // Catch: RemoteException -> L26
            goto L28
        L20:
            List<SubscriptionCallback> r5 = r0.getCallbacks();     // Catch: RemoteException -> L26
            List<Bundle> r6 = r0.getOptionsList();     // Catch: RemoteException -> L26
            int r7 = r5.size() - 1;     // Catch: RemoteException -> L26
        L21:
            if (r7 < 0) goto L28;
            if (r5.get(r7) != r9) goto L25;
            this.mServiceBinderWrapper.removeSubscription(r8, r9.mToken, this.mCallbacksMessenger);     // Catch: RemoteException -> L26
            r5.remove(r7);     // Catch: RemoteException -> L26
            r6.remove(r7);     // Catch: RemoteException -> L26
        L25:
            r7 = r7 - 1;
        L26:
            Log.d(MediaBrowserCompat.TAG, "removeSubscription failed with RemoteException parentId=" + r8);
            goto L28
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void getItem(final String r5, final ItemCallback r6) {
            if (TextUtils.isEmpty(r5) == true) goto L21;
            if (r6 == null) goto L19;
            if (this.mBrowserFwk.isConnected() == true) goto L10;
            Log.i(MediaBrowserCompat.TAG, "Not connected, unable to retrieve the MediaItem.");
            this.mHandler.post(new AnonymousClass1(this, r6, r5));
            return;
        L10:
            if (this.mServiceBinderWrapper != null) goto L22;
            this.mHandler.post(new AnonymousClass2(this, r6, r5));
            return;
        L22:
            this.mServiceBinderWrapper.getMediaItem(r5, new ItemReceiver(r5, r6, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L16
            return;
        L16:
            Log.i(MediaBrowserCompat.TAG, "Remote error getting media item: " + r5);
            this.mHandler.post(new AnonymousClass3(this, r6, r5));
            return;
        L19:
            throw new IllegalArgumentException("cb is null");
        L21:
            throw new IllegalArgumentException("mediaId is empty");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void search(final String r5, final Bundle r6, final SearchCallback r7) {
            if (isConnected() == false) goto L15;
            if (this.mServiceBinderWrapper != null) goto L16;
            Log.i(MediaBrowserCompat.TAG, "The connected service doesn't support search.");
            this.mHandler.post(new AnonymousClass4(this, r7, r5, r6));
            return;
        L16:
            this.mServiceBinderWrapper.search(r5, r6, new SearchResultReceiver(r5, r6, r7, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L11
            return;
        L11:
            e = move-exception;
            Log.i(MediaBrowserCompat.TAG, "Remote error searching items with query: " + r5, e);
            this.mHandler.post(new AnonymousClass5(this, r7, r5, r6));
            return;
        L15:
            throw new IllegalStateException("search() called while not connected");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void sendCustomAction(final String r5, final Bundle r6, final CustomActionCallback r7) {
            if (isConnected() == false) goto L18;
            if (this.mServiceBinderWrapper != null) goto L19;
            Log.i(MediaBrowserCompat.TAG, "The connected service doesn't support sendCustomAction.");
            if (r7 == null) goto L19;
            this.mHandler.post(new AnonymousClass6(this, r7, r5, r6));
        L19:
            this.mServiceBinderWrapper.sendCustomAction(r5, r6, new CustomActionResultReceiver(r5, r6, r7, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L12
            return;
        L12:
            e = move-exception;
            Log.i(MediaBrowserCompat.TAG, "Remote error sending a custom action: action=" + r5 + ", extras=" + r6, e);
            if (r7 == null) goto L21;
            this.mHandler.post(new AnonymousClass7(this, r7, r5, r6));
            return;
        L21:
            return;
        L18:
            throw new IllegalStateException("Cannot send a custom action (" + r5 + ") with extras " + r6 + " because the browser is not connected to the service.");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void onConnected() {
            Bundle r1 = this.mBrowserFwk.getExtras();     // Catch: IllegalStateException -> L16
            if (r1 == null) goto L24;
            this.mServiceVersion = r1.getInt("extra_service_version", 0);
            IBinder r2 = BundleCompat.getBinder(r1, "extra_messenger");
            if (r2 == null) goto L12;
            this.mServiceBinderWrapper = new ServiceBinderWrapper(r2, this.mRootHints);
            Messenger r3 = new Messenger(this.mHandler);
            this.mCallbacksMessenger = r3;
            this.mHandler.setCallbacksMessenger(r3);
            this.mServiceBinderWrapper.registerCallbackMessenger(this.mContext, this.mCallbacksMessenger);     // Catch: RemoteException -> L11
        L11:
            Log.i(MediaBrowserCompat.TAG, "Remote error registering client messenger.");
        L12:
            IMediaSession r0 = IMediaSession.Stub.asInterface(BundleCompat.getBinder(r1, "extra_session_binder"));
            if (r0 == null) goto L23;
            this.mMediaSessionToken = MediaSessionCompat.Token.fromToken(this.mBrowserFwk.getSessionToken(), r0);
            return;
        L23:
            return;
        L24:
            return;
        L16:
            e = move-exception;
            Log.e(MediaBrowserCompat.TAG, "Unexpected IllegalStateException", e);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void onConnectionSuspended() {
            this.mServiceBinderWrapper = null;
            this.mCallbacksMessenger = null;
            this.mMediaSessionToken = null;
            this.mHandler.setCallbacksMessenger(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onLoadChildren(Messenger r2, String r3, List<MediaItem> r4, Bundle r5, Bundle r6) {
            if (this.mCallbacksMessenger != r2) goto L27;
            Subscription r7 = this.mSubscriptions.get(r3);
            if (r7 == null) goto L8;
            SubscriptionCallback r8 = r7.getCallback(r5);
            if (r8 != null) goto L14;
            return;
        L14:
            if (r5 != null) goto L20;
            if (r4 != null) goto L18;
            r8.onError(r3);
            return;
        L18:
            this.mNotifyChildrenChangedOptions = r6;
            r8.onChildrenLoaded(r3, r4);
            this.mNotifyChildrenChangedOptions = null;
            return;
        L20:
            if (r4 != null) goto L23;
            r8.onError(r3, r5);
            return;
        L23:
            this.mNotifyChildrenChangedOptions = r6;
            r8.onChildrenLoaded(r3, r4, r5);
            this.mNotifyChildrenChangedOptions = null;
            return;
        L8:
            if (MediaBrowserCompat.DEBUG == false) goto L25;
            Log.d(MediaBrowserCompat.TAG, "onLoadChildren for id that isn't subscribed id=" + r3);
            return;
        L25:
            return;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getNotifyChildrenChangedOptions() {
            return this.mNotifyChildrenChangedOptions;
        }
    }

    static class MediaBrowserImplApi23 extends MediaBrowserImplApi21 {
        MediaBrowserImplApi23(Context r1, ComponentName r2, ConnectionCallback r3, Bundle r4) {
            super(r1, r2, r3, r4);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void getItem(String r2, ItemCallback r3) {
            if (this.mServiceBinderWrapper != null) goto L6;
            this.mBrowserFwk.getItem(r2, r3.mItemCallbackFwk);
            return;
        L6:
            super.getItem(r2, r3);
        }
    }

    static class MediaBrowserImplApi26 extends MediaBrowserImplApi23 {
        MediaBrowserImplApi26(Context r1, ComponentName r2, ConnectionCallback r3, Bundle r4) {
            super(r1, r2, r3, r4);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void subscribe(String r3, Bundle r4, SubscriptionCallback r5) {
            if (this.mServiceBinderWrapper != null) goto L5;
        L9:
            if (r4 != null) goto L12;
            this.mBrowserFwk.subscribe(r3, r5.mSubscriptionCallbackFwk);
            return;
        L12:
            this.mBrowserFwk.subscribe(r3, r4, r5.mSubscriptionCallbackFwk);
            return;
        L5:
            if (this.mServiceVersion < 2) goto L9;
            super.subscribe(r3, r4, r5);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void unsubscribe(String r3, SubscriptionCallback r4) {
            if (this.mServiceBinderWrapper != null) goto L5;
        L9:
            if (r4 != null) goto L12;
            this.mBrowserFwk.unsubscribe(r3);
            return;
        L12:
            this.mBrowserFwk.unsubscribe(r3, r4.mSubscriptionCallbackFwk);
            return;
        L5:
            if (this.mServiceVersion < 2) goto L9;
            super.unsubscribe(r3, r4);
        }
    }

    static class MediaBrowserImplBase implements MediaBrowserImpl, MediaBrowserServiceCallbackImpl {
        static final int CONNECT_STATE_CONNECTED = 3;
        static final int CONNECT_STATE_CONNECTING = 2;
        static final int CONNECT_STATE_DISCONNECTED = 1;
        static final int CONNECT_STATE_DISCONNECTING = 0;
        static final int CONNECT_STATE_SUSPENDED = 4;
        final ConnectionCallback mCallback;
        Messenger mCallbacksMessenger;
        final Context mContext;
        private Bundle mExtras;
        final CallbackHandler mHandler;
        private MediaSessionCompat.Token mMediaSessionToken;
        private Bundle mNotifyChildrenChangedOptions;
        final Bundle mRootHints;
        private String mRootId;
        ServiceBinderWrapper mServiceBinderWrapper;
        final ComponentName mServiceComponent;
        MediaServiceConnection mServiceConnection;
        int mState;
        private final ArrayMap<String, Subscription> mSubscriptions;

        private class MediaServiceConnection implements ServiceConnection {
            final /* synthetic */ MediaBrowserImplBase this$0;

            MediaServiceConnection(MediaBrowserImplBase r1) {
                this.this$0 = r1;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(final ComponentName r2, final IBinder r3) {
                postOrRun(new AnonymousClass1(this, r2, r3));
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(final ComponentName r2) {
                postOrRun(new AnonymousClass2(this, r2));
            }

            private void postOrRun(Runnable r3) {
                if (Thread.currentThread() != this.this$0.mHandler.getLooper().getThread()) goto L6;
                r3.run();
                return;
            L6:
                this.this$0.mHandler.post(r3);
            }

            boolean isCurrent(String r3) {
                if (this.this$0.mServiceConnection != this) goto L11;
                if (this.this$0.mState == 0) goto L11;
                if (this.this$0.mState == 1) goto L11;
                return true;
            L11:
                if (this.this$0.mState != 0) goto L13;
                return false;
            L13:
                if (this.this$0.mState == 1) goto L18;
                Log.i(MediaBrowserCompat.TAG, r3 + " for " + this.this$0.mServiceComponent + " with mServiceConnection=" + this.this$0.mServiceConnection + " this=" + this);
                return false;
            L18:
                return false;
            }
        }

        public MediaBrowserImplBase(Context r2, ComponentName r3, ConnectionCallback r4, Bundle r5) {
            this.mHandler = new CallbackHandler(this);
            this.mSubscriptions = new ArrayMap();
            this.mState = 1;
            if (r2 == null) goto L17;
            if (r3 == null) goto L15;
            if (r4 == null) goto L13;
            this.mContext = r2;
            this.mServiceComponent = r3;
            this.mCallback = r4;
            if (r5 != null) goto L9;
            Bundle r6 = null;
        L10:
            this.mRootHints = r6;
            return;
        L9:
            r6 = new Bundle(r5);
            goto L10
        L13:
            throw new IllegalArgumentException("connection callback must not be null");
        L15:
            throw new IllegalArgumentException("service component must not be null");
        L17:
            throw new IllegalArgumentException("context must not be null");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void connect() {
            int r0 = this.mState;
            if (r0 != 0) goto L5;
        L9:
            this.mState = 2;
            this.mHandler.post(new AnonymousClass1(this));
            return;
        L5:
            if (r0 == 1) goto L9;
            throw new IllegalStateException("connect() called while neigther disconnecting nor disconnected (state=" + getStateLabel(this.mState) + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void disconnect() {
            this.mState = 0;
            this.mHandler.post(new AnonymousClass2(this));
        }

        void forceCloseConnection() {
            MediaServiceConnection r0 = this.mServiceConnection;
            if (r0 == null) goto L5;
            this.mContext.unbindService(r0);
        L5:
            this.mState = 1;
            this.mServiceConnection = null;
            this.mServiceBinderWrapper = null;
            this.mCallbacksMessenger = null;
            this.mHandler.setCallbacksMessenger(null);
            this.mRootId = null;
            this.mMediaSessionToken = null;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public boolean isConnected() {
            if (this.mState != 3) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public ComponentName getServiceComponent() {
            if (isConnected() == false) goto L7;
            return this.mServiceComponent;
        L7:
            throw new IllegalStateException("getServiceComponent() called while not connected (state=" + this.mState + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public String getRoot() {
            if (isConnected() == false) goto L7;
            return this.mRootId;
        L7:
            throw new IllegalStateException("getRoot() called while not connected(state=" + getStateLabel(this.mState) + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getExtras() {
            if (isConnected() == false) goto L7;
            return this.mExtras;
        L7:
            throw new IllegalStateException("getExtras() called while not connected (state=" + getStateLabel(this.mState) + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public MediaSessionCompat.Token getSessionToken() {
            if (isConnected() == false) goto L7;
            return this.mMediaSessionToken;
        L7:
            throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.mState + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void subscribe(String r3, Bundle r4, SubscriptionCallback r5) {
            Subscription r0 = this.mSubscriptions.get(r3);
            if (r0 != null) goto L5;
            r0 = new Subscription();
            this.mSubscriptions.put(r3, r0);
        L5:
            if (r4 != null) goto L7;
            Bundle r6 = null;
        L8:
            r0.putCallback(r6, r5);
            if (isConnected() == false) goto L16;
            this.mServiceBinderWrapper.addSubscription(r3, r5.mToken, r6, this.mCallbacksMessenger);     // Catch: RemoteException -> L12
            return;
        L12:
            Log.d(MediaBrowserCompat.TAG, "addSubscription failed with RemoteException parentId=" + r3);
            return;
        L16:
            return;
        L7:
            r6 = new Bundle(r4);
            goto L8
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void unsubscribe(String r8, SubscriptionCallback r9) {
            Subscription r0 = this.mSubscriptions.get(r8);
            if (r0 == null) goto L29;
            if (r9 == null) goto L7;
            List<SubscriptionCallback> r1 = r0.getCallbacks();     // Catch: RemoteException -> L18
            List<Bundle> r2 = r0.getOptionsList();     // Catch: RemoteException -> L18
            int r3 = r1.size() - 1;     // Catch: RemoteException -> L18
        L10:
            if (r3 < 0) goto L20;
            if (r1.get(r3) != r9) goto L17;
            if (isConnected() == false) goto L16;
            this.mServiceBinderWrapper.removeSubscription(r8, r9.mToken, this.mCallbacksMessenger);     // Catch: RemoteException -> L18
        L16:
            r1.remove(r3);     // Catch: RemoteException -> L18
            r2.remove(r3);     // Catch: RemoteException -> L18
        L17:
            r3 = r3 - 1;
        L20:
            if (r0.isEmpty() == true) goto L22;
            if (r9 == null) goto L22;
            return;
        L22:
            this.mSubscriptions.remove(r8);
            return;
        L7:
            if (isConnected() == false) goto L20;
            this.mServiceBinderWrapper.removeSubscription(r8, null, this.mCallbacksMessenger);     // Catch: RemoteException -> L18
        L18:
            Log.d(MediaBrowserCompat.TAG, "removeSubscription failed with RemoteException parentId=" + r8);
            goto L20
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void getItem(final String r5, final ItemCallback r6) {
            if (TextUtils.isEmpty(r5) == true) goto L17;
            if (r6 == null) goto L15;
            if (isConnected() == true) goto L18;
            Log.i(MediaBrowserCompat.TAG, "Not connected, unable to retrieve the MediaItem.");
            this.mHandler.post(new AnonymousClass3(this, r6, r5));
            return;
        L18:
            this.mServiceBinderWrapper.getMediaItem(r5, new ItemReceiver(r5, r6, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L12
            return;
        L12:
            Log.i(MediaBrowserCompat.TAG, "Remote error getting media item: " + r5);
            this.mHandler.post(new AnonymousClass4(this, r6, r5));
            return;
        L15:
            throw new IllegalArgumentException("cb is null");
        L17:
            throw new IllegalArgumentException("mediaId is empty");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void search(final String r4, final Bundle r5, final SearchCallback r6) {
            if (isConnected() == false) goto L11;
            this.mServiceBinderWrapper.search(r4, r5, new SearchResultReceiver(r4, r5, r6, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L7
            return;
        L7:
            e = move-exception;
            Log.i(MediaBrowserCompat.TAG, "Remote error searching items with query: " + r4, e);
            this.mHandler.post(new AnonymousClass5(this, r6, r4, r5));
            return;
        L11:
            throw new IllegalStateException("search() called while not connected (state=" + getStateLabel(this.mState) + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void sendCustomAction(final String r4, final Bundle r5, final CustomActionCallback r6) {
            if (isConnected() == false) goto L13;
            this.mServiceBinderWrapper.sendCustomAction(r4, r5, new CustomActionResultReceiver(r4, r5, r6, this.mHandler), this.mCallbacksMessenger);     // Catch: RemoteException -> L7
            return;
        L7:
            e = move-exception;
            Log.i(MediaBrowserCompat.TAG, "Remote error sending a custom action: action=" + r4 + ", extras=" + r5, e);
            if (r6 == null) goto L16;
            this.mHandler.post(new AnonymousClass6(this, r6, r4, r5));
            return;
        L16:
            return;
        L13:
            throw new IllegalStateException("Cannot send a custom action (" + r4 + ") with extras " + r5 + " because the browser is not connected to the service.");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onServiceConnected(Messenger r7, String r8, MediaSessionCompat.Token r9, Bundle r10) {
            if (isCurrent(r7, "onConnect") == true) goto L6;
            return;
        L6:
            if (this.mState == 2) goto L9;
            Log.w(MediaBrowserCompat.TAG, "onConnect from service while mState=" + getStateLabel(this.mState) + "... ignoring");
            return;
        L9:
            this.mRootId = r8;
            this.mMediaSessionToken = r9;
            this.mExtras = r10;
            this.mState = 3;
            if (MediaBrowserCompat.DEBUG == false) goto L12;
            Log.d(MediaBrowserCompat.TAG, "ServiceCallbacks.onConnect...");
            dump();
        L12:
            this.mCallback.onConnected();
            Iterator<Map.Entry<String, Subscription>> r11 = this.mSubscriptions.entrySet().iterator();     // Catch: RemoteException -> L22
        L15:
            if (r11.hasNext() == false) goto L28;
            Map.Entry<String, Subscription> r12 = r11.next();     // Catch: RemoteException -> L22
            String r13 = r12.getKey();     // Catch: RemoteException -> L22
            Subscription r14 = r12.getValue();     // Catch: RemoteException -> L22
            List<SubscriptionCallback> r15 = r14.getCallbacks();     // Catch: RemoteException -> L22
            List<Bundle> r16 = r14.getOptionsList();     // Catch: RemoteException -> L22
            int r0 = 0;
        L18:
            if (r0 >= r15.size()) goto L15;
            this.mServiceBinderWrapper.addSubscription(r13, r15.get(r0).mToken, r16.get(r0), this.mCallbacksMessenger);     // Catch: RemoteException -> L22
            r0 = r0 + 1;
            goto L18
        L28:
            return;
        L22:
            Log.d(MediaBrowserCompat.TAG, "addSubscription failed with RemoteException.");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onConnectionFailed(Messenger r3) {
            Log.e(MediaBrowserCompat.TAG, "onConnectFailed for " + this.mServiceComponent);
            if (isCurrent(r3, "onConnectFailed") == true) goto L6;
            return;
        L6:
            if (this.mState == 2) goto L9;
            Log.w(MediaBrowserCompat.TAG, "onConnect from service while mState=" + getStateLabel(this.mState) + "... ignoring");
            return;
        L9:
            forceCloseConnection();
            this.mCallback.onConnectionFailed();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void onLoadChildren(Messenger r3, String r4, List<MediaItem> r5, Bundle r6, Bundle r7) {
            if (isCurrent(r3, "onLoadChildren") == true) goto L6;
            return;
        L6:
            if (MediaBrowserCompat.DEBUG == false) goto L8;
            Log.d(MediaBrowserCompat.TAG, "onLoadChildren for " + this.mServiceComponent + " id=" + r4);
        L8:
            Subscription r8 = this.mSubscriptions.get(r4);
            if (r8 == null) goto L11;
            SubscriptionCallback r9 = r8.getCallback(r6);
            if (r9 != null) goto L17;
            return;
        L17:
            if (r6 != null) goto L23;
            if (r5 != null) goto L21;
            r9.onError(r4);
            return;
        L21:
            this.mNotifyChildrenChangedOptions = r7;
            r9.onChildrenLoaded(r4, r5);
            this.mNotifyChildrenChangedOptions = null;
            return;
        L23:
            if (r5 != null) goto L26;
            r9.onError(r4, r6);
            return;
        L26:
            this.mNotifyChildrenChangedOptions = r7;
            r9.onChildrenLoaded(r4, r5, r6);
            this.mNotifyChildrenChangedOptions = null;
            return;
        L11:
            if (MediaBrowserCompat.DEBUG == false) goto L28;
            Log.d(MediaBrowserCompat.TAG, "onLoadChildren for id that isn't subscribed id=" + r4);
            return;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getNotifyChildrenChangedOptions() {
            return this.mNotifyChildrenChangedOptions;
        }

        private static String getStateLabel(int r2) {
            if (r2 != 0) goto L4;
            return "CONNECT_STATE_DISCONNECTING";
        L4:
            if (r2 != 1) goto L6;
            return "CONNECT_STATE_DISCONNECTED";
        L6:
            if (r2 != 2) goto L8;
            return "CONNECT_STATE_CONNECTING";
        L8:
            if (r2 != 3) goto L10;
            return "CONNECT_STATE_CONNECTED";
        L10:
            if (r2 != 4) goto L12;
            return "CONNECT_STATE_SUSPENDED";
        L12:
            return "UNKNOWN/" + r2;
        }

        private boolean isCurrent(Messenger r3, String r4) {
            if (this.mCallbacksMessenger != r3) goto L9;
            int r5 = this.mState;
            if (r5 == 0) goto L9;
            if (r5 == 1) goto L9;
            return true;
        L9:
            int r6 = this.mState;
            if (r6 == 0) goto L15;
            if (r6 == 1) goto L16;
            Log.i(MediaBrowserCompat.TAG, r4 + " for " + this.mServiceComponent + " with mCallbacksMessenger=" + this.mCallbacksMessenger + " this=" + this);
            return false;
        L16:
            return false;
        L15:
            return false;
        }

        void dump() {
            Log.d(MediaBrowserCompat.TAG, "MediaBrowserCompat...");
            Log.d(MediaBrowserCompat.TAG, "  mServiceComponent=" + this.mServiceComponent);
            Log.d(MediaBrowserCompat.TAG, "  mCallback=" + this.mCallback);
            Log.d(MediaBrowserCompat.TAG, "  mRootHints=" + this.mRootHints);
            Log.d(MediaBrowserCompat.TAG, "  mState=" + getStateLabel(this.mState));
            Log.d(MediaBrowserCompat.TAG, "  mServiceConnection=" + this.mServiceConnection);
            Log.d(MediaBrowserCompat.TAG, "  mServiceBinderWrapper=" + this.mServiceBinderWrapper);
            Log.d(MediaBrowserCompat.TAG, "  mCallbacksMessenger=" + this.mCallbacksMessenger);
            Log.d(MediaBrowserCompat.TAG, "  mRootId=" + this.mRootId);
            Log.d(MediaBrowserCompat.TAG, "  mMediaSessionToken=" + this.mMediaSessionToken);
        }
    }

    interface MediaBrowserServiceCallbackImpl {
        void onConnectionFailed(Messenger r1);

        void onLoadChildren(Messenger r1, String r2, List<MediaItem> r3, Bundle r4, Bundle r5);

        void onServiceConnected(Messenger r1, String r2, MediaSessionCompat.Token r3, Bundle r4);
    }

    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = null;
        public static final int FLAG_BROWSABLE = 1;
        public static final int FLAG_PLAYABLE = 2;
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static MediaItem fromMediaItem(Object r2) {
            if (r2 == null) goto L5;
            MediaBrowser.MediaItem r3 = (MediaBrowser.MediaItem) r2;
            int r0 = Api21Impl.getFlags(r3);
            return new MediaItem(MediaDescriptionCompat.fromMediaDescription(Api21Impl.getDescription(r3)), r0);
        L5:
            return null;
        }

        public static List<MediaItem> fromMediaItemList(List<?> r2) {
            if (r2 == null) goto L8;
            ArrayList r0 = new ArrayList(r2.size());
            Iterator<?> r3 = r2.iterator();
        L5:
            if (r3.hasNext() == false) goto L7;
            r0.add(fromMediaItem(r3.next()));
            goto L5
        L7:
            return r0;
        L8:
            return null;
        }

        public MediaItem(MediaDescriptionCompat r2, int r3) {
            if (r2 == null) goto L11;
            if (TextUtils.isEmpty(r2.getMediaId()) == true) goto L9;
            this.mFlags = r3;
            this.mDescription = r2;
            return;
        L9:
            throw new IllegalArgumentException("description must have a non-empty media id");
        L11:
            throw new IllegalArgumentException("description cannot be null");
        }

        MediaItem(Parcel r2) {
            this.mFlags = r2.readInt();
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(r2);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeInt(this.mFlags);
            this.mDescription.writeToParcel(r2, r3);
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder("MediaItem{mFlags=");
            r0.append(this.mFlags);
            r0.append(", mDescription=").append(this.mDescription);
            r0.append('}');
            return r0.toString();
        }

        static {
            CREATOR = new AnonymousClass1();
        }

        public int getFlags() {
            return this.mFlags;
        }

        public boolean isBrowsable() {
            if ((this.mFlags & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isPlayable() {
            if ((this.mFlags & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public String getMediaId() {
            return this.mDescription.getMediaId();
        }
    }

    public static abstract class SearchCallback {
        public void onError(String r1, Bundle r2) {
        }

        public void onSearchResult(String r1, Bundle r2, List<MediaItem> r3) {
        }

        public SearchCallback() {
        }
    }

    private static class SearchResultReceiver extends ResultReceiver {
        private final SearchCallback mCallback;
        private final Bundle mExtras;
        private final String mQuery;

        SearchResultReceiver(String r1, Bundle r2, SearchCallback r3, Handler r4) {
            super(r4);
            this.mQuery = r1;
            this.mExtras = r2;
            this.mCallback = r3;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r4, Bundle r5) {
            if (r5 == null) goto L4;
            r5 = MediaSessionCompat.unparcelWithClassLoader(r5);
        L4:
            if (r4 != 0) goto L18;
            if (r5 == null) goto L18;
            if (r5.containsKey("search_results") == false) goto L18;
            Parcelable[] r6 = r5.getParcelableArray("search_results");
            if (r6 == null) goto L16;
            ArrayList r7 = new ArrayList(r6.length);
            int r0 = r6.length;
            int r1 = 0;
        L12:
            if (r1 >= r0) goto L14;
            r7.add((MediaItem) r6[r1]);
            r1 = r1 + 1;
            goto L12
        L14:
            this.mCallback.onSearchResult(this.mQuery, this.mExtras, r7);
            return;
        L16:
            this.mCallback.onError(this.mQuery, this.mExtras);
            return;
        L18:
            this.mCallback.onError(this.mQuery, this.mExtras);
        }
    }

    private static class ServiceBinderWrapper {
        private Messenger mMessenger;
        private Bundle mRootHints;

        public ServiceBinderWrapper(IBinder r2, Bundle r3) {
            this.mMessenger = new Messenger(r2);
            this.mRootHints = r3;
        }

        void connect(Context r3, Messenger r4) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_package_name", r3.getPackageName());
            r0.putInt("data_calling_pid", Process.myPid());
            r0.putBundle("data_root_hints", this.mRootHints);
            sendRequest(1, r0, r4);
        }

        void disconnect(Messenger r3) throws RemoteException {
            sendRequest(2, null, r3);
        }

        void addSubscription(String r3, IBinder r4, Bundle r5, Messenger r6) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_media_item_id", r3);
            BundleCompat.putBinder(r0, "data_callback_token", r4);
            r0.putBundle("data_options", r5);
            sendRequest(3, r0, r6);
        }

        void removeSubscription(String r3, IBinder r4, Messenger r5) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_media_item_id", r3);
            BundleCompat.putBinder(r0, "data_callback_token", r4);
            sendRequest(4, r0, r5);
        }

        void getMediaItem(String r3, ResultReceiver r4, Messenger r5) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_media_item_id", r3);
            r0.putParcelable("data_result_receiver", r4);
            sendRequest(5, r0, r5);
        }

        void registerCallbackMessenger(Context r3, Messenger r4) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_package_name", r3.getPackageName());
            r0.putInt("data_calling_pid", Process.myPid());
            r0.putBundle("data_root_hints", this.mRootHints);
            sendRequest(6, r0, r4);
        }

        void unregisterCallbackMessenger(Messenger r3) throws RemoteException {
            sendRequest(7, null, r3);
        }

        void search(String r3, Bundle r4, ResultReceiver r5, Messenger r6) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_search_query", r3);
            r0.putBundle("data_search_extras", r4);
            r0.putParcelable("data_result_receiver", r5);
            sendRequest(8, r0, r6);
        }

        void sendCustomAction(String r3, Bundle r4, ResultReceiver r5, Messenger r6) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_custom_action", r3);
            r0.putBundle("data_custom_action_extras", r4);
            r0.putParcelable("data_result_receiver", r5);
            sendRequest(9, r0, r6);
        }

        private void sendRequest(int r2, Bundle r3, Messenger r4) throws RemoteException {
            Message r0 = Message.obtain();
            r0.what = r2;
            r0.arg1 = 1;
            r0.setData(r3);
            r0.replyTo = r4;
            this.mMessenger.send(r0);
        }
    }

    private static class Subscription {
        private final List<SubscriptionCallback> mCallbacks;
        private final List<Bundle> mOptionsList;

        public Subscription() {
            this.mCallbacks = new ArrayList();
            this.mOptionsList = new ArrayList();
        }

        public boolean isEmpty() {
            return this.mCallbacks.isEmpty();
        }

        public List<Bundle> getOptionsList() {
            return this.mOptionsList;
        }

        public List<SubscriptionCallback> getCallbacks() {
            return this.mCallbacks;
        }

        public SubscriptionCallback getCallback(Bundle r3) {
            int r0 = 0;
        L4:
            if (r0 >= this.mOptionsList.size()) goto L10;
            if (MediaBrowserCompatUtils.areSameOptions(this.mOptionsList.get(r0), r3) == true) goto L8;
            r0 = r0 + 1;
            goto L4
        L8:
            return this.mCallbacks.get(r0);
        L10:
            return null;
        }

        public void putCallback(Bundle r3, SubscriptionCallback r4) {
            int r0 = 0;
        L4:
            if (r0 >= this.mOptionsList.size()) goto L10;
            if (MediaBrowserCompatUtils.areSameOptions(this.mOptionsList.get(r0), r3) == true) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            this.mCallbacks.set(r0, r4);
            return;
        L10:
            this.mCallbacks.add(r4);
            this.mOptionsList.add(r3);
        }
    }

    public static abstract class SubscriptionCallback {
        final MediaBrowser.SubscriptionCallback mSubscriptionCallbackFwk;
        WeakReference<Subscription> mSubscriptionRef;
        final IBinder mToken;

        private class SubscriptionCallbackApi21 extends MediaBrowser.SubscriptionCallback {
            final /* synthetic */ SubscriptionCallback this$0;

            SubscriptionCallbackApi21(SubscriptionCallback r1) {
                this.this$0 = r1;
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String r7, List<MediaBrowser.MediaItem> r8) {
                if (this.this$0.mSubscriptionRef != null) goto L5;
                Subscription r0 = null;
            L6:
                if (r0 != null) goto L9;
                this.this$0.onChildrenLoaded(r7, MediaItem.fromMediaItemList(r8));
                return;
            L9:
                List<MediaItem> r9 = MediaItem.fromMediaItemList(r8);
                List<SubscriptionCallback> r1 = r0.getCallbacks();
                List<Bundle> r2 = r0.getOptionsList();
                int r3 = 0;
            L11:
                if (r3 >= r1.size()) goto L17;
                Bundle r4 = r2.get(r3);
                if (r4 != null) goto L15;
                this.this$0.onChildrenLoaded(r7, r9);
            L16:
                r3 = r3 + 1;
                goto L11
            L15:
                this.this$0.onChildrenLoaded(r7, applyOptions(r9, r4), r4);
                goto L16
            L17:
                return;
            L5:
                r0 = this.this$0.mSubscriptionRef.get();
                goto L6
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String r1) {
                this.this$0.onError(r1);
            }

            List<MediaItem> applyOptions(List<MediaItem> r3, Bundle r4) {
                if (r3 != null) goto L5;
                return null;
            L5:
                int r2 = r4.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
                int r5 = r4.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
                if (r2 != (-1)) goto L9;
                if (r5 != (-1)) goto L9;
                return r3;
            L9:
                int r0 = r5 * r2;
                int r1 = r0 + r5;
                if (r2 < 0) goto L22;
                if (r5 < 1) goto L22;
                if (r0 >= r3.size()) goto L22;
                if (r1 <= r3.size()) goto L20;
                r1 = r3.size();
            L20:
                return r3.subList(r0, r1);
            L22:
                return Collections.emptyList();
            }
        }

        private class SubscriptionCallbackApi26 extends SubscriptionCallbackApi21 {
            final /* synthetic */ SubscriptionCallback this$0;

            SubscriptionCallbackApi26(SubscriptionCallback r1) {
                this.this$0 = r1;
                super(r1);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String r1, List<MediaBrowser.MediaItem> r2, Bundle r3) {
                MediaSessionCompat.ensureClassLoader(r3);
                this.this$0.onChildrenLoaded(r1, MediaItem.fromMediaItemList(r2), r3);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String r1, Bundle r2) {
                MediaSessionCompat.ensureClassLoader(r2);
                this.this$0.onError(r1, r2);
            }
        }

        public void onChildrenLoaded(String r1, List<MediaItem> r2) {
        }

        public void onChildrenLoaded(String r1, List<MediaItem> r2, Bundle r3) {
        }

        public void onError(String r1) {
        }

        public void onError(String r1, Bundle r2) {
        }

        public SubscriptionCallback() {
            this.mToken = new Binder();
            this.mSubscriptionCallbackFwk = new SubscriptionCallbackApi26(this);
        }

        void setSubscription(Subscription r2) {
            this.mSubscriptionRef = new WeakReference(r2);
        }
    }

    static {
        DEBUG = Log.isLoggable(TAG, 3);
    }

    public MediaBrowserCompat(Context r2, ComponentName r3, ConnectionCallback r4, Bundle r5) {
        this.mImpl = new MediaBrowserImplApi26(r2, r3, r4, r5);
    }

    public void connect() {
        Log.d(TAG, "Connecting to a MediaBrowserService.");
        this.mImpl.connect();
    }

    public void disconnect() {
        this.mImpl.disconnect();
    }

    public boolean isConnected() {
        return this.mImpl.isConnected();
    }

    public ComponentName getServiceComponent() {
        return this.mImpl.getServiceComponent();
    }

    public String getRoot() {
        return this.mImpl.getRoot();
    }

    public Bundle getExtras() {
        return this.mImpl.getExtras();
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.mImpl.getSessionToken();
    }

    public void subscribe(String r2, SubscriptionCallback r3) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L8;
        this.mImpl.subscribe(r2, null, r3);
        return;
    L8:
        throw new IllegalArgumentException("callback is null");
    L10:
        throw new IllegalArgumentException("parentId is empty");
    }

    public void subscribe(String r2, Bundle r3, SubscriptionCallback r4) {
        if (TextUtils.isEmpty(r2) == true) goto L13;
        if (r4 == null) goto L11;
        if (r3 == null) goto L9;
        this.mImpl.subscribe(r2, r3, r4);
        return;
    L9:
        throw new IllegalArgumentException("options are null");
    L11:
        throw new IllegalArgumentException("callback is null");
    L13:
        throw new IllegalArgumentException("parentId is empty");
    }

    public void unsubscribe(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        this.mImpl.unsubscribe(r2, null);
        return;
    L7:
        throw new IllegalArgumentException("parentId is empty");
    }

    public void unsubscribe(String r2, SubscriptionCallback r3) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L8;
        this.mImpl.unsubscribe(r2, r3);
        return;
    L8:
        throw new IllegalArgumentException("callback is null");
    L10:
        throw new IllegalArgumentException("parentId is empty");
    }

    public void getItem(String r1, ItemCallback r2) {
        this.mImpl.getItem(r1, r2);
    }

    public void search(String r2, Bundle r3, SearchCallback r4) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r4 == null) goto L8;
        this.mImpl.search(r2, r3, r4);
        return;
    L8:
        throw new IllegalArgumentException("callback cannot be null");
    L10:
        throw new IllegalArgumentException("query cannot be empty");
    }

    public void sendCustomAction(String r2, Bundle r3, CustomActionCallback r4) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        this.mImpl.sendCustomAction(r2, r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("action cannot be empty");
    }

    public Bundle getNotifyChildrenChangedOptions() {
        return this.mImpl.getNotifyChildrenChangedOptions();
    }
}
