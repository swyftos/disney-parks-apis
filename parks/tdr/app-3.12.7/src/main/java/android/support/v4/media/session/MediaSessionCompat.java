package android.support.v4.media.session;

import Y1.b;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class MediaSessionCompat {

    @SuppressLint({"BanParcelableUsage"})
    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ResultReceiver f15087a;

        class a implements Parcelable.Creator<ResultReceiverWrapper> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.f15087a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f15087a.writeToParcel(parcel, i10);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f15088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f15089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IMediaSession f15090c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f15091d;

        class a implements Parcelable.Creator<Token> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        public IMediaSession a() {
            IMediaSession iMediaSession;
            synchronized (this.f15088a) {
                iMediaSession = this.f15090c;
            }
            return iMediaSession;
        }

        public void b(IMediaSession iMediaSession) {
            synchronized (this.f15088a) {
                this.f15090c = iMediaSession;
            }
        }

        public void c(b bVar) {
            synchronized (this.f15088a) {
                this.f15091d = bVar;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f15089b;
            if (obj2 == null) {
                return token.f15089b == null;
            }
            Object obj3 = token.f15089b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f15089b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f15089b, i10);
        }

        Token(Object obj, IMediaSession iMediaSession, b bVar) {
            this.f15088a = new Object();
            this.f15089b = obj;
            this.f15090c = iMediaSession;
            this.f15091d = bVar;
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    static PlaybackStateCompat b(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        long j10;
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jC = -1;
        if (playbackStateCompat.d() == -1) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.e() != 3 && playbackStateCompat.e() != 4 && playbackStateCompat.e() != 5) {
            return playbackStateCompat;
        }
        long jB = playbackStateCompat.b();
        if (jB <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jC2 = ((long) (playbackStateCompat.c() * (jElapsedRealtime - jB))) + playbackStateCompat.d();
        if (mediaMetadataCompat != null && mediaMetadataCompat.a("android.media.metadata.DURATION")) {
            jC = mediaMetadataCompat.c("android.media.metadata.DURATION");
        }
        if (jC < 0 || jC2 <= jC) {
            j10 = jC2 < 0 ? 0L : jC2;
        } else {
            j10 = jC;
        }
        return new PlaybackStateCompat.d(playbackStateCompat).b(playbackStateCompat.e(), j10, playbackStateCompat.c(), jElapsedRealtime).a();
    }

    public static Bundle c(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaDescriptionCompat f15084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f15085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private MediaSession.QueueItem f15086c;

        class a implements Parcelable.Creator<QueueItem> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        private static class b {
            static MediaSession.QueueItem a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }

            static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f15084a = mediaDescriptionCompat;
            this.f15085b = j10;
            this.f15086c = queueItem;
        }

        public static QueueItem a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.a(b.b(queueItem)), b.c(queueItem));
        }

        public static List<QueueItem> b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f15084a + ", Id=" + this.f15085b + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f15084a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f15085b);
        }

        QueueItem(Parcel parcel) {
            this.f15084a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f15085b = parcel.readLong();
        }
    }

    static class MediaSessionImplApi21 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f15050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Bundle f15051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f15052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PlaybackStateCompat f15053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        MediaMetadataCompat f15054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15055f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f15056g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f15057h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f15058i;

        private static class ExtraSession extends IMediaSession.Stub {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplApi21> f15059f;

            @Override // android.support.v4.media.session.IMediaSession
            public int C1() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f15058i;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void D2(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void E1(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean G1() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                return mediaSessionImplApi21 != null && mediaSessionImplApi21.f15056g;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void I3(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void J0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle L0() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21.f15051b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplApi21.f15051b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N(float f10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean O2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P3(boolean z10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat Q() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 != null) {
                    return MediaSessionCompat.b(mediaSessionImplApi21.f15053d, mediaSessionImplApi21.f15054e);
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q1() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void S0(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T2(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long U() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int W() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f15057h;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Z1(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> Z3() {
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo f4() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void g2(int i10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean h1(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence h3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean i0() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String j2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void k0(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void m() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void o1(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat o3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void p3(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f15052c.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplApi21.f15050a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void q1(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String s() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent s0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void t() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void u3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int v0() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f15055f;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void v2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f15059f.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f15052c.register(iMediaControllerCallback, new I0.a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (mediaSessionImplApi21.f15050a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void z2(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b2(boolean z10) {
            }
        }
    }

    static class MediaSessionImplBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f15060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f15061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AudioManager f15062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f15063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f15064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15065f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        MediaMetadataCompat f15066g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PlaybackStateCompat f15067h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PendingIntent f15068i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        List<QueueItem> f15069j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f15070k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f15071l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f15072m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f15073n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15074o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Bundle f15075p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f15076q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f15077r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f15081a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Bundle f15082b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ResultReceiver f15083c;

            public a(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f15081a = str;
                this.f15082b = bundle;
                this.f15083c = resultReceiver;
            }
        }

        void a(int i10, int i11) {
            if (this.f15076q == 2) {
                return;
            }
            this.f15062c.adjustStreamVolume(this.f15077r, i10, i11);
        }

        String b(int i10) {
            String nameForUid = this.f15060a.getPackageManager().getNameForUid(i10);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        void c(int i10, int i11, int i12, Object obj, Bundle bundle) {
            synchronized (this.f15063d) {
            }
        }

        void d(int i10, int i11) {
            if (this.f15076q == 2) {
                return;
            }
            this.f15062c.setStreamVolume(this.f15077r, i10, i11);
        }

        static class MediaSessionStub extends IMediaSession.Stub {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplBase> f15078f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final String f15079g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final String f15080h;

            @Override // android.support.v4.media.session.IMediaSession
            public int C1() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f15074o;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void D2(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.d(i10, i11);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void E1(int i10) {
                V(28, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean G1() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                return mediaSessionImplBase != null && mediaSessionImplBase.f15072m;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void I3(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.a(i10, i11);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void J0(String str, Bundle bundle) {
                t4(4, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(long j10) {
                r4(18, Long.valueOf(j10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle L0() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null || mediaSessionImplBase.f15061b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplBase.f15061b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N(float f10) {
                r4(32, Float.valueOf(f10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                r4(1, new a(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.f15087a));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N2(MediaDescriptionCompat mediaDescriptionCompat) {
                r4(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O0(String str, Bundle bundle) {
                t4(8, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean O2() {
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P0(String str, Bundle bundle) {
                t4(9, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P2(MediaDescriptionCompat mediaDescriptionCompat) {
                r4(25, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P3(boolean z10) {
                r4(29, Boolean.valueOf(z10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat Q() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    playbackStateCompat = mediaSessionImplBase.f15067h;
                    mediaMetadataCompat = mediaSessionImplBase.f15066g;
                }
                return MediaSessionCompat.b(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q1() {
                S(17);
            }

            void S(int i10) {
                s4(i10, null, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void S0(Uri uri, Bundle bundle) {
                t4(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T(int i10) {
                V(23, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T2(String str, Bundle bundle) {
                t4(5, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long U() {
                long j10;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return 0L;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    j10 = mediaSessionImplBase.f15065f;
                }
                return j10;
            }

            void V(int i10, int i11) {
                s4(i10, null, i11, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int W() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f15073n;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Z1(long j10) {
                r4(11, Long.valueOf(j10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> Z3() {
                List<QueueItem> list;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    list = mediaSessionImplBase.f15069j;
                }
                return list;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b0(String str, Bundle bundle) throws RemoteException {
                t4(20, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo f4() {
                ParcelableVolumeInfo parcelableVolumeInfo;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    try {
                        int i10 = mediaSessionImplBase.f15076q;
                        int i11 = mediaSessionImplBase.f15077r;
                        if (i10 == 2) {
                            throw null;
                        }
                        parcelableVolumeInfo = new ParcelableVolumeInfo(i10, i11, 2, mediaSessionImplBase.f15062c.getStreamMaxVolume(i11), mediaSessionImplBase.f15062c.getStreamVolume(i11));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return parcelableVolumeInfo;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void g2(int i10) {
                V(30, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                Bundle bundle;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    bundle = mediaSessionImplBase.f15075p;
                }
                return bundle;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean h1(KeyEvent keyEvent) {
                r4(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence h3() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f15070k;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean i0() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String j2() {
                return this.f15079g;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void k0(Uri uri, Bundle bundle) {
                t4(6, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void m() {
                S(12);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() {
                S(14);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void o1(RatingCompat ratingCompat, Bundle bundle) {
                t4(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat o3() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f15066g;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void p3(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return;
                }
                mediaSessionImplBase.f15064e.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplBase.f15063d) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                S(15);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void q1(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                s4(26, mediaDescriptionCompat, i10, null);
            }

            void r4(int i10, Object obj) {
                s4(i10, obj, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String s() {
                return this.f15080h;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent s0() {
                PendingIntent pendingIntent;
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f15063d) {
                    pendingIntent = mediaSessionImplBase.f15068i;
                }
                return pendingIntent;
            }

            void s4(int i10, Object obj, int i11, Bundle bundle) {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.c(i10, i11, 0, obj, bundle);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() {
                S(13);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void t() throws RemoteException {
                S(3);
            }

            void t4(int i10, Object obj, Bundle bundle) {
                s4(i10, obj, 0, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void u3() {
                S(16);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int v0() {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f15071l;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void v2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f15078f.get();
                if (mediaSessionImplBase == null) {
                    try {
                        iMediaControllerCallback.p1();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                mediaSessionImplBase.f15064e.register(iMediaControllerCallback, new I0.a(mediaSessionImplBase.b(callingUid), callingPid, callingUid));
                synchronized (mediaSessionImplBase.f15063d) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y() throws RemoteException {
                S(7);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void z2(RatingCompat ratingCompat) {
                r4(19, ratingCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b2(boolean z10) {
            }
        }
    }
}
