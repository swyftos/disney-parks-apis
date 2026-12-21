package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f15015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f15016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f15017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f15018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f15019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f15020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f15021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaDescription f15022i;

    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    private static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f15024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f15025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f15026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f15027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f15028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f15029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f15030h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f15023a, this.f15024b, this.f15025c, this.f15026d, this.f15027e, this.f15028f, this.f15029g, this.f15030h);
        }

        public d b(CharSequence charSequence) {
            this.f15026d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f15029g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f15027e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f15028f = uri;
            return this;
        }

        public d f(String str) {
            this.f15023a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f15030h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f15025c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f15024b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f15014a = str;
        this.f15015b = charSequence;
        this.f15016c = charSequence2;
        this.f15017d = charSequence3;
        this.f15018e = bitmap;
        this.f15019f = uri;
        this.f15020g = bundle;
        this.f15021h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        d dVar = new d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        dVar.f(b.g(mediaDescription));
        dVar.i(b.i(mediaDescription));
        dVar.h(b.h(mediaDescription));
        dVar.b(b.c(mediaDescription));
        dVar.d(b.e(mediaDescription));
        dVar.e(b.f(mediaDescription));
        Bundle bundleD = b.d(mediaDescription);
        if (bundleD != null) {
            bundleD = MediaSessionCompat.c(bundleD);
        }
        Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else {
            dVar.g(c.a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        mediaDescriptionCompatA.f15022i = mediaDescription;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        MediaDescription mediaDescription = this.f15022i;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f15014a);
        b.p(builderB, this.f15015b);
        b.o(builderB, this.f15016c);
        b.j(builderB, this.f15017d);
        b.l(builderB, this.f15018e);
        b.m(builderB, this.f15019f);
        b.k(builderB, this.f15020g);
        c.b(builderB, this.f15021h);
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f15022i = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f15015b) + ", " + ((Object) this.f15016c) + ", " + ((Object) this.f15017d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) b()).writeToParcel(parcel, i10);
    }
}
