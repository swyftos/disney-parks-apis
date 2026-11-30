package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List<CustomAction> f779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f782l;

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
        this.f771a = i6;
        this.f772b = j6;
        this.f773c = j7;
        this.f774d = f6;
        this.f775e = j8;
        this.f776f = i7;
        this.f777g = charSequence;
        this.f778h = j9;
        this.f779i = new ArrayList(list);
        this.f780j = j10;
        this.f781k = bundle;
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
        playbackStateCompat.f782l = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f771a + ", position=" + this.f772b + ", buffered position=" + this.f773c + ", speed=" + this.f774d + ", updated=" + this.f778h + ", actions=" + this.f775e + ", error code=" + this.f776f + ", error message=" + this.f777g + ", custom actions=" + this.f779i + ", active item id=" + this.f780j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f771a);
        parcel.writeLong(this.f772b);
        parcel.writeFloat(this.f774d);
        parcel.writeLong(this.f778h);
        parcel.writeLong(this.f773c);
        parcel.writeLong(this.f775e);
        TextUtils.writeToParcel(this.f777g, parcel, i6);
        parcel.writeTypedList(this.f779i);
        parcel.writeLong(this.f780j);
        parcel.writeBundle(this.f781k);
        parcel.writeInt(this.f776f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f787e;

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
            this.f783a = str;
            this.f784b = charSequence;
            this.f785c = i6;
            this.f786d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
            customAction.f787e = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f784b) + ", mIcon=" + this.f785c + ", mExtras=" + this.f786d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f783a);
            TextUtils.writeToParcel(this.f784b, parcel, i6);
            parcel.writeInt(this.f785c);
            parcel.writeBundle(this.f786d);
        }

        CustomAction(Parcel parcel) {
            this.f783a = parcel.readString();
            this.f784b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f785c = parcel.readInt();
            this.f786d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f771a = parcel.readInt();
        this.f772b = parcel.readLong();
        this.f774d = parcel.readFloat();
        this.f778h = parcel.readLong();
        this.f773c = parcel.readLong();
        this.f775e = parcel.readLong();
        this.f777g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f779i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f780j = parcel.readLong();
        this.f781k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f776f = parcel.readInt();
    }
}
