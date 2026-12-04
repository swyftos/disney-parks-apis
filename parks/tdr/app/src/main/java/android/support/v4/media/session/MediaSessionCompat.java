package android.support.v4.media.session;

import Z1.b;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class MediaSessionCompat {

    @SuppressLint({"BanParcelableUsage"})
    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ResultReceiver f5735a;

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
            public ResultReceiverWrapper[] newArray(int i5) {
                return new ResultReceiverWrapper[i5];
            }
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.f5735a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            this.f5735a.writeToParcel(parcel, i5);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f5736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f5737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IMediaSession f5738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f5739d;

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
            public Token[] newArray(int i5) {
                return new Token[i5];
            }
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        public IMediaSession a() {
            IMediaSession iMediaSession;
            synchronized (this.f5736a) {
                iMediaSession = this.f5738c;
            }
            return iMediaSession;
        }

        public void b(IMediaSession iMediaSession) {
            synchronized (this.f5736a) {
                this.f5738c = iMediaSession;
            }
        }

        public void c(b bVar) {
            synchronized (this.f5736a) {
                this.f5739d = bVar;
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
            Object obj2 = this.f5737b;
            if (obj2 == null) {
                return token.f5737b == null;
            }
            Object obj3 = token.f5737b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f5737b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable((Parcelable) this.f5737b, i5);
        }

        Token(Object obj, IMediaSession iMediaSession, b bVar) {
            this.f5736a = new Object();
            this.f5737b = obj;
            this.f5738c = iMediaSession;
            this.f5739d = bVar;
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    static PlaybackStateCompat b(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        long j5;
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
            j5 = jC2 < 0 ? 0L : jC2;
        } else {
            j5 = jC;
        }
        return new PlaybackStateCompat.d(playbackStateCompat).b(playbackStateCompat.e(), j5, playbackStateCompat.c(), jElapsedRealtime).a();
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
        private final MediaDescriptionCompat f5732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private MediaSession.QueueItem f5734c;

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
            public QueueItem[] newArray(int i5) {
                return new QueueItem[i5];
            }
        }

        private static class b {
            static MediaSession.QueueItem a(MediaDescription mediaDescription, long j5) {
                return new MediaSession.QueueItem(mediaDescription, j5);
            }

            static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j5) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j5 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f5732a = mediaDescriptionCompat;
            this.f5733b = j5;
            this.f5734c = queueItem;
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
            return "MediaSession.QueueItem {Description=" + this.f5732a + ", Id=" + this.f5733b + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            this.f5732a.writeToParcel(parcel, i5);
            parcel.writeLong(this.f5733b);
        }

        QueueItem(Parcel parcel) {
            this.f5732a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f5733b = parcel.readLong();
        }
    }

    static class MediaSessionImplApi21 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f5698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Bundle f5699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f5700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PlaybackStateCompat f5701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        MediaMetadataCompat f5702e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5703f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f5704g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f5705h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5706i;

        private static class ExtraSession extends IMediaSession.Stub {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplApi21> f5707f;

            @Override // android.support.v4.media.session.IMediaSession
            public void B2(int i5, int i6, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int D1() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f5706i;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void F1(int i5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean H1() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                return mediaSessionImplApi21 != null && mediaSessionImplApi21.f5704g;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void J3(int i5, int i6, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void K0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(long j5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle M0() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21.f5699b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplApi21.f5699b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void M2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N(float f5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean N2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O3(boolean z4) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat Q() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 != null) {
                    return MediaSessionCompat.b(mediaSessionImplApi21.f5701d, mediaSessionImplApi21.f5702e);
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q1() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void S2(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T(int i5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T0(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long U() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int W() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f5705h;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Z1(long j5) {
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
            public void g2(int i5) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo g4() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean h0() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean i1(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String i2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence i3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j0(Uri uri, Bundle bundle) {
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
            public void p1(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat p3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void q3(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f5700c.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplApi21.f5698a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void r1(MediaDescriptionCompat mediaDescriptionCompat, int i5) {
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
            public void t2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f5700c.register(iMediaControllerCallback, new J0.a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (mediaSessionImplApi21.f5698a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int v0() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f5707f.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f5703f;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void v3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void x2(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b2(boolean z4) {
            }
        }
    }

    static class MediaSessionImplBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f5709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AudioManager f5710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f5711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f5712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        MediaMetadataCompat f5714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PlaybackStateCompat f5715h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PendingIntent f5716i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        List<QueueItem> f5717j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f5718k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f5719l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f5720m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f5721n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f5722o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Bundle f5723p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5724q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f5725r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f5729a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Bundle f5730b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ResultReceiver f5731c;

            public a(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f5729a = str;
                this.f5730b = bundle;
                this.f5731c = resultReceiver;
            }
        }

        void a(int i5, int i6) {
            if (this.f5724q == 2) {
                return;
            }
            this.f5710c.adjustStreamVolume(this.f5725r, i5, i6);
        }

        String b(int i5) {
            String nameForUid = this.f5708a.getPackageManager().getNameForUid(i5);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        void c(int i5, int i6, int i7, Object obj, Bundle bundle) {
            synchronized (this.f5711d) {
            }
        }

        void d(int i5, int i6) {
            if (this.f5724q == 2) {
                return;
            }
            this.f5710c.setStreamVolume(this.f5725r, i5, i6);
        }

        static class MediaSessionStub extends IMediaSession.Stub {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplBase> f5726f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final String f5727g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final String f5728h;

            @Override // android.support.v4.media.session.IMediaSession
            public void B2(int i5, int i6, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.d(i5, i6);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int D1() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f5722o;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void F1(int i5) {
                V(28, i5);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean H1() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                return mediaSessionImplBase != null && mediaSessionImplBase.f5720m;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void J3(int i5, int i6, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.a(i5, i6);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void K0(String str, Bundle bundle) {
                t4(4, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(long j5) {
                r4(18, Long.valueOf(j5));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle M0() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null || mediaSessionImplBase.f5709b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplBase.f5709b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void M2(MediaDescriptionCompat mediaDescriptionCompat) {
                r4(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N(float f5) {
                r4(32, Float.valueOf(f5));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                r4(1, new a(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.f5735a));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean N2() {
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O2(MediaDescriptionCompat mediaDescriptionCompat) {
                r4(25, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O3(boolean z4) {
                r4(29, Boolean.valueOf(z4));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void P0(String str, Bundle bundle) {
                t4(8, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat Q() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    playbackStateCompat = mediaSessionImplBase.f5715h;
                    mediaMetadataCompat = mediaSessionImplBase.f5714g;
                }
                return MediaSessionCompat.b(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q0(String str, Bundle bundle) {
                t4(9, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Q1() {
                S(17);
            }

            void S(int i5) {
                s4(i5, null, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void S2(String str, Bundle bundle) {
                t4(5, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T(int i5) {
                V(23, i5);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void T0(Uri uri, Bundle bundle) {
                t4(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long U() {
                long j5;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return 0L;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    j5 = mediaSessionImplBase.f5713f;
                }
                return j5;
            }

            void V(int i5, int i6) {
                s4(i5, null, i6, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int W() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f5721n;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void Z1(long j5) {
                r4(11, Long.valueOf(j5));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> Z3() {
                List<QueueItem> list;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    list = mediaSessionImplBase.f5717j;
                }
                return list;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b0(String str, Bundle bundle) throws RemoteException {
                t4(20, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void g2(int i5) {
                V(30, i5);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo g4() {
                ParcelableVolumeInfo parcelableVolumeInfo;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    try {
                        int i5 = mediaSessionImplBase.f5724q;
                        int i6 = mediaSessionImplBase.f5725r;
                        if (i5 == 2) {
                            throw null;
                        }
                        parcelableVolumeInfo = new ParcelableVolumeInfo(i5, i6, 2, mediaSessionImplBase.f5710c.getStreamMaxVolume(i6), mediaSessionImplBase.f5710c.getStreamVolume(i6));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return parcelableVolumeInfo;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                Bundle bundle;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    bundle = mediaSessionImplBase.f5723p;
                }
                return bundle;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean h0() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean i1(KeyEvent keyEvent) {
                r4(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String i2() {
                return this.f5727g;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence i3() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f5718k;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j0(Uri uri, Bundle bundle) {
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
            public void p1(RatingCompat ratingCompat, Bundle bundle) {
                t4(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat p3() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f5714g;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                S(15);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void q3(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return;
                }
                mediaSessionImplBase.f5712e.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplBase.f5711d) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void r1(MediaDescriptionCompat mediaDescriptionCompat, int i5) {
                s4(26, mediaDescriptionCompat, i5, null);
            }

            void r4(int i5, Object obj) {
                s4(i5, obj, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String s() {
                return this.f5728h;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent s0() {
                PendingIntent pendingIntent;
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f5711d) {
                    pendingIntent = mediaSessionImplBase.f5716i;
                }
                return pendingIntent;
            }

            void s4(int i5, Object obj, int i6, Bundle bundle) {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.c(i5, i6, 0, obj, bundle);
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

            @Override // android.support.v4.media.session.IMediaSession
            public void t2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase == null) {
                    try {
                        iMediaControllerCallback.q1();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                mediaSessionImplBase.f5712e.register(iMediaControllerCallback, new J0.a(mediaSessionImplBase.b(callingUid), callingPid, callingUid));
                synchronized (mediaSessionImplBase.f5711d) {
                }
            }

            void t4(int i5, Object obj, Bundle bundle) {
                s4(i5, obj, 0, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int v0() {
                MediaSessionImplBase mediaSessionImplBase = this.f5726f.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f5719l;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void v3() {
                S(16);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void x2(RatingCompat ratingCompat) {
                r4(19, ratingCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y() throws RemoteException {
                S(7);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void b2(boolean z4) {
            }
        }
    }
}
