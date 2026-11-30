package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f707l;

    static class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i6) {
            return new PlaybackStateCompat[i6];
        }
    }

    PlaybackStateCompat(int i6, long j6, long j7, float f6, long j8, int i7, CharSequence charSequence, long j9, List<CustomAction> list, long j10, Bundle bundle) {
        this.f696a = i6;
        this.f697b = j6;
        this.f698c = j7;
        this.f699d = f6;
        this.f700e = j8;
        this.f701f = i7;
        this.f702g = charSequence;
        this.f703h = j9;
        this.f704i = new ArrayList(list);
        this.f705j = j10;
        this.f706k = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        List<Object> listD = g.d(obj);
        if (listD != null) {
            arrayList = new ArrayList(listD.size());
            Iterator<Object> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.a(it.next()));
            }
        }
        Bundle bundleA = h.a(obj);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(g.i(obj), g.h(obj), g.c(obj), g.g(obj), g.a(obj), 0, g.e(obj), g.f(obj), arrayList, g.b(obj), bundleA);
        playbackStateCompat.f707l = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f696a + ", position=" + this.f697b + ", buffered position=" + this.f698c + ", speed=" + this.f699d + ", updated=" + this.f703h + ", actions=" + this.f700e + ", error code=" + this.f701f + ", error message=" + this.f702g + ", custom actions=" + this.f704i + ", active item id=" + this.f705j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f696a);
        parcel.writeLong(this.f697b);
        parcel.writeFloat(this.f699d);
        parcel.writeLong(this.f703h);
        parcel.writeLong(this.f698c);
        parcel.writeLong(this.f700e);
        TextUtils.writeToParcel(this.f702g, parcel, i6);
        parcel.writeTypedList(this.f704i);
        parcel.writeLong(this.f705j);
        parcel.writeBundle(this.f706k);
        parcel.writeInt(this.f701f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f712e;

        static class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i6) {
                return new CustomAction[i6];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i6, Bundle bundle) {
            this.f708a = str;
            this.f709b = charSequence;
            this.f710c = i6;
            this.f711d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
            customAction.f712e = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f709b) + ", mIcon=" + this.f710c + ", mExtras=" + this.f711d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f708a);
            TextUtils.writeToParcel(this.f709b, parcel, i6);
            parcel.writeInt(this.f710c);
            parcel.writeBundle(this.f711d);
        }

        CustomAction(Parcel parcel) {
            this.f708a = parcel.readString();
            this.f709b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f710c = parcel.readInt();
            this.f711d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f696a = parcel.readInt();
        this.f697b = parcel.readLong();
        this.f699d = parcel.readFloat();
        this.f703h = parcel.readLong();
        this.f698c = parcel.readLong();
        this.f700e = parcel.readLong();
        this.f702g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f704i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f705j = parcel.readLong();
        this.f706k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f701f = parcel.readInt();
    }
}
