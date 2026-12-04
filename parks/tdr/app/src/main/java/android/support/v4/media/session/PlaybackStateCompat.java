package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f5746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f5747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f5748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f5749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f5750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f5751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f5752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f5753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f5754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f5755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PlaybackState f5756l;

    class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i5) {
            return new PlaybackStateCompat[i5];
        }
    }

    private static class b {
        static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i5) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i5);
        }

        static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        static void s(PlaybackState.Builder builder, long j5) {
            builder.setActions(j5);
        }

        static void t(PlaybackState.Builder builder, long j5) {
            builder.setActiveQueueItemId(j5);
        }

        static void u(PlaybackState.Builder builder, long j5) {
            builder.setBufferedPosition(j5);
        }

        static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void x(PlaybackState.Builder builder, int i5, long j5, float f5, long j6) {
            builder.setState(i5, j5, f5, j6);
        }
    }

    private static class c {
        static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<CustomAction> f5762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f5764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5767f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5768g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f5769h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5770i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f5771j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bundle f5772k;

        public d(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f5762a = arrayList;
            this.f5771j = -1L;
            this.f5763b = playbackStateCompat.f5745a;
            this.f5764c = playbackStateCompat.f5746b;
            this.f5766e = playbackStateCompat.f5748d;
            this.f5770i = playbackStateCompat.f5752h;
            this.f5765d = playbackStateCompat.f5747c;
            this.f5767f = playbackStateCompat.f5749e;
            this.f5768g = playbackStateCompat.f5750f;
            this.f5769h = playbackStateCompat.f5751g;
            List<CustomAction> list = playbackStateCompat.f5753i;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f5771j = playbackStateCompat.f5754j;
            this.f5772k = playbackStateCompat.f5755k;
        }

        public PlaybackStateCompat a() {
            return new PlaybackStateCompat(this.f5763b, this.f5764c, this.f5765d, this.f5766e, this.f5767f, this.f5768g, this.f5769h, this.f5770i, this.f5762a, this.f5771j, this.f5772k);
        }

        public d b(int i5, long j5, float f5, long j6) {
            this.f5763b = i5;
            this.f5764c = j5;
            this.f5770i = j6;
            this.f5766e = f5;
            return this;
        }
    }

    PlaybackStateCompat(int i5, long j5, long j6, float f5, long j7, int i6, CharSequence charSequence, long j8, List<CustomAction> list, long j9, Bundle bundle) {
        this.f5745a = i5;
        this.f5746b = j5;
        this.f5747c = j6;
        this.f5748d = f5;
        this.f5749e = j7;
        this.f5750f = i6;
        this.f5751g = charSequence;
        this.f5752h = j8;
        this.f5753i = new ArrayList(list);
        this.f5754j = j9;
        this.f5755k = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listJ = b.j(playbackState);
        if (listJ != null) {
            arrayList = new ArrayList(listJ.size());
            Iterator<PlaybackState.CustomAction> it = listJ.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.a(it.next()));
            }
        }
        Bundle bundleA = c.a(playbackState);
        MediaSessionCompat.a(bundleA);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundleA);
        playbackStateCompat.f5756l = playbackState;
        return playbackStateCompat;
    }

    public long b() {
        return this.f5752h;
    }

    public float c() {
        return this.f5748d;
    }

    public long d() {
        return this.f5746b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f5745a;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f5745a + ", position=" + this.f5746b + ", buffered position=" + this.f5747c + ", speed=" + this.f5748d + ", updated=" + this.f5752h + ", actions=" + this.f5749e + ", error code=" + this.f5750f + ", error message=" + this.f5751g + ", custom actions=" + this.f5753i + ", active item id=" + this.f5754j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5745a);
        parcel.writeLong(this.f5746b);
        parcel.writeFloat(this.f5748d);
        parcel.writeLong(this.f5752h);
        parcel.writeLong(this.f5747c);
        parcel.writeLong(this.f5749e);
        TextUtils.writeToParcel(this.f5751g, parcel, i5);
        parcel.writeTypedList(this.f5753i);
        parcel.writeLong(this.f5754j);
        parcel.writeBundle(this.f5755k);
        parcel.writeInt(this.f5750f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f5758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f5760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PlaybackState.CustomAction f5761e;

        class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i5) {
                return new CustomAction[i5];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i5, Bundle bundle) {
            this.f5757a = str;
            this.f5758b = charSequence;
            this.f5759c = i5;
            this.f5760d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleL = b.l(customAction);
            MediaSessionCompat.a(bundleL);
            CustomAction customAction2 = new CustomAction(b.f(customAction), b.o(customAction), b.m(customAction), bundleL);
            customAction2.f5761e = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f5758b) + ", mIcon=" + this.f5759c + ", mExtras=" + this.f5760d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f5757a);
            TextUtils.writeToParcel(this.f5758b, parcel, i5);
            parcel.writeInt(this.f5759c);
            parcel.writeBundle(this.f5760d);
        }

        CustomAction(Parcel parcel) {
            this.f5757a = parcel.readString();
            this.f5758b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5759c = parcel.readInt();
            this.f5760d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f5745a = parcel.readInt();
        this.f5746b = parcel.readLong();
        this.f5748d = parcel.readFloat();
        this.f5752h = parcel.readLong();
        this.f5747c = parcel.readLong();
        this.f5749e = parcel.readLong();
        this.f5751g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5753i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f5754j = parcel.readLong();
        this.f5755k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f5750f = parcel.readInt();
    }
}
