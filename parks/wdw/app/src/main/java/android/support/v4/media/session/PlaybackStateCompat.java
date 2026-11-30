package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f706l;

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
        this.f695a = i6;
        this.f696b = j6;
        this.f697c = j7;
        this.f698d = f6;
        this.f699e = j8;
        this.f700f = i7;
        this.f701g = charSequence;
        this.f702h = j9;
        this.f703i = new ArrayList(list);
        this.f704j = j10;
        this.f705k = bundle;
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
        playbackStateCompat.f706l = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f695a + ", position=" + this.f696b + ", buffered position=" + this.f697c + ", speed=" + this.f698d + ", updated=" + this.f702h + ", actions=" + this.f699e + ", error code=" + this.f700f + ", error message=" + this.f701g + ", custom actions=" + this.f703i + ", active item id=" + this.f704j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f695a);
        parcel.writeLong(this.f696b);
        parcel.writeFloat(this.f698d);
        parcel.writeLong(this.f702h);
        parcel.writeLong(this.f697c);
        parcel.writeLong(this.f699e);
        TextUtils.writeToParcel(this.f701g, parcel, i6);
        parcel.writeTypedList(this.f703i);
        parcel.writeLong(this.f704j);
        parcel.writeBundle(this.f705k);
        parcel.writeInt(this.f700f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f711e;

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
            this.f707a = str;
            this.f708b = charSequence;
            this.f709c = i6;
            this.f710d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
            customAction.f711e = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f708b) + ", mIcon=" + this.f709c + ", mExtras=" + this.f710d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f707a);
            TextUtils.writeToParcel(this.f708b, parcel, i6);
            parcel.writeInt(this.f709c);
            parcel.writeBundle(this.f710d);
        }

        CustomAction(Parcel parcel) {
            this.f707a = parcel.readString();
            this.f708b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f709c = parcel.readInt();
            this.f710d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f695a = parcel.readInt();
        this.f696b = parcel.readLong();
        this.f698d = parcel.readFloat();
        this.f702h = parcel.readLong();
        this.f697c = parcel.readLong();
        this.f699e = parcel.readLong();
        this.f701g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f703i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f704j = parcel.readLong();
        this.f705k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f700f = parcel.readInt();
    }
}
