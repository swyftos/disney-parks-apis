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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f15097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f15098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f15099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f15100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f15101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f15102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f15103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f15104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f15105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f15106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f15107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PlaybackState f15108l;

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
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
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

        static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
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

        static void s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        static void t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        static void u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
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
        private final List<CustomAction> f15114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f15116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f15117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f15118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f15119f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f15120g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f15121h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f15122i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f15123j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bundle f15124k;

        public d(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f15114a = arrayList;
            this.f15123j = -1L;
            this.f15115b = playbackStateCompat.f15097a;
            this.f15116c = playbackStateCompat.f15098b;
            this.f15118e = playbackStateCompat.f15100d;
            this.f15122i = playbackStateCompat.f15104h;
            this.f15117d = playbackStateCompat.f15099c;
            this.f15119f = playbackStateCompat.f15101e;
            this.f15120g = playbackStateCompat.f15102f;
            this.f15121h = playbackStateCompat.f15103g;
            List<CustomAction> list = playbackStateCompat.f15105i;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f15123j = playbackStateCompat.f15106j;
            this.f15124k = playbackStateCompat.f15107k;
        }

        public PlaybackStateCompat a() {
            return new PlaybackStateCompat(this.f15115b, this.f15116c, this.f15117d, this.f15118e, this.f15119f, this.f15120g, this.f15121h, this.f15122i, this.f15114a, this.f15123j, this.f15124k);
        }

        public d b(int i10, long j10, float f10, long j11) {
            this.f15115b = i10;
            this.f15116c = j10;
            this.f15122i = j11;
            this.f15118e = f10;
            return this;
        }
    }

    PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f15097a = i10;
        this.f15098b = j10;
        this.f15099c = j11;
        this.f15100d = f10;
        this.f15101e = j12;
        this.f15102f = i11;
        this.f15103g = charSequence;
        this.f15104h = j13;
        this.f15105i = new ArrayList(list);
        this.f15106j = j14;
        this.f15107k = bundle;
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
        playbackStateCompat.f15108l = playbackState;
        return playbackStateCompat;
    }

    public long b() {
        return this.f15104h;
    }

    public float c() {
        return this.f15100d;
    }

    public long d() {
        return this.f15098b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f15097a;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f15097a + ", position=" + this.f15098b + ", buffered position=" + this.f15099c + ", speed=" + this.f15100d + ", updated=" + this.f15104h + ", actions=" + this.f15101e + ", error code=" + this.f15102f + ", error message=" + this.f15103g + ", custom actions=" + this.f15105i + ", active item id=" + this.f15106j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15097a);
        parcel.writeLong(this.f15098b);
        parcel.writeFloat(this.f15100d);
        parcel.writeLong(this.f15104h);
        parcel.writeLong(this.f15099c);
        parcel.writeLong(this.f15101e);
        TextUtils.writeToParcel(this.f15103g, parcel, i10);
        parcel.writeTypedList(this.f15105i);
        parcel.writeLong(this.f15106j);
        parcel.writeBundle(this.f15107k);
        parcel.writeInt(this.f15102f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f15110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f15112d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PlaybackState.CustomAction f15113e;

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
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f15109a = str;
            this.f15110b = charSequence;
            this.f15111c = i10;
            this.f15112d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleL = b.l(customAction);
            MediaSessionCompat.a(bundleL);
            CustomAction customAction2 = new CustomAction(b.f(customAction), b.o(customAction), b.m(customAction), bundleL);
            customAction2.f15113e = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f15110b) + ", mIcon=" + this.f15111c + ", mExtras=" + this.f15112d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f15109a);
            TextUtils.writeToParcel(this.f15110b, parcel, i10);
            parcel.writeInt(this.f15111c);
            parcel.writeBundle(this.f15112d);
        }

        CustomAction(Parcel parcel) {
            this.f15109a = parcel.readString();
            this.f15110b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f15111c = parcel.readInt();
            this.f15112d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f15097a = parcel.readInt();
        this.f15098b = parcel.readLong();
        this.f15100d = parcel.readFloat();
        this.f15104h = parcel.readLong();
        this.f15099c = parcel.readLong();
        this.f15101e = parcel.readLong();
        this.f15103g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f15105i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f15106j = parcel.readLong();
        this.f15107k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f15102f = parcel.readInt();
    }
}
